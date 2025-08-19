package com.ss.android.ugc.aweme.feed.model.video;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Video;
import java.io.Serializable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class FullscreenMaxCropInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<FullscreenMaxCropInfo> CREATOR = new C445510HSg(FullscreenMaxCropInfo.class);
    public static final Companion Companion = new Companion();
    public double maxCropLeft;
    public double maxCropRight;
    public double maxCropTop;
    public int videoScaleStrategy;

    public static final class Companion {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeDouble(this.maxCropLeft);
        parcel.writeDouble(this.maxCropRight);
        parcel.writeDouble(this.maxCropTop);
        parcel.writeInt(this.videoScaleStrategy);
    }

    public final double getMaxCropLeft() {
        return this.maxCropLeft;
    }

    public final double getMaxCropRight() {
        return this.maxCropRight;
    }

    public final double getMaxCropTop() {
        return this.maxCropTop;
    }

    public final int getVideoScaleStrategy() {
        return this.videoScaleStrategy;
    }

    public FullscreenMaxCropInfo() {
        this.maxCropLeft = -1.0d;
        this.maxCropRight = -1.0d;
        this.maxCropTop = -1.0d;
        this.videoScaleStrategy = 1;
    }

    public final boolean isValid() {
        if (this.maxCropLeft != -1.0d && this.maxCropRight != -1.0d) {
            return true;
        }
        return false;
    }

    public final void setMaxCropLeft(double d) {
        this.maxCropLeft = d;
    }

    public final void setMaxCropRight(double d) {
        this.maxCropRight = d;
    }

    public final void setMaxCropTop(double d) {
        this.maxCropTop = d;
    }

    public final void setVideoScaleStrategy(int i) {
        this.videoScaleStrategy = i;
    }

    public FullscreenMaxCropInfo(Parcel parcel) {
        this.maxCropLeft = -1.0d;
        this.maxCropRight = -1.0d;
        this.maxCropTop = -1.0d;
        this.videoScaleStrategy = 1;
        this.maxCropLeft = parcel.readDouble();
        this.maxCropRight = parcel.readDouble();
        this.maxCropTop = parcel.readDouble();
        this.videoScaleStrategy = parcel.readInt();
    }

    @JvmStatic
    public static final FullscreenMaxCropInfo from(Video video) {
        boolean z;
        Companion.getClass();
        Intrinsics.checkNotNullParameter(video, "video");
        FullscreenMaxCropInfo fullscreenMaxCropInfo = video.maxCropInfo;
        if (fullscreenMaxCropInfo == null) {
            String meta = video.getMeta();
            FullscreenMaxCropInfo fullscreenMaxCropInfo2 = new FullscreenMaxCropInfo();
            video.maxCropInfo = fullscreenMaxCropInfo2;
            if (meta != null && meta.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            fullscreenMaxCropInfo = null;
            if (!z) {
                try {
                    String strOptString = new JSONObject(meta).optString("fullscreen_max_crop");
                    if (strOptString != null && strOptString.length() != 0) {
                        JSONObject jSONObject = new JSONObject(strOptString);
                        fullscreenMaxCropInfo2.setMaxCropLeft(jSONObject.optDouble("maxcrop_left"));
                        fullscreenMaxCropInfo2.setMaxCropRight(jSONObject.optDouble("maxcrop_right"));
                        fullscreenMaxCropInfo2.setMaxCropTop(jSONObject.optDouble("maxcrop_top"));
                        return fullscreenMaxCropInfo2;
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.vi.ful15", "f", "org/json/JSONException", ProfileManager.VERSION);
                    e.toString();
                    return fullscreenMaxCropInfo2;
                }
            }
        }
        return fullscreenMaxCropInfo;
    }
}
