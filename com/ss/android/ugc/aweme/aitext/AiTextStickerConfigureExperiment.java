package com.ss.android.ugc.aweme.aitext;

import X.C1878670ysY;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

@SettingsKey("ai_text_sticker_config_key")
/* loaded from: classes32.dex */
public final class AiTextStickerConfigureExperiment {

    @Group(isDefault = true, value = "线上")
    public static final C1878670ysY LIZ = new C1878670ysY();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(421));

    public static C1878670ysY LIZ() {
        return (C1878670ysY) LIZIZ.getValue();
    }
}
