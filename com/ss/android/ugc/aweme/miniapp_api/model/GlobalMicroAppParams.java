package com.ss.android.ugc.aweme.miniapp_api.model;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class GlobalMicroAppParams {

    public static final class AppInfoEntity implements Parcelable {
        public static final Parcelable.Creator<AppInfoEntity> CREATOR = new Parcelable.Creator<AppInfoEntity>() { // from class: com.ss.android.ugc.aweme.miniapp_api.model.GlobalMicroAppParams.AppInfoEntity.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public AppInfoEntity[] newArray(int i) {
                return new AppInfoEntity[0];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public AppInfoEntity createFromParcel(Parcel parcel) {
                AppInfoEntity appInfoEntity = new AppInfoEntity();
                appInfoEntity.appId = parcel.readString();
                appInfoEntity.icon = parcel.readString();
                appInfoEntity.appName = parcel.readString();
                appInfoEntity.appSummary = parcel.readString();
                appInfoEntity.startPage = parcel.readString();
                appInfoEntity.query = parcel.readString();
                appInfoEntity.type = parcel.readInt();
                appInfoEntity.orientation = parcel.readInt();
                return appInfoEntity;
            }
        };
        public String appId;
        public String appName;
        public String appSummary;
        public String icon;
        public int orientation;
        public String query;
        public String startPage;
        public int type;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String getAppId() {
            return this.appId;
        }

        public String getAppName() {
            return this.appName;
        }

        public String getAppSummary() {
            return this.appSummary;
        }

        public String getIcon() {
            return this.icon;
        }

        public int getOrientation() {
            return this.orientation;
        }

        public String getQuery() {
            return this.query;
        }

        public String getStartPage() {
            return this.startPage;
        }

        public int getType() {
            return this.type;
        }

        public void setAppId(String str) {
            this.appId = str;
        }

        public void setAppName(String str) {
            this.appName = str;
        }

        public void setAppSummary(String str) {
            this.appSummary = str;
        }

        public void setIcon(String str) {
            this.icon = str;
        }

        public void setOrientation(int i) {
            this.orientation = i;
        }

        public void setQuery(String str) {
            this.query = str;
        }

        public void setStartPage(String str) {
            this.startPage = str;
        }

        public void setType(int i) {
            this.type = i;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.appId);
            parcel.writeString(this.icon);
            parcel.writeString(this.appName);
            parcel.writeString(this.appSummary);
            parcel.writeString(this.startPage);
            parcel.writeString(this.query);
            parcel.writeInt(this.type);
            parcel.writeInt(this.orientation);
        }
    }

    public static final class MicroShareInfo implements Parcelable {
        public static final Parcelable.Creator<MicroShareInfo> CREATOR = new Parcelable.Creator<MicroShareInfo>() { // from class: com.ss.android.ugc.aweme.miniapp_api.model.GlobalMicroAppParams.MicroShareInfo.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public MicroShareInfo[] newArray(int i) {
                return (MicroShareInfo[]) new Object[0];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public MicroShareInfo createFromParcel(Parcel parcel) {
                MicroShareInfo microShareInfo = new MicroShareInfo();
                microShareInfo.channel = parcel.readString();
                microShareInfo.title = parcel.readString();
                microShareInfo.imageUrl = parcel.readString();
                microShareInfo.queryString = parcel.readString();
                microShareInfo.extra = parcel.readString();
                microShareInfo.bdpAnyParam = parcel.readString();
                microShareInfo.bdpLogParam = parcel.readString();
                microShareInfo.entryPath = parcel.readString();
                microShareInfo.token = parcel.readString();
                microShareInfo.miniImageUrl = parcel.readString();
                microShareInfo.ugUrl = parcel.readString();
                microShareInfo.schema = parcel.readString();
                microShareInfo.shareType = parcel.readString();
                microShareInfo.desc = parcel.readString();
                microShareInfo.appInfo = (AppInfoEntity) parcel.readParcelable(AppInfoEntity.class.getClassLoader());
                microShareInfo.imMsgType = parcel.readInt();
                microShareInfo.imMsgContent = parcel.readString();
                microShareInfo.isShieldSelf = parcel.readBoolean();
                microShareInfo.screenShotPath = parcel.readString();
                microShareInfo.position = parcel.readString();
                microShareInfo.screenshotShareInfo = parcel.readBundle();
                return microShareInfo;
            }
        };
        public AppInfoEntity appInfo;
        public String bdpAnyParam;
        public String bdpLogParam;
        public String channel;
        public String desc;
        public String entryPath;
        public String extra;
        public String imMsgContent;
        public int imMsgType = -1;
        public String imageUrl;
        public boolean isShieldSelf;
        public String miniImageUrl;
        public String position;
        public String queryString;
        public String schema;
        public String screenShotPath;
        public Bundle screenshotShareInfo;
        public String shareType;
        public String title;
        public String token;
        public String ugUrl;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public AppInfoEntity getAppInfo() {
            return this.appInfo;
        }

        public String getBdpAnyParam() {
            return this.bdpAnyParam;
        }

        public String getBdpLogParam() {
            return this.bdpLogParam;
        }

        public String getChannel() {
            return this.channel;
        }

        public String getDesc() {
            return this.desc;
        }

        public String getEntryPath() {
            return this.entryPath;
        }

        public String getExtra() {
            return this.extra;
        }

        public String getImMsgContent() {
            return this.imMsgContent;
        }

        public int getImMsgType() {
            return this.imMsgType;
        }

        public String getImageUrl() {
            return this.imageUrl;
        }

        public String getMiniImageUrl() {
            return this.miniImageUrl;
        }

        public String getPosition() {
            return this.position;
        }

        public String getQueryString() {
            return this.queryString;
        }

        public String getSchema() {
            return this.schema;
        }

        public String getScreenShotPath() {
            return this.screenShotPath;
        }

        public Bundle getScreenshotShareInfo() {
            return this.screenshotShareInfo;
        }

        public String getShareType() {
            return this.shareType;
        }

        public String getTitle() {
            return this.title;
        }

        public String getToken() {
            return this.token;
        }

        public String getUgUrl() {
            return this.ugUrl;
        }

        public boolean isShieldSelf() {
            return this.isShieldSelf;
        }

        public String getOriginConversationId() {
            try {
                return new JSONObject(this.extra).optString("origin_conversation_id", "");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.mo.glo2", "goricon3id", "org/json/JSONException", ProfileManager.VERSION);
                return null;
            }
        }

        public String getShareImagePath() {
            try {
                return new JSONObject(this.extra).optString("shareImagePath", "");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.mo.glo2", "gshimpat", "org/json/JSONException", ProfileManager.VERSION);
                return null;
            }
        }

        public boolean getUseTeamInvitationStyle() {
            try {
                return new JSONObject(this.extra).optBoolean("useTeamInvitationStyle", false);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.mo.glo2", "guseteainv8sty", "org/json/JSONException", ProfileManager.VERSION);
                return false;
            }
        }

        public void setAppInfo(AppInfoEntity appInfoEntity) {
            this.appInfo = appInfoEntity;
        }

        public void setBdpAnyParam(String str) {
            this.bdpAnyParam = str;
        }

        public void setBdpLogParam(String str) {
            this.bdpLogParam = str;
        }

        public void setChannel(String str) {
            this.channel = str;
        }

        public void setDesc(String str) {
            this.desc = str;
        }

        public void setEntryPath(String str) {
            this.entryPath = str;
        }

        public void setImMsgContent(String str) {
            this.imMsgContent = str;
        }

        public void setImMsgType(int i) {
            this.imMsgType = i;
        }

        public void setImageUrl(String str) {
            this.imageUrl = str;
        }

        public void setMiniImageUrl(String str) {
            this.miniImageUrl = str;
        }

        public void setPosition(String str) {
            this.position = str;
        }

        public void setQueryString(String str) {
            this.queryString = str;
        }

        public void setSchema(String str) {
            this.schema = str;
        }

        public void setScreenShotPath(String str) {
            this.screenShotPath = str;
        }

        public void setScreenshotShareInfo(Bundle bundle) {
            this.screenshotShareInfo = bundle;
        }

        public void setShareType(String str) {
            this.shareType = str;
        }

        public void setShieldSelf(boolean z) {
            this.isShieldSelf = z;
        }

        public void setTitle(String str) {
            this.title = str;
        }

        public void setToken(String str) {
            this.token = str;
        }

        public void setUgUrl(String str) {
            this.ugUrl = str;
        }

        public void setExtra(String str) {
            this.extra = str;
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("bdp_any_params");
                if (jSONObjectOptJSONObject != null) {
                    this.bdpAnyParam = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("bdp_log_params");
                if (jSONObjectOptJSONObject2 != null) {
                    this.bdpLogParam = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject2);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.mo.glo2", "seex", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.channel);
            parcel.writeString(this.title);
            parcel.writeString(this.imageUrl);
            parcel.writeString(this.queryString);
            parcel.writeString(this.extra);
            parcel.writeString(this.bdpAnyParam);
            parcel.writeString(this.bdpLogParam);
            parcel.writeString(this.entryPath);
            parcel.writeString(this.token);
            parcel.writeString(this.miniImageUrl);
            parcel.writeString(this.ugUrl);
            parcel.writeString(this.schema);
            parcel.writeString(this.shareType);
            parcel.writeString(this.desc);
            parcel.writeParcelable(this.appInfo, i);
            parcel.writeInt(this.imMsgType);
            parcel.writeString(this.imMsgContent);
            parcel.writeBoolean(this.isShieldSelf);
            parcel.writeString(this.screenShotPath);
            parcel.writeString(this.position);
            parcel.writeBundle(this.screenshotShareInfo);
        }
    }
}
