package com.ss.android.ugc.aweme.miniapp_api.listener;

import java.util.List;

/* loaded from: classes38.dex */
public interface OnMicroShareEventListener {
    void onCancel(String str);

    void onDialogClick(String str, String str2);

    void onDialogHide(String str);

    void onDialogShow(String str);

    void onFail(String str);

    void onFail(String str, List<Object> list);

    void onItemClick(String str, boolean z);

    void onSuccess(String str);

    void onSuccess(String str, List<Object> list);

    /* renamed from: com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener$-CC, reason: invalid class name */
    /* loaded from: classes30.dex */
    public final /* synthetic */ class CC {
        public static void $default$onDialogClick(OnMicroShareEventListener onMicroShareEventListener, String str, String str2) {
        }

        public static void $default$onDialogHide(OnMicroShareEventListener onMicroShareEventListener, String str) {
        }

        public static void $default$onDialogShow(OnMicroShareEventListener onMicroShareEventListener, String str) {
        }
    }
}
