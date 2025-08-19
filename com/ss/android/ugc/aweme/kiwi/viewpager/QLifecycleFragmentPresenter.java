package com.ss.android.ugc.aweme.kiwi.viewpager;

import X.C1224900hs5;
import X.C2301008tB;
import Y.AObjectS187S0100000_52;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public abstract class QLifecycleFragmentPresenter extends QFragmentPresenter {
    public final Lazy a;
    public boolean b;
    public final AObjectS187S0100000_52 c;
    public final Lazy d;
    public final Lazy e;

    public void LLJJL() {
    }

    public abstract void LLJL();

    public abstract void onPause();

    public abstract void onResume();

    public void onStart() {
    }

    public void onStop() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public void onUnBind() {
        super.onUnBind();
        ((C1224900hs5) getQContext().vmOfFragment(C1224900hs5.class)).d.removeObserver(this.c);
        if (((Boolean) QPresenterPageSelectExperiment.LIZ.getValue()).booleanValue()) {
            ((C1224900hs5) getQContext().vmOfFragment(C1224900hs5.class)).e.removeObserver((Observer) this.d.getValue());
            ((C1224900hs5) getQContext().vmOfFragment(C1224900hs5.class)).f.removeObserver((Observer) this.e.getValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QLifecycleFragmentPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy((QLifecycleFragmentPresenter$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "QLifecycleFragmentPresenter$handler$2_invoke");
                return transmitHandler;
            }
        });
        this.c = new AObjectS187S0100000_52(this, 15);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS883S0100000_52(this, 150));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS883S0100000_52(this, 151));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public void onBind(QModel qModel) {
        ((C1224900hs5) getQContext().vmOfFragment(C1224900hs5.class)).c.observe(getFragment(), new C2301008tB(new ALambdaS936S0100000_52(this, 142)));
        ((C1224900hs5) getQContext().vmOfFragment(C1224900hs5.class)).d.observeForever(this.c);
        ((C1224900hs5) getQContext().vmOfFragment(C1224900hs5.class)).a.observe(getFragment(), new C2301008tB(new ALambdaS936S0100000_52(this, 143)));
        ((C1224900hs5) getQContext().vmOfFragment(C1224900hs5.class)).b.observe(getFragment(), new C2301008tB(new ALambdaS936S0100000_52(this, 144)));
        if (((Boolean) QPresenterPageSelectExperiment.LIZ.getValue()).booleanValue()) {
            ((C1224900hs5) getQContext().vmOfFragment(C1224900hs5.class)).e.observeForever((Observer) this.d.getValue());
            ((C1224900hs5) getQContext().vmOfFragment(C1224900hs5.class)).f.observeForever((Observer) this.e.getValue());
        } else {
            ((C1224900hs5) getQContext().vmOfFragment(C1224900hs5.class)).e.observe(getFragment(), new C2301008tB(new ALambdaS936S0100000_52(this, 145)));
            ((C1224900hs5) getQContext().vmOfFragment(C1224900hs5.class)).f.observe(getFragment(), new C2301008tB(new ALambdaS936S0100000_52(this, 146)));
        }
    }
}
