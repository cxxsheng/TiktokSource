package com.tt.miniapp.cast;

import com.byted.cast.common.source.ServiceInfo;
import java.io.Serializable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class CastInfo implements Serializable {
    public static final Companion Companion = new Companion();
    public boolean isLocalFile;
    public ServiceInfo mServiceInfo;
    public long mStartCastProgress;
    public long mTotalDuration;
    public int mCastVideoType = -100;
    public String mVideoComponentID = "";
    public String mVideoUrl = "";
    public int mMediaType = -1;

    @JvmStatic
    public static final Builder clone2Builder(CastInfo castInfo) {
        return Companion.clone2Builder(castInfo);
    }

    public static final class Builder {
        public static final Companion Companion = new Companion();
        public final CastInfo mCastInfo = new CastInfo();

        public static final class Companion {
        }

        public final CastInfo build() {
            return this.mCastInfo;
        }

        public final Builder setCastVideoType(int i) {
            this.mCastInfo.mCastVideoType = i;
            return this;
        }

        public final Builder setIsLocalFile(boolean z) {
            this.mCastInfo.isLocalFile = z;
            return this;
        }

        public final Builder setMediaType(int i) {
            this.mCastInfo.mMediaType = i;
            return this;
        }

        public final Builder setServiceInfo(ServiceInfo serviceInfo) {
            this.mCastInfo.mServiceInfo = serviceInfo;
            return this;
        }

        public final Builder setStartCastProgress(long j) {
            this.mCastInfo.mStartCastProgress = j;
            return this;
        }

        public final Builder setTotalDuration(long j) {
            this.mCastInfo.mTotalDuration = j;
            return this;
        }

        public final Builder setVideoUrl(String str) {
            this.mCastInfo.mVideoUrl = str;
            return this;
        }

        public final Builder setVideoComponentID(String componentID) {
            Intrinsics.checkNotNullParameter(componentID, "componentID");
            this.mCastInfo.mVideoComponentID = componentID;
            return this;
        }
    }

    public final int castVideoType() {
        return this.mCastVideoType;
    }

    public final boolean isLocalFile() {
        return this.isLocalFile;
    }

    public final int mediaType() {
        return this.mMediaType;
    }

    public final ServiceInfo serviceInfo() {
        return this.mServiceInfo;
    }

    public final long startCastProgress() {
        return this.mStartCastProgress;
    }

    public final long totalDuration() {
        return this.mTotalDuration;
    }

    public final String videoComponentID() {
        return this.mVideoComponentID;
    }

    public final String videoUrl() {
        return this.mVideoUrl;
    }

    public int hashCode() {
        return super.hashCode();
    }

    public final boolean isH5LivePlayer() {
        if (this.mCastVideoType == -104) {
            return true;
        }
        return false;
    }

    public final boolean isH5Video() {
        if (this.mCastVideoType == -103) {
            return true;
        }
        return false;
    }

    public final boolean isH5VideoType() {
        if (!isH5Video() && !isH5LivePlayer()) {
            return false;
        }
        return true;
    }

    public final boolean isNativeLivePlayer() {
        if (this.mCastVideoType == -102) {
            return true;
        }
        return false;
    }

    public final boolean isNativeVideo() {
        if (this.mCastVideoType == -101) {
            return true;
        }
        return false;
    }

    public final boolean isNativeVideoType() {
        if (!isNativeVideo() && !isNativeLivePlayer()) {
            return false;
        }
        return true;
    }

    public static final class Companion {
        @JvmStatic
        public final Builder clone2Builder(CastInfo castInfo) {
            if (castInfo == null) {
                return new Builder();
            }
            Builder builder = new Builder();
            builder.setVideoUrl(castInfo.videoUrl());
            builder.setServiceInfo(castInfo.serviceInfo());
            builder.setTotalDuration(castInfo.totalDuration());
            builder.setStartCastProgress(castInfo.startCastProgress());
            builder.setVideoComponentID(castInfo.videoComponentID());
            builder.setMediaType(castInfo.mediaType());
            builder.setIsLocalFile(castInfo.isLocalFile());
            builder.setCastVideoType(castInfo.castVideoType());
            return builder;
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CastInfo)) {
            return false;
        }
        CastInfo castInfo = (CastInfo) obj;
        if (!Intrinsics.areEqual(this.mVideoComponentID, castInfo.videoComponentID()) || !Intrinsics.areEqual(this.mVideoUrl, castInfo.videoUrl()) || !Intrinsics.areEqual(this.mServiceInfo, castInfo.serviceInfo()) || this.mStartCastProgress != castInfo.startCastProgress() || this.mTotalDuration != castInfo.totalDuration() || this.isLocalFile != castInfo.isLocalFile() || this.mMediaType != castInfo.mediaType() || this.mCastVideoType != castInfo.castVideoType()) {
            return false;
        }
        return true;
    }
}
