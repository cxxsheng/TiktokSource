package com.ss.android.ugc.aweme.services;

/* loaded from: classes9.dex */
public interface ISDKService {

    /* loaded from: classes30.dex */
    public interface SplitCallback {
        void onFail(String str, String str2);

        void onSuccess(int i, int i2);
    }

    void split(SplitParams splitParams, boolean z);

    void splitForDuet(SplitParams splitParams, boolean z);

    public static final class DefaultImpls {
        public static /* synthetic */ void split$default(ISDKService iSDKService, SplitParams splitParams, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    z = false;
                }
                iSDKService.split(splitParams, z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: split");
        }
    }
}
