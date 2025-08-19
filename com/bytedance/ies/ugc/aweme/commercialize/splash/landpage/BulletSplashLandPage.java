package com.bytedance.ies.ugc.aweme.commercialize.splash.landpage;

import X.C1545770qDc;
import X.C1547710qGk;
import X.C1550160qKh;
import X.C1550740qLd;
import X.InterfaceC1549710qJy;
import X.InterfaceC21378918em;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.landpage.IAdLandPageService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS59S1300000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BulletSplashLandPage implements InterfaceC21378918em {
    public final C1547710qGk a;
    public boolean b;

    @Override // X.InterfaceC21378918em
    public final View getRootView() {
        C1547710qGk c1547710qGk = this.a;
        if (c1547710qGk != null) {
            return c1547710qGk.getView();
        }
        return null;
    }

    public static InterfaceC1549710qJy LIZ() {
        IAdLandPageService.Companion.getClass();
        IAdLandPageService iAdLandPageServiceLIZ = C1550160qKh.LIZ();
        if (iAdLandPageServiceLIZ != null) {
            return iAdLandPageServiceLIZ.getBulletContainerFragmentHelper();
        }
        return null;
    }

    @Override // X.InterfaceC21378918em
    public final C1550740qLd LJIJJ() {
        ContextProviderFactory providerFactory;
        C1545770qDc c1545770qDc;
        C1547710qGk c1547710qGk = this.a;
        if (c1547710qGk != null && (providerFactory = c1547710qGk.getProviderFactory()) != null && (c1545770qDc = (C1545770qDc) providerFactory.provideInstance(C1545770qDc.class)) != null) {
            return new C1550740qLd(c1545770qDc.LIZ, c1545770qDc.LIZIZ);
        }
        return null;
    }

    @Override // X.InterfaceC21378918em
    public final void load(String url) {
        FragmentManager fragmentManager;
        C1547710qGk c1547710qGk;
        InterfaceC1549710qJy interfaceC1549710qJyLIZ;
        Intrinsics.checkNotNullParameter(url, "url");
        C1547710qGk c1547710qGk2 = this.a;
        if (c1547710qGk2 != null && (fragmentManager = c1547710qGk2.getFragmentManager()) != null && (c1547710qGk = this.a) != null && !this.b && (interfaceC1549710qJyLIZ = LIZ()) != null) {
            interfaceC1549710qJyLIZ.LIZJ(fragmentManager, c1547710qGk, url, new ALambdaS59S1300000_31(this, fragmentManager, c1547710qGk, url, 3));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0jkf] */
    public BulletSplashLandPage(final FragmentActivity activity, String url, Bundle bundle, int i) {
        C1547710qGk c1547710qGkLIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        InterfaceC1549710qJy interfaceC1549710qJyLIZ = LIZ();
        if (interfaceC1549710qJyLIZ != null) {
            c1547710qGkLIZ = interfaceC1549710qJyLIZ.LIZ(activity, url, bundle);
            if (c1547710qGkLIZ != null) {
                FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.add(i, c1547710qGkLIZ);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                InterfaceC1549710qJy interfaceC1549710qJyLIZ2 = LIZ();
                if (interfaceC1549710qJyLIZ2 != 0) {
                    interfaceC1549710qJyLIZ2.LIZIZ(c1547710qGkLIZ, new Runnable() { // from class: X.0jkf
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            activity.finish();
                        }
                    });
                }
            }
        } else {
            c1547710qGkLIZ = null;
        }
        this.a = c1547710qGkLIZ;
    }
}
