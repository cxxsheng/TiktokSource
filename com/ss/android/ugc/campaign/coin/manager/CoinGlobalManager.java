package com.ss.android.ugc.campaign.coin.manager;

import X.C1039703vE;
import X.C1107390eoY;
import X.C1107550eoo;
import X.C1107600eot;
import X.C1107670ep0;
import X.InterfaceC1039403vB;
import X.InterfaceC1103330ei0;
import X.InterfaceC1107320eoR;
import X.InterfaceC1107500eoj;
import X.InterfaceC1292220jcf;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.gson.JsonObject;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.api.coin.CoinEntryType;
import com.ss.android.ugc.campaign.api.coin.ICoinGlobalManager;
import com.ss.android.ugc.campaign.api.coin.ICoinService;
import com.ss.android.ugc.campaign.coin.awardpendant.service.BigAwardServiceImpl;
import com.ss.android.ugc.campaign.coin.exp.DyCurrentPageInfoOpt;
import com.ss.android.ugc.campaign.coin.newpendant.MutliScenceManager;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantManager;
import com.ss.android.ugc.campaign.host.CoinServiceImpl;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes19.dex */
public final class CoinGlobalManager implements ICoinGlobalManager {
    public static long c;
    public static volatile CoinGlobalManager d;
    public final ArrayList<InterfaceC1107320eoR> a = new ArrayList<>();
    public final HashMap<Fragment, InterfaceC1107320eoR> b = new HashMap<>();

    public static CoinGlobalManager LIZIZ() {
        if (d == null) {
            synchronized (CoinGlobalManager.class) {
                if (d == null) {
                    d = new CoinGlobalManager();
                }
            }
        }
        return d;
    }

