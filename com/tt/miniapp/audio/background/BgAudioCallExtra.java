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
public class BgAudioCallExtra implements Parcelable {
    public static final Parcelable.Creator<BgAudioCallExtra> CREATOR = new Parcelable.Creator<BgAudioCallExtra>() { // from class: com.tt.miniapp.audio.background.BgAudioCallExtra.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BgAudioCallExtra[] newArray(int i) {
            return new BgAudioCallExtra[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BgAudioCallExtra createFromParcel(Parcel parcel) {
            return new BgAudioCallExtra(parcel);
        }
    };
    public String callAppId;
    public String callProcessName;
    public boolean isGame;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BgAudioCallExtra() {
    }

    public String toJSONStr() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("callAppId", this.callAppId);
            jSONObject.put("callProcessName", this.callProcessName);
            jSONObject.put("isGame", this.isGame);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.au.bac2.bga4", "tjsonstr2", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("BgAudioCallExtra", "toJSONStr", e);
            return null;
        }
    }

    public BgAudioCallExtra(Parcel parcel) {
        boolean z;
        this.callAppId = parcel.readString();
        this.callProcessName = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isGame = z;
    }

    public static BgAudioCallExtra parseFromJSONStr(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            BgAudioCallExtra bgAudioCallExtra = new BgAudioCallExtra();
            bgAudioCallExtra.callAppId = jSONObject.optString("callAppId");
            bgAudioCallExtra.callProcessName = jSONObject.optString("callProcessName");
            bgAudioCallExtra.isGame = jSONObject.optBoolean("isGame");
            return bgAudioCallExtra;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.au.bac2.bga4", "pafjsonstr2", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("BgAudioCallExtra", "parseFromJSONStr", e);
            return null;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.callAppId);
        parcel.writeString(this.callProcessName);
        parcel.writeByte(this.isGame ? (byte) 1 : (byte) 0);
    }
}
