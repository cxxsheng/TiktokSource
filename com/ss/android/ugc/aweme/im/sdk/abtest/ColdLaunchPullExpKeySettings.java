package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_peer_exp_hit_sources")
/* loaded from: classes29.dex */
public final class ColdLaunchPullExpKeySettings {

    @Group(isDefault = true, value = "默认列表")
    public static final ArrayList<String> LIZ = CollectionsKt__CollectionsKt.arrayListOf("light_interaction_reverse_receiver", "exchange_answer_reverse_receiver", "exchange_image_reverse_receiver", "familiar_feed_im_greet_disable_candidate", "fast_interaction_section_author_reverse");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(505));
}
