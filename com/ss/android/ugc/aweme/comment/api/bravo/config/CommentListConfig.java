package com.ss.android.ugc.aweme.comment.api.bravo.config;

import X.InterfaceC1033230csw;
import androidx.core.view.ViewCompat;
import com.huawei.updatesdk.service.appmgr.bean.a;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.cmtpage.viewmodel.CmtDialogViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentListConfig {
    public final List<String> LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final List<String> LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;
    public final boolean LJIIL;
    public final boolean LJIILIIL;
    public final List<String> LJIILJJIL;
    public final String LJIILL;
    public final int LJIILLIIL;
    public final boolean LJIIZILJ;
    public final Integer LJIJ;
    public final String LJIJI;
    public final String LJIJJ;
    public final String LJIJJLI;
    public final String LJIL;
    public final String LJJ;
    public final int LJJI;
    public final InterfaceC1033230csw LJJIFFI;
    public final boolean LJJII;

    public CommentListConfig() {
        this(null, false, false, false, false, null, false, false, false, false, false, false, false, null, null, 0, false, null, null, null, null, null, null, 0, null, 134217727);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommentListConfig)) {
            return false;
        }
        CommentListConfig commentListConfig = (CommentListConfig) obj;
        return Intrinsics.areEqual(this.LIZ, commentListConfig.LIZ) && this.LIZIZ == commentListConfig.LIZIZ && this.LIZJ == commentListConfig.LIZJ && this.LIZLLL == commentListConfig.LIZLLL && this.LJ == commentListConfig.LJ && Intrinsics.areEqual(this.LJFF, commentListConfig.LJFF) && this.LJI == commentListConfig.LJI && this.LJII == commentListConfig.LJII && this.LJIIIIZZ == commentListConfig.LJIIIIZZ && this.LJIIIZ == commentListConfig.LJIIIZ && this.LJIIJ == commentListConfig.LJIIJ && this.LJIIJJI == commentListConfig.LJIIJJI && this.LJIIL == commentListConfig.LJIIL && this.LJIILIIL == commentListConfig.LJIILIIL && Intrinsics.areEqual(this.LJIILJJIL, commentListConfig.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, commentListConfig.LJIILL) && this.LJIILLIIL == commentListConfig.LJIILLIIL && this.LJIIZILJ == commentListConfig.LJIIZILJ && Intrinsics.areEqual(this.LJIJ, commentListConfig.LJIJ) && Intrinsics.areEqual(this.LJIJI, commentListConfig.LJIJI) && Intrinsics.areEqual(this.LJIJJ, commentListConfig.LJIJJ) && Intrinsics.areEqual(this.LJIJJLI, commentListConfig.LJIJJLI) && Intrinsics.areEqual(this.LJIL, commentListConfig.LJIL) && Intrinsics.areEqual(this.LJJ, commentListConfig.LJJ) && this.LJJI == commentListConfig.LJJI && Intrinsics.areEqual(this.LJJIFFI, commentListConfig.LJJIFFI) && this.LJJII == commentListConfig.LJJII;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((((((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF.hashCode()) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31) + (this.LJIIL ? 1231 : 1237)) * 31) + (this.LJIILIIL ? 1231 : 1237)) * 31) + this.LJIILJJIL.hashCode()) * 31) + this.LJIILL.hashCode()) * 31) + this.LJIILLIIL) * 31) + (this.LJIIZILJ ? 1231 : 1237)) * 31;
        Integer num = this.LJIJ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LJIJI;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIJJ;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIJJLI;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIL;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJJ;
        int iHashCode7 = (((iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.LJJI) * 31;
        InterfaceC1033230csw interfaceC1033230csw = this.LJJIFFI;
        return ((iHashCode7 + (interfaceC1033230csw != null ? interfaceC1033230csw.hashCode() : 0)) * 31) + (this.LJJII ? 1231 : 1237);
    }

    public final String toString() {
        return "CommentListConfig(topCIDs=" + this.LIZ + ", showReplyWithInsert=" + this.LIZIZ + ", isForceOpenReply=" + this.LIZJ + ", isForceHideKeyboard=" + this.LIZLLL + ", isForceRefresh=" + this.LJ + ", hintCIDs=" + this.LJFF + ", showInDialog=" + this.LJI + ", showCommentCount=" + this.LJII + ", showDiggBury=" + this.LJIIIIZZ + ", showBury=" + this.LJIIIZ + ", showReply=" + this.LJIIJ + ", itemClickDisabled=" + this.LJIIJJI + ", avatarClickDisabled=" + this.LJIIL + ", itemLongPressDisabled=" + this.LJIILIIL + ", longPressFunctions=" + this.LJIILJJIL + ", longPanelStrategy=" + this.LJIILL + ", locatePageType=" + this.LJIILLIIL + ", canShowTimeComment=" + this.LJIIZILJ + ", withStingType=" + this.LJIJ + ", insertRefId=" + this.LJIJI + ", insertLikeUserIds=" + this.LJIJJ + ", collectUserIds=" + this.LJIJJLI + ", insertBrowseUserIds=" + this.LJIL + ", insertProductCids=" + this.LJJ + ", forceShowReplyForCid=" + this.LJJI + ", dataRequest=" + this.LJJIFFI + ", showTitle=" + this.LJJII + ')';
    }

    public CommentListConfig(List list, boolean z, boolean z2, boolean z3, boolean z4, List list2, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, List list3, String str, int i, boolean z12, Integer num, String str2, String str3, String str4, String str5, String str6, int i2, CmtDialogViewModel cmtDialogViewModel, int i3) {
        boolean z13 = z8;
        boolean z14 = z7;
        boolean z15 = z6;
        boolean z16 = z5;
        List hintCIDs = list2;
        boolean z17 = z4;
        boolean z18 = z3;
        boolean z19 = z2;
        boolean z20 = z;
        boolean z21 = z10;
        List topCIDs = list;
        int i4 = i2;
        String str7 = str6;
        String str8 = str5;
        String str9 = str4;
        String str10 = str3;
        Integer num2 = num;
        int i5 = i;
        List longPressFunctions = list3;
        boolean z22 = z12;
        String longPanelStrategy = str;
        String str11 = str2;
        boolean z23 = z11;
        topCIDs = (i3 & 1) != 0 ? CollectionsKt__CollectionsKt.emptyList() : topCIDs;
        z20 = (i3 & 2) != 0 ? false : z20;
        z19 = (i3 & 4) != 0 ? false : z19;
        z18 = (i3 & 8) != 0 ? false : z18;
        z17 = (i3 & 16) != 0 ? false : z17;
        hintCIDs = (i3 & 32) != 0 ? CollectionsKt__CollectionsKt.emptyList() : hintCIDs;
        z16 = (i3 & 64) != 0 ? false : z16;
        z15 = (i3 & 128) != 0 ? true : z15;
        z14 = (i3 & 256) != 0 ? true : z14;
        z13 = (i3 & 512) != 0 ? true : z13;
        boolean z24 = (i3 & 1024) == 0 ? z9 : true;
        z21 = (i3 & 2048) != 0 ? false : z21;
        z23 = (i3 & 4096) != 0 ? false : z23;
        longPressFunctions = (i3 & 16384) != 0 ? new ArrayList() : longPressFunctions;
        longPanelStrategy = (32768 & i3) != 0 ? "default" : longPanelStrategy;
        i5 = (65536 & i3) != 0 ? -1 : i5;
        z22 = (131072 & i3) != 0 ? false : z22;
        num2 = (i3 & 262144) != 0 ? null : num2;
        str11 = (i3 & 524288) != 0 ? null : str11;
        str10 = (i3 & 1048576) != 0 ? null : str10;
        str9 = (i3 & 2097152) != 0 ? null : str9;
        str8 = (i3 & 4194304) != 0 ? null : str8;
        str7 = (i3 & 8388608) != 0 ? null : str7;
        i4 = (i3 & ViewCompat.MEASURED_STATE_TOO_SMALL) != 0 ? 0 : i4;
        CmtDialogViewModel cmtDialogViewModel2 = (i3 & a.PARSE_IS_REMOVABLE_PREINSTALLED_APK) == 0 ? cmtDialogViewModel : null;
        Intrinsics.checkNotNullParameter(topCIDs, "topCIDs");
        Intrinsics.checkNotNullParameter(hintCIDs, "hintCIDs");
        Intrinsics.checkNotNullParameter(longPressFunctions, "longPressFunctions");
        Intrinsics.checkNotNullParameter(longPanelStrategy, "longPanelStrategy");
        this.LIZ = topCIDs;
        this.LIZIZ = z20;
        this.LIZJ = z19;
        this.LIZLLL = z18;
        this.LJ = z17;
        this.LJFF = hintCIDs;
        this.LJI = z16;
        this.LJII = z15;
        this.LJIIIIZZ = z14;
        this.LJIIIZ = z13;
        this.LJIIJ = z24;
        this.LJIIJJI = z21;
        this.LJIIL = z23;
        this.LJIILIIL = false;
        this.LJIILJJIL = longPressFunctions;
        this.LJIILL = longPanelStrategy;
        this.LJIILLIIL = i5;
        this.LJIIZILJ = z22;
        this.LJIJ = num2;
        this.LJIJI = str11;
        this.LJIJJ = str10;
        this.LJIJJLI = str9;
        this.LJIL = str8;
        this.LJJ = str7;
        this.LJJI = i4;
        this.LJJIFFI = cmtDialogViewModel2;
        this.LJJII = false;
    }
}
