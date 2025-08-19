package com.bytedance.reparo.model;

import java.util.List;

/* loaded from: classes47.dex */
public class Response {
    public PatchResponse data;
    public String message;

    public static class PatchResponse {
        public List<PatchFetchInfo> patch;
    }
}
