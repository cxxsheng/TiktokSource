package com.bytedance.vmsdk.worker;

/* loaded from: classes47.dex */
public interface InspectorClient {

    public interface Inspector {
        void dispatchMessage(String str);
    }

    void bindInspector(Inspector inspector);

    void destroy();

    void sendResponseMessage(String str);
}
