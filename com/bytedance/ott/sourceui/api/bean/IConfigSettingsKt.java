package com.bytedance.ott.sourceui.api.bean;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IConfigSettingsKt {
    public static final /* synthetic */ <T> T get(IUIConfigSettings iUIConfigSettings, boolean z) {
        T t2 = (T) iUIConfigSettings.getValue(z);
        Intrinsics.reifiedOperationMarker(1, "T");
        return t2;
    }
}
