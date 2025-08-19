package com.ss.android.ugc.aweme.search.component.framework.presenter;

import X.C1227850hwq;
import X.C1I11;
import X.InterfaceC1208750hS2;
import X.InterfaceC1297170jke;
import androidx.fragment.app.Fragment;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.search.component.framework.presenter.BaseAiComponentPresenter;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public abstract class BaseAiComponentPresenter<S, T> extends QPresenter {
    public final InterfaceC1208750hS2<S, T> a;
    public T b;
    public Observer<C1I11> c;
    public final Lazy d;

    public abstract void U(T t2);

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onUnBind() {
        super.onUnBind();
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<C1I11> observer = this.c;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJJ(observer);
    }

    public final void T() {
        C1227850hwq c1227850hwq;
        Fragment fragment = getQContext().getFragment();
        if (fragment != null) {
            c1227850hwq = new C1227850hwq(fragment);
        } else {
            c1227850hwq = new C1227850hwq(getQContext().activity());
        }
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        InterfaceC1297170jke interfaceC1297170jke = new InterfaceC1297170jke(this) { // from class: X.0hSj
            public final /* synthetic */ BaseAiComponentPresenter<Object, Object> LIZ;

            {
                this.LIZ = this;
            }

            @Override // X.InterfaceC1297170jke
            public final void onChange(C1I11 windowSizeUpdate) {
                Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                this.LIZ.getClass();
            }
        };
        duxWindowAdaptManager.getClass();
        this.c = DuxWindowAdaptManager.LJ(c1227850hwq, true, interfaceC1297170jke);
    }

    public BaseAiComponentPresenter(InterfaceC1208750hS2<S, T> modelProvider) {
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        this.a = modelProvider;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 841));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        final T tLIZ = this.a.LIZ(qModel);
        if (tLIZ != null) {
            this.b = tLIZ;
            if (SearchTool.LJIIJ()) {
                U(tLIZ);
                T();
            } else {
                SearchTool.LJIILJJIL(new Runnable(this) { // from class: X.0hSi
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ BaseAiComponentPresenter<S, T> a;

                    {
                        this.a = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.U(tLIZ);
                        this.a.T();
                    }
                });
            }
        }
    }
}
