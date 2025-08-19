package com.bytedance.android.window.shop.widget.popup;

import X.AbstractC615260Nxx;
import X.AbstractC615340Ny5;
import X.C615250Nxw;
import X.C615270Nxy;
import X.C615330Ny4;
import Y.AConsumerS101S0100000_14;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.window.shop.widget.popup.entity.WindowPopupActionType;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowPopupContentGroup extends AbstractC615260Nxx<C615270Nxy, C615250Nxw, ViewGroup> {
    public static final /* synthetic */ int e = 0;
    public final List<AbstractC615260Nxx<?, ?, ?>> c;
    public final CompositeDisposable d;

    @Override // X.AbstractC615260Nxx, io.reactivex.disposables.Disposable
    public final void dispose() {
        this.d.dispose();
    }

    @Override // X.AbstractC615260Nxx, io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.d.isDisposed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC615260Nxx
    public final View LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
        linearLayout.setPadding(0, eCDensityUtil.getDp(Integer.valueOf(((C615270Nxy) this.b.LJ).LIZ)), 0, eCDensityUtil.getDp(Integer.valueOf(((C615270Nxy) this.b.LJ).LIZ)));
        return linearLayout;
    }

    @Override // X.AbstractC615260Nxx
    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    public final ViewGroup LIZIZ(Context context, Runnable closeDelegate) {
        Object next;
        C615330Ny4 c615330Ny4;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(closeDelegate, "closeDelegate");
        ViewGroup viewGroup = (ViewGroup) super.LIZIZ(context, closeDelegate);
        Iterator<T> it = this.c.iterator();
        while (it.hasNext()) {
            AbstractC615260Nxx abstractC615260Nxx = (AbstractC615260Nxx) it.next();
            View viewLIZIZ = abstractC615260Nxx.LIZIZ(context, closeDelegate);
            ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
            viewGroup.addView(viewLIZIZ, eCDensityUtil.getDp(Integer.valueOf(abstractC615260Nxx.b.LIZ)), eCDensityUtil.getDp(Integer.valueOf(abstractC615260Nxx.b.LIZIZ)));
        }
        Iterator<T> it2 = this.a.iterator();
        do {
            next = null;
            if (!it2.hasNext()) {
                break;
            }
            next = it2.next();
        } while (((AbstractC615340Ny5) next).LIZ != WindowPopupActionType.DELAYED_CLOSE_SELF);
        if ((next instanceof C615330Ny4) && (c615330Ny4 = (C615330Ny4) next) != null) {
            Observable<Long> observableTimer = Observable.timer(c615330Ny4.LIZJ, TimeUnit.MILLISECONDS);
            Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
            this.d.add(SchedulerUtilKt.io2main(observableTimer).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS888S0100000_4(closeDelegate, 84), 108), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(241), 108)));
        }
        return viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public WindowPopupContentGroup(List<? extends AbstractC615340Ny5> actions, C615250Nxw uiConfig, List<? extends AbstractC615260Nxx<?, ?, ?>> elements) {
        super(actions, uiConfig);
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        Intrinsics.checkNotNullParameter(elements, "elements");
        this.c = elements;
        this.d = new CompositeDisposable();
    }
}
