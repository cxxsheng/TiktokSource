package com.tt.miniapp.audio.background;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class BgAudioState implements Parcelable {
    public static final Parcelable.Creator<BgAudioState> CREATOR = new Parcelable.Creator<BgAudioState>() { // from class: com.tt.miniapp.audio.background.BgAudioState.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BgAudioState[] newArray(int i) {
            return new BgAudioState[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BgAudioState createFromParcel(Parcel parcel) {
            return new BgAudioState(parcel);
        }
    };
    public long buffered;
    public int currentTime;
    public int duration;
    public boolean paused;
    public int volume;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BgAudioState() {
    }

    public String toJSONStr() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("duration", this.duration);
            jSONObject.put("currentTime", this.currentTime);
            jSONObject.put("paused", this.paused);
            jSONObject.put("buffered", this.buffered);
            jSONObject.put("volume", this.volume);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.au.bac2.bga3", "tjsonstr2", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("tma_BgAudioState", "", e);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public BgAudioState(Parcel parcel) {
        boolean z;
        this.duration = parcel.readInt();
        this.currentTime = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.paused = z;
        this.buffered = parcel.readLong();
        this.volume = parcel.readInt();
    }

    public static BgAudioState parseFromJSONStr(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            BgAudioState bgAudioState = new BgAudioState();
            bgAudioState.duration = jSONObject.optInt("duration");
            bgAudioState.currentTime = jSONObject.optInt("currentTime");
            bgAudioState.paused = jSONObject.optBoolean("paused");
            bgAudioState.buffered = jSONObject.optLong("buffered");
            bgAudioState.volume = jSONObject.optInt("volume");
            return bgAudioState;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.au.bac2.bga3", "pafjsonstr2", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.printStacktrace(e);
            return null;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.duration);
        parcel.writeInt(this.currentTime);
        parcel.writeByte(this.paused ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.buffered);
        parcel.writeInt(this.volume);
    }
}