    @Override // X.InterfaceC1107320eoR
    public final void attachView(Context context, ViewGroup root) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(root, "root");
    }

    @Override // X.InterfaceC1107320eoR
    public final String getCoinVersion() {
        return "";
    }

    @Override // X.InterfaceC1107320eoR
    public final JsonObject getGoldFeature() {
        return null;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinGlobalManager, X.InterfaceC1107320eoR
    public void onClickBubbleEvent(String str) {
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinGlobalManager, X.InterfaceC1107320eoR
    public void onShowBubbleEvent(String str) {
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinGlobalManager
    public final void setTeenModeTurnOffStatus(boolean z) {
    }

    @Override // X.InterfaceC1107320eoR
    public final void tryShowBubble(C1107550eoo c1107550eoo) {
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinGlobalManager
    public final void afterBoot() {
        Task.callInBackground(new Callable() { // from class: X.03uw
            @Override // java.util.concurrent.Callable
            public final Object call() {
                boolean z;
                C1039703vE.LIZ.getClass();
                Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(C0UKK.class));
                if (obj == null) {
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("inject not found: ");
                    sb.append(Reflection.getOrCreateKotlinClass(C0UKK.class).getQualifiedName());
                    campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
                }
                Object value = null;
                if (!(obj instanceof C0UKK)) {
                    obj = null;
                }
                InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
                if (interfaceC1103330ei0 != null) {
                    value = interfaceC1103330ei0.getValue();
                }
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("run task ");
                if (value == null) {
                    z = true;
                } else {
                    z = false;
                }
                sb2.append(z);
                campaignLogger2.i("CoinGlobalManager", StringBuilderCache.release(sb2));
                if (C1037403ur.LIZ() != null) {
                    campaignLogger2.i("CoinGlobalManager", "afterBoot to get getCoinConfFromRepo 111");
                }
                EventBusWrapper.post(new Object() { // from class: X.03ux
                });
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinGlobalManager
    public final InterfaceC1292220jcf createNetworkPartner() {
        ICoinService iCoinServiceLJIIIZ = CoinServiceImpl.LJIIIZ();
        if (iCoinServiceLJIIIZ != null) {
            return iCoinServiceLJIIIZ.LIZLLL();
        }
        return null;
    }

    @Override // X.InterfaceC1107320eoR
    public final void hideFromCrowIncentive() {
        InterfaceC1107320eoR interfaceC1107320eoR = (InterfaceC1107320eoR) CollectionsKt___CollectionsKt.firstOrNull((List) this.a);
        if (interfaceC1107320eoR != null) {
            interfaceC1107320eoR.hideFromCrowIncentive();
        }
    }

    public static ICoinGlobalManager LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICoinGlobalManager.class, false);
        if (serviceFromMap != null) {
            return (ICoinGlobalManager) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // X.InterfaceC1107320eoR
    public final void avoid() {
        Iterator<InterfaceC1107320eoR> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().avoid();
        }
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinGlobalManager
    public final boolean curPageOpt() {
        Lazy lazy = DyCurrentPageInfoOpt.LIZ;
        if (((Number) DyCurrentPageInfoOpt.LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinGlobalManager
    public final Rect getCoinPendantPosition() {
        InterfaceC1107500eoj interfaceC1107500eojInvoke;
        View realView;
        Iterator<InterfaceC1107320eoR> it = this.a.iterator();
        while (it.hasNext()) {
            InterfaceC1107320eoR next = it.next();
            if (next instanceof CoinPendantManager) {
                Function0<? extends InterfaceC1107500eoj> function0 = ((CoinPendantManager) next).f13764J;
                if (function0 == null || (interfaceC1107500eojInvoke = function0.invoke()) == null || (realView = interfaceC1107500eojInvoke.getRealView()) == null) {
                    return null;
                }
                Rect rect = new Rect();
                realView.getGlobalVisibleRect(rect);
                return rect;
            }
        }
        return null;
    }

    @Override // X.InterfaceC1107320eoR
    public final CoinEntryType getEntryType() {
        InterfaceC1107320eoR next;
        Iterator<InterfaceC1107320eoR> it = this.a.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.isCoinUsable()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC1107320eoR interfaceC1107320eoR = next;
        if (interfaceC1107320eoR == null) {
            return null;
        }
        return interfaceC1107320eoR.getEntryType();
    }

    @Override // X.InterfaceC1107320eoR
    public final boolean inServerTime() {
        InterfaceC1107320eoR next;
        Iterator<InterfaceC1107320eoR> it = this.a.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.isCoinUsable()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC1107320eoR interfaceC1107320eoR = next;
        if (interfaceC1107320eoR != null) {
            return interfaceC1107320eoR.inServerTime();
        }
        return false;
    }

    @Override // X.InterfaceC1107320eoR
    public final boolean isCoinUsable() {
        InterfaceC1107320eoR next;
        Iterator<InterfaceC1107320eoR> it = this.a.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.isCoinUsable()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC1107320eoR interfaceC1107320eoR = next;
        if (interfaceC1107320eoR != null) {
            return interfaceC1107320eoR.isCoinUsable();
        }
        return false;
    }

    @Override // X.InterfaceC1107320eoR
    public final boolean isCoinVisible() {
        InterfaceC1107320eoR next;
        Iterator<InterfaceC1107320eoR> it = this.a.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.isCoinVisible()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC1107320eoR interfaceC1107320eoR = next;
        if (interfaceC1107320eoR != null) {
            return interfaceC1107320eoR.isCoinVisible();
        }
        return false;
    }

    @Override // X.InterfaceC1107320eoR
    public final boolean isUserClose() {
        InterfaceC1107320eoR next;
        Iterator<InterfaceC1107320eoR> it = this.a.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.isCoinUsable()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC1107320eoR interfaceC1107320eoR = next;
        if (interfaceC1107320eoR != null) {
            return interfaceC1107320eoR.isUserClose();
        }
        return true;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinGlobalManager
    public final C1107670ep0 getUnloginCoinPendantConfig() {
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
        if (interfaceC1103330ei0 == null) {
            return null;
        }
        return (C1107670ep0) interfaceC1103330ei0.getValue();
    }

    @Override // X.InterfaceC1107320eoR
    public final void updatePendantData(String pendantData) {
        Intrinsics.checkNotNullParameter(pendantData, "pendantData");
    }

    @Override // X.InterfaceC1107320eoR
    public final void cancelTimer(boolean z) {
        InterfaceC1107320eoR interfaceC1107320eoR = (InterfaceC1107320eoR) CollectionsKt___CollectionsKt.firstOrNull((List) this.a);
        if (interfaceC1107320eoR != null) {
            interfaceC1107320eoR.cancelTimer(false);
        }
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinGlobalManager
    public final void eventShowFunnel(String reason, String enter) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(enter, "enter");
        C1107390eoY.LIZ(reason, enter);
    }

    @Override // X.InterfaceC1107320eoR
    public final void changePendantStatus(int i, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Iterator<InterfaceC1107320eoR> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().changePendantStatus(i, enterFrom);
        }
    }

    @Override // X.InterfaceC1107320eoR
    public final int restartCoinTask(long j, boolean z) {
        InterfaceC1107320eoR next;
        if (z) {
            InterfaceC1107320eoR interfaceC1107320eoR = (InterfaceC1107320eoR) CollectionsKt___CollectionsKt.firstOrNull((List) this.a);
            if (interfaceC1107320eoR == null) {
                return -1;
            }
            return interfaceC1107320eoR.restartCoinTask(j, z);
        }
        Iterator<InterfaceC1107320eoR> it = this.a.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.isCoinUsable()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC1107320eoR interfaceC1107320eoR2 = next;
        if (interfaceC1107320eoR2 == null) {
            return -1;
        }
        return interfaceC1107320eoR2.restartCoinTask(j, z);
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinGlobalManager
    public final InterfaceC1107320eoR newCoinPendantManager(final LifecycleOwner lifecycleOwner, Fragment containerFragment) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(containerFragment, "containerFragment");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.d("CoinGlobalManager", "CoinGlobalManager newCoinManager");
        final CoinPendantManager coinPendantManager = new CoinPendantManager(lifecycleOwner);
        this.a.add(coinPendantManager);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CoinGlobalManager_newCoinPendantManager");
        transmitHandler.post(new Runnable() { // from class: X.0KHH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (lifecycleOwner.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
                    C04CE.LIZIZ.addManager(coinPendantManager);
                }
                Task.callInBackground(new Callable() { // from class: X.0KHG
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        BigAwardServiceImpl.LIZJ().LIZ();
                        return Unit.INSTANCE;
                    }
                });
            }
        });
        campaignLogger.i("CoinGlobalManager", "math lifecycle optimize");
        this.b.put(containerFragment, coinPendantManager);
        lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.04CI
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                this.a.a.remove(coinPendantManager);
                C04CE.LIZIZ.removeManager(coinPendantManager);
            }
        });
        return coinPendantManager;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinGlobalManager
    public final void clearManagers(Fragment containerFragment, C1107600eot c1107600eot) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(containerFragment, "containerFragment");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearManagers: ");
        sb.append(this.a.size());
        sb.append(" getPendantManagers():");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getPendantManagers managers size: ");
        ArrayList<InterfaceC1107320eoR> arrayList = this.a;
        Integer numValueOf2 = null;
        if (arrayList != null) {
            numValueOf = Integer.valueOf(arrayList.size());
        } else {
            numValueOf = null;
        }
        sb2.append(numValueOf);
        campaignLogger.d("CoinGlobalManager", StringBuilderCache.release(sb2));
        ArrayList<InterfaceC1107320eoR> arrayList2 = this.a;
        if (arrayList2 != null) {
            ArrayList arrayList3 = new ArrayList();
            Iterator<InterfaceC1107320eoR> it = arrayList2.iterator();
            while (it.hasNext()) {
                InterfaceC1107320eoR next = it.next();
                if (next instanceof CoinPendantManager) {
                    arrayList3.add(next);
                }
            }
            numValueOf2 = Integer.valueOf(arrayList3.size());
        }
        sb.append(numValueOf2);
        campaignLogger.i("CoinGlobalManager", StringBuilderCache.release(sb));
        Iterator<InterfaceC1107320eoR> it2 = this.a.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        boolean z = true;
        while (it2.hasNext()) {
            InterfaceC1107320eoR next2 = it2.next();
            Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
            InterfaceC1107320eoR interfaceC1107320eoR = next2;
            if (interfaceC1107320eoR instanceof CoinPendantManager) {
                if (Intrinsics.areEqual(this.b.get(containerFragment), interfaceC1107320eoR)) {
                    CampaignLogger.INSTANCE.i("CoinGlobalManager", "fragment match");
                    CoinPendantManager coinPendantManager = (CoinPendantManager) interfaceC1107320eoR;
                    coinPendantManager.getClass();
                    c = System.currentTimeMillis();
                    MutliScenceManager mutliScenceManager = coinPendantManager.N;
                    if (mutliScenceManager != null) {
                        mutliScenceManager.LJ();
                    }
                    coinPendantManager.onDestroy();
                    it2.remove();
                } else {
                    CampaignLogger.INSTANCE.i("CoinGlobalManager", "fragment not match, ignore");
                    z = false;
                }
            }
        }
        if (z) {
            CoinServiceImpl.LJIIIZ().LJFF(c1107600eot);
        }
        this.b.remove(containerFragment);
        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("clearManagers: after removed ");
        sb3.append(this.a.size());
        sb3.append(" map size ");
        sb3.append(this.b.size());
        campaignLogger2.i("CoinGlobalManager", StringBuilderCache.release(sb3));
    }

    @Override // X.InterfaceC1107320eoR
    public final boolean setUserClose(boolean z, boolean z2, boolean z3) {
        InterfaceC1107320eoR next;
        Iterator<InterfaceC1107320eoR> it = this.a.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                InterfaceC1107320eoR interfaceC1107320eoR = next;
                if (!z || interfaceC1107320eoR.isCoinUsable()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC1107320eoR interfaceC1107320eoR2 = next;
        if (interfaceC1107320eoR2 != null) {
            return interfaceC1107320eoR2.setUserClose(z, z2, z3);
        }
        return false;
    }
}
