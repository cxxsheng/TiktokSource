package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob;

import X.C1231890i3M;
import X.C1252150ia2;
import X.C1BB4;
import X.C1BB9;
import X.C1BBI;
import X.C1BBR;
import X.C1BBY;
import X.C1BCM;
import X.C2018607oj;
import X.C21627819dp;
import X.C2204461B9l;
import X.C552300Leb;
import X.C921650Zyy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2page.common.mob.Constants$C2CardShowType;
import com.ss.android.ugc.aweme.c2page.common.mob.Constants$PlaceholderFailedReason;
import com.ss.android.ugc.aweme.c2page.common.mob.Constants$PlaceholderSuccessReason;
import com.ss.android.ugc.aweme.c2page.common.mob.dispatcher.C2MobEventName;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.card.CardConfig;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hotsoon.feed.ab.HotsoonC2ReplaceExp;
import com.ss.android.ugc.aweme.hotsoon.feed.ab.HotsoonLiveShowFixExp;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.CommonReasonInfo;
import com.ss.ugc.aweme.FallCardStruct;
import com.ss.ugc.aweme.SpecialImageStruct;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MobEventsKt {
    public static final void LJIILJJIL(C1BBI ctx) {
        Aweme aweme;
        C921650Zyy c921650Zyy;
        C1BB4 c1bb4;
        C2018607oj c2018607oj;
        Function2<String, Function2<? super String, ? super String, Unit>, Unit> function2;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if ((!Intrinsics.areEqual(ctx.LJI.getEventType(), "homepage_video_hotsoon") || !((Boolean) HotsoonLiveShowFixExp.LIZ.getValue()).booleanValue() || !((Boolean) HotsoonC2ReplaceExp.LIZJ.getValue()).booleanValue()) && (aweme = ctx.LIZ) != null && aweme.getAwemeType() == 101) {
            ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL != null) {
                iLiveOuterServiceLLLLLLIL.LLIIIJ();
                c921650Zyy = C921650Zyy.LIZ;
            } else {
                c921650Zyy = null;
            }
            LiveLogParam liveLogParamLJFF = LiveLogParamUtilKt.LJFF(aweme);
            final HashMap<String, String> map = new HashMap<>();
            map.put("client_rank", String.valueOf(C1BB9.LIZ(ctx, C1BCM.LJIILLIIL(aweme))));
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            map.put("entrance_video_id", aid);
            CardConfig cardConfig = ctx.LIZIZ;
            if (cardConfig != null && (c1bb4 = cardConfig.LJIIL) != null && (c2018607oj = c1bb4.LIZJ) != null && (function2 = c2018607oj.LIZ) != null) {
                function2.invoke(ctx.LIZJ, new Function2<String, String, Unit>() { // from class: com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt$c2MobLiveShow$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
                        String key = str;
                        String str3 = str2;
                        Intrinsics.checkNotNullParameter(key, "key");
                        if (str3 == null) {
                            map.remove(key);
                        } else {
                            map.put(key, str3);
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
            liveLogParamLJFF.LIZIZ = "double_cover";
            liveLogParamLJFF.LIZ = ctx.LJI.getEventType();
            liveLogParamLJFF.LJ = "click";
            Map<String, String> mapLIZ = ctx.LJI.LIZ().LIZ(C2MobEventName.LIVE_SDK_LIVE_SHOW, null);
            if (mapLIZ == null) {
                mapLIZ = MapsKt__MapsKt.emptyMap();
            }
            map.putAll(mapLIZ);
            liveLogParamLJFF.LJII = map;
            if (c921650Zyy != null) {
                c921650Zyy.LIZJ(liveLogParamLJFF);
            }
        }
    }

    public static final void LIZIZ(EventMapBuilder eventMapBuilder, Aweme aweme) {
        boolean z;
        if (C1BCM.LJI(aweme)) {
            z = true;
        } else {
            z = false;
        }
        if (!z && !C1BCM.LJIILL(aweme)) {
            eventMapBuilder.appendParam("is_issue_from_single", 0);
        } else {
            eventMapBuilder.appendParam("is_issue_from_single", 1);
        }
    }

    public static final void LIZJ(EventMapBuilder eventMapBuilder, Aweme aweme) {
        SpecialImageStruct specialImageStruct;
        int i = 0;
        if (AwemeUtilKt.isFromNotes(aweme) && (specialImageStruct = aweme.specialImageInfo) != null && specialImageStruct.imageType == 4) {
            i = 1;
        }
        eventMapBuilder.appendParam("is_life_item", i);
    }

    public static final void LIZLLL(EventMapBuilder eventMapBuilder, Aweme aweme) {
        if (C1BCM.LJI(aweme) && C1BCM.LJII(aweme)) {
            eventMapBuilder.appendParam("cover_play_type", "cover_auto_play");
        }
    }

    public static final void LJ(EventMapBuilder eventMapBuilder, Aweme aweme) {
        if (C1BCM.LJI(aweme)) {
            Intrinsics.checkNotNullParameter(aweme, "<this>");
            Boolean bool = (Boolean) aweme.getOtherParam("C2_PLAYABLE_CARD_MARKED_NORMAL");
            if (bool != null && bool.booleanValue()) {
                return;
            }
            eventMapBuilder.appendParam("cover_play_type", "cover_auto_play");
        }
    }

    public static final void LJFF(EventMapBuilder eventMapBuilder, Aweme aweme) {
        CommonReasonInfo commonReasonInfo;
        List<CommonReasonInfo> listLJIIIIZZ = C1BCM.LJIIIIZZ(aweme);
        String str = null;
        if (listLJIIIIZZ != null) {
            commonReasonInfo = (CommonReasonInfo) CollectionsKt___CollectionsKt.first((List) listLJIIIIZZ);
        } else {
            commonReasonInfo = null;
        }
        if (commonReasonInfo != null) {
            eventMapBuilder.appendParam("recommend_type", commonReasonInfo.getId());
            return;
        }
        FallCardStruct fallCardStruct = aweme.fallCardStruct;
        if (fallCardStruct != null) {
            str = fallCardStruct.recommendReason;
        }
        User author = aweme.getAuthor();
        if (!Intrinsics.areEqual(str, "猜你想看") && !Intrinsics.areEqual(str, "猜你喜欢")) {
            if (author != null) {
                if (author.getFollowStatus() == 2) {
                    eventMapBuilder.appendParam("recommend_type", "friend");
                    return;
                } else if (author.getFollowStatus() == 1) {
                    eventMapBuilder.appendParam("recommend_type", "following");
                    return;
                }
            }
            if (C1231890i3M.LIZ(aweme) == null) {
                return;
            }
            eventMapBuilder.appendParam("recommend_type", "hotlist");
            return;
        }
        eventMapBuilder.appendParam("recommend_type", "recommend");
    }

    public static final void LJI(EventMapBuilder eventMapBuilder, Aweme aweme) {
        if (!Intrinsics.areEqual(C1BCM.LIZLLL(aweme), Constants$C2CardShowType.NEW_LOAD.getType())) {
            eventMapBuilder.appendParam("show_type", C1BCM.LIZLLL(aweme));
            return;
        }
        if (C1BCM.LJI(aweme)) {
            C1BCM.LJIJI(aweme, Constants$C2CardShowType.HOT_INHERITANCE.getType());
        } else if (C1BCM.LJIJ(aweme)) {
            C1BCM.LJIJI(aweme, Constants$C2CardShowType.CACHE_BEFORE_REFRESH.getType());
        } else if (C1BCM.LJIILL(aweme)) {
            C1BCM.LJIJI(aweme, Constants$C2CardShowType.HOT_ITEM_PLACEHOLDER.getType());
        } else if (C1BCM.LJIIZILJ(aweme)) {
            C1BCM.LJIJI(aweme, Constants$C2CardShowType.OUT_OF_TIME_REFRESH.getType());
        }
        eventMapBuilder.appendParam("show_type", C1BCM.LIZLLL(aweme));
    }

    public static final void LJIIL(C1BBY pageMobInfo, Constants$PlaceholderFailedReason reason) {
        Intrinsics.checkNotNullParameter(pageMobInfo, "pageMobInfo");
        Intrinsics.checkNotNullParameter(reason, "reason");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        C1BBR.LIZIZ(eventMapBuilderNewBuilder, pageMobInfo);
        eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, reason.name());
        C1252150ia2.LIZ(AppContextManager.INSTANCE.getApplicationContext());
        eventMapBuilderNewBuilder.appendParam("is_new", C1252150ia2.LIZ ? 1 : 0);
        C21627819dp c21627819dp = C21627819dp.LIZ;
        String eventType = pageMobInfo.getEventType();
        c21627819dp.getClass();
        eventMapBuilderNewBuilder.appendParam("is_double_column_new", C21627819dp.LIZ(eventType) ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("placeholder_failed", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "c2MobFirstPlaceHolderFailed", "(Lcom/ss/android/ugc/aweme/c2page/common/newarchitecture/mob/PageMobInfo;Lcom/ss/android/ugc/aweme/c2page/common/mob/Constants$PlaceholderFailedReason;)V", ProfileManager.VERSION);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIIJJI(X.C1BBI r16, int r17) {
        /*
            java.lang.String r0 = "ctx"
            r2 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            X.1BBY r0 = r2.LJI
            java.lang.String r1 = r0.getEventType()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r17)
            X.1BBY r0 = r2.LJI
            X.1BCP r0 = r0.LIZJ()
            java.lang.String r6 = r0.LIZIZ
            java.lang.String r3 = ""
            if (r6 != 0) goto L1e
            r6 = r3
        L1e:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.LIZ
            r4 = 0
            if (r0 == 0) goto Ld6
            boolean r9 = X.C1BCM.LJIJ(r0)
        L27:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.LIZ
            if (r0 == 0) goto Ld3
            boolean r8 = X.C1BCM.LJIILL(r0)
        L2f:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.LIZ
            if (r0 == 0) goto Ld0
            boolean r7 = X.C1BCM.LJIILIIL(r0)
        L37:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.LIZ
            if (r0 == 0) goto L3f
            java.lang.String r3 = X.C552300Leb.LIZ(r0)
        L3f:
            java.lang.String r0 = "enterFrom"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "requestMethod"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r11 = "double_column_cover_status"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "enter_from"
            r2.appendParam(r0, r1)
            int r1 = r6.hashCode()
            r0 = -776768396(0xffffffffd1b37474, float:-9.6344113E10)
            java.lang.String r5 = "click_xtab"
            if (r1 == r0) goto Lc7
            r0 = -55450087(0xfffffffffcb1e619, float:-7.389628E36)
            if (r1 == r0) goto Lbd
            r0 = 938846222(0x37f5a80e, float:2.9284533E-5)
            if (r1 != r0) goto L71
            java.lang.String r0 = "click_home_view"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto Lce
        L71:
            r1 = 1
        L72:
            java.lang.String r0 = "entrance"
            r2.appendParam(r0, r1)
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r5)
            java.lang.String r0 = "is_first_click_view"
            r2.appendParam(r0, r1)
            if (r10 == 0) goto L86
            int r4 = r10.intValue()
        L86:
            java.lang.String r0 = "cover_status"
            r2.appendParam(r0, r4)
            java.lang.String r1 = "is_from_cache"
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r9)
            r2.appendParam(r1, r0)
            java.lang.String r1 = "is_from_single_feed"
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r8)
            r2.appendParam(r1, r0)
            java.lang.String r1 = "is_first_refresh"
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r7)
            r2.appendParam(r1, r0)
            java.lang.String r0 = "request_method"
            r2.appendParam(r0, r3)
            java.util.Map r12 = r2.builder()
            java.lang.String r13 = "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt"
            java.lang.String r14 = "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt"
            java.lang.String r15 = "c2MobCoverStatus"
            java.lang.String r16 = "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ZZZLjava/lang/String;)V"
            java.lang.String r17 = "1"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r11, r12, r13, r14, r15, r16, r17)
            return
        Lbd:
            java.lang.String r0 = "default_landing"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L71
            r1 = 2
            goto L72
        Lc7:
            boolean r0 = r6.equals(r5)
            if (r0 != 0) goto Lce
            goto L71
        Lce:
            r1 = 3
            goto L72
        Ld0:
            r7 = 0
            goto L37
        Ld3:
            r8 = 0
            goto L2f
        Ld6:
            r9 = 0
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt.LJIIJJI(X.1BBI, int):void");
    }

    public static final void LIZ(Aweme aweme, String str, EventMapBuilder eventMapBuilder) {
        if (Intrinsics.areEqual(str, "homepage_square")) {
            String desc = aweme.previewTitle;
            if (desc == null) {
                desc = aweme.getDesc();
            }
            Map<?, ?> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("text", desc));
            AhaUtil.Companion.getClass();
            eventMapBuilder.appendParam("cover_details", Json.INSTANCE.map2json(mapMapOf));
        }
    }

    public static final void LJIIIIZZ(String eventName, C1BBI ctx, Map<String, String> extra) {
        String str;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Aweme aweme = ctx.LIZ;
        if (aweme == null) {
            return;
        }
        boolean zLJIJ = C1BCM.LJIJ(aweme);
        String str2 = ProfileManager.VERSION;
        if (!zLJIJ) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        if (!C1BCM.LJIILL(aweme)) {
            str2 = "0";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        C1BBR.LIZ(eventMapBuilderNewBuilder, ctx);
        eventMapBuilderNewBuilder.appendParam("client_rank", C1BB9.LIZ(ctx, C1BCM.LJIILLIIL(aweme)));
        eventMapBuilderNewBuilder.appendParam("card_type", C1BB9.LIZIZ(ctx.LIZJ));
        eventMapBuilderNewBuilder.appendParam("is_from_cache", str);
        eventMapBuilderNewBuilder.appendParam("is_from_single_feed", str2);
        LJFF(eventMapBuilderNewBuilder, aweme);
        LJI(eventMapBuilderNewBuilder, aweme);
        LIZLLL(eventMapBuilderNewBuilder, aweme);
        C1BBR.LIZJ(eventMapBuilderNewBuilder, ctx);
        LIZ(aweme, ctx.LJI.getEventType(), eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam(extra);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "c2MobClientCommonEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/c2page/common/newarchitecture/mob/CardMobInfo;Ljava/util/Map;)V", ProfileManager.VERSION);
    }

    public static final void LJII(C1BBI ctx, C2204461B9l c2204461B9l, Map<String, String> extra) {
        Aweme aweme;
        String str;
        String str2;
        int i;
        String str3;
        String str4;
        String str5;
        Boolean bool;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (ctx.LJI.LIZ().LIZ.LIZLLL("feed_client_show", ctx) || (aweme = ctx.LIZ) == null) {
            return;
        }
        String str6 = "0";
        if (!C1BCM.LJIJ(aweme)) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        if (!C1BCM.LJIILL(aweme)) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        C1BBR.LIZ(eventMapBuilderNewBuilder, ctx);
        eventMapBuilderNewBuilder.appendParam("client_rank", C1BB9.LIZ(ctx, C1BCM.LJIILLIIL(aweme)));
        eventMapBuilderNewBuilder.appendParam("card_type", C1BB9.LIZIZ(ctx.LIZJ));
        eventMapBuilderNewBuilder.appendParam("is_from_cache", str);
        eventMapBuilderNewBuilder.appendParam("is_from_single_feed", str2);
        if (c2204461B9l != null) {
            i = c2204461B9l.LIZ;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("cut_type", i);
        eventMapBuilderNewBuilder.appendParam("is_cut", 0);
        if (!C1BCM.LJI(aweme)) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_from_c2_playable", str3);
        FallCardStruct fallCardStruct = aweme.fallCardStruct;
        if (fallCardStruct == null || !fallCardStruct.isTidy) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_tidy", str4);
        if (!C1BCM.LJIILIIL(aweme)) {
            str5 = "0";
        } else {
            str5 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_first_refresh", str5);
        if (aweme.isC2RecallCard) {
            str6 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_history_refresh", str6);
        LJFF(eventMapBuilderNewBuilder, aweme);
        LJI(eventMapBuilderNewBuilder, aweme);
        LIZLLL(eventMapBuilderNewBuilder, aweme);
        C1BBR.LIZJ(eventMapBuilderNewBuilder, ctx);
        LIZ(aweme, ctx.LJI.getEventType(), eventMapBuilderNewBuilder);
        LIZIZ(eventMapBuilderNewBuilder, aweme);
        LIZJ(eventMapBuilderNewBuilder, aweme);
        eventMapBuilderNewBuilder.appendParam(extra);
        eventMapBuilderNewBuilder.appendParam("list_req_cnt", C1BCM.LJFF(aweme));
        eventMapBuilderNewBuilder.appendParam(ctx.LJI.LIZ().LIZ(C2MobEventName.FEED_CLIENT_CLICK, ctx));
        Aweme aweme2 = ctx.LIZ;
        if (aweme2 != null && (bool = (Boolean) aweme2.getOtherParam("IS_FROM_PREVIEW_DIRECT_CLICK")) != null && bool.booleanValue()) {
            eventMapBuilderNewBuilder.appendParam("is_direct_click", ProfileManager.VERSION);
            Aweme aweme3 = ctx.LIZ;
            if (aweme3 != null) {
                aweme3.putOtherParams("IS_FROM_PREVIEW_DIRECT_CLICK", Boolean.FALSE);
            }
        }
        String enterFrom = ctx.LJI.getEventType();
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_client_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "c2MobClientClick", "(Lcom/ss/android/ugc/aweme/c2page/common/newarchitecture/mob/CardMobInfo;Lcom/ss/android/ugc/aweme/image/CoverCutInfo;Ljava/util/Map;)V", ProfileManager.VERSION);
    }

    public static final void LJIIIZ(C1BBI ctx, C2204461B9l c2204461B9l, boolean z) {
        Aweme aweme;
        String str;
        String str2;
        int i;
        String str3;
        String str4;
        String str5;
        Boolean bool;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (ctx.LJI.LIZ().LIZ.LIZLLL("feed_client_show", ctx) || (aweme = ctx.LIZ) == null) {
            return;
        }
        String str6 = "0";
        if (!C1BCM.LJIJ(aweme)) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        if (!C1BCM.LJIILL(aweme)) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        if (z) {
            LJIILJJIL(ctx);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        C1BBR.LIZ(eventMapBuilderNewBuilder, ctx);
        eventMapBuilderNewBuilder.appendParam("client_rank", C1BB9.LIZ(ctx, C1BCM.LJIILLIIL(aweme)));
        eventMapBuilderNewBuilder.appendParam("is_from_cache", str);
        eventMapBuilderNewBuilder.appendParam("is_from_single_feed", str2);
        if (c2204461B9l != null) {
            i = c2204461B9l.LIZ;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("cut_type", i);
        eventMapBuilderNewBuilder.appendParam("is_cut", 0);
        eventMapBuilderNewBuilder.appendParam("card_type", C1BB9.LIZIZ(ctx.LIZJ));
        if (!C1BCM.LJI(aweme)) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_from_c2_playable", str3);
        FallCardStruct fallCardStruct = aweme.fallCardStruct;
        if (fallCardStruct == null || !fallCardStruct.isTidy) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_tidy", str4);
        if (!C1BCM.LJIILIIL(aweme)) {
            str5 = "0";
        } else {
            str5 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_first_refresh", str5);
        if (aweme.isC2RecallCard) {
            str6 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_history_refresh", str6);
        LJFF(eventMapBuilderNewBuilder, aweme);
        LJI(eventMapBuilderNewBuilder, aweme);
        LJ(eventMapBuilderNewBuilder, aweme);
        eventMapBuilderNewBuilder.appendParam("is_cut", 0);
        if (StringExtKt.isNotNullOrEmpty(C1BCM.LJ(aweme))) {
            eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, C1BCM.LJ(aweme));
        }
        Long lValueOf = Long.valueOf(C552300Leb.LIZIZ(aweme));
        if (lValueOf.longValue() > 0) {
            eventMapBuilderNewBuilder.appendParam("from_response_duration", System.currentTimeMillis() - lValueOf.longValue());
        }
        C1BBR.LIZJ(eventMapBuilderNewBuilder, ctx);
        LIZ(aweme, ctx.LJI.getEventType(), eventMapBuilderNewBuilder);
        LIZIZ(eventMapBuilderNewBuilder, aweme);
        LIZJ(eventMapBuilderNewBuilder, aweme);
        eventMapBuilderNewBuilder.appendParam("list_req_cnt", C1BCM.LJFF(aweme));
        eventMapBuilderNewBuilder.appendParam(ctx.LJI.LIZ().LIZ(C2MobEventName.FEED_CLIENT_SHOW, ctx));
        Aweme aweme2 = ctx.LIZ;
        if (aweme2 != null && (bool = (Boolean) aweme2.getOtherParam("IS_FROM_PREVIEW_DIRECT_ENTER")) != null && bool.booleanValue()) {
            eventMapBuilderNewBuilder.appendParam("is_direct_click", ProfileManager.VERSION);
            Aweme aweme3 = ctx.LIZ;
            if (aweme3 != null) {
                C1BCM.LJJIII(aweme3, false);
            }
        }
        String enterFrom = ctx.LJI.getEventType();
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_client_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "c2MobClientShow", "(Lcom/ss/android/ugc/aweme/c2page/common/newarchitecture/mob/CardMobInfo;Lcom/ss/android/ugc/aweme/image/CoverCutInfo;Z)V", ProfileManager.VERSION);
    }

    public static final void LJIIJ(C1BBI ctx, ClientShowV2Type showType, String showPct, C2204461B9l c2204461B9l) {
        Aweme aweme;
        String str;
        int i;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(showType, "showType");
        Intrinsics.checkNotNullParameter(showPct, "showPct");
        if (ctx.LJI.LIZ().LIZ.LIZLLL("feed_client_show_v2", ctx) || (aweme = ctx.LIZ) == null) {
            return;
        }
        boolean zLJIJ = C1BCM.LJIJ(aweme);
        String str2 = ProfileManager.VERSION;
        if (!zLJIJ) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        if (!C1BCM.LJIILL(aweme)) {
            str2 = "0";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        C1BBR.LIZ(eventMapBuilderNewBuilder, ctx);
        eventMapBuilderNewBuilder.appendParam("client_rank", C1BB9.LIZ(ctx, C1BCM.LJIILLIIL(aweme)));
        eventMapBuilderNewBuilder.appendParam("is_from_cache", str);
        eventMapBuilderNewBuilder.appendParam("is_from_single_feed", str2);
        if (c2204461B9l != null) {
            i = c2204461B9l.LIZ;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("cut_type", i);
        eventMapBuilderNewBuilder.appendParam("is_cut", 0);
        eventMapBuilderNewBuilder.appendParam("card_type", C1BB9.LIZIZ(ctx.LIZJ));
        eventMapBuilderNewBuilder.appendParam("show_type", showType.getType());
        eventMapBuilderNewBuilder.appendParam("show_pct", showPct);
        LJFF(eventMapBuilderNewBuilder, aweme);
        LJ(eventMapBuilderNewBuilder, aweme);
        eventMapBuilderNewBuilder.appendParam("is_cut", 0);
        if (StringExtKt.isNotNullOrEmpty(C1BCM.LJ(aweme))) {
            eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, C1BCM.LJ(aweme));
        }
        Long lValueOf = Long.valueOf(C552300Leb.LIZIZ(aweme));
        if (lValueOf.longValue() > 0) {
            eventMapBuilderNewBuilder.appendParam("from_response_duration", System.currentTimeMillis() - lValueOf.longValue());
        }
        C1BBR.LIZJ(eventMapBuilderNewBuilder, ctx);
        LIZ(aweme, ctx.LJI.getEventType(), eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam(ctx.LJI.LIZ().LIZ(C2MobEventName.FEED_CLIENT_SHOW_V2, aweme));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_client_show_v2", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "c2MobClientShowV2", "(Lcom/ss/android/ugc/aweme/c2page/common/newarchitecture/mob/CardMobInfo;Lcom/ss/android/ugc/aweme/c2page/impl/newarchitecture/mob/ClientShowV2Type;Ljava/lang/String;Lcom/ss/android/ugc/aweme/image/CoverCutInfo;)V", ProfileManager.VERSION);
    }

    public static final void LJIILIIL(C1BBY pageMobInfo, Constants$PlaceholderSuccessReason reason, Long l, Boolean bool, Boolean bool2) {
        Intrinsics.checkNotNullParameter(pageMobInfo, "pageMobInfo");
        Intrinsics.checkNotNullParameter(reason, "reason");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        C1BBR.LIZIZ(eventMapBuilderNewBuilder, pageMobInfo);
        eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, reason.name());
        eventMapBuilderNewBuilder.appendParam("cache_load_time", l);
        eventMapBuilderNewBuilder.appendParam("is_multi", bool);
        eventMapBuilderNewBuilder.appendParam("is_keva", bool2);
        C1252150ia2.LIZ(AppContextManager.INSTANCE.getApplicationContext());
        eventMapBuilderNewBuilder.appendParam("is_new", C1252150ia2.LIZ ? 1 : 0);
        C21627819dp c21627819dp = C21627819dp.LIZ;
        String eventType = pageMobInfo.getEventType();
        c21627819dp.getClass();
        eventMapBuilderNewBuilder.appendParam("is_double_column_new", C21627819dp.LIZ(eventType) ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("placeholder_success", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "c2MobFirstPlaceHolderSuccess", "(Lcom/ss/android/ugc/aweme/c2page/common/newarchitecture/mob/PageMobInfo;Lcom/ss/android/ugc/aweme/c2page/common/mob/Constants$PlaceholderSuccessReason;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", ProfileManager.VERSION);
    }
}
