package com.ss.android.ugc.aweme.mute.mutebusiness.manager;

import X.C02JK;
import X.C03HC;
import X.C2249931Cv6;
import X.C2250061CvJ;
import X.C510340Jt7;
import X.C871930Y2i;
import X.C928050a9I;
import X.InterfaceC1277160jEN;
import X.InterfaceC2249861Cuz;
import X.InterfaceC2249901Cv3;
import X.InterfaceC2249911Cv4;
import X.InterfaceC2249921Cv5;
import Y.AConsumerS135S0100000_48;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes44.dex */
public final class MuteExternalEventListenersManager implements IAccountUserService.IAccountUserChangeListener, InterfaceC1277160jEN {
    public static final MuteExternalEventListenersManager a;
    public static final Lazy b;
    public static final Lazy c;
    public static final Lazy d;
    public static final Lazy e;
    public static final Lazy f;
    public static final Lazy g;
    public static final Lazy h;
    public static final Lazy i;
    public static final Lazy j;
    public static final Lazy k;

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final String getListenerTag() {
        return "MuteExternalEventListenersManager";
    }

    @Override // X.InterfaceC1277160jEN
    public final void onMainActivityResumed() {
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserInfoUpdate(User user, User newUser) {
        Intrinsics.checkNotNullParameter(newUser, "newUser");
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserLogin(User user) {
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserSwitched(User oldUser, User newUser) {
        Intrinsics.checkNotNullParameter(oldUser, "oldUser");
        Intrinsics.checkNotNullParameter(newUser, "newUser");
    }

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterBackGround() {
        if (C2249931Cv6.LIZ(AppContextManager.INSTANCE.getApplicationContext())) {
            C02JK.LIZIZ("app enter background in mute", new String[]{"a_log"});
            Iterator it = ((Set) g.getValue()).iterator();
            while (it.hasNext()) {
                ((InterfaceC2249861Cuz) it.next()).onAppEnterBackground();
            }
        }
    }

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterForeground() {
        Observable.fromCallable(new Callable() { // from class: X.0i7u
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Boolean.valueOf(C2249931Cv6.LIZ(AppContextManager.INSTANCE.getApplicationContext()));
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) AFLambdaS407S0000000_48.get$arr$(108), 62));
    }

    static {
        MuteExternalEventListenersManager muteExternalEventListenersManager = new MuteExternalEventListenersManager();
        a = muteExternalEventListenersManager;
        EventBusWrapper.register(muteExternalEventListenersManager);
        AccountProxyService.userService().addUserChangeListener(muteExternalEventListenersManager);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MuteExternalEventListenersManager_<clinit>");
        transmitHandler.post(new Runnable() { // from class: com.ss.android.ugc.aweme.mute.mutebusiness.manager.MuteExternalEventListenersManager.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
                C03HC.LIZ().LIZIZ.observeForever(new C510340Jt7(AFLambdaS407S0000000_48.get$arr$(106)));
                C03HC.LIZ().LIZJ.observeForever(new C510340Jt7(AFLambdaS407S0000000_48.get$arr$(107)));
            }
        });
        C2250061CvJ.LIZ();
        b = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(408));
        c = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(406));
        d = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(407));
        e = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(405));
        f = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(409));
        g = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(404));
        h = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(411));
        i = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(410));
        j = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(403));
        k = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(412));
    }

    @Subscribe
    public final void onLiveResume(C928050a9I event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZIZ == 0) {
            Iterator it = ((Set) c.getValue()).iterator();
            while (it.hasNext()) {
                ((InterfaceC2249901Cv3) it.next()).LJ(event);
            }
        }
    }

    @Subscribe
    public final void onResumePlay(C871930Y2i event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZJ == 3) {
            Iterator it = ((Set) b.getValue()).iterator();
            while (it.hasNext()) {
                ((InterfaceC2249911Cv4) it.next()).LIZJ(event);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserLogout(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        Iterator it = ((Set) d.getValue()).iterator();
        while (it.hasNext()) {
            ((InterfaceC2249921Cv5) it.next()).onUserLogout(user);
        }
    }
}
