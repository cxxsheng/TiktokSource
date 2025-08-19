package com.ss.android.ugc.aweme.dislike.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AwemeSignal {
    public final String author_id;
    public final Integer enter_profile;
    public final String item_id;
    public final Integer operate_collect;
    public final Integer operate_comment;
    public final Integer operate_digg;
    public final Integer operate_follow;
    public final Integer operate_share;
    public final Long skip_time;

    public final AwemeSignal copy(String str, String str2, Long l, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6) {
        return new AwemeSignal(str, str2, l, num, num2, num3, num4, num5, num6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AwemeSignal)) {
            return false;
        }
        AwemeSignal awemeSignal = (AwemeSignal) obj;
        return Intrinsics.areEqual(this.item_id, awemeSignal.item_id) && Intrinsics.areEqual(this.author_id, awemeSignal.author_id) && Intrinsics.areEqual(this.skip_time, awemeSignal.skip_time) && Intrinsics.areEqual(this.operate_digg, awemeSignal.operate_digg) && Intrinsics.areEqual(this.operate_share, awemeSignal.operate_share) && Intrinsics.areEqual(this.operate_comment, awemeSignal.operate_comment) && Intrinsics.areEqual(this.operate_follow, awemeSignal.operate_follow) && Intrinsics.areEqual(this.enter_profile, awemeSignal.enter_profile) && Intrinsics.areEqual(this.operate_collect, awemeSignal.operate_collect);
    }

    public int hashCode() {
        String str = this.item_id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.author_id;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.skip_time;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.operate_digg;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.operate_share;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.operate_comment;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.operate_follow;
        int iHashCode7 = (iHashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.enter_profile;
        int iHashCode8 = (iHashCode7 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.operate_collect;
        return iHashCode8 + (num6 != null ? num6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeSignal(item_id=");
        sb.append(this.item_id);
        sb.append(", author_id=");
        sb.append(this.author_id);
        sb.append(", skip_time=");
        sb.append(this.skip_time);
        sb.append(", operate_digg=");
        sb.append(this.operate_digg);
        sb.append(", operate_share=");
        sb.append(this.operate_share);
        sb.append(", operate_comment=");
        sb.append(this.operate_comment);
        sb.append(", operate_follow=");
        sb.append(this.operate_follow);
        sb.append(", enter_profile=");
        sb.append(this.enter_profile);
        sb.append(", operate_collect=");
        sb.append(this.operate_collect);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAuthor_id() {
        return this.author_id;
    }

    public final Integer getEnter_profile() {
        return this.enter_profile;
    }

    public final String getItem_id() {
        return this.item_id;
    }

    public final Integer getOperate_collect() {
        return this.operate_collect;
    }

    public final Integer getOperate_comment() {
        return this.operate_comment;
    }

    public final Integer getOperate_digg() {
        return this.operate_digg;
    }

    public final Integer getOperate_follow() {
        return this.operate_follow;
    }

    public final Integer getOperate_share() {
        return this.operate_share;
    }

    public final Long getSkip_time() {
        return this.skip_time;
    }

    public AwemeSignal() {
        this(null, null, 0L, 0, 0, 0, 0, 0, 0);
    }

    public AwemeSignal(String str, String str2, Long l, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6) {
        this.item_id = str;
        this.author_id = str2;
        this.skip_time = l;
        this.operate_digg = num;
        this.operate_share = num2;
        this.operate_comment = num3;
        this.operate_follow = num4;
        this.enter_profile = num5;
        this.operate_collect = num6;
    }
}
