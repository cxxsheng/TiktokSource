package com.ss.android.ugc.aweme.comment.root.hotspot;

import X.C10W6;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.GroupDataAccessor;
import com.ss.android.ugc.aweme.comment.root.ICommentGroupData;
import com.ss.android.ugc.aweme.comment.root.hotspot.HotSpotPageGroupData;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class HotSpotPageGroupData implements ICommentGroupData {
    public final Comment LIZ;
    public final HotFlowDetail LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HotSpotPageGroupData)) {
            return false;
        }
        HotSpotPageGroupData hotSpotPageGroupData = (HotSpotPageGroupData) obj;
        return Intrinsics.areEqual(this.LIZ, hotSpotPageGroupData.LIZ) && Intrinsics.areEqual(this.LIZIZ, hotSpotPageGroupData.LIZIZ) && Intrinsics.areEqual(this.LIZJ, hotSpotPageGroupData.LIZJ) && this.LIZLLL == hotSpotPageGroupData.LIZLLL && this.LJ == hotSpotPageGroupData.LJ && this.LJFF == hotSpotPageGroupData.LJFF;
    }

    public final int hashCode() {
        Comment comment = this.LIZ;
        int iHashCode = (comment == null ? 0 : comment.hashCode()) * 31;
        HotFlowDetail hotFlowDetail = this.LIZIZ;
        return ((((((((iHashCode + (hotFlowDetail != null ? hotFlowDetail.hashCode() : 0)) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HotSpotPageGroupData(comment=");
        sb.append(this.LIZ);
        sb.append(", hotSpotDetail=");
        sb.append(this.LIZIZ);
        sb.append(", outAid=");
        sb.append(this.LIZJ);
        sb.append(", tabId=");
        sb.append(this.LIZLLL);
        sb.append(", trendingCmtCard=");
        sb.append(this.LJ);
        sb.append(", trendingCmtCardAuthor=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final GroupDataAccessor<HotSpotPageGroupData> createGroupDataAccessor() {
        return new GroupDataAccessor<HotSpotPageGroupData>(this) { // from class: X.0dNL
            @Override // com.ss.android.ugc.aweme.comment.root.GroupDataAccessor, com.ss.android.ugc.aweme.comment.root.IGroupDataAccessor
            public final User getGroupAuthor() {
                Comment comment;
                HotSpotPageGroupData groupData = getGroupData();
                if (groupData != null && (comment = groupData.LIZ) != null) {
                    return comment.getUser();
                }
                return null;
            }

            {
                super(this);
            }

            @Override // com.ss.android.ugc.aweme.comment.root.GroupDataAccessor, com.ss.android.ugc.aweme.comment.root.IGroupDataAccessor
            public final void setCommentCount(long j) {
                Comment comment;
                HotSpotPageGroupData groupData = getGroupData();
                if (groupData != null && (comment = groupData.LIZ) != null) {
                    comment.setReplyCommentTotal(j);
                }
            }

            @Override // com.ss.android.ugc.aweme.comment.root.GroupDataAccessor, com.ss.android.ugc.aweme.comment.root.IGroupDataAccessor
            public final long getCommentCount(long j) {
                Comment comment;
                HotSpotPageGroupData groupData = getGroupData();
                if (groupData != null && (comment = groupData.LIZ) != null) {
                    return comment.getReplyCommentTotal();
                }
                return j;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.comment.root.ICommentGroupData
    public String getGroupId() {
        String cid;
        Comment comment = this.LIZ;
        if (comment == null || (cid = comment.getCid()) == null) {
            return "";
        }
        return cid;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HotSpotPageGroupData(Comment comment, HotFlowDetail hotFlowDetail, String outAid, int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        User user;
        i2 = (i4 & 16) != 0 ? 1 : i2;
        int iLJIL = i3;
        if ((i4 & 32) != 0) {
            if (comment != null) {
                user = comment.getUser();
            } else {
                user = null;
            }
            iLJIL = C10W6.LJIL(user);
        }
        Intrinsics.checkNotNullParameter(outAid, "outAid");
        this.LIZ = comment;
        this.LIZIZ = hotFlowDetail;
        this.LIZJ = outAid;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = iLJIL;
    }
}
