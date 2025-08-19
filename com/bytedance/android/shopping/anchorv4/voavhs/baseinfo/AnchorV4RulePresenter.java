package com.bytedance.android.shopping.anchorv4.voavhs.baseinfo;

import X.C0D27;
import X.C0DV5;
import X.C362400E2p;
import X.InterfaceC362410E2q;
import Y.AConsumerS95S0100000_7;
import Y.AObjectS147S0100000_7;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ec.core.arch.viewmodel.ActivityViewModelLazyKt;
import com.bytedance.android.ec.core.utils.ObservableCompat;
import com.bytedance.android.ec.core.utils.RxCompatKt;
import com.bytedance.android.ec.model.response.anchorv3.GroupInfo;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes53.dex */
public final class AnchorV4RulePresenter extends QPresenter implements InterfaceC362410E2q {
    public final /* synthetic */ C0DV5 a;
    public final FragmentActivity b;
    public final Lazy c;
    public Disposable d;
    public GroupInfo e;

    @Override // X.InterfaceC362410E2q
    public final void LJLLILLLL() {
        this.a.LJLLILLLL();
    }

    @Override // X.InterfaceC362410E2q
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.add(disposable);
        return disposable;
    }

    public final void remove(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.LIZ(disposable);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        LJLLILLLL();
    }

    public AnchorV4RulePresenter(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new C0DV5();
        this.b = context;
        this.c = ActivityViewModelLazyKt.createViewModelLazy(context, Reflection.getOrCreateKotlinClass(C0D27.class), new ALambdaS838S0100000_7((Function0) new ALambdaS838S0100000_7(context, 423), 424), AFLambdaS303S0000000_7.get$arr$(327));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        ObservableCompat observableCompat = ObservableCompat.INSTANCE;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Scheduler schedulerComputation = Schedulers.computation();
        Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation(...)");
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(RxCompatKt.concatMapCompat(observableCompat.interval(0L, 25L, timeUnit, schedulerComputation), new ALambdaS891S0100000_7(this, 224))).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(this, 225), 39), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(113), 39));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C362400E2p.LIZ(disposableSubscribe, this);
        ((C0D27) this.c.getValue()).b.observe(this.b, new AObjectS147S0100000_7(this, 92));
    }
}
