package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@ABKey("create_enable_limit_max_images_count")
/* loaded from: classes9.dex */
public final class CreateEnableLimitMaxImagesCount {

    @Group(isDefault = true, value = "不开启")
    public static final int DISABLE = -1;
    public static final CreateEnableLimitMaxImagesCount INSTANCE = new CreateEnableLimitMaxImagesCount();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(446));

    @JvmStatic
    public static /* synthetic */ void getValue$annotations() {
    }

    public static final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }

    public final boolean open() {
        if (getValue() != -1) {
            return true;
        }
        return false;
    }
}
