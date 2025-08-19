package com.ss.android.ugc.aweme.feed.settings;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@SettingsKey("billboard_popup_enable")
/* loaded from: classes36.dex */
public final class BillboardPopupSettings {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(440));
        LIZ = lazy;
        boolean zBooleanValue = ((Boolean) lazy.getValue()).booleanValue();
        boolean z = true;
        if (!zBooleanValue) {
            z = false;
        }
        LIZIZ = z;
    }
}
