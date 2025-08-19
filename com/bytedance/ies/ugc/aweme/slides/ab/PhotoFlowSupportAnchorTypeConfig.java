package com.bytedance.ies.ugc.aweme.slides.ab;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;

@SettingsKey("AWEAlbumDetailAnchorTypeWhiteListConfig")
/* loaded from: classes38.dex */
public final class PhotoFlowSupportAnchorTypeConfig {

    @Group(isDefault = true, value = "默认配置")
    public static final int[] LIZ = {AnchorBusinessType.KESONG_ANCHOR.getTYPE(), AnchorBusinessType.KESONG_SHOOT_POSITION_ANCHOR.getTYPE(), AnchorBusinessType.BEAUTY_ME_ANCHOR.getTYPE()};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(38));
}
