package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("karaoke_le_target_lufs")
/* loaded from: classes17.dex */
public final class KtvLETargetLufs {
    public static final KtvLETargetLufs INSTANCE = new KtvLETargetLufs();

    /* renamed from: default, reason: not valid java name */
    @Group(isDefault = true)
    public static final LETargetLoudness f61default = new LETargetLoudness(-12, -18);
    public static final Lazy config$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(836));

    public final LETargetLoudness getDefault() {
        return f61default;
    }

    private final LETargetLoudness getConfig() {
        return (LETargetLoudness) config$delegate.getValue();
    }

    public final int getEditTargetLufs() {
        return getConfig().getEditTargetLufs();
    }

    public final int getRecordTargetLufs() {
        return getConfig().getRecordTargetLufs();
    }
}
