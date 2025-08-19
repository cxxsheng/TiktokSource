package com.bytedance.ies.ugc.appcontext;

import X.C21684319mw;
import Y.AConsumerS98S0100000_10;
import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.AppMonitorProcessHelper;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes3.dex */
public final class AppMonitorProcessHelper {
    public final Application LIZ;
    public final PublishSubject<C21684319mw> LIZIZ;
    public final PublishSubject<C21684319mw> LIZJ;
    public final HashMap<String, String> LIZLLL;
    public String LJ;
    public final HashMap<String, Long> LJFF;
    public Disposable LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final TransmitHandler LJIIIZ;
    public int LJIIJ;
    public volatile boolean LJIIJJI;
    public final PublishSubject<Boolean> LJIIL;
    public volatile Boolean LJIILIIL;

    public final String LIZLLL() {
        return (String) this.LJIIIIZZ.getValue();
    }

    public final Observable<Boolean> LJ() {
        Observable<Boolean> observableShare = this.LJIIL.share();
        Intrinsics.checkNotNullExpressionValue(observableShare, "share(...)");
        return observableShare;
    }

    public final boolean LJFF() {
        return ((Boolean) this.LJII.getValue()).booleanValue();
    }

    public final boolean LJI() {
        Boolean bool = this.LJIILIIL;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void LIZIZ() {
        if (this.LJ.length() != 0 && !Intrinsics.areEqual(this.LJ, LIZLLL())) {
            if (this.LJI == null) {
                this.LJI = Observable.interval(ImSdkSlowDbOpCostLimitSettings.DEFAULT, ImSdkSlowDbOpCostLimitSettings.DEFAULT, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS98S0100000_10((Function1) new Function1<Long, Unit>() { // from class: com.bytedance.ies.ugc.appcontext.AppMonitorProcessHelper$checkHeartBeatObserver$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                        HashMap<String, Long> map = this.this$0.LJFF;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry<String, Long> entry : map.entrySet()) {
                            if (SystemClock.elapsedRealtime() - entry.getValue().longValue() > 20000) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                        AppMonitorProcessHelper appMonitorProcessHelper = this.this$0;
                        Iterator it = linkedHashMap.entrySet().iterator();
                        while (it.hasNext()) {
                            String str = (String) ((Map.Entry) it.next()).getKey();
                            String strRemove = appMonitorProcessHelper.LIZLLL.remove(str);
                            if (strRemove != null) {
                                appMonitorProcessHelper.LIZJ.onNext(new C21684319mw(str, null, strRemove));
                            }
                            if (Intrinsics.areEqual(appMonitorProcessHelper.LJ, str)) {
                                appMonitorProcessHelper.LJ = "";
                                appMonitorProcessHelper.LIZJ();
                                appMonitorProcessHelper.LIZIZ();
                            }
                            appMonitorProcessHelper.LJFF.remove(str);
                        }
                        return Unit.INSTANCE;
                    }
                }, 5), new AConsumerS98S0100000_10((Function1) AFLambdaS356S0000000_4.get$arr$(140), 5));
            }
        } else {
            Disposable disposable = this.LJI;
            if (disposable != null) {
                disposable.dispose();
            }
            this.LJI = null;
        }
    }

