package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@ABKey("ep_effect_icon_download_url_not_join_switch")
/* loaded from: classes40.dex */
public final class EpEffectIconDownloadURLNotJoinSwitch {

    @Group(isDefault = true, value = "开启")
    public static final boolean ENABLE = true;
    public static final EpEffectIconDownloadURLNotJoinSwitch INSTANCE = new EpEffectIconDownloadURLNotJoinSwitch();
    public static final Lazy isOpen$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(871));

    public final boolean isOpen() {
        return ((Boolean) isOpen$delegate.getValue()).booleanValue();
    }
}
