package com.bytedance.android.livesdkapi.depend.model.gamecp;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AnchorFloatBallGamePromoteNoticeData {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final long LJ;
    public final String LJFF;
    public final Integer LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorFloatBallGamePromoteNoticeData)) {
            return false;
        }
        AnchorFloatBallGamePromoteNoticeData anchorFloatBallGamePromoteNoticeData = (AnchorFloatBallGamePromoteNoticeData) obj;
        return Intrinsics.areEqual(this.LIZ, anchorFloatBallGamePromoteNoticeData.LIZ) && Intrinsics.areEqual(this.LIZIZ, anchorFloatBallGamePromoteNoticeData.LIZIZ) && Intrinsics.areEqual(this.LIZJ, anchorFloatBallGamePromoteNoticeData.LIZJ) && Intrinsics.areEqual(this.LIZLLL, anchorFloatBallGamePromoteNoticeData.LIZLLL) && this.LJ == anchorFloatBallGamePromoteNoticeData.LJ && Intrinsics.areEqual(this.LJFF, anchorFloatBallGamePromoteNoticeData.LJFF) && Intrinsics.areEqual(this.LJI, anchorFloatBallGamePromoteNoticeData.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        long j = this.LJ;
        int iHashCode2 = (((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LJFF.hashCode()) * 31;
        Integer num = this.LJI;
        return iHashCode2 + (num == null ? 0 : num.hashCode());
    }

    public final long getBizMode() {
        return this.LJ;
    }

    public final String getGameIcon() {
        return this.LIZJ;
    }

    public final String getGameId() {
        return this.LJFF;
    }

    public final String getGameName() {
        return this.LIZLLL;
    }

    public final String getIntroduceText() {
        return this.LIZIZ;
    }

    public final String getPromoteText() {
        return this.LIZ;
    }

    public final Integer getTipType() {
        return this.LJI;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorFloatBallGamePromoteNoticeData(promoteText='");
        sb.append(this.LIZ);
        sb.append("', introduceText='");
        sb.append(this.LIZIZ);
        sb.append("', gameIcon='");
        sb.append(this.LIZJ);
        sb.append("', gameName='");
        sb.append(this.LIZLLL);
        sb.append("', bizMode=");
        sb.append(this.LJ);
        sb.append(", gameId='");
        sb.append(this.LJFF);
        sb.append("', tipType=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public AnchorFloatBallGamePromoteNoticeData(String promoteText, String introduceText, String gameIcon, String gameName, long j, String gameId, Integer num) {
        Intrinsics.checkNotNullParameter(promoteText, "promoteText");
        Intrinsics.checkNotNullParameter(introduceText, "introduceText");
        Intrinsics.checkNotNullParameter(gameIcon, "gameIcon");
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        this.LIZ = promoteText;
        this.LIZIZ = introduceText;
        this.LIZJ = gameIcon;
        this.LIZLLL = gameName;
        this.LJ = j;
        this.LJFF = gameId;
        this.LJI = num;
    }
}
