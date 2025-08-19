package com.ss.android.ugc.aweme.lvideo.theater.utils;

import X.C2388009Hf;
import X.C2388109Hg;
import X.C2388209Hh;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.LoadState;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.PageState;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntRecommendFeedResp;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import com.ss.ugc.aweme.LimitFreeStruct;
import com.ss.ugc.aweme.MarketingInfo;
import com.ss.ugc.aweme.PayInfo;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public final class TrackUtils {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Module {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Module[] $VALUES;
        public static final Module Banner;
        public static final Module History;
        public static final Module Hot;
        public static final Module KingKong;
        public static final Module MAIN_BANNER_V2;
        public static final Module MAIN_HISTORY_V2;
        public static final Module MAIN_HUNTER_CARD_V2;
        public static final Module MAIN_LIVE_MODULE_V2;
        public static final Module MAIN_RECOMMEND_V2;
        public static final Module Recommend;
        public final String value;

        public static EnumEntries<Module> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static Module[] values() {
            return (Module[]) $VALUES.clone();
        }

        static {
            Module module = new Module("Banner", 0, "焦点图");
            Banner = module;
            Module module2 = new Module("KingKong", 1, "金刚位");
            KingKong = module2;
            Module module3 = new Module("History", 2, "观看历史");
            History = module3;
            Module module4 = new Module("Hot", 3, "正在热播");
            Hot = module4;
            Module module5 = new Module("Recommend", 4, "更多精彩");
            Recommend = module5;
            Module module6 = new Module("MAIN_BANNER_V2", 5, "focusmap_banner");
            MAIN_BANNER_V2 = module6;
            Module module7 = new Module("MAIN_LIVE_MODULE_V2", 6, "living_zone");
            MAIN_LIVE_MODULE_V2 = module7;
            Module module8 = new Module("MAIN_HISTORY_V2", 7, "exciting_continuation");
            MAIN_HISTORY_V2 = module8;
            Module module9 = new Module("MAIN_RECOMMEND_V2", 8, "more_exciting");
            MAIN_RECOMMEND_V2 = module9;
            Module module10 = new Module("MAIN_HUNTER_CARD_V2", 9, "operation_card");
            MAIN_HUNTER_CARD_V2 = module10;
            Module[] moduleArr = {module, module2, module3, module4, module5, module6, module7, module8, module9, module10};
            $VALUES = moduleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(moduleArr);
        }

        public static Module valueOf(String str) {
            return (Module) Enum.valueOf(Module.class, str);
        }

        public Module(String str, int i, String str2) {
            this.value = str2;
        }
    }

    public static String LIZ(EntertainmentProductStruct entertainmentProductStruct) {
        MarketingInfo marketingInfo;
        LimitFreeStruct limitFreeStruct;
        if (entertainmentProductStruct != null && (marketingInfo = entertainmentProductStruct.marketInfo) != null && (limitFreeStruct = marketingInfo.limitFree) != null && limitFreeStruct.inFree) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    @Deprecated(message = "replace getFreeType(productInfo)")
    public static String LIZIZ(PayInfo payInfo) {
        Integer numValueOf;
        int i;
        JSONObject jSONObject;
        String str = null;
        if (payInfo != null) {
            numValueOf = Integer.valueOf(payInfo.payType);
        } else {
            numValueOf = null;
        }
        if (numValueOf != null && numValueOf.intValue() == 0) {
            if (payInfo != null) {
                str = payInfo.textExtra;
            }
            try {
                jSONObject = new JSONObject(str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lv.th.ut.TrackUtils", "getFreeType", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (jSONObject.has("free_type")) {
                i = JSONObjectProtectorUtils.getInt(jSONObject, "free_type");
            } else {
                i = 0;
            }
            return String.valueOf(i);
        }
        return "";
    }

    public static int LIZJ(Integer num) {
        if (num != null && num.intValue() != 0) {
            int i = 1;
            if (num != null && num.intValue() != 1 && num.intValue() != 4) {
                if (num.intValue() != 3) {
                    i = 2;
                    if (num.intValue() != 2) {
                        return 0;
                    }
                }
                return i;
            }
            return 0;
        }
        return 0;
    }

    public static void LJI(String method, LoadState state) {
        String str;
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(state, "state");
        if (state == LoadState.Loading) {
            return;
        }
        int i = C2388109Hg.LIZIZ[state.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    str = "";
                } else {
                    str = "success";
                }
            } else {
                str = "fail";
            }
        } else {
            str = "empty";
        }
        LJIILIIL(method, str);
    }

    public static void LJII(String method, PageState state) {
        String str;
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(state, "state");
        if (state != PageState.Loading && state != PageState.Refresh) {
            int i = C2388109Hg.LIZ[state.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        str = "";
                    } else {
                        str = "fail";
                    }
                } else {
                    str = "empty";
                }
            } else {
                str = "success";
            }
            LJIILIIL(method, str);
        }
    }

    public static void LJIIIIZZ(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("previous_page", str2);
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("search_entrance_style", "icon");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_search", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils", "com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils", "logSearchShow", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIILIIL(String method, String result) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(result, "result");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_theater");
        eventMapBuilderNewBuilder.appendParam("refresh_method", method);
        eventMapBuilderNewBuilder.appendParam("refresh_result", result);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("refresh_homepage_theater", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils", "com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils", "mobRefreshEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static String LJIILJJIL(String str, String fromPage) {
        Intrinsics.checkNotNullParameter(fromPage, "fromPage");
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            Uri uri = Uri.parse(str);
            Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
            for (String str2 : queryParameterNames) {
                if (!Intrinsics.areEqual(str2, "from_page")) {
                    builderClearQuery.appendQueryParameter(str2, uri.getQueryParameter(str2));
                } else {
                    builderClearQuery.appendQueryParameter(str2, fromPage);
                }
            }
            return builderClearQuery.build().toString();
        }
        return str;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [T, com.ss.android.ugc.aweme.app.event.EventMapBuilder] */
    public static void LJIIJJI(EntRecommendFeedResp entRecommendFeedResp, int i, int i2, long j, Throwable th) {
        boolean zAreEqual;
        String strLIZLLL;
        LogPbBean logPB;
        ?? NewBuilder = EventMapBuilder.newBuilder();
        NewBuilder.appendParam("status", i);
        NewBuilder.appendParam("load_type", i2);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            NewBuilder.appendParam(PushMessageHelper.ERROR_TYPE, C2388009Hf.LIZJ(th));
            callResult.value = NewBuilder;
        }
        callScope.getCallResult();
        if (entRecommendFeedResp != null) {
            zAreEqual = Intrinsics.areEqual(entRecommendFeedResp.getHasMore(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        NewBuilder.appendParam("has_more", Boolean.valueOf(zAreEqual));
        NewBuilder.appendParam("error_code", C2388009Hf.LJIIIZ(entRecommendFeedResp));
        NewBuilder.appendParam("duration", j);
        if (entRecommendFeedResp == null || (logPB = entRecommendFeedResp.getLogPB()) == null || (strLIZLLL = logPB.getImprId()) == null) {
            strLIZLLL = C2388009Hf.LIZLLL(th);
        }
        NewBuilder.appendParam("log_id", strLIZLLL);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("theater_feed_monitor", NewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils", "com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils", "mobRecommendV2Api", "(Lcom/ss/android/ugc/aweme/lvideo/theater/newui/model/EntRecommendFeedResp;IIJLjava/lang/Throwable;)V", "0");
    }

    public static void LJIIL(JSONObject jSONObject, int i, int i2, long j, Throwable th) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", i);
        eventMapBuilderNewBuilder.appendParam("load_type", i2);
        eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_TYPE, C2388009Hf.LIZJ(th));
        C2388209Hh.LIZ.getClass();
        boolean z = true;
        if (!C2388209Hh.LIZJ(jSONObject)) {
            z = false;
        }
        eventMapBuilderNewBuilder.appendParam("has_more", Boolean.valueOf(z));
        eventMapBuilderNewBuilder.appendParam("error_code", C2388009Hf.LJIIIIZZ(jSONObject));
        eventMapBuilderNewBuilder.appendParam("duration", j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("theater_feed_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils", "com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils", "mobRecommendV2DynamicApi", "(Lorg/json/JSONObject;IIJLjava/lang/Throwable;)V", "0");
    }

    public static void LJ(Integer num, String str, String str2, String str3, String str4, String str5) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("filter_name", str2);
        eventMapBuilderNewBuilder.appendParam("entrance", str4);
        eventMapBuilderNewBuilder.appendParam("previous_page", str3);
        eventMapBuilderNewBuilder.appendParam("rank", num);
        eventMapBuilderNewBuilder.appendParam("block_id", str5);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("filter_name_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils", "com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils", "logKingKongShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "0");
    }

    public static void LIZLLL(String str, String str2, Boolean bool, boolean z, String str3, Integer num, Long l, String str4, String str5, Integer num2, String str6, Integer num3, PayInfo payInfo) {
        String str7;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("previous_page", str2);
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            eventMapBuilderNewBuilder.appendParam("banner_style", "carousel");
        } else if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            eventMapBuilderNewBuilder.appendParam("banner_style", "change");
        }
        if (z) {
            eventMapBuilderNewBuilder.appendParam("show_type", "player");
        } else {
            eventMapBuilderNewBuilder.appendParam("show_type", "base");
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str3);
        eventMapBuilderNewBuilder.appendParam("group_source", num);
        eventMapBuilderNewBuilder.appendParam("episode_type", l);
        eventMapBuilderNewBuilder.appendParam("album_id", str4);
        eventMapBuilderNewBuilder.appendParam("episode_id", str5);
        eventMapBuilderNewBuilder.appendParam("rank", num2);
        eventMapBuilderNewBuilder.appendParam("block_id", str6);
        eventMapBuilderNewBuilder.appendParam("payment_type", LIZJ(num3));
        if (payInfo != null && payInfo.payStatus) {
            str7 = ProfileManager.VERSION;
        } else {
            str7 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("lv_payment_status", str7);
        eventMapBuilderNewBuilder.appendParam("free_type", LIZIZ(payInfo));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("lvideo_banner_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils", "com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils", "logBannerShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Lcom/ss/ugc/aweme/PayInfo;)V", "0");
    }

    public static void LJIIIZ(Module module, String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, boolean z, String str7, Integer num, Long l, String str8, String str9, Integer num2, String str10, Integer num3, String str11, PayInfo payInfo, String str12, int i) {
        String str13;
        String value;
        String str14 = str2;
        String str15 = str;
        Integer num4 = num;
        String str16 = str7;
        Boolean bool2 = bool;
        String str17 = str6;
        String str18 = str5;
        String str19 = str4;
        String str20 = str3;
        String str21 = str12;
        PayInfo payInfo2 = payInfo;
        String str22 = str11;
        Long l2 = l;
        Integer num5 = num3;
        String str23 = str10;
        String str24 = str9;
        String str25 = str8;
        if ((i & 2) != 0) {
            str15 = null;
        }
        if ((i & 4) != 0) {
            str14 = null;
        }
        if ((i & 8) != 0) {
            str20 = null;
        }
        if ((i & 16) != 0) {
            str19 = null;
        }
        if ((i & 32) != 0) {
            str18 = null;
        }
        if ((i & 64) != 0) {
            str17 = null;
        }
        if ((i & 128) != 0) {
            bool2 = null;
        }
        if ((i & 256) != 0) {
            z = false;
        }
        if ((i & 512) != 0) {
            str16 = null;
        }
        if ((i & 1024) != 0) {
            num4 = null;
        }
        if ((i & 2048) != 0) {
            l2 = null;
        }
        if ((i & 4096) != 0) {
            str25 = null;
        }
        if ((i & 8192) != 0) {
            str24 = null;
        }
        if ((i & 16384) != 0) {
            num2 = null;
        }
        if ((32768 & i) != 0) {
            str23 = null;
        }
        if ((65536 & i) != 0) {
            num5 = null;
        }
        if ((131072 & i) != 0) {
            str22 = null;
        }
        if ((262144 & i) != 0) {
            payInfo2 = null;
        }
        if ((i & 524288) != 0) {
            str21 = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (module != null && (value = module.getValue()) != null) {
            str15 = value;
        }
        eventMapBuilderNewBuilder.appendParam("module", str15);
        eventMapBuilderNewBuilder.appendParam("enter_from", "lvideo_page");
        eventMapBuilderNewBuilder.appendParam("entrance", "lvideo");
        eventMapBuilderNewBuilder.appendParam("log_pb", str23);
        eventMapBuilderNewBuilder.appendParam("previous_page", str20);
        eventMapBuilderNewBuilder.appendParam("enter_from", str14);
        eventMapBuilderNewBuilder.appendParam("group_id", str16);
        eventMapBuilderNewBuilder.appendParam("tab_type", str17);
        eventMapBuilderNewBuilder.appendParam("group_source", num4);
        eventMapBuilderNewBuilder.appendParam("episode_type", l2);
        eventMapBuilderNewBuilder.appendParam("album_id", str25);
        eventMapBuilderNewBuilder.appendParam("episode_id", str24);
        eventMapBuilderNewBuilder.appendParam("click_method", str19);
        eventMapBuilderNewBuilder.appendParam("click_tab", str18);
        if (Intrinsics.areEqual(bool2, Boolean.TRUE)) {
            eventMapBuilderNewBuilder.appendParam("banner_style", "carousel");
        } else if (Intrinsics.areEqual(bool2, Boolean.FALSE)) {
            eventMapBuilderNewBuilder.appendParam("banner_style", "change");
        }
        if (z) {
            eventMapBuilderNewBuilder.appendParam("show_type", "player");
        } else {
            eventMapBuilderNewBuilder.appendParam("show_type", "base");
        }
        eventMapBuilderNewBuilder.appendParam("payment_type", LIZJ(num2));
        eventMapBuilderNewBuilder.appendParam("rank", num5);
        eventMapBuilderNewBuilder.appendParam("block_id", str22);
        if (payInfo2 != null && payInfo2.payStatus) {
            str13 = ProfileManager.VERSION;
        } else {
            str13 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("lv_payment_status", str13);
        eventMapBuilderNewBuilder.appendParam("free_type", LIZIZ(payInfo2));
        eventMapBuilderNewBuilder.appendParamIfNotEmpty("block_type", str21);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("lvideo_video_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils", "com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils", "logVideoClick", "(Lcom/ss/android/ugc/aweme/lvideo/theater/utils/TrackUtils$Module;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lcom/ss/ugc/aweme/PayInfo;Ljava/lang/String;)V", "0");
    }

    public static void LJIIJ(Module module, String str, String str2, String str3, String str4, boolean z, String str5, Integer num, Long l, String str6, String str7, Integer num2, String str8, String str9, Integer num3, String str10, String str11, String str12, String str13, String str14, PayInfo payInfo, String str15, String str16, int i) {
        String str17;
        String value;
        String str18 = str;
        String str19 = str7;
        String str20 = str6;
        Long l2 = l;
        String str21 = str5;
        String str22 = str4;
        String str23 = str3;
        Integer num4 = num;
        String str24 = str2;
        String str25 = str16;
        String str26 = str15;
        PayInfo payInfo2 = payInfo;
        String str27 = str14;
        String str28 = str13;
        String str29 = str12;
        String str30 = str11;
        String str31 = str10;
        Integer num5 = num3;
        String str32 = str9;
        String str33 = str8;
        if ((i & 2) != 0) {
            str18 = null;
        }
        if ((i & 4) != 0) {
            str24 = null;
        }
        if ((i & 8) != 0) {
            str23 = null;
        }
        if ((i & 16) != 0) {
            str22 = null;
        }
        if ((i & 64) != 0) {
            z = false;
        }
        if ((i & 128) != 0) {
            str21 = null;
        }
        if ((i & 256) != 0) {
            num4 = null;
        }
        if ((i & 512) != 0) {
            l2 = null;
        }
        if ((i & 1024) != 0) {
            str20 = null;
        }
        if ((i & 2048) != 0) {
            str19 = null;
        }
        if ((i & 4096) != 0) {
            num2 = null;
        }
        if ((i & 8192) != 0) {
            str33 = null;
        }
        if ((i & 16384) != 0) {
            str32 = null;
        }
        if ((32768 & i) != 0) {
            num5 = null;
        }
        if ((65536 & i) != 0) {
            str31 = null;
        }
        if ((131072 & i) != 0) {
            str30 = null;
        }
        if ((262144 & i) != 0) {
            str29 = null;
        }
        if ((524288 & i) != 0) {
            str28 = null;
        }
        if ((1048576 & i) != 0) {
            str27 = null;
        }
        if ((2097152 & i) != 0) {
            payInfo2 = null;
        }
        if ((4194304 & i) != 0) {
            str26 = null;
        }
        if ((i & 8388608) != 0) {
            str25 = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (module != null && (value = module.getValue()) != null) {
            str18 = value;
        }
        eventMapBuilderNewBuilder.appendParam("module", str18);
        eventMapBuilderNewBuilder.appendParam("log_pb", str33);
        eventMapBuilderNewBuilder.appendParam("previous_page", str23);
        eventMapBuilderNewBuilder.appendParam("enter_from", str24);
        eventMapBuilderNewBuilder.appendParam("group_id", str21);
        eventMapBuilderNewBuilder.appendParam("entrance", str32);
        eventMapBuilderNewBuilder.appendParam("tab_type", str22);
        if (Intrinsics.areEqual((Object) null, Boolean.TRUE)) {
            eventMapBuilderNewBuilder.appendParam("banner_style", "carousel");
        } else if (Intrinsics.areEqual((Object) null, Boolean.FALSE)) {
            eventMapBuilderNewBuilder.appendParam("banner_style", "change");
        }
        if (z) {
            eventMapBuilderNewBuilder.appendParam("show_type", "player");
        } else {
            eventMapBuilderNewBuilder.appendParam("show_type", "base");
        }
        eventMapBuilderNewBuilder.appendParam("group_source", num4);
        eventMapBuilderNewBuilder.appendParam("episode_type", l2);
        eventMapBuilderNewBuilder.appendParam("album_id", str20);
        eventMapBuilderNewBuilder.appendParam("episode_id", str19);
        eventMapBuilderNewBuilder.appendParam("payment_type", LIZJ(num2));
        if (payInfo2 != null && payInfo2.payStatus) {
            str17 = ProfileManager.VERSION;
        } else {
            str17 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("lv_payment_status", str17);
        eventMapBuilderNewBuilder.appendParam("free_type", LIZIZ(payInfo2));
        eventMapBuilderNewBuilder.appendParam("rank", num5);
        eventMapBuilderNewBuilder.appendParam("block_id", str31);
        eventMapBuilderNewBuilder.appendParamIfNotEmpty("parent_group_id", str30);
        eventMapBuilderNewBuilder.appendParamIfNotEmpty("parent_author_id", str29);
        eventMapBuilderNewBuilder.appendParamIfNotEmpty("parent_video_is_following", str28);
        eventMapBuilderNewBuilder.appendParamIfNotEmpty("activity_id", str27);
        eventMapBuilderNewBuilder.appendParamIfNotEmpty("sub_tab_type", str26);
        eventMapBuilderNewBuilder.appendParamIfNotEmpty("block_type", str25);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_lv_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils", "com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils", "logVideoShow", "(Lcom/ss/android/ugc/aweme/lvideo/theater/utils/TrackUtils$Module;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/ugc/aweme/PayInfo;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
