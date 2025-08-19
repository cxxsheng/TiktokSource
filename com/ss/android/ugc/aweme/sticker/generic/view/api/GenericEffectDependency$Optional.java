package com.ss.android.ugc.aweme.sticker.generic.view.api;

import X.C1826190xVu;
import X.InterfaceC699930RQu;
import androidx.lifecycle.LiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.generic.mob.GenericEffectPanelInfoData;
import com.ss.android.ugc.aweme.sticker.generic.mob.IGenericEffectViewMob;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.generic.util.AutoUseGenericEffectMatcherController;
import com.ss.android.ugc.aweme.sticker.view.api.StickerViewState;
import io.reactivex.Observable;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GenericEffectDependency$Optional {
    public final IGenericEffectViewMob LIZ;
    public final InterfaceC699930RQu LIZIZ;
    public final AutoUseGenericEffectMatcherController LIZJ;
    public LiveData<StickerViewState> LIZLLL;
    public Integer LJ;
    public final GenericEffectPanelInfoData LJFF;
    public Observable<Pair<Integer, Integer>> LJI;
    public final boolean LJII;
    public final Function1<? super GenericEffectCategoryModel, Boolean> LJIIIIZZ;
    public C1826190xVu LJIIIZ;

    public GenericEffectDependency$Optional() {
        this(null, null, false, null, 1023);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GenericEffectDependency$Optional)) {
            return false;
        }
        GenericEffectDependency$Optional genericEffectDependency$Optional = (GenericEffectDependency$Optional) obj;
        return Intrinsics.areEqual(this.LIZ, genericEffectDependency$Optional.LIZ) && Intrinsics.areEqual(this.LIZIZ, genericEffectDependency$Optional.LIZIZ) && Intrinsics.areEqual(this.LIZJ, genericEffectDependency$Optional.LIZJ) && Intrinsics.areEqual(this.LIZLLL, genericEffectDependency$Optional.LIZLLL) && Intrinsics.areEqual(this.LJ, genericEffectDependency$Optional.LJ) && Intrinsics.areEqual(this.LJFF, genericEffectDependency$Optional.LJFF) && Intrinsics.areEqual(this.LJI, genericEffectDependency$Optional.LJI) && this.LJII == genericEffectDependency$Optional.LJII && Intrinsics.areEqual(this.LJIIIIZZ, genericEffectDependency$Optional.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, genericEffectDependency$Optional.LJIIIZ);
    }

    public final int hashCode() {
        IGenericEffectViewMob iGenericEffectViewMob = this.LIZ;
        int iHashCode = (iGenericEffectViewMob == null ? 0 : iGenericEffectViewMob.hashCode()) * 31;
        InterfaceC699930RQu interfaceC699930RQu = this.LIZIZ;
        int iHashCode2 = (iHashCode + (interfaceC699930RQu == null ? 0 : interfaceC699930RQu.hashCode())) * 31;
        AutoUseGenericEffectMatcherController autoUseGenericEffectMatcherController = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (autoUseGenericEffectMatcherController == null ? 0 : autoUseGenericEffectMatcherController.hashCode())) * 31;
        LiveData<StickerViewState> liveData = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (liveData == null ? 0 : liveData.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        GenericEffectPanelInfoData genericEffectPanelInfoData = this.LJFF;
        int iHashCode6 = (iHashCode5 + (genericEffectPanelInfoData == null ? 0 : genericEffectPanelInfoData.hashCode())) * 31;
        Observable<Pair<Integer, Integer>> observable = this.LJI;
        int iHashCode7 = (((iHashCode6 + (observable == null ? 0 : observable.hashCode())) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        Function1<? super GenericEffectCategoryModel, Boolean> function1 = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (function1 == null ? 0 : function1.hashCode())) * 31;
        C1826190xVu c1826190xVu = this.LJIIIZ;
        return iHashCode8 + (c1826190xVu != null ? c1826190xVu.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Optional(viewMob=");
        sb.append(this.LIZ);
        sb.append(", logger=");
        sb.append(this.LIZIZ);
        sb.append(", autoUseStickerMatcherController=");
        sb.append(this.LIZJ);
        sb.append(", stickerViewStateLiveData=");
        sb.append(this.LIZLLL);
        sb.append(", curSelectedPagerPosition=");
        sb.append(this.LJ);
        sb.append(", panelMonitorData=");
        sb.append(this.LJFF);
        sb.append(", stickerCategoryFragmentSelectedObserver=");
        sb.append(this.LJI);
        sb.append(", loadStickersOnCategoryVisible=");
        sb.append(this.LJII);
        sb.append(", stickerPanelScrollInterceptor=");
        sb.append(this.LJIIIIZZ);
        sb.append(", advEffectDependency=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setAdvEffectDependency(C1826190xVu c1826190xVu) {
        this.LJIIIZ = c1826190xVu;
    }

    public GenericEffectDependency$Optional(IGenericEffectViewMob iGenericEffectViewMob, GenericEffectPanelInfoData genericEffectPanelInfoData, boolean z, Function1 function1, int i) {
        iGenericEffectViewMob = (i & 1) != 0 ? null : iGenericEffectViewMob;
        genericEffectPanelInfoData = (i & 32) != 0 ? null : genericEffectPanelInfoData;
        z = (i & 128) != 0 ? false : z;
        function1 = (i & 256) != 0 ? null : function1;
        this.LIZ = iGenericEffectViewMob;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = genericEffectPanelInfoData;
        this.LJI = null;
        this.LJII = z;
        this.LJIIIIZZ = function1;
        this.LJIIIZ = null;
    }
}
