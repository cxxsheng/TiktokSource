package com.ss.android.ugc.aweme.miniluna.util;

import X.InterfaceC2195121Aot;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.dsp.common.utils.LunaUserStatus;
import com.ss.android.ugc.aweme.miniluna.vip.database.VipDatabase;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public abstract class VipRefresher implements IAccountUserService.IAccountUserChangeListener {
    public static final Lazy<VipRefresher> f = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS344S0000000_46.get$arr$(384));
    public static final Lazy<VipDatabase> g = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(179));
    public Disposable a;
    public final String b = "";
    public final String c = "";
    public final ConcurrentHashSet<InterfaceC2195121Aot> d = new ConcurrentHashSet<>();
    public volatile boolean e;

    public abstract LunaUserStatus LJFF();

    public abstract String LJI();

    public abstract boolean LJII();

    public abstract boolean LJIIIIZZ();

    public void LJIIIZ() {
        this.e = true;
    }

    public abstract void LJIIJJI();

    public abstract <T> T LJIIL(Function0<? extends T> function0, Function0<? extends T> function02);

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserInfoUpdate(User user, User newUser) {
        Intrinsics.checkNotNullParameter(newUser, "newUser");
    }

    public String LIZLLL() {
        return this.c;
    }

    public String LJ() {
        return this.b;
    }

    public VipRefresher() {
        AccountProxyService.userService().addUserChangeListener(this);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "VipRefresher_<init>");
        transmitHandler.post(new Runnable() { // from class: X.1AnA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!this.a.e) {
                    this.a.LJIIIZ();
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserLogin(User user) {
        LJIIJJI();
        LJIIIZ();
    }

    public final void LIZJ(InterfaceC2195121Aot listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d.add(listener);
    }

    public final void LJIIJ(InterfaceC2195121Aot listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d.remove(listener);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserLogout(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        LJIIJJI();
    }

    public final <T> T LJIILJJIL(Function0<? extends T> function0, Function0<? extends T> function02) {
        if (LJIIIIZZ()) {
            if (function0 != null) {
                return function0.invoke();
            }
            return null;
        }
        if (function02 != null) {
            return function02.invoke();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserSwitched(User oldUser, User newUser) {
        Intrinsics.checkNotNullParameter(oldUser, "oldUser");
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        LJIIJJI();
        LJIIIZ();
    }
}
