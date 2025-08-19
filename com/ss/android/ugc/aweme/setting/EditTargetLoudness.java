package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("edit_target_lufs")
/* loaded from: classes.dex */
public final class EditTargetLoudness {
    public static final EditTargetLoudness INSTANCE = new EditTargetLoudness();

    @Group
    public static final int DEFAULT = -18;
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy((EditTargetLoudness$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.setting.EditTargetLoudness$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(SettingsManager.getInstance().getIntValue("edit_target_lufs", -18));
        }
    });

    public final int getDEFAULT() {
        return DEFAULT;
    }

    public final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }
}
