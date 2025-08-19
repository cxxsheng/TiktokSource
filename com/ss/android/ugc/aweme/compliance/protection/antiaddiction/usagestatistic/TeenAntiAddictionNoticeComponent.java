package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic;

import X.C1317030kGg;
import X.C1317080kGl;
import X.C1317130kGq;
import X.C1317770kHs;
import X.C2126808Et;
import X.InterfaceC1277160jEN;
import X.InterfaceC1315280kDr;
import Y.ACallableS415S0100000_28;
import android.app.Activity;
import android.os.Message;
import android.os.SystemClock;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.api.TimeRecordApi;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.util.RemindIdentifierUtilsKt;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.TeenAntiAddictionNoticeComponent;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.utils.Platform;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.AddictionBlockLogEvent;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.AddictionBlockStrategy;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.TimeRecordResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;

/* loaded from: classes22.dex */
public final class TeenAntiAddictionNoticeComponent implements InterfaceC1277160jEN {
    public static volatile boolean b;
    public static volatile boolean c;
    public static boolean e;
    public static InnerMonitor f;
    public static C1317080kGl h;
    public static boolean i;
    public static boolean j;
    public static boolean k;
    public static final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public static final Lazy f9251m;
    public static final int n;
    public static C1317130kGq o;
    public static final TeenAntiAddictionNoticeComponent a = new TeenAntiAddictionNoticeComponent();
    public static boolean d = true;
    public static final MutableLiveData<String> g = new MutableLiveData<>();

