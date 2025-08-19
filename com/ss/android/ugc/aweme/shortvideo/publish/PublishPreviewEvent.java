package com.ss.android.ugc.aweme.shortvideo.publish;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PublishPreviewEvent {
    public Aweme aweme;
    public String shootWay;

    public final PublishPreviewEvent copy(Aweme aweme, String str) {
        return new PublishPreviewEvent(aweme, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PublishPreviewEvent)) {
            return false;
        }
        PublishPreviewEvent publishPreviewEvent = (PublishPreviewEvent) obj;
        return Intrinsics.areEqual(this.aweme, publishPreviewEvent.aweme) && Intrinsics.areEqual(this.shootWay, publishPreviewEvent.shootWay);
    }

    public int hashCode() {
        Aweme aweme = this.aweme;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        String str = this.shootWay;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishPreviewEvent(aweme=");
        sb.append(this.aweme);
        sb.append(", shootWay=");
        sb.append(this.shootWay);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final String getShootWay() {
        return this.shootWay;
    }

    public PublishPreviewEvent() {
        this(null, null);
    }

    public final void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public final void setShootWay(String str) {
        this.shootWay = str;
    }

    public PublishPreviewEvent(Aweme aweme, String str) {
        this.aweme = aweme;
        this.shootWay = str;
    }
}
