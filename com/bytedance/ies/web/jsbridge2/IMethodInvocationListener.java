package com.bytedance.ies.web.jsbridge2;

/* loaded from: classes26.dex */
public interface IMethodInvocationListener {
    void onInvoked(String str, String str2);

    void onInvoked(String str, String str2, TimeLineEventSummary timeLineEventSummary);

    void onRejected(Js2JavaCall js2JavaCall, int i, Object obj);

    void onRejected(String str, String str2, int i);

    void onRejected(String str, String str2, int i, String str3);

    void onRejected(String str, String str2, int i, String str3, TimeLineEventSummary timeLineEventSummary);

    /* renamed from: com.bytedance.ies.web.jsbridge2.IMethodInvocationListener$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$onRejected(IMethodInvocationListener iMethodInvocationListener, Js2JavaCall js2JavaCall, int i, Object obj) {
        }
    }
}
