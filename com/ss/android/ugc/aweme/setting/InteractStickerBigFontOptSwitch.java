package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;

@SettingsKey("interact_sticker_big_font_opt_switch")
/* loaded from: classes24.dex */
public final class InteractStickerBigFontOptSwitch {

    @Group(isDefault = true, value = "默认开启")
    public static final boolean DEFAULT = true;
    public static final InteractStickerBigFontOptSwitch INSTANCE = new InteractStickerBigFontOptSwitch();
    public static final Lazy isOpen$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(com.vivo.push.BuildConfig.VERSION_CODE));

    public final boolean isOpen() {
        return ((Boolean) isOpen$delegate.getValue()).booleanValue();
    }
}
