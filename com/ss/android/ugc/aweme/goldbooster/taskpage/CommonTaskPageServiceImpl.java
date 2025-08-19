package com.ss.android.ugc.aweme.goldbooster.taskpage;

import com.ss.android.ugc.aweme.goldbooster_api.ICommonTaskPageService;

/* loaded from: classes12.dex */
public final class CommonTaskPageServiceImpl implements ICommonTaskPageService {
    public static volatile CommonTaskPageServiceImpl LIZ;

    public static CommonTaskPageServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (CommonTaskPageServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new CommonTaskPageServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.ICommonTaskPageService
    public final MPFCommonTaskPageComponent LIZ() {
        return new MPFCommonTaskPageComponent();
    }
}
