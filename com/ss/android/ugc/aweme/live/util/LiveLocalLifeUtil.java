package com.ss.android.ugc.aweme.live.util;

import X.C1532150pre;
import X.C19FC;
import X.C19FE;
import X.C21285618Bn;
import X.C239200pP;
import X.C857530Xdk;
import Y.AConsumerS115S0100000_28;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveAdService;
import com.bytedance.android.livehostapi.business.depend.locallife.ILiveLocalLifeService;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.live.experiment.LiveLocalLifeABValueCacheExperiment;
import com.ss.android.ugc.aweme.live.model.LiveLocalLifeRoomInfo;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import com.ss.android.ugc.aweme.live_ad.LiveAdOuterService;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class LiveLocalLifeUtil {
    public static long LIZIZ;
    public static ObservableEmitter<Map<String, Object>> LJ;
    public static final LiveLocalLifeUtil LIZ = new LiveLocalLifeUtil();
    public static boolean LIZJ = true;
    public static final Map<String, String> LIZLLL = new LinkedHashMap();

    @JvmStatic
    public static final C19FE LJ() {
        LiveAdOuterService.LJIIL().LJIIIZ();
        return C19FC.LIZ;
    }

    public static String LJI() {
        String string;
        C1532150pre c1532150pre = C1532150pre.LJ;
        c1532150pre.getClass();
        Long latestChannelVersion = GeckoUtils.getLatestChannelVersion("offlineX", c1532150pre.LIZ(), "live_local_life_shelf_components");
        if (latestChannelVersion != null && (string = latestChannelVersion.toString()) != null) {
            return string;
        }
        return GeckoXAdapter.INVALID_BUCKET_ID;
    }

    static {
        Observable.create(new ObservableOnSubscribe() { // from class: X.0Ay9
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Map<String, Object>> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                LiveLocalLifeUtil.LJ = emitter;
            }
        }).throttleFirst(500L, TimeUnit.MILLISECONDS).subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) AFLambdaS389S0000000_31.get$arr$(102), 58));
    }

    @JvmStatic
    public static final boolean LJIIIIZZ(Integer num) {
        if (num != null) {
            if (num.intValue() == 16 || num.intValue() == 17) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (1 == ((Number) LiveLocalLifeABValueCacheExperiment.LIZ.getValue()).intValue()) {
            Map<String, String> map = LIZLLL;
            Object valueByKey = ((LinkedHashMap) map).get(key);
            if (valueByKey == null) {
                valueByKey = ConfigCenter.getInstance().getValueByKey(key, true);
                if (valueByKey instanceof String) {
                    map.put(key, valueByKey);
                }
            }
            return valueByKey;
        }
        return ConfigCenter.getInstance().getValueByKey(key, true);
    }

    @JvmStatic
    public static final Room LIZLLL(String uniqueKey) {
        ILiveService liveService;
        ILiveLocalLifeService iLiveLocalLifeService;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        FragmentActivity fragmentActivityLIZ = C21285618Bn.LIZ(uniqueKey);
        if (fragmentActivityLIZ != null && (liveService = TTLiveService.getLiveService()) != null && (iLiveLocalLifeService = (ILiveLocalLifeService) liveService.liveLocalLifeService(ILiveLocalLifeService.class)) != null) {
            return iLiveLocalLifeService.getRoomInfoByUniqueKey(fragmentActivityLIZ, uniqueKey);
        }
        return null;
    }

    public static JSONObject LIZJ(String uniqueKey) throws JSONException {
        boolean z;
        ILiveService liveService;
        ILiveAdService iLiveAdService;
        JSONObject currentRoomInfo;
        ILiveLocalLifeService iLiveLocalLifeService;
        Bundle liveLocalRoomInfo;
        String string;
        String string2;
        String string3;
        boolean z2;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        String string9;
        ILiveLocalLifeService iLiveLocalLifeService2;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(uniqueKey);
        boolean z3 = false;
        if (liveLocalLifeViewModelLIZ != null && liveLocalLifeViewModelLIZ.l) {
            z = true;
        } else {
            z = false;
        }
        Bundle liveLocalRoomInfo2 = null;
        String str = "";
        if (z) {
            FragmentActivity fragmentActivityLIZ = C21285618Bn.LIZ(uniqueKey);
            if (fragmentActivityLIZ == null) {
                return new JSONObject();
            }
            ILiveService liveService2 = TTLiveService.getLiveService();
            if (liveService2 != null && (iLiveLocalLifeService2 = (ILiveLocalLifeService) liveService2.liveLocalLifeService(ILiveLocalLifeService.class)) != null) {
                liveLocalRoomInfo2 = iLiveLocalLifeService2.getLiveLocalRoomInfo(fragmentActivityLIZ, uniqueKey, true);
            }
            JSONObject jSONObject = new JSONObject();
            if (liveLocalRoomInfo2 == null || (string2 = liveLocalRoomInfo2.getString("room_id")) == null) {
                string2 = "";
            }
            jSONObject.put("room_id", string2);
            if (liveLocalRoomInfo2 == null || (string3 = liveLocalRoomInfo2.getString("anchor_id")) == null) {
                string3 = "";
            }
            jSONObject.put("anchor_id", string3);
            if (liveLocalRoomInfo2 != null) {
                z2 = liveLocalRoomInfo2.getBoolean("is_portrait");
            } else {
                z2 = false;
            }
            jSONObject.put("is_portrait", z2);
            if (liveLocalRoomInfo2 == null || (string4 = liveLocalRoomInfo2.getString("is_life")) == null) {
                string4 = "";
            }
            jSONObject.put("is_life", string4);
            if (liveLocalRoomInfo2 != null) {
                z3 = liveLocalRoomInfo2.getBoolean("is_anchor");
            }
            jSONObject.put("is_anchor", z3);
            if (liveLocalRoomInfo2 == null || (string5 = liveLocalRoomInfo2.getString("enter_method")) == null) {
                string5 = "";
            }
            jSONObject.put("enter_method", string5);
            if (liveLocalRoomInfo2 == null || (string6 = liveLocalRoomInfo2.getString("action_type")) == null) {
                string6 = "";
            }
            jSONObject.put("action_type", string6);
            if (liveLocalRoomInfo2 == null || (string7 = liveLocalRoomInfo2.getString("video_id")) == null) {
                string7 = "";
            }
            jSONObject.put("video_id", string7);
            if (liveLocalRoomInfo2 == null || (string8 = liveLocalRoomInfo2.getString("request_id")) == null) {
                string8 = "";
            }
            jSONObject.put("request_id", string8);
            if (liveLocalRoomInfo2 != null && (string9 = liveLocalRoomInfo2.getString("enter_from_merge")) != null) {
                str = string9;
            }
            jSONObject.put("enter_from_merge", str);
            return jSONObject;
        }
        FragmentActivity fragmentActivityLIZ2 = C21285618Bn.LIZ(uniqueKey);
        if (fragmentActivityLIZ2 == null || (liveService = TTLiveService.getLiveService()) == null || (iLiveAdService = (ILiveAdService) liveService.liveAdService(ILiveAdService.class)) == null || (currentRoomInfo = iLiveAdService.getCurrentRoomInfo(fragmentActivityLIZ2)) == null) {
            return null;
        }
        if (C239200pP.LIZ()) {
            ILiveService liveService3 = TTLiveService.getLiveService();
            if (liveService3 != null && (iLiveLocalLifeService = (ILiveLocalLifeService) liveService3.liveLocalLifeService(ILiveLocalLifeService.class)) != null && (liveLocalRoomInfo = iLiveLocalLifeService.getLiveLocalRoomInfo(fragmentActivityLIZ2, uniqueKey, true)) != null && (string = liveLocalRoomInfo.getString("room_id", "")) != null) {
                str = string;
            }
            currentRoomInfo.put("room_id", str);
        }
        return currentRoomInfo;
    }

    @JvmStatic
    public static final LiveLocalLifeRoomInfo LJFF(String uniqueKey) {
        Bundle liveLocalRoomInfo;
        ILiveLocalLifeService iLiveLocalLifeService;
        boolean z;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfo = new LiveLocalLifeRoomInfo();
        FragmentActivity fragmentActivityLIZ = C21285618Bn.LIZ(uniqueKey);
        if (fragmentActivityLIZ == null) {
            return liveLocalLifeRoomInfo;
        }
        ILiveService liveService = TTLiveService.getLiveService();
        JSONObject jSONObjectLIZJ = null;
        if (liveService != null && (iLiveLocalLifeService = (ILiveLocalLifeService) liveService.liveLocalLifeService(ILiveLocalLifeService.class)) != null) {
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(uniqueKey);
            if (liveLocalLifeViewModelLIZ != null) {
                z = liveLocalLifeViewModelLIZ.l;
            } else {
                z = false;
            }
            liveLocalRoomInfo = iLiveLocalLifeService.getLiveLocalRoomInfo(fragmentActivityLIZ, uniqueKey, z);
        } else {
            liveLocalRoomInfo = null;
        }
        try {
            LIZ.getClass();
            jSONObjectLIZJ = LIZJ(uniqueKey);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.uti.liv489", "getLiveRoomData", "java/lang/Exception", ProfileManager.VERSION);
        }
        liveLocalLifeRoomInfo.setUniqueKey(uniqueKey);
        if (liveLocalRoomInfo != null) {
            String string = liveLocalRoomInfo.getString("room_id", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            liveLocalLifeRoomInfo.setRoomId(string);
            String string2 = liveLocalRoomInfo.getString("anchor_id", "");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            liveLocalLifeRoomInfo.setAnchorId(string2);
            String string3 = liveLocalRoomInfo.getString("enter_method", "");
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            liveLocalLifeRoomInfo.setEnterMethod(string3);
            String string4 = liveLocalRoomInfo.getString("click_method", "");
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            liveLocalLifeRoomInfo.setClickMethod(string4);
            String string5 = liveLocalRoomInfo.getString("action_type", "");
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            liveLocalLifeRoomInfo.setActionType(string5);
            String string6 = liveLocalRoomInfo.getString("video_id", "undefined");
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            liveLocalLifeRoomInfo.setVideoId(string6);
            String string7 = liveLocalRoomInfo.getString("request_id", "");
            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
            liveLocalLifeRoomInfo.setRequestId(string7);
            liveLocalLifeRoomInfo.setAnchor(liveLocalRoomInfo.getBoolean("is_anchor", false));
            liveLocalLifeRoomInfo.setPortrait(liveLocalRoomInfo.getBoolean("is_portrait", false));
            String string8 = liveLocalRoomInfo.getString("data_enter_locallife_live_params", "");
            Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
            liveLocalLifeRoomInfo.setEnterLocalLifeLiveParams(string8);
            String string9 = liveLocalRoomInfo.getString("locallife_live_enter_action_params", "");
            Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
            liveLocalLifeRoomInfo.setEnterLocalLifeLiveActionParams(string9);
            String string10 = liveLocalRoomInfo.getString("data_enter_locallife_live_env_params", "");
            Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
            liveLocalLifeRoomInfo.setEnterLocalLifeLiveEnvParams(string10);
            String string11 = liveLocalRoomInfo.getString("search_params", "");
            Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
            liveLocalLifeRoomInfo.setSearchParams(string11);
            String string12 = liveLocalRoomInfo.getString("search_id", "");
            Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
            liveLocalLifeRoomInfo.setSearchId(string12);
            String string13 = liveLocalRoomInfo.getString("search_result_id", "");
            Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
            liveLocalLifeRoomInfo.setSearchResultId(string13);
            String string14 = liveLocalRoomInfo.getString("im_tracker_extra", "");
            Intrinsics.checkNotNullExpressionValue(string14, "getString(...)");
            liveLocalLifeRoomInfo.setImTrackerExtra(string14);
            String string15 = liveLocalRoomInfo.getString("extra_params", "");
            Intrinsics.checkNotNullExpressionValue(string15, "getString(...)");
            liveLocalLifeRoomInfo.setExtraParams(string15);
            String string16 = liveLocalRoomInfo.getString("delivery_status_start", "");
            Intrinsics.checkNotNullExpressionValue(string16, "getString(...)");
            liveLocalLifeRoomInfo.setDeliveryStatusStart(string16);
            String string17 = liveLocalRoomInfo.getString("log_pb", "");
            Intrinsics.checkNotNullExpressionValue(string17, "getString(...)");
            liveLocalLifeRoomInfo.setLogPb(string17);
            String string18 = liveLocalRoomInfo.getString("is_life", "");
            Intrinsics.checkNotNullExpressionValue(string18, "getString(...)");
            liveLocalLifeRoomInfo.setLife(string18);
            String string19 = liveLocalRoomInfo.getString("feed_resp_from", "");
            Intrinsics.checkNotNullExpressionValue(string19, "getString(...)");
            liveLocalLifeRoomInfo.setFeedRespFrom(string19);
            String string20 = liveLocalRoomInfo.getString("life_reflux_info", "");
            Intrinsics.checkNotNullExpressionValue(string20, "getString(...)");
            liveLocalLifeRoomInfo.setLifeRefluxInfo(string20);
            String string21 = liveLocalRoomInfo.getString("life_share_id", "");
            Intrinsics.checkNotNullExpressionValue(string21, "getString(...)");
            liveLocalLifeRoomInfo.setLifeShareId(string21);
            String string22 = liveLocalRoomInfo.getString("life_live_pack_component_config", "");
            Intrinsics.checkNotNullExpressionValue(string22, "getString(...)");
            liveLocalLifeRoomInfo.setLifeLivePackComponentConfig(string22);
            liveLocalLifeRoomInfo.setLiveLifeEnterParamsString(liveLocalRoomInfo.getString("life_enter_params", ""));
            String string23 = liveLocalRoomInfo.getString("live_recommend_info", "");
            Intrinsics.checkNotNullExpressionValue(string23, "getString(...)");
            liveLocalLifeRoomInfo.setLiveRecommendInfo(string23);
            if (jSONObjectLIZJ != null) {
                String strOptString = jSONObjectLIZJ.optString("enter_from_merge");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                liveLocalLifeRoomInfo.setEnterFromMerge(strOptString);
                String strOptString2 = jSONObjectLIZJ.optString("is_other_channel");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                liveLocalLifeRoomInfo.setOtherChannel(strOptString2);
                String strOptString3 = jSONObjectLIZJ.optString("log_extra");
                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                liveLocalLifeRoomInfo.setLogExtra(strOptString3);
                String strOptString4 = jSONObjectLIZJ.optString("creative_id");
                Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                liveLocalLifeRoomInfo.setCid(strOptString4);
            }
        } else if (jSONObjectLIZJ != null) {
            String strOptString5 = jSONObjectLIZJ.optString("room_id");
            Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
            liveLocalLifeRoomInfo.setRoomId(strOptString5);
            String strOptString6 = jSONObjectLIZJ.optString("anchor_id");
            Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
            liveLocalLifeRoomInfo.setAnchorId(strOptString6);
            String strOptString7 = jSONObjectLIZJ.optString("enter_method");
            Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
            liveLocalLifeRoomInfo.setEnterMethod(strOptString7);
            String strOptString8 = jSONObjectLIZJ.optString("action_type");
            Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
            liveLocalLifeRoomInfo.setActionType(strOptString8);
            String strOptString9 = jSONObjectLIZJ.optString("video_id", "undefined");
            Intrinsics.checkNotNullExpressionValue(strOptString9, "optString(...)");
            liveLocalLifeRoomInfo.setVideoId(strOptString9);
            String strOptString10 = jSONObjectLIZJ.optString("request_id");
            Intrinsics.checkNotNullExpressionValue(strOptString10, "optString(...)");
            liveLocalLifeRoomInfo.setRequestId(strOptString10);
            String strOptString11 = jSONObjectLIZJ.optString("enter_from_merge");
            Intrinsics.checkNotNullExpressionValue(strOptString11, "optString(...)");
            liveLocalLifeRoomInfo.setEnterFromMerge(strOptString11);
            String strOptString22 = jSONObjectLIZJ.optString("is_other_channel");
            Intrinsics.checkNotNullExpressionValue(strOptString22, "optString(...)");
            liveLocalLifeRoomInfo.setOtherChannel(strOptString22);
            String strOptString32 = jSONObjectLIZJ.optString("log_extra");
            Intrinsics.checkNotNullExpressionValue(strOptString32, "optString(...)");
            liveLocalLifeRoomInfo.setLogExtra(strOptString32);
            String strOptString42 = jSONObjectLIZJ.optString("creative_id");
            Intrinsics.checkNotNullExpressionValue(strOptString42, "optString(...)");
            liveLocalLifeRoomInfo.setCid(strOptString42);
        }
        return liveLocalLifeRoomInfo;
    }

    @JvmStatic
    public static final Map<String, Object> LJII(String uniqueKey) throws JSONException {
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        String strOptString6;
        String strOptString7;
        String strOptString8;
        String strOptString9;
        String strOptString10;
        User owner;
        FollowInfo followInfo;
        User owner2;
        FollowInfo followInfo2;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Room roomLIZLLL = LIZLLL(uniqueKey);
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfoLJFF = LJFF(uniqueKey);
        boolean zLIZ = C239200pP.LIZ();
        String str = ProfileManager.VERSION;
        if (zLIZ) {
            Pair[] pairArr = new Pair[8];
            Pair[] pairArr2 = new Pair[6];
            pairArr2[0] = TuplesKt.to("enter_from_merge", liveLocalLifeRoomInfoLJFF.getEnterFromMerge());
            pairArr2[1] = TuplesKt.to("anchor_id", liveLocalLifeRoomInfoLJFF.getAnchorId());
            pairArr2[2] = TuplesKt.to("room_id", liveLocalLifeRoomInfoLJFF.getRoomId());
            pairArr2[3] = TuplesKt.to("action_type", liveLocalLifeRoomInfoLJFF.getActionType());
            pairArr2[4] = TuplesKt.to("request_id", liveLocalLifeRoomInfoLJFF.getRequestId());
            if (roomLIZLLL == null || (owner2 = roomLIZLLL.getOwner()) == null || (followInfo2 = owner2.getFollowInfo()) == null || !followInfo2.isFollowing()) {
                str = "0";
            }
            pairArr2[5] = TuplesKt.to("is_following", str);
            pairArr[0] = TuplesKt.to("live_room_data", MapsKt__MapsKt.mutableMapOf(pairArr2));
            pairArr[1] = TuplesKt.to("video_id", liveLocalLifeRoomInfoLJFF.getVideoId());
            pairArr[2] = TuplesKt.to("enter_method", liveLocalLifeRoomInfoLJFF.getEnterMethod());
            pairArr[3] = TuplesKt.to("cid", liveLocalLifeRoomInfoLJFF.getCid());
            pairArr[4] = TuplesKt.to("log_extra", liveLocalLifeRoomInfoLJFF.getLogExtra());
            pairArr[5] = TuplesKt.to("is_other_channel", liveLocalLifeRoomInfoLJFF.isOtherChannel());
            pairArr[6] = TuplesKt.to("log_pb", liveLocalLifeRoomInfoLJFF.getLogPb());
            pairArr[7] = TuplesKt.to("is_life", liveLocalLifeRoomInfoLJFF.isLife());
            return MapsKt__MapsKt.mutableMapOf(pairArr);
        }
        LIZ.getClass();
        JSONObject jSONObjectLIZJ = LIZJ(uniqueKey);
        Pair[] pairArr3 = new Pair[8];
        Pair[] pairArr4 = new Pair[6];
        String str2 = "";
        if (jSONObjectLIZJ == null || (strOptString = jSONObjectLIZJ.optString("enter_from_merge", "")) == null) {
            strOptString = "";
        }
        pairArr4[0] = TuplesKt.to("enter_from_merge", strOptString);
        if (jSONObjectLIZJ == null || (strOptString2 = jSONObjectLIZJ.optString("anchor_id", "")) == null) {
            strOptString2 = "";
        }
        pairArr4[1] = TuplesKt.to("anchor_id", strOptString2);
        if (jSONObjectLIZJ == null || (strOptString3 = jSONObjectLIZJ.optString("room_id", "")) == null) {
            strOptString3 = "";
        }
        pairArr4[2] = TuplesKt.to("room_id", strOptString3);
        if (jSONObjectLIZJ == null || (strOptString4 = jSONObjectLIZJ.optString("action_type", "")) == null) {
            strOptString4 = "";
        }
        pairArr4[3] = TuplesKt.to("action_type", strOptString4);
        if (jSONObjectLIZJ == null || (strOptString5 = jSONObjectLIZJ.optString("request_id", "")) == null) {
            strOptString5 = "";
        }
        pairArr4[4] = TuplesKt.to("request_id", strOptString5);
        if (roomLIZLLL == null || (owner = roomLIZLLL.getOwner()) == null || (followInfo = owner.getFollowInfo()) == null || !followInfo.isFollowing()) {
            str = "0";
        }
        pairArr4[5] = TuplesKt.to("is_following", str);
        pairArr3[0] = TuplesKt.to("live_room_data", MapsKt__MapsKt.mutableMapOf(pairArr4));
        if (jSONObjectLIZJ == null || (strOptString6 = jSONObjectLIZJ.optString("video_id", "")) == null) {
            strOptString6 = "";
        }
        pairArr3[1] = TuplesKt.to("video_id", strOptString6);
        if (jSONObjectLIZJ == null || (strOptString7 = jSONObjectLIZJ.optString("enter_method", "")) == null) {
            strOptString7 = "";
        }
        pairArr3[2] = TuplesKt.to("enter_method", strOptString7);
        if (jSONObjectLIZJ == null || (strOptString8 = jSONObjectLIZJ.optString("value", "")) == null) {
            strOptString8 = "";
        }
        pairArr3[3] = TuplesKt.to("cid", strOptString8);
        if (jSONObjectLIZJ == null || (strOptString9 = jSONObjectLIZJ.optString("log_extra", "")) == null) {
            strOptString9 = "";
        }
        pairArr3[4] = TuplesKt.to("log_extra", strOptString9);
        if (jSONObjectLIZJ != null && (strOptString10 = jSONObjectLIZJ.optString("is_other_channel", "")) != null) {
            str2 = strOptString10;
        }
        pairArr3[5] = TuplesKt.to("is_other_channel", str2);
        pairArr3[6] = TuplesKt.to("log_pb", liveLocalLifeRoomInfoLJFF.getLogPb());
        pairArr3[7] = TuplesKt.to("is_life", liveLocalLifeRoomInfoLJFF.isLife());
        return MapsKt__MapsKt.mutableMapOf(pairArr3);
    }

    @JvmStatic
    public static final <T> void LJIIJ(View view, Function0<? extends T> action) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(action, "action");
        if (NoDoubleClickUtils.isDoubleClick(view)) {
            return;
        }
        action.invoke();
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIZ(android.content.Context r16, final java.lang.String r17) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil.LJIIIZ(android.content.Context, java.lang.String):void");
    }

    @JvmStatic
    public static final void LIZ(Context context, final Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!AccountProxyService.userService().isLogin()) {
            AccountProxyService.showLogin(context, "live_detail", "live_room", null, new AccountProxyService.OnLoginCallback() { // from class: X.07jL
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    Function0<Unit> function03 = function0;
                    if (function03 != null) {
                        function03.invoke();
                    }
                }
            });
            if (function02 != null) {
                function02.invoke();
                return;
            }
            return;
        }
        if (function0 == null) {
            return;
        }
        function0.invoke();
    }
}
