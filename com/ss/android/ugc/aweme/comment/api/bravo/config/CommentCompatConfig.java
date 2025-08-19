package com.ss.android.ugc.aweme.comment.api.bravo.config;

import com.ss.android.ugc.aweme.commercialize.model.CommentStruct;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentCompatConfig {
    public final int LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final Map<String, Object> LJ;
    public final Map<String, Object> LJFF;
    public final boolean LJI;
    public final CommentStruct LJII;
    public final int LJIIIIZZ;
    public final boolean LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;
    public final boolean LJIIL;
    public final String LJIILIIL;
    public final boolean LJIILJJIL;
    public final String LJIILL;
    public final Object LJIILLIIL;
    public final Long LJIIZILJ;
    public final String LJIJ;
    public final int LJIJI;
    public final String LJIJJ;
    public final int LJIJJLI;
    public final String LJIL;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public CommentCompatConfig() {
        Object[] objArr = 0 == true ? 1 : 0;
        Object[] objArr2 = 0 == true ? 1 : 0;
        Object[] objArr3 = 0 == true ? 1 : 0;
        this(0, objArr, null, objArr2, 0 == true ? 1 : 0, objArr3, 8388607);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommentCompatConfig)) {
            return false;
        }
        CommentCompatConfig commentCompatConfig = (CommentCompatConfig) obj;
        return this.LIZ == commentCompatConfig.LIZ && Intrinsics.areEqual(this.LIZIZ, commentCompatConfig.LIZIZ) && this.LIZJ == commentCompatConfig.LIZJ && this.LIZLLL == commentCompatConfig.LIZLLL && Intrinsics.areEqual(this.LJ, commentCompatConfig.LJ) && Intrinsics.areEqual(this.LJFF, commentCompatConfig.LJFF) && this.LJI == commentCompatConfig.LJI && Intrinsics.areEqual(this.LJII, commentCompatConfig.LJII) && this.LJIIIIZZ == commentCompatConfig.LJIIIIZZ && this.LJIIIZ == commentCompatConfig.LJIIIZ && this.LJIIJ == commentCompatConfig.LJIIJ && this.LJIIJJI == commentCompatConfig.LJIIJJI && this.LJIIL == commentCompatConfig.LJIIL && Intrinsics.areEqual(this.LJIILIIL, commentCompatConfig.LJIILIIL) && this.LJIILJJIL == commentCompatConfig.LJIILJJIL && Intrinsics.areEqual(this.LJIILL, commentCompatConfig.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, commentCompatConfig.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, commentCompatConfig.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, commentCompatConfig.LJIJ) && this.LJIJI == commentCompatConfig.LJIJI && Intrinsics.areEqual(this.LJIJJ, commentCompatConfig.LJIJJ) && this.LJIJJLI == commentCompatConfig.LJIJJLI && Intrinsics.areEqual(this.LJIL, commentCompatConfig.LJIL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (((((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        Map<String, Object> map = this.LJ;
        int iHashCode2 = (((((iHashCode + (map == null ? 0 : map.hashCode())) * 31) + this.LJFF.hashCode()) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        CommentStruct commentStruct = this.LJII;
        int iHashCode3 = (((((((((((iHashCode2 + (commentStruct == null ? 0 : commentStruct.hashCode())) * 31) + this.LJIIIIZZ) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31) + (this.LJIIL ? 1231 : 1237)) * 31;
        String str2 = this.LJIILIIL;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LJIILJJIL ? 1231 : 1237)) * 31;
        String str3 = this.LJIILL;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Object obj = this.LJIILLIIL;
        int iHashCode6 = (iHashCode5 + (obj == null ? 0 : obj.hashCode())) * 31;
        Long l = this.LJIIZILJ;
        int iHashCode7 = (iHashCode6 + (l == null ? 0 : l.hashCode())) * 31;
        String str4 = this.LJIJ;
        int iHashCode8 = (((iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.LJIJI) * 31;
        String str5 = this.LJIJJ;
        int iHashCode9 = (((iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.LJIJJLI) * 31;
        String str6 = this.LJIL;
        return iHashCode9 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        return "CommentCompatConfig(pageType=" + this.LIZ + ", enterFrom=" + this.LIZIZ + ", openFromType=" + this.LIZJ + ", source=" + this.LIZLLL + ", extra=" + this.LJ + ", mobExtra=" + this.LJFF + ", isEnableComment=" + this.LJI + ", adCommentStruct=" + this.LJII + ", isLongItem=" + this.LJIIIIZZ + ", isAd=" + this.LJIIIZ + ", ignoreVideoBehavior=" + this.LJIIJ + ", isStoryListPlayer=" + this.LJIIJJI + ", isStory=" + this.LJIIL + ", aidOfCommentReplyVideo=" + this.LJIILIIL + ", isEnterFullScreen=" + this.LJIILJJIL + ", noticeAccountType=" + this.LJIILL + ", feedPlayerContext=" + this.LJIILLIIL + ", favoriteCommentTimestamp=" + this.LJIIZILJ + ", browseRecordStatus=" + this.LJIJ + ", hideStyle=" + this.LJIJI + ", browsePanelTitlePre=" + this.LJIJJ + ", labelType=" + this.LJIJJLI + ", labelText=" + this.LJIL + ')';
    }

    public final Map<String, Object> getMobExtra() {
        return this.LJFF;
    }

    public /* synthetic */ CommentCompatConfig(int i, int i2, Map map, boolean z, CommentStruct commentStruct, boolean z2, int i3) {
        HashMap map2;
        int i4;
        int i5;
        boolean z3 = z2;
        CommentStruct commentStruct2 = commentStruct;
        boolean z4 = z;
        Map map3 = map;
        int i6 = i2;
        int i7 = (i3 & 1) != 0 ? 0 : i;
        i6 = (i3 & 4) != 0 ? 0 : i6;
        map3 = (i3 & 16) != 0 ? null : map3;
        if ((i3 & 32) != 0) {
            map2 = new HashMap();
        } else {
            map2 = null;
        }
        z4 = (i3 & 64) != 0 ? true : z4;
        commentStruct2 = (i3 & 128) != 0 ? null : commentStruct2;
        z3 = (i3 & 512) != 0 ? false : z3;
        if ((524288 & i3) != 0) {
            i4 = -1;
        } else {
            i4 = 0;
        }
        if ((i3 & 2097152) != 0) {
            i5 = -1;
        } else {
            i5 = 0;
        }
        this(i7, null, i6, 0, map3, map2, z4, commentStruct2, 0, z3, false, false, false, null, false, null, null, null, null, i4, null, i5, null);
    }

    public CommentCompatConfig(int i, String str, int i2, int i3, Map<String, Object> map, Map<String, Object> mobExtra, boolean z, CommentStruct commentStruct, int i4, boolean z2, boolean z3, boolean z4, boolean z5, String str2, boolean z6, String str3, Object obj, Long l, String str4, int i5, String str5, int i6, String str6) {
        Intrinsics.checkNotNullParameter(mobExtra, "mobExtra");
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = map;
        this.LJFF = mobExtra;
        this.LJI = z;
        this.LJII = commentStruct;
        this.LJIIIIZZ = i4;
        this.LJIIIZ = z2;
        this.LJIIJ = z3;
        this.LJIIJJI = z4;
        this.LJIIL = z5;
        this.LJIILIIL = str2;
        this.LJIILJJIL = z6;
        this.LJIILL = str3;
        this.LJIILLIIL = obj;
        this.LJIIZILJ = l;
        this.LJIJ = str4;
        this.LJIJI = i5;
        this.LJIJJ = str5;
        this.LJIJJLI = i6;
        this.LJIL = str6;
    }
}
