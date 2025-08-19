package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("enable_take_down_hash_tag_sticker")
/* loaded from: classes17.dex */
public final class EnableTakeDownHashTagSticker {

    @Group(isDefault = true, value = "默认")
    public static final boolean DISABLE = false;

    @Group("下线")
    public static final boolean ENABLE = true;
    public static final EnableTakeDownHashTagSticker INSTANCE = new EnableTakeDownHashTagSticker();
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(832));

    @JvmStatic
    public static /* synthetic */ void getEnable$annotations() {
    }

    public static final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }
}
