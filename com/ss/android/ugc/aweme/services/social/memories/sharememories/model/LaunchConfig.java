package com.ss.android.ugc.aweme.services.social.memories.sharememories.model;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class LaunchConfig implements Serializable {

    @SerializedName("aggregate_strategy_config")
    public AggregateStrategy aggregateStrategy;

    @SerializedName("force_verify_authorization_inner")
    public boolean forceVerifyAuthorizationInner;

    @SerializedName("has_aweme")
    public boolean hasAweme;

    @SerializedName("is_from_anchor")
    public boolean isFromAnchor;

    @SerializedName("memories_info")
    public MemoriesInfo memoriesInfo;

    @SerializedName("publish_config")
    public PublishConfig publishConfig;

    @SerializedName("topic_list")
    public List<MemoriesThemeVideoServerInfo> themeVideoInfo;

    @SerializedName("ui_config")
    public UIConfig ui;

    @SerializedName(Scene.SCENE_SERVICE)
    public String scene = "flashback";

    @SerializedName("verify_authorization")
    public boolean verifyAuthorization = true;

    @SerializedName("mob_config")
    public Mob mob = new Mob();

    public final AggregateStrategy getAggregateStrategy() {
        return this.aggregateStrategy;
    }

    public final boolean getForceVerifyAuthorizationInner() {
        return this.forceVerifyAuthorizationInner;
    }

    public final boolean getHasAweme() {
        return this.hasAweme;
    }

    public final MemoriesInfo getMemoriesInfo() {
        return this.memoriesInfo;
    }

    public final Mob getMob() {
        return this.mob;
    }

    public final PublishConfig getPublishConfig() {
        return this.publishConfig;
    }

    public final String getScene() {
        return this.scene;
    }

    public final List<MemoriesThemeVideoServerInfo> getThemeVideoInfo() {
        return this.themeVideoInfo;
    }

    public final UIConfig getUi() {
        return this.ui;
    }

    public final boolean getVerifyAuthorization() {
        return this.verifyAuthorization;
    }

    public final boolean isFromAnchor() {
        return this.isFromAnchor;
    }

    public final void setAggregateStrategy(AggregateStrategy aggregateStrategy) {
        this.aggregateStrategy = aggregateStrategy;
    }

    public final void setForceVerifyAuthorizationInner(boolean z) {
        this.forceVerifyAuthorizationInner = z;
    }

    public final void setFromAnchor(boolean z) {
        this.isFromAnchor = z;
    }

    public final void setHasAweme(boolean z) {
        this.hasAweme = z;
    }

    public final void setMemoriesInfo(MemoriesInfo memoriesInfo) {
        this.memoriesInfo = memoriesInfo;
    }

    public final void setMob(Mob mob) {
        this.mob = mob;
    }

    public final void setPublishConfig(PublishConfig publishConfig) {
        this.publishConfig = publishConfig;
    }

    public final void setScene(String str) {
        this.scene = str;
    }

    public final void setThemeVideoInfo(List<MemoriesThemeVideoServerInfo> list) {
        this.themeVideoInfo = list;
    }

    public final void setUi(UIConfig uIConfig) {
        this.ui = uIConfig;
    }

    public final void setVerifyAuthorization(boolean z) {
        this.verifyAuthorization = z;
    }

    public final AggregateStrategy aggregateStrategy(Function1<? super AggregateStrategy, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        AggregateStrategy aggregateStrategy = new AggregateStrategy();
        block.invoke(aggregateStrategy);
        this.aggregateStrategy = aggregateStrategy;
        return aggregateStrategy;
    }

    public final MemoriesInfo memoriesInfo(Function1<? super MemoriesInfo, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        MemoriesInfo memoriesInfo = new MemoriesInfo();
        block.invoke(memoriesInfo);
        this.memoriesInfo = memoriesInfo;
        return memoriesInfo;
    }

    public final Mob mob(Function1<? super Mob, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Mob mob = new Mob();
        block.invoke(mob);
        this.mob = mob;
        return mob;
    }

    public final PublishConfig publish(Function1<? super PublishConfig, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        PublishConfig publishConfig = new PublishConfig();
        block.invoke(publishConfig);
        this.publishConfig = publishConfig;
        return publishConfig;
    }

    public final UIConfig ui(Function1<? super UIConfig, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        UIConfig uIConfig = new UIConfig();
        block.invoke(uIConfig);
        this.ui = uIConfig;
        return uIConfig;
    }
}
