package com.ss.android.ugc.aweme.awemepaas_adapt.douyin;

import com.ss.android.ugc.aweme.bullet.initialize.ICommonPropsService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CommonPropsServiceImpl implements ICommonPropsService {
    public static volatile CommonPropsServiceImpl LIZ;

    public static CommonPropsServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (CommonPropsServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new CommonPropsServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.bullet.initialize.ICommonPropsService
    public final void setJsbProxy(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "map");
    }
}