    public final void LIZJ() {
        if (this.LJ.length() == 0) {
            if (this.LJIILIIL == null || !Intrinsics.areEqual(this.LJIILIIL, Boolean.FALSE)) {
                Boolean bool = Boolean.FALSE;
                this.LJIILIIL = bool;
                this.LJIIL.onNext(bool);
            }
        } else if (this.LJIILIIL == null || !Intrinsics.areEqual(this.LJIILIIL, Boolean.TRUE)) {
            Boolean bool2 = Boolean.TRUE;
            this.LJIILIIL = bool2;
            this.LJIIL.onNext(bool2);
        }
        Schedulers.single().scheduleDirect(new Runnable() { // from class: X.0HJl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Intent intent = new Intent("com.ss.android.ugc.aweme.app.monitor.app.final.background.main2sub");
                intent.setPackage(this.a.LIZ.getPackageName());
                intent.putExtra("extraOfIsAppForeground", this.a.LJIILIIL);
                this.a.LIZ.sendBroadcast(intent);
            }
        });
    }

    public static boolean LIZ(String str) {
        if (str != null) {
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) ":miniapp", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) ":minigame", false, 2, (Object) null)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJIIIIZZ(boolean z) {
        Intent intent = new Intent("com.ss.android.ugc.aweme.app.monitor.app.background");
        intent.setPackage(this.LIZ.getPackageName());
        intent.putExtra("extraOfProcessName", LIZLLL());
        intent.putExtra("extraOfIsAppForeground", z);
        this.LIZ.sendBroadcast(intent);
        QmiHandler.removeCallbacksAndMessages2(this.LJIIIZ, null);
        if (z) {
            this.LJIIIZ.postDelayed(new Runnable() { // from class: X.0IFN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.LJIIJJI) {
                        AppMonitorProcessHelper appMonitorProcessHelper = this.a;
                        appMonitorProcessHelper.getClass();
                        Intent intent2 = new Intent("com.ss.android.ugc.aweme.app.monitor.heart.beat");
                        intent2.setPackage(appMonitorProcessHelper.LIZ.getPackageName());
                        intent2.putExtra("extraOfProcessName", appMonitorProcessHelper.LIZLLL());
                        appMonitorProcessHelper.LIZ.sendBroadcast(intent2);
                        this.a.LJIIIZ.postDelayed(this, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                    }
                }
            }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        }
    }

    public AppMonitorProcessHelper(Application app2) throws Exception {
        Intrinsics.checkNotNullParameter(app2, "app");
        this.LIZ = app2;
        PublishSubject<C21684319mw> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LIZIZ = publishSubjectCreate;
        PublishSubject<C21684319mw> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.LIZJ = publishSubjectCreate2;
        this.LIZLLL = new HashMap<>();
        this.LJ = "";
        this.LJFF = new HashMap<>();
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 97));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 96));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AppMonitorProcessHelper_<init>_handler");
        this.LJIIIZ = transmitHandler;
        this.LJIIJJI = true;
        PublishSubject<Boolean> publishSubjectCreate3 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate3, "create(...)");
        this.LJIIL = publishSubjectCreate3;
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: X.0IFM
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(Intent intent) {
                String action;
                String stringExtra;
                String stringExtra2;
                String stringExtra3;
                String stringExtra4;
                String stringExtra5;
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground()) {
                    if (intent != null) {
                        if (!JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                            PlayerJatoHelper.onReceiverReceive();
                        }
                    } else {
                        return;
                    }
                }
                if (intent != null && (action = intent.getAction()) != null) {
                    int iHashCode = action.hashCode();
                    if (iHashCode != -106420512) {
                        if (iHashCode != 515923619) {
                            if (iHashCode == 2004981904 && action.equals("com.ss.android.ugc.aweme.app.monitor.activity.lifecycle") && (stringExtra3 = intent.getStringExtra("extraOfProcessName")) != null && (stringExtra4 = intent.getStringExtra("extraOfActivityName")) != null && (stringExtra5 = intent.getStringExtra("extraOfActivityMethodName")) != null) {
                                if (Intrinsics.areEqual(stringExtra5, "ACTIVITY_METHOD_RESUMED")) {
                                    String strRemove = this.LIZ.LIZLLL.remove(stringExtra3);
                                    if (strRemove != null) {
                                        this.LIZ.LIZJ.onNext(new C21684319mw(stringExtra3, null, strRemove));
                                    }
                                    this.LIZ.LIZIZ.onNext(new C21684319mw(stringExtra3, null, stringExtra4));
                                    this.LIZ.LIZLLL.put(stringExtra3, stringExtra4);
                                    return;
                                }
                                if (!Intrinsics.areEqual(stringExtra5, "ACTIVITY_METHOD_PAUSED") || !Intrinsics.areEqual(this.LIZ.LIZLLL.get(stringExtra3), stringExtra4)) {
                                    return;
                                }
                                this.LIZ.LIZJ.onNext(new C21684319mw(stringExtra3, null, stringExtra4));
                                this.LIZ.LIZLLL.remove(stringExtra3);
                                return;
                            }
                            return;
                        }
                        if (!action.equals("com.ss.android.ugc.aweme.app.monitor.heart.beat") || (stringExtra2 = intent.getStringExtra("extraOfProcessName")) == null) {
                            return;
                        }
                        this.LIZ.LJFF.put(stringExtra2, Long.valueOf(SystemClock.elapsedRealtime()));
                        return;
                    }
                    if (!action.equals("com.ss.android.ugc.aweme.app.monitor.app.background") || (stringExtra = intent.getStringExtra("extraOfProcessName")) == null) {
                        return;
                    }
                    if (intent.getBooleanExtra("extraOfIsAppForeground", false)) {
                        AppMonitorProcessHelper appMonitorProcessHelper = this.LIZ;
                        appMonitorProcessHelper.LJ = stringExtra;
                        appMonitorProcessHelper.LJFF.put(stringExtra, Long.valueOf(SystemClock.elapsedRealtime()));
                    } else {
                        if (Intrinsics.areEqual(this.LIZ.LJ, stringExtra)) {
                            this.LIZ.LJ = "";
                        }
                        this.LIZ.LJFF.remove(stringExtra);
                    }
                    this.LIZ.LIZJ();
                    this.LIZ.LIZIZ();
                }
            }
        };
        BroadcastReceiver broadcastReceiver2 = new BroadcastReceiver() { // from class: X.0HJk
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(Intent intent) {
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground()) {
                    if (intent != null) {
                        if (!JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                            PlayerJatoHelper.onReceiverReceive();
                        }
                    } else {
                        return;
                    }
                } else if (intent == null) {
                    return;
                }
                String action = intent.getAction();
                if (action != null && action.hashCode() == -1140863395 && action.equals("com.ss.android.ugc.aweme.app.monitor.app.final.background.main2sub")) {
                    if (intent.getBooleanExtra("extraOfIsAppForeground", false)) {
                        if (this.LIZ.LJIILIIL == null || !Intrinsics.areEqual(this.LIZ.LJIILIIL, Boolean.TRUE)) {
                            AppMonitorProcessHelper appMonitorProcessHelper = this.LIZ;
                            Boolean bool = Boolean.TRUE;
                            appMonitorProcessHelper.LJIILIIL = bool;
                            this.LIZ.LJIIL.onNext(bool);
                            return;
                        }
                        return;
                    }
                    if (this.LIZ.LJIILIIL != null && Intrinsics.areEqual(this.LIZ.LJIILIIL, Boolean.FALSE)) {
                        return;
                    }
                    AppMonitorProcessHelper appMonitorProcessHelper2 = this.LIZ;
                    Boolean bool2 = Boolean.FALSE;
                    appMonitorProcessHelper2.LJIILIIL = bool2;
                    this.LIZ.LJIIL.onNext(bool2);
                }
            }
        };
        if (LJFF()) {
            if (Build.VERSION.SDK_INT >= 34) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("com.ss.android.ugc.aweme.app.monitor.activity.lifecycle");
                intentFilter.addAction("com.ss.android.ugc.aweme.app.monitor.app.background");
                intentFilter.addAction("com.ss.android.ugc.aweme.app.monitor.heart.beat");
                GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(app2, broadcastReceiver, intentFilter, 4);
                return;
            }
            IntentFilter intentFilter2 = new IntentFilter();
            intentFilter2.addAction("com.ss.android.ugc.aweme.app.monitor.activity.lifecycle");
            intentFilter2.addAction("com.ss.android.ugc.aweme.app.monitor.app.background");
            intentFilter2.addAction("com.ss.android.ugc.aweme.app.monitor.heart.beat");
            GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(app2, broadcastReceiver, intentFilter2);
            return;
        }
        String strLIZLLL = LIZLLL();
        Intrinsics.checkNotNullExpressionValue(strLIZLLL, "<get-curProcessName>(...)");
        if (!LIZ(strLIZLLL)) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 34) {
            IntentFilter intentFilter3 = new IntentFilter();
            intentFilter3.addAction("com.ss.android.ugc.aweme.app.monitor.app.final.background.main2sub");
            GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(app2, broadcastReceiver2, intentFilter3, 4);
        } else {
            IntentFilter intentFilter4 = new IntentFilter();
            intentFilter4.addAction("com.ss.android.ugc.aweme.app.monitor.app.final.background.main2sub");
            GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(app2, broadcastReceiver2, intentFilter4);
        }
    }

    public final void LJII(Activity activity, String str) {
        Intent intent = new Intent("com.ss.android.ugc.aweme.app.monitor.activity.lifecycle");
        intent.setPackage(this.LIZ.getPackageName());
        intent.putExtra("extraOfProcessName", LIZLLL());
        intent.putExtra("extraOfActivityName", activity.getClass().getName());
        intent.putExtra("extraOfActivityMethodName", str);
        this.LIZ.sendBroadcast(intent);
    }
}
