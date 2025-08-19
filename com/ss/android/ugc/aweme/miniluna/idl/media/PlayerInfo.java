package com.ss.android.ugc.aweme.miniluna.idl.media;

import X.C102S;
import X.C2199771AwO;
import X.C2199781AwP;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class PlayerInfo {
    public static final C2199781AwP Companion = new Object() { // from class: X.1AwP
    };
    public static final PlayerInfo EMPTY = new PlayerInfo();
    public long expireAt;
    public AVMediaType mMediaType;
    public transient VideoModel mVideoModel;
    public String mediaId = "";
    public String urlPlayerInfo = "";

    @SerializedName("video_model")
    public String videoModelString = "";
    public Integer videoModelType;

    public final long getExpireAt() {
        return this.expireAt;
    }

    public final String getMediaId() {
        return this.mediaId;
    }

    public final String getUrlPlayerInfo() {
        return this.urlPlayerInfo;
    }

    public final String getVideoModelString() {
        return this.videoModelString;
    }

    public final Integer getVideoModelType() {
        return this.videoModelType;
    }

    private final long currentServerTime() {
        return C102S.LIZIZ();
    }

    public final AVMediaType getMediaType() {
        AVMediaType aVMediaType = this.mMediaType;
        if (aVMediaType != null) {
            return aVMediaType;
        }
        updateMediaTypeByVideoModel();
        return this.mMediaType;
    }

    public final boolean isExpired() {
        if (C102S.LIZIZ() >= this.expireAt) {
            return true;
        }
        return false;
    }

    public final VideoModel getVideoModel() {
        VideoModel videoModelStringToVideoModel;
        VideoModel videoModel = this.mVideoModel;
        if (videoModel != null) {
            return videoModel;
        }
        if (StringExtKt.isNotNullOrEmpty(this.videoModelString)) {
            String str = this.videoModelString;
            if (str != null) {
                videoModelStringToVideoModel = stringToVideoModel(str);
            } else {
                videoModelStringToVideoModel = null;
            }
            this.mVideoModel = videoModelStringToVideoModel;
        }
        return this.mVideoModel;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void updateMediaTypeByVideoModel() {
        /*
            r2 = this;
            com.ss.ttvideoengine.model.VideoModel r0 = r2.getVideoModel()
            if (r0 == 0) goto L1d
            com.ss.ttvideoengine.model.VideoRef r1 = r0.getVideoRef()
            if (r1 != 0) goto L10
            com.ss.ttvideoengine.model.VideoRef r1 = r0.videoRef
            if (r1 == 0) goto L25
        L10:
            r0 = 7
            int r1 = r1.getValueInt(r0)
            int r0 = com.ss.ttvideoengine.model.VideoRef.TYPE_VIDEO
            if (r1 != r0) goto L1e
            com.ss.android.ugc.aweme.miniluna.idl.media.AVMediaType r0 = com.ss.android.ugc.aweme.miniluna.idl.media.AVMediaType.MEDIA_VIDEO
        L1b:
            r2.mMediaType = r0
        L1d:
            return
        L1e:
            int r0 = com.ss.ttvideoengine.model.VideoRef.TYPE_AUDIO
            if (r1 != r0) goto L25
            com.ss.android.ugc.aweme.miniluna.idl.media.AVMediaType r0 = com.ss.android.ugc.aweme.miniluna.idl.media.AVMediaType.MEDIA_AUDIO
            goto L1b
        L25:
            r0 = 0
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniluna.idl.media.PlayerInfo.updateMediaTypeByVideoModel():void");
    }

    public final MediaResType getMediaResType() {
        C2199771AwO c2199771AwO = MediaResType.Companion;
        Integer num = this.videoModelType;
        c2199771AwO.getClass();
        for (MediaResType mediaResType : MediaResType.values()) {
            int value = mediaResType.getValue();
            if (num != null && value == num.intValue()) {
                return mediaResType;
            }
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n                mediaId: ");
        sb.append(this.mediaId);
        sb.append("\n                urlPlayerInfo: ");
        sb.append(this.urlPlayerInfo);
        sb.append("\n                expireAt: ");
        sb.append(this.expireAt);
        sb.append("\n                current: ");
        sb.append(currentServerTime());
        sb.append("\n                isExpired: ");
        sb.append(isExpired());
        sb.append("\n                mMediaType: ");
        sb.append(this.mMediaType);
        sb.append("\n                videoModelString: ");
        sb.append(this.videoModelString);
        sb.append("\"\n                videoModelType: ");
        sb.append(this.videoModelType);
        sb.append("\n            ");
        return StringBuilderCache.release(sb);
    }

    public final void setExpireAt(long j) {
        this.expireAt = j;
    }

    public final void setVideoModelType(Integer num) {
        this.videoModelType = num;
    }

    public final void setMediaId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mediaId = str;
    }

    public final void setUrlPlayerInfo(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.urlPlayerInfo = str;
    }

    public final void setVideoModelString(String str) {
        this.videoModelString = str;
        this.mVideoModel = null;
    }

    private final boolean isValid(VideoRef videoRef) {
        if (videoRef.mStatus == 10) {
            return true;
        }
        return false;
    }

    private final VideoModel stringToVideoModel(String str) {
        boolean z;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        try {
            VideoModel videoModel = new VideoModel();
            VideoRef videoRef = new VideoRef();
            videoRef.extractFields(new JSONObject(str));
            if (!isValid(videoRef)) {
                return null;
            }
            videoModel.setVideoRef(videoRef);
            return videoModel;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min4.idl3.med.PlayerInfo", "stringToVideoModel", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
