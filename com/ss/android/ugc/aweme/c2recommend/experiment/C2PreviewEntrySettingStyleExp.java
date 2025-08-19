package com.ss.android.ugc.aweme.c2recommend.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@ABKey("c2_preview_entry_setting_style")
/* loaded from: classes40.dex */
public final class C2PreviewEntrySettingStyleExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(274));

    public static boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() > 0) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        if (((Number) LIZ.getValue()).intValue() == 2) {
            return true;
        }
        return false;
    }
}
