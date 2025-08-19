package com.ss.android.ugc.aweme.comment.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentRequstModel {
    public final Aweme aweme;
    public final long cursor;
    public final String eventType;
    public final String insertCids;
    public final Integer isFamiliarWaterFall;

    public CommentRequstModel() {
        this(null, null, 0L, null, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommentRequstModel)) {
            return false;
        }
        CommentRequstModel commentRequstModel = (CommentRequstModel) obj;
        return Intrinsics.areEqual(this.aweme, commentRequstModel.aweme) && Intrinsics.areEqual(this.eventType, commentRequstModel.eventType) && this.cursor == commentRequstModel.cursor && Intrinsics.areEqual(this.insertCids, commentRequstModel.insertCids) && Intrinsics.areEqual(this.isFamiliarWaterFall, commentRequstModel.isFamiliarWaterFall);
    }

    public final int hashCode() {
        Aweme aweme = this.aweme;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        String str = this.eventType;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j = this.cursor;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.insertCids;
        int iHashCode3 = (i + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.isFamiliarWaterFall;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentRequstModel(aweme=");
        sb.append(this.aweme);
        sb.append(", eventType=");
        sb.append(this.eventType);
        sb.append(", cursor=");
        sb.append(this.cursor);
        sb.append(", insertCids=");
        sb.append(this.insertCids);
        sb.append(", isFamiliarWaterFall=");
        sb.append(this.isFamiliarWaterFall);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Aweme LIZ() {
        return this.aweme;
    }

    public final long LIZIZ() {
        return this.cursor;
    }

    public final String LIZJ() {
        return this.eventType;
    }

    public final String LIZLLL() {
        return this.insertCids;
    }

    public final Integer LJ() {
        return this.isFamiliarWaterFall;
    }

    public CommentRequstModel(Aweme aweme, String str, long j, Integer num, int i) {
        aweme = (i & 1) != 0 ? null : aweme;
        str = (i & 2) != 0 ? null : str;
        j = (i & 4) != 0 ? 0L : j;
        num = (i & 16) != 0 ? null : num;
        this.aweme = aweme;
        this.eventType = str;
        this.cursor = j;
        this.insertCids = null;
        this.isFamiliarWaterFall = num;
    }
}
