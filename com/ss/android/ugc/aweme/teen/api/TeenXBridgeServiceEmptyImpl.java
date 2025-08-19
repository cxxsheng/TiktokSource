package com.ss.android.ugc.aweme.teen.api;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes22.dex */
public final class TeenXBridgeServiceEmptyImpl implements ITeenXBridgeService {
    @Override // com.ss.android.ugc.aweme.teen.api.ITeenXBridgeService
    public final List<Class<? extends XCoreIDLBridgeMethod<?, ?>>> LIZ() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenXBridgeService
    public final List<Class<? extends XBridgeMethod>> getXBridgeMethods() {
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
