package com.tt.miniapp.audio.module;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class StreamAudioStateModule extends AudioStateModule {
    public static final Companion Companion = new Companion();
    public final double bitDepth;
    public final double channels;
    public final SandboxJsonObject param;
    public final double sampleRate;

    public static final class Companion {
    }

    public final double getBitDepth() {
        return this.bitDepth;
    }

    public final double getChannels() {
        return this.channels;
    }

    public final SandboxJsonObject getParam() {
        return this.param;
    }

    public final double getSampleRate() {
        return this.sampleRate;
    }

    @Override // com.tt.miniapp.audio.module.AudioStateModule
    public String toJSONStr() throws JSONException {
        JSONObject json = toJson();
        if (json != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(json);
        }
        return null;
    }

    public final JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("audioId", Integer.valueOf(this.audioId));
            jSONObject.putOpt("volume", Double.valueOf(this.volume));
            jSONObject.putOpt("obeyMuteSwitch", Boolean.valueOf(this.obeyMuteSwitch));
            jSONObject.putOpt("playbackRate", Double.valueOf(this.playbackRate));
            jSONObject.putOpt("autoplay", Boolean.valueOf(this.autoplay));
            jSONObject.putOpt("miniAppId", this.miniAppId);
            jSONObject.put("sampleRate", this.sampleRate);
            jSONObject.putOpt("numOfChannels", Double.valueOf(this.channels));
            jSONObject.putOpt("sampleBit", Double.valueOf(this.bitDepth));
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.au.mod.str64", "tj", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("StreamAudioStateModule", "", e);
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StreamAudioStateModule(SandboxJsonObject param) {
        super(param.toString());
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.sampleRate = param.getNumber("sampleRate").doubleValue();
        this.channels = param.getNumber("numOfChannels").doubleValue();
        this.bitDepth = param.getNumber("sampleBit").doubleValue();
    }
}
