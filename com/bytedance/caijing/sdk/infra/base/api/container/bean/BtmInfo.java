package com.bytedance.caijing.sdk.infra.base.api.container.bean;

import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class BtmInfo {
    public final Map<String, Object> bcm;
    public final String btm;

    public BtmInfo() {
        this("", MapsKt__MapsKt.emptyMap());
    }

    public BtmInfo(String btm, Map<String, ? extends Object> bcm) {
        Intrinsics.checkNotNullParameter(btm, "btm");
        Intrinsics.checkNotNullParameter(bcm, "bcm");
        this.btm = btm;
        this.bcm = bcm;
    }
}
