package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C1740710vI2;
import X.C559630LqQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("im_consecutive_chat")
/* loaded from: classes29.dex */
public final class IMChatMilestoneSetting {

    @Group(isDefault = true, value = "默认配置")
    public static final Map<String, Object> LIZ;
    public static final Lazy LIZIZ;

    static {
        Pair[] pairArr = {TuplesKt.to(MiPushMessage.KEY_TITLE, C1740710vI2.LIZJ().getString(R.string.__res_0x7f1141c1)), TuplesKt.to("template", CollectionsKt__CollectionsKt.arrayListOf(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("key", ProfileManager.VERSION), TuplesKt.to("name", C1740710vI2.LIZJ().getString(R.string.__res_0x7f113c9d)), TuplesKt.to("consecutive_chat_level", LiveAudienceAvatarConfig.DEFAULT))))};
        Pair[] pairArr2 = {TuplesKt.to(MiPushMessage.KEY_TITLE, C1740710vI2.LIZJ().getString(R.string.__res_0x7f113c9b)), TuplesKt.to("template", CollectionsKt__CollectionsKt.arrayListOf(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("key", ProfileManager.VERSION), TuplesKt.to("name", C1740710vI2.LIZJ().getString(R.string.__res_0x7f113cdd)), TuplesKt.to("consecutive_chat_level", "purple"))))};
        Pair[] pairArr3 = {TuplesKt.to(MiPushMessage.KEY_TITLE, C1740710vI2.LIZJ().getString(R.string.__res_0x7f1141c4))};
        Pair[] pairArr4 = {TuplesKt.to(MiPushMessage.KEY_TITLE, C1740710vI2.LIZJ().getString(R.string.__res_0x7f113c9b)), TuplesKt.to("template", CollectionsKt__CollectionsKt.arrayListOf(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("key", ProfileManager.VERSION), TuplesKt.to("name", C1740710vI2.LIZJ().getString(R.string.__res_0x7f113c62)), TuplesKt.to("consecutive_chat_level", "blue"))))};
        Pair[] pairArr5 = {TuplesKt.to(MiPushMessage.KEY_TITLE, C1740710vI2.LIZJ().getString(R.string.__res_0x7f1141c2))};
        Pair[] pairArr6 = {TuplesKt.to(MiPushMessage.KEY_TITLE, C1740710vI2.LIZJ().getString(R.string.__res_0x7f113c99)), TuplesKt.to("template", CollectionsKt__CollectionsKt.arrayListOf(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("key", ProfileManager.VERSION), TuplesKt.to("consecutive_chat_level", LiveAudienceAvatarConfig.DEFAULT))))};
        Pair[] pairArr7 = {TuplesKt.to(MiPushMessage.KEY_TITLE, C1740710vI2.LIZJ().getString(R.string.__res_0x7f113c97))};
        Pair[] pairArr8 = {TuplesKt.to(MiPushMessage.KEY_TITLE, C1740710vI2.LIZJ().getString(R.string.__res_0x7f113c9b)), TuplesKt.to("template", CollectionsKt__CollectionsKt.arrayListOf(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("key", ProfileManager.VERSION), TuplesKt.to("name", C1740710vI2.LIZJ().getString(R.string.__res_0x7f113cdd)), TuplesKt.to("consecutive_chat_level", "purple"))))};
        Pair[] pairArr9 = {TuplesKt.to(MiPushMessage.KEY_TITLE, C1740710vI2.LIZJ().getString(R.string.__res_0x7f113c9a))};
        Pair[] pairArr10 = {TuplesKt.to(MiPushMessage.KEY_TITLE, C1740710vI2.LIZJ().getString(R.string.__res_0x7f113c9b)), TuplesKt.to("template", CollectionsKt__CollectionsKt.arrayListOf(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("key", ProfileManager.VERSION), TuplesKt.to("name", C1740710vI2.LIZJ().getString(R.string.__res_0x7f113cdd)), TuplesKt.to("consecutive_chat_level", "blue"))))};
        Pair[] pairArr11 = {TuplesKt.to(MiPushMessage.KEY_TITLE, C1740710vI2.LIZJ().getString(R.string.__res_0x7f113c91))};
        Pair[] pairArr12 = {TuplesKt.to(MiPushMessage.KEY_TITLE, C1740710vI2.LIZJ().getString(R.string.__res_0x7f113c9b)), TuplesKt.to("template", CollectionsKt__CollectionsKt.arrayListOf(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("key", ProfileManager.VERSION), TuplesKt.to("name", C1740710vI2.LIZJ().getString(R.string.__res_0x7f113cdd)), TuplesKt.to("consecutive_chat_level", "gold"))))};
        Pair[] pairArr13 = {TuplesKt.to(MiPushMessage.KEY_TITLE, C1740710vI2.LIZJ().getString(R.string.__res_0x7f113c93))};
        Pair[] pairArr14 = {TuplesKt.to(MiPushMessage.KEY_TITLE, C1740710vI2.LIZJ().getString(R.string.__res_0x7f113c9b)), TuplesKt.to("template", CollectionsKt__CollectionsKt.arrayListOf(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("key", ProfileManager.VERSION), TuplesKt.to("name", C1740710vI2.LIZJ().getString(R.string.__res_0x7f113c83)), TuplesKt.to("consecutive_chat_level", "green"))))};
        Pair[] pairArr15 = {TuplesKt.to(MiPushMessage.KEY_TITLE, C1740710vI2.LIZJ().getString(R.string.__res_0x7f113c94))};
        Pair[] pairArr16 = {TuplesKt.to(MiPushMessage.KEY_TITLE, C1740710vI2.LIZJ().getString(R.string.__res_0x7f113c9b)), TuplesKt.to("template", CollectionsKt__CollectionsKt.arrayListOf(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("key", ProfileManager.VERSION), TuplesKt.to("name", C1740710vI2.LIZJ().getString(R.string.__res_0x7f113c83)), TuplesKt.to("consecutive_chat_level", "green"))))};
        Pair[] pairArr17 = {TuplesKt.to(MiPushMessage.KEY_TITLE, C1740710vI2.LIZJ().getString(R.string.__res_0x7f1141c3))};
        Pair[] pairArr18 = {TuplesKt.to(MiPushMessage.KEY_TITLE, "恭喜解锁 [[1]] 标识"), TuplesKt.to("template", CollectionsKt__CollectionsKt.arrayListOf(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("key", ProfileManager.VERSION), TuplesKt.to("consecutive_chat_level", "closeFriend"))))};
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("group_popup_title", C1740710vI2.LIZJ().getString(R.string.__res_0x7f113c98)), TuplesKt.to("group_days_limit", "3"), TuplesKt.to("group_min_member_limit", "3"), TuplesKt.to("group_popup_subtitle", MapsKt__MapsKt.mutableMapOf(pairArr)), TuplesKt.to("group_popup_title_purple", MapsKt__MapsKt.mutableMapOf(pairArr2)), TuplesKt.to("group_popup_subtitle_purple", MapsKt__MapsKt.mutableMapOf(pairArr3)), TuplesKt.to("group_popup_title_blue", MapsKt__MapsKt.mutableMapOf(pairArr4)), TuplesKt.to("group_popup_subtitle_blue", MapsKt__MapsKt.mutableMapOf(pairArr5)), TuplesKt.to("popup_title", C1740710vI2.LIZJ().getString(R.string.__res_0x7f113c98)), TuplesKt.to("popup_subtitle", C1740710vI2.LIZJ().getString(R.string.__res_0x7f113c96)), TuplesKt.to("popup_title_recovery", MapsKt__MapsKt.mutableMapOf(pairArr6)), TuplesKt.to("popup_subtitle_recovery", MapsKt__MapsKt.mutableMapOf(pairArr7)), TuplesKt.to("chat_tab", C1740710vI2.LIZJ().getString(R.string.__res_0x7f113c9c)), TuplesKt.to("msg_navi", C1740710vI2.LIZJ().getString(R.string.__res_0x7f113c92)), TuplesKt.to("popup_title_purple", MapsKt__MapsKt.mutableMapOf(pairArr8)), TuplesKt.to("popup_subtitle_purple", MapsKt__MapsKt.mutableMapOf(pairArr9)), TuplesKt.to("popup_title_blue", MapsKt__MapsKt.mutableMapOf(pairArr10)), TuplesKt.to("popup_subtitle_blue", MapsKt__MapsKt.mutableMapOf(pairArr11)), TuplesKt.to("popup_title_gold", MapsKt__MapsKt.mutableMapOf(pairArr12)), TuplesKt.to("popup_subtitle_gold", MapsKt__MapsKt.mutableMapOf(pairArr13)), TuplesKt.to("popup_title_green", MapsKt__MapsKt.mutableMapOf(pairArr14)), TuplesKt.to("popup_subtitle_green", MapsKt__MapsKt.mutableMapOf(pairArr15)), TuplesKt.to("group_popup_title_green", MapsKt__MapsKt.mutableMapOf(pairArr16)), TuplesKt.to("group_popup_subtitle_green", MapsKt__MapsKt.mutableMapOf(pairArr17)), TuplesKt.to("popup_title_closeFriend", MapsKt__MapsKt.mutableMapOf(pairArr18)), TuplesKt.to("popup_subtitle_closeFriend", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushMessage.KEY_TITLE, platformAbility.getBrand().getString("完成密友{social_brand}内的互动，当天可解锁密友 [[1]] 标志", platformAbility.getBrand().getDefaultMapForMoment())), TuplesKt.to("template", CollectionsKt__CollectionsKt.arrayListOf(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("key", ProfileManager.VERSION), TuplesKt.to("consecutive_chat_level", "closeFriend")))))), TuplesKt.to("card_config", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("achievement_schema", "aweme://hunter_popup/?channel=im_flame_reactlynx&bundle=react_popup_fire_achievement/template.js&dynamic=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fim%2Fresource%2Fim_flame_reactlynx%2Freact_popup_fire_achievement%2Ftemplate.js&enable_prefetch=1&enter_from=chat"), TuplesKt.to(LiveAudienceAvatarConfig.DEFAULT, MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushMessage.KEY_TITLE, C1740710vI2.LIZJ().getString(R.string.__res_0x7f11457f)), TuplesKt.to("subtitle", C1740710vI2.LIZJ().getString(R.string.__res_0x7f11457e)), TuplesKt.to("disable_anchor", ProfileManager.VERSION))), TuplesKt.to("normal_simplified", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushMessage.KEY_TITLE, C1740710vI2.LIZJ().getString(R.string.__res_0x7f11457d)), TuplesKt.to("disable_anchor", ProfileManager.VERSION))), TuplesKt.to("purple", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushMessage.KEY_TITLE, C1740710vI2.LIZJ().getString(R.string.__res_0x7f114582)), TuplesKt.to("subtitle", C1740710vI2.LIZJ().getString(R.string.__res_0x7f114581)))), TuplesKt.to("purple_simplified", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushMessage.KEY_TITLE, C1740710vI2.LIZJ().getString(R.string.__res_0x7f114580)))), TuplesKt.to("green", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushMessage.KEY_TITLE, C1740710vI2.LIZJ().getString(R.string.__res_0x7f114576)), TuplesKt.to("subtitle", C1740710vI2.LIZJ().getString(R.string.__res_0x7f114575)))), TuplesKt.to("green_simplified", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushMessage.KEY_TITLE, C1740710vI2.LIZJ().getString(R.string.__res_0x7f114574)))), TuplesKt.to("recovery", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushMessage.KEY_TITLE, C1740710vI2.LIZJ().getString(R.string.__res_0x7f11458d)), TuplesKt.to("subtitle", C1740710vI2.LIZJ().getString(R.string.__res_0x7f11458c)), TuplesKt.to("button", C1740710vI2.LIZJ().getString(R.string.__res_0x7f113d9c)), TuplesKt.to("disable_anchor", ProfileManager.VERSION))), TuplesKt.to("recovery_simplified", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushMessage.KEY_TITLE, C1740710vI2.LIZJ().getString(R.string.__res_0x7f11458b)), TuplesKt.to("button", C1740710vI2.LIZJ().getString(R.string.__res_0x7f113d9c)), TuplesKt.to("disable_anchor", ProfileManager.VERSION))), TuplesKt.to("closeFriend", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushMessage.KEY_TITLE, platformAbility.getBrand().getString(R.string.__res_0x7f114572, platformAbility.getBrand().getDefaultMapForMoment())), TuplesKt.to("subtitle", C1740710vI2.LIZJ().getString(R.string.__res_0x7f114571)))), TuplesKt.to("closeFriend_simplified", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushMessage.KEY_TITLE, platformAbility.getBrand().getString(R.string.__res_0x7f114570, platformAbility.getBrand().getDefaultMapForMoment())))), TuplesKt.to("specialNewYearDay2024", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushMessage.KEY_TITLE, C1740710vI2.LIZJ().getString(R.string.__res_0x7f11457b)), TuplesKt.to("subtitle", C1740710vI2.LIZJ().getString(R.string.__res_0x7f11457a)))), TuplesKt.to("single_blue", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushMessage.KEY_TITLE, C1740710vI2.LIZJ().getString(R.string.__res_0x7f11458f)), TuplesKt.to("subtitle", C1740710vI2.LIZJ().getString(R.string.__res_0x7f11456b)))), TuplesKt.to("single_blue_simplified", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushMessage.KEY_TITLE, C1740710vI2.LIZJ().getString(R.string.__res_0x7f11458e)))), TuplesKt.to("group_blue", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushMessage.KEY_TITLE, C1740710vI2.LIZJ().getString(R.string.__res_0x7f114578)), TuplesKt.to("subtitle", C1740710vI2.LIZJ().getString(R.string.__res_0x7f11456b)))), TuplesKt.to("group_blue_simplified", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushMessage.KEY_TITLE, C1740710vI2.LIZJ().getString(R.string.__res_0x7f114577)))), TuplesKt.to("specialSpringFestival2024_emoji", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushMessage.KEY_TITLE, C1740710vI2.LIZJ().getString(R.string.__res_0x7f114592)), TuplesKt.to("subtitle", C1740710vI2.LIZJ().getString(R.string.__res_0x7f114590)))), TuplesKt.to("specialSpringFestival2024_voip", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushMessage.KEY_TITLE, C1740710vI2.LIZJ().getString(R.string.__res_0x7f114592)), TuplesKt.to("subtitle", C1740710vI2.LIZJ().getString(R.string.__res_0x7f114593)))), TuplesKt.to("specialSpringFestival2024_pic", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushMessage.KEY_TITLE, C1740710vI2.LIZJ().getString(R.string.__res_0x7f114592)), TuplesKt.to("subtitle", C1740710vI2.LIZJ().getString(R.string.__res_0x7f114591)))), TuplesKt.to("pet_elf_invite_config", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("pet_elf_notice_title", C1740710vI2.LIZJ().getString(R.string.__res_0x7f114626)), TuplesKt.to("pet_elf_notice_sub_title", C1740710vI2.LIZJ().getString(R.string.__res_0x7f114625)), TuplesKt.to("pet_elf_notice_button", C1740710vI2.LIZJ().getString(R.string.__res_0x7f114624)), TuplesKt.to("pet_elf_notice_head_url", "https://p9.douyinpic.com/aweme-client-static-resource/incentive_red_packet.png~tplv-obj.image"), TuplesKt.to("pet_elf_notice_schema", "aweme://hunter_popup/?channel=im_flame_reactlynx&bundle=react_popup_pet_elf_invite/template.js&dynamic=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fim%2Fresource%2Fim_flame_reactlynx%2Freact_popup_pet_elf_invite%2Ftemplate.js&enable_prefetch=1&enable_canvas=1"))), TuplesKt.to("pet_elf_grow_up_config", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("101", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("pet_elf_notice_title", C1740710vI2.LIZJ().getString(R.string.__res_0x7f11461d)), TuplesKt.to("pet_elf_notice_sub_title", C1740710vI2.LIZJ().getString(R.string.__res_0x7f11461c)), TuplesKt.to("pet_elf_notice_button", C1740710vI2.LIZJ().getString(R.string.__res_0x7f11461b)), TuplesKt.to("pet_elf_notice_head_url", "https://p9.douyinpic.com/aweme-client-static-resource/incentive_red_packet.png~tplv-obj.image"), TuplesKt.to("pet_elf_notice_schema", "aweme://hunter_popup/?channel=im_flame_reactlynx&bundle=react_popup_pet_elf_invite/template.js&dynamic=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fim%2Fresource%2Fim_flame_reactlynx%2Freact_popup_pet_elf_invite%2Ftemplate.js&enable_prefetch=1&enable_canvas=1"))))), TuplesKt.to("pet_elf_grow_up_config_simplified", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("101", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("pet_elf_notice_title", C1740710vI2.LIZJ().getString(R.string.__res_0x7f11461e)), TuplesKt.to("pet_elf_notice_head_url", "https://lf3-static.bytednsdoc.com/obj/eden-cn/gkseh7nuhboghkbps/xiaohuorennew.png"), TuplesKt.to("pet_elf_notice_schema", "aweme://hunter_popup/?channel=im_flame_reactlynx&bundle=react_popup_pet_elf_invite/template.js&dynamic=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fim%2Fresource%2Fim_flame_reactlynx%2Freact_popup_pet_elf_invite%2Ftemplate.js&enable_prefetch=1&enable_canvas=1"))))))));
        LIZIZ = LazyKt__LazyJVMKt.lazy((IMChatMilestoneSetting$VALUE$2) new Function0<Map<String, ? extends Object>>() { // from class: com.ss.android.ugc.aweme.im.sdk.abtest.IMChatMilestoneSetting$VALUE$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<String, ? extends Object> invoke() {
                try {
                    SettingsManager settingsManager = SettingsManager.getInstance();
                    Map<String, ? extends Object> map = IMChatMilestoneSetting.LIZ;
                    Map<String, ? extends Object> map2 = (Map) settingsManager.getValueSafely("im_consecutive_chat", Map.class, map);
                    if (map2 != null) {
                        return map2;
                    }
                    return map;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ab.IMChatMilestoneSetting$VALUE$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    C559630LqQ.LJI(e, false, false, 12);
                    return IMChatMilestoneSetting.LIZ;
                }
            }
        });
    }

    public static Object LJ() {
        Object obj = ((Map) LIZIZ.getValue()).get("card_config");
        if (obj == null) {
            return LIZ.get("card_config");
        }
        return obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005e A[PHI: r3
      0x005e: PHI (r3v3 java.lang.Object) = (r3v2 java.lang.Object), (r3v6 java.lang.Object) binds: [B:16:0x0047, B:18:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LJFF(java.util.Map r12) {
        /*
            if (r12 == 0) goto L93
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            int r0 = r12.size()
            int r0 = kotlin.collections.MapsKt.mapCapacity(r0)
            r1.<init>(r0)
            java.util.Set r0 = r12.entrySet()
            java.util.Iterator r6 = r0.iterator()
        L17:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L97
            java.lang.Object r0 = r6.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r2 = r0.getKey()
            java.lang.Object r7 = r0.getValue()
            boolean r0 = r7 instanceof java.lang.String
            r12 = 0
            if (r0 == 0) goto L83
            java.lang.String r7 = (java.lang.String) r7
            if (r7 != 0) goto L3b
            java.lang.String r3 = ""
        L36:
            r7 = r3
        L37:
            r1.put(r2, r7)
            goto L17
        L3b:
            r3 = r7
            r5 = 2
            r4 = 1
            r10 = 0
            if (r7 == 0) goto L36
            java.lang.String r0 = "日常"
            boolean r0 = kotlin.text.StringsKt.contains$default(r7, r0, r10, r5, r12)
            if (r0 != r4) goto L5e
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0MdG r3 = r0.getBrand()
            java.lang.String r8 = "日常"
            java.lang.String r9 = "{social_brand}"
            r11 = 4
            java.lang.String r0 = kotlin.text.StringsKt.replace$default(r7, r8, r9, r10, r11, r12)
            java.lang.String r3 = r3.getString(r0, r12)
            if (r7 == 0) goto L36
        L5e:
            java.lang.String r0 = "时刻"
            boolean r0 = kotlin.text.StringsKt.contains$default(r7, r0, r10, r5, r12)
            if (r0 != r4) goto L36
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0MdG r4 = r0.getBrand()
            java.lang.String r8 = "时刻"
            java.lang.String r9 = "{social_brand}"
            r11 = 4
            r12 = 0
            java.lang.String r3 = kotlin.text.StringsKt.replace$default(r7, r8, r9, r10, r11, r12)
            X.0MdG r0 = r0.getBrand()
            java.util.Map r0 = r0.getDefaultMapForMoment()
            java.lang.String r7 = r4.getString(r3, r0)
            goto L37
        L83:
            boolean r0 = r7 instanceof java.util.Map
            if (r0 == 0) goto L37
            r0 = r7
            java.util.Map r0 = (java.util.Map) r0
            if (r0 == 0) goto L37
            java.util.Map r3 = LJFF(r0)
            if (r3 != 0) goto L36
            goto L37
        L93:
            java.util.Map r1 = kotlin.collections.MapsKt.emptyMap()
        L97:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.abtest.IMChatMilestoneSetting.LJFF(java.util.Map):java.util.Map");
    }

    public static String LIZIZ(String str, boolean z) {
        if (str == null) {
            String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1148d2);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        Map mapLIZLLL = LIZLLL(str, z, false);
        if (mapLIZLLL != null) {
            String str2 = (String) mapLIZLLL.get("button");
            if (str2 == null) {
                String string2 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1148d2);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return string2;
            }
            return str2;
        }
        String string3 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1148d2);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return string3;
    }

    public static String LIZ(String str, boolean z) {
        boolean zAreEqual;
        String str2;
        Map mapLIZLLL = LIZLLL(str, z, false);
        if (mapLIZLLL != null) {
            zAreEqual = Intrinsics.areEqual(mapLIZLLL.get("disable_anchor"), ProfileManager.VERSION);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual || Intrinsics.areEqual(str, LiveAudienceAvatarConfig.DEFAULT)) {
            return null;
        }
        if (str == null) {
            str = "";
        } else {
            Map mapLIZLLL2 = LIZLLL(str, z, false);
            if (mapLIZLLL2 != null && (str2 = (String) mapLIZLLL2.get("level_remap")) != null) {
                str = str2;
            }
        }
        if (str.length() == 0) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("&anchor_key=");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static String LIZJ(String str, boolean z, boolean z2) {
        Map mapLIZLLL;
        String str2;
        if (str == null || (mapLIZLLL = LIZLLL(str, z, z2)) == null || (str2 = (String) mapLIZLLL.get(MiPushMessage.KEY_TITLE)) == null) {
            return "";
        }
        return str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LIZLLL(java.lang.String r7, boolean r8, boolean r9) {
        /*
            r6 = 0
            if (r7 != 0) goto L4
            return r6
        L4:
            if (r9 != 0) goto Lc4
            java.lang.String r4 = "_simplified"
        L8:
            java.lang.Object r5 = LJ()
            boolean r0 = kotlin.jvm.internal.TypeIntrinsics.isMutableMap(r5)
            if (r0 == 0) goto Lc1
            java.util.Map r5 = (java.util.Map) r5
        L14:
            java.util.Map<java.lang.String, java.lang.Object> r1 = com.ss.android.ugc.aweme.im.sdk.abtest.IMChatMilestoneSetting.LIZ
            java.lang.String r0 = "card_config"
            java.lang.Object r3 = r1.get(r0)
            boolean r0 = kotlin.jvm.internal.TypeIntrinsics.isMutableMap(r3)
            if (r0 == 0) goto L26
            java.util.Map r3 = (java.util.Map) r3
            if (r3 != 0) goto L2b
        L26:
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
        L2b:
            if (r5 == 0) goto Lbf
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r7)
            r0.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            java.lang.Object r2 = r5.get(r0)
            if (r2 != 0) goto L53
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r7)
            r0.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            java.lang.Object r2 = r3.get(r0)
        L53:
            boolean r0 = kotlin.jvm.internal.TypeIntrinsics.isMutableMap(r2)
            if (r0 == 0) goto L5d
            java.util.Map r2 = (java.util.Map) r2
            if (r2 != 0) goto L9d
        L5d:
            if (r8 == 0) goto Lae
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "group_"
            r1.append(r0)
            r1.append(r7)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L6f:
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r1)
            r0.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            java.lang.Object r2 = r5.get(r0)
            if (r2 != 0) goto L95
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r1)
            r0.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            java.lang.Object r2 = r3.get(r0)
        L95:
            boolean r0 = kotlin.jvm.internal.TypeIntrinsics.isMutableMap(r2)
            if (r0 == 0) goto Lbf
            java.util.Map r2 = (java.util.Map) r2
        L9d:
            java.util.Map r0 = LJFF(r2)
            java.util.Map r1 = kotlin.collections.MapsKt.toMutableMap(r0)
            boolean r0 = kotlin.jvm.internal.TypeIntrinsics.isMutableMap(r1)
            if (r0 == 0) goto Lc8
            if (r1 == 0) goto Lc8
            return r1
        Lae:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "single_"
            r1.append(r0)
            r1.append(r7)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L6f
        Lbf:
            r2 = r6
            goto L9d
        Lc1:
            r5 = r6
            goto L14
        Lc4:
            java.lang.String r4 = ""
            goto L8
        Lc8:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.abtest.IMChatMilestoneSetting.LIZLLL(java.lang.String, boolean, boolean):java.util.Map");
    }
}
