package com.bytedance.bdp.service.plug.map.listener;

/* loaded from: classes30.dex */
public interface BdpMapCallback {

    public static final class DefaultImpls {
        public static void animationEnd(BdpMapCallback bdpMapCallback) {
        }
    }

    public enum Fail {
        MARKER_ID_INVALID,
        MULTI_CALL,
        PATH_INVALID
    }

    void animationEnd();

    void onFail(Fail fail);

    void onSuccess();
}
