package com.ss.android.ugc.pendant_base.new_pendant_frame.allowance.component;

import X.C1101980efp;
import X.C1102220egD;
import X.C1126380fJB;
import X.C1127460fKv;
import X.C1127470fKw;
import X.C1127640fLD;
import X.C1127740fLN;
import X.C1127890fLc;
import X.C1128350fMM;
import X.C1128380fMP;
import X.C1677560teB;
import X.C2002107m4;
import X.InterfaceC1126160fIp;
import X.InterfaceC1126290fJ2;
import X.InterfaceC1126520fJP;
import X.InterfaceC1126760fJn;
import X.InterfaceC1128070fLu;
import X.InterfaceC1128290fMG;
import X.InterfaceC1128310fMI;
import X.InterfaceC1128320fMJ;
import X.InterfaceC1128410fMS;
import X.InterfaceC1128640fMp;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdFeedServiceDefault;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.pendant.IPendantFactory;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import com.ss.android.ugc.pendant_base.pipeline.video.VideoPendantPosition;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes19.dex */
public final class SwitchComponent implements InterfaceC1128410fMS, InterfaceC1126160fIp {
    public final InterfaceC1126290fJ2 a;
    public InterfaceC1128310fMI b;

    @Override // X.InterfaceC1128410fMS
    public final void LLLIIII() {
        InterfaceC1128640fMp interfaceC1128640fMp = (InterfaceC1128640fMp) this.a.query(InterfaceC1128640fMp.class);
        if (interfaceC1128640fMp != null) {
            interfaceC1128640fMp.LLJJJJJIL(false, false, true, true, true, true, new AnimatorListenerAdapter() { // from class: X.07ny
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }
            });
        }
    }

    @Override // X.InterfaceC1128410fMS
    public final void LLLLLILLIL() {
        C1128350fMM.LIZ.LIZIZ(AFLambdaS383S0000000_25.get$arr$(636));
        List listLLJZIJLIL = this.a.LLJZIJLIL(InterfaceC1128290fMG.class);
        if (listLLJZIJLIL != null) {
            Iterator it = listLLJZIJLIL.iterator();
            while (it.hasNext()) {
                ((InterfaceC1128290fMG) it.next()).LJJJJL(0.0f);
            }
        }
        InterfaceC1126760fJn interfaceC1126760fJn = (InterfaceC1126760fJn) C1128380fMP.LIZ(InterfaceC1126760fJn.class);
        if (interfaceC1126760fJn != null) {
            interfaceC1126760fJn.stopPendantCount();
        }
    }

    @Override // X.InterfaceC1128410fMS
    public final void LLLZZIL() {
        IVideoPendant iVideoPendantLIZIZ;
        IPendantFactory iPendantFactoryLJII = PendantFactoryImpl.LJII();
        if (iPendantFactoryLJII != null && (iVideoPendantLIZIZ = iPendantFactoryLJII.LIZIZ()) != null) {
            iVideoPendantLIZIZ.hidePendant(false, false);
        }
        InterfaceC1126760fJn interfaceC1126760fJn = (InterfaceC1126760fJn) C1128380fMP.LIZ(InterfaceC1126760fJn.class);
        if (interfaceC1126760fJn != null) {
            interfaceC1126760fJn.LJJLIIIJ(0.0f, VideoPendantPosition.LIZIZ);
        }
    }

    public SwitchComponent(C1126380fJB pContext) {
        Intrinsics.checkNotNullParameter(pContext, "pContext");
        this.a = pContext;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onInitFinish(C1127890fLc event) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC1128310fMI interfaceC1128310fMI = this.b;
        if (interfaceC1128310fMI != null) {
            LLJLLIL(interfaceC1128310fMI);
        }
        EventBusWrapper.unregister(this);
    }

    @Override // X.InterfaceC1128410fMS
    public final void LJIIZILJ(Function0<Unit> function0) {
        ALog.i("SwitchComponent", "fadeIn");
        LIZLLL(new ALambdaS856S0100000_25(function0, (Function0<Unit>) 458));
    }

    @Override // X.InterfaceC1128320fMJ
    public final void LIZLLL(Function0 function0) {
        if (this.a.LJJ(InterfaceC1128290fMG.class) == null) {
            function0.invoke();
            return;
        }
        InterfaceC1128320fMJ interfaceC1128320fMJ = (InterfaceC1128320fMJ) this.a.LJJ(InterfaceC1128290fMG.class);
        if (interfaceC1128320fMJ != null) {
            interfaceC1128320fMJ.LIZLLL(new ALambdaS550S0200000_25(this, (SwitchComponent) function0, (Function0<Unit>) 89));
        }
    }

    @Override // X.InterfaceC1128410fMS
    public final void LJLL(InterfaceC1128310fMI listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ALog.i("SwitchComponent", "onEvent unRegisterAllowancePendantLifecycleListener");
        Object obj = null;
        this.b = null;
        Object obj2 = C1101980efp.LIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1126520fJP.class));
        if (obj2 == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getService not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1126520fJP.class).getQualifiedName());
            C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb));
        }
        if (obj2 instanceof InterfaceC1126520fJP) {
            obj = obj2;
        }
        InterfaceC1126520fJP interfaceC1126520fJP = (InterfaceC1126520fJP) obj;
        if (interfaceC1126520fJP != null) {
            interfaceC1126520fJP.LJ(this);
        }
    }

    @Override // X.InterfaceC1128410fMS
    public final void LLJLLIL(InterfaceC1128310fMI listener) {
        boolean z;
        Intrinsics.checkNotNullParameter(listener, "listener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEvent registerAllowancePendantLifecycleListener ");
        ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1101980efp.LIZ;
        Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1126520fJP.class));
        if (obj == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getService not found: ");
            sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1126520fJP.class).getQualifiedName());
            C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb2));
        }
        Object obj2 = null;
        if ((obj instanceof InterfaceC1126520fJP) && obj != null) {
            z = false;
        } else {
            z = true;
        }
        sb.append(z);
        ALog.i("SwitchComponent", StringBuilderCache.release(sb));
        this.b = listener;
        Object obj3 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1126520fJP.class));
        if (obj3 == null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("getService not found: ");
            sb3.append(Reflection.getOrCreateKotlinClass(InterfaceC1126520fJP.class).getQualifiedName());
            C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb3));
        }
        if ((obj3 instanceof InterfaceC1126520fJP) && obj3 != null) {
            Object obj4 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1126520fJP.class));
            if (obj4 == null) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("getService not found: ");
                sb4.append(Reflection.getOrCreateKotlinClass(InterfaceC1126520fJP.class).getQualifiedName());
                C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb4));
            }
            if (obj4 instanceof InterfaceC1126520fJP) {
                obj2 = obj4;
            }
            InterfaceC1126520fJP interfaceC1126520fJP = (InterfaceC1126520fJP) obj2;
            if (interfaceC1126520fJP != null) {
                interfaceC1126520fJP.LJFF(this);
                return;
            }
            return;
        }
        EventBusWrapper.register(this);
    }

    @Override // X.InterfaceC1126160fIp
    public void onEvent(C1127740fLN event) {
        C1127460fKv currentScene;
        Activity activity;
        Context context;
        Intrinsics.checkNotNullParameter(event, "event");
        EventBusWrapper.unregister(this);
        Object obj = C1101980efp.LIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1128070fLu.class));
        if (obj == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getService not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1128070fLu.class).getQualifiedName());
            C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb));
        }
        FragmentActivity fragmentActivity = null;
        if (!(obj instanceof InterfaceC1128070fLu)) {
            obj = null;
        }
        InterfaceC1128070fLu interfaceC1128070fLu = (InterfaceC1128070fLu) obj;
        if (interfaceC1128070fLu != null && (currentScene = interfaceC1128070fLu.getCurrentScene()) != null) {
            Object objLIZ = event.LIZ("PinchMode");
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(objLIZ, bool)) {
                ALog.i("SwitchComponent", "onEvent PINCH_KEY");
                InterfaceC1128310fMI interfaceC1128310fMI = this.b;
                if (interfaceC1128310fMI != null) {
                    interfaceC1128310fMI.LJFF(currentScene.LIZIZ, false);
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(event.LIZ("TeenagerMode"), bool)) {
                ALog.i("SwitchComponent", "onEvent TEEN_KEY");
                InterfaceC1128310fMI interfaceC1128310fMI2 = this.b;
                if (interfaceC1128310fMI2 != null) {
                    interfaceC1128310fMI2.LJFF(currentScene.LIZIZ, false);
                    return;
                }
                return;
            }
            WeakReference<Activity> weakReference = currentScene.LIZLLL;
            if (weakReference != null) {
                activity = weakReference.get();
            } else {
                activity = null;
            }
            if ((activity instanceof FragmentActivity) && activity != null) {
                WeakReference<Activity> weakReference2 = currentScene.LIZLLL;
                if (weakReference2 != null) {
                    context = (Activity) weakReference2.get();
                } else {
                    context = null;
                }
                if (context instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) context;
                }
                Aweme awemeAl1 = C2002107m4.al1(fragmentActivity);
                if (awemeAl1 == null) {
                    ALog.i("SwitchComponent", "aweme is null");
                    InterfaceC1128310fMI interfaceC1128310fMI3 = this.b;
                    if (interfaceC1128310fMI3 != null) {
                        interfaceC1128310fMI3.LJFF(currentScene.LIZIZ, C1127470fKw.LIZ(currentScene, CollectionsKt___CollectionsKt.toList(C1127640fLD.LIZ())));
                        return;
                    }
                    return;
                }
                if (CommonAdDataBaseUtils.LJIILLIIL(awemeAl1) != null) {
                    ALog.i("SwitchComponent", "onEvent isBrandSplashAd");
                    InterfaceC1128310fMI interfaceC1128310fMI4 = this.b;
                    if (interfaceC1128310fMI4 != null) {
                        interfaceC1128310fMI4.LJFF(currentScene.LIZIZ, false);
                        return;
                    }
                    return;
                }
                if (RewardedAdFeedServiceDefault.LIZ().shouldShowFeedAdRewardPendant(awemeAl1)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("not match RewardedAd:");
                    sb2.append(awemeAl1.getAid());
                    ALog.i("SwitchComponent", StringBuilderCache.release(sb2));
                    InterfaceC1128310fMI interfaceC1128310fMI5 = this.b;
                    if (interfaceC1128310fMI5 != null) {
                        interfaceC1128310fMI5.LJFF(currentScene.LIZIZ, false);
                        return;
                    }
                    return;
                }
                if (C1677560teB.LIZ(awemeAl1)) {
                    ALog.i("SwitchComponent", "onEvent isAntiAddiction");
                    InterfaceC1128310fMI interfaceC1128310fMI6 = this.b;
                    if (interfaceC1128310fMI6 != null) {
                        interfaceC1128310fMI6.LJFF(currentScene.LIZIZ, false);
                        return;
                    }
                    return;
                }
                if (Intrinsics.areEqual(currentScene.LIZ, "detail") && awemeAl1.isLive()) {
                    ALog.i("SwitchComponent", "detail activity not show when is live");
                    InterfaceC1128310fMI interfaceC1128310fMI7 = this.b;
                    if (interfaceC1128310fMI7 != null) {
                        interfaceC1128310fMI7.LJFF(currentScene.LIZIZ, false);
                        return;
                    }
                    return;
                }
                InterfaceC1128310fMI interfaceC1128310fMI8 = this.b;
                if (interfaceC1128310fMI8 != null) {
                    interfaceC1128310fMI8.LJFF(currentScene.LIZIZ, C1127470fKw.LIZ(currentScene, CollectionsKt___CollectionsKt.toList(C1127640fLD.LIZ())));
                }
            }
        }
    }
}
