package com.ss.android.ugc.campaign.coin.alienation.core.business;

import X.C04CE;
import X.C1030803tn;
import X.InterfaceC1033303uC;
import Y.AConsumerS89S0100000_1;
import android.R;
import android.app.Activity;
import android.os.Looper;
import android.view.View;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.tools.lifecycle.callback.AppLifecycleCallback;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.campaign.coin.alienation.core.origin.OriginPendantUIHandler;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantView;
import com.ss.android.ugc.campaign.coin.settings.flicker.CoinEmptyCheckSettings;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS126S0400000_1;
import kotlin.jvm.internal.ALambdaS37S0310000_1;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class BusinessStateHandler implements AppLifecycleCallback {
    public final BusinessStateManager a;
    public final Lazy b;
    public final BehaviorSubject<Boolean> c;
    public final BehaviorSubject<Boolean> d;
    public final BehaviorSubject<Integer> e;
    public volatile InterfaceC1033303uC f;
    public boolean g;
    public final Lazy h;

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.AppLifecycleCallback
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.AppLifecycleCallback
    public final void onEnterActivityBackground(Activity activity) {
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.AppLifecycleCallback
    public final void onEnterActivityForeground(Activity activity) {
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
    public final void onEnterForeground(Activity activity) {
    }

    public final InterfaceC1033303uC LIZ(int i) {
        return ((BusinessOwnerHandler) this.b.getValue()).LIZ().get(Integer.valueOf(i));
    }

    public final void LIZIZ(final int i) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check thread ");
        sb.append(ThreadMethodProxy.currentThread());
        sb.append(" tryRequestBusinessReplace");
        campaignLogger.i("BusinessStateHandler", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            try {
                ((ExecutorService) this.h.getValue()).submit(new Runnable() { // from class: X.04CK
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("check thread 333 ");
                        sb2.append(ThreadMethodProxy.currentThread());
                        sb2.append(" tryRequestBusinessReplace");
                        campaignLogger2.i("BusinessStateHandler", StringBuilderCache.release(sb2));
                        this.LIZJ(i);
                    }
                });
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.ali1.co.bu.bus6", "trrebusrep", "java/lang/Throwable", ProfileManager.VERSION);
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("tryRequestBusinessReplace submit e:");
                sb2.append(th);
                campaignLogger2.e("BusinessStateHandler", StringBuilderCache.release(sb2));
                return;
            }
        }
        LIZJ(i);
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
    public final void onEnterBackground(Activity activity) {
        CoinPendantView coinPendantView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEnterBackground currentBusiness:");
        sb.append(this.f);
        campaignLogger.i("BusinessStateHandler", StringBuilderCache.release(sb));
        C1030803tn c1030803tn = new C1030803tn(5);
        InterfaceC1033303uC interfaceC1033303uC = this.f;
        if (interfaceC1033303uC != null) {
            ViewParent parent = null;
            if (activity != null) {
                try {
                    View viewFindViewById = activity.findViewById(R.id.content);
                    if (viewFindViewById != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById, com.ss.android.ugc.aweme.R.id.gp_)) != null) {
                        parent = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getParent();
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.ali1.co.bu.bus6", "oenba", "java/lang/Throwable", ProfileManager.VERSION);
                    CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onEnterBackground getPendant e:");
                    sb2.append(th);
                    campaignLogger2.e("BusinessStateHandler", StringBuilderCache.release(sb2));
                    return;
                }
            }
            if ((parent instanceof CoinPendantView) && (coinPendantView = (CoinPendantView) parent) != null) {
                ThreadUtilsKt.runOnMainThread(new ALambdaS126S0400000_1(this, interfaceC1033303uC, coinPendantView, c1030803tn, 1));
            }
        }
    }

    public BusinessStateHandler(BusinessStateManager stateManager) {
        Intrinsics.checkNotNullParameter(stateManager, "stateManager");
        this.a = stateManager;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.b = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS297S0000000_1.get$arr$(910));
        BehaviorSubject<Boolean> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.c = behaviorSubjectCreate;
        BehaviorSubject<Boolean> behaviorSubjectCreate2 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate2, "create(...)");
        this.d = behaviorSubjectCreate2;
        BehaviorSubject<Integer> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(0);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.e = behaviorSubjectCreateDefault;
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS297S0000000_1.get$arr$(909));
        behaviorSubjectCreate.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS89S0100000_1(new ALambdaS885S0100000_1(this, 298), 32), new AConsumerS89S0100000_1(AFLambdaS353S0000000_1.get$arr$(457), 32));
        behaviorSubjectCreate2.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS89S0100000_1(new ALambdaS885S0100000_1(this, 297), 32), new AConsumerS89S0100000_1(AFLambdaS353S0000000_1.get$arr$(456), 32));
        behaviorSubjectCreateDefault.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS89S0100000_1(new ALambdaS885S0100000_1(this, 296), 32), new AConsumerS89S0100000_1(AFLambdaS353S0000000_1.get$arr$(455), 32));
        ThreadUtilsKt.runOnMainThread(new ALambdaS832S0100000_1(this, 463));
    }

    public final void LIZJ(int i) {
        final InterfaceC1033303uC interfaceC1033303uC;
        final C1030803tn c1030803tn;
        synchronized (BusinessStateHandler.class) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryRequestBusinessReplaceInner priority:");
            sb.append(i);
            sb.append(" needRefreshBusiness:");
            sb.append(this.g);
            campaignLogger.i("BusinessStateHandler", StringBuilderCache.release(sb));
            final InterfaceC1033303uC interfaceC1033303uC2 = this.f;
            Collection<InterfaceC1033303uC> collectionValues = ((BusinessOwnerHandler) this.b.getValue()).LIZ().values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            Iterator<T> it = collectionValues.iterator();
            while (true) {
                if (it.hasNext()) {
                    interfaceC1033303uC = (InterfaceC1033303uC) it.next();
                    if (interfaceC1033303uC.LJI()) {
                        break;
                    }
                } else {
                    interfaceC1033303uC = null;
                    break;
                }
            }
            if (!Intrinsics.areEqual(interfaceC1033303uC2, interfaceC1033303uC) || ((interfaceC1033303uC2 != null && interfaceC1033303uC2.priority() == i) || this.g)) {
                if (Intrinsics.areEqual(interfaceC1033303uC2, interfaceC1033303uC) && !this.g) {
                    c1030803tn = new C1030803tn(6);
                } else {
                    c1030803tn = new C1030803tn(1);
                }
                this.g = false;
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("tryRequestBusinessReplaceInner preBusinessOwner:");
                sb2.append(interfaceC1033303uC2);
                sb2.append(" nextBusiness:");
                sb2.append(interfaceC1033303uC);
                campaignLogger2.i("BusinessStateHandler", StringBuilderCache.release(sb2));
                this.f = interfaceC1033303uC;
                Boolean value = this.c.getValue();
                if (value != null) {
                    final boolean zBooleanValue = value.booleanValue();
                    ThreadUtilsKt.runOnMainThread(new Function0<Unit>() { // from class: com.ss.android.ugc.campaign.coin.alienation.core.business.BusinessStateHandler$tryRequestBusinessReplaceInner$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            InterfaceC1033303uC interfaceC1033303uC3 = interfaceC1033303uC2;
                            if (interfaceC1033303uC3 != null) {
                                BusinessStateHandler businessStateHandler = this;
                                C1030803tn reason = c1030803tn;
                                BusinessStateManager businessStateManager = businessStateHandler.a;
                                businessStateManager.getClass();
                                Intrinsics.checkNotNullParameter(reason, "reason");
                                HashSet hashSet = new HashSet();
                                BusinessStateManager.LJFF(new ALambdaS526S0200000_1(businessStateManager, (BusinessStateManager) hashSet, (HashSet<CoinPendantView>) 53));
                                Iterator it2 = hashSet.iterator();
                                while (it2.hasNext()) {
                                    CoinPendantView pendantView = (CoinPendantView) it2.next();
                                    businessStateManager.LIZLLL().getClass();
                                    Intrinsics.checkNotNullParameter(pendantView, "pendantView");
                                    CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("handlePreBusinessHide preOwner:");
                                    sb3.append(interfaceC1033303uC3);
                                    sb3.append(" reason:");
                                    sb3.append(reason);
                                    campaignLogger3.i("BusinessUIProxy", StringBuilderCache.release(sb3));
                                    C04CE.LIZIZ.extendAnimationHelper().LJII(pendantView, true);
                                    interfaceC1033303uC3.LJIIIIZZ().LIZIZ(BusinessUIProxy.LJ(pendantView, BusinessUIProxy.LJIIIIZZ(interfaceC1033303uC3)), BusinessUIProxy.LJII(pendantView, BusinessUIProxy.LJIIJJI(interfaceC1033303uC3)), BusinessUIProxy.LJI(pendantView, BusinessUIProxy.LJIIIZ(interfaceC1033303uC3)), reason, pendantView.LJIL());
                                }
                            }
                            BusinessStateManager businessStateManager2 = this.a;
                            InterfaceC1033303uC interfaceC1033303uC4 = interfaceC1033303uC2;
                            InterfaceC1033303uC interfaceC1033303uC5 = interfaceC1033303uC;
                            boolean z = zBooleanValue;
                            C1030803tn reason2 = c1030803tn;
                            businessStateManager2.getClass();
                            Intrinsics.checkNotNullParameter(reason2, "reason");
                            if (((Number) CoinEmptyCheckSettings.LIZ.getValue()).intValue() == 1) {
                                if (interfaceC1033303uC5 == null) {
                                    HashSet hashSet2 = new HashSet();
                                    BusinessStateManager.LJFF(new ALambdaS526S0200000_1(businessStateManager2, (BusinessStateManager) hashSet2, (HashSet<CoinPendantView>) 51));
                                    Iterator it3 = hashSet2.iterator();
                                    while (it3.hasNext()) {
                                        ((OriginPendantUIHandler) businessStateManager2.LJFF.getValue()).LIZJ(reason2, interfaceC1033303uC4, interfaceC1033303uC5, (CoinPendantView) it3.next(), z);
                                    }
                                } else {
                                    Iterator<CoinPendantView> it4 = businessStateManager2.LIZJ().iterator();
                                    while (it4.hasNext()) {
                                        ((OriginPendantUIHandler) businessStateManager2.LJFF.getValue()).LIZJ(reason2, interfaceC1033303uC4, interfaceC1033303uC5, it4.next(), z);
                                    }
                                }
                            } else {
                                Iterator<CoinPendantView> it5 = businessStateManager2.LIZJ().iterator();
                                while (it5.hasNext()) {
                                    ((OriginPendantUIHandler) businessStateManager2.LJFF.getValue()).LIZJ(reason2, interfaceC1033303uC4, interfaceC1033303uC5, it5.next(), z);
                                }
                            }
                            BusinessStateHandler businessStateHandler2 = this;
                            boolean z2 = zBooleanValue;
                            C1030803tn c1030803tn2 = c1030803tn;
                            InterfaceC1033303uC interfaceC1033303uC6 = businessStateHandler2.f;
                            if (interfaceC1033303uC6 != null) {
                                ThreadUtilsKt.runOnMainThread(new ALambdaS37S0310000_1(businessStateHandler2, interfaceC1033303uC6, z2, c1030803tn2, 0));
                            }
                            return Unit.INSTANCE;
                        }
                    });
                    value.booleanValue();
                } else {
                    new ALambdaS832S0100000_1(this, 464);
                }
                return;
            }
            CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("dispatchCoinTaskResponse business is ");
            sb3.append(interfaceC1033303uC);
            sb3.append(", return");
            campaignLogger3.i("BusinessStateHandler", StringBuilderCache.release(sb3));
        }
    }
}