    public static final class InnerMonitor extends TransmitHandler {
        public int r;
        public Disposable s;

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                LJI(message);
            } finally {
                StackCarrier.restore();
            }
        }

        public InnerMonitor() {
            super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        }

        public final void LJI(Message msg) {
            Object objCreateFailure;
            Intrinsics.checkNotNullParameter(msg, "msg");
            int i = msg.what;
            if (i != 1) {
                if (i == 2) {
                    final C1317080kGl c1317080kGl = TeenAntiAddictionNoticeComponent.h;
                    if (c1317080kGl != null) {
                        this.r += 10;
                        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                            int i2 = c1317080kGl.LJ;
                            if (i2 <= 0) {
                                i2 = C1317080kGl.LJIIIIZZ.getInt(c1317080kGl.LIZ, 0);
                            }
                            int i3 = i2 + 10;
                            c1317080kGl.LJ = i3;
                            C1317080kGl.LJIIIIZZ.storeInt(c1317080kGl.LIZ, i3);
                        } else {
                            BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.TeenAntiAddictionNoticeComponent$InnerMonitor$handleMessage$1$provider$1
                                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                                public final int triggerType() {
                                    return 0;
                                }
                            };
                            int i4 = c1317080kGl.LJ;
                            if (i4 <= 0) {
                                i4 = C1317080kGl.LJIIIIZZ.getInt(c1317080kGl.LIZ, 0);
                            }
                            final int i5 = i4 + 10;
                            int i6 = c1317080kGl.LJFF;
                            if (i6 <= 0) {
                                i6 = C1317080kGl.LJIIIIZZ.getInt(c1317080kGl.LIZIZ, 30);
                            }
                            if (i5 >= i6) {
                                int i7 = this.r;
                                try {
                                    objCreateFailure = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(bDNetworkTagContextProviderAdapter).second;
                                    Result.m1866constructorimpl(objCreateFailure);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.pro1.ant.api.tim18", "potirec", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                                if (Result.m1872isFailureimpl(objCreateFailure)) {
                                    objCreateFailure = "";
                                }
                                String str = (String) objCreateFailure;
                                TimeRecordApi.LIZ.getClass();
                                Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(TimeRecordApi.class);
                                Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                                Intrinsics.checkNotNull(str);
                                Observable<TimeRecordResponse> observableSubscribeOn = ((TimeRecordApi) objCreate).timeRecordPost(str, i5, i7).subscribeOn(Schedulers.io());
                                Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
                                observableSubscribeOn.observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<TimeRecordResponse>() { // from class: X.0kGk
                                    @Override // io.reactivex.Observer
                                    public final void onComplete() {
                                        Disposable disposable = this.a.s;
                                        if (disposable != null) {
                                            disposable.dispose();
                                        }
                                    }

                                    @Override // io.reactivex.Observer
                                    public final void onSubscribe(Disposable disposable) {
                                        Intrinsics.checkNotNullParameter(disposable, "disposable");
                                        this.a.s = disposable;
                                    }

                                    @Override // io.reactivex.Observer
                                    public final void onError(Throwable e) {
                                        Intrinsics.checkNotNullParameter(e, "e");
                                        ALog.e("teen_anti_addiction", "Post time record fail");
                                        Disposable disposable = this.a.s;
                                        if (disposable != null) {
                                            disposable.dispose();
                                        }
                                    }

                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // io.reactivex.Observer
                                    public final void onNext(TimeRecordResponse timeRecordResponse) {
                                        int iIntValue;
                                        TimeRecordResponse response = timeRecordResponse;
                                        Intrinsics.checkNotNullParameter(response, "response");
                                        if (Intrinsics.areEqual(response.getAccumulateDone(), Boolean.FALSE)) {
                                            final C1317080kGl c1317080kGl2 = c1317080kGl;
                                            final int i8 = i5;
                                            Task.callInBackground(new Callable() { // from class: X.0kGr
                                                @Override // java.util.concurrent.Callable
                                                public final Object call() {
                                                    C1317080kGl c1317080kGl3 = c1317080kGl2;
                                                    int i9 = i8;
                                                    int i10 = c1317080kGl3.LJ;
                                                    if (i10 <= 0) {
                                                        i10 = C1317080kGl.LJIIIIZZ.getInt(c1317080kGl3.LIZ, 0);
                                                    }
                                                    int i11 = i10 + i9;
                                                    c1317080kGl3.LJ = i11;
                                                    C1317080kGl.LJIIIIZZ.storeInt(c1317080kGl3.LIZ, i11);
                                                    ALog.i("teen_anti_addiction", "Time record fail according to server message.");
                                                    return Unit.INSTANCE;
                                                }
                                            });
                                        }
                                        if (response.getStatusCode() != 0) {
                                            ALog.i("teen_anti_addiction", "time record fail for no reason.");
                                        }
                                        TeenAntiAddictionNoticeComponent.a.getClass();
                                        ALog.i("teen_anti_addiction", "---- time record response processing ----");
                                        if (TeenAntiAddictionNoticeComponent.c) {
                                            ALog.i("test_for_stock", "time record response, has init.");
                                            AddictionBlockStrategy blockStrategy = response.getBlockStrategy();
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("topViewFirst: ");
                                            sb.append(TeenAntiAddictionNoticeComponent.k);
                                            sb.append(", process block strategy.");
                                            ALog.i("test_for_stock", StringBuilderCache.release(sb));
                                            C1317080kGl c1317080kGl3 = TeenAntiAddictionNoticeComponent.h;
                                            if (c1317080kGl3 != null) {
                                                c1317080kGl3.LIZJ(blockStrategy);
                                            }
                                            Activity topActivity = ActivityStack.getTopActivity();
                                            if ((topActivity instanceof InterfaceC1315280kDr) && ((InterfaceC1315280kDr) topActivity).M2()) {
                                                EventBusWrapper.post(new C1317010kGe(blockStrategy));
                                            } else if (blockStrategy != null && blockStrategy.getBlockStatus() && blockStrategy.getRemainBlockDuration() > 0) {
                                                if (!TeenAntiAddictionNoticeComponent.k) {
                                                    TeenAntiAddictionNoticeComponent.LJ(topActivity, blockStrategy);
                                                } else {
                                                    ALog.i("teen_anti_addiction", "Don't show block to avoid topView.");
                                                }
                                            }
                                            Integer recordFrequency = response.getRecordFrequency();
                                            if (recordFrequency != null) {
                                                iIntValue = recordFrequency.intValue();
                                            } else {
                                                iIntValue = 30;
                                            }
                                            C1317080kGl c1317080kGl4 = TeenAntiAddictionNoticeComponent.h;
                                            if (c1317080kGl4 != null) {
                                                c1317080kGl4.LJFF = iIntValue;
                                                C1317080kGl.LJIIIIZZ.storeInt(c1317080kGl4.LIZIZ, iIntValue);
                                            }
                                        }
                                        Disposable disposable = this.a.s;
                                        if (disposable != null) {
                                            disposable.dispose();
                                        }
                                    }
                                });
                                c1317080kGl.LJ = 0;
                                C1317080kGl.LJIIIIZZ.storeInt(c1317080kGl.LIZ, 0);
                            } else {
                                Task.callInBackground(new ACallableS415S0100000_28(c1317080kGl, 2));
                            }
                        }
                    }
                    if (!QmiHandler.hasMessages2(this, 2)) {
                        sendEmptyMessageDelayed(2, TeenAntiAddictionNoticeComponent.n);
                        return;
                    }
                    return;
                }
                return;
            }
            QmiHandler.removeMessages2(this, 2);
            this.r = 0;
        }
    }

    public static IAccountUserService LIZIZ() {
        return (IAccountUserService) f9251m.getValue();
    }

    public final long LIZJ() {
        long jElapsedRealtime;
        ITeenModeService iTeenModeService = (ITeenModeService) l.getValue();
        if (iTeenModeService != null) {
            jElapsedRealtime = iTeenModeService.getServerTime();
        } else {
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        return jElapsedRealtime / 1000;
    }

    public final void LIZLLL() {
        if (!b) {
            b = true;
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "TeenAntiAddictionNoticeComponent_init");
            transmitHandler.postDelayed(new Runnable() { // from class: X.0kGo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String curUserId;
                    C1317080kGl c1317080kGl;
                    TeenAntiAddictionNoticeComponent.InnerMonitor innerMonitor;
                    TeenAntiAddictionNoticeComponent teenAntiAddictionNoticeComponent = TeenAntiAddictionNoticeComponent.a;
                    teenAntiAddictionNoticeComponent.getClass();
                    if (!TeenAntiAddictionNoticeComponent.c) {
                        MutableLiveData<String> mutableLiveData = TeenAntiAddictionNoticeComponent.g;
                        synchronized (mutableLiveData) {
                            if (!TeenAntiAddictionNoticeComponent.c) {
                                TeenAntiAddictionNoticeComponent.c = true;
                                if (TeenAntiAddictionNoticeComponent.f == null) {
                                    TeenAntiAddictionNoticeComponent.InnerMonitor innerMonitor2 = new TeenAntiAddictionNoticeComponent.InnerMonitor();
                                    QmiHandler.setName2(innerMonitor2, "TeenAntiAddictionNoticeComponent_ensureInit_monitor");
                                    TeenAntiAddictionNoticeComponent.f = innerMonitor2;
                                }
                                synchronized (teenAntiAddictionNoticeComponent) {
                                    IAccountUserService iAccountUserServiceLIZIZ = TeenAntiAddictionNoticeComponent.LIZIZ();
                                    C1317080kGl c1317080kGl2 = null;
                                    if (iAccountUserServiceLIZIZ != null) {
                                        curUserId = iAccountUserServiceLIZIZ.getCurUserId();
                                    } else {
                                        curUserId = null;
                                    }
                                    C1317080kGl c1317080kGl3 = TeenAntiAddictionNoticeComponent.h;
                                    if (c1317080kGl3 == null) {
                                        if (curUserId != null) {
                                            c1317080kGl2 = new C1317080kGl(curUserId);
                                        }
                                    } else {
                                        c1317080kGl2 = c1317080kGl3;
                                    }
                                    TeenAntiAddictionNoticeComponent.h = c1317080kGl2;
                                }
                                String value = mutableLiveData.getValue();
                                if (Intrinsics.areEqual(value, "state_foreground")) {
                                    if (TeenAntiAddictionNoticeComponent.c && (c1317080kGl = TeenAntiAddictionNoticeComponent.h) != null && Intrinsics.areEqual(c1317080kGl.LIZIZ(), Boolean.TRUE) && (innerMonitor = TeenAntiAddictionNoticeComponent.f) != null && !QmiHandler.hasMessages2(innerMonitor, 2)) {
                                        innerMonitor.sendEmptyMessageDelayed(2, TeenAntiAddictionNoticeComponent.n);
                                    }
                                } else if (Intrinsics.areEqual(value, "state_background")) {
                                    teenAntiAddictionNoticeComponent.onAppEnterBackGround();
                                }
                            }
                        }
                    }
                }
            }, 20000L);
        }
    }

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterBackGround() {
        C1317080kGl c1317080kGl;
        if (c && (c1317080kGl = h) != null && Intrinsics.areEqual(c1317080kGl.LIZIZ(), Boolean.TRUE)) {
            InnerMonitor innerMonitor = f;
            if (innerMonitor != null) {
                innerMonitor.sendEmptyMessage(1);
                innerMonitor.r = 0;
                return;
            }
            return;
        }
        g.postValue("state_background");
        LIZLLL();
    }

    @Override // X.InterfaceC1277160jEN
    public final void onMainActivityResumed() {
        C1317080kGl c1317080kGl;
        if (!e && c && (c1317080kGl = h) != null && Intrinsics.areEqual(c1317080kGl.LIZIZ(), Boolean.TRUE)) {
            e = true;
            InnerMonitor innerMonitor = f;
            if (innerMonitor != null && !QmiHandler.hasMessages2(innerMonitor, 2)) {
                innerMonitor.sendEmptyMessageDelayed(2, n);
                return;
            }
            return;
        }
        g.postValue("state_foreground");
        LIZLLL();
    }

    static {
        AccountProxyService.userService().addUserChangeListener(new IAccountUserService.IAccountUserChangeListener() { // from class: X.0kGp
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "TeenAntiAddictionNoticeComponent";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                C1317080kGl c1317080kGl;
                String curUserId;
                TeenAntiAddictionNoticeComponent.a.getClass();
                IAccountUserService iAccountUserServiceLIZIZ = TeenAntiAddictionNoticeComponent.LIZIZ();
                if (iAccountUserServiceLIZIZ != null && (curUserId = iAccountUserServiceLIZIZ.getCurUserId()) != null) {
                    c1317080kGl = new C1317080kGl(curUserId);
                } else {
                    c1317080kGl = TeenAntiAddictionNoticeComponent.h;
                }
                TeenAntiAddictionNoticeComponent.h = c1317080kGl;
                TeenAntiAddictionNoticeComponent.i = true;
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                TeenAntiAddictionNoticeComponent.a.getClass();
                TeenAntiAddictionNoticeComponent.InnerMonitor innerMonitor = TeenAntiAddictionNoticeComponent.f;
                if (innerMonitor != null) {
                    innerMonitor.sendEmptyMessage(1);
                }
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                C1317080kGl c1317080kGl;
                String curUserId;
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                TeenAntiAddictionNoticeComponent.a.getClass();
                IAccountUserService iAccountUserServiceLIZIZ = TeenAntiAddictionNoticeComponent.LIZIZ();
                if (iAccountUserServiceLIZIZ != null && (curUserId = iAccountUserServiceLIZIZ.getCurUserId()) != null) {
                    c1317080kGl = new C1317080kGl(curUserId);
                } else {
                    c1317080kGl = TeenAntiAddictionNoticeComponent.h;
                }
                TeenAntiAddictionNoticeComponent.h = c1317080kGl;
                TeenAntiAddictionNoticeComponent.i = true;
            }
        });
        l = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(158));
        f9251m = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(157));
        n = 10000;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TeenAntiAddictionNoticeComponent_<clinit>");
        transmitHandler.post(new Runnable() { // from class: X.0kGv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (TeenAntiAddictionNoticeComponent.o == null) {
                    TeenAntiAddictionNoticeComponent.o = new com.ss.android.ugc.aweme.compat.nullable.Observer() { // from class: X.0kGq
                        @Override // androidx.lifecycle.Observer
                        public final void onChanged(Object obj) {
                            Boolean boolValueOf;
                            C21337418Vl c21337418Vl = (C21337418Vl) obj;
                            TeenAntiAddictionNoticeComponent.a.getClass();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("receive event: ");
                            if (c21337418Vl != null) {
                                boolValueOf = Boolean.valueOf(c21337418Vl.LIZ);
                            } else {
                                boolValueOf = null;
                            }
                            sb.append(boolValueOf);
                            ALog.i("test_for_stock", StringBuilderCache.release(sb));
                            if (c21337418Vl != null) {
                                if (!c21337418Vl.LIZ) {
                                    if (TeenAntiAddictionNoticeComponent.k) {
                                        TeenAntiAddictionNoticeComponent.k = false;
                                        TeenAntiAddictionNoticeComponent.LIZ(ActivityStack.getTopActivity());
                                    }
                                    if (c21337418Vl == null) {
                                        return;
                                    }
                                }
                                if (c21337418Vl.LIZ) {
                                    TeenAntiAddictionNoticeComponent.k = true;
                                }
                            }
                        }
                    };
                }
                C1317130kGq c1317130kGq = TeenAntiAddictionNoticeComponent.o;
                if (c1317130kGq != null) {
                    Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
                    C03HC.LIZ().LIZIZ.observeForever(c1317130kGq);
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0164  */
    @Override // X.InterfaceC1277160jEN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAppEnterForeground() {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.TeenAntiAddictionNoticeComponent.onAppEnterForeground():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.app.Activity r9) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.TeenAntiAddictionNoticeComponent.LIZ(android.app.Activity):void");
    }

    public static void LJ(Activity activity, final AddictionBlockStrategy addictionBlockStrategy) {
        int i2;
        String str;
        String scene;
        final Activity topActivity = activity;
        if (topActivity == null && (topActivity = ActivityStack.getTopActivity()) == null) {
            return;
        }
        C2126808Et.LIZ.getClass();
        Pair pairLIZ = C2126808Et.LIZ();
        if (!((Boolean) pairLIZ.getFirst()).booleanValue()) {
            if (((Boolean) pairLIZ.getSecond()).booleanValue()) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "TeenAntiAddictionNoticeComponent_tryShow");
                transmitHandler.postDelayed(new Runnable() { // from class: X.0kGs
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        TeenAntiAddictionNoticeComponent teenAntiAddictionNoticeComponent = TeenAntiAddictionNoticeComponent.a;
                        Activity activity2 = topActivity;
                        AddictionBlockStrategy addictionBlockStrategy2 = addictionBlockStrategy;
                        teenAntiAddictionNoticeComponent.getClass();
                        TeenAntiAddictionNoticeComponent.LJ(activity2, addictionBlockStrategy2);
                    }
                }, 4500L);
                return;
            }
            return;
        }
        if (j) {
            Object[] activityStack = ActivityStack.getActivityStack();
            Intrinsics.checkNotNullExpressionValue(activityStack, "getActivityStack(...)");
            for (Object obj : activityStack) {
                if ((obj instanceof InterfaceC1315280kDr) && ((InterfaceC1315280kDr) obj).M2()) {
                    ALog.i("teen_anti_addiction", "Verify page is showing on the block page, no need to block again.");
                    return;
                }
            }
        }
        int actionType = addictionBlockStrategy.getActionType();
        if (actionType != 0) {
            if (actionType != 1) {
                i2 = 8;
            } else {
                i2 = 6;
            }
        } else {
            i2 = 7;
        }
        long j2 = 1000;
        long blockBeginTime = addictionBlockStrategy.getBlockBeginTime() * j2;
        Platform.LIZ.getClass();
        LongRange longRangeLJ = Platform.LJ(blockBeginTime);
        String strLIZIZ = RemindIdentifierUtilsKt.LIZIZ(longRangeLJ);
        C1317770kHs c1317770kHsLIZLLL = RemindIdentifierUtilsKt.LIZLLL(longRangeLJ);
        C1317030kGg.LIZ(topActivity, i2, new RemindEvent(0L, strLIZIZ, c1317770kHsLIZLLL.LIZ, c1317770kHsLIZLLL.LIZIZ, i2, 3, addictionBlockStrategy.getBlockEndTime() * j2, 0L, "", addictionBlockStrategy.getRemainBlockDuration(), addictionBlockStrategy.getLogEvent(), MapsKt__MapsKt.emptyMap()));
        if (i2 == 6) {
            str = "verify_layer_exit";
        } else {
            str = "guardian_verify_layer_exit";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        AddictionBlockLogEvent logEvent = addictionBlockStrategy.getLogEvent();
        if (logEvent != null) {
            scene = logEvent.getScene();
        } else {
            scene = null;
        }
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, scene);
        eventMapBuilderNewBuilder.appendParam("action", "show");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.TeenAntiAddictionNoticeComponent", "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.TeenAntiAddictionNoticeComponent", "tryShow", "(Landroid/app/Activity;Lcom/ss/android/ugc/aweme/compliance_protection_common_api/common/AddictionBlockStrategy;)V", "0");
        InnerMonitor innerMonitor = f;
        if (innerMonitor != null) {
            innerMonitor.sendEmptyMessage(1);
        }
    }
}
