package com.ss.android.ugc.aweme.homepage.tab.data.tempdata;

import com.ss.android.ugc.aweme.homepage.api.IHomeTempDataService;

/* loaded from: classes12.dex */
public final class HomeTempDataServiceImpl implements IHomeTempDataService {
    public static volatile HomeTempDataServiceImpl LIZ;

    public static HomeTempDataServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (HomeTempDataServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new HomeTempDataServiceImpl();
                }
            }
        }
        return LIZ;
    }
}
