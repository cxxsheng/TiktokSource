package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C785380Ukf;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("im_push_guide_notice_frequency")
/* loaded from: classes13.dex */
public final class TextPushGuideSettings {

    @Group(isDefault = true, value = "push文字提示出现的间隔时间")
    public static final C785380Ukf LIZ = new C785380Ukf(3.0d, 1);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS317S0000000_19.get$arr$(708));
}
