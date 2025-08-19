package com.ss.android.ugc.aweme.discover.model.patch;

import X.C1179280ggV;
import X.InterfaceC1172450gVU;
import X.InterfaceC1179340ggb;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class PoiPatchDataCenter implements InterfaceC1179340ggb {
    public static final Companion Companion = new Companion();
    public static final Lazy<PoiPatchDataCenter> instance$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(204));
    public final Map<String, String> patchDataMap = new LinkedHashMap();
    public final Map<String, InterfaceC1172450gVU<String>> dataReceiverCallbacks = new LinkedHashMap();

    public static final class Companion {
    }

    public final void LIZJ() {
        this.patchDataMap.clear();
    }

    @Override // X.InterfaceC1179340ggb
    public final void LIZ(String dataId) {
        Intrinsics.checkNotNullParameter(dataId, "dataId");
        this.dataReceiverCallbacks.remove(dataId);
    }

    public final String LIZLLL(String dataId) {
        Intrinsics.checkNotNullParameter(dataId, "dataId");
        return this.patchDataMap.get(dataId);
    }

    public final void LIZIZ(String dataId, C1179280ggV callback) {
        Intrinsics.checkNotNullParameter(dataId, "dataId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.dataReceiverCallbacks.put(dataId, callback);
    }

    public final void LJ(String dataId, String patchData) {
        Intrinsics.checkNotNullParameter(dataId, "dataId");
        Intrinsics.checkNotNullParameter(patchData, "patchData");
        this.patchDataMap.put(dataId, patchData);
        InterfaceC1172450gVU<String> interfaceC1172450gVU = this.dataReceiverCallbacks.get(dataId);
        if (interfaceC1172450gVU != null) {
            interfaceC1172450gVU.onSuccess(patchData);
        }
    }
}
