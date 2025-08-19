package com.ss.android.ugc.aweme.profile.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class UnreadFooter implements Serializable {

    @SerializedName("duration")
    public final int duration;

    @SerializedName("show_entrance")
    public final int showEntrance;

    @SerializedName("text")
    public final String text;

    @SerializedName("type")
    public final int type;

    public final UnreadFooter copy(int i, String str, int i2, int i3) {
        return new UnreadFooter(i, str, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UnreadFooter)) {
            return false;
        }
        UnreadFooter unreadFooter = (UnreadFooter) obj;
        return this.showEntrance == unreadFooter.showEntrance && Intrinsics.areEqual(this.text, unreadFooter.text) && this.type == unreadFooter.type && this.duration == unreadFooter.duration;
    }

    public int hashCode() {
        int i = this.showEntrance * 31;
        String str = this.text;
        return ((((i + (str == null ? 0 : str.hashCode())) * 31) + this.type) * 31) + this.duration;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UnreadFooter(showEntrance=");
        sb.append(this.showEntrance);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getDuration() {
        return this.duration;
    }

    public final int getShowEntrance() {
        return this.showEntrance;
    }

    public final String getText() {
        return this.text;
    }

    public final int getType() {
        return this.type;
    }

    public UnreadFooter() {
        this(0, "", 0, 0);
    }

    public UnreadFooter(int i, String str, int i2, int i3) {
        this.showEntrance = i;
        this.text = str;
        this.type = i2;
        this.duration = i3;
    }
}
