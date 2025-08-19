package com.bytedance.ies.xelement.defaultimpl.player.engine.api.common;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class PlayModel {

    @SerializedName("type")
    public final String encryptType;

    @SerializedName("quality")
    public final String quality;

    @SerializedName("video_model")
    public final JsonObject videoModelJsonObj;

    public final PlayModel copy(String str, String str2, JsonObject jsonObject) {
        return new PlayModel(str, str2, jsonObject);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlayModel)) {
            return false;
        }
        PlayModel playModel = (PlayModel) obj;
        return Intrinsics.areEqual(this.quality, playModel.quality) && Intrinsics.areEqual(this.encryptType, playModel.encryptType) && Intrinsics.areEqual(this.videoModelJsonObj, playModel.videoModelJsonObj);
    }

    public int hashCode() {
        String str = this.quality;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.encryptType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        JsonObject jsonObject = this.videoModelJsonObj;
        return iHashCode2 + (jsonObject != null ? jsonObject.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayModel(quality=");
        sb.append(this.quality);
        sb.append(", encryptType=");
        sb.append(this.encryptType);
        sb.append(", videoModelJsonObj=");
        sb.append(this.videoModelJsonObj);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEncryptType() {
        return this.encryptType;
    }

    public final String getQuality() {
        return this.quality;
    }

    public final JsonObject getVideoModelJsonObj() {
        return this.videoModelJsonObj;
    }

    public PlayModel() {
        this("", "", null);
    }

    public final VideoModel getVideoModel() {
        JsonObject jsonObject = this.videoModelJsonObj;
        if (jsonObject != null) {
            return makeVideoModel(jsonObject);
        }
        return null;
    }

    public final Resolution getResolution() {
        String str = this.quality;
        if (Intrinsics.areEqual(str, Quality.EXCELLENT.getDesc())) {
            return Resolution.SuperHigh;
        }
        if (Intrinsics.areEqual(str, Quality.GOOD.getDesc())) {
            return Resolution.H_High;
        }
        if (Intrinsics.areEqual(str, Quality.REGULAR.getDesc())) {
            return Resolution.Standard;
        }
        return Resolution.Standard;
    }

    private final boolean isValid(VideoRef videoRef) {
        if (videoRef.mStatus == 10) {
            return true;
        }
        return false;
    }

    private final VideoModel makeVideoModel(JsonObject jsonObject) {
        try {
            VideoModel videoModel = new VideoModel();
            VideoRef videoRef = new VideoRef();
            videoRef.extractFields(new JSONObject(jsonObject.toString()));
            if (!isValid(videoRef)) {
                return null;
            }
            videoModel.setVideoRef(videoRef);
            return videoModel;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.xe.def3.pl.eng.api.com.PlayModel", "makeVideoModel", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public PlayModel(String str, String str2, JsonObject jsonObject) {
        this.quality = str;
        this.encryptType = str2;
        this.videoModelJsonObj = jsonObject;
    }
}
