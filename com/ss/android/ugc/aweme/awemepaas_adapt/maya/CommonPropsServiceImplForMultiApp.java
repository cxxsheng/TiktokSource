package com.ss.android.ugc.aweme.awemepaas_adapt.maya;

import com.ss.android.ugc.aweme.bullet.initialize.ICommonPropsService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CommonPropsServiceImplForMultiApp implements ICommonPropsService {
    @Override // com.ss.android.ugc.aweme.bullet.initialize.ICommonPropsService
    public void setJsbProxy(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        map.put("jsbProxyAppId", "1128");
    }
}
