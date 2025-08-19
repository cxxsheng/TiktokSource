package com.ss.android.ugc.aweme.goldbooster_api.test;

/* loaded from: classes12.dex */
public final class DefaultPolarisToastTestApi implements IPolarisToastTestApi {
    public static volatile DefaultPolarisToastTestApi LIZ;

    public static DefaultPolarisToastTestApi LIZ() {
        if (LIZ == null) {
            synchronized (DefaultPolarisToastTestApi.class) {
                if (LIZ == null) {
                    LIZ = new DefaultPolarisToastTestApi();
                }
            }
        }
        return LIZ;
    }
}
