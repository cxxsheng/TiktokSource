package com.ss.android.ugc.aweme.cloudcontrol.model;

/* loaded from: classes3.dex */
public class TemplateResponse<T> {
    public int code;
    public T data;
    public String message;

    public static TemplateResponse builder(int i, String str) {
        TemplateResponse templateResponse = new TemplateResponse();
        templateResponse.code = i;
        templateResponse.message = str;
        return templateResponse;
    }
}
