package com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.defaulttrigger;

import X.AnonymousClass1523;
import X.C151N;
import X.C151S;
import X.C151U;
import X.C151W;
import android.os.SystemClock;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.settings.IUpdateSettingFinishListener;
import com.bytedance.ug.sdk.luckydog.api.util.livedata.ObserverLocal;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes37.dex */
public final class PollingTrigger extends AnonymousClass1523 {
    public static final /* synthetic */ KProperty[] LJIIJJI;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public ScheduledFuture<?> LJFF;
    public final AtomicBoolean LJI;
    public final Lazy LJII;
    public final PollingTrigger$mAppLifecycleCallback$1 LJIIIIZZ;
    public final ILuckyDogCommonSettingsService.Channel LJIIIZ;
    public long LJIIJ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PollingTrigger.class), "mRunnable", "getMRunnable()Ljava/lang/Runnable;");
        Reflection.property1(propertyReference1Impl);
        LJIIJJI = new KProperty[]{propertyReference1Impl};
    }

    public final Runnable LIZIZ() {
        Lazy lazy = this.LJII;
        KProperty[] kPropertyArr = LJIIJJI;
        return (Runnable) lazy.getValue();
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.util.livedata.LiveDataLocal
    public final void removeObserver(ObserverLocal<String> observerLocal) {
        super.removeObserver(observerLocal);
        LifecycleSDK.unRegisterAppLifecycleCallback(this.LJIIIIZZ);
    }

    public PollingTrigger(ILuckyDogCommonSettingsService.Channel channel, long j) {
        this.LJIIIZ = channel;
        this.LJIIJ = j;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.LJI = atomicBoolean;
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 122));
        this.LJIIIIZZ = new PollingTrigger$mAppLifecycleCallback$1(this);
        this.LIZLLL = this.LJIIJ;
        this.LJ = SystemClock.elapsedRealtime();
        this.LIZJ = SystemClock.elapsedRealtime();
        if (this.LJIIJ > 0) {
            this.LJFF = C151W.LIZ(this.LJIIJ, LIZIZ());
            atomicBoolean.set(false);
            LifecycleSDK.registerAppLifecycleCallback(this.LJIIIIZZ);
        } else {
            LuckyDogLogger.d("PollingTrigger", "polling interval is less 0");
        }
        C151U c151u = C151N.LIZ;
        C151S c151sLIZIZ = C151N.LIZIZ(channel);
        if (c151sLIZIZ != null) {
            c151sLIZIZ.LIZLLL.add(new IUpdateSettingFinishListener() { // from class: X.151s
                /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
                @Override // com.bytedance.ug.sdk.luckydog.api.settings.IUpdateSettingFinishListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onUpdateSettingFinish(com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService.Channel r6, boolean r7) {
                    /*
                        r5 = this;
                        X.151U r0 = X.C151N.LIZ
                        com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.defaulttrigger.PollingTrigger r0 = r5.LIZ
                        com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService$Channel r0 = r0.LJIIIZ
                        X.151S r0 = X.C151N.LIZIZ(r0)
                        if (r0 == 0) goto L65
                        long r0 = r0.LJI()
                        java.lang.Long r1 = java.lang.Long.valueOf(r0)
                    L14:
                        if (r7 == 0) goto L24
                        com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.defaulttrigger.PollingTrigger r0 = r5.LIZ
                        long r3 = r0.LJIIJ
                        if (r1 == 0) goto L2e
                        long r1 = r1.longValue()
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 != 0) goto L2e
                    L24:
                        com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.defaulttrigger.PollingTrigger r0 = r5.LIZ
                        java.util.concurrent.atomic.AtomicBoolean r0 = r0.LJI
                        boolean r0 = r0.get()
                        if (r0 == 0) goto L5f
                    L2e:
                        com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.defaulttrigger.PollingTrigger r0 = r5.LIZ
                        java.util.concurrent.ScheduledFuture<?> r0 = r0.LJFF
                        r4 = 0
                        if (r0 == 0) goto L38
                        r0.cancel(r4)
                    L38:
                        com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.defaulttrigger.PollingTrigger r2 = r5.LIZ
                        com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService$Channel r0 = r2.LJIIIZ
                        X.151S r0 = X.C151N.LIZIZ(r0)
                        if (r0 == 0) goto L60
                        long r0 = r0.LJI()
                    L46:
                        r2.LJIIJ = r0
                        com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.defaulttrigger.PollingTrigger r3 = r5.LIZ
                        java.lang.Runnable r2 = r3.LIZIZ()
                        com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.defaulttrigger.PollingTrigger r0 = r5.LIZ
                        long r0 = r0.LJIIJ
                        java.util.concurrent.ScheduledFuture r0 = X.C151W.LIZ(r0, r2)
                        r3.LJFF = r0
                        com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.defaulttrigger.PollingTrigger r0 = r5.LIZ
                        java.util.concurrent.atomic.AtomicBoolean r0 = r0.LJI
                        r0.set(r4)
                    L5f:
                        return
                    L60:
                        com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.defaulttrigger.PollingTrigger r0 = r5.LIZ
                        long r0 = r0.LJIIJ
                        goto L46
                    L65:
                        r1 = 0
                        goto L14
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C204957151s.onUpdateSettingFinish(com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService$Channel, boolean):void");
                }
            });
        }
    }
}
