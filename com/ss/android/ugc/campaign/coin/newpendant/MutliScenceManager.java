package com.ss.android.ugc.campaign.coin.newpendant;

import X.AbstractActivityC1074780dxx;
import X.AnonymousClass1463;
import X.C04CR;
import X.C04CS;
import X.C0CZE;
import X.C0UKK;
import X.C1025390cgI;
import X.C1039703vE;
import X.C1102620egr;
import X.C1103140ehh;
import X.C1107360eoV;
import X.C1107390eoY;
import X.C1107420eob;
import X.C1107490eoi;
import X.C1107600eot;
import X.C1107640eox;
import X.C1107680ep1;
import X.InterfaceC1101920efj;
import X.InterfaceC1102640egt;
import X.InterfaceC1103320ehz;
import X.InterfaceC1103330ei0;
import X.InterfaceC1106670enO;
import X.InterfaceC1106700enR;
import X.InterfaceC1107450eoe;
import X.InterfaceC1107500eoj;
import Y.AObjectS163S0100000_25;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotosFlowPageOpenOpt3AB;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.task.commontask.videotask.rule.LivePreviewRule;
import com.ss.android.ugc.aweme.task.commontask.videotask.rule.VideoTimeRule;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.api.coin.CoinEntryType;
import com.ss.android.ugc.campaign.coin.exp.DyCoinViewCreateOptExp;
import com.ss.android.ugc.campaign.coin.manager.CoinChecker;
import com.ss.android.ugc.campaign.coin.manager.CoinHideManager;
import com.ss.android.ugc.campaign.coin.newpendant.MutliScenceManager;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantManager;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantView;
import com.ss.android.ugc.campaign.coin.task.CoinTaskManager;
import com.ss.android.ugc.campaign.coin.task.digg.CoinFriendDiggTaskServiceImpl;
import com.ss.android.ugc.campaign.coin.task.follow.CoinFollowTaskManager;
import com.ss.android.ugc.campaign.coin.task.share.CoinShareTaskManager;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.campaign.timer.CountDownTimerV2;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS138S0110000_25;
import kotlin.jvm.internal.ALambdaS149S0101000_1;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.ALambdaS72S0210000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes19.dex */
public final class MutliScenceManager {
    public static final /* synthetic */ int LJIJ = 0;
    public final CoinPendantManager LIZ;
    public final String LIZIZ;
    public C04CS<InterfaceC1107500eoj> LIZJ;
    public CoinCountdownComponent LIZLLL;
    public float LJ;
    public final long LJFF;
    public float LJI;
    public float LJII;
    public int LJIIIIZZ;
    public String LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public final LinkedList<WeakReference<Activity>> LJIIL;
    public C1107420eob LJIILIIL;
    public int LJIILJJIL;
    public final TransmitHandler LJIILL;
    public final C1107360eoV LJIILLIIL;
    public final AObjectS163S0100000_25 LJIIZILJ;

    public final void LIZJ() {
        CampaignLogger.INSTANCE.i("MutliScenceManager", "initTaskManager");
        CoinPendantManager coinPendantManager = this.LIZ;
        if (coinPendantManager.e == null) {
            coinPendantManager.LJIILJJIL(new Exception("initTaskManager config is null"));
            return;
        }
        CoinCountdownComponent coinCountdownComponent = new CoinCountdownComponent(0);
        this.LIZLLL = coinCountdownComponent;
        coinCountdownComponent.LJJI(this.LIZ.o);
        InterfaceC1107450eoe interfaceC1107450eoe = this.LIZ.q;
        if (interfaceC1107450eoe != null) {
            interfaceC1107450eoe.LIZ(0L, new ALambdaS909S0100000_25(this, 248), new ALambdaS856S0100000_25(this, 408));
        }
    }

