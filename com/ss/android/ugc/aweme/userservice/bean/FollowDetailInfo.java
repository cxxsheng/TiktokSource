package com.ss.android.ugc.aweme.userservice.bean;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FollowDetailInfo implements Serializable {
    public int detailInfoType;
    public String detailUid;

    public final FollowDetailInfo copy(int i, String str) {
        return new FollowDetailInfo(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FollowDetailInfo)) {
            return false;
        }
        FollowDetailInfo followDetailInfo = (FollowDetailInfo) obj;
        return this.detailInfoType == followDetailInfo.detailInfoType && Intrinsics.areEqual(this.detailUid, followDetailInfo.detailUid);
    }

    public int hashCode() {
        int i = this.detailInfoType * 31;
        String str = this.detailUid;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowDetailInfo(detailInfoType=");
        sb.append(this.detailInfoType);
        sb.append(", detailUid=");
        sb.append(this.detailUid);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getDetailInfoType() {
        return this.detailInfoType;
    }

    public final String getDetailUid() {
        return this.detailUid;
    }

    public FollowDetailInfo() {
        this(0, null);
    }

    public final void setDetailInfoType(int i) {
        this.detailInfoType = i;
    }

    public final void setDetailUid(String str) {
        this.detailUid = str;
    }

    public FollowDetailInfo(int i, String str) {
        this.detailInfoType = i;
        this.detailUid = str;
    }
}
