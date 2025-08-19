package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("hashtag_sticker_new_style")
/* loaded from: classes17.dex */
public final class HashTagStickerNewStyle {

    @Group(isDefault = true, value = "旧样式")
    public static final boolean DISABLE = false;

    @Group("新样式")
    public static final boolean ENABLE = true;
    public static final HashTagStickerNewStyle INSTANCE = new HashTagStickerNewStyle();
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(833));

    @JvmStatic
    public static /* synthetic */ void getEnable$annotations() {
    }

    public static final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }
}
