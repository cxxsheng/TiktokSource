package com.bytedance.android.shopping.anchorv4.floatwidget.replay;

import com.bytedance.android.shopping.anchorv4.dto.base.Link;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PlayBackBusinessExtra implements Serializable {

    @SerializedName("living_link_url")
    public final Link livingLinkUrl;

    @SerializedName("replay_link_url")
    public final Link replayLink;

    public final PlayBackBusinessExtra copy(Link link, Link link2) {
        return new PlayBackBusinessExtra(link, link2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlayBackBusinessExtra)) {
            return false;
        }
        PlayBackBusinessExtra playBackBusinessExtra = (PlayBackBusinessExtra) obj;
        return Intrinsics.areEqual(this.replayLink, playBackBusinessExtra.replayLink) && Intrinsics.areEqual(this.livingLinkUrl, playBackBusinessExtra.livingLinkUrl);
    }

    public int hashCode() {
        Link link = this.replayLink;
        int iHashCode = (link == null ? 0 : link.hashCode()) * 31;
        Link link2 = this.livingLinkUrl;
        return iHashCode + (link2 != null ? link2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayBackBusinessExtra(replayLink=");
        sb.append(this.replayLink);
        sb.append(", livingLinkUrl=");
        sb.append(this.livingLinkUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Link getLivingLinkUrl() {
        return this.livingLinkUrl;
    }

    public final Link getReplayLink() {
        return this.replayLink;
    }

    public PlayBackBusinessExtra() {
        this(null, null);
    }

    public PlayBackBusinessExtra(Link link, Link link2) {
        this.replayLink = link;
        this.livingLinkUrl = link2;
    }
}
