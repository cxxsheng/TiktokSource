package com.ss.android.ugc.awemepushlib.model;

import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class PushMsg implements Serializable {
    public int alertType;
    public transient JSONObject appData;
    public int badge;
    public int badgeType;
    public String callback;
    public int channel;
    public String eventExtra;
    public Extra extra;
    public boolean functionalPush;
    public long id;
    public int imageType;
    public String imageUrl;
    public int isPing;
    public boolean led;
    public String mBdPushStr;
    public String notificationChannelId;
    public String openUrl;
    public transient JSONObject originData;
    public String postBack;
    public boolean preloadArticle;
    public int pushShowType;
    public String rawJson;
    public long rid64;
    public String signature;
    public boolean sound;
    public int soundType;
    public String soundUrl;
    public String targetSecUid;
    public String text;
    public String title;
    public boolean useSound;
    public boolean vibrator;
    public int filter = 1;
    public int pass_through = 1;

    public static final class Extra implements Serializable {
        public String authorId;
        public String challengeId;
        public String customAction;
        public String extra_text;
        public int handleClickNewProcess;
        public String inAppPushTitle;
        public boolean isBannerDeteled;
        public boolean is_notification_top;
        public String largeModeIconUrl;
        public String musicId;
        public String poiId;
        public String push_user_id;
        public String rawExtra;
        public String roomId;
        public String soundId;
        public String soundUrl;
        public long stickTopOffset;
        public int stick_top;
        public String tagId;
        public boolean turn_screen_on;
        public boolean useAssetSound;
        public String userId;
        public int visibility;
        public float volumeFactor = 1.0f;
        public int badgeCount = -1;
        public int redBadgeOnly = -1;
        public int floatWindow = -1;
        public int oppoFloatWindow = -2;
        public boolean user_system_style = true;
        public long float_window_show_time = 12000;
        public int oppo_push_style = 11;
        public int notificaitonPriority = 1;
        public boolean isZeroVibrate = true;
        public String bg_color = "";
        public boolean isGroupSummary = true;
        public int style = -1;
        public boolean allowBannerDelete = true;
        public ArrayList<String> pre_o_urls = new ArrayList<>();
        public String notificationChannelId = "";

        public String toJsonString() {
            return this.rawExtra;
        }

        public int getPriority() {
            int i = this.notificaitonPriority;
            if (i > 2) {
                return 2;
            }
            if (i < -2) {
                return -2;
            }
            return i;
        }

        public static Extra from(String str) {
            boolean z;
            Extra extra = new Extra();
            try {
                extra.rawExtra = str;
                if (TextUtils.isEmpty(str)) {
                    return extra;
                }
                JSONObject jSONObject = new JSONObject(str);
                extra.notificationChannelId = jSONObject.optString("notification_channel", "");
                extra.soundUrl = jSONObject.optString("surl");
                extra.soundId = null;
                extra.badgeCount = jSONObject.optInt("badge", -1);
                extra.customAction = jSONObject.optString("in_app_push");
                extra.inAppPushTitle = jSONObject.optString("in_app_push_title");
                extra.redBadgeOnly = jSONObject.optInt("red_badge_only", -1);
                if (!TextUtils.isEmpty(extra.soundUrl)) {
                    extra.soundId = DigestUtils.md5Hex(extra.soundUrl);
                }
                extra.volumeFactor = (float) jSONObject.optDouble("vfac", 1.0d);
                extra.stickTopOffset = jSONObject.optLong("stof");
                if (jSONObject.optInt("sdef") == 1) {
                    z = true;
                } else {
                    z = false;
                }
                extra.useAssetSound = z;
                extra.redBadgeOnly = jSONObject.optInt("red_badge_only");
                extra.largeModeIconUrl = jSONObject.optString("large_mode_icon");
                extra.visibility = jSONObject.optInt("visibility", 0);
                extra.turn_screen_on = JsonParseUtils.LIZ(jSONObject, "turn_screen_on", false);
                extra.user_system_style = JsonParseUtils.LIZ(jSONObject, "use_system_style", true);
                extra.is_notification_top = JsonParseUtils.LIZ(jSONObject, "is_notification_top", false);
                extra.stick_top = jSONObject.optInt("stick_top", 0);
                extra.floatWindow = jSONObject.optInt("show_float_window", -1);
                extra.oppoFloatWindow = jSONObject.optInt("show_float_window", -2);
                extra.float_window_show_time = jSONObject.optLong("float_window_show_time", 12000L);
                extra.oppo_push_style = jSONObject.optInt("oppo_push_style", 11);
                extra.isZeroVibrate = JsonParseUtils.LIZ(jSONObject, "is_zero_vibrate", true);
                extra.bg_color = jSONObject.optString("bg_color", "");
                extra.style = jSONObject.optInt("notification_style", -1);
                extra.isGroupSummary = JsonParseUtils.LIZ(jSONObject, "is_group_summary", true);
                extra.extra_text = jSONObject.optString("extra_text");
                extra.handleClickNewProcess = jSONObject.optInt("handle_click_new_process", 0);
                extra.authorId = jSONObject.optString("author_id");
                extra.roomId = jSONObject.optString("room_id");
                extra.userId = jSONObject.optString("user_id");
                extra.musicId = jSONObject.optString("music_id");
                extra.tagId = jSONObject.optString("tag_id");
                extra.challengeId = jSONObject.optString("challenge_id");
                extra.poiId = jSONObject.optString("poi_id");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("pre_o_urls");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    int length = jSONArrayOptJSONArray.length();
                    extra.pre_o_urls.clear();
                    for (int i = 0; i < length; i++) {
                        String strOptString = jSONArrayOptJSONArray.optString(i);
                        if (!TextUtils.isEmpty(strOptString)) {
                            extra.pre_o_urls.add(0, strOptString);
                        }
                    }
                }
                extra.push_user_id = jSONObject.optString("push_user_id");
                extra.allowBannerDelete = JsonParseUtils.LIZ(jSONObject, "allow_banner_delete", true);
                extra.notificaitonPriority = jSONObject.optInt("push_priority", 1);
                return extra;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.awe.mo.pus15", "f", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return extra;
            }
        }
    }

    public JSONObject getOriginData() {
        return this.originData;
    }

    public String getNotificationChannelId() {
        String str = this.extra.notificationChannelId;
        if (TextUtils.isEmpty(str)) {
            return this.notificationChannelId;
        }
        return str;
    }

    public static int getShortMsgID(long j) {
        return (int) (j % 2147483647L);
    }

    public static long getEventId(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        try {
            return new JSONObject(str).optLong("event_id", -1L);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.awe.mo.pus19", "getEventId", "java/lang/Throwable", ProfileManager.VERSION);
            return -1L;
        }
    }

    public static PushMsg from(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        PushMsg pushMsg = new PushMsg();
        pushMsg.rawJson = str;
        try {
            JSONObject jSONObject = new JSONObject(str);
            pushMsg.originData = jSONObject;
            pushMsg.id = jSONObject.optLong("id", 0L);
            pushMsg.rid64 = jSONObject.optLong("rid64", 0L);
            pushMsg.title = jSONObject.optString(MiPushMessage.KEY_TITLE);
            pushMsg.text = jSONObject.optString("text");
            pushMsg.pass_through = jSONObject.optInt("pass_through", 1);
            pushMsg.openUrl = jSONObject.optString("open_url");
            pushMsg.imageUrl = jSONObject.optString("image_url");
            pushMsg.callback = jSONObject.optString("callback");
            pushMsg.isPing = jSONObject.optInt("is_ping", 0);
            pushMsg.imageType = jSONObject.optInt("image_type");
            pushMsg.filter = jSONObject.optInt("filter", 1);
            pushMsg.alertType = jSONObject.optInt("alert_type", 0);
            pushMsg.soundType = jSONObject.optInt("sound_type", 0);
            String strOptString = jSONObject.optString("extra_str");
            pushMsg.postBack = jSONObject.optString("post_back");
            pushMsg.led = JsonParseUtils.LIZ(jSONObject, "use_led", false);
            pushMsg.sound = JsonParseUtils.LIZ(jSONObject, "sound", false);
            pushMsg.vibrator = JsonParseUtils.LIZ(jSONObject, "use_vibrator", false);
            pushMsg.preloadArticle = JsonParseUtils.LIZ(jSONObject, "preload_article", false);
            pushMsg.appData = jSONObject.optJSONObject("app_data");
            pushMsg.extra = Extra.from(strOptString);
            pushMsg.targetSecUid = jSONObject.optString("ttpush_sec_target_uid");
            pushMsg.mBdPushStr = jSONObject.optString("bdpush_str");
            pushMsg.badge = jSONObject.optInt("badge", -1);
            pushMsg.badgeType = jSONObject.optInt("badge_type", -1);
            pushMsg.notificationChannelId = jSONObject.optString("notify_channel", "");
            pushMsg.eventExtra = jSONObject.optString("ttpush_event_extra", "");
            pushMsg.pushShowType = jSONObject.optInt("push_show_type", 0);
            pushMsg.signature = jSONObject.optString("signature", "");
            int i = pushMsg.extra.style;
            if (i >= 0 && i <= 8) {
                pushMsg.imageType = i;
            }
            if (!TextUtils.isEmpty(pushMsg.openUrl)) {
                try {
                    pushMsg.functionalPush = ProfileManager.VERSION.equals(Uri.parse(pushMsg.openUrl).getQueryParameter("functional_push"));
                    return pushMsg;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.awe.mo.pus19", "f", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
            return pushMsg;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.awe.mo.pus19", "f", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
