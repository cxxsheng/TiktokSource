package com.tt.miniapp.audio.background;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.RefererPolicy;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.base.path.PathUtil;
import com.tt.miniapphost.entity.ApiErrorInfoEntity;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class BgAudioModel implements Parcelable {
    public static final Parcelable.Creator<BgAudioModel> CREATOR = new Parcelable.Creator<BgAudioModel>() { // from class: com.tt.miniapp.audio.background.BgAudioModel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BgAudioModel[] newArray(int i) {
            return new BgAudioModel[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BgAudioModel createFromParcel(Parcel parcel) {
            return new BgAudioModel(parcel);
        }
    };
    public String appConfigReferrerPolicy;
    public boolean loop;
    public JSONObject mAudioPage;
    public String mCoverImgUrl;
    public String mSinger;
    public String mTitle;
    public String miniAppId;
    public boolean obeyMuteSwitch;
    public float playbackRate;
    public String referrerPolicy;
    public String shareMode;
    public String src;
    public int startTime;
    public String version;
    public String versionType;
    public float volume;
    public String xToutiaoToken;
    public String xToutiaoVideoModel;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return toJSONStr();
    }

    public BgAudioModel() {
        this.playbackRate = 1.0f;
        this.appConfigReferrerPolicy = "no-referrer";
    }

    public String toJSONStr() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("src", this.src);
            jSONObject.put("xToutiaoToken", this.xToutiaoToken);
            jSONObject.put("xToutiaoVideoModel", this.xToutiaoVideoModel);
            jSONObject.put("startTime", this.startTime);
            jSONObject.put("obeyMuteSwitch", this.obeyMuteSwitch);
            jSONObject.put("loop", this.loop);
            jSONObject.put("volume", this.volume);
            jSONObject.put("coverImgUrl", this.mCoverImgUrl);
            jSONObject.put(MiPushMessage.KEY_TITLE, this.mTitle);
            jSONObject.put("singer", this.mSinger);
            jSONObject.put("audioPage", this.mAudioPage);
            jSONObject.put("miniAppId", this.miniAppId);
            jSONObject.put("playbackRate", this.playbackRate);
            jSONObject.put("referrerPolicy", this.referrerPolicy);
            jSONObject.put("versionType", this.versionType);
            jSONObject.put("version", this.version);
            jSONObject.put("appConfigReferrerPolicy", this.appConfigReferrerPolicy);
            jSONObject.put("shareMode", this.shareMode);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.au.bac2.bga1", "tjsonstr2", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("tma_BgAudioModel", Log.getStackTraceString(e));
            return null;
        }
    }

    public BgAudioModel(Parcel parcel) {
        boolean z;
        this.playbackRate = 1.0f;
        this.appConfigReferrerPolicy = "no-referrer";
        this.src = parcel.readString();
        this.startTime = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.loop = z;
        this.obeyMuteSwitch = parcel.readByte() != 0;
        this.volume = parcel.readFloat();
        this.mCoverImgUrl = parcel.readString();
        this.mTitle = parcel.readString();
        this.mSinger = parcel.readString();
        this.miniAppId = parcel.readString();
        this.playbackRate = parcel.readFloat();
        this.referrerPolicy = parcel.readString();
        this.versionType = parcel.readString();
        this.version = parcel.readString();
        this.appConfigReferrerPolicy = parcel.readString();
        this.shareMode = parcel.readString();
    }

    public static BgAudioModel parseFromJSONStr(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            BgAudioModel bgAudioModel = new BgAudioModel();
            bgAudioModel.src = jSONObject.optString("src");
            bgAudioModel.xToutiaoToken = jSONObject.optString("xToutiaoToken");
            bgAudioModel.xToutiaoVideoModel = jSONObject.optString("xToutiaoVideoModel");
            bgAudioModel.startTime = jSONObject.optInt("startTime");
            bgAudioModel.obeyMuteSwitch = jSONObject.optBoolean("obeyMuteSwitch");
            bgAudioModel.loop = jSONObject.optBoolean("loop");
            bgAudioModel.volume = (float) jSONObject.optDouble("volume");
            bgAudioModel.mCoverImgUrl = jSONObject.optString("coverImgUrl");
            bgAudioModel.mTitle = jSONObject.optString(MiPushMessage.KEY_TITLE);
            bgAudioModel.mSinger = jSONObject.optString("singer");
            bgAudioModel.mAudioPage = jSONObject.optJSONObject("audioPage");
            bgAudioModel.miniAppId = jSONObject.optString("miniAppId");
            bgAudioModel.playbackRate = (float) jSONObject.optDouble("playbackRate", 1.0d);
            bgAudioModel.referrerPolicy = jSONObject.optString("referrerPolicy");
            bgAudioModel.versionType = jSONObject.optString("versionType");
            bgAudioModel.version = jSONObject.optString("version");
            bgAudioModel.appConfigReferrerPolicy = jSONObject.optString("appConfigReferrerPolicy");
            bgAudioModel.shareMode = jSONObject.optString("shareMode");
            return bgAudioModel;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.au.bac2.bga1", "pafjsonstr2", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("tma_BgAudioModel", Log.getStackTraceString(e));
            return null;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.src);
        parcel.writeInt(this.startTime);
        parcel.writeByte(this.loop ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.obeyMuteSwitch ? (byte) 1 : (byte) 0);
        parcel.writeFloat(this.volume);
        parcel.writeString(this.mCoverImgUrl);
        parcel.writeString(this.mTitle);
        parcel.writeString(this.mSinger);
        parcel.writeString(this.miniAppId);
        parcel.writeFloat(this.playbackRate);
        parcel.writeString(this.referrerPolicy);
        parcel.writeString(this.versionType);
        parcel.writeString(this.version);
        parcel.writeString(this.appConfigReferrerPolicy);
        parcel.writeString(this.shareMode);
    }

    public static BgAudioModel parse(BdpAppContext bdpAppContext, String str, ApiErrorInfoEntity apiErrorInfoEntity) {
        IAppInfo appInfo;
        if (TextUtils.isEmpty(str)) {
            apiErrorInfoEntity.append("args is null");
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            BgAudioModel bgAudioModel = new BgAudioModel();
            String strOptString = jSONObject.optString("src");
            if (!strOptString.startsWith("http")) {
                if (PathUtil.isLocalTTFileSchemePath(strOptString)) {
                    strOptString = ((PathService) bdpAppContext.getService(PathService.class)).toRealPath(strOptString);
                } else {
                    String strSyncExtractFile = ((AbsPkgSource) bdpAppContext.getService(AbsPkgSource.class)).syncExtractFile(strOptString);
                    if (strSyncExtractFile != null) {
                        strOptString = strSyncExtractFile;
                    }
                }
            }
            bgAudioModel.src = strOptString;
            bgAudioModel.xToutiaoToken = jSONObject.optString("xToutiaoToken");
            bgAudioModel.xToutiaoVideoModel = jSONObject.optString("xToutiaoVideoModel");
            bgAudioModel.startTime = jSONObject.optInt("startTime");
            bgAudioModel.loop = jSONObject.optBoolean("loop");
            bgAudioModel.mCoverImgUrl = jSONObject.optString("coverImgUrl");
            bgAudioModel.mTitle = jSONObject.optString(MiPushMessage.KEY_TITLE);
            bgAudioModel.mSinger = jSONObject.optString("singer");
            bgAudioModel.mAudioPage = jSONObject.optJSONObject("audioPage");
            if (bdpAppContext != null && (appInfo = bdpAppContext.getAppInfo()) != null) {
                if (TextUtils.isEmpty(bgAudioModel.mCoverImgUrl)) {
                    bgAudioModel.mCoverImgUrl = appInfo.getIcon();
                }
                if (TextUtils.isEmpty(bgAudioModel.mTitle)) {
                    bgAudioModel.mTitle = appInfo.getAppName();
                }
                bgAudioModel.miniAppId = appInfo.getAppId();
                bgAudioModel.versionType = appInfo.getVersionType().name();
                bgAudioModel.version = appInfo.getVersion();
            }
            bgAudioModel.playbackRate = (float) jSONObject.optDouble("playbackRate", 1.0d);
            bgAudioModel.referrerPolicy = jSONObject.optString("referrerPolicy");
            AppConfig appConfigCache = ((AbsPkgSource) bdpAppContext.getService(AbsPkgSource.class)).getAppConfigCache();
            if (appConfigCache != null) {
                RefererPolicy refererPolicyLIZJ = appConfigCache.LIZJ();
                String url = bgAudioModel.src;
                refererPolicyLIZJ.getClass();
                Intrinsics.checkNotNullParameter(url, "url");
                if (refererPolicyLIZJ.LIZIZ("backgroundAudioManager", url, null)) {
                    bgAudioModel.appConfigReferrerPolicy = "origin";
                }
            }
            bgAudioModel.shareMode = jSONObject.optString("shareMode");
            return bgAudioModel;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.au.bac2.bga1", "pa", "java/lang/Exception", ProfileManager.VERSION);
            apiErrorInfoEntity.append("parse BgAudioModel exception");
            apiErrorInfoEntity.setThrowable(e);
            BdpLogger.e("tma_BgAudioModel", "parse", e);
            return null;
        }
    }
}
