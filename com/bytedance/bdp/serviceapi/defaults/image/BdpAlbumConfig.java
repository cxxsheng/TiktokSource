package com.bytedance.bdp.serviceapi.defaults.image;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BdpAlbumConfig {
    public final int maxDuration;
    public final AlbumMode mode;
    public final int pickMediaType;
    public final int selectMaxCount;

    public final int getMaxDuration() {
        return this.maxDuration;
    }

    public final AlbumMode getMode() {
        return this.mode;
    }

    public final int getPickMediaType() {
        return this.pickMediaType;
    }

    public final int getSelectMaxCount() {
        return this.selectMaxCount;
    }

    public static final class Builder {
        public int maxDuration;
        public AlbumMode mode;
        public int pickMediaType;
        public int selectMaxCount;

        public final BdpAlbumConfig build() {
            return new BdpAlbumConfig(this.pickMediaType, this.selectMaxCount, this.maxDuration, this.mode);
        }

        public Builder() {
            this.pickMediaType = 103;
            this.selectMaxCount = 9;
            this.maxDuration = UserPublishActiveness.INVALID_VALUE;
            this.mode = AlbumMode.CHOICE_COMPRESS;
        }

        public final Builder setPickMediaType(int i) {
            this.pickMediaType = i;
            return this;
        }

        public final Builder setAlbumMode(AlbumMode albumMode) {
            Intrinsics.checkNotNullParameter(albumMode, "albumMode");
            this.mode = albumMode;
            return this;
        }

        public final Builder setMaxDuration(int i) {
            if (i > 0) {
                this.maxDuration = i;
            }
            return this;
        }

        public final Builder setSelectMaxCount(int i) {
            if (i > 0) {
                this.selectMaxCount = i;
            }
            return this;
        }

        public Builder(BdpAlbumConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
            this.pickMediaType = 103;
            this.selectMaxCount = 9;
            this.maxDuration = UserPublishActiveness.INVALID_VALUE;
            this.mode = AlbumMode.CHOICE_COMPRESS;
            this.pickMediaType = config.getPickMediaType();
            this.selectMaxCount = config.getSelectMaxCount();
            this.maxDuration = config.getMaxDuration();
            this.mode = config.getMode();
        }
    }

    public BdpAlbumConfig(int i, int i2, int i3, AlbumMode albumMode) {
        this.pickMediaType = i;
        this.selectMaxCount = i2;
        this.maxDuration = i3;
        this.mode = albumMode;
    }
}
