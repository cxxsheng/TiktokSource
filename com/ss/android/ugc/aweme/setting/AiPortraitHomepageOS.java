package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@ABKey("tools_aigc_library_entrance_homepage_os")
/* loaded from: classes40.dex */
public final class AiPortraitHomepageOS {

    @Group("不开启")
    public static final boolean DISABLE = false;
    public static final AiPortraitHomepageOS INSTANCE = new AiPortraitHomepageOS();

    @Group(isDefault = true, value = "开启")
    public static final boolean ENABLE = true;
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(869));

    public final boolean getValue() {
        return ((Boolean) value$delegate.getValue()).booleanValue();
    }
}
