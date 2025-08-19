package com.ss.android.ugc.aweme.profile.event;

import O.O;
import X.AbstractC20793016Ib;
import X.C0YR2;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class ProfileMobEvent {

    /* loaded from: classes33.dex */
    public enum Name {
        follow,
        follow_cancel,
        search_follow,
        search_follow_cancel,
        search_video_play,
        search_play_time,
        search_video_play_finish,
        search_related_anchor_click,
        search_related_anchor_show,
        click_share_person,
        enter_chat,
        hit_board_click,
        play_music,
        favourite_song,
        enter_music_detail,
        enter_prop_detail,
        enter_contribution_board,
        enter_compilation_detail,
        enter_playlet_detail,
        update_urge_click,
        shoot,
        stay_time,
        show_backgroundimage_link,
        click_backgroundimage_link
    }

    public static void LIZ(JSONObject jSONObject, AbstractC20793016Ib abstractC20793016Ib) {
        JSONObject jSONObject2;
        try {
            Name name = Name.stay_time;
            if (jSONObject.has("event_list") && O.C(Constants.ACCEPT_TIME_SEPARATOR_SP, JSONObjectProtectorUtils.getString(jSONObject, "event_list"), Constants.ACCEPT_TIME_SEPARATOR_SP).contains(O.C(Constants.ACCEPT_TIME_SEPARATOR_SP, name.name(), Constants.ACCEPT_TIME_SEPARATOR_SP)) && (jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "event_params")) != null) {
                HashMap map = new HashMap();
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    try {
                        String strValueOf = String.valueOf(itKeys.next().toString());
                        map.put(strValueOf, jSONObject2.get(strValueOf));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ev.pro29", "asta9tiep", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.logException(e);
                    }
                }
                abstractC20793016Ib.LIZIZ(map);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.ev.pro29", "asta9tiep", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static String LIZIZ(Aweme aweme, String str) throws JSONException {
        HashMap map = new HashMap();
        map.put("search_params", new JSONObject(C0YR2.LJ(aweme, "enter_personal_detail", str, null)));
        try {
            JSONObject jSONObjectPut = new JSONObject().put("event_params", new JSONObject(map));
            StringBuilder sb = new StringBuilder();
            for (Name name : Name.values()) {
                sb.append(name.name());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            sb.deleteCharAt(sb.length() - 1);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut.put("event_list", sb.toString()));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ev.pro29", "gemajstr2", "org/json/JSONException", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            return "";
        }
    }

    public static void LIZLLL(FollowUserEvent followUserEvent, Name name, JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (jSONObject != null && jSONObject.has("event_list")) {
            try {
                if ((Constants.ACCEPT_TIME_SEPARATOR_SP + JSONObjectProtectorUtils.getString(jSONObject, "event_list") + Constants.ACCEPT_TIME_SEPARATOR_SP).contains(Constants.ACCEPT_TIME_SEPARATOR_SP + name + Constants.ACCEPT_TIME_SEPARATOR_SP) && (jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "event_params")) != null) {
                    Iterator<String> itKeys = jSONObject2.keys();
                    HashMap map = new HashMap();
                    while (itKeys.hasNext()) {
                        try {
                            String strValueOf = String.valueOf(itKeys.next().toString());
                            map.put(strValueOf, jSONObject2.get(strValueOf));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ev.pro29", "pofoluse", "java/lang/Exception", ProfileManager.VERSION);
                            CrashlyticsWrapper.logException(e);
                        }
                    }
                    followUserEvent.LIZIZ(map);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.ev.pro29", "pofoluse", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e2);
            }
        }
    }

    public static void LIZJ(Name name, Map<String, String> map, JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                if (jSONObject.has("event_list") && O.C(Constants.ACCEPT_TIME_SEPARATOR_SP, JSONObjectProtectorUtils.getString(jSONObject, "event_list"), Constants.ACCEPT_TIME_SEPARATOR_SP).contains(O.C(Constants.ACCEPT_TIME_SEPARATOR_SP, name.name(), Constants.ACCEPT_TIME_SEPARATOR_SP))) {
                    JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "event_params");
                    JSONObject jSONObject3 = new JSONObject();
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        jSONObject3.put(entry.getKey(), entry.getValue());
                    }
                    if (jSONObject2 != null) {
                        Iterator<String> itKeys = jSONObject2.keys();
                        while (itKeys.hasNext()) {
                            try {
                                String strValueOf = String.valueOf(itKeys.next().toString());
                                jSONObject3.put(strValueOf, jSONObject2.get(strValueOf));
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ev.pro29", "mr", "java/lang/Exception", ProfileManager.VERSION);
                                CrashlyticsWrapper.logException(e);
                            }
                        }
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(name.name(), jSONObject3, "com.ss.android.ugc.aweme.profile.event.ProfileMobEvent", "com.ss.android.ugc.aweme.profile.event.ProfileMobEvent", "mobReport", "(Lcom/ss/android/ugc/aweme/profile/event/ProfileMobEvent$Name;Ljava/util/Map;Lorg/json/JSONObject;)V", ProfileManager.VERSION);
                    return;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.ev.pro29", "mr", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(name.name(), map, "com.ss.android.ugc.aweme.profile.event.ProfileMobEvent", "com.ss.android.ugc.aweme.profile.event.ProfileMobEvent", "mobReport", "(Lcom/ss/android/ugc/aweme/profile/event/ProfileMobEvent$Name;Ljava/util/Map;Lorg/json/JSONObject;)V", ProfileManager.VERSION);
    }
}
