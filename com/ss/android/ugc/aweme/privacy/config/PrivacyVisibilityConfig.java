package com.ss.android.ugc.aweme.privacy.config;

import X.C0UV4;
import X.C1389520m9b;
import X.C1389560m9f;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@SettingsKey("privacy_visibility_config")
/* loaded from: classes44.dex */
public final class PrivacyVisibilityConfig {
    public static final C1389560m9f LIZ;

    @Group(isDefault = true, value = "默认")
    public static final C1389560m9f LIZIZ;
    public static final Lazy LIZJ;

    static {
        C1389560m9f c1389560m9f = new C1389560m9f(MapsKt__MapsKt.mapOf(TuplesKt.to("0", new C1389520m9b("公开可见", null, "粉丝可见", "公开", null)), TuplesKt.to(ProfileManager.VERSION, new C1389520m9b("私密", null, null, null, "https://lf3-cdn-tos.douyinstatic.com/obj/aweme-client-static-resource/ic_s_s_lock_outlined.webp")), TuplesKt.to("2", new C1389520m9b("互关可见", null, null, null, "https://lf3-cdn-tos.douyinstatic.com/obj/aweme-client-static-resource/ic_s_s_usertwo_outlined_20.webp")), TuplesKt.to("3", new C1389520m9b("不给谁看", null, null, null, "https://lf3-cdn-tos.douyinstatic.com/obj/aweme-client-static-resource/ic_s_s_usertwo_outlined_20.webp")), TuplesKt.to("4", new C1389520m9b("部分可见", null, null, null, "https://lf3-cdn-tos.douyinstatic.com/obj/aweme-client-static-resource/ic_s_s_usertwo_outlined_20.webp")), TuplesKt.to("5", new C1389520m9b("密友可见", null, null, null, "https://lf3-cdn-tos.douyinstatic.com/obj/aweme-client-static-resource/ic_s_s_usertwo_outlined_20.webp")), TuplesKt.to("146", new C1389520m9b("不给谁看", null, null, null, "https://lf3-cdn-tos.douyinstatic.com/obj/aweme-client-static-resource/ic_s_s_usertwo_outlined_20.webp")), TuplesKt.to("161", new C1389520m9b("密友可见", null, null, null, "https://lf3-cdn-tos.douyinstatic.com/obj/aweme-client-static-resource/ic_s_s_usertwo_outlined_20.webp")), TuplesKt.to("162", new C1389520m9b("密友可见", null, null, null, "https://lf3-cdn-tos.douyinstatic.com/obj/aweme-client-static-resource/ic_s_s_usertwo_outlined_20.webp")), TuplesKt.to("163", new C1389520m9b("朋友可见", "朋友可见#1", null, null, "https://lf3-cdn-tos.douyinstatic.com/obj/aweme-client-static-resource/ic_s_s_usertwo_outlined_20.webp")), TuplesKt.to("164", new C1389520m9b("不给谁看", null, null, null, "https://lf3-cdn-tos.douyinstatic.com/obj/aweme-client-static-resource/ic_s_s_usertwo_outlined_20.webp"))), MapsKt__MapsKt.mapOf(TuplesKt.to("0", new C1389520m9b(null, null, "粉丝可见", null, null)), TuplesKt.to(ProfileManager.VERSION, new C1389520m9b("私密", null, null, null, null)), TuplesKt.to("2", new C1389520m9b("互关可见", null, null, null, null)), TuplesKt.to("3", new C1389520m9b("部分不可见", null, null, null, null)), TuplesKt.to("4", new C1389520m9b("部分可见", null, null, null, null)), TuplesKt.to("5", new C1389520m9b("密友可见", null, null, null, null)), TuplesKt.to("146", new C1389520m9b("部分不可见", null, null, null, null)), TuplesKt.to("161", new C1389520m9b("密友可见", null, null, null, null)), TuplesKt.to("162", new C1389520m9b("密友可见", null, null, null, null)), TuplesKt.to("163", new C1389520m9b("朋友可见", "朋友可见#1", null, null, null)), TuplesKt.to("164", new C1389520m9b("部分不可见", null, null, null, null))), MapsKt__MapsKt.mapOf(TuplesKt.to("0", new C0UV4("public")), TuplesKt.to(ProfileManager.VERSION, new C0UV4("private")), TuplesKt.to("2", new C0UV4("friends")), TuplesKt.to("3", new C0UV4("exclude")), TuplesKt.to("4", new C0UV4("include")), TuplesKt.to("5", new C0UV4("close_friends")), TuplesKt.to("146", new C0UV4("friends_limited")), TuplesKt.to("161", new C0UV4("mutual_close_friends")), TuplesKt.to("162", new C0UV4("one_way_close_friends")), TuplesKt.to("163", new C0UV4("mate")), TuplesKt.to("164", new C0UV4("mate_limited"))), MapsKt__MapsKt.mapOf(TuplesKt.to("0", new C1389520m9b(null, null, "粉丝可见", null, null)), TuplesKt.to(ProfileManager.VERSION, new C1389520m9b("私密", null, null, null, null)), TuplesKt.to("2", new C1389520m9b("互关可见", null, null, null, null)), TuplesKt.to("3", new C1389520m9b("部分不可见", null, null, null, null)), TuplesKt.to("4", new C1389520m9b("部分可见", null, null, null, null)), TuplesKt.to("5", new C1389520m9b("密友可见", null, null, null, null)), TuplesKt.to("146", new C1389520m9b("部分不可见", null, null, null, null)), TuplesKt.to("161", new C1389520m9b("密友可见", null, null, null, null)), TuplesKt.to("162", new C1389520m9b("密友可见", null, null, null, null)), TuplesKt.to("163", new C1389520m9b("朋友可见", "朋友可见#1", null, null, null)), TuplesKt.to("164", new C1389520m9b("部分不可见", null, null, null, null))));
        LIZ = c1389560m9f;
        LIZIZ = c1389560m9f;
        LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS346S0000000_48.get$arr$(483));
    }
}
