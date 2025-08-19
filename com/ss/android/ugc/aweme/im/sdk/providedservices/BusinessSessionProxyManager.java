package com.ss.android.ugc.aweme.im.sdk.providedservices;

import android.content.Context;
import com.bytedance.android.ec.model.live.ECPromotionListTopData;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.sessionlist.IBusinessSessionProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS174S1100000_50;
import kotlin.jvm.internal.ALambdaS409S0000000_50;
import kotlin.jvm.internal.ALambdaS60S0001000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes47.dex */
public final class BusinessSessionProxyManager {
    public static final BusinessSessionProxyManager INSTANCE = new BusinessSessionProxyManager();
    public static final Set<KClass<? extends IBusinessSessionProxy>> secPartyClazzList = new LinkedHashSet();

    public final boolean flowExpOpen() {
        return PlatformAbility.LIZIZ.getFlowBiz().LIZ();
    }

    public final void registerEcom() {
        Class clsLIZIZ = PlatformAbility.LIZIZ.getBizSession().LIZIZ();
        if (clsLIZIZ != null) {
            secPartyClazzList.add(JvmClassMappingKt.getKotlinClass(clsLIZIZ));
        }
    }

    public final void registerFlow() {
        Class clsLIZJ;
        if (flowExpOpen() && (clsLIZJ = PlatformAbility.LIZIZ.getBizSession().LIZJ()) != null) {
            secPartyClazzList.add(JvmClassMappingKt.getKotlinClass(clsLIZJ));
        }
    }

    public final <CLS extends IBusinessSessionProxy> void load(final int i, final Class<CLS> cls) {
        IMLog.i("business session load");
        ImTask.callInBackground("BusinessSessionProxyManager_registerFlow", new Callable() { // from class: com.ss.android.ugc.aweme.im.sdk.providedservices.BusinessSessionProxyManager.load.1
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() {
                call();
                return Unit.INSTANCE;
            }

            @Override // java.util.concurrent.Callable
            public final void call() {
                BusinessSessionProxyManager businessSessionProxyManager = BusinessSessionProxyManager.INSTANCE;
                Class<CLS> cls2 = cls;
                int i2 = i;
                if (cls2 != 0) {
                    if (BusinessSessionProxyManager.secPartyClazzList.contains(JvmClassMappingKt.getKotlinClass(cls2))) {
                        PlatformAbility.LIZIZ.getBizSession().LIZ(JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getKotlinClass(cls2)), new ALambdaS60S0001000_50(i2, 1));
                        return;
                    } else {
                        IMLog.LIZJ("business session load failed");
                        return;
                    }
                }
                Iterator<T> it = BusinessSessionProxyManager.secPartyClazzList.iterator();
                while (it.hasNext()) {
                    KClass kClass = (KClass) it.next();
                    BusinessSessionProxyManager businessSessionProxyManager2 = BusinessSessionProxyManager.INSTANCE;
                    PlatformAbility.LIZIZ.getBizSession().LIZ(JvmClassMappingKt.getJavaClass(kClass), new ALambdaS60S0001000_50(i2, 2));
                }
            }
        });
    }

    private final <CLS extends IBusinessSessionProxy> void getBusinessServiceAsync(KClass<CLS> kClass, Function1<? super IBusinessSessionProxy, Unit> function1) {
        PlatformAbility.LIZIZ.getBizSession().LIZ(JvmClassMappingKt.getJavaClass((KClass) kClass), new ALambdaS934S0100000_50(function1, (Function1<? super ECPromotionListTopData, Unit>) 159));
    }

    public final <CLS extends IBusinessSessionProxy> void onLogout(String from, final Class<CLS> cls) {
        Intrinsics.checkNotNullParameter(from, "from");
        IMLog.i("business session onLogout");
        ImTask.callInBackground("BusinessSessionProxyManager_registerFlow", new Callable() { // from class: com.ss.android.ugc.aweme.im.sdk.providedservices.BusinessSessionProxyManager.onLogout.1
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() {
                call();
                return Unit.INSTANCE;
            }

            @Override // java.util.concurrent.Callable
            public final void call() {
                BusinessSessionProxyManager businessSessionProxyManager = BusinessSessionProxyManager.INSTANCE;
                Class<CLS> cls2 = cls;
                if (cls2 != 0) {
                    if (BusinessSessionProxyManager.secPartyClazzList.contains(JvmClassMappingKt.getKotlinClass(cls2))) {
                        PlatformAbility.LIZIZ.getBizSession().LIZ(JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getKotlinClass(cls2)), new ALambdaS409S0000000_50(2));
                        return;
                    } else {
                        IMLog.LIZJ("business session onLogout service==null");
                        return;
                    }
                }
                Iterator<T> it = BusinessSessionProxyManager.secPartyClazzList.iterator();
                while (it.hasNext()) {
                    KClass kClass = (KClass) it.next();
                    BusinessSessionProxyManager businessSessionProxyManager2 = BusinessSessionProxyManager.INSTANCE;
                    PlatformAbility.LIZIZ.getBizSession().LIZ(JvmClassMappingKt.getJavaClass(kClass), new ALambdaS409S0000000_50(3));
                }
            }
        });
    }

    public final void showPrivacyDialog(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        Class clsLIZIZ = platformAbility.getBizSession().LIZIZ();
        if (clsLIZIZ != null) {
            if (secPartyClazzList.contains(JvmClassMappingKt.getKotlinClass(clsLIZIZ))) {
                platformAbility.getBizSession().LIZ(JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getKotlinClass(clsLIZIZ)), new ALambdaS174S1100000_50(context, str, 17));
            } else {
                platformAbility.getBizSession().LIZLLL(context, null, str);
            }
        }
    }

    private final <CLS extends IBusinessSessionProxy> void getBusinessServiceAsync(Class<CLS> cls, Function1<? super IBusinessSessionProxy, Unit> function1) {
        if (cls != null) {
            if (secPartyClazzList.contains(JvmClassMappingKt.getKotlinClass(cls))) {
                PlatformAbility.LIZIZ.getBizSession().LIZ(JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getKotlinClass(cls)), new ALambdaS934S0100000_50(function1, (Function1<? super ECPromotionListTopData, Unit>) 159));
                return;
            } else {
                function1.invoke(null);
                return;
            }
        }
        Iterator<T> it = secPartyClazzList.iterator();
        while (it.hasNext()) {
            PlatformAbility.LIZIZ.getBizSession().LIZ(JvmClassMappingKt.getJavaClass((KClass) it.next()), new ALambdaS934S0100000_50(function1, (Function1<? super ECPromotionListTopData, Unit>) 159));
        }
    }

    public final <CLS extends IBusinessSessionProxy> void clearUnRead(String from, Class<CLS> cls) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (cls != null) {
            if (secPartyClazzList.contains(JvmClassMappingKt.getKotlinClass(cls))) {
                PlatformAbility.LIZIZ.getBizSession().LIZ(JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getKotlinClass(cls)), new ALambdaS409S0000000_50(0));
                return;
            } else {
                IMLog.LIZJ("business session clearUnRead service==null");
                return;
            }
        }
        Iterator<T> it = secPartyClazzList.iterator();
        while (it.hasNext()) {
            PlatformAbility.LIZIZ.getBizSession().LIZ(JvmClassMappingKt.getJavaClass((KClass) it.next()), new ALambdaS409S0000000_50(1));
        }
    }
}
