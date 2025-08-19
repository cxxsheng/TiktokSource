package com.bytedance.labcv.licenselibrary;

import java.util.HashMap;

/* loaded from: classes53.dex */
public interface HttpRequestProvider {

    public static class RequestInfo {
        public String url = "";
        public HashMap<String, String> requestHead = new HashMap<>();
        public String bodydata = "";
        public int bodySize = 0;
        public long userdata = 0;
    }

    public static class ResponseInfo {
        public boolean isSuc;
        public int status_code;
        public HashMap<String, String> responseHead = new HashMap<>();
        public String bodydata = "";
        public int bodySize = 0;
        public long userdata = 0;
    }

    ResponseInfo getRequest(RequestInfo requestInfo);

    ResponseInfo postRequest(RequestInfo requestInfo);
}
