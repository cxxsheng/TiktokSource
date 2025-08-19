package com.ss.android.ugc.aweme.service;

import X.C1149200ftz;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.ss.android.ugc.aweme.hybrid.RequestSystemContactPermissionMethod;
import com.ss.android.ugc.aweme.live.ILiveHostOuterService;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes12.dex */
public final class RelationLiveJsbProviderImpl implements ILiveHostOuterService.ILiveJsbProvider {
    public static volatile RelationLiveJsbProviderImpl LIZ;

    public static RelationLiveJsbProviderImpl LIZ() {
        if (LIZ == null) {
            synchronized (RelationLiveJsbProviderImpl.class) {
                if (LIZ == null) {
                    LIZ = new RelationLiveJsbProviderImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService.ILiveJsbProvider
    public final List<Class<? extends XBridgeMethod>> LJIJI() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{C1149200ftz.class, RequestSystemContactPermissionMethod.class});
    }
}
