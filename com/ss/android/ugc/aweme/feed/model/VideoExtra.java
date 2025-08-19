package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Serializable;
import org.json.JSONObject;

/* loaded from: classes51.dex */
public class VideoExtra implements Serializable, Parcelable {
    public static final Parcelable.Creator<VideoExtra> CREATOR = new C445510HSg(VideoExtra.class);
    public String definition;
    public String format;
    public int realBitrate;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.realBitrate);
        parcel.writeString(this.format);
        parcel.writeString(this.definition);
    }

    public VideoExtra() {
    }

    public String getDefinition() {
        return this.definition;
    }

    public String getFormat() {
        return this.format;
    }

    public int getRealBitrate() {
        return this.realBitrate;
    }

    public VideoExtra(JSONObject jSONObject) {
        this.realBitrate = jSONObject.optInt("real_bitrate");
        this.format = jSONObject.optString("format");
        this.definition = jSONObject.optString("definition");
    }

    public VideoExtra(Parcel parcel) {
        this.realBitrate = parcel.readInt();
        this.format = parcel.readString();
        this.definition = parcel.readString();
    }

    public static VideoExtra from(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return new VideoExtra(new JSONObject(str));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mo.vid267", "f", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return new VideoExtra();
    }
}
