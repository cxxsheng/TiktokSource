package com.ss.android.ugc.aweme.sticker.abtest;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@SettingsKey("tools_upload_sticker_bar_material_count")
/* loaded from: classes9.dex */
public final class UploadMattingPicCountExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(649));

    @JvmStatic
    public static final int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
