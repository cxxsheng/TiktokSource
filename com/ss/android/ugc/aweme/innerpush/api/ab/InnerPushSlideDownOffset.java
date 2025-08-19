package com.ss.android.ugc.aweme.innerpush.api.ab;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("and_im_inner_push_pull_down_offset")
/* loaded from: classes13.dex */
public final class InnerPushSlideDownOffset {

    @Group(isDefault = true)
    public static final int DEFAULT = 60;
    public static final InnerPushSlideDownOffset INSTANCE = new InnerPushSlideDownOffset();
    public static final Lazy expValue$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(731));

    private final int getExpValue() {
        return ((Number) expValue$delegate.getValue()).intValue();
    }

    @JvmStatic
    public static final int offset() {
        InnerPushSlideDownOffset innerPushSlideDownOffset = INSTANCE;
        if (innerPushSlideDownOffset.getExpValue() <= 0) {
            return 60;
        }
        return innerPushSlideDownOffset.getExpValue();
    }
}
