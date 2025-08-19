package com.ss.android.ugc.aweme.shortvideo.ui.common.utils;

import X.C0TD5;
import X.C0TD6;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C420420GTt;
import X.C430240GnD;
import X.InterfaceC497690JWy;
import X.InterfaceC500130Jce;
import X.InterfaceC765020Tsv;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class LoginManager implements InterfaceC500130Jce, ByteXGenericLifecycleObserver {
    public final FragmentActivity a;
    public final HashSet<C0TD6> b;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        C2317371Fga.LJIJI.registerLoginOrLogoutListener(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        C2317371Fga.LJIJI.unregisterLoginOrLogoutListener(this);
    }

    public final void LIZJ(C0TD6 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b.add(listener);
    }

    public LoginManager(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = new HashSet<>();
    }

    public final void LIZIZ(String loginTitle, Function0<Unit> loginCallback) {
        boolean zIsLogin;
        InterfaceC497690JWy accountService;
        Intrinsics.checkNotNullParameter(loginTitle, "loginTitle");
        Intrinsics.checkNotNullParameter(loginCallback, "loginCallback");
        Bundle bundle = C0TD5.LIZ(loginTitle).LIZ;
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        CreativeLoginDSLKt.LIZJ(CreativeLoginDSLKt.LJ(new C420420GTt(zIsLogin), new C430240GnD(this.a, "video_post_page", "click_shoot", bundle)), new ALambdaS849S0100000_18(loginCallback, (Function0<Unit>) 289));
    }

    @Override // X.InterfaceC500130Jce
    public final void LIZ(int i, boolean z, int i2) {
        if (i == 1 && z) {
            Iterator<C0TD6> it = this.b.iterator();
            while (it.hasNext()) {
                it.next().onLogin();
            }
        }
    }
}
