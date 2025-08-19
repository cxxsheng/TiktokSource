package com.bytedance.caijing.sdk.infra.base.api.location;

import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;

/* loaded from: classes35.dex */
public interface CJLocationService extends ICJService {

    public interface LocationCallback {
        void onLocateFail(String str, String str2);

        void onLocateSuccess(String str);
    }

    void tryToLocate(String str, String str2, LocationCallback locationCallback);

    public static final class DefaultImpls {
        public static /* synthetic */ void tryToLocate$default(CJLocationService cJLocationService, String str, String str2, LocationCallback locationCallback, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    locationCallback = null;
                }
                cJLocationService.tryToLocate(str, str2, locationCallback);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryToLocate");
        }
    }
}
