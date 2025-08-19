package com.ss.android.ugc.aweme.im.security.privicy;

import X.C1744210vNg;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@ABKey("im_ab_send_message_check_experiment_config")
/* loaded from: classes29.dex */
public final class ImAbSendMessageCheckExperimentConfig {

    @Group(isDefault = true, value = "线上对照")
    public static final C1744210vNg LIZ = new C1744210vNg(0.0d, 0.0d, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"chat_video_detail", "chat_setting"}), CollectionsKt__CollectionsJVMKt.listOf("click_action_bar"));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(691));

    public static C1744210vNg LIZ() {
        return (C1744210vNg) LIZIZ.getValue();
    }
}
