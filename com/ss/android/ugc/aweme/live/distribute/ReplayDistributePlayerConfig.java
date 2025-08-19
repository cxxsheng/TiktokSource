package com.ss.android.ugc.aweme.live.distribute;

import android.widget.FrameLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.live.vs.Episode;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ReplayDistributePlayerConfig {
    public final FrameLayout container;
    public final String coverUrl;
    public final Episode episode;
    public final HashMap<String, String> logParams;
    public final ReplayDistributePlayerMuteConfig muteIconConfig;
    public final ReplayDistributePlayerPaidConfig paidBusiness;
    public final String scene;
    public final ReplayDistributePlayerTagConfig tagConfig;

    public final ReplayDistributePlayerConfig copy(String scene, FrameLayout container, Episode episode, String str, ReplayDistributePlayerPaidConfig paidBusiness, ReplayDistributePlayerMuteConfig muteIconConfig, ReplayDistributePlayerTagConfig tagConfig, HashMap<String, String> logParams) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(episode, "episode");
        Intrinsics.checkNotNullParameter(paidBusiness, "paidBusiness");
        Intrinsics.checkNotNullParameter(muteIconConfig, "muteIconConfig");
        Intrinsics.checkNotNullParameter(tagConfig, "tagConfig");
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        return new ReplayDistributePlayerConfig(scene, container, episode, str, paidBusiness, muteIconConfig, tagConfig, logParams);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReplayDistributePlayerConfig)) {
            return false;
        }
        ReplayDistributePlayerConfig replayDistributePlayerConfig = (ReplayDistributePlayerConfig) obj;
        return Intrinsics.areEqual(this.scene, replayDistributePlayerConfig.scene) && Intrinsics.areEqual(this.container, replayDistributePlayerConfig.container) && Intrinsics.areEqual(this.episode, replayDistributePlayerConfig.episode) && Intrinsics.areEqual(this.coverUrl, replayDistributePlayerConfig.coverUrl) && Intrinsics.areEqual(this.paidBusiness, replayDistributePlayerConfig.paidBusiness) && Intrinsics.areEqual(this.muteIconConfig, replayDistributePlayerConfig.muteIconConfig) && Intrinsics.areEqual(this.tagConfig, replayDistributePlayerConfig.tagConfig) && Intrinsics.areEqual(this.logParams, replayDistributePlayerConfig.logParams);
    }

    public int hashCode() {
        int iHashCode = ((((this.scene.hashCode() * 31) + this.container.hashCode()) * 31) + this.episode.hashCode()) * 31;
        String str = this.coverUrl;
        return ((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.paidBusiness.hashCode()) * 31) + this.muteIconConfig.hashCode()) * 31) + this.tagConfig.hashCode()) * 31) + this.logParams.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplayDistributePlayerConfig(scene=");
        sb.append(this.scene);
        sb.append(", container=");
        sb.append(this.container);
        sb.append(", episode=");
        sb.append(this.episode);
        sb.append(", coverUrl=");
        sb.append(this.coverUrl);
        sb.append(", paidBusiness=");
        sb.append(this.paidBusiness);
        sb.append(", muteIconConfig=");
        sb.append(this.muteIconConfig);
        sb.append(", tagConfig=");
        sb.append(this.tagConfig);
        sb.append(", logParams=");
        sb.append(this.logParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final FrameLayout getContainer() {
        return this.container;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final Episode getEpisode() {
        return this.episode;
    }

    public final HashMap<String, String> getLogParams() {
        return this.logParams;
    }

    public final ReplayDistributePlayerMuteConfig getMuteIconConfig() {
        return this.muteIconConfig;
    }

    public final ReplayDistributePlayerPaidConfig getPaidBusiness() {
        return this.paidBusiness;
    }

    public final String getScene() {
        return this.scene;
    }

    public final ReplayDistributePlayerTagConfig getTagConfig() {
        return this.tagConfig;
    }

    public ReplayDistributePlayerConfig(String scene, FrameLayout container, Episode episode, String str, ReplayDistributePlayerPaidConfig paidBusiness, ReplayDistributePlayerMuteConfig muteIconConfig, ReplayDistributePlayerTagConfig tagConfig, HashMap<String, String> logParams) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(episode, "episode");
        Intrinsics.checkNotNullParameter(paidBusiness, "paidBusiness");
        Intrinsics.checkNotNullParameter(muteIconConfig, "muteIconConfig");
        Intrinsics.checkNotNullParameter(tagConfig, "tagConfig");
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        this.scene = scene;
        this.container = container;
        this.episode = episode;
        this.coverUrl = str;
        this.paidBusiness = paidBusiness;
        this.muteIconConfig = muteIconConfig;
        this.tagConfig = tagConfig;
        this.logParams = logParams;
    }
}
