package com.bytedance.dataplatform.config;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class SettingInternal {
    public final boolean isSticky;

    public final boolean isSticky() {
        return this.isSticky;
    }

    public SettingInternal(boolean z) {
        this.isSticky = z;
    }

    public final /* synthetic */ <T> T invoke(String str) {
        Intrinsics.reifiedOperationMarker(4, "T");
        return (T) ExperimentEntityUtiilKt.setting(str, Object.class, null, isSticky());
    }

    public final /* synthetic */ <T> T invoke(String str, T t2) {
        Intrinsics.reifiedOperationMarker(4, "T");
        T t3 = (T) ExperimentEntityUtiilKt.setting(str, Object.class, t2, isSticky());
        if (t3 == null) {
            Intrinsics.throwNpe();
        }
        return t3;
    }
}
