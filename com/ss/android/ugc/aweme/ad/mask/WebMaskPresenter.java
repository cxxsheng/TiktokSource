package com.ss.android.ugc.aweme.ad.mask;

import X.AnonymousClass1911;
import X.C08K7;
import X.C1566930qlk;
import X.C1566970qlo;
import X.C1566980qlp;
import X.C1572500quj;
import X.C1673740tY1;
import X.C934530aJk;
import X.RunnableC1566920qlj;
import Y.AObjectS168S0100000_31;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate;
import com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ad.mask.WebMaskPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class WebMaskPresenter extends QPresenter {
    public final Fragment a;
    public C1566930qlk b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public C934530aJk i;
    public IRifleContainerViewHandler j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8512m;
    public final AObjectS168S0100000_31 n;
    public final AObjectS168S0100000_31 o;
    public final AObjectS168S0100000_31 p;
    public final AObjectS168S0100000_31 q;
    public final RunnableC1566920qlj r;
    public final C1566980qlp s;

    public final C08K7 T() {
        return (C08K7) this.h.getValue();
    }

    public final void V() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) getQuery().view());
        T().setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        MutableLiveData<C1572500quj> mutableLiveData;
        IRifleContainerViewHandler iRifleContainerViewHandler = this.j;
        if (iRifleContainerViewHandler != null) {
            iRifleContainerViewHandler.release();
        }
        this.j = null;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(T());
        C1673740tY1 c1673740tY1 = (C1673740tY1) this.e.getValue();
        if (c1673740tY1 != null) {
            c1673740tY1.d.removeObserver(this.q);
            c1673740tY1.j.removeObserver(this.n);
        }
        AnonymousClass1911 anonymousClass1911 = (AnonymousClass1911) this.g.getValue();
        if (anonymousClass1911 != null && (mutableLiveData = anonymousClass1911.b) != null) {
            mutableLiveData.removeObserver(this.o);
        }
    }

    public final void U(String str) {
        MutableLiveData<C1572500quj> mutableLiveData;
        if (this.j == null || T().getChildCount() == 0 || T().getVisibility() != 0 || this.f8512m) {
            return;
        }
        if (Intrinsics.areEqual(str, "bridge")) {
            this.f8512m = true;
            C08K7 c08k7T = T();
            c08k7T.setAlpha(1.0f);
            c08k7T.animate().alpha(0.0f).setDuration(200L).withEndAction(new Runnable() { // from class: X.0quh
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    WebMaskPresenter webMaskPresenter = this.a;
                    webMaskPresenter.f8512m = false;
                    webMaskPresenter.V();
                }
            }).start();
        } else {
            V();
        }
        IRifleContainerViewHandler iRifleContainerViewHandler = this.j;
        if (iRifleContainerViewHandler != null) {
            iRifleContainerViewHandler.onEvent("webViewDidHide", null);
        }
        AnonymousClass1911 anonymousClass1911 = (AnonymousClass1911) this.g.getValue();
        if (anonymousClass1911 != null && (mutableLiveData = anonymousClass1911.b) != null) {
            mutableLiveData.setValue(new C1572500quj(0, str));
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        MutableLiveData<C1572500quj> mutableLiveData;
        if (!(qModel instanceof C1566930qlk)) {
            return;
        }
        C1566930qlk c1566930qlk = (C1566930qlk) qModel;
        this.b = c1566930qlk;
        this.j = null;
        this.i = new C934530aJk(c1566930qlk.q, C1566970qlo.LIZIZ(qModel));
        C1673740tY1 c1673740tY1 = (C1673740tY1) this.e.getValue();
        if (c1673740tY1 != null) {
            c1673740tY1.d.observe(this.a, this.q, false);
            c1673740tY1.j.observe(this.a, this.n, false);
        }
        AnonymousClass1911 anonymousClass1911 = (AnonymousClass1911) this.g.getValue();
        if (anonymousClass1911 != null && (mutableLiveData = anonymousClass1911.b) != null) {
            mutableLiveData.observe(this.a, this.o);
        }
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [X.0qlj] */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.0qlp] */
    public WebMaskPresenter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.ad.mask.WebMaskPresenter$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                Looper looperMyLooper = Looper.myLooper();
                Intrinsics.checkNotNull(looperMyLooper);
                TransmitHandler transmitHandler = new TransmitHandler(looperMyLooper);
                QmiHandler.setName2(transmitHandler, "WebMaskPresenter$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS862S0100000_31(this, 292));
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS862S0100000_31(this, 289));
        this.f = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS862S0100000_31(this, 290));
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS862S0100000_31(this, 291));
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS835S0100000_4(this, 129));
        this.k = -1;
        this.n = new AObjectS168S0100000_31(this, 34);
        this.o = new AObjectS168S0100000_31(this, 35);
        this.p = new AObjectS168S0100000_31(this, 37);
        this.q = new AObjectS168S0100000_31(this, 36);
        this.r = new Runnable() { // from class: X.0qlj
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:37:0x0106  */
            /* JADX WARN: Removed duplicated region for block: B:88:0x0260  */
            /* JADX WARN: Type inference failed for: r1v23 */
            /* JADX WARN: Type inference failed for: r1v24, types: [com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler] */
            /* JADX WARN: Type inference failed for: r1v31 */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 612
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1566920qlj.run():void");
            }
        };
        this.s = new BaseUriLoadDelegate() { // from class: X.0qlp
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                C934530aJk c934530aJk = this.a.i;
                if (c934530aJk != null) {
                    c934530aJk.LIZ(e.getMessage(), false);
                }
                this.a.l = 3;
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                C934530aJk c934530aJk = this.a.i;
                if (c934530aJk != null) {
                    c934530aJk.LIZ(null, true);
                }
                this.a.l = 2;
            }
        };
    }
}
