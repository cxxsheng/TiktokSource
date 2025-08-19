package com.ss.android.ugc.aweme.im.incentive_chat.api.settings;

import X.C0USH;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("im_message_incentive_icon_anim_frequency_config")
/* loaded from: classes13.dex */
public final class ImIncentiveMessageTabIconAnimFreqConfig {

    @Group(isDefault = true, value = "默认配置")
    public static final C0USH LIZ = new C0USH(3, 5, 20, 0);
    public static final Lazy LIZIZ;
    public static final String LIZJ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(688));
        LIZIZ = lazy;
        LIZJ = String.valueOf(((C0USH) lazy.getValue()).LJ());
    }
}
