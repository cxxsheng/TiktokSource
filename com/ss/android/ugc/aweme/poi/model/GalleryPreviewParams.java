package com.ss.android.ugc.aweme.poi.model;

import com.ss.android.ugc.aweme.poi.service.IPoiService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class GalleryPreviewParams {
    public final List<String> LIZ;
    public final List<String> LIZIZ;
    public final Map<String, Map<String, String>> LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final int LJI;
    public final boolean LJII;
    public final Integer LJIIIIZZ;
    public final String LJIIIZ;
    public final HashMap<String, String> LJIIJ;
    public final IPoiService.LongClickListener LJIIJJI;
    public final String LJIIL;
    public final Boolean LJIILIIL;
    public final Boolean LJIILJJIL;
    public final Boolean LJIILL;
    public final Function1<Integer, Unit> LJIILLIIL;
    public final Function0<Unit> LJIIZILJ;

    public GalleryPreviewParams() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GalleryPreviewParams)) {
            return false;
        }
        GalleryPreviewParams galleryPreviewParams = (GalleryPreviewParams) obj;
        return Intrinsics.areEqual(this.LIZ, galleryPreviewParams.LIZ) && Intrinsics.areEqual(this.LIZIZ, galleryPreviewParams.LIZIZ) && Intrinsics.areEqual(this.LIZJ, galleryPreviewParams.LIZJ) && this.LIZLLL == galleryPreviewParams.LIZLLL && this.LJ == galleryPreviewParams.LJ && this.LJFF == galleryPreviewParams.LJFF && this.LJI == galleryPreviewParams.LJI && this.LJII == galleryPreviewParams.LJII && Intrinsics.areEqual(this.LJIIIIZZ, galleryPreviewParams.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, galleryPreviewParams.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, galleryPreviewParams.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, galleryPreviewParams.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, galleryPreviewParams.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, galleryPreviewParams.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, galleryPreviewParams.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, galleryPreviewParams.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, galleryPreviewParams.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, galleryPreviewParams.LJIIZILJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, Map<String, String>> map = this.LIZJ;
        int iHashCode3 = (((((((((((iHashCode2 + (map == null ? 0 : map.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + this.LJI) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        Integer num = this.LJIIIIZZ;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LJIIIZ;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        HashMap<String, String> map2 = this.LJIIJ;
        int iHashCode6 = (iHashCode5 + (map2 == null ? 0 : map2.hashCode())) * 31;
        IPoiService.LongClickListener longClickListener = this.LJIIJJI;
        int iHashCode7 = (iHashCode6 + (longClickListener == null ? 0 : longClickListener.hashCode())) * 31;
        String str2 = this.LJIIL;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.LJIILIIL;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJIILJJIL;
        int iHashCode10 = (iHashCode9 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LJIILL;
        int iHashCode11 = (iHashCode10 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Function1<Integer, Unit> function1 = this.LJIILLIIL;
        int iHashCode12 = (iHashCode11 + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function0<Unit> function0 = this.LJIIZILJ;
        return iHashCode12 + (function0 != null ? function0.hashCode() : 0);
    }

    public final String toString() {
        return "GalleryPreviewParams(sourceImageList=" + this.LIZ + ", titleList=" + this.LIZIZ + ", headerMap=" + this.LIZJ + ", enableDownload=" + this.LIZLLL + ", enableInfiniteLoop=" + this.LJ + ", enableDragDismiss=" + this.LJFF + ", position=" + this.LJI + ", showCloseButton=" + this.LJII + ", theme=" + this.LJIIIIZZ + ", trackerData=" + this.LJIIIZ + ", extraParams=" + this.LJIIJ + ", longClickListener=" + this.LJIIJJI + ", uniqueId=" + this.LJIIL + ", useHighQuality=" + this.LJIILIIL + ", enableShield=" + this.LJIILJJIL + ", enableLooperPageSelected=" + this.LJIILL + ", onPageSelected=" + this.LJIILLIIL + ", onDialogDismiss=" + this.LJIIZILJ + ')';
    }

    public GalleryPreviewParams(List sourceImageList, List list, Map map, boolean z, boolean z2, boolean z3, int i, boolean z4, Integer num, String str, HashMap map2, IPoiService.LongClickListener longClickListener, String str2, Boolean bool, Boolean bool2, Boolean bool3, Function1 function1, Function0 function0, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        int i3 = i;
        boolean z5 = z3;
        boolean z6 = z2;
        boolean z7 = z;
        Map map3 = map;
        String str3 = str2;
        IPoiService.LongClickListener longClickListener2 = longClickListener;
        HashMap map4 = map2;
        String str4 = str;
        Integer num2 = num;
        Boolean bool4 = bool3;
        Function1 function12 = function1;
        Function0 function02 = function0;
        Boolean bool5 = bool2;
        Boolean bool6 = bool;
        List arrayList = (i2 & 2) != 0 ? new ArrayList() : list;
        map3 = (i2 & 4) != 0 ? null : map3;
        z7 = (i2 & 8) != 0 ? false : z7;
        z6 = (i2 & 16) != 0 ? false : z6;
        z5 = (i2 & 32) != 0 ? false : z5;
        i3 = (i2 & 64) != 0 ? 0 : i3;
        boolean z8 = (i2 & 128) == 0 ? z4 : false;
        num2 = (i2 & 256) != 0 ? null : num2;
        str4 = (i2 & 512) != 0 ? "" : str4;
        map4 = (i2 & 1024) != 0 ? new HashMap() : map4;
        longClickListener2 = (i2 & 2048) != 0 ? null : longClickListener2;
        str3 = (i2 & 4096) != 0 ? null : str3;
        bool6 = (i2 & 8192) != 0 ? Boolean.FALSE : bool6;
        bool5 = (i2 & 16384) != 0 ? Boolean.FALSE : bool5;
        bool4 = (32768 & i2) != 0 ? Boolean.FALSE : bool4;
        function12 = (65536 & i2) != 0 ? null : function12;
        function02 = (i2 & 131072) != 0 ? null : function02;
        Intrinsics.checkNotNullParameter(sourceImageList, "sourceImageList");
        this.LIZ = sourceImageList;
        this.LIZIZ = arrayList;
        this.LIZJ = map3;
        this.LIZLLL = z7;
        this.LJ = z6;
        this.LJFF = z5;
        this.LJI = i3;
        this.LJII = z8;
        this.LJIIIIZZ = num2;
        this.LJIIIZ = str4;
        this.LJIIJ = map4;
        this.LJIIJJI = longClickListener2;
        this.LJIIL = str3;
        this.LJIILIIL = bool6;
        this.LJIILJJIL = bool5;
        this.LJIILL = bool4;
        this.LJIILLIIL = function12;
        this.LJIIZILJ = function02;
    }
}
