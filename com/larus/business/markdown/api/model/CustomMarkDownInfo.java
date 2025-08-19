package com.larus.business.markdown.api.model;

import X.AbstractC2327651FxA;
import io.noties.markwon.AbstractMarkwonPlugin;
import io.noties.markwon.core.spans.ListMarginInfo;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.commonmark.node.Node;

/* loaded from: classes46.dex */
public final class CustomMarkDownInfo {
    public final int LIZ;
    public final Integer LIZIZ;
    public final List<AbstractC2327651FxA> LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final Integer LJI;
    public final float LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final int LJIIJ;
    public final Float LJIIJJI;
    public final float LJIIL;
    public final Float LJIILIIL;
    public final int LJIILJJIL;
    public final int LJIILL;
    public final BgListItemConfig LJIILLIIL;
    public final Integer LJIIZILJ;
    public final Integer LJIJ;
    public final Function1<Node, Integer> LJIJI;
    public final BlockQuoteConfig LJIJJ;
    public final ThematicBreakConfig LJIJJLI;
    public final CodeBlockConfig LJIL;
    public final TableConfig LJJ;
    public final ListMarginInfo LJJI;
    public final List<AbstractMarkwonPlugin> LJJIFFI;
    public final ListConfig LJJII;
    public final Integer LJJIII;
    public final ListStyle LJJIIJ;
    public final Boolean LJJIIJZLJL;
    public final Boolean LJJIIZ;
    public final Boolean LJJIIZI;

