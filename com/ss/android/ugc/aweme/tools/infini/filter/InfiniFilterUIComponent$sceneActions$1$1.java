package com.ss.android.ugc.aweme.tools.infini.filter;

import X.C0D8K;
import X.C0GDR;
import X.C1359830lNi;
import X.C1367220lZd;
import X.C1476405jT;
import X.C567970M9g;
import X.C723980SLh;
import X.InterfaceC1367630laI;
import X.InterfaceC1368210lbE;
import Y.AConsumerS116S0100000_29;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.filter.view.internal.main.FilterView;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS605S0200000_29;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class InfiniFilterUIComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function1<ViewGroup, InterfaceC1367630laI> {
    public InfiniFilterUIComponent$sceneActions$1$1(Object obj) {
        super(1, obj, InfiniFilterUIComponent.class, "createFilterView", "createFilterView(Landroid/view/ViewGroup;)Lcom/ss/android/ugc/aweme/filter/view/api/IFilterView;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final InterfaceC1367630laI invoke(ViewGroup p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        InfiniFilterUIComponent infiniFilterUIComponent = (InfiniFilterUIComponent) this.receiver;
        InterfaceC1368210lbE interfaceC1368210lbEN0 = infiniFilterUIComponent.N0();
        FilterView filterView = new FilterView(p0, infiniFilterUIComponent, new ALambdaS860S0100000_29(interfaceC1368210lbEN0, 956), new ALambdaS848S0100000_17(infiniFilterUIComponent, 582), new C1367220lZd((C0GDR) infiniFilterUIComponent.A.getValue(), interfaceC1368210lbEN0), new ALambdaS913S0100000_29(infiniFilterUIComponent, 834));
        filterView.LJJIIJZLJL().LJIILL(new ALambdaS605S0200000_29(infiniFilterUIComponent, filterView, 6));
        filterView.LJJIIJ = new ALambdaS554S0200000_29(infiniFilterUIComponent, filterView, 94);
        if (CreationReviewerExtKt.p(infiniFilterUIComponent.getCreationData())) {
            filterView.LJJIII = new ALambdaS913S0100000_29(infiniFilterUIComponent, 835);
        }
        CompositeDisposable compositeDisposable = infiniFilterUIComponent.D;
        Observable<C0D8K<C1359830lNi>> observableDistinct = filterView.LJJIIJZLJL().LJJI().distinct();
        AConsumerS116S0100000_29 aConsumerS116S0100000_29 = new AConsumerS116S0100000_29(infiniFilterUIComponent, 133);
        Consumer<? super Throwable> consumer = C567970M9g.LIZ;
        compositeDisposable.add(observableDistinct.subscribe(aConsumerS116S0100000_29, consumer));
        if (CreationReviewerExtKt.p(infiniFilterUIComponent.getCreationData()) || C723980SLh.LIZ()) {
            CompositeDisposable compositeDisposable2 = infiniFilterUIComponent.D;
            Observable<T> observableHide = filterView.LJIJJLI.hide();
            Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
            compositeDisposable2.add(observableHide.subscribe(new AConsumerS116S0100000_29(infiniFilterUIComponent, 134), consumer));
        }
        CompositeDisposable compositeDisposable3 = infiniFilterUIComponent.D;
        Observable<T> observableHide2 = filterView.LJIJI.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide2, "hide(...)");
        compositeDisposable3.add(observableHide2.subscribe(new AConsumerS116S0100000_29(infiniFilterUIComponent, 135), consumer));
        CompositeDisposable compositeDisposable4 = infiniFilterUIComponent.D;
        Observable<T> observableHide3 = filterView.LJIJ.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide3, "hide(...)");
        compositeDisposable4.add(observableHide3.subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(infiniFilterUIComponent, 836), 132), consumer));
        infiniFilterUIComponent.D.add(filterView.LJJIFFI().subscribe(new AConsumerS116S0100000_29(infiniFilterUIComponent, 136), consumer));
        C1476405jT.LIZ.LIZ();
        return filterView;
    }
}
