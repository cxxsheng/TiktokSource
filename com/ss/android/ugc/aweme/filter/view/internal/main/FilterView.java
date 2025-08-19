package com.ss.android.ugc.aweme.filter.view.internal.main;

import X.C0QZ3;
import X.C0R28;
import X.C0R74;
import X.C0U20;
import X.C1367420lZx;
import X.C1476405jT;
import X.InterfaceC1367410lZw;
import X.InterfaceC1367450la0;
import X.InterfaceC1367460la1;
import X.InterfaceC1367480la3;
import X.InterfaceC1367490la4;
import X.InterfaceC1367500la5;
import X.InterfaceC1367560laB;
import X.InterfaceC1367570laC;
import X.InterfaceC1367580laD;
import X.InterfaceC1367630laI;
import X.InterfaceC1368210lbE;
import X.InterfaceC699930RQu;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.filter.view.api.FilterViewActionType;
import com.ss.android.ugc.aweme.filter.view.internal.main.IFilterListViewSelectionViewModel;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.view.style.StyleLinearLayout;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class FilterView implements InterfaceC1367630laI {
    public final ViewGroup LIZ;
    public final LifecycleOwner LIZIZ;
    public final Function0<InterfaceC1368210lbE> LIZJ;
    public final Function0<C0R74> LIZLLL;
    public ViewGroup LJ;
    public InterfaceC1367450la0 LJFF;
    public InterfaceC1367410lZw LJI;
    public InterfaceC1367500la5 LJII;
    public InterfaceC1367570laC LJIIIIZZ;
    public InterfaceC1367580laD LJIIIZ;
    public InterfaceC1367460la1 LJIIJ;
    public InterfaceC1367560laB LJIIJJI;
    public InterfaceC1367480la3 LJIIL;
    public InterfaceC1367490la4 LJIILIIL;
    public FilterBean LJIILJJIL;
    public int LJIILL;
    public boolean LJIILLIIL;
    public final PublishSubject LJIIZILJ;
    public final PublishSubject LJIJ;
    public final PublishSubject LJIJI;
    public final PublishSubject LJIJJ;
    public final PublishSubject LJIJJLI;
    public final PublishSubject LJIL;
    public final C1367420lZx LJJ;
    public final Map<FilterBean, Boolean> LJJI;
    public final Lazy LJJIFFI;
    public final Lazy LJJII;
    public Function1<? super FilterBean, Integer> LJJIII;
    public Function0<Unit> LJJIIJ;

    @Override // X.InterfaceC1367630laI
    public final InterfaceC1367480la3 LJIILLIIL() {
        return this.LJIIL;
    }

    @Override // X.InterfaceC1367630laI
    public final InterfaceC1367490la4 LJIIZILJ() {
        return this.LJIILIIL;
    }

    @Override // X.InterfaceC1367630laI
    public final void LJIIJ() {
        LJJIIZI(true);
    }

    @Override // X.InterfaceC1367630laI
    public final InterfaceC1367450la0 LJIJJ() {
        return LJJIIJZLJL();
    }

    @Override // X.InterfaceC1367630laI
    public final InterfaceC1367410lZw LJIIJJI() {
        InterfaceC1367410lZw interfaceC1367410lZw = this.LJI;
        if (interfaceC1367410lZw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("seekBarView");
            return null;
        }
        return interfaceC1367410lZw;
    }

    @Override // X.InterfaceC1367630laI
    public final InterfaceC1367580laD LJIILJJIL() {
        InterfaceC1367580laD interfaceC1367580laD = this.LJIIIZ;
        if (interfaceC1367580laD == null) {
            Intrinsics.throwUninitializedPropertyAccessException("outsideTouchView");
            return null;
        }
        return interfaceC1367580laD;
    }

    @Override // X.InterfaceC1367630laI
    public final Observable<C0R28> LJJIFFI() {
        Observable observableHide = this.LJIJJ.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    public final InterfaceC1367450la0 LJJIIJZLJL() {
        InterfaceC1367450la0 interfaceC1367450la0 = this.LJFF;
        if (interfaceC1367450la0 != null) {
            return interfaceC1367450la0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tabListView");
        return null;
    }

    @Override // X.InterfaceC1367630laI
    public final ViewGroup LJIJ() {
        ViewGroup viewGroup = this.LJ;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
            viewGroup = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.io__res_0x7f0a3bed);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void LJJIIZ() {
        InterfaceC1367500la5 interfaceC1367500la5 = this.LJII;
        if (interfaceC1367500la5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cleanView");
            interfaceC1367500la5 = null;
        }
        if (!interfaceC1367500la5.getSelected()) {
            LJJIIZI(true);
        }
        this.LJIJJ.onNext(new C0R28(FilterViewActionType.CLEAR_MODE_CLICK, null, null, 6));
    }

    @Override // X.InterfaceC1367630laI
    public final void LJIJJLI(boolean z) {
        ViewGroup viewGroup = this.LJ;
        ViewGroup viewGroup2 = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
            viewGroup = null;
        }
        C0U20.LIZJ(viewGroup, z);
        ViewGroup viewGroup3 = this.LJ;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
        } else {
            viewGroup2 = viewGroup3;
        }
        viewGroup2.setEnabled(z);
    }

    @Override // X.InterfaceC1367630laI
    public final void LIZJ(Function0<Unit> function0) {
        InterfaceC1367460la1 interfaceC1367460la1 = null;
        if (this.LJJ.LJFF) {
            InterfaceC1367460la1 interfaceC1367460la12 = this.LJIIJ;
            if (interfaceC1367460la12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("transitionView");
            } else {
                interfaceC1367460la1 = interfaceC1367460la12;
            }
            interfaceC1367460la1.LIZJ(function0);
        } else {
            InterfaceC1367460la1 interfaceC1367460la13 = this.LJIIJ;
            if (interfaceC1367460la13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("transitionView");
            } else {
                interfaceC1367460la1 = interfaceC1367460la13;
            }
            interfaceC1367460la1.LJ();
            if (function0 != null) {
                function0.invoke();
            }
        }
        C1476405jT.LIZ.LIZ();
    }

    @Override // X.InterfaceC1367630laI
    public final void LIZLLL(Function0<Unit> function0) {
        InterfaceC1367460la1 interfaceC1367460la1 = null;
        if (this.LJJ.LJFF) {
            InterfaceC1367460la1 interfaceC1367460la12 = this.LJIIJ;
            if (interfaceC1367460la12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("transitionView");
            } else {
                interfaceC1367460la1 = interfaceC1367460la12;
            }
            interfaceC1367460la1.LIZLLL(function0);
        } else {
            InterfaceC1367460la1 interfaceC1367460la13 = this.LJIIJ;
            if (interfaceC1367460la13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("transitionView");
            } else {
                interfaceC1367460la1 = interfaceC1367460la13;
            }
            interfaceC1367460la1.LJFF();
            if (function0 != null) {
                function0.invoke();
            }
        }
        C1476405jT.LIZ.LIZ();
    }

    @Override // X.InterfaceC1367630laI
    public final void LJFF(Integer num) {
        ViewGroup viewGroup = null;
        if (num != null) {
            ViewGroup viewGroup2 = this.LJ;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
            } else {
                viewGroup = viewGroup2;
            }
            StyleLinearLayout styleLinearLayout = (StyleLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.in8);
            int iIntValue = num.intValue();
            C0QZ3 c0qz3 = styleLinearLayout.b;
            if (c0qz3 != null || (c0qz3 = styleLinearLayout.a) != null) {
                c0qz3.LIZIZ(iIntValue);
                styleLinearLayout.setBackground(c0qz3.LIZ());
                styleLinearLayout.invalidate();
                return;
            }
            return;
        }
        ViewGroup viewGroup3 = this.LJ;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
        } else {
            viewGroup = viewGroup3;
        }
        StyleLinearLayout styleLinearLayout2 = (StyleLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.in8);
        C0QZ3 c0qz32 = styleLinearLayout2.b;
        if (c0qz32 == null && (c0qz32 = styleLinearLayout2.a) == null) {
            return;
        }
        c0qz32.LIZIZ(styleLinearLayout2.c);
        styleLinearLayout2.setBackground(c0qz32.LIZ());
        styleLinearLayout2.invalidate();
    }

    public final void LJJIIZI(boolean z) {
        if (this.LJJ.LIZJ && this.LJIILLIIL != z) {
            this.LJIILLIIL = z;
            InterfaceC1367500la5 interfaceC1367500la5 = this.LJII;
            if (interfaceC1367500la5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cleanView");
                interfaceC1367500la5 = null;
            }
            interfaceC1367500la5.setSelected(this.LJIILLIIL);
            if (this.LJIILLIIL) {
                LIZIZ(null, IFilterListViewSelectionViewModel.FilterSelectReason.SELECT_FILTER_AND_UPDATE_UI);
                if (!this.LJJ.LJIIJJI) {
                    LJJIIJZLJL().LJJ(null, false, false);
                }
            }
            LJJIIJZLJL().LJIL(!this.LJIILLIIL);
            this.LJIL.onNext(Boolean.valueOf(this.LJIILLIIL));
        }
    }

    @Override // X.InterfaceC1367320lZn
    public final void LJIILIIL(Map<EffectCategoryResponse, ? extends List<? extends FilterBean>> filterList) {
        Intrinsics.checkNotNullParameter(filterList, "filterList");
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = new StringBuilder("viki filter, FilterView.setCategoryFilterList -> ret -> filterTable=");
        Set<EffectCategoryResponse> setKeySet = filterList.keySet();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setKeySet, 10));
        Iterator<T> it = setKeySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((EffectCategoryResponse) it.next()).getName());
        }
        sb.append(arrayList);
        sb.append(", filter.size=");
        Iterator<T> it2 = filterList.values().iterator();
        int size = 0;
        int size2 = 0;
        while (it2.hasNext()) {
            size2 += ((List) it2.next()).size();
        }
        sb.append(size2);
        interfaceC699930RQuLJFF.d(sb.toString());
        Iterator<T> it3 = filterList.values().iterator();
        while (it3.hasNext()) {
            size += ((List) it3.next()).size();
        }
        C1476405jT.LIZ.LIZ();
        C1476405jT.LIZIZ.getClass();
        LJJIIJZLJL().LJIILIIL(filterList);
    }

    @Override // X.InterfaceC1367630laI
    public final void LIZIZ(FilterBean filterBean, IFilterListViewSelectionViewModel.FilterSelectReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        LJJIIJZLJL().LIZIZ(filterBean, reason);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:164:0x04a9  */
    /* JADX WARN: Type inference failed for: r17v0, types: [X.0lNh] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FilterView(android.view.ViewGroup r25, androidx.lifecycle.LifecycleOwner r26, kotlin.jvm.functions.Function0<? extends X.InterfaceC1368210lbE> r27, kotlin.jvm.functions.Function0<? extends X.C0R74> r28, final X.InterfaceC1366800lYx r29, kotlin.jvm.functions.Function1<? super X.C1367420lZx, kotlin.Unit> r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.filter.view.internal.main.FilterView.<init>(android.view.ViewGroup, androidx.lifecycle.LifecycleOwner, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, X.0lYx, kotlin.jvm.functions.Function1):void");
    }
}
