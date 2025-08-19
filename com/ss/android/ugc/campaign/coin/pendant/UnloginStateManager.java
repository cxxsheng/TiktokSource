package com.ss.android.ugc.campaign.coin.pendant;

import X.AbstractC1107270eoM;
import X.C1039703vE;
import X.C1107670ep0;
import X.InterfaceC1039403vB;
import X.InterfaceC1103330ei0;
import X.InterfaceC1106530enA;
import X.InterfaceC1107450eoe;
import X.InterfaceC1107500eoj;
import X.InterfaceC1107740ep7;
import android.content.Context;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.TextUtils;
import android.widget.TextView;
import com.bytedance.apm.util.ThreadUtils;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.campaign.api.popup.StartupPopupShowEvent;
import com.ss.android.ugc.campaign.coin.task.CoinTaskManager;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS42S2200000_25;
import kotlin.jvm.internal.ALambdaS72S2100000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes19.dex */
public final class UnloginStateManager {
    public static boolean LJIIL;
    public final CoinPendantManager LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public String LIZLLL;
    public String LJ;
    public Function0<Unit> LJFF;
    public final InterfaceC1107740ep7 LJI;
    public boolean LJII;
    public final Object LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public final UnloginStateManager$mJsEventSubscriber$1 LJIIJJI;

    public final void LIZ() {
        String strLJIILIIL;
        C1107670ep0 c1107670ep0;
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1039403vB.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1039403vB.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        if (!(obj instanceof InterfaceC1039403vB)) {
            obj = null;
        }
        InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
        if (interfaceC1103330ei0 == null || (c1107670ep0 = (C1107670ep0) interfaceC1103330ei0.getValue()) == null || (strLJIILIIL = c1107670ep0.LJIILIIL()) == null) {
            strLJIILIIL = "golden_coin";
        }
        Context context = this.LIZ.d;
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_from_coin_pendant", true);
        bundle.putString("themeId", strLJIILIIL);
        AccountProxyService.showLogin(context, strLJIILIIL, strLJIILIIL, bundle);
    }

