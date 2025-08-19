package com.ss.android.ugc.aweme.comment.root.hotspot;

import com.ss.android.ugc.aweme.comment.root.GroupDataAccessor;
import com.ss.android.ugc.aweme.comment.root.ICommentGroupData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class HotSpotPageInputGroupData implements ICommentGroupData {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HotSpotPageInputGroupData) {
            return CheckNpe.checkEqual(((HotSpotPageInputGroupData) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HotSpotPageInputGroupData:%s,%s", LIZ());
    }

    @Override // com.ss.android.ugc.aweme.comment.root.ICommentGroupData
    public String getGroupId() {
        return this.LIZ;
    }

    public final GroupDataAccessor<HotSpotPageInputGroupData> createGroupDataAccessor() {
        return new GroupDataAccessor<HotSpotPageInputGroupData>(this) { // from class: X.0ddM
            @Override // com.ss.android.ugc.aweme.comment.root.GroupDataAccessor, com.ss.android.ugc.aweme.comment.root.IGroupDataAccessor
            public final long getCommentCount(long j) {
                return -1L;
            }

            {
                super(this);
            }
        };
    }

    public HotSpotPageInputGroupData(String sentenceId, String outAid) {
        Intrinsics.checkNotNullParameter(sentenceId, "sentenceId");
        Intrinsics.checkNotNullParameter(outAid, "outAid");
        this.LIZ = sentenceId;
        this.LIZIZ = outAid;
    }
}
