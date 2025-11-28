package com.ihub.www.service;

import java.util.List;

import com.ihub.www.request.SearchRequest;
import com.ihub.www.response.SearchResponse;

import jakarta.servlet.http.HttpServletResponse;

public interface ReportService {

	public List<String> getUnicPlanNames();
	public List<String> getUnicPlanStatuses();
	public List<SearchResponse> search(SearchRequest request);
	public void generateExcel(HttpServletResponse response);
	public void generatePdf(HttpServletResponse response);
	
	
	
}
