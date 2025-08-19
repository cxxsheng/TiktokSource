package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class CapsuleContent {

    @SerializedName("countdown")
    public final Countdown countdown;

    @SerializedName("default_content")
    public final DefaultContent defaultContent;

    @SerializedName("progress_bar")
    public final ProgressBar progressBar;

    public final CapsuleContent copy(DefaultContent defaultContent, ProgressBar progressBar, Countdown countdown) {
        return new CapsuleContent(defaultContent, progressBar, countdown);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CapsuleContent)) {
            return false;
        }
        CapsuleContent capsuleContent = (CapsuleContent) obj;
        return Intrinsics.areEqual(this.defaultContent, capsuleContent.defaultContent) && Intrinsics.areEqual(this.progressBar, capsuleContent.progressBar) && Intrinsics.areEqual(this.countdown, capsuleContent.countdown);
    }

    public int hashCode() {
        DefaultContent defaultContent = this.defaultContent;
        int iHashCode = (defaultContent == null ? 0 : defaultContent.hashCode()) * 31;
        ProgressBar progressBar = this.progressBar;
        int iHashCode2 = (iHashCode + (progressBar == null ? 0 : progressBar.hashCode())) * 31;
        Countdown countdown = this.countdown;
        return iHashCode2 + (countdown != null ? countdown.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CapsuleContent(defaultContent=");
        sb.append(this.defaultContent);
        sb.append(", progressBar=");
        sb.append(this.progressBar);
        sb.append(", countdown=");
        sb.append(this.countdown);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Countdown getCountdown() {
        return this.countdown;
    }

    public final DefaultContent getDefaultContent() {
        return this.defaultContent;
    }

    public final ProgressBar getProgressBar() {
        return this.progressBar;
    }

    public CapsuleContent(DefaultContent defaultContent, ProgressBar progressBar, Countdown countdown) {
        this.defaultContent = defaultContent;
        this.progressBar = progressBar;
        this.countdown = countdown;
    }
}