    public static boolean LIZJ() {
        String strLJIIJJI;
        C1107670ep0 c1107670ep0;
        C1039703vE.LIZ.getClass();
        ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
        Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1039403vB.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1039403vB.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        Object obj2 = null;
        if (!(obj instanceof InterfaceC1039403vB)) {
            obj = null;
        }
        InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
        if (interfaceC1103330ei0 != null && (c1107670ep0 = (C1107670ep0) interfaceC1103330ei0.getValue()) != null) {
            strLJIIJJI = c1107670ep0.LJIIJJI();
        } else {
            strLJIIJJI = null;
        }
        if (!Intrinsics.areEqual(strLJIIJJI, "unlogin_count_task")) {
            return false;
        }
        Object obj3 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
        if (obj3 == null) {
            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("inject not found: ");
            sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
            campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb2));
        }
        if (obj3 instanceof InterfaceC1106530enA) {
            obj2 = obj3;
        }
        InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj2;
        if (interfaceC1106530enA == null || interfaceC1106530enA.isLogin()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [com.ss.android.ugc.campaign.coin.pendant.UnloginStateManager$mJsEventSubscriber$1] */
    public UnloginStateManager(CoinPendantManager coinManager) {
        String userId;
        Intrinsics.checkNotNullParameter(coinManager, "coinManager");
        this.LIZ = coinManager;
        C1039703vE.LIZ.getClass();
        ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
        Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) (obj instanceof InterfaceC1106530enA ? obj : null);
        if (interfaceC1106530enA != null) {
            userId = interfaceC1106530enA.getUserId();
        } else {
            userId = null;
        }
        this.LJ = userId;
        Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1107740ep7.class));
        if (obj2 == null) {
            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("inject not found: ");
            sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1107740ep7.class).getQualifiedName());
            campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb2));
        }
        InterfaceC1107740ep7 interfaceC1107740ep7 = (InterfaceC1107740ep7) (obj2 instanceof InterfaceC1107740ep7 ? obj2 : null);
        this.LJI = interfaceC1107740ep7 != null ? interfaceC1107740ep7.LIZ("CoinPendantManagerWithUnloginState") : null;
        this.LJII = true;
        this.LJIIIIZZ = new Object();
        this.LJIIJJI = new JsEventSubscriber() { // from class: com.ss.android.ugc.campaign.coin.pendant.UnloginStateManager$mJsEventSubscriber$1
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                UnloginStateManager unloginStateManager = this.a;
                synchronized (unloginStateManager.LJIIIIZZ) {
                    CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
                    campaignLogger3.i("CoinPendantManagerWithUnloginState", "receive js event");
                    unloginStateManager.LJIIJ = true;
                    if (unloginStateManager.LJIIIZ) {
                        C1039703vE.LIZ.getClass();
                        Object obj3 = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class));
                        if (obj3 == null) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("inject not found: ");
                            sb3.append(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class).getQualifiedName());
                            campaignLogger3.e("CampaignServiceManager", StringBuilderCache.release(sb3));
                        }
                        if (!(obj3 instanceof InterfaceC1107450eoe)) {
                            obj3 = null;
                        }
                        InterfaceC1107450eoe interfaceC1107450eoe = (InterfaceC1107450eoe) obj3;
                        if (interfaceC1107450eoe != null) {
                            interfaceC1107450eoe.LIZJ(0L, new ALambdaS856S0100000_25(unloginStateManager, 422));
                        }
                    }
                    EventCenter.unregisterJsEventSubscriber("loginPopupClose", this);
                }
            }
        };
    }

    @Subscribe(sticky = true)
    public final void onReceiveUnloginPopupShow(StartupPopupShowEvent event) {
        AbstractC1107270eoM abstractC1107270eoM;
        Intrinsics.checkNotNullParameter(event, "event");
        synchronized (this.LJIIIIZZ) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            campaignLogger.i("CoinPendantManagerWithUnloginState", "receive start up popup show event");
            this.LJIIIZ = true;
            if (event.getHasShow() && !this.LJIIJ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("timer group is ");
                CoinTaskManager coinTaskManager = this.LIZ.h;
                Object obj = null;
                if (coinTaskManager != null) {
                    abstractC1107270eoM = coinTaskManager.b;
                } else {
                    abstractC1107270eoM = null;
                }
                sb.append(abstractC1107270eoM);
                campaignLogger.i("CoinPendantManagerWithUnloginState", StringBuilderCache.release(sb));
                C1039703vE.LIZ.getClass();
                Object obj2 = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class));
                if (obj2 == null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("inject not found: ");
                    sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class).getQualifiedName());
                    campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb2));
                }
                if (obj2 instanceof InterfaceC1107450eoe) {
                    obj = obj2;
                }
                InterfaceC1107450eoe interfaceC1107450eoe = (InterfaceC1107450eoe) obj;
                if (interfaceC1107450eoe != null) {
                    interfaceC1107450eoe.LIZJ(0L, new ALambdaS856S0100000_25(this, 423));
                }
            }
            EventBusWrapper.unregister(this);
        }
    }

    public final void LIZLLL(String str, String str2) {
        CoinPendantManager coinPendantManager;
        InterfaceC1107500eoj interfaceC1107500eojInvoke;
        InterfaceC1107500eoj interfaceC1107500eojInvoke2;
        TextView timerMask;
        InterfaceC1107500eoj interfaceC1107500eojInvoke3;
        TextView timerMask2;
        InterfaceC1107500eoj interfaceC1107500eojInvoke4;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTaskFinished, pendantWaitText: ");
        sb.append(str);
        campaignLogger.d("CoinPendantManagerWithUnloginState", StringBuilderCache.release(sb));
        C1039703vE.LIZ.getClass();
        ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
        Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
        if (obj == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("inject not found: ");
            sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb2));
        }
        Object obj2 = null;
        if (!(obj instanceof InterfaceC1106530enA)) {
            obj = null;
        }
        InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj;
        if ((interfaceC1106530enA == null || !interfaceC1106530enA.isLogin()) && str != null) {
            if (!ThreadUtils.isMainThread()) {
                Object obj3 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class));
                if (obj3 == null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("inject not found: ");
                    sb3.append(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class).getQualifiedName());
                    campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb3));
                }
                if (obj3 instanceof InterfaceC1107450eoe) {
                    obj2 = obj3;
                }
                InterfaceC1107450eoe interfaceC1107450eoe = (InterfaceC1107450eoe) obj2;
                if (interfaceC1107450eoe != null) {
                    interfaceC1107450eoe.LIZJ(0L, new ALambdaS72S2100000_25(this, str, str2, 0));
                    return;
                }
                return;
            }
            LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
            if (loaderUtil.isNotNullOrEmpty(str2) && loaderUtil.isNotNullOrEmpty(str) && (coinPendantManager = this.LIZ) != null) {
                campaignLogger.d("CoinPendantManager", "showPendantWaitMask");
                Function0<? extends InterfaceC1107500eoj> function0 = coinPendantManager.f13764J;
                if (function0 != null && (interfaceC1107500eojInvoke4 = function0.invoke()) != null) {
                    interfaceC1107500eojInvoke4.setProgress(0.0f);
                }
                InputFilter[] inputFilterArr = {new InputFilter.LengthFilter(3)};
                Function0<? extends InterfaceC1107500eoj> function02 = coinPendantManager.f13764J;
                if (function02 != null && (interfaceC1107500eojInvoke3 = function02.invoke()) != null && (timerMask2 = interfaceC1107500eojInvoke3.getTimerMask()) != null) {
                    timerMask2.setFilters(inputFilterArr);
                }
                Function0<? extends InterfaceC1107500eoj> function03 = coinPendantManager.f13764J;
                if (function03 != null && (interfaceC1107500eojInvoke2 = function03.invoke()) != null && (timerMask = interfaceC1107500eojInvoke2.getTimerMask()) != null) {
                    timerMask.setEllipsize(TextUtils.TruncateAt.END);
                }
                Function0<? extends InterfaceC1107500eoj> function04 = coinPendantManager.f13764J;
                if (function04 != null && (interfaceC1107500eojInvoke = function04.invoke()) != null) {
                    interfaceC1107500eojInvoke.LJIIJ(str);
                }
            }
        }
        this.LJII = true;
    }

    public final void LIZIZ(long j, String str, String str2) {
        InterfaceC1107500eoj interfaceC1107500eojInvoke;
        Function0<? extends InterfaceC1107500eoj> function0 = this.LIZ.f13764J;
        if (function0 != null && (interfaceC1107500eojInvoke = function0.invoke()) != null) {
            C1039703vE.LIZ.getClass();
            Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class));
            if (obj == null) {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("inject not found: ");
                sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class).getQualifiedName());
                campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
            }
            if (!(obj instanceof InterfaceC1107450eoe)) {
                obj = null;
            }
            InterfaceC1107450eoe interfaceC1107450eoe = (InterfaceC1107450eoe) obj;
            if (interfaceC1107450eoe != null) {
                interfaceC1107450eoe.LIZJ(j, new ALambdaS42S2200000_25(str2, str, interfaceC1107500eojInvoke, this, 3));
            }
        }
    }
}
