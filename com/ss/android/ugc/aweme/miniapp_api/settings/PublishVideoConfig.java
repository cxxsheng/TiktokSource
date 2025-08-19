package com.ss.android.ugc.aweme.miniapp_api.settings;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class PublishVideoConfig {

    @SerializedName("anchors")
    public final AnchorTypeConfig anchorsConfig;

    @SerializedName("open")
    public final int open;

    @SerializedName("stickers")
    public final StickersConfig stickersConfig;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final TitleConfig titleConfig;

    public final PublishVideoConfig copy(int i, StickersConfig stickersConfig, TitleConfig titleConfig, AnchorTypeConfig anchorTypeConfig) {
        return new PublishVideoConfig(i, stickersConfig, titleConfig, anchorTypeConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PublishVideoConfig)) {
            return false;
        }
        PublishVideoConfig publishVideoConfig = (PublishVideoConfig) obj;
        return this.open == publishVideoConfig.open && Intrinsics.areEqual(this.stickersConfig, publishVideoConfig.stickersConfig) && Intrinsics.areEqual(this.titleConfig, publishVideoConfig.titleConfig) && Intrinsics.areEqual(this.anchorsConfig, publishVideoConfig.anchorsConfig);
    }

    public int hashCode() {
        int i = this.open * 31;
        StickersConfig stickersConfig = this.stickersConfig;
        int iHashCode = (i + (stickersConfig == null ? 0 : stickersConfig.hashCode())) * 31;
        TitleConfig titleConfig = this.titleConfig;
        int iHashCode2 = (iHashCode + (titleConfig == null ? 0 : titleConfig.hashCode())) * 31;
        AnchorTypeConfig anchorTypeConfig = this.anchorsConfig;
        return iHashCode2 + (anchorTypeConfig != null ? anchorTypeConfig.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishVideoConfig(open=");
        sb.append(this.open);
        sb.append(", stickersConfig=");
        sb.append(this.stickersConfig);
        sb.append(", titleConfig=");
        sb.append(this.titleConfig);
        sb.append(", anchorsConfig=");
        sb.append(this.anchorsConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AnchorTypeConfig getAnchorsConfig() {
        return this.anchorsConfig;
    }

    public final int getOpen() {
        return this.open;
    }

    public final StickersConfig getStickersConfig() {
        return this.stickersConfig;
    }

    public final TitleConfig getTitleConfig() {
        return this.titleConfig;
    }

    public PublishVideoConfig() {
        this(1, new StickersConfig(1, 1, 1, 1), new TitleConfig(1, 60, 1, 1), new AnchorTypeConfig(1, 1));
    }

    public PublishVideoConfig(int i, StickersConfig stickersConfig, TitleConfig titleConfig, AnchorTypeConfig anchorTypeConfig) {
        this.open = i;
        this.stickersConfig = stickersConfig;
        this.titleConfig = titleConfig;
        this.anchorsConfig = anchorTypeConfig;
    }
}
