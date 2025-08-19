package com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class BubbleButton {

    @SerializedName("jump_url")
    public final String jumpUrl;

    @SerializedName("text")
    public final String text;

    @SerializedName("track_params")
    public final Map<String, Object> trackParams;

    public final BubbleButton copy(String str, String str2, Map<String, ? extends Object> map) {
        return new BubbleButton(str, str2, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BubbleButton)) {
            return false;
        }
        BubbleButton bubbleButton = (BubbleButton) obj;
        return Intrinsics.areEqual(this.text, bubbleButton.text) && Intrinsics.areEqual(this.jumpUrl, bubbleButton.jumpUrl) && Intrinsics.areEqual(this.trackParams, bubbleButton.trackParams);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.jumpUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, Object> map = this.trackParams;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BubbleButton(text=");
        sb.append(this.text);
        sb.append(", jumpUrl=");
        sb.append(this.jumpUrl);
        sb.append(", trackParams=");
        sb.append(this.trackParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final String getText() {
        return this.text;
    }

    public final Map<String, Object> getTrackParams() {
        return this.trackParams;
    }

    public BubbleButton() {
        this(null, null, null);
    }

    public BubbleButton(String str, String str2, Map<String, ? extends Object> map) {
        this.text = str;
        this.jumpUrl = str2;
        this.trackParams = map;
    }
}
