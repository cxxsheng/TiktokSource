package com.tt.miniapp.audio.module;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class NormalAudioStateModule extends AudioStateModule {
    public static final Companion Companion = new Companion();
    public String appConfigReferrerPolicy;
    public long duration;
    public String encryptToken;
    public boolean isBgAudio;
    public boolean loop;
    public boolean paused;
    public boolean recreate;
    public String referrerPolicy;
    public String src;
    public int startTime;
    public String version;
    public String versionType;
    public String xToutiaoToken;
    public String xToutiaoVideoModel;

    public static final class Companion {
    }

    public final String getAppConfigReferrerPolicy() {
        return this.appConfigReferrerPolicy;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final String getEncryptToken() {
        return this.encryptToken;
    }

    public final boolean getLoop() {
        return this.loop;
    }

    public final boolean getPaused() {
        return this.paused;
    }

    public final boolean getRecreate() {
        return this.recreate;
    }

    public final String getReferrerPolicy() {
        return this.referrerPolicy;
    }

    public final String getSrc() {
        return this.src;
    }

    public final int getStartTime() {
        return this.startTime;
    }

    public final String getVersion() {
        return this.version;
    }

    public final String getVersionType() {
        return this.versionType;
    }

    public final String getXToutiaoToken() {
        return this.xToutiaoToken;
    }

    public final String getXToutiaoVideoModel() {
        return this.xToutiaoVideoModel;
    }

    public final boolean isBgAudio() {
        return this.isBgAudio;
    }

    public NormalAudioStateModule() {
        this(null, null);
    }

    @Override // com.tt.miniapp.audio.module.AudioStateModule
    public String toJSONStr() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("audioId", Integer.valueOf(this.audioId));
            jSONObject.putOpt("volume", Double.valueOf(this.volume));
            jSONObject.putOpt("obeyMuteSwitch", Boolean.valueOf(this.obeyMuteSwitch));
            jSONObject.putOpt("playbackRate", Double.valueOf(this.playbackRate));
            jSONObject.putOpt("autoplay", Boolean.valueOf(this.autoplay));
            jSONObject.putOpt("miniAppId", this.miniAppId);
            jSONObject.putOpt("src", this.src);
            jSONObject.putOpt("xToutiaoToken", this.xToutiaoToken);
            jSONObject.putOpt("xToutiaoVideoModel", this.xToutiaoVideoModel);
            jSONObject.putOpt("encryptToken", this.encryptToken);
            jSONObject.putOpt("startTime", Integer.valueOf(this.startTime));
            jSONObject.putOpt("paused", Boolean.valueOf(this.paused));
            jSONObject.putOpt("duration", Long.valueOf(this.duration));
            jSONObject.putOpt("loop", Boolean.valueOf(this.loop));
            jSONObject.putOpt("isBgAudio", Boolean.valueOf(this.isBgAudio));
            jSONObject.putOpt("recreate", Boolean.valueOf(this.recreate));
            jSONObject.putOpt("referrerPolicy", this.referrerPolicy);
            jSONObject.putOpt("versionType", this.versionType);
            jSONObject.putOpt("version", this.version);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.au.mod.nor19", "tjsonstr2", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("NormalAudioStateModule", e);
            return null;
        }
    }

    public final void setBgAudio(boolean z) {
        this.isBgAudio = z;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setEncryptToken(String str) {
        this.encryptToken = str;
    }

    public final void setLoop(boolean z) {
        this.loop = z;
    }

    public final void setPaused(boolean z) {
        this.paused = z;
    }

    public final void setRecreate(boolean z) {
        this.recreate = z;
    }

    public final void setReferrerPolicy(String str) {
        this.referrerPolicy = str;
    }

    public final void setSrc(String str) {
        this.src = str;
    }

    public final void setStartTime(int i) {
        this.startTime = i;
    }

    public final void setVersion(String str) {
        this.version = str;
    }

    public final void setVersionType(String str) {
        this.versionType = str;
    }

    public final void setXToutiaoToken(String str) {
        this.xToutiaoToken = str;
    }

    public final void setXToutiaoVideoModel(String str) {
        this.xToutiaoVideoModel = str;
    }

    public final void setAppConfigReferrerPolicy(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.appConfigReferrerPolicy = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public NormalAudioStateModule(com.bytedance.bdp.appbase.context.BdpAppContext r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.audio.module.NormalAudioStateModule.<init>(com.bytedance.bdp.appbase.context.BdpAppContext, java.lang.String):void");
    }
}
