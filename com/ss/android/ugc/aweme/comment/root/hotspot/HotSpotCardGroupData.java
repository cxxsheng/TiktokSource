package com.ss.android.ugc.aweme.comment.root.hotspot;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.GroupDataAccessor;
import com.ss.android.ugc.aweme.comment.root.ICommentGroupData;
import com.ss.android.ugc.aweme.comment.root.hotspot.HotSpotCardGroupData;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class HotSpotCardGroupData implements ICommentGroupData {
    public final Comment LIZ;
    public final HotFlowDetail LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HotSpotCardGroupData)) {
            return false;
        }
        HotSpotCardGroupData hotSpotCardGroupData = (HotSpotCardGroupData) obj;
        return Intrinsics.areEqual(this.LIZ, hotSpotCardGroupData.LIZ) && Intrinsics.areEqual(this.LIZIZ, hotSpotCardGroupData.LIZIZ) && Intrinsics.areEqual(this.LIZJ, hotSpotCardGroupData.LIZJ);
    }

    public final int hashCode() {
        Comment comment = this.LIZ;
        int iHashCode = (comment == null ? 0 : comment.hashCode()) * 31;
        HotFlowDetail hotFlowDetail = this.LIZIZ;
        return ((iHashCode + (hotFlowDetail != null ? hotFlowDetail.hashCode() : 0)) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HotSpotCardGroupData(comment=");
        sb.append(this.LIZ);
        sb.append(", hotSpotDetail=");
        sb.append(this.LIZIZ);
        sb.append(", outAid=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final GroupDataAccessor<HotSpotCardGroupData> createGroupDataAccessor() {
        return new GroupDataAccessor<HotSpotCardGroupData>(this) { // from class: X.0dNM
            @Override // com.ss.android.ugc.aweme.comment.root.GroupDataAccessor, com.ss.android.ugc.aweme.comment.root.IGroupDataAccessor
            public final User getGroupAuthor() {
                Comment comment;
                HotSpotCardGroupData groupData = getGroupData();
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
                HotSpotCardGroupData groupData = getGroupData();
                if (groupData != null && (comment = groupData.LIZ) != null) {
                    comment.setReplyCommentTotal(j);
                }
            }

            @Override // com.ss.android.ugc.aweme.comment.root.GroupDataAccessor, com.ss.android.ugc.aweme.comment.root.IGroupDataAccessor
            public final long getCommentCount(long j) {
                Comment comment;
                HotSpotCardGroupData groupData = getGroupData();
                if (groupData != null && (comment = groupData.LIZ) != null) {
                    return comment.getReplyCommentTotal();
                }
                return j;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.comment.root.ICommentGroupData
    public String getGroupId() {
        String groupIdStr;
        Comment comment = this.LIZ;
        if (comment == null || (groupIdStr = comment.getGroupIdStr()) == null) {
            return "";
        }
        return groupIdStr;
    }

    public HotSpotCardGroupData(Comment comment, HotFlowDetail hotFlowDetail, String outAid) {
        Intrinsics.checkNotNullParameter(outAid, "outAid");
        this.LIZ = comment;
        this.LIZIZ = hotFlowDetail;
        this.LIZJ = outAid;
    }
}
