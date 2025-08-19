package com.ss.android.ugc.aweme.im.incentive_chat.impl.network;

import O.O;
import X.C0K1X;
import X.C1844750xzq;
import X.C1855210yGi;
import X.C412790G0k;
import X.C534080KqJ;
import X.InterfaceC19388710mY;
import Y.AConsumerS123S0100000_36;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.network.IncentiveChatColdStartManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.ALambdaS9S2100100_36;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class IncentiveChatColdStartManager {
    public static final IncentiveChatColdStartManager LIZ = new IncentiveChatColdStartManager();
    public static String LIZIZ = "";
    public static Disposable LIZJ;
    public static Disposable LIZLLL;
    public static volatile boolean LJ;
    public static final boolean LJFF;
    public static boolean LJI;
    public static String LJII;
    public static Function4<? super Boolean, ? super C1855210yGi, ? super Integer, ? super String, Unit> LJIIIIZZ;
    public static final Lazy LJIIIZ;

    static {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getGold().LJIIJJI();
        LJII = "cold_launch";
        LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(394));
        if (TextUtils.isEmpty(AppLog.getServerDeviceId())) {
            platformAbility.getMobEvent().LJIIL().subscribe(new AConsumerS123S0100000_36((Function1) AFLambdaS394S0000000_36.get$arr$(70), 29), new AConsumerS123S0100000_36((Function1) AnonymousClass2.INSTANCE, 29));
        }
        platformAbility.getAccount().LIZLLL(new InterfaceC19388710mY() { // from class: X.0y45
            @Override // X.InterfaceC19388710mY
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                PlatformAbility platformAbility2 = PlatformAbility.LIZIZ;
                if (platformAbility2.getAccount().isLogin()) {
                    IncentiveChatColdStartManager incentiveChatColdStartManager = IncentiveChatColdStartManager.LIZ;
                    platformAbility2.getGold().LJIIJ();
                    IncentiveChatColdStartManager.LIZIZ("login_state_change", true, null);
                } else {
                    IncentiveChatColdStartManager incentiveChatColdStartManager2 = IncentiveChatColdStartManager.LIZ;
                    platformAbility2.getGold().LJIIJ();
                    IncentiveChatColdStartManager.LIZIZ("login_state_change", true, null);
                }
            }
        });
        Boolean boolLJIIJJI = C1844750xzq.LIZ().LJIIJJI();
        if (boolLJIIJJI == null || boolLJIIJJI.booleanValue()) {
            LJFF = true;
            ThreadUtils.runOnUiThread(new Runnable() { // from class: com.ss.android.ugc.aweme.im.incentive_chat.impl.network.IncentiveChatColdStartManager$addNetworkResumeRetry$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        PlatformAbility.LIZIZ.getNetwork().getType().observeForever(new C0K1X(AFLambdaS365S0000000_12.get$arr$(383)));
                    } catch (NullPointerException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.incentive_chat.im.n.IncentiveChatColdStartManager$addNetworkResumeRetry$1", "ru", "java/lang/NullPointerException", ProfileManager.VERSION);
                        IMLog.e("UGColdStartManager", O.C("addNetworkResumeRetry error: ", e.getMessage()));
                    }
                }
            });
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.im.incentive_chat.impl.network.IncentiveChatColdStartManager$2, reason: invalid class name */
    /* loaded from: classes13.dex */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(1, Throwable.class, "printStackTrace", "printStackTrace()V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            invoke2(th);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(p0);
        }
    }

    public static void LIZ(String str, Function4 function4) {
        if (LJFF) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (!platformAbility.getNetwork().LJIIJJI(platformAbility.getApplication().getApplicationContext())) {
                LJI = true;
                LJII = str;
                LJIIIIZZ = function4;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sendRequest: need to retry when network resume, lastEnterFrom=");
                sb.append(LJII);
                IMLog.e("UGColdStartManager", StringBuilderCache.release(sb));
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("UG cold start send request, enterFrom:");
        sb2.append(str);
        IMLog.i("UGColdStartManager", StringBuilderCache.release(sb2));
        Disposable disposable = LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        UGColdStartRequest uGColdStartRequest = C534080KqJ.LIZ;
        Object value = LJIIIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LIZJ = C534080KqJ.LIZ.getUGColdStartJsonInfo((String) value).subscribeOn(Schedulers.io()).doFinally(new Action() { // from class: X.0y46
            @Override // io.reactivex.functions.Action
            public final void run() {
                Disposable disposable2 = IncentiveChatColdStartManager.LIZJ;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
            }
        }).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS9S2100100_36(str, "/aweme/ug/general/cold_start", (String) jCurrentTimeMillis, (long) function4, (Function4<? super Boolean, ? super C1855210yGi, ? super Integer, ? super String, Unit>) 0), 29), new AConsumerS123S0100000_36((Function1) new ALambdaS9S2100100_36(str, (String) function4, (Function4<? super Boolean, ? super C1855210yGi, ? super Integer, ? super String, Unit>) jCurrentTimeMillis, (long) "/aweme/ug/general/cold_start", (String) 1), 29));
    }

    public static void LIZIZ(String enterFrom, boolean z, Function4 function4) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Boolean boolLIZ = C1844750xzq.LIZ().LIZ();
        if (boolLIZ != null) {
            zBooleanValue = boolLIZ.booleanValue();
        } else {
            zBooleanValue = true;
        }
        if (!zBooleanValue) {
            IMLog.i("UGColdStartManager", "cold launch is not open");
            return;
        }
        String serverDeviceId = AppLog.getServerDeviceId();
        LIZIZ = serverDeviceId;
        if (TextUtils.isEmpty(serverDeviceId)) {
            IMLog.i("UGColdStartManager", "deviceId is null, should not request cold start info");
            return;
        }
        if (z) {
            LIZ(enterFrom, function4);
        } else if (LJ) {
            IMLog.i("UGColdStartManager", "hasRequest, should not request cold start info");
        } else {
            LIZ(enterFrom, function4);
        }
    }

    public static void LIZJ(String uid, List list, Function1 function1) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Disposable disposable = LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        UGColdStartRequest uGColdStartRequest = C534080KqJ.LIZ;
        LIZLLL = C534080KqJ.LIZ.uploadSelectGroup(new C412790G0k(uid, list)).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).doFinally(new Action() { // from class: X.0y47
            @Override // io.reactivex.functions.Action
            public final void run() {
                Disposable disposable2 = IncentiveChatColdStartManager.LIZLLL;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
            }
        }).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS920S0100000_36(function1, (Function1<? super Boolean, Unit>) 214), 29), new AConsumerS123S0100000_36(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.incentive_chat.impl.network.IncentiveChatColdStartManager$uploadSelectGroup$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                CronetIOException cronetIOException;
                Throwable th2 = th;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("UG cold start request fail, err=");
                Integer numValueOf = null;
                if ((th2 instanceof CronetIOException) && (cronetIOException = (CronetIOException) th2) != null) {
                    numValueOf = Integer.valueOf(cronetIOException.getStatusCode());
                }
                sb.append(numValueOf);
                IMLog.e("UGColdStartManager", StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        }, 29));
    }
}
