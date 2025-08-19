package com.ss.android.ugc.campaign.coin.pendant;

import X.AbstractC1107270eoM;
import X.C04CE;
import X.C04CP;
import X.C04CR;
import X.C04CS;
import X.C0UKK;
import X.C0UUG;
import X.C1025390cgI;
import X.C1037303uq;
import X.C1039703vE;
import X.C1104270ejW;
import X.C1107300eoP;
import X.C1107380eoX;
import X.C1107490eoi;
import X.C1107520eol;
import X.C1107550eoo;
import X.C1107600eot;
import X.C1107610eou;
import X.C1107670ep0;
import X.C1107680ep1;
import X.C1107720ep5;
import X.C1109620es9;
import X.C1212510hY6;
import X.C2315281FdD;
import X.C793650Uy0;
import X.C975103ko;
import X.InterfaceC1033303uC;
import X.InterfaceC1039403vB;
import X.InterfaceC1102640egt;
import X.InterfaceC1103330ei0;
import X.InterfaceC1106530enA;
import X.InterfaceC1106670enO;
import X.InterfaceC1106900enl;
import X.InterfaceC1107040enz;
import X.InterfaceC1107450eoe;
import X.InterfaceC1107500eoj;
import X.InterfaceC1107590eos;
import Y.AObjectS33S0000000_25;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.text.InputFilter;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.ui.PendantAvoidService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.ml.api.SmartOHRService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.specact.pendant.IGlobalAcViewModel;
import com.ss.android.ugc.aweme.specact.pendant.manager.GlobalAcViewModelImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.campaign.api.coin.CoinEntryType;
import com.ss.android.ugc.campaign.api.coin.ICoinService;
import com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.coin.alienation.common_pendant.CommonPendantUIBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.core.business.BusinessStateManager;
import com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.CrowdFirstCycleExperienceOwner;
import com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.CrowdIncentiveLotteryBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.service.CrowdIncentiveService;
import com.ss.android.ugc.campaign.coin.bubble.CoinBubbleManager;
import com.ss.android.ugc.campaign.coin.manager.BaseCoinManager;
import com.ss.android.ugc.campaign.coin.manager.CoinChecker;
import com.ss.android.ugc.campaign.coin.manager.CoinGlobalManager;
import com.ss.android.ugc.campaign.coin.newpendant.MutliScenceManager;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantClientAiHelper;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantManager;
import com.ss.android.ugc.campaign.coin.settings.CoinPendantOhrPredictExperiment;
import com.ss.android.ugc.campaign.coin.task.CoinTaskManager;
import com.ss.android.ugc.campaign.coin.util.DailyFrequencyUtils;
import com.ss.android.ugc.campaign.float_pendant.FloatViewLayout;
import com.ss.android.ugc.campaign.host.CoinServiceImpl;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS601S0200000_25;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.ALambdaS938S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringsJVMKt;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public final class CoinPendantManager extends BaseCoinManager implements InterfaceC1106900enl {
    public C1107300eoP I;

    /* renamed from: J, reason: collision with root package name */
    public Function0<? extends InterfaceC1107500eoj> f13764J;
    public boolean K;
    public C1107550eoo L;
    public WeakReference<View> M;
    public final MutliScenceManager N;

    /* renamed from: O, reason: collision with root package name */
    public final C1107520eol f13765O;
    public volatile boolean P;
    public final String Q;
    public final String R;
    public final String S;
    public C1107670ep0 T;
    public C04CP U;
    public long V;
    public boolean W;

    /* renamed from: X, reason: collision with root package name */
    public final AObjectS33S0000000_25 f13766X;

    /* renamed from: Y, reason: collision with root package name */
    public final CoinPendantClientAiHelper f13767Y;
    public volatile boolean Z;

    @Override // com.ss.android.ugc.campaign.coin.manager.BaseCoinManager
    public final void LJIIIIZZ() {
    }

    @Override // com.ss.android.ugc.campaign.coin.manager.BaseCoinManager, X.AbstractC1106960enr, X.AbstractC1106950enq, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1107320eoR
    public final CoinEntryType getEntryType() {
        return CoinEntryType.PENDANT;
    }

    @Override // com.ss.android.ugc.campaign.coin.manager.BaseCoinManager, X.InterfaceC1107320eoR
    public final void hideFromCrowIncentive() {
        CampaignLogger.INSTANCE.i("CoinPendantManager", "hideFromCrowIncentive");
        this.x = true;
        LJJIII();
    }

    public final List<InterfaceC1107500eoj> LJJI() {
        HashMap<C04CR, InterfaceC1107500eoj> map;
        Collection<InterfaceC1107500eoj> collectionValues;
        MutliScenceManager mutliScenceManager = this.N;
        if (mutliScenceManager != null) {
            ArrayList arrayList = new ArrayList();
            C04CS<InterfaceC1107500eoj> c04cs = mutliScenceManager.LIZJ;
            if (c04cs != null && (map = c04cs.LIZIZ) != null && (collectionValues = map.values()) != null) {
                arrayList.addAll(collectionValues);
            }
            return arrayList;
        }
        return null;
    }

    @Override // X.InterfaceC1107320eoR
    public final void avoid() {
        Object obj;
        Function0<? extends InterfaceC1107500eoj> function0 = this.f13764J;
        if (function0 != null && (obj = (InterfaceC1107500eoj) function0.invoke()) != null && ((View) obj).getVisibility() == 0) {
            CrashlyticsWrapper.log("CoinManager", "should avoid coin pendant");
            LJJIII();
        }
    }

    public final void LJJIII() {
        Function0<? extends InterfaceC1107500eoj> function0;
        InterfaceC1107500eoj interfaceC1107500eojInvoke;
        InterfaceC1107500eoj interfaceC1107500eojInvoke2;
        InterfaceC1107450eoe interfaceC1107450eoe = this.q;
        if (interfaceC1107450eoe != null) {
            interfaceC1107450eoe.LIZJ(0L, new ALambdaS856S0100000_25(this, 411));
        }
        Function0<? extends InterfaceC1107500eoj> function02 = this.f13764J;
        if ((function02 == null || (interfaceC1107500eojInvoke2 = function02.invoke()) == null || interfaceC1107500eojInvoke2.getViewStateChangeListener() == null) && (function0 = this.f13764J) != null && (interfaceC1107500eojInvoke = function0.invoke()) != null) {
            interfaceC1107500eojInvoke.setViewStateChangeListener(this.I);
        }
    }

    public final void LJJIIZI() {
        InterfaceC1107500eoj interfaceC1107500eojInvoke;
        InterfaceC1107500eoj interfaceC1107500eojInvoke2;
        TextView timerMask;
        CampaignLogger.INSTANCE.d("CoinPendantManager", "recoverWaitTimerMask");
        InputFilter[] inputFilterArr = new InputFilter[0];
        Function0<? extends InterfaceC1107500eoj> function0 = this.f13764J;
        if (function0 != null && (interfaceC1107500eojInvoke2 = function0.invoke()) != null && (timerMask = interfaceC1107500eojInvoke2.getTimerMask()) != null) {
            timerMask.setFilters(inputFilterArr);
        }
        Function0<? extends InterfaceC1107500eoj> function02 = this.f13764J;
        if (function02 != null && (interfaceC1107500eojInvoke = function02.invoke()) != null) {
            interfaceC1107500eojInvoke.LJIIIZ();
        }
    }

    public static CoinPendantConf LJJII() {
        BusinessStateManager businessStateManager;
        InterfaceC1033303uC interfaceC1033303uC;
        CommonPendantUIBusinessOwner commonPendantUIBusinessOwner;
        CoinPendantConf coinPendantConf;
        CommonPendantUIBusinessOwner commonPendantUIBusinessOwner2;
        CrowdFirstCycleExperienceOwner crowdFirstCycleExperienceOwner;
        CrowdIncentiveLotteryBusinessOwner crowdIncentiveLotteryBusinessOwner;
        C04CE c04ce = C04CE.LIZIZ;
        Object objFindOwnerByPriority = c04ce.findOwnerByPriority(9990000);
        if (!(objFindOwnerByPriority instanceof CrowdIncentiveLotteryBusinessOwner) || (crowdIncentiveLotteryBusinessOwner = (CrowdIncentiveLotteryBusinessOwner) objFindOwnerByPriority) == null || (coinPendantConf = crowdIncentiveLotteryBusinessOwner.LIZ) == null) {
            Object objFindOwnerByPriority2 = c04ce.findOwnerByPriority(9970000);
            if (!(objFindOwnerByPriority2 instanceof CrowdFirstCycleExperienceOwner) || (crowdFirstCycleExperienceOwner = (CrowdFirstCycleExperienceOwner) objFindOwnerByPriority2) == null || (coinPendantConf = crowdFirstCycleExperienceOwner.LIZ) == null) {
                Object objFindOwnerByPriority3 = c04ce.findOwnerByPriority(1300000);
                if (!(objFindOwnerByPriority3 instanceof CommonPendantUIBusinessOwner) || (commonPendantUIBusinessOwner2 = (CommonPendantUIBusinessOwner) objFindOwnerByPriority3) == null || (coinPendantConf = commonPendantUIBusinessOwner2.LIZ) == null) {
                    Object objFindOwnerByPriority4 = c04ce.findOwnerByPriority(180000);
                    if (!(objFindOwnerByPriority4 instanceof CommonPendantUIBusinessOwner) || (commonPendantUIBusinessOwner = (CommonPendantUIBusinessOwner) objFindOwnerByPriority4) == null || (coinPendantConf = commonPendantUIBusinessOwner.LIZ) == null) {
                        IAlienationStateManager iAlienationStateManagerLIZ = BusinessStateManager.LIZ();
                        if (!(iAlienationStateManagerLIZ instanceof BusinessStateManager) || (businessStateManager = (BusinessStateManager) iAlienationStateManagerLIZ) == null || (interfaceC1033303uC = businessStateManager.LIZLLL.f) == null) {
                            return null;
                        }
                        return interfaceC1033303uC.LJFF();
                    }
                }
            }
        }
        return coinPendantConf;
    }

    @Override // com.ss.android.ugc.campaign.coin.manager.BaseCoinManager
    public final String LJII() {
        C1025390cgI c1025390cgI;
        String str;
        if (this.N != null) {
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
            InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
            if (interfaceC1103330ei0 != null && (c1025390cgI = (C1025390cgI) interfaceC1103330ei0.getValue()) != null && (str = c1025390cgI.LIZ) != null) {
                return str;
            }
        }
        return "";
    }

    @Override // com.ss.android.ugc.campaign.coin.manager.BaseCoinManager, X.AbstractC1106960enr, X.AbstractC1106950enq
    public final void onDestroy() {
        super.onDestroy();
        UnloginStateManager unloginStateManager = this.B;
        if (unloginStateManager != null) {
            unloginStateManager.LJFF = null;
        }
        this.K = false;
        C1107300eoP c1107300eoP = this.I;
        if (c1107300eoP != null) {
            c1107300eoP.LIZJ();
        }
        MutliScenceManager mutliScenceManager = this.N;
        if (mutliScenceManager != null) {
            mutliScenceManager.LJ();
        }
        this.f = null;
        this.f13764J = null;
        EventCenter.unregisterJsEventSubscriber("coin_pendant_click_event", this.f13765O);
        ICoinService iCoinServiceLJIIIZ = CoinServiceImpl.LJIIIZ();
        if (iCoinServiceLJIIIZ != null) {
            iCoinServiceLJIIIZ.LJII(null);
        }
        AObjectS33S0000000_25 aObjectS33S0000000_25 = this.f13766X;
        if (aObjectS33S0000000_25 != null) {
            PendantAvoidService pendantAvoidService = PendantAvoidService.LIZJ;
            pendantAvoidService.getClass();
            if (CollectionsKt___CollectionsKt.contains(pendantAvoidService.LIZ, aObjectS33S0000000_25)) {
                TypeIntrinsics.asMutableCollection(pendantAvoidService.LIZ).remove(aObjectS33S0000000_25);
            }
            if (CollectionsKt___CollectionsKt.contains(pendantAvoidService.LIZIZ, aObjectS33S0000000_25)) {
                TypeIntrinsics.asMutableCollection(pendantAvoidService.LIZIZ).remove(aObjectS33S0000000_25);
            }
        }
        CoinPendantClientAiHelper coinPendantClientAiHelper = this.f13767Y;
        if (coinPendantClientAiHelper != null && coinPendantClientAiHelper.LIZJ) {
            coinPendantClientAiHelper.LIZJ().LJIIIIZZ((C1109620es9) coinPendantClientAiHelper.LJFF.getValue());
            CampaignLogger.INSTANCE.i("PendantClientAiHelper", "unregisterOHRServiceObserver is called");
        }
    }

    @Override // com.ss.android.ugc.campaign.coin.manager.BaseCoinManager
    public final void LJIIJ() {
        UnloginStateManager unloginStateManager;
        C1107670ep0 c1107670ep0;
        MutliScenceManager mutliScenceManager = this.N;
        if (mutliScenceManager != null) {
            mutliScenceManager.LIZLLL(this.e);
        }
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1039403vB.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1039403vB.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        String strLIZJ = null;
        if (!(obj instanceof InterfaceC1039403vB)) {
            obj = null;
        }
        InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
        if (interfaceC1103330ei0 != null && (c1107670ep0 = (C1107670ep0) interfaceC1103330ei0.getValue()) != null && LoaderUtil.INSTANCE.isNotNullOrEmpty(c1107670ep0.LIZJ())) {
            this.T = c1107670ep0;
            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("unLoginConf: ");
            sb2.append(this.T);
            campaignLogger2.d("CoinPendantManager", StringBuilderCache.release(sb2));
        }
        LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
        C1107670ep0 c1107670ep02 = this.T;
        if (c1107670ep02 != null) {
            strLIZJ = c1107670ep02.LIZJ();
        }
        if (loaderUtil.isNotNullOrEmpty(strLIZJ) && (unloginStateManager = this.B) != null) {
            unloginStateManager.LIZIZ = true;
        }
        UnloginStateManager unloginStateManager2 = this.B;
        if (unloginStateManager2 != null) {
            unloginStateManager2.LJFF = new ALambdaS856S0100000_25(this, 412);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x0181  */
    @Override // com.ss.android.ugc.campaign.coin.manager.BaseCoinManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ() {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.campaign.coin.pendant.CoinPendantManager.LJIIZILJ():void");
    }

    public final void LJJIJ() {
        String userId;
        InterfaceC1107500eoj interfaceC1107500eojInvoke;
        InterfaceC1107450eoe interfaceC1107450eoe = this.q;
        if (interfaceC1107450eoe != null) {
            interfaceC1107450eoe.LIZJ(0L, new ALambdaS832S0100000_1(this, 542));
        }
        if (!this.K) {
            this.K = true;
            try {
                EventCenter.registerJsEventSubscriber("coin_pendant_click_event", this.f13765O);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.pen1.coi10", "scoi", "java/lang/Throwable", ProfileManager.VERSION);
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("registerJsEventSubscriber ");
                sb.append(th);
                campaignLogger.i("CoinPendantManager", StringBuilderCache.release(sb));
            }
        }
        final C1107300eoP c1107300eoP = this.I;
        if (c1107300eoP != null) {
            ALambdaS909S0100000_25 aLambdaS909S0100000_25 = new ALambdaS909S0100000_25(this, 252);
            if (c1107300eoP.LJ.getAndSet(true)) {
                CampaignLogger.INSTANCE.i("CoinPendantStateManager", "has init");
            } else {
                c1107300eoP.LIZLLL = aLambdaS909S0100000_25;
                final Activity mainActivity = ActivityStack.getMainActivity();
                if (mainActivity != null && (mainActivity instanceof FragmentActivity)) {
                    TimonTransmit.android_app_Activity_runOnUiThread(mainActivity, new Runnable() { // from class: X.0emO
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Lifecycle lifecycle = ((ComponentActivity) mainActivity).getLifecycle();
                            final C1107300eoP c1107300eoP2 = c1107300eoP;
                            lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0emP
                                @Override // androidx.lifecycle.LifecycleEventObserver
                                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                                    if (event == Lifecycle.Event.ON_DESTROY) {
                                        onDestroy();
                                    }
                                }

                                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                                public final void onDestroy() {
                                    c1107300eoP2.LIZJ();
                                }
                            });
                            C1039703vE.LIZ.getClass();
                            Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class));
                            if (obj == null) {
                                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("inject not found: ");
                                sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class).getQualifiedName());
                                campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb2));
                            }
                            if (!(obj instanceof InterfaceC1107040enz)) {
                                obj = null;
                            }
                            InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
                            if (interfaceC1103330ei0 != null) {
                                interfaceC1103330ei0.LJIIL((LifecycleOwner) mainActivity, c1107300eoP.LJII);
                            }
                        }
                    });
                }
                EventCenter.registerJsEventSubscriber("coin_pendant_click_event", c1107300eoP.LJIIIIZZ);
            }
        }
        Function0<? extends InterfaceC1107500eoj> function0 = this.f13764J;
        if (function0 != null && (interfaceC1107500eojInvoke = function0.invoke()) != null) {
            interfaceC1107500eojInvoke.setViewStateChangeListener(this.I);
        }
        C1107300eoP c1107300eoP2 = this.I;
        if (c1107300eoP2 != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Keva keva = c1107300eoP2.LIZJ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("last_click_time");
            C1039703vE.LIZ.getClass();
            ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
            Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
            if (obj == null) {
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("inject not found: ");
                sb3.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
                campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb3));
            }
            String userId2 = null;
            if (!(obj instanceof InterfaceC1106530enA)) {
                obj = null;
            }
            InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj;
            if (interfaceC1106530enA != null) {
                userId = interfaceC1106530enA.getUserId();
            } else {
                userId = null;
            }
            sb2.append(userId);
            if (!keva.contains(StringBuilderCache.release(sb2)) && !c1107300eoP2.LIZJ.contains("last_click_time")) {
                Keva keva2 = c1107300eoP2.LIZJ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("last_click_time");
                Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
                if (obj2 == null) {
                    CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("inject not found: ");
                    sb5.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
                    campaignLogger3.e("CampaignServiceManager", StringBuilderCache.release(sb5));
                }
                if (!(obj2 instanceof InterfaceC1106530enA)) {
                    obj2 = null;
                }
                InterfaceC1106530enA interfaceC1106530enA2 = (InterfaceC1106530enA) obj2;
                if (interfaceC1106530enA2 != null) {
                    userId2 = interfaceC1106530enA2.getUserId();
                }
                sb4.append(userId2);
                keva2.storeLong(StringBuilderCache.release(sb4), jCurrentTimeMillis);
            }
        }
    }

    @Override // com.ss.android.ugc.campaign.coin.manager.BaseCoinManager, X.InterfaceC1107320eoR
    public final boolean isCoinUsable() {
        boolean z;
        boolean z2;
        IGlobalAcViewModel iGlobalAcViewModelLJIIJJI;
        C1107670ep0 c1107670ep0;
        String strLJIIJJI;
        UnloginStateManager unloginStateManager = this.B;
        Boolean boolValueOf = null;
        if (unloginStateManager != null && !C1037303uq.LIZ()) {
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
            if (!(obj instanceof InterfaceC1039403vB)) {
                obj = null;
            }
            InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
            if (interfaceC1103330ei0 != null) {
                c1107670ep0 = (C1107670ep0) interfaceC1103330ei0.getValue();
            } else {
                c1107670ep0 = null;
            }
            CoinChecker coinChecker = unloginStateManager.LIZ.o;
            if (coinChecker != null && coinChecker.LJFF(c1107670ep0)) {
                LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
                if (c1107670ep0 != null) {
                    strLJIIJJI = c1107670ep0.LJIIJJI();
                } else {
                    strLJIIJJI = null;
                }
                if (!loaderUtil.isNotNullOrEmpty(strLJIIJJI)) {
                }
                return false;
            }
            Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(C0UKK.class));
            if (obj2 == null) {
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("inject not found: ");
                sb2.append(Reflection.getOrCreateKotlinClass(C0UKK.class).getQualifiedName());
                campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb2));
            }
            if (!(obj2 instanceof C0UKK)) {
                obj2 = null;
            }
            InterfaceC1103330ei0 interfaceC1103330ei02 = (InterfaceC1103330ei0) obj2;
            if (interfaceC1103330ei02 == null || interfaceC1103330ei02.getValue() == null) {
                return false;
            }
        }
        Function0<? extends InterfaceC1107500eoj> function0 = this.f13764J;
        if (function0 != null && function0.invoke() != null) {
            z = true;
        } else {
            z = false;
        }
        boolean zInServerTime = inServerTime();
        CoinChecker coinChecker2 = this.o;
        if (coinChecker2 != null) {
            if (coinChecker2.b == CoinEntryType.PENDANT && (iGlobalAcViewModelLJIIJJI = GlobalAcViewModelImpl.LJIIJJI()) != null && iGlobalAcViewModelLJIIJJI.LIZ()) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolValueOf = Boolean.valueOf(z2);
        }
        CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("isCoinPendantViewValid ");
        sb3.append(z);
        sb3.append(" isInServerTime ");
        sb3.append(zInServerTime);
        sb3.append(" oldPendantShow ");
        sb3.append(boolValueOf);
        campaignLogger3.i("CoinPendantManager", StringBuilderCache.release(sb3));
        if (z && zInServerTime && Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.campaign.coin.manager.BaseCoinManager, X.InterfaceC1107250eoK
    public final void onFinish() {
        C1107670ep0 c1107670ep0;
        int iLIZ;
        Boolean boolValueOf;
        String strLJIIIIZZ;
        String strLJIIIZ;
        String strLJII;
        String strLJFF;
        String strLIZJ;
        String strLJFF2;
        String strLIZJ2;
        String strLJIIIIZZ2;
        String strLJIIIZ2;
        String strLJII2;
        UnloginStateManager unloginStateManager = this.B;
        if (unloginStateManager != null && !C1037303uq.LIZ()) {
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
            if (interfaceC1103330ei0 != null) {
                c1107670ep0 = (C1107670ep0) interfaceC1103330ei0.getValue();
            } else {
                c1107670ep0 = null;
            }
            if (c1107670ep0 != null) {
                iLIZ = c1107670ep0.LIZ();
            } else {
                iLIZ = 3;
            }
            CoinChecker coinChecker = unloginStateManager.LIZ.o;
            if (coinChecker != null) {
                boolValueOf = Boolean.valueOf(coinChecker.LJFF(c1107670ep0));
            } else {
                boolValueOf = null;
            }
            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onFinish, can start coin task ");
            sb2.append(boolValueOf);
            sb2.append(" has shown ");
            sb2.append(unloginStateManager.LIZJ);
            campaignLogger2.i("CoinPendantManagerWithUnloginState", StringBuilderCache.release(sb2));
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && !unloginStateManager.LIZJ) {
                CoinChecker coinChecker2 = unloginStateManager.LIZ.o;
                if (coinChecker2 != null && coinChecker2.LJIIJJI()) {
                    InterfaceC1107450eoe interfaceC1107450eoe = unloginStateManager.LIZ.q;
                    if (interfaceC1107450eoe != null) {
                        interfaceC1107450eoe.LIZJ(0L, new ALambdaS856S0100000_25(unloginStateManager, 424));
                    }
                    CoinPendantManager coinPendantManager = unloginStateManager.LIZ;
                    if (c1107670ep0 != null) {
                        strLJIIIIZZ2 = c1107670ep0.LJIIIIZZ();
                        strLJIIIZ2 = c1107670ep0.LJIIIZ();
                        strLJII2 = c1107670ep0.LJII();
                    } else {
                        strLJIIIIZZ2 = null;
                        strLJIIIZ2 = null;
                        strLJII2 = null;
                    }
                    coinPendantManager.LJIJJ(new C1107550eoo(strLJIIIIZZ2, strLJIIIZ2, strLJII2, "coin://show_login_from_coin_bubble_internal", iLIZ, false, ""), 5, null);
                    unloginStateManager.LIZJ = true;
                }
                if (unloginStateManager.LIZ.o != null && CoinChecker.LJ(c1107670ep0)) {
                    if (unloginStateManager.LIZ.o != null) {
                        DailyFrequencyUtils.LIZIZ(DailyFrequencyUtils.LIZ("finish_coin_task_times_when_unlogin"), "finish_coin_task_times_when_unlogin");
                    }
                    campaignLogger2.d("CoinPendantManagerWithUnloginState", "checkCanFinishCoinTaskWhenUnLogin");
                    CoinTaskManager coinTaskManager = unloginStateManager.LIZ.h;
                    if (coinTaskManager != null) {
                        coinTaskManager.LJ();
                    }
                    long j = iLIZ * 1000;
                    if (c1107670ep0 != null) {
                        strLJFF2 = c1107670ep0.LJFF();
                        strLIZJ2 = c1107670ep0.LIZJ();
                    } else {
                        strLJFF2 = null;
                        strLIZJ2 = null;
                    }
                    unloginStateManager.LIZIZ(j, strLJFF2, strLIZJ2);
                    return;
                }
                return;
            }
            if (unloginStateManager.LIZ.o != null && CoinChecker.LJ(c1107670ep0)) {
                if (unloginStateManager.LIZ.o != null) {
                    DailyFrequencyUtils.LIZIZ(DailyFrequencyUtils.LIZ("finish_coin_task_times_when_unlogin"), "finish_coin_task_times_when_unlogin");
                }
                campaignLogger2.d("CoinPendantManagerWithUnloginState", "checkCanFinishCoinTaskWhenUnLogin");
                CoinPendantManager coinPendantManager2 = unloginStateManager.LIZ;
                if (c1107670ep0 != null) {
                    strLJIIIIZZ = c1107670ep0.LJIIIIZZ();
                    strLJIIIZ = c1107670ep0.LJIIIZ();
                    strLJII = c1107670ep0.LJII();
                } else {
                    strLJIIIIZZ = null;
                    strLJIIIZ = null;
                    strLJII = null;
                }
                coinPendantManager2.LJIJJ(new C1107550eoo(strLJIIIIZZ, strLJIIIZ, strLJII, "coin://show_login_from_coin_bubble_internal", iLIZ, false, ""), 5, null);
                CoinTaskManager coinTaskManager2 = unloginStateManager.LIZ.h;
                if (coinTaskManager2 != null) {
                    coinTaskManager2.LJ();
                }
                long j2 = iLIZ * 1000;
                if (c1107670ep0 != null) {
                    strLJFF = c1107670ep0.LJFF();
                    strLIZJ = c1107670ep0.LIZJ();
                } else {
                    strLJFF = null;
                    strLIZJ = null;
                }
                unloginStateManager.LIZIZ(j2, strLJFF, strLIZJ);
            }
        }
        super.onFinish();
    }

    @Override // com.ss.android.ugc.campaign.coin.manager.BaseCoinManager
    public final void LJIJI(int i) {
        MutliScenceManager mutliScenceManager = this.N;
        if (mutliScenceManager != null) {
            mutliScenceManager.LJIIIIZZ(i);
        }
    }

    @Override // com.ss.android.ugc.campaign.coin.manager.BaseCoinManager, androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
        onChanged((C1107600eot) obj);
    }

    @Override // com.ss.android.ugc.campaign.coin.manager.BaseCoinManager, X.InterfaceC1107320eoR
    public final void tryShowBubble(C1107550eoo c1107550eoo) {
        LJIJJ(c1107550eoo, 5, null);
    }

    @Override // com.ss.android.ugc.campaign.coin.manager.BaseCoinManager
    public final void LJIL(float f) {
        MutliScenceManager mutliScenceManager = this.N;
        if (mutliScenceManager != null) {
            mutliScenceManager.LJ = f;
        }
        super.LJIL(f);
    }

    @Override // com.ss.android.ugc.campaign.coin.manager.BaseCoinManager, X.InterfaceC1107320eoR
    public final void cancelTimer(boolean z) {
        AbstractC1107270eoM abstractC1107270eoM;
        CoinTaskManager coinTaskManager = this.h;
        if (coinTaskManager != null && (abstractC1107270eoM = coinTaskManager.b) != null) {
            abstractC1107270eoM.LIZ();
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJ(this, view);
        } else {
            OperateMonitor.onClick(view, CoinPendantManager.class.getName());
            LJJ(this, view);
        }
    }

    @Override // com.ss.android.ugc.campaign.coin.manager.BaseCoinManager, X.InterfaceC1107250eoK
    public final void onTick(long j) {
        super.onTick(j);
        MutliScenceManager mutliScenceManager = this.N;
        if (mutliScenceManager != null) {
            mutliScenceManager.LJ = (r4 - j) / this.p;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0eol] */
    public CoinPendantManager(LifecycleOwner lifecycleOwner) {
        final CoinPendantClientAiHelper coinPendantClientAiHelper;
        super(lifecycleOwner);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f13765O = new JsEventSubscriber() { // from class: X.0eol
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                boolean z;
                String strLJI;
                String bodyStatue;
                Long lValueOf;
                String strLJI2;
                InterfaceC1107590eos interfaceC1107590eosInvoke;
                Integer numLIZ;
                int iIntValue;
                String strLJI3;
                String bodyStatue2;
                String str;
                String strLJIJ;
                String str2;
                String strLIZIZ;
                InterfaceC1107500eoj interfaceC1107500eojInvoke;
                InterfaceC1107500eoj interfaceC1107500eojInvoke2;
                Integer numLIZ2;
                InterfaceC1107500eoj interfaceC1107500eojInvoke3;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                CoinBubbleManager coinBubbleManager = this.a.l;
                if (coinBubbleManager != null) {
                    coinBubbleManager.LIZ();
                }
                Function0<? extends InterfaceC1107500eoj> function0 = this.a.f13764J;
                int iIntValue2 = 0;
                if (function0 != null && (interfaceC1107500eojInvoke3 = function0.invoke()) != null) {
                    interfaceC1107500eojInvoke3.LIZIZ(false);
                }
                XReadableMap params = jsEvent.getParams();
                if (params != null && !params.getBoolean("is_close_click")) {
                    z = true;
                } else {
                    z = false;
                }
                Map<String, Object> logExtra = null;
                boolValueOf = null;
                Boolean boolValueOf = null;
                if (z) {
                    C1039703vE.LIZ.getClass();
                    Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
                    if (obj == null) {
                        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("inject not found: ");
                        sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
                        campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
                    }
                    if (!(obj instanceof InterfaceC1106530enA)) {
                        obj = null;
                    }
                    InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj;
                    if (interfaceC1106530enA != null && (numLIZ2 = C1107380eoX.LIZ(Boolean.valueOf(interfaceC1106530enA.isLogin()))) != null) {
                        iIntValue = numLIZ2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    Integer numValueOf = Integer.valueOf(iIntValue);
                    C1107600eot c1107600eot = this.a.e;
                    if (c1107600eot != null) {
                        strLJI3 = c1107600eot.LJI();
                    } else {
                        strLJI3 = null;
                    }
                    String strLJIIIZ = this.a.LJIIIZ();
                    Function0<? extends InterfaceC1107500eoj> function02 = this.a.f13764J;
                    if (function02 != null && (interfaceC1107500eojInvoke2 = function02.invoke()) != null) {
                        bodyStatue2 = interfaceC1107500eojInvoke2.getBodyStatue();
                    } else {
                        bodyStatue2 = null;
                    }
                    String strLJI4 = this.a.LJI();
                    String strLJII = this.a.LJII();
                    CoinPendantManager coinPendantManager = this.a;
                    String str3 = coinPendantManager.Q;
                    String str4 = coinPendantManager.R;
                    String str5 = coinPendantManager.S;
                    C1107600eot c1107600eot2 = coinPendantManager.e;
                    if (c1107600eot2 != null) {
                        str = c1107600eot2.LJJIIJ;
                        strLJIJ = c1107600eot2.LJIJ();
                    } else {
                        str = null;
                        strLJIJ = null;
                    }
                    CoinPendantClientAiHelper coinPendantClientAiHelper2 = this.a.f13767Y;
                    if (coinPendantClientAiHelper2 != null && coinPendantClientAiHelper2.LJFF()) {
                        str2 = ProfileManager.VERSION;
                    } else {
                        str2 = "0";
                    }
                    CoinPendantClientAiHelper coinPendantClientAiHelper3 = this.a.f13767Y;
                    if (coinPendantClientAiHelper3 != null) {
                        strLIZIZ = coinPendantClientAiHelper3.LIZIZ();
                    } else {
                        strLIZIZ = null;
                    }
                    this.a.getClass();
                    CoinPendantConf coinPendantConfLJJII = CoinPendantManager.LJJII();
                    Function0<? extends InterfaceC1107500eoj> function03 = this.a.f13764J;
                    if (function03 != null && (interfaceC1107500eojInvoke = function03.invoke()) != null) {
                        boolValueOf = Boolean.valueOf(interfaceC1107500eojInvoke.getPlaceHolderShow());
                    }
                    C1107610eou.LJFF(numValueOf, strLJI3, strLJIIIZ, bodyStatue2, strLJI4, strLJII, str3, str4, str5, str, strLJIJ, str2, strLIZIZ, 0, coinPendantConfLJJII, boolValueOf, null);
                    return;
                }
                XReadableMap params2 = jsEvent.getParams();
                if (params2 == null || !params2.getBoolean("is_close_click")) {
                    return;
                }
                C1039703vE.LIZ.getClass();
                Object obj2 = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
                if (obj2 == null) {
                    CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("inject not found: ");
                    sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
                    campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb2));
                }
                if (!(obj2 instanceof InterfaceC1106530enA)) {
                    obj2 = null;
                }
                InterfaceC1106530enA interfaceC1106530enA2 = (InterfaceC1106530enA) obj2;
                if (interfaceC1106530enA2 != null && (numLIZ = C1107380eoX.LIZ(Boolean.valueOf(interfaceC1106530enA2.isLogin()))) != null) {
                    iIntValue2 = numLIZ.intValue();
                }
                Integer numValueOf2 = Integer.valueOf(iIntValue2);
                C1107600eot c1107600eot3 = this.a.e;
                if (c1107600eot3 != null) {
                    strLJI = c1107600eot3.LJI();
                } else {
                    strLJI = null;
                }
                String strLJIIIZ2 = this.a.LJIIIZ();
                Function0<? extends InterfaceC1107590eos> function04 = this.a.f;
                if (function04 != null && (interfaceC1107590eosInvoke = function04.invoke()) != null) {
                    bodyStatue = interfaceC1107590eosInvoke.getBodyStatue();
                } else {
                    bodyStatue = null;
                }
                String strLJI5 = this.a.LJI();
                CoinChecker coinChecker = this.a.o;
                if (coinChecker != null) {
                    InterfaceC1107740ep7 interfaceC1107740ep7 = coinChecker.u;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(coinChecker.v);
                    C1107600eot c1107600eot4 = coinChecker.c;
                    if (c1107600eot4 != null) {
                        strLJI2 = c1107600eot4.LJI();
                    } else {
                        strLJI2 = null;
                    }
                    sb3.append(strLJI2);
                    lValueOf = Long.valueOf(interfaceC1107740ep7.getLong(StringBuilderCache.release(sb3)));
                } else {
                    lValueOf = null;
                }
                String strLJII2 = this.a.LJII();
                CoinPendantManager coinPendantManager2 = this.a;
                String str6 = coinPendantManager2.Q;
                String str7 = coinPendantManager2.R;
                String str8 = coinPendantManager2.S;
                CoinPendantConf coinPendantConfLJJII2 = CoinPendantManager.LJJII();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("is_login", numValueOf2);
                eventMapBuilderNewBuilder.appendParam("pendant_id", strLJI);
                eventMapBuilderNewBuilder.appendParam("status", strLJIIIZ2);
                eventMapBuilderNewBuilder.appendParam("body_status", bodyStatue);
                eventMapBuilderNewBuilder.appendParam("bubble", strLJI5);
                eventMapBuilderNewBuilder.appendParam("page", strLJII2);
                eventMapBuilderNewBuilder.appendParam("close_times", lValueOf);
                eventMapBuilderNewBuilder.appendParam("activity_name", str6);
                eventMapBuilderNewBuilder.appendParam("task_id", str7);
                eventMapBuilderNewBuilder.appendParam("timer_status", str8);
                if (coinPendantConfLJJII2 != null) {
                    logExtra = coinPendantConfLJJII2.getLogExtra();
                }
                JsonObject jsonObjectLIZJ = C1107610eou.LIZJ(logExtra);
                if (jsonObjectLIZJ != null) {
                    Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                    C1107610eou.LIZIZ(jsonObjectLIZJ, eventMapBuilderNewBuilder);
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("read_progress_bar_close", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.campaign.coin.CoinMobClickHelper", "com.ss.android.ugc.campaign.coin.CoinMobClickHelper", "mobCloseEvent", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/campaign/api/coin/bean/CoinPendantConf;)V", "0");
            }
        };
        this.Q = "";
        this.R = "";
        this.S = "";
        if (CoinPendantOhrPredictExperiment.LIZ() > 0) {
            coinPendantClientAiHelper = new CoinPendantClientAiHelper();
        } else {
            coinPendantClientAiHelper = null;
        }
        this.f13767Y = coinPendantClientAiHelper;
        CampaignLogger.INSTANCE.i("CoinPendantManager", "CoinManagerSettleSetting open");
        this.N = new MutliScenceManager(this);
        this.B = new UnloginStateManager(this);
        ICoinService iCoinServiceLJIIIZ = CoinServiceImpl.LJIIIZ();
        if (iCoinServiceLJIIIZ != null) {
            iCoinServiceLJIIIZ.LJII(this);
        }
        AObjectS33S0000000_25 aObjectS33S0000000_25 = new AObjectS33S0000000_25(0);
        this.f13766X = aObjectS33S0000000_25;
        PendantAvoidService pendantAvoidService = PendantAvoidService.LIZJ;
        pendantAvoidService.getClass();
        pendantAvoidService.LIZ.add(aObjectS33S0000000_25);
        if (coinPendantClientAiHelper != null) {
            Lego.INSTANCE.commit(new LegoTask() { // from class: com.ss.android.ugc.campaign.coin.pendant.CoinPendantClientAiHelper$initOHRService$1
                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
                public final /* synthetic */ Worker.Result doWork() {
                    return LegoTask.CC.$default$doWork(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ Condition getCondition() {
                    return LegoTask.CC.$default$getCondition(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ int getPriority() {
                    return LegoTask.CC.$default$getPriority(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ ResourceType getResourceType() {
                    return LegoTask.CC.$default$getResourceType(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ ScheduleType getScheduleType() {
                    return LegoTask.CC.$default$getScheduleType(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ int getState() {
                    return LegoTask.CC.$default$getState(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ Worker getWorker() {
                    LegoComponent.CC.$default$getWorker(this);
                    return this;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ String key() {
                    return getClass().getSimpleName();
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ ProcessType process() {
                    return ProcessType.MAIN;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ boolean serialExecute() {
                    return LegoTask.CC.$default$serialExecute(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                public final /* synthetic */ int targetProcess() {
                    return LegoComponent.CC.$default$targetProcess(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                public final /* synthetic */ TriggerType triggerType() {
                    return TriggerType.TASK_BOOT_FINISH;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final WorkType type() {
                    return WorkType.BOOT_FINISH;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                public final void run(Context context) {
                    ALog.i("PendantClientAiHelper", "initOHRService is called.");
                    SmartOHRService smartOHRService = C1212510hY6.LIZ;
                    coinPendantClientAiHelper.LIZJ().LIZLLL((C1109620es9) coinPendantClientAiHelper.LJFF.getValue());
                    CoinPendantClientAiHelper coinPendantClientAiHelper2 = coinPendantClientAiHelper;
                    coinPendantClientAiHelper2.LIZJ = true;
                    coinPendantClientAiHelper2.LJIIIIZZ();
                }
            });
        }
    }

    @Override // X.InterfaceC1107880epL
    public final void LIZ(boolean z) {
        boolean z2;
        if (z && !this.w && !this.x) {
            z2 = true;
        } else {
            z2 = false;
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check valid ");
        sb.append(z);
        sb.append(" need hide: ");
        sb.append(this.w);
        sb.append(" hideByNewPendant:");
        sb.append(false);
        sb.append(" isCrowHideView:");
        sb.append(this.x);
        campaignLogger.i("CoinManager", StringBuilderCache.release(sb));
        MutliScenceManager mutliScenceManager = this.N;
        if (mutliScenceManager != null) {
            mutliScenceManager.LJFF(z2);
        }
    }

    @Override // com.ss.android.ugc.campaign.coin.manager.BaseCoinManager
    public final void LJIILIIL(String path) {
        File[] fileArrListFiles;
        Intrinsics.checkNotNullParameter(path, "path");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.d("CoinPendantManager", "sceneManager onDownloadSucceed");
        MutliScenceManager mutliScenceManager = this.N;
        if (mutliScenceManager != null) {
            synchronized (mutliScenceManager) {
                campaignLogger.i("MutliScenceManager", "onDownloadSucceed");
                File file = new File(StringsKt__StringsJVMKt.replace$default(path, ".zip", "", false, 4, (Object) null));
                if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length == 0) {
                    String path2 = file.getPath();
                    Intrinsics.checkNotNullExpressionValue(path2, "getPath(...)");
                    C2315281FdD.LJIIJJI(path, path2);
                }
                CoinPendantManager coinPendantManager = mutliScenceManager.LIZ;
                coinPendantManager.getClass();
                C1107490eoi c1107490eoiLJIILLIIL = BaseCoinManager.LJIILLIIL(file);
                if (c1107490eoiLJIILLIIL.LIZ == null || c1107490eoiLJIILLIIL.LIZIZ == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Lottie resource is invalid. try unzip again. json=");
                    sb.append(c1107490eoiLJIILLIIL.LIZ);
                    sb.append(", asset=");
                    sb.append(c1107490eoiLJIILLIIL.LIZIZ);
                    campaignLogger.e("MutliScenceManager", StringBuilderCache.release(sb));
                    C2315281FdD.LJ(file.getAbsolutePath());
                    String path3 = file.getPath();
                    Intrinsics.checkNotNullExpressionValue(path3, "getPath(...)");
                    C2315281FdD.LJIIJJI(path, path3);
                    mutliScenceManager.LIZ.getClass();
                    c1107490eoiLJIILLIIL = BaseCoinManager.LJIILLIIL(file);
                }
                coinPendantManager.y = c1107490eoiLJIILLIIL;
                CoinPendantManager coinPendantManager2 = mutliScenceManager.LIZ;
                coinPendantManager2.getClass();
                C1107490eoi c1107490eoiLJIILL = BaseCoinManager.LJIILL(file);
                if (c1107490eoiLJIILL.LIZ == null || c1107490eoiLJIILL.LIZIZ == null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Lottie resource is invalid3. try unzip again. json=");
                    sb2.append(c1107490eoiLJIILL.LIZ);
                    sb2.append(", asset=");
                    sb2.append(c1107490eoiLJIILL.LIZIZ);
                    campaignLogger.e("MutliScenceManager", StringBuilderCache.release(sb2));
                    C2315281FdD.LJ(file.getAbsolutePath());
                    String path4 = file.getPath();
                    Intrinsics.checkNotNullExpressionValue(path4, "getPath(...)");
                    C2315281FdD.LJIIJJI(path, path4);
                    mutliScenceManager.LIZ.getClass();
                    c1107490eoiLJIILL = BaseCoinManager.LJIILL(file);
                }
                coinPendantManager2.z = c1107490eoiLJIILL;
                mutliScenceManager.LIZ(null);
            }
        }
    }

    public final void LJJIJIIJI(Context context) {
        C1107680ep1 c1107680ep1LIZIZ;
        C1107720ep5 c1107720ep5LIZLLL;
        String strLIZ;
        String strLJI;
        if (context == null) {
            CampaignLogger.INSTANCE.i("CoinManager", "showStayPopup: context is null");
        }
        C1107600eot c1107600eot = this.e;
        String strLIZ2 = null;
        if (c1107600eot != null && (c1107680ep1LIZIZ = c1107600eot.LIZIZ()) != null && (c1107720ep5LIZLLL = c1107680ep1LIZIZ.LIZLLL()) != null) {
            if (context != null) {
                C0UUG c0uugLIZJ = c1107720ep5LIZLLL.LIZJ();
                if (c0uugLIZJ != null) {
                    strLIZ = c0uugLIZJ.LIZ();
                } else {
                    strLIZ = null;
                }
                C0UUG c0uugLIZIZ = c1107720ep5LIZLLL.LIZIZ();
                if (c0uugLIZIZ != null) {
                    strLIZ2 = c0uugLIZIZ.LIZ();
                }
                if (strLIZ == null || strLIZ.length() == 0) {
                    strLIZ = "暂不删除";
                }
                if (strLIZ2 == null || strLIZ2.length() == 0) {
                    strLIZ2 = "删除";
                }
                DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
                String strLIZLLL = c1107720ep5LIZLLL.LIZLLL();
                if (strLIZLLL == null) {
                    strLIZLLL = "确认删除金币挂件吗";
                }
                duxAlertDialogBuilder.title(strLIZLLL);
                String strLIZ3 = c1107720ep5LIZLLL.LIZ();
                if (strLIZ3 == null) {
                    strLIZ3 = "删除挂件后，看视频将无法获得金币";
                }
                duxAlertDialogBuilder.message(strLIZ3);
                duxAlertDialogBuilder.positiveButton(strLIZ, new ALambdaS938S0100000_1(this, 26));
                duxAlertDialogBuilder.negativeButton(strLIZ2, new ALambdaS601S0200000_25(this, context, 17));
                duxAlertDialogBuilder.forceHideCloseIcon(true);
                DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
                duxAlertDialogBuild.setCanceledOnTouchOutside(false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuild);
                C1107600eot c1107600eot2 = this.e;
                if (c1107600eot2 == null || (strLJI = c1107600eot2.LJI()) == null) {
                    strLJI = "";
                }
                C1107610eou.LJIIIIZZ(strLJI);
                InterfaceC1107450eoe interfaceC1107450eoe = this.q;
                if (interfaceC1107450eoe != null) {
                    interfaceC1107450eoe.LIZJ(0L, new ALambdaS856S0100000_25(this, 419));
                    return;
                }
                return;
            }
            return;
        }
        CampaignLogger.INSTANCE.i("CoinManager", "showStayPopup: stayPopup conf is null");
    }

    @Override // com.ss.android.ugc.campaign.coin.manager.BaseCoinManager, X.InterfaceC1107320eoR
    public void onClickBubbleEvent(String str) {
        int iIntValue;
        String strLJI;
        InterfaceC1107590eos interfaceC1107590eosInvoke;
        Integer numLIZ;
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        String bodyStatue = null;
        if (!(obj instanceof InterfaceC1106530enA)) {
            obj = null;
        }
        InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj;
        if (interfaceC1106530enA != null && (numLIZ = C1107380eoX.LIZ(Boolean.valueOf(interfaceC1106530enA.isLogin()))) != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 0;
        }
        Integer numValueOf = Integer.valueOf(iIntValue);
        C1107600eot c1107600eot = this.e;
        if (c1107600eot != null) {
            strLJI = c1107600eot.LJI();
        } else {
            strLJI = null;
        }
        String strLJIIIZ = LJIIIZ();
        Function0<? extends InterfaceC1107590eos> function0 = this.f;
        if (function0 != null && (interfaceC1107590eosInvoke = function0.invoke()) != null) {
            bodyStatue = interfaceC1107590eosInvoke.getBodyStatue();
        }
        C1107610eou.LIZLLL(null, numValueOf, strLJI, strLJIIIZ, bodyStatue, str, LJII(), this.Q, this.R, this.S, 0);
    }

    public final void onClickBusinessBodyEvent(int i) {
        int iIntValue;
        String strLJI;
        String bodyStatue;
        String str;
        String strLJIJ;
        String str2;
        InterfaceC1107500eoj interfaceC1107500eojInvoke;
        Integer numLIZ;
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        String strLIZIZ = null;
        if (!(obj instanceof InterfaceC1106530enA)) {
            obj = null;
        }
        InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj;
        if (interfaceC1106530enA != null && (numLIZ = C1107380eoX.LIZ(Boolean.valueOf(interfaceC1106530enA.isLogin()))) != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 0;
        }
        Integer numValueOf = Integer.valueOf(iIntValue);
        C1107600eot c1107600eot = this.e;
        if (c1107600eot != null) {
            strLJI = c1107600eot.LJI();
        } else {
            strLJI = null;
        }
        String strLJIIIZ = LJIIIZ();
        Function0<? extends InterfaceC1107500eoj> function0 = this.f13764J;
        if (function0 != null && (interfaceC1107500eojInvoke = function0.invoke()) != null) {
            bodyStatue = interfaceC1107500eojInvoke.getBodyStatue();
        } else {
            bodyStatue = null;
        }
        String strLJI2 = LJI();
        String strLJII = LJII();
        String str3 = this.Q;
        String str4 = this.R;
        String str5 = this.S;
        C1107600eot c1107600eot2 = this.e;
        if (c1107600eot2 != null) {
            str = c1107600eot2.LJJIIJ;
            strLJIJ = c1107600eot2.LJIJ();
        } else {
            str = null;
            strLJIJ = null;
        }
        CoinPendantClientAiHelper coinPendantClientAiHelper = this.f13767Y;
        if (coinPendantClientAiHelper != null && coinPendantClientAiHelper.LJFF()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        CoinPendantClientAiHelper coinPendantClientAiHelper2 = this.f13767Y;
        if (coinPendantClientAiHelper2 != null) {
            strLIZIZ = coinPendantClientAiHelper2.LIZIZ();
        }
        C1107610eou.LJFF(numValueOf, strLJI, strLJIIIZ, bodyStatue, strLJI2, strLJII, str3, str4, str5, str, strLJIJ, str2, strLIZIZ, i, LJJII(), Boolean.FALSE, null);
    }

    @Override // com.ss.android.ugc.campaign.coin.manager.BaseCoinManager, X.InterfaceC1107320eoR
    public void onShowBubbleEvent(String str) {
        int iIntValue;
        String strLJI;
        InterfaceC1107590eos interfaceC1107590eosInvoke;
        Integer numLIZ;
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        String bodyStatue = null;
        if (!(obj instanceof InterfaceC1106530enA)) {
            obj = null;
        }
        InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj;
        if (interfaceC1106530enA != null && (numLIZ = C1107380eoX.LIZ(Boolean.valueOf(interfaceC1106530enA.isLogin()))) != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 0;
        }
        Integer numValueOf = Integer.valueOf(iIntValue);
        C1107600eot c1107600eot = this.e;
        if (c1107600eot != null) {
            strLJI = c1107600eot.LJI();
        } else {
            strLJI = null;
        }
        String strLJIIIZ = LJIIIZ();
        Function0<? extends InterfaceC1107590eos> function0 = this.f;
        if (function0 != null && (interfaceC1107590eosInvoke = function0.invoke()) != null) {
            bodyStatue = interfaceC1107590eosInvoke.getBodyStatue();
        }
        C1107610eou.LJ(null, numValueOf, strLJI, strLJIIIZ, bodyStatue, str, LJII(), this.Q, this.R, this.S, 0);
    }

    public final void onShowBusinessBodyEvent(int i) {
        int iIntValue;
        String strLJI;
        String bodyStatue;
        String str;
        String str2;
        boolean z;
        String str3;
        C1104270ejW c1104270ejW;
        InterfaceC1107590eos interfaceC1107590eosInvoke;
        Integer numLIZ;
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
        String strLJIJ = null;
        if (!(obj instanceof InterfaceC1106530enA)) {
            obj = null;
        }
        InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj;
        if (interfaceC1106530enA != null && (numLIZ = C1107380eoX.LIZ(Boolean.valueOf(interfaceC1106530enA.isLogin()))) != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 0;
        }
        Integer numValueOf = Integer.valueOf(iIntValue);
        C1107600eot c1107600eot = this.e;
        if (c1107600eot != null) {
            strLJI = c1107600eot.LJI();
        } else {
            strLJI = null;
        }
        String strLJIIIZ = LJIIIZ();
        Function0<? extends InterfaceC1107590eos> function0 = this.f;
        if (function0 != null && (interfaceC1107590eosInvoke = function0.invoke()) != null) {
            bodyStatue = interfaceC1107590eosInvoke.getBodyStatue();
        } else {
            bodyStatue = null;
        }
        String strLJII = LJII();
        String str4 = this.Q;
        String str5 = this.R;
        String str6 = this.S;
        Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class));
        if (obj2 == null) {
            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("inject not found: ");
            sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class).getQualifiedName());
            campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb2));
        }
        if (!(obj2 instanceof InterfaceC1107040enz)) {
            obj2 = null;
        }
        InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj2;
        if (interfaceC1103330ei0 != null && (c1104270ejW = (C1104270ejW) interfaceC1103330ei0.getValue()) != null) {
            str = c1104270ejW.LIZIZ;
        } else {
            str = null;
        }
        C1107600eot c1107600eot2 = this.e;
        if (c1107600eot2 != null) {
            str2 = c1107600eot2.LJJIIJ;
            strLJIJ = c1107600eot2.LJIJ();
        } else {
            str2 = null;
        }
        CoinPendantClientAiHelper coinPendantClientAiHelper = this.f13767Y;
        if (coinPendantClientAiHelper != null && coinPendantClientAiHelper.LJFF()) {
            z = true;
        } else {
            z = false;
        }
        String str7 = ProfileManager.VERSION;
        if (!z) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        CoinPendantClientAiHelper coinPendantClientAiHelper2 = this.f13767Y;
        if (coinPendantClientAiHelper2 == null || !coinPendantClientAiHelper2.LJ()) {
            str7 = "0";
        }
        C1107610eou.LJIIJ(numValueOf, strLJI, strLJIIIZ, bodyStatue, strLJII, str4, str5, str6, str, str2, strLJIJ, str3, str7, LJJII());
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0193  */
    @Override // com.ss.android.ugc.campaign.coin.manager.BaseCoinManager
    /* renamed from: LJIIJJI */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onChanged(X.C1107600eot r14) {
        /*
            Method dump skipped, instructions count: 761
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.campaign.coin.pendant.CoinPendantManager.onChanged(X.0eot):void");
    }

    public final void LJJIIZ(boolean z) {
        String bodyStatue;
        Boolean boolValueOf;
        String strLJI;
        int iIntValue;
        String strLJI2;
        String str;
        String str2;
        boolean z2;
        String str3;
        C1104270ejW c1104270ejW;
        Integer numLIZ;
        InterfaceC1107590eos interfaceC1107590eosInvoke;
        String strLJI3;
        C1107600eot c1107600eot;
        String strLJIJ = null;
        if (CoinGlobalManager.c != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - CoinGlobalManager.c;
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("attachView: reBuildManagerTime:");
            sb.append(jCurrentTimeMillis);
            campaignLogger.d("CoinPendantManager", StringBuilderCache.release(sb));
            String rebuildTime = String.valueOf(jCurrentTimeMillis);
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
            if (interfaceC1103330ei0 != null && (c1107600eot = (C1107600eot) interfaceC1103330ei0.getValue()) != null) {
                strLJI3 = c1107600eot.LJI();
            } else {
                strLJI3 = null;
            }
            Intrinsics.checkNotNullParameter(rebuildTime, "rebuildTime");
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            c793650Uy0.LJFF("rebuild_time", rebuildTime);
            if (strLJI3 == null) {
                strLJI3 = "";
            }
            c793650Uy0.LJFF("pendant_id", strLJI3);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("coin_hot_switch_rebuild_info", c793650Uy0.LIZ, "com.ss.android.ugc.campaign.tech.CoinTechEventHelper", "com.ss.android.ugc.campaign.tech.CoinTechEventHelper", "mobHotSwitchRebuildTime", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
            CoinGlobalManager.c = 0L;
        }
        Function0<? extends InterfaceC1107590eos> function0 = this.f;
        if ((function0 == null || function0.invoke() == null) && !z) {
            InterfaceC1107450eoe interfaceC1107450eoe = this.q;
            if (interfaceC1107450eoe != null) {
                interfaceC1107450eoe.LIZJ(200L, new ALambdaS856S0100000_25(this, 418));
                return;
            }
            return;
        }
        Function0<? extends InterfaceC1107590eos> function02 = this.f;
        if (function02 != null && (interfaceC1107590eosInvoke = function02.invoke()) != null) {
            bodyStatue = interfaceC1107590eosInvoke.getBodyStatue();
        } else {
            bodyStatue = null;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("onEventV3 pendant : [read_progress_bar_show] is_login=");
        C1039703vE.LIZ.getClass();
        ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
        Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
        if (obj2 == null) {
            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("inject not found: ");
            sb4.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
            campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb4));
        }
        if (!(obj2 instanceof InterfaceC1106530enA)) {
            obj2 = null;
        }
        InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj2;
        if (interfaceC1106530enA != null) {
            boolValueOf = Boolean.valueOf(interfaceC1106530enA.isLogin());
        } else {
            boolValueOf = null;
        }
        sb3.append(boolValueOf);
        sb3.append(" pendant_id=");
        C1107600eot c1107600eot2 = this.e;
        if (c1107600eot2 != null) {
            strLJI = c1107600eot2.LJI();
        } else {
            strLJI = null;
        }
        sb3.append(strLJI);
        sb3.append(" status=");
        sb3.append(LJIIIZ());
        sb3.append(" bodystatus=");
        sb3.append(bodyStatue);
        StringBuilderCache.release(sb3);
        Object obj3 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
        if (obj3 == null) {
            CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("inject not found: ");
            sb5.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
            campaignLogger3.e("CampaignServiceManager", StringBuilderCache.release(sb5));
        }
        if (!(obj3 instanceof InterfaceC1106530enA)) {
            obj3 = null;
        }
        InterfaceC1106530enA interfaceC1106530enA2 = (InterfaceC1106530enA) obj3;
        if (interfaceC1106530enA2 != null && (numLIZ = C1107380eoX.LIZ(Boolean.valueOf(interfaceC1106530enA2.isLogin()))) != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 0;
        }
        Integer numValueOf = Integer.valueOf(iIntValue);
        C1107600eot c1107600eot3 = this.e;
        if (c1107600eot3 != null) {
            strLJI2 = c1107600eot3.LJI();
        } else {
            strLJI2 = null;
        }
        String strLJIIIZ = LJIIIZ();
        String strLJII = LJII();
        String str4 = this.Q;
        String str5 = this.R;
        String str6 = this.S;
        Object obj4 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class));
        if (obj4 == null) {
            CampaignLogger campaignLogger4 = CampaignLogger.INSTANCE;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("inject not found: ");
            sb6.append(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class).getQualifiedName());
            campaignLogger4.e("CampaignServiceManager", StringBuilderCache.release(sb6));
        }
        if (!(obj4 instanceof InterfaceC1107040enz)) {
            obj4 = null;
        }
        InterfaceC1103330ei0 interfaceC1103330ei02 = (InterfaceC1103330ei0) obj4;
        if (interfaceC1103330ei02 != null && (c1104270ejW = (C1104270ejW) interfaceC1103330ei02.getValue()) != null) {
            str = c1104270ejW.LIZIZ;
        } else {
            str = null;
        }
        C1107600eot c1107600eot4 = this.e;
        if (c1107600eot4 != null) {
            str2 = c1107600eot4.LJJIIJ;
            strLJIJ = c1107600eot4.LJIJ();
        } else {
            str2 = null;
        }
        CoinPendantClientAiHelper coinPendantClientAiHelper = this.f13767Y;
        if (coinPendantClientAiHelper != null && coinPendantClientAiHelper.LJFF()) {
            z2 = true;
        } else {
            z2 = false;
        }
        String str7 = ProfileManager.VERSION;
        if (!z2) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        CoinPendantClientAiHelper coinPendantClientAiHelper2 = this.f13767Y;
        if (coinPendantClientAiHelper2 == null || !coinPendantClientAiHelper2.LJ()) {
            str7 = "0";
        }
        C1107610eou.LJIIJ(numValueOf, strLJI2, strLJIIIZ, bodyStatue, strLJII, str4, str5, str6, str, str2, strLJIJ, str3, str7, LJJII());
    }

    public final float LJJIFFI(DisplayMetrics displayMetrics, float f) {
        Context context = this.d;
        if (context != null) {
            return displayMetrics.heightPixels - C975103ko.LIZ(context, f);
        }
        return 0.0f;
    }

    @Override // com.ss.android.ugc.campaign.coin.manager.BaseCoinManager, X.InterfaceC1107320eoR
    public final void changePendantStatus(int i, String enterFrom) {
        InterfaceC1107500eoj interfaceC1107500eojInvoke;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Function0<? extends InterfaceC1107500eoj> function0 = this.f13764J;
        if (function0 != null && (interfaceC1107500eojInvoke = function0.invoke()) != null) {
            interfaceC1107500eojInvoke.changePendantStatus(i, enterFrom);
        }
    }

    public final void LJJIIJZLJL(final Function0 function0, final boolean z) {
        if (this.U == null) {
            CampaignLogger.INSTANCE.i("CoinManager", "playDeleteBgAnim: mDeleteBgView is null");
            return;
        }
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        final Ref.FloatRef floatRef2 = new Ref.FloatRef();
        floatRef2.element = 1.0f;
        if (!z) {
            floatRef.element = 1.0f;
            floatRef2.element = 0.0f;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(floatRef.element, floatRef2.element);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(this, 322));
        animatorSet.setDuration(150L);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0epu
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                C04CP c04cp = this.a.U;
                if (c04cp != null) {
                    c04cp.setAlpha(floatRef.element);
                }
                C04CP c04cp2 = this.a.U;
                if (c04cp2 != null) {
                    c04cp2.setVisibility(0);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationCancel(animation);
                C04CP c04cp = this.a.U;
                if (c04cp != null) {
                    c04cp.setAlpha(floatRef2.element);
                }
                if (!z) {
                    C04CP c04cp2 = this.a.U;
                    if (c04cp2 != null) {
                        c04cp2.setVisibility(8);
                    }
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                C04CP c04cp = this.a.U;
                if (c04cp != null) {
                    c04cp.setAlpha(floatRef2.element);
                }
                if (!z) {
                    C04CP c04cp2 = this.a.U;
                    if (c04cp2 != null) {
                        c04cp2.setVisibility(8);
                    }
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }
            }
        });
        animatorSet.play(valueAnimatorOfFloat);
        animatorSet.start();
    }

    @Override // com.ss.android.ugc.campaign.coin.manager.BaseCoinManager, X.InterfaceC1107320eoR
    public final void attachView(Context context, ViewGroup root) {
        Activity currentActivity;
        Activity currentActivity2;
        FragmentActivity fragmentActivity;
        MutliScenceManager mutliScenceManager;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(root, "root");
        super.attachView(context, root);
        C1039703vE.LIZ.getClass();
        ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
        Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1106670enO.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1106670enO.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        Activity mainActivity = null;
        if (!(obj instanceof InterfaceC1106670enO)) {
            obj = null;
        }
        InterfaceC1106670enO interfaceC1106670enO = (InterfaceC1106670enO) obj;
        if (interfaceC1106670enO != null) {
            currentActivity = interfaceC1106670enO.getCurrentActivity();
        } else {
            currentActivity = null;
        }
        if (currentActivity instanceof FragmentActivity) {
            Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1106670enO.class));
            if (obj2 == null) {
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("inject not found: ");
                sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1106670enO.class).getQualifiedName());
                campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb2));
            }
            if (!(obj2 instanceof InterfaceC1106670enO)) {
                obj2 = null;
            }
            InterfaceC1106670enO interfaceC1106670enO2 = (InterfaceC1106670enO) obj2;
            if (interfaceC1106670enO2 != null) {
                currentActivity2 = interfaceC1106670enO2.getCurrentActivity();
            } else {
                currentActivity2 = null;
            }
            if ((currentActivity2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity2) != null) {
                Object obj3 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1106670enO.class));
                if (obj3 == null) {
                    CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("inject not found: ");
                    sb3.append(Reflection.getOrCreateKotlinClass(InterfaceC1106670enO.class).getQualifiedName());
                    campaignLogger3.e("CampaignServiceManager", StringBuilderCache.release(sb3));
                }
                if (!(obj3 instanceof InterfaceC1106670enO)) {
                    obj3 = null;
                }
                InterfaceC1106670enO interfaceC1106670enO3 = (InterfaceC1106670enO) obj3;
                if (interfaceC1106670enO3 != null) {
                    mainActivity = interfaceC1106670enO3.getMainActivity();
                }
                if (!Intrinsics.areEqual(fragmentActivity, mainActivity) && (mutliScenceManager = this.N) != null) {
                    mutliScenceManager.LIZ(fragmentActivity);
                }
            }
        }
        Task.callInBackground(new Callable() { // from class: X.03uy
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Object value;
                CampaignLogger campaignLogger4 = CampaignLogger.INSTANCE;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("attachView to get getCoinConfFromRepo:");
                C1039703vE.LIZ.getClass();
                ConcurrentHashMap<KClass<?>, Object> concurrentHashMap2 = C1039703vE.LIZIZ;
                Object obj4 = concurrentHashMap2.get(Reflection.getOrCreateKotlinClass(C0UKK.class));
                if (obj4 == null) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("inject not found: ");
                    sb5.append(Reflection.getOrCreateKotlinClass(C0UKK.class).getQualifiedName());
                    campaignLogger4.e("CampaignServiceManager", StringBuilderCache.release(sb5));
                }
                Object obj5 = null;
                if (!(obj4 instanceof C0UKK)) {
                    obj4 = null;
                }
                InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj4;
                if (interfaceC1103330ei0 != null) {
                    value = interfaceC1103330ei0.getValue();
                } else {
                    value = null;
                }
                sb4.append(value);
                campaignLogger4.i("CoinPendantManager", StringBuilderCache.release(sb4));
                C1107600eot c1107600eotLIZ = C1037403ur.LIZ();
                if (c1107600eotLIZ != null) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("attachView to get getCoinConfFromRepo 111  totalRules:");
                    sb6.append(GsonUtil.toJson(c1107600eotLIZ.LJIJJ()));
                    campaignLogger4.i("CoinPendantManager", StringBuilderCache.release(sb6));
                    Object obj6 = concurrentHashMap2.get(Reflection.getOrCreateKotlinClass(C0UKK.class));
                    if (obj6 == null) {
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("inject not found: ");
                        sb7.append(Reflection.getOrCreateKotlinClass(C0UKK.class).getQualifiedName());
                        campaignLogger4.e("CampaignServiceManager", StringBuilderCache.release(sb7));
                    }
                    if (!(obj6 instanceof C0UKK)) {
                        obj6 = null;
                    }
                    InterfaceC1103330ei0 interfaceC1103330ei02 = (InterfaceC1103330ei0) obj6;
                    if (interfaceC1103330ei02 == null || interfaceC1103330ei02.getValue() == null) {
                        CoinPendantConf coinPendantConf = CrowdIncentiveService.LIZ;
                        String str = "";
                        if (CrowdIncentiveService.LIZ == null) {
                            try {
                                String string = CrowdIncentiveService.LIZ().getString("crowd_incentive_conf", "");
                                if (!TextUtils.isEmpty(string)) {
                                    if (string != null) {
                                        str = string;
                                    }
                                    CrowdIncentiveService.LIZ = (CoinPendantConf) GsonUtil.fromJson(str, CoinPendantConf.class);
                                    campaignLogger4.i("CrowdIncentiveService", "fromRepoDispatch obj " + CrowdIncentiveService.LIZ);
                                    CrowdIncentiveService.LIZIZ = false;
                                    CrowdIncentiveService.LJI();
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.ali1.crowd_incentive.se.CrowdIncentiveService", "fromRepoDispatch", "java/lang/Throwable", ProfileManager.VERSION);
                                CampaignLogger.INSTANCE.e("CrowdIncentiveService", "recordKProRes error:" + th);
                            }
                        }
                        CampaignLogger campaignLogger5 = CampaignLogger.INSTANCE;
                        campaignLogger5.i("CoinPendantManager", "attachView to get getCoinConfFromRepo 222");
                        C1039703vE.LIZ.getClass();
                        Object obj7 = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(C0UKK.class));
                        if (obj7 == null) {
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append("inject not found: ");
                            sb8.append(Reflection.getOrCreateKotlinClass(C0UKK.class).getQualifiedName());
                            campaignLogger5.e("CampaignServiceManager", StringBuilderCache.release(sb8));
                        }
                        if (obj7 instanceof C0UKK) {
                            obj5 = obj7;
                        }
                        InterfaceC1103330ei0 interfaceC1103330ei03 = (InterfaceC1103330ei0) obj5;
                        if (interfaceC1103330ei03 != null) {
                            interfaceC1103330ei03.LIZ(c1107600eotLIZ);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x043a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJ(com.ss.android.ugc.campaign.coin.pendant.CoinPendantManager r29, android.view.View r30) {
        /*
            Method dump skipped, instructions count: 1570
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.campaign.coin.pendant.CoinPendantManager.LJJ(com.ss.android.ugc.campaign.coin.pendant.CoinPendantManager, android.view.View):void");
    }

    @Override // com.ss.android.ugc.campaign.coin.manager.BaseCoinManager, X.InterfaceC1107320eoR
    public final boolean setUserClose(boolean z, boolean z2, boolean z3) {
        C1107600eot c1107600eot;
        C1107680ep1 c1107680ep1LIZIZ;
        Integer numLIZJ;
        if (!z && ((c1107600eot = this.e) == null || (c1107680ep1LIZIZ = c1107600eot.LIZIZ()) == null || (numLIZJ = c1107680ep1LIZIZ.LIZJ()) == null || numLIZJ.intValue() != 1)) {
            this.W = true;
        }
        return super.setUserClose(z, z2, z3);
    }

    @Override // com.ss.android.ugc.campaign.coin.manager.BaseCoinManager
    public final void LJIJJ(C1107550eoo c1107550eoo, int i, View view) {
        Object obj;
        FloatViewLayout floatViewLayout;
        Integer floatState;
        String bodyStatue;
        int i2;
        InterfaceC1107500eoj interfaceC1107500eojInvoke;
        WeakReference<View> weakReference;
        Object obj2;
        View view2;
        C1107600eot c1107600eot;
        C1107680ep1 c1107680ep1LIZIZ;
        InterfaceC1107590eos interfaceC1107590eosInvoke;
        if (c1107550eoo == null) {
            return;
        }
        if (!this.n) {
            Function0<? extends InterfaceC1107590eos> function0 = this.f;
            if (function0 != null) {
                obj = (InterfaceC1107590eos) function0.invoke();
            } else {
                obj = null;
            }
            if ((obj instanceof CoinPendantView) && (floatViewLayout = (FloatViewLayout) obj) != null && (floatState = floatViewLayout.getFloatState()) != null && floatState.intValue() == 0) {
                Function0<? extends InterfaceC1107590eos> function02 = this.f;
                if (function02 != null && (interfaceC1107590eosInvoke = function02.invoke()) != null) {
                    bodyStatue = interfaceC1107590eosInvoke.getBodyStatue();
                } else {
                    bodyStatue = null;
                }
                if (Intrinsics.areEqual(bodyStatue, "open") && c1107550eoo.LJFF) {
                    CampaignLogger.INSTANCE.i("CoinManager", "edgeBubble can not show when expand");
                    return;
                }
                if (!Intrinsics.areEqual(c1107550eoo.LJI, "drag") || ((c1107600eot = this.e) != null && (c1107680ep1LIZIZ = c1107600eot.LIZIZ()) != null && c1107680ep1LIZIZ.LIZ() == 1)) {
                    if (view == null && ((weakReference = this.M) == null || (view = weakReference.get()) == null)) {
                        Function0<? extends InterfaceC1107500eoj> function03 = this.f13764J;
                        if (function03 != null) {
                            obj2 = (InterfaceC1107500eoj) function03.invoke();
                        } else {
                            obj2 = null;
                        }
                        if ((obj2 instanceof View) && (view2 = (View) obj2) != null) {
                            view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.d4g);
                        } else {
                            view = null;
                        }
                    }
                    this.L = null;
                    this.M = null;
                    Function0<? extends InterfaceC1107500eoj> function04 = this.f13764J;
                    if (function04 != null && (interfaceC1107500eojInvoke = function04.invoke()) != null && interfaceC1107500eojInvoke.isRightSide()) {
                        i2 = 3;
                    } else {
                        i2 = 5;
                    }
                    super.LJIJJ(c1107550eoo, i2, view);
                    return;
                }
                CampaignLogger.INSTANCE.i("CoinManager", "dragBubble can not show when can not del");
                return;
            }
        }
        this.P = true;
        this.L = c1107550eoo;
        this.M = new WeakReference<>(view);
    }

    public final void LJJIIJ(JsonObject jsonObject, String str, int i) {
        int iIntValue;
        String strLJI;
        InterfaceC1107590eos interfaceC1107590eosInvoke;
        Integer numLIZ;
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        String bodyStatue = null;
        if (!(obj instanceof InterfaceC1106530enA)) {
            obj = null;
        }
        InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj;
        if (interfaceC1106530enA != null && (numLIZ = C1107380eoX.LIZ(Boolean.valueOf(interfaceC1106530enA.isLogin()))) != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 0;
        }
        Integer numValueOf = Integer.valueOf(iIntValue);
        C1107600eot c1107600eot = this.e;
        if (c1107600eot != null) {
            strLJI = c1107600eot.LJI();
        } else {
            strLJI = null;
        }
        String strLJIIIZ = LJIIIZ();
        Function0<? extends InterfaceC1107590eos> function0 = this.f;
        if (function0 != null && (interfaceC1107590eosInvoke = function0.invoke()) != null) {
            bodyStatue = interfaceC1107590eosInvoke.getBodyStatue();
        }
        C1107610eou.LJ(jsonObject, numValueOf, strLJI, strLJIIIZ, bodyStatue, str, LJII(), this.Q, this.R, this.S, i);
    }
}
