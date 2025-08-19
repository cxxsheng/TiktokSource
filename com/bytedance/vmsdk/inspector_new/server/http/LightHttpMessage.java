package com.bytedance.vmsdk.inspector_new.server.http;

import java.util.ArrayList;

/* loaded from: classes40.dex */
public class LightHttpMessage {
    public final ArrayList<String> headerNames = new ArrayList<>();
    public final ArrayList<String> headerValues = new ArrayList<>();

    public void reset() {
        this.headerNames.clear();
        this.headerValues.clear();
    }

    public String getFirstHeaderValue(String str) {
        int size = this.headerNames.size();
        for (int i = 0; i < size; i++) {
            if (str.equals(this.headerNames.get(i))) {
                return this.headerValues.get(i);
            }
        }
        return null;
    }

    public void addHeader(String str, String str2) {
        this.headerNames.add(str);
        this.headerValues.add(str2);
    }
}
