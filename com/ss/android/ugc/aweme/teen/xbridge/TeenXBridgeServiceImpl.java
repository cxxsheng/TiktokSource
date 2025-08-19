package com.ss.android.ugc.aweme.teen.xbridge;

import X.C0KA9;
import X.C1311930k8S;
import X.C1312340k97;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod;
import com.ss.android.ugc.aweme.teen.api.ITeenXBridgeService;
import com.ss.android.ugc.aweme.teen.xbridge.bridge.TeenLoadFeedsMethod;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenXBridgeServiceImpl implements ITeenXBridgeService {
    public static volatile TeenXBridgeServiceImpl LIZ;

    public static TeenXBridgeServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (TeenXBridgeServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new TeenXBridgeServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenXBridgeService
    public final List<Class<? extends XBridgeMethod>> getXBridgeMethods() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenXBridgeService
    public final List<Class<? extends XCoreIDLBridgeMethod<?, ?>>> LIZ() {
        List<Class<? extends XCoreIDLBridgeMethod<?, ?>>> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{C1311930k8S.class, C1312340k97.class, TeenLoadFeedsMethod.class, C0KA9.class});
        Intrinsics.checkNotNull(listListOf, "null cannot be cast to non-null type kotlin.collections.List<java.lang.Class<out com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod<*, *>>>");
        return listListOf;
    }
}
