package com.ss.android.ugc.aweme.sticker.generic.view.api;

import X.C709000Rkl;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectSearchModel;
import com.ss.android.ugc.aweme.sticker.generic.search.ISearchGenericEffectViewModel;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GenericEffectPanelActions {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function1<C709000Rkl<GenericEffectPanelModel>, Unit> LIZJ;
    public final Function1<C709000Rkl<GenericEffectPanelModel>, Unit> LIZLLL;
    public final Function0<Unit> LJ;
    public final Function2<GenericEffectCategoryModel, Integer, Unit> LJFF;
    public final Function2<GenericEffectCategoryModel, Integer, Unit> LJI;
    public final Function0<Unit> LJII;
    public final Function0<Unit> LJIIIIZZ;
    public final Function0<Boolean> LJIIIZ;
    public final Function1<GenericEffectPanelModel, Boolean> LJIIJ;
    public final Function2<GenericEffectPanelModel, Boolean, Pair<CommonDataState, Integer>> LJIIJJI;
    public final Function1<GenericEffectPanelModel, Boolean> LJIIL;
    public final Function1<GenericEffectPanelModel, Boolean> LJIILIIL;
    public final Function4<Boolean, String, Boolean, String, Unit> LJIILJJIL;
    public final Function2<String, Boolean, Unit> LJIILL;
    public final Function0<ISearchGenericEffectViewModel> LJIILLIIL;
    public final Function1<GenericEffectSearchModel, Unit> LJIIZILJ;
    public final Function0<List<Pair<String, Long>>> LJIJ;
    public final Function0<Pair<GenericEffectPanelModel, GenericEffectCategoryModel>> LJIJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GenericEffectPanelActions)) {
            return false;
        }
        GenericEffectPanelActions genericEffectPanelActions = (GenericEffectPanelActions) obj;
        return Intrinsics.areEqual(this.LIZ, genericEffectPanelActions.LIZ) && Intrinsics.areEqual(this.LIZIZ, genericEffectPanelActions.LIZIZ) && Intrinsics.areEqual(this.LIZJ, genericEffectPanelActions.LIZJ) && Intrinsics.areEqual(this.LIZLLL, genericEffectPanelActions.LIZLLL) && Intrinsics.areEqual(this.LJ, genericEffectPanelActions.LJ) && Intrinsics.areEqual(this.LJFF, genericEffectPanelActions.LJFF) && Intrinsics.areEqual(this.LJI, genericEffectPanelActions.LJI) && Intrinsics.areEqual(this.LJII, genericEffectPanelActions.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, genericEffectPanelActions.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, genericEffectPanelActions.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, genericEffectPanelActions.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, genericEffectPanelActions.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, genericEffectPanelActions.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, genericEffectPanelActions.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, genericEffectPanelActions.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, genericEffectPanelActions.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, genericEffectPanelActions.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, genericEffectPanelActions.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, genericEffectPanelActions.LJIJ) && Intrinsics.areEqual(this.LJIJI, genericEffectPanelActions.LJIJI);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31;
        Function2<GenericEffectCategoryModel, Integer, Unit> function2 = this.LJI;
        return ((((((((((((((((((((((((((iHashCode + (function2 == null ? 0 : function2.hashCode())) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ.hashCode()) * 31) + this.LJIIJ.hashCode()) * 31) + this.LJIIJJI.hashCode()) * 31) + this.LJIIL.hashCode()) * 31) + this.LJIILIIL.hashCode()) * 31) + this.LJIILJJIL.hashCode()) * 31) + this.LJIILL.hashCode()) * 31) + this.LJIILLIIL.hashCode()) * 31) + this.LJIIZILJ.hashCode()) * 31) + this.LJIJ.hashCode()) * 31) + this.LJIJI.hashCode();
    }

    public final String toString() {
        return "GenericEffectPanelActions(save=" + this.LIZ + ", cancel=" + this.LIZIZ + ", selectEffect=" + this.LIZJ + ", unSelectEffect=" + this.LIZLLL + ", onPanelShow=" + this.LJ + ", clickCategory=" + this.LJFF + ", categoryChanged=" + this.LJI + ", clickClear=" + this.LJII + ", clickRetry=" + this.LJIIIIZZ + ", needFilter=" + this.LJIIIZ + ", filter=" + this.LJIIJ + ", getStateOrUnknown=" + this.LJIIJJI + ", isEffectDownloading=" + this.LJIIL + ", isUseCurrentData=" + this.LJIILIIL + ", mobPanelListLoad=" + this.LJIILJJIL + ", updateListCacheStatus=" + this.LJIILL + ", getSearchViewModel=" + this.LJIILLIIL + ", onSearchResult=" + this.LJIIZILJ + ", defaultGuessTag=" + this.LJIJ + ", currentSelectedInfo=" + this.LJIJI + ')';
    }

    public final Function0<Unit> getCancel() {
        return this.LIZIZ;
    }

    public final Function0<Unit> getOnPanelShow() {
        return this.LJ;
    }

    public final Function0<Unit> getSave() {
        return this.LIZ;
    }

    public final Function1<GenericEffectPanelModel, Boolean> isUseCurrentData() {
        return this.LJIILIIL;
    }

    public /* synthetic */ GenericEffectPanelActions(Function0 function0, Function0 function02, Function1 function1, Function1 function12, Function0 function03, Function2 function2, Function2 function22, Function0 function04, Function0 function05, Function0 function06, Function1 function13, Function2 function23, Function1 function14, Function1 function15, Function4 function4, Function2 function24, Function0 function07, Function1 function16, Function0 function08) {
        this(function0, function02, function1, function12, function03, function2, function22, function04, function05, function06, function13, function23, function14, function15, function4, function24, function07, function16, function08, AFLambdaS305S0000000_9.get$arr$(605));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GenericEffectPanelActions(Function0<Unit> save, Function0<Unit> cancel, Function1<? super C709000Rkl<GenericEffectPanelModel>, Unit> selectEffect, Function1<? super C709000Rkl<GenericEffectPanelModel>, Unit> unSelectEffect, Function0<Unit> onPanelShow, Function2<? super GenericEffectCategoryModel, ? super Integer, Unit> clickCategory, Function2<? super GenericEffectCategoryModel, ? super Integer, Unit> function2, Function0<Unit> clickClear, Function0<Unit> clickRetry, Function0<Boolean> needFilter, Function1<? super GenericEffectPanelModel, Boolean> filter, Function2<? super GenericEffectPanelModel, ? super Boolean, ? extends Pair<? extends CommonDataState, Integer>> getStateOrUnknown, Function1<? super GenericEffectPanelModel, Boolean> isEffectDownloading, Function1<? super GenericEffectPanelModel, Boolean> isUseCurrentData, Function4<? super Boolean, ? super String, ? super Boolean, ? super String, Unit> mobPanelListLoad, Function2<? super String, ? super Boolean, Unit> updateListCacheStatus, Function0<? extends ISearchGenericEffectViewModel> getSearchViewModel, Function1<? super GenericEffectSearchModel, Unit> onSearchResult, Function0<? extends List<Pair<String, Long>>> defaultGuessTag, Function0<? extends Pair<? extends GenericEffectPanelModel, ? extends GenericEffectCategoryModel>> currentSelectedInfo) {
        Intrinsics.checkNotNullParameter(save, "save");
        Intrinsics.checkNotNullParameter(cancel, "cancel");
        Intrinsics.checkNotNullParameter(selectEffect, "selectEffect");
        Intrinsics.checkNotNullParameter(unSelectEffect, "unSelectEffect");
        Intrinsics.checkNotNullParameter(onPanelShow, "onPanelShow");
        Intrinsics.checkNotNullParameter(clickCategory, "clickCategory");
        Intrinsics.checkNotNullParameter(clickClear, "clickClear");
        Intrinsics.checkNotNullParameter(clickRetry, "clickRetry");
        Intrinsics.checkNotNullParameter(needFilter, "needFilter");
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(getStateOrUnknown, "getStateOrUnknown");
        Intrinsics.checkNotNullParameter(isEffectDownloading, "isEffectDownloading");
        Intrinsics.checkNotNullParameter(isUseCurrentData, "isUseCurrentData");
        Intrinsics.checkNotNullParameter(mobPanelListLoad, "mobPanelListLoad");
        Intrinsics.checkNotNullParameter(updateListCacheStatus, "updateListCacheStatus");
        Intrinsics.checkNotNullParameter(getSearchViewModel, "getSearchViewModel");
        Intrinsics.checkNotNullParameter(onSearchResult, "onSearchResult");
        Intrinsics.checkNotNullParameter(defaultGuessTag, "defaultGuessTag");
        Intrinsics.checkNotNullParameter(currentSelectedInfo, "currentSelectedInfo");
        this.LIZ = save;
        this.LIZIZ = cancel;
        this.LIZJ = selectEffect;
        this.LIZLLL = unSelectEffect;
        this.LJ = onPanelShow;
        this.LJFF = clickCategory;
        this.LJI = function2;
        this.LJII = clickClear;
        this.LJIIIIZZ = clickRetry;
        this.LJIIIZ = needFilter;
        this.LJIIJ = filter;
        this.LJIIJJI = getStateOrUnknown;
        this.LJIIL = isEffectDownloading;
        this.LJIILIIL = isUseCurrentData;
        this.LJIILJJIL = mobPanelListLoad;
        this.LJIILL = updateListCacheStatus;
        this.LJIILLIIL = getSearchViewModel;
        this.LJIIZILJ = onSearchResult;
        this.LJIJ = defaultGuessTag;
        this.LJIJI = currentSelectedInfo;
    }
}
