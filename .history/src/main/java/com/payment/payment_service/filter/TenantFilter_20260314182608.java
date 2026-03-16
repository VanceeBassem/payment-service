package com.inventory.inventoryservice.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class TenantFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        // Skip tenant check for H2 console
        String path = req.getRequestURI();
        if (path.startsWith("/h2-console")) {
            chain.doFilter(request, response);
            return;
        }

        String tenantId = req.getHeader("X-Tenant-Id");

        System.out.println("Tenant header: " + tenantId);

        if (tenantId == null || tenantId.isEmpty()) {
            res.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing X-Tenant-Id header");
            return;
        }

        req.setAttribute("X-Tenant-Id", tenantId);
        chain.doFilter(request, response);
    }
}