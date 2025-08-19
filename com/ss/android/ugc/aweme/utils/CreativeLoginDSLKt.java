package com.ss.android.ugc.aweme.utils;

import X.C2268221DjV;
import X.C2371509Aw;
import X.C420420GTt;
import X.C430240GnD;
import X.InterfaceC497690JWy;
import X.InterfaceC765020Tsv;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes2.dex */
public final class CreativeLoginDSLKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean LJFF() {
        boolean zIsLogin;
        T t2;
        InterfaceC497690JWy accountService;
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        C420420GTt c420420GTt = new C420420GTt(zIsLogin);
        T t3 = 0;
        if (zIsLogin) {
            t2 = Boolean.TRUE;
        } else {
            t2 = 0;
        }
        c420420GTt.LIZIZ = t2;
        if (!zIsLogin) {
            t3 = Boolean.FALSE;
        }
        c420420GTt.LIZJ = t3;
        Object objLIZ = c420420GTt.LIZ();
        Intrinsics.checkNotNull(objLIZ);
        return ((Boolean) objLIZ).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final int LJI() {
        boolean zIsLogin;
        T t2;
        InterfaceC497690JWy accountService;
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        C420420GTt c420420GTt = new C420420GTt(zIsLogin);
        T t3 = 0;
        if (zIsLogin) {
            t2 = 1;
        } else {
            t2 = 0;
        }
        c420420GTt.LIZIZ = t2;
        if (!zIsLogin) {
            t3 = 0;
        }
        c420420GTt.LIZJ = t3;
        Object objLIZ = c420420GTt.LIZ();
        Intrinsics.checkNotNull(objLIZ);
        return ((Number) objLIZ).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean LJIIIIZZ() {
        boolean zIsLogin;
        T t2;
        InterfaceC497690JWy accountService;
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        C420420GTt c420420GTt = new C420420GTt(zIsLogin);
        T t3 = 0;
        if (zIsLogin) {
            t2 = Boolean.FALSE;
        } else {
            t2 = 0;
        }
        c420420GTt.LIZIZ = t2;
        if (!zIsLogin) {
            t3 = Boolean.TRUE;
        }
        c420420GTt.LIZJ = t3;
        Object objLIZ = c420420GTt.LIZ();
        Intrinsics.checkNotNull(objLIZ);
        return ((Boolean) objLIZ).booleanValue();
    }

    public static final void LIZ(Function1 scopeFunc) {
        boolean zIsLogin;
        InterfaceC497690JWy accountService;
        Intrinsics.checkNotNullParameter(scopeFunc, "scopeFunc");
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        scopeFunc.invoke(new C420420GTt(zIsLogin));
    }

    public static final void LIZIZ(C2371509Aw c2371509Aw, Function0 block) {
        Intrinsics.checkNotNullParameter(c2371509Aw, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        C2371509Aw.LIZ(c2371509Aw, BuildersKt__Builders_commonKt.async$default(c2371509Aw.LIZ, null, null, new CreativeLoginDSLKt$onCancel$1(c2371509Aw, block, null), 3, null));
    }

    public static final C2371509Aw LIZJ(C2371509Aw c2371509Aw, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(c2371509Aw, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        return C2371509Aw.LIZ(c2371509Aw, BuildersKt__Builders_commonKt.async$default(c2371509Aw.LIZ, null, null, new CreativeLoginDSLKt$onSuccess$1(c2371509Aw, block, null), 3, null));
    }

    public static final <T> void LJII(C420420GTt<T> c420420GTt, Function0<? extends T> block) {
        T tInvoke;
        Intrinsics.checkNotNullParameter(c420420GTt, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        if (!c420420GTt.LIZ) {
            tInvoke = block.invoke();
        } else {
            tInvoke = null;
        }
        c420420GTt.LIZJ = tInvoke;
    }

    public static final <T> C2371509Aw LJ(C420420GTt<T> c420420GTt, C430240GnD loginRequest) {
        Intrinsics.checkNotNullParameter(c420420GTt, "<this>");
        Intrinsics.checkNotNullParameter(loginRequest, "loginRequest");
        CoroutineScope coroutineScopeMainScope = CoroutineScopeKt.MainScope();
        return new C2371509Aw(coroutineScopeMainScope, BuildersKt__Builders_commonKt.async$default(coroutineScopeMainScope, null, null, new CreativeLoginDSLKt$tryLogin$1(c420420GTt, loginRequest, null), 3, null));
    }

    public static final C2371509Aw LIZLLL(C420420GTt c420420GTt, FragmentActivity fragmentActivity, String enterFrom, String enterMethod, Bundle bundle) {
        Intrinsics.checkNotNullParameter(c420420GTt, "<this>");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        return LJ(c420420GTt, new C430240GnD(fragmentActivity, enterFrom, enterMethod, bundle));
    }
}
