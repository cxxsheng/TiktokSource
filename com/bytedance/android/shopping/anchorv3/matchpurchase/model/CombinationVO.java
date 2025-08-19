package com.bytedance.android.shopping.anchorv3.matchpurchase.model;

import X.C2261408mn;
import X.C2261908ms;
import com.bytedance.android.ec.model.response.anchorv3.matchpurchase.Point;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class CombinationVO implements Serializable {
    public final int headImageHeight;
    public final C2261908ms instructBoard;
    public final boolean needGradientBg;
    public final List<Point> positions;
    public final List<C2261408mn> tags;
    public final boolean v4Head;

    public final CombinationVO copy(int i, List<C2261408mn> tags, List<Point> positions, C2261908ms c2261908ms, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(positions, "positions");
        return new CombinationVO(i, tags, positions, c2261908ms, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CombinationVO)) {
            return false;
        }
        CombinationVO combinationVO = (CombinationVO) obj;
        return this.headImageHeight == combinationVO.headImageHeight && Intrinsics.areEqual(this.tags, combinationVO.tags) && Intrinsics.areEqual(this.positions, combinationVO.positions) && Intrinsics.areEqual(this.instructBoard, combinationVO.instructBoard) && this.needGradientBg == combinationVO.needGradientBg && this.v4Head == combinationVO.v4Head;
    }

    public int hashCode() {
        int iHashCode = ((((this.headImageHeight * 31) + this.tags.hashCode()) * 31) + this.positions.hashCode()) * 31;
        C2261908ms c2261908ms = this.instructBoard;
        return ((((iHashCode + (c2261908ms == null ? 0 : c2261908ms.hashCode())) * 31) + (this.needGradientBg ? 1231 : 1237)) * 31) + (this.v4Head ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CombinationVO(headImageHeight=");
        sb.append(this.headImageHeight);
        sb.append(", tags=");
        sb.append(this.tags);
        sb.append(", positions=");
        sb.append(this.positions);
        sb.append(", instructBoard=");
        sb.append(this.instructBoard);
        sb.append(", needGradientBg=");
        sb.append(this.needGradientBg);
        sb.append(", v4Head=");
        sb.append(this.v4Head);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getHeadImageHeight() {
        return this.headImageHeight;
    }

    public final C2261908ms getInstructBoard() {
        return this.instructBoard;
    }

    public final boolean getNeedGradientBg() {
        return this.needGradientBg;
    }

    public final List<Point> getPositions() {
        return this.positions;
    }

    public final List<C2261408mn> getTags() {
        return this.tags;
    }

    public final boolean getV4Head() {
        return this.v4Head;
    }

    public CombinationVO(int i, List<C2261408mn> tags, List<Point> positions, C2261908ms c2261908ms, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(positions, "positions");
        this.headImageHeight = i;
        this.tags = tags;
        this.positions = positions;
        this.instructBoard = c2261908ms;
        this.needGradientBg = z;
        this.v4Head = z2;
    }
}
