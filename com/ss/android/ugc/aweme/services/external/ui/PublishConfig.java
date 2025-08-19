package com.ss.android.ugc.aweme.services.external.ui;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class PublishConfig {
    public String challenge;
    public String creationId;
    public String enterFrom;
    public String musicId;
    public String shootway;
    public String videoId;
    public String videoPath;

    public static class Builder {
        public PublishConfig config = new PublishConfig();

        public final PublishConfig build() {
            return this.config;
        }

        public final Builder challenge(String challenge) {
            Intrinsics.checkNotNullParameter(challenge, "challenge");
            this.config.setChallenge(challenge);
            return this;
        }

        public final Builder creationId(String creationId) {
            Intrinsics.checkNotNullParameter(creationId, "creationId");
            this.config.setCreationId(creationId);
            return this;
        }

        public final Builder enterFrom(String enterFrom) {
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            this.config.setEnterFrom(enterFrom);
            return this;
        }

        public final Builder musicId(String musicId) {
            Intrinsics.checkNotNullParameter(musicId, "musicId");
            this.config.setMusicId(musicId);
            return this;
        }

        public final Builder shootWay(String shootway) {
            Intrinsics.checkNotNullParameter(shootway, "shootway");
            this.config.setShootway(shootway);
            return this;
        }

        public final Builder videoId(String videoId) {
            Intrinsics.checkNotNullParameter(videoId, "videoId");
            this.config.setVideoId(videoId);
            return this;
        }

        public final Builder videoPath(String path) {
            Intrinsics.checkNotNullParameter(path, "path");
            this.config.setVideoPath(path);
            return this;
        }
    }

    public final String getChallenge() {
        return this.challenge;
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final String getVideoPath() {
        return this.videoPath;
    }

    public final String getCreationId() {
        String str = this.creationId;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("creationId");
        return null;
    }

    public final String getEnterFrom() {
        String str = this.enterFrom;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("enterFrom");
        return null;
    }

    public final String getShootway() {
        String str = this.shootway;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("shootway");
        return null;
    }

    public final void setChallenge(String str) {
        this.challenge = str;
    }

    public final void setMusicId(String str) {
        this.musicId = str;
    }

    public final void setVideoId(String str) {
        this.videoId = str;
    }

    public final void setVideoPath(String str) {
        this.videoPath = str;
    }

    public final void setCreationId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.creationId = str;
    }

    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFrom = str;
    }

    public final void setShootway(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.shootway = str;
    }
}
