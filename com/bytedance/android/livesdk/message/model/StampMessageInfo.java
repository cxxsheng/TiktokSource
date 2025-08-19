package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.config.ENABLE_CHECK_OBS_ADD_MINI_APP;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONException;
import org.json.JSONObject;

@ProtoMessage("webcast.data.StampInfo")
/* loaded from: classes51.dex */
public class StampMessageInfo {

    @SerializedName("icon")
    public ImageModel icon;

    @SerializedName("status")
    public int status;

    @SerializedName("thumbnail")
    public ImageModel thumbnail;

    @SerializedName("type")
    public int type;

    @SerializedName("id")
    public String id = "";

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title = "";

    @SerializedName("open_url")
    public String openUrl = "";

    @SerializedName("web_url")
    public String webUrl = "";

    @SerializedName(MiPushMessage.KEY_DESC)
    public String description = "";

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra = "";

    @SerializedName("log_extra")
    public String logExtra = "";

    public static boolean needShowOldVersionMiniApp(String str, Room room) throws NumberFormatException {
        boolean z = false;
        if (str != null && room != null) {
            try {
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.mes.mo.sta18", "neesolvemiapp", "java/lang/NumberFormatException", ProfileManager.VERSION);
                ALogger.d("OpenPlatformLog/StampMessageInfo", e.getLocalizedMessage());
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.mes.mo.sta18", "neesolvemiapp", "org/json/JSONException", ProfileManager.VERSION);
                ALogger.d("OpenPlatformLog/StampMessageInfo", e2.getLocalizedMessage());
            }
            if (LiveFlavorUtils.isDouyinOrHuoshan && room.isThirdParty && ENABLE_CHECK_OBS_ADD_MINI_APP.INSTANCE.getValue().booleanValue()) {
                ALogger.d("OpenPlatformLog/StampMessageInfo", "room is third party, use the new logic.");
                return false;
            }
            long j = Long.parseLong(room.getClientVersion());
            int iOptInt = new JSONObject(str).optInt("host_app_tag", 1);
            ALogger.d("OpenPlatformLog/StampMessageInfo", "stamp extra " + str + " anchorVersion: " + j + " anchor type: " + iOptInt);
            if (LiveFlavorUtils.isDylite || ((j != 0 || iOptInt != 1) && (iOptInt != 1 || (j > 0 && j < new SSettingKey<Integer>() { // from class: X.04UG
            }.getValue().longValue())))) {
                z = true;
            }
            ALogger.d("OpenPlatformLog/StampMessageInfo", "needShowOldVersionMiniApp: " + z);
            return z;
        }
        ALogger.d("OpenPlatformLog/StampMessageInfo", "extra == null || room == null");
        return false;
    }
}