    public final void LJ() {
        HashMap<C04CR, InterfaceC1107500eoj> map;
        C1107360eoV c1107360eoV;
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        if (!(obj instanceof InterfaceC1102640egt)) {
            obj = null;
        }
        InterfaceC1103320ehz interfaceC1103320ehz = (InterfaceC1103320ehz) obj;
        if (interfaceC1103320ehz != null && (c1107360eoV = this.LJIILLIIL) != null) {
            interfaceC1103320ehz.LJFF(c1107360eoV);
        }
        this.LIZ.LJJIIJZLJL(new ALambdaS832S0100000_1(this, 531), false);
        C04CS<InterfaceC1107500eoj> c04cs = this.LIZJ;
        if (c04cs != null && (map = c04cs.LIZIZ) != null) {
            Iterator<Map.Entry<C04CR, InterfaceC1107500eoj>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Object obj2 = (InterfaceC1107500eoj) it.next().getValue();
                if (obj2 != null && (obj2 instanceof View)) {
                    View view = (View) obj2;
                    view.removeOnAttachStateChangeListener(null);
                    ViewParent parent = view.getParent();
                    if (parent instanceof ViewGroup) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view);
                    }
                }
            }
        }
        C04CS<InterfaceC1107500eoj> c04cs2 = this.LIZJ;
        if (c04cs2 != null) {
            c04cs2.LIZIZ.clear();
            c04cs2.LJI = null;
            c04cs2.LJ = null;
        }
        C1107420eob c1107420eob = this.LJIILIIL;
        if (c1107420eob != null) {
            C1039703vE.LIZ.getClass();
            Object obj3 = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1106670enO.class));
            if (obj3 == null) {
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("inject not found: ");
                sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1106670enO.class).getQualifiedName());
                campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb2));
            }
            if (!(obj3 instanceof InterfaceC1106670enO)) {
                obj3 = null;
            }
            InterfaceC1106670enO interfaceC1106670enO = (InterfaceC1106670enO) obj3;
            if (interfaceC1106670enO != null) {
                interfaceC1106670enO.LIZJ(c1107420eob);
            }
        }
        this.LJIILIIL = null;
        C04CS<InterfaceC1107500eoj> c04cs3 = this.LIZJ;
        if (c04cs3 != null) {
            c04cs3.LJ = null;
        }
        C1039703vE.LIZ.getClass();
        Object obj4 = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class));
        if (obj4 == null) {
            CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("inject not found: ");
            sb3.append(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class).getQualifiedName());
            campaignLogger3.e("CampaignServiceManager", StringBuilderCache.release(sb3));
        }
        if (!(obj4 instanceof InterfaceC1102640egt)) {
            obj4 = null;
        }
        InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj4;
        if (interfaceC1103330ei0 != null) {
            interfaceC1103330ei0.LIZLLL(this.LJIIZILJ);
        }
        CoinShareTaskManager coinShareTaskManager = this.LIZ.i;
        if (coinShareTaskManager != null) {
            coinShareTaskManager.LJFF();
        }
        CoinFollowTaskManager coinFollowTaskManager = this.LIZ.j;
        if (coinFollowTaskManager != null) {
            coinFollowTaskManager.onDestroy();
        }
        C1102620egr c1102620egr = this.LIZ.k;
        if (c1102620egr != null) {
            CoinFriendDiggTaskServiceImpl.LJI().LIZLLL(null);
            EventBusWrapper.unregister(c1102620egr);
            c1102620egr.LIZJ = null;
        }
        CoinCountdownComponent coinCountdownComponent = this.LIZLLL;
        if (coinCountdownComponent != null) {
            coinCountdownComponent.LJJI(null);
        }
        CoinCountdownComponent coinCountdownComponent2 = this.LIZLLL;
        if ((coinCountdownComponent2 instanceof CoinCountdownComponent) && coinCountdownComponent2 != null) {
            CampaignLogger.INSTANCE.e("CoinCountdownComponent", "VideoTimerGroup onDestroy");
            coinCountdownComponent2.b.clear();
            CountDownTimerV2 countDownTimerV2 = coinCountdownComponent2.c;
            if (countDownTimerV2 != null) {
                countDownTimerV2.stop();
            }
            coinCountdownComponent2.a = false;
            coinCountdownComponent2.c = null;
            C1103140ehh c1103140ehh = coinCountdownComponent2.i;
            if (c1103140ehh != null) {
                Function1<? super Boolean, Unit> listener = coinCountdownComponent2.s;
                Intrinsics.checkNotNullParameter(listener, "listener");
                c1103140ehh.LIZLLL.remove(listener);
            }
            C1103140ehh c1103140ehh2 = coinCountdownComponent2.j;
            if (c1103140ehh2 != null) {
                Function1<? super Boolean, Unit> listener2 = coinCountdownComponent2.r;
                Intrinsics.checkNotNullParameter(listener2, "listener");
                c1103140ehh2.LIZLLL.remove(listener2);
            }
            C1103140ehh c1103140ehh3 = coinCountdownComponent2.i;
            if (c1103140ehh3 != null) {
                c1103140ehh3.LIZJ();
            }
            coinCountdownComponent2.i = null;
            C1103140ehh c1103140ehh4 = coinCountdownComponent2.j;
            if (c1103140ehh4 != null) {
                c1103140ehh4.LIZJ();
            }
            coinCountdownComponent2.j = null;
            LivePreviewRule livePreviewRule = coinCountdownComponent2.u;
            if (livePreviewRule != null) {
                livePreviewRule.LIZJ(coinCountdownComponent2.f13762t);
            }
            coinCountdownComponent2.u = null;
            VideoTimeRule videoTimeRule = coinCountdownComponent2.w;
            if (videoTimeRule != null) {
                videoTimeRule.LIZJ(coinCountdownComponent2.v);
            }
            coinCountdownComponent2.w = null;
            try {
                Disposable disposable = coinCountdownComponent2.g;
                coinCountdownComponent2.g = null;
                if (disposable != null && !disposable.isDisposed()) {
                    disposable.dispose();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.new91.CoinCountdownComponent", "odes", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        this.LIZLLL = null;
        QmiHandler.removeCallbacksAndMessages2(this.LJIILL, null);
    }

    public static boolean LIZIZ(FragmentActivity fragmentActivity) {
        if (((Number) DyCoinViewCreateOptExp.LIZ.getValue()).intValue() == 1) {
            if (!(fragmentActivity instanceof IMainActivity) && !(fragmentActivity instanceof AnonymousClass1463)) {
                return false;
            }
            return true;
        }
        if ((fragmentActivity instanceof AbstractActivityC1074780dxx) && PhotosFlowPageOpenOpt3AB.LIZ.getCoinEndantView()) {
            return false;
        }
        return true;
    }

    public final void LJFF(boolean z) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onOverrideChange: ");
        sb.append(z);
        campaignLogger.d("MutliScenceManager", StringBuilderCache.release(sb));
        InterfaceC1107450eoe interfaceC1107450eoe = this.LIZ.q;
        if (interfaceC1107450eoe != null) {
            interfaceC1107450eoe.LIZIZ(0L, new ALambdaS138S0110000_25(this, z, 3));
        }
    }

    public final void LJI(Activity activity) {
        Iterator<WeakReference<Activity>> it = this.LJIIL.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            WeakReference<Activity> next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            if (Intrinsics.areEqual(activity, next.get())) {
                it.remove();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0eoV] */
    public MutliScenceManager(CoinPendantManager coinManager) {
        Intrinsics.checkNotNullParameter(coinManager, "coinManager");
        this.LIZ = coinManager;
        this.LIZIZ = "pendant";
        this.LJFF = -1L;
        this.LJIIIIZZ = 1;
        this.LJIIIZ = "";
        this.LJIIL = new LinkedList<>();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MutliScenceManager_<init>_handler");
        this.LJIILL = transmitHandler;
        this.LJIILLIIL = new InterfaceC1101920efj<C1025390cgI>() { // from class: X.0eoV
            @Override // X.InterfaceC1101920efj
            public final void onChange(C1025390cgI c1025390cgI) {
                C1107600eot c1107600eot;
                ArrayList<String> arrayListLJIIJJI;
                CoinTaskManager coinTaskManager;
                C1025390cgI value = c1025390cgI;
                Intrinsics.checkNotNullParameter(value, "value");
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("currentPageLiveDataObserver pageInfo: ");
                sb.append(value);
                campaignLogger.d("MutliScenceManager", StringBuilderCache.release(sb));
                if ((Intrinsics.areEqual(value.LIZ, "follow") || Intrinsics.areEqual(value.LIZ, "recommend")) && (c1107600eot = this.LIZ.LIZ.e) != null && (arrayListLJIIJJI = c1107600eot.LJIIJJI()) != null && arrayListLJIIJJI.contains("switch_tab") && (coinTaskManager = this.LIZ.LIZ.h) != null) {
                    coinTaskManager.LJFF("switch_tab");
                }
            }
        };
        this.LJIIZILJ = new AObjectS163S0100000_25(this, 31);
    }

    public final void LJIIIIZZ(int i) {
        CoinPendantView coinPendantView;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showBonus bonus:");
        sb.append(i);
        campaignLogger.i("MutliScenceManager", StringBuilderCache.release(sb));
        C04CS<InterfaceC1107500eoj> c04cs = this.LIZJ;
        InterfaceC1107500eoj interfaceC1107500eojLIZJ = null;
        if (c04cs != null) {
            interfaceC1107500eojLIZJ = c04cs.LIZJ();
        }
        if ((interfaceC1107500eojLIZJ instanceof CoinPendantView) && (coinPendantView = (CoinPendantView) interfaceC1107500eojLIZJ) != null && coinPendantView.getInterceptShowBonus()) {
            campaignLogger.i("MutliScenceManager", "showBonus but business interceptBonus,return");
            return;
        }
        InterfaceC1107450eoe interfaceC1107450eoe = this.LIZ.q;
        if (interfaceC1107450eoe != null) {
            interfaceC1107450eoe.LIZJ(0L, new ALambdaS149S0101000_1(i, this, 7));
        }
    }

    public final void LJIIJ(FragmentActivity fragmentActivity) {
        Context context;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryToAddView activity:");
        sb.append(fragmentActivity);
        campaignLogger.i("MutliScenceManager", StringBuilderCache.release(sb));
        C04CS<InterfaceC1107500eoj> c04cs = this.LIZJ;
        Context context2 = null;
        if (c04cs == null || c04cs.LIZJ() == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("current view is null ");
            ViewGroup viewGroup = this.LIZ.g;
            if (viewGroup != null) {
                context = viewGroup.getContext();
            } else {
                context = null;
            }
            if (context instanceof FragmentActivity) {
                context2 = context;
            }
            sb2.append(context2);
            campaignLogger.i("MutliScenceManager", StringBuilderCache.release(sb2));
            ALambdaS526S0200000_1 aLambdaS526S0200000_1 = new ALambdaS526S0200000_1(fragmentActivity, this, 62);
            if (fragmentActivity == null) {
                ThreadUtilsKt.runOnMainThread(new ALambdaS550S0200000_25((Function0) aLambdaS526S0200000_1, (Function0<Unit>) this, (MutliScenceManager) 76));
                return;
            }
            InterfaceC1107450eoe interfaceC1107450eoe = this.LIZ.q;
            if (interfaceC1107450eoe == null) {
                return;
            }
            interfaceC1107450eoe.LIZ(0L, new ALambdaS909S0100000_25(this, 251), new ALambdaS856S0100000_25(aLambdaS526S0200000_1, (Function0<Unit>) 409));
        }
    }

    public final void LIZ(FragmentActivity fragmentActivity) {
        String canonicalName;
        File file;
        File file2;
        File file3;
        C1107600eot c1107600eot;
        C0CZE c0czeLIZJ;
        C1107490eoi c1107490eoi;
        File file4;
        File file5;
        File file6;
        File file7;
        if (fragmentActivity instanceof AbsBulletContainerActivity) {
            CampaignLogger.INSTANCE.i("MutliScenceManager", "is bullet activity");
            return;
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("1checkLottieResourceAndInitView, activity: ");
        if (fragmentActivity != null) {
            canonicalName = fragmentActivity.getClass().getCanonicalName();
        } else {
            canonicalName = null;
        }
        sb.append(canonicalName);
        campaignLogger.i("MutliScenceManager", StringBuilderCache.release(sb));
        C1107490eoi c1107490eoi2 = this.LIZ.y;
        if (c1107490eoi2 != null) {
            file = c1107490eoi2.LIZ;
        } else {
            file = null;
        }
        if (file != null && c1107490eoi2 != null && c1107490eoi2.LIZIZ != null) {
            C1039703vE.LIZ.getClass();
            Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(C0UKK.class));
            if (obj == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("inject not found: ");
                sb2.append(Reflection.getOrCreateKotlinClass(C0UKK.class).getQualifiedName());
                campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb2));
            }
            if (!(obj instanceof C0UKK)) {
                obj = null;
            }
            InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
            if (interfaceC1103330ei0 != null && (c1107600eot = (C1107600eot) interfaceC1103330ei0.getValue()) != null && (c0czeLIZJ = c1107600eot.LIZJ()) != null && c0czeLIZJ.LIZ() && ((c1107490eoi = this.LIZ.z) == null || c1107490eoi.LIZ == null || c1107490eoi == null || c1107490eoi.LIZIZ == null)) {
                campaignLogger.e("MutliScenceManager", "has no edge lottie resource");
                CoinPendantManager coinPendantManager = this.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("edge lottie resource is invalid. json=");
                C1107490eoi c1107490eoi3 = this.LIZ.y;
                if (c1107490eoi3 != null) {
                    file4 = c1107490eoi3.LIZ;
                } else {
                    file4 = null;
                }
                sb3.append(file4);
                sb3.append(", asset=");
                C1107490eoi c1107490eoi4 = this.LIZ.y;
                if (c1107490eoi4 != null) {
                    file5 = c1107490eoi4.LIZIZ;
                } else {
                    file5 = null;
                }
                sb3.append(file5);
                sb3.append(" edge json = ");
                C1107490eoi c1107490eoi5 = this.LIZ.z;
                if (c1107490eoi5 != null) {
                    file6 = c1107490eoi5.LIZ;
                } else {
                    file6 = null;
                }
                sb3.append(file6);
                sb3.append(" edge asset = ");
                C1107490eoi c1107490eoi6 = this.LIZ.z;
                if (c1107490eoi6 != null) {
                    file7 = c1107490eoi6.LIZIZ;
                } else {
                    file7 = null;
                }
                sb3.append(file7);
                coinPendantManager.LJIILJJIL(new Exception(StringBuilderCache.release(sb3)));
                String type = this.LIZIZ;
                Intrinsics.checkNotNullParameter(type, "type");
                C1107640eox.LIZ(null, type, "edge_resource_load_failed");
                C1107390eoY.LIZ("ensure_lottie_resource", "ensure_edge_error");
                return;
            }
            CoinPendantManager coinPendantManager2 = this.LIZ;
            C1107600eot c1107600eot2 = coinPendantManager2.e;
            if (c1107600eot2 == null) {
                coinPendantManager2.LJIILJJIL(new Exception("Lottie frameInfo not found: config is null"));
                String type2 = this.LIZIZ;
                Intrinsics.checkNotNullParameter(type2, "type");
                C1107640eox.LIZ(null, type2, "lottie_config_null");
                return;
            }
            C1107390eoY.LIZ("ensure_lottie_resource", "success");
            LJIIJ(fragmentActivity);
            campaignLogger.d("MutliScenceManager", "CoinCountdownComponent startObserve");
            CoinCountdownComponent coinCountdownComponent = this.LIZLLL;
            if ((coinCountdownComponent instanceof CoinCountdownComponent) && coinCountdownComponent != null) {
                C1103140ehh c1103140ehh = coinCountdownComponent.i;
                if (c1103140ehh != null) {
                    c1103140ehh.LIZIZ();
                }
                C1103140ehh c1103140ehh2 = coinCountdownComponent.j;
                if (c1103140ehh2 != null) {
                    c1103140ehh2.LIZIZ();
                }
                LivePreviewRule livePreviewRule = coinCountdownComponent.u;
                if (livePreviewRule != null) {
                    livePreviewRule.LIZ(coinCountdownComponent.f13762t);
                }
                VideoTimeRule videoTimeRule = coinCountdownComponent.w;
                if (videoTimeRule != null) {
                    videoTimeRule.LIZ(coinCountdownComponent.v);
                }
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("activity: ");
            sb4.append(fragmentActivity);
            sb4.append(" , refreshLottie");
            campaignLogger.d("MutliScenceManager", StringBuilderCache.release(sb4));
            this.LIZ.LJIJ(c1107600eot2, false);
            LJIIIZ(true, null);
            return;
        }
        campaignLogger.e("MutliScenceManager", "has no lottie resource");
        CoinPendantManager coinPendantManager3 = this.LIZ;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("Lottie resource is invalid. json=");
        C1107490eoi c1107490eoi7 = this.LIZ.y;
        if (c1107490eoi7 != null) {
            file2 = c1107490eoi7.LIZ;
        } else {
            file2 = null;
        }
        sb5.append(file2);
        sb5.append(", asset=");
        C1107490eoi c1107490eoi8 = this.LIZ.y;
        if (c1107490eoi8 != null) {
            file3 = c1107490eoi8.LIZIZ;
        } else {
            file3 = null;
        }
        sb5.append(file3);
        coinPendantManager3.LJIILJJIL(new Exception(StringBuilderCache.release(sb5)));
        String type3 = this.LIZIZ;
        Intrinsics.checkNotNullParameter(type3, "type");
        C1107640eox.LIZ(null, type3, "expand_resource_load_failed");
        C1107390eoY.LIZ("ensure_lottie_resource", "ensure_expand_error");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [X.0enR, X.0eob] */
    public final synchronized void LIZLLL(C1107600eot c1107600eot) {
        final boolean z;
        C1107680ep1 c1107680ep1LIZIZ;
        if (this.LIZ.s) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            campaignLogger.i("MutliScenceManager", "has initialized");
            if (c1107600eot != null) {
                campaignLogger.i("MutliScenceManager", "has initialized onCoinConfigChange");
                CoinCountdownComponent coinCountdownComponent = this.LIZLLL;
                if ((coinCountdownComponent instanceof CoinCountdownComponent) && coinCountdownComponent != null) {
                    coinCountdownComponent.LJIL();
                }
            }
            return;
        }
        this.LIZJ = new C04CS<>(AFLambdaS353S0000000_1.get$arr$(464));
        C1107600eot c1107600eot2 = this.LIZ.e;
        if (c1107600eot2 != null && (c1107680ep1LIZIZ = c1107600eot2.LIZIZ()) != null && c1107680ep1LIZIZ.LIZ() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (this.LJIILIIL == null) {
            ?? r4 = new InterfaceC1106700enR() { // from class: X.0eob
                @Override // X.InterfaceC1106700enR
                public final void LIZLLL(Activity activity) {
                    C04CS<InterfaceC1107500eoj> c04cs;
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    if (activity instanceof FragmentActivity) {
                        FragmentActivity fragmentActivity = (FragmentActivity) activity;
                        this.LIZ.getClass();
                        if (MutliScenceManager.LIZIZ(fragmentActivity) && (c04cs = this.LIZ.LIZJ) != null) {
                            c04cs.LJFF(fragmentActivity);
                        }
                    }
                }

                @Override // X.InterfaceC1106700enR
                public final void onPause(Activity activity) {
                    C04CS<InterfaceC1107500eoj> c04cs;
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    if (activity instanceof FragmentActivity) {
                        FragmentActivity fragmentActivity = (FragmentActivity) activity;
                        this.LIZ.getClass();
                        if (MutliScenceManager.LIZIZ(fragmentActivity)) {
                            if (z) {
                                if (this.LIZ.LJIIL.size() <= 1 && (c04cs = this.LIZ.LIZJ) != null) {
                                    c04cs.LJI(fragmentActivity);
                                }
                                this.LIZ.LJI(activity);
                                return;
                            }
                            C04CS<InterfaceC1107500eoj> c04cs2 = this.LIZ.LIZJ;
                            if (c04cs2 == null) {
                                return;
                            }
                            c04cs2.LJI(fragmentActivity);
                        }
                    }
                }

                @Override // X.InterfaceC1106700enR
                public final void LIZ(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    if (activity instanceof FragmentActivity) {
                        this.LIZ.getClass();
                        if (MutliScenceManager.LIZIZ((FragmentActivity) activity)) {
                            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onActivityCreated:");
                            sb.append(activity.getClass().getSimpleName());
                            campaignLogger2.i("MutliScenceManager", StringBuilderCache.release(sb));
                            C04CS<InterfaceC1107500eoj> c04cs = this.LIZ.LIZJ;
                            if (c04cs != null) {
                                c04cs.LIZIZ((FragmentActivity) activity);
                            }
                            this.LIZ.LIZ((FragmentActivity) activity);
                        }
                    }
                }

                @Override // X.InterfaceC1106700enR
                public final void onResume(Activity activity) {
                    C04CS<InterfaceC1107500eoj> c04cs;
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onResume:");
                    sb.append(activity.getClass().getSimpleName());
                    campaignLogger2.i("MutliScenceManager", StringBuilderCache.release(sb));
                    if (activity instanceof FragmentActivity) {
                        FragmentActivity fragmentActivity = (FragmentActivity) activity;
                        this.LIZ.getClass();
                        if (MutliScenceManager.LIZIZ(fragmentActivity)) {
                            if (z) {
                                this.LIZ.LJI(activity);
                                this.LIZ.LJIIL.add(new WeakReference<>(activity));
                                if (this.LIZ.LJIIL.size() <= 1 && (c04cs = this.LIZ.LIZJ) != null) {
                                    c04cs.LJII(fragmentActivity);
                                }
                            } else {
                                C04CS<InterfaceC1107500eoj> c04cs2 = this.LIZ.LIZJ;
                                if (c04cs2 != null) {
                                    c04cs2.LJII(fragmentActivity);
                                }
                            }
                        }
                    }
                    final MutliScenceManager mutliScenceManager = this.LIZ;
                    mutliScenceManager.LJIILL.postDelayed(new Runnable() { // from class: X.0eoa
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            CoinChecker coinChecker = mutliScenceManager.LIZ.o;
                            if (coinChecker != null) {
                                coinChecker.LIZLLL();
                            }
                        }
                    }, 500L);
                }
            };
            this.LJIILIIL = r4;
            C1039703vE.LIZ.getClass();
            Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1106670enO.class));
            if (obj == null) {
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("inject not found: ");
                sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1106670enO.class).getQualifiedName());
                campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb));
            }
            if (!(obj instanceof InterfaceC1106670enO)) {
                obj = null;
            }
            InterfaceC1106670enO interfaceC1106670enO = (InterfaceC1106670enO) obj;
            if (interfaceC1106670enO != 0) {
                interfaceC1106670enO.LIZ(this.LIZ.a, r4, r4);
            }
        }
        C04CS<InterfaceC1107500eoj> c04cs = this.LIZJ;
        if (c04cs != null) {
            c04cs.LJ = new ALambdaS909S0100000_25(this, 249);
        }
        CoinPendantManager coinPendantManager = this.LIZ;
        C1039703vE.LIZ.getClass();
        Object obj2 = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class));
        if (obj2 == null) {
            CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("inject not found: ");
            sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class).getQualifiedName());
            campaignLogger3.e("CampaignServiceManager", StringBuilderCache.release(sb2));
        }
        if (!(obj2 instanceof InterfaceC1107450eoe)) {
            obj2 = null;
        }
        coinPendantManager.q = (InterfaceC1107450eoe) obj2;
        CoinPendantManager coinPendantManager2 = this.LIZ;
        CoinPendantManager coinPendantManager3 = this.LIZ;
        coinPendantManager2.o = new CoinChecker(coinPendantManager3.a, coinPendantManager3, CoinEntryType.PENDANT, this.LIZIZ);
        CoinChecker coinChecker = this.LIZ.o;
        if (coinChecker != null) {
            coinChecker.LJIILL(c1107600eot);
        }
        LJIIJ(null);
        LIZJ();
        this.LIZ.s = true;
        if (CoinHideManager.LIZ) {
            CoinChecker coinChecker2 = this.LIZ.o;
            if (coinChecker2 != null) {
                coinChecker2.LJIILIIL(false, false, false, AFLambdaS323S0000000_25.get$arr$(551));
            }
            CoinTaskManager coinTaskManager = this.LIZ.h;
            if (coinTaskManager != null) {
                CoinTaskManager.LIZIZ(coinTaskManager, false, new ALambdaS909S0100000_25(this, 250), 15);
            }
        }
        EventBusWrapper.post(new Object() { // from class: X.0eoh
        });
        CampaignLogger.INSTANCE.i("MutliScenceManager", "CoinManager initialized");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(final com.ss.android.ugc.campaign.coin.pendant.CoinPendantView r10) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.campaign.coin.newpendant.MutliScenceManager.LJII(com.ss.android.ugc.campaign.coin.pendant.CoinPendantView):void");
    }

    public final void LJIIIZ(boolean z, InterfaceC1107500eoj interfaceC1107500eoj) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("syncStateToView: needResumeCountDown:");
        sb.append(z);
        sb.append(" isShowTimer=");
        sb.append(false);
        sb.append(", timerText: ");
        sb.append((String) null);
        sb.append(", side: ");
        sb.append(this.LJIIIIZZ);
        campaignLogger.i("MutliScenceManager", StringBuilderCache.release(sb));
        ThreadUtilsKt.runOnMainThread(new ALambdaS72S0210000_1(this, z, interfaceC1107500eoj, 1));
    }
}
