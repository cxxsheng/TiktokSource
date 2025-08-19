package com.bytedance.android.livesdkapi.toolbar;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ToolbarBehaviorData {
    public final String LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final String LJ;

    public final String getExtraData() {
        return this.LJ;
    }

    public ToolbarBehaviorData(String behaviorMappingName, boolean z, boolean z2, int i, String extraData) {
        Intrinsics.checkNotNullParameter(behaviorMappingName, "behaviorMappingName");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        this.LIZ = behaviorMappingName;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = i;
        this.LJ = extraData;
    }
}