    public CustomMarkDownInfo() {
        this(0, null, null, null, false, false, null, 0.0f, 0, 0, 0, null, 0.0f, null, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CustomMarkDownInfo)) {
            return false;
        }
        CustomMarkDownInfo customMarkDownInfo = (CustomMarkDownInfo) obj;
        return this.LIZ == customMarkDownInfo.LIZ && Intrinsics.areEqual(this.LIZIZ, customMarkDownInfo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, customMarkDownInfo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, customMarkDownInfo.LIZLLL) && this.LJ == customMarkDownInfo.LJ && this.LJFF == customMarkDownInfo.LJFF && Intrinsics.areEqual(this.LJI, customMarkDownInfo.LJI) && Float.compare(this.LJII, customMarkDownInfo.LJII) == 0 && this.LJIIIIZZ == customMarkDownInfo.LJIIIIZZ && this.LJIIIZ == customMarkDownInfo.LJIIIZ && this.LJIIJ == customMarkDownInfo.LJIIJ && Intrinsics.areEqual((Object) this.LJIIJJI, (Object) customMarkDownInfo.LJIIJJI) && Float.compare(this.LJIIL, customMarkDownInfo.LJIIL) == 0 && Intrinsics.areEqual((Object) this.LJIILIIL, (Object) customMarkDownInfo.LJIILIIL) && this.LJIILJJIL == customMarkDownInfo.LJIILJJIL && this.LJIILL == customMarkDownInfo.LJIILL && Intrinsics.areEqual(this.LJIILLIIL, customMarkDownInfo.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, customMarkDownInfo.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, customMarkDownInfo.LJIJ) && Intrinsics.areEqual(this.LJIJI, customMarkDownInfo.LJIJI) && Intrinsics.areEqual(this.LJIJJ, customMarkDownInfo.LJIJJ) && Intrinsics.areEqual(this.LJIJJLI, customMarkDownInfo.LJIJJLI) && Intrinsics.areEqual(this.LJIL, customMarkDownInfo.LJIL) && Intrinsics.areEqual(this.LJJ, customMarkDownInfo.LJJ) && Intrinsics.areEqual(this.LJJI, customMarkDownInfo.LJJI) && Intrinsics.areEqual(this.LJJIFFI, customMarkDownInfo.LJJIFFI) && Intrinsics.areEqual(this.LJJII, customMarkDownInfo.LJJII) && Intrinsics.areEqual(this.LJJIII, customMarkDownInfo.LJJIII) && Intrinsics.areEqual(this.LJJIIJ, customMarkDownInfo.LJJIIJ) && Intrinsics.areEqual(this.LJJIIJZLJL, customMarkDownInfo.LJJIIJZLJL) && Intrinsics.areEqual(this.LJJIIZ, customMarkDownInfo.LJJIIZ) && Intrinsics.areEqual(this.LJJIIZI, customMarkDownInfo.LJJIIZI);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int i = this.LIZ * 31;
        Integer num = this.LIZIZ;
        int iHashCode = (((((i + (num == null ? 0 : num.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        boolean z = this.LJ;
        int i2 = z;
        if (z != 0) {
            i2 = 1;
        }
        int i3 = (((iHashCode + i2) * 31) + (this.LJFF ? 1 : 0)) * 31;
        Integer num2 = this.LJI;
        int iHashCode2 = (((((((((i3 + (num2 == null ? 0 : num2.hashCode())) * 31) + Float.floatToIntBits(this.LJII)) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ) * 31) + this.LJIIJ) * 31;
        Float f = this.LJIIJJI;
        int iHashCode3 = (((iHashCode2 + (f == null ? 0 : f.hashCode())) * 31) + Float.floatToIntBits(this.LJIIL)) * 31;
        Float f2 = this.LJIILIIL;
        int iHashCode4 = (((((iHashCode3 + (f2 == null ? 0 : f2.hashCode())) * 31) + this.LJIILJJIL) * 31) + this.LJIILL) * 31;
        BgListItemConfig bgListItemConfig = this.LJIILLIIL;
        int iHashCode5 = (iHashCode4 + (bgListItemConfig == null ? 0 : bgListItemConfig.hashCode())) * 31;
        Integer num3 = this.LJIIZILJ;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJIJ;
        int iHashCode7 = (iHashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Function1<Node, Integer> function1 = this.LJIJI;
        int iHashCode8 = (iHashCode7 + (function1 == null ? 0 : function1.hashCode())) * 31;
        BlockQuoteConfig blockQuoteConfig = this.LJIJJ;
        int iHashCode9 = (iHashCode8 + (blockQuoteConfig == null ? 0 : blockQuoteConfig.hashCode())) * 31;
        ThematicBreakConfig thematicBreakConfig = this.LJIJJLI;
        int iHashCode10 = (iHashCode9 + (thematicBreakConfig == null ? 0 : thematicBreakConfig.hashCode())) * 31;
        CodeBlockConfig codeBlockConfig = this.LJIL;
        int iHashCode11 = (iHashCode10 + (codeBlockConfig == null ? 0 : codeBlockConfig.hashCode())) * 31;
        TableConfig tableConfig = this.LJJ;
        int iHashCode12 = (iHashCode11 + (tableConfig == null ? 0 : tableConfig.hashCode())) * 31;
        ListMarginInfo listMarginInfo = this.LJJI;
        int iHashCode13 = (iHashCode12 + (listMarginInfo == null ? 0 : listMarginInfo.hashCode())) * 31;
        List<AbstractMarkwonPlugin> list = this.LJJIFFI;
        int iHashCode14 = (iHashCode13 + (list == null ? 0 : list.hashCode())) * 31;
        ListConfig listConfig = this.LJJII;
        int iHashCode15 = (iHashCode14 + (listConfig == null ? 0 : listConfig.hashCode())) * 31;
        Integer num5 = this.LJJIII;
        int iHashCode16 = (iHashCode15 + (num5 == null ? 0 : num5.hashCode())) * 31;
        ListStyle listStyle = this.LJJIIJ;
        int iHashCode17 = (iHashCode16 + (listStyle == null ? 0 : listStyle.hashCode())) * 31;
        Boolean bool = this.LJJIIJZLJL;
        int iHashCode18 = (iHashCode17 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJJIIZ;
        int iHashCode19 = (iHashCode18 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LJJIIZI;
        return iHashCode19 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final String toString() {
        return "CustomMarkDownInfo(imgCornerRadius=" + this.LIZ + ", imgBgColor=" + this.LIZIZ + ", htmlTagHandlerList=" + this.LIZJ + ", codeCopyTitle=" + this.LIZLLL + ", enableCodeCopyButton=" + this.LJ + ", useSubscribedColor=" + this.LJFF + ", linkColor=" + this.LJI + ", latexSize=" + this.LJII + ", codeTitleSize=" + this.LJIIIIZZ + ", latexColor=" + this.LJIIIZ + ", listItemColor=" + this.LJIIJ + ", blankLineMulti=" + this.LJIIJJI + ", tableTextSize=" + this.LJIIL + ", textLineMulti=" + this.LJIILIIL + ", diffDp=" + this.LJIILJJIL + ", minImgWidthHeight=" + this.LJIILL + ", bgListItemConfig=" + this.LJIILLIIL + ", paragraphSpaceHeight=" + this.LJIIZILJ + ", listItemSpaceHeight=" + this.LJIJ + ", paragraphSpaceHeightProvider=" + this.LJIJI + ", blockQuoteConfig=" + this.LJIJJ + ", thematicBreakConfig=" + this.LJIJJLI + ", codeBlockConfig=" + this.LJIL + ", tableConfig=" + this.LJJ + ", listMarginInfo=" + this.LJJI + ", customListPlugin=" + this.LJJIFFI + ", listConfig=" + this.LJJII + ", headingColor=" + this.LJJIII + ", listStyle=" + this.LJJIIJ + ", darkMode=" + this.LJJIIJZLJL + ", allowParentInterceptTouchWhenOverScroll=" + this.LJJIIZ + ", splitCodeBlock=" + this.LJJIIZI + ')';
    }

    public CustomMarkDownInfo(int i, Integer num, List list, String str, boolean z, boolean z2, Integer num2, float f, int i2, int i3, int i4, Float f2, float f3, Float f4, int i5, int i6, BgListItemConfig bgListItemConfig, Integer num3, Integer num4, Function1 function1, BlockQuoteConfig blockQuoteConfig, ThematicBreakConfig thematicBreakConfig, CodeBlockConfig codeBlockConfig, TableConfig tableConfig, ListMarginInfo listMarginInfo, List list2, ListConfig listConfig, Integer num5, ListStyle listStyle, Boolean bool, Boolean bool2, Boolean bool3, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        Float f5 = f2;
        int i8 = i4;
        int i9 = i3;
        int i10 = i2;
        float f6 = f;
        Integer num6 = num2;
        boolean z3 = z2;
        boolean z4 = z;
        String codeCopyTitle = str;
        List htmlTagHandlerList = list;
        Integer num7 = num;
        Boolean bool4 = bool;
        ListStyle listStyle2 = listStyle;
        Integer num8 = num5;
        ListConfig listConfig2 = listConfig;
        List list3 = list2;
        Boolean bool5 = bool3;
        ListMarginInfo listMarginInfo2 = listMarginInfo;
        TableConfig tableConfig2 = tableConfig;
        CodeBlockConfig codeBlockConfig2 = codeBlockConfig;
        ThematicBreakConfig thematicBreakConfig2 = thematicBreakConfig;
        Boolean bool6 = bool2;
        BlockQuoteConfig blockQuoteConfig2 = blockQuoteConfig;
        Function1 function12 = function1;
        Integer num9 = num4;
        int i11 = i6;
        Float f7 = f4;
        Integer num10 = num3;
        int i12 = i5;
        BgListItemConfig bgListItemConfig2 = bgListItemConfig;
        int i13 = (i7 & 1) != 0 ? 0 : i;
        num7 = (i7 & 2) != 0 ? null : num7;
        htmlTagHandlerList = (i7 & 4) != 0 ? CollectionsKt__CollectionsKt.emptyList() : htmlTagHandlerList;
        codeCopyTitle = (i7 & 8) != 0 ? "" : codeCopyTitle;
        z4 = (i7 & 16) != 0 ? true : z4;
        z3 = (i7 & 32) != 0 ? false : z3;
        num6 = (i7 & 64) != 0 ? null : num6;
        f6 = (i7 & 128) != 0 ? 0.0f : f6;
        i10 = (i7 & 256) != 0 ? 0 : i10;
        i9 = (i7 & 512) != 0 ? 0 : i9;
        i8 = (i7 & 1024) != 0 ? 0 : i8;
        f5 = (i7 & 2048) != 0 ? null : f5;
        float f8 = (i7 & 4096) == 0 ? f3 : 0.0f;
        f7 = (i7 & 8192) != 0 ? null : f7;
        i12 = (i7 & 16384) != 0 ? 0 : i12;
        i11 = (32768 & i7) != 0 ? 0 : i11;
        bgListItemConfig2 = (65536 & i7) != 0 ? null : bgListItemConfig2;
        num10 = (131072 & i7) != 0 ? null : num10;
        num9 = (262144 & i7) != 0 ? null : num9;
        function12 = (524288 & i7) != 0 ? null : function12;
        blockQuoteConfig2 = (1048576 & i7) != 0 ? null : blockQuoteConfig2;
        thematicBreakConfig2 = (2097152 & i7) != 0 ? null : thematicBreakConfig2;
        codeBlockConfig2 = (4194304 & i7) != 0 ? null : codeBlockConfig2;
        tableConfig2 = (8388608 & i7) != 0 ? null : tableConfig2;
        listMarginInfo2 = (16777216 & i7) != 0 ? null : listMarginInfo2;
        list3 = (33554432 & i7) != 0 ? null : list3;
        listConfig2 = (67108864 & i7) != 0 ? null : listConfig2;
        num8 = (134217728 & i7) != 0 ? null : num8;
        listStyle2 = (268435456 & i7) != 0 ? null : listStyle2;
        bool4 = (536870912 & i7) != 0 ? null : bool4;
        bool6 = (1073741824 & i7) != 0 ? Boolean.FALSE : bool6;
        bool5 = (i7 & Integer.MIN_VALUE) != 0 ? Boolean.FALSE : bool5;
        Intrinsics.checkNotNullParameter(htmlTagHandlerList, "htmlTagHandlerList");
        Intrinsics.checkNotNullParameter(codeCopyTitle, "codeCopyTitle");
        this.LIZ = i13;
        this.LIZIZ = num7;
        this.LIZJ = htmlTagHandlerList;
        this.LIZLLL = codeCopyTitle;
        this.LJ = z4;
        this.LJFF = z3;
        this.LJI = num6;
        this.LJII = f6;
        this.LJIIIIZZ = i10;
        this.LJIIIZ = i9;
        this.LJIIJ = i8;
        this.LJIIJJI = f5;
        this.LJIIL = f8;
        this.LJIILIIL = f7;
        this.LJIILJJIL = i12;
        this.LJIILL = i11;
        this.LJIILLIIL = bgListItemConfig2;
        this.LJIIZILJ = num10;
        this.LJIJ = num9;
        this.LJIJI = function12;
        this.LJIJJ = blockQuoteConfig2;
        this.LJIJJLI = thematicBreakConfig2;
        this.LJIL = codeBlockConfig2;
        this.LJJ = tableConfig2;
        this.LJJI = listMarginInfo2;
        this.LJJIFFI = list3;
        this.LJJII = listConfig2;
        this.LJJIII = num8;
        this.LJJIIJ = listStyle2;
        this.LJJIIJZLJL = bool4;
        this.LJJIIZ = bool6;
        this.LJJIIZI = bool5;
    }
}
