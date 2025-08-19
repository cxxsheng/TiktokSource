package com.ss.android.ugc.aweme.homepage.touch.ab;

import X.C387001Vp;
import X.C964830b6c;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("message_reach_pre_verify_components_config")
/* loaded from: classes17.dex */
public final class MsgReachPreVerifyComponentsSetting {

    @Group(isDefault = true, value = "默认配置")
    public static final C387001Vp LIZ = new C387001Vp(MapsKt__MapsKt.mapOf(TuplesKt.to("homepage_follow", CollectionsKt__CollectionsKt.listOf((Object[]) new C964830b6c[]{new C964830b6c("follow_live_text_dot", "badge", 102), new C964830b6c("follow_special_text_dot", "badge", 102), new C964830b6c("follow_content_update", "badge", 101), new C964830b6c("follow_invaluable_live_bubble", "bubble", 209)})), TuplesKt.to("homepage_tablive", CollectionsKt__CollectionsJVMKt.listOf(new C964830b6c("tablive_appointment_text_dot", "badge", 102)))));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS321S0000000_23.get$arr$(621));
}
