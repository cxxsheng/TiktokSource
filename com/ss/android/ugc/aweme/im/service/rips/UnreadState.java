package com.ss.android.ugc.aweme.im.service.rips;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes31.dex */
public final class UnreadState {

    @SerializedName("unread_count")
    public final int LIZ;

    @SerializedName("style")
    public UnreadStyle LIZIZ;

    @SerializedName("unread_thread_count")
    public int LIZJ;

    @SerializedName("group")
    public int LIZLLL;
    public int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UnreadState)) {
            return false;
        }
        UnreadState unreadState = (UnreadState) obj;
        return this.LIZ == unreadState.LIZ && this.LIZIZ == unreadState.LIZIZ && this.LIZJ == unreadState.LIZJ && this.LIZLLL == unreadState.LIZLLL;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        UnreadStyle unreadStyle = this.LIZIZ;
        return ((((i + (unreadStyle == null ? 0 : unreadStyle.hashCode())) * 31) + this.LIZJ) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UnreadState(unreadCount=");
        sb.append(this.LIZ);
        sb.append(", style=");
        sb.append(this.LIZIZ);
        sb.append(", unreadThreadCount=");
        sb.append(this.LIZJ);
        sb.append(", group=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final UnreadStyle LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public UnreadState() {
        this(0, UnreadStyle.Number, 0, 0);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class UnreadStyle {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ UnreadStyle[] $VALUES;
        public static final UnreadStyle Dot;
        public static final UnreadStyle Number;

        public static EnumEntries<UnreadStyle> getEntries() {
            return $ENTRIES;
        }

        public static UnreadStyle[] values() {
            return (UnreadStyle[]) $VALUES.clone();
        }

        static {
            UnreadStyle unreadStyle = new UnreadStyle("Dot", 0);
            Dot = unreadStyle;
            UnreadStyle unreadStyle2 = new UnreadStyle("Number", 1);
            Number = unreadStyle2;
            UnreadStyle[] unreadStyleArr = {unreadStyle, unreadStyle2};
            $VALUES = unreadStyleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(unreadStyleArr);
        }

        public static UnreadStyle valueOf(String str) {
            return (UnreadStyle) Enum.valueOf(UnreadStyle.class, str);
        }

        public UnreadStyle(String str, int i) {
        }
    }

    public final void LJFF(UnreadStyle unreadStyle) {
        this.LIZIZ = unreadStyle;
    }

    public static UnreadState LIZ(UnreadState unreadState, int i) {
        UnreadStyle unreadStyle = unreadState.LIZIZ;
        int i2 = unreadState.LIZJ;
        int i3 = unreadState.LIZLLL;
        unreadState.getClass();
        return new UnreadState(i, unreadStyle, i2, i3);
    }

    public UnreadState(int i, UnreadStyle unreadStyle, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = unreadStyle;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = -1;
    }
}
