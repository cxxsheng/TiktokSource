package com.bytedance.android.window.shop.home.tab.tabplugin;

import X.InterfaceC607970NmC;
import Y.AConsumerS101S0100000_14;
import com.bytedance.android.window.shop.widget.ToolBarView;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.BiFunction;
import io.reactivex.subjects.ReplaySubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECCategoryCheckPopupPlugin implements InterfaceC607970NmC {
    public final ObservableSource<ToolBarView> a;
    public final ObservableSource<Boolean> b;
    public Disposable c;

    @Override // X.InterfaceC607970NmC
    public final void LIZ() {
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC607970NmC
    public final void LIZJ() {
        Observable observableZip = Observable.zip(this.a, this.b, new BiFunction() { // from class: X.07cr
            @Override // io.reactivex.functions.BiFunction
            public final Object apply(Object toolbarView, Object obj) {
                Intrinsics.checkNotNullParameter(toolbarView, "toolbarView");
                Intrinsics.checkNotNullParameter(obj, "<unused var>");
                return toolbarView;
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableZip, "zip(...)");
        this.c = SchedulerUtilKt.io2main(observableZip).subscribe(new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(224), 94), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(225), 94), new Action() { // from class: X.0Ntz
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        });
    }

    public ECCategoryCheckPopupPlugin(ReplaySubject observable, ObservableSource floatControl) {
        Intrinsics.checkNotNullParameter(observable, "observable");
        Intrinsics.checkNotNullParameter(floatControl, "floatControl");
        this.a = observable;
        this.b = floatControl;
    }
}
