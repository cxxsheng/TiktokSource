package com.ss.android.ugc.aweme.base.module.player;

import X.C0YFS;
import X.C0YQR;
import X.C0YR2;
import X.C1074280dx9;
import X.C1167910gOA;
import X.C1338790kpm;
import X.C21629519e6;
import X.C405220Fnx;
import X.C431801fN;
import X.C860370XiK;
import X.C860660Xin;
import X.C861140XjZ;
import X.C861570XkG;
import X.C861680XkR;
import X.C870700Xyz;
import X.C872240Y3n;
import X.C876050YIe;
import X.C877410YNk;
import Y.AObjectS159S0100000_21;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.discover.absettings.VideoCardEnterDetailEnterFrom;
import com.ss.android.ugc.aweme.discover.metrics.video.SearchVideoPlayExperienceState;
import com.ss.android.ugc.aweme.discover.mixfeed.helper.SearchPhotoAlbumOptHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.SearchMixCreationUtils;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchUserGuide;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class PressPresenter extends SearchBasePresenter {
    public SearchVideoPlayer i;
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 68));
    public final SearchPhotoAlbumOptHelper k = new SearchPhotoAlbumOptHelper();
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 63));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8636m = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 67));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 65));
    public final AObjectS159S0100000_21 o = new AObjectS159S0100000_21(this, 47);
    public final AObjectS159S0100000_21 p = new AObjectS159S0100000_21(this, 48);
    public final AObjectS159S0100000_21 q = new AObjectS159S0100000_21(this, 46);
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 64));
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 66));

    public final C861140XjZ d0() {
        return (C861140XjZ) this.f8636m.getValue();
    }

    public final SearchVideoPlayer e0() {
        SearchVideoPlayer searchVideoPlayer = this.i;
        if (searchVideoPlayer != null) {
            return searchVideoPlayer;
        }
        SearchVideoPlayer searchVideoPlayerZk1 = C872240Y3n.LIZ(getQContext().activity()).Zk1(getQContext().getUiManager());
        this.i = searchVideoPlayerZk1;
        return searchVideoPlayerZk1;
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        Intrinsics.checkNotNullParameter(model, "model");
        C861140XjZ c861140XjZD0 = d0();
        if (c861140XjZD0 != null) {
            c861140XjZD0.n.observe(getQContext().lifecycleOwner(), this.o);
            c861140XjZD0.r.observe(getQContext().lifecycleOwner(), this.q);
            c861140XjZD0.o.observe(getQContext().lifecycleOwner(), this.p);
        }
    }

    public final void f0(String str) {
        String aid;
        String aid2;
        String str2;
        int i;
        String str3;
        ItemMobParam itemMobParamLIZJ;
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null && (itemMobParamLIZJ = searchCardParams.LIZJ()) != null) {
            itemMobParamLIZJ.LJJZZI = System.currentTimeMillis();
            itemMobParamLIZJ.LJJZ = str;
        }
        Aweme aweme = getAweme();
        String str4 = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        C431801fN.LIZ(2, aid);
        Aweme aweme2 = getAweme();
        if (aweme2 == null || (aid2 = aweme2.getAid()) == null) {
            aid2 = "";
        }
        SearchVideoPlayExperienceState searchVideoPlayExperienceState = SearchVideoPlayExperienceState.CLICK_TO_INNER;
        Pair[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to("tab_type", "general");
        pairArr[1] = TuplesKt.to(Scene.SCENE_SERVICE, "click_transition_cost");
        pairArr[2] = TuplesKt.to("click_play_continuously", ProfileManager.VERSION);
        SearchCardParams searchCardParams2 = this.h;
        if (searchCardParams2 != null && (str3 = searchCardParams2.A) != null) {
            str4 = str3;
        }
        pairArr[3] = TuplesKt.to("card_name", str4);
        if (C21629519e6.LJJJIL(getAweme())) {
            str2 = "album";
        } else {
            str2 = UGCMonitor.TYPE_VIDEO;
        }
        pairArr[4] = TuplesKt.to("card_business_type", str2);
        pairArr[5] = TuplesKt.to("is_lynx_card", "0");
        SearchCardParams searchCardParams3 = this.h;
        if (searchCardParams3 != null) {
            i = searchCardParams3.p;
        } else {
            i = -1;
        }
        pairArr[6] = TuplesKt.to("rank", String.valueOf(i));
        pairArr[7] = TuplesKt.to("click_area_type", "default");
        C431801fN.LIZJ(aid2, searchVideoPlayExperienceState, MapsKt__MapsKt.hashMapOf(pairArr));
    }

    public final void c0(SearchCardParams searchCardParams, Bundle bundle, C861570XkG c861570XkG) throws JSONException {
        String keyword;
        String searchFrom;
        String str;
        String str2;
        int iHashCode;
        String str3;
        String str4;
        String strInvoke;
        SearchEnterParam searchEnterParam;
        JSONObject jSONObjectLIZJ;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        SearchUserGuide searchUserGuide;
        int iIntValue;
        SearchCardParams searchCardParams2;
        QLiveData<Unit> qLiveData;
        String creativeIdStr;
        String logExtra;
        String creativeIdStr2;
        Function1<? super Aweme, String> function1;
        Aweme aweme = searchCardParams.f8617m;
        if (aweme != null) {
            SearchResultParam searchResultParamLJ = searchCardParams.LJ();
            SearchEnterParam searchEnterParam2 = null;
            if (searchResultParamLJ != null) {
                keyword = searchResultParamLJ.getKeyword();
            } else {
                keyword = null;
            }
            bundle.putString("search_keyword", keyword);
            bundle.putString("id", aweme.getAid());
            SearchResultParam searchResultParamLJ2 = searchCardParams.LJ();
            if (searchResultParamLJ2 != null) {
                searchFrom = searchResultParamLJ2.getSearchFrom();
            } else {
                searchFrom = null;
            }
            String str5 = "";
            if (!Intrinsics.areEqual(searchFrom, "comment_named_entity_search")) {
                str = "";
            } else {
                str = "comment_named_entity";
            }
            bundle.putString("structure_enter_method", str);
            bundle.putString("refer", searchCardParams.getEventType());
            bundle.putString("video_from", "from_search_mix");
            bundle.putInt("profile_enterprise_type", aweme.getEnterpriseType());
            bundle.putInt("page_type", searchCardParams.c);
            boolean z = C860370XiK.LIZ;
            if (z) {
                bundle.putBoolean("videodetail_watched_monitor", z);
                bundle.putInt("adater_hash_code", C0YQR.LIZ);
            }
            bundle.putString("live_enter_method", "live_cell");
            bundle.putInt("search_result_level", 1);
            ItemMobParam itemMobParamLIZJ = searchCardParams.LIZJ();
            if (itemMobParamLIZJ != null) {
                str2 = itemMobParamLIZJ.LJIIL;
            } else {
                str2 = null;
            }
            bundle.putString("search_id", str2);
            bundle.putString("search_result_id", String.valueOf(aweme.getAid()));
            int displayPosition = searchCardParams.a.getDisplayPosition();
            int i = aweme.searchPositionToInternal;
            if (i >= 0) {
                displayPosition = i;
            }
            bundle.putInt("init_index", displayPosition);
            bundle.putBoolean("report_play_time_in_detail", true);
            ActivityUtil activityUtilActivity = AhaUtil.Companion.activity();
            Context context = getView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Activity activityByContext = activityUtilActivity.getActivityByContext(context);
            int iIntValue2 = -1;
            if (activityByContext != null) {
                iHashCode = activityByContext.hashCode();
            } else {
                iHashCode = -1;
            }
            bundle.putInt("enter_from_hash_code", iHashCode);
            int iIntValue3 = 0;
            bundle.putBoolean("is_long_desc", false);
            Map<String, String> mapLJ = C0YR2.LJ(aweme, "pass_to_feed_inner", searchCardParams.getEventType(), searchCardParams.LIZJ());
            Intrinsics.checkNotNull(mapLJ, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
            HashMap map = (HashMap) mapLJ;
            C1074280dx9.LIZIZ(map, getQContext().context(), searchCardParams.LJ());
            C1074280dx9.LIZ(bundle, getQContext().context(), searchCardParams.LJ());
            SearchResultParam searchResultParamLJ3 = searchCardParams.LJ();
            if (searchResultParamLJ3 != null) {
                searchEnterParam2 = searchResultParamLJ3.getSearchEnterParam();
            }
            SearchMixCreationUtils.LIZLLL(searchEnterParam2, map);
            map.put("search_trace_button_type", "video_player");
            map.put("pipeline_version", ProfileManager.VERSION);
            String eventType = searchCardParams.getEventType();
            if (eventType == null) {
                eventType = "";
            }
            map.put("enter_from", eventType);
            map.put("is_fullscreen", ProfileManager.VERSION);
            if (C1338790kpm.LIZ(aweme)) {
                map.put("search_enter_from", "general_search");
                map.put("search_enter_from_second", UGCMonitor.TYPE_VIDEO);
            }
            ItemMobParam itemMobParamLIZJ2 = searchCardParams.LIZJ();
            if (itemMobParamLIZJ2 == null || (str3 = itemMobParamLIZJ2.LJIIL) == null) {
                str3 = "";
            }
            map.put("outer_search_id", str3);
            ItemMobParam itemMobParamLIZJ3 = searchCardParams.LIZJ();
            if (itemMobParamLIZJ3 == null || (str4 = itemMobParamLIZJ3.LJFF) == null) {
                str4 = "";
            }
            map.put("outer_search_keyword", str4);
            ItemMobParam itemMobParamLIZJ4 = searchCardParams.LIZJ();
            if (itemMobParamLIZJ4 == null || (function1 = itemMobParamLIZJ4.LJIL) == null || (strInvoke = function1.invoke(aweme)) == null) {
                strInvoke = "";
            }
            map.put("outer_search_result_id", strInvoke);
            if (aweme.isAd() && C861680XkR.LIZ()) {
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ == null || (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) == null) {
                    creativeIdStr = "";
                }
                map.put("search_result_id", creativeIdStr);
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ2 == null || (logExtra = awemeRawAdLIZIZ2.getLogExtra()) == null) {
                    logExtra = "";
                }
                map.put("log_extra", logExtra);
                AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ3 == null || (creativeIdStr2 = awemeRawAdLIZIZ3.getCreativeIdStr()) == null) {
                    creativeIdStr2 = "";
                }
                map.put("value", creativeIdStr2);
                map.put("token_type", C877410YNk.LJIIJJI(AwemeRawAdExtensions.LIZIZ(aweme)));
                map.put("result_source", "ad");
                if (C877410YNk.LJIILJJIL(AwemeRawAdExtensions.LIZIZ(aweme))) {
                    map.put("is_other_channel", "effective_ad");
                }
                String eventType2 = searchCardParams.getEventType();
                if (eventType2 == null) {
                    eventType2 = "";
                }
                bundle.putString("event_map_json", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C876050YIe.LIZJ(aweme, eventType2)));
                bundle.putString("silent_param", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C0YFS.LIZIZ("general_search")));
            }
            Integer num = searchCardParams.z;
            if (num != null && num.intValue() == 342) {
                map.put("is_from_comment_search_card", "2");
            }
            if (c861570XkG.LIZ != SearchCardParams.EnterDetailMethod.SINGLE_COMMENT) {
                String aid = aweme.getAid();
                if (aid != null) {
                    str5 = aid;
                }
                map.put("list_item_id", str5);
            }
            map.put("rank", String.valueOf(searchCardParams.p));
            bundle.putString("search_params", GsonUtil.toJson(map));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("search_result_id", "aweme_id");
            if (SettingsManager.getInstance().getIntValue("general_search_ecom_list_item_id_able", 1) == 1) {
                jSONObject.put("list_item_id", "aweme_id");
            }
            bundle.putString("search_track_map", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            C861140XjZ c861140XjZD0 = d0();
            if (c861140XjZD0 != null && (qLiveData = c861140XjZD0.f2447m) != null) {
                qLiveData.setValue(Unit.INSTANCE);
            }
            if (aweme.isMultiImage()) {
                C860660Xin c860660Xin = (C860660Xin) getQContext().vmOfManager(C860660Xin.class);
                if (c860660Xin != null) {
                    c860660Xin.g.setValue(c861570XkG);
                }
                Integer numValueOf = c861570XkG.LJIIJJI;
                if (numValueOf != null || ((searchCardParams2 = this.h) != null && (numValueOf = Integer.valueOf(searchCardParams2.y)) != null)) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = 0;
                }
                bundle.putInt("photos_position", iIntValue);
            }
            GlobalDoodleConfig globalDoodleConfigLJI = C870700Xyz.LJI(getView().getContext());
            if (globalDoodleConfigLJI != null && (searchUserGuide = globalDoodleConfigLJI.userGuide) != null) {
                bundle.putBoolean("should_show_search_guide", searchUserGuide.showInflowGuide);
                Integer num2 = searchUserGuide.inflowSecond;
                if (num2 != null) {
                    iIntValue3 = num2.intValue();
                }
                bundle.putInt("search_guide_delay", iIntValue3);
                Integer num3 = searchUserGuide.inflowStop;
                if (num3 != null) {
                    iIntValue2 = num3.intValue();
                }
                bundle.putInt("search_guide_duration", iIntValue2);
            }
            bundle.putBoolean("needAutoRecordAnchorDuration", C405220Fnx.LIZIZ(aweme));
            bundle.putInt("showInnerCommentStyle", c861570XkG.LIZJ);
            if (!TextUtils.isEmpty(c861570XkG.LJIILL)) {
                bundle.putString("auto_abstract_panel_enter_from", c861570XkG.LJIILL);
            }
            bundle.putInt("showVisualSpeechStyle", c861570XkG.LIZLLL);
            bundle.putBoolean("show_chapter_panel", c861570XkG.LJI);
            bundle.putBoolean("auto_open_video_summary_panel", c861570XkG.LJ);
            bundle.putBoolean("auto_open_video_ai_desc_panel", c861570XkG.LJFF);
            if (VideoCardEnterDetailEnterFrom.INSTANCE.getEnable()) {
                bundle.putString("enter_from", searchCardParams.getEventType());
            }
            Integer num4 = c861570XkG.LJIIIIZZ;
            if (num4 != null) {
                bundle.putInt("show_panel_tab", num4.intValue());
            }
            String str6 = c861570XkG.LJIIIZ;
            if (str6 != null) {
                bundle.putString("cid", str6);
            }
            String str7 = c861570XkG.LJIIJ;
            if (str7 != null) {
                bundle.putString("comment_enter_method", str7);
            }
            Map<String, ? extends Object> map2 = c861570XkG.LJIIL;
            if (map2 != null) {
                for (Map.Entry<String, ? extends Object> entry : map2.entrySet()) {
                    FragmentBundleDataDelegateKt.put(bundle, entry.getKey(), entry.getValue());
                }
            }
            if (c861570XkG.LJII) {
                bundle.putBoolean("key_auto_open_ai_refine_panel", true);
            }
            SearchResultParam searchResultParamLJ4 = searchCardParams.LJ();
            if (searchResultParamLJ4 != null && (searchEnterParam = searchResultParamLJ4.getSearchEnterParam()) != null && (jSONObjectLIZJ = C1167910gOA.LIZJ(searchEnterParam)) != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZJ)) != null) {
                bundle.putString("inner_ugc_extra_track_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
        }
    }
}
