package com.ss.android.ugc.aweme.specact.pendant.manager;

import X.C0HHY;
import X.C1103840eip;
import X.C1108560eqR;
import X.C1139960ff5;
import X.C1141140fgz;
import X.C1149970fvE;
import X.C1975207hj;
import X.C19920412q7;
import X.C1FPH;
import X.C1FPK;
import X.C1FPS;
import X.C1FPV;
import X.C1FQ2;
import X.C1FQ3;
import X.C1FQ9;
import X.C1FQA;
import X.C1FQS;
import X.C2002107m4;
import X.C2184391AUg;
import X.C2240171CfM;
import X.C2240181CfN;
import X.C2310461FPd;
import X.C2310481FPf;
import X.C2310561FPn;
import X.C2310571FPo;
import X.C2310591FPq;
import X.C2310611FPs;
import X.C2310641FPv;
import X.C2310681FPz;
import X.C454830Hlm;
import X.InterfaceC1102410egW;
import X.InterfaceC1106390emw;
import X.InterfaceC2209291BSa;
import X.InterfaceC2310391FOw;
import X.InterfaceC2310731FQe;
import Y.ACallableS141S0200000_50;
import Y.ACallableS389S0100000_1;
import Y.AUListenerS210S0100000_25;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.NullValueException;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.AbsOpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ug.sdk.luckydog.api.stage.LuckyActivityStageManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeActivity;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.global.config.settings.pojo.CapsuleContent;
import com.ss.android.ugc.aweme.global.config.settings.pojo.DefaultContent;
import com.ss.android.ugc.aweme.global.config.settings.pojo.LottieStruct;
import com.ss.android.ugc.aweme.global.config.settings.pojo.ProgressBar;
import com.ss.android.ugc.aweme.global.config.settings.pojo.ResourceMaterial;
import com.ss.android.ugc.aweme.global.config.settings.pojo.SideBarCaption;
import com.ss.android.ugc.aweme.global.config.settings.pojo.TimingTask;
import com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting;
import com.ss.android.ugc.aweme.global.config.settings.pojo.UgNewFeedPendant;
import com.ss.android.ugc.aweme.global.config.settings.pojo.UrlModel;
import com.ss.android.ugc.aweme.global.config.settings.pojo.VideoTaskDetail;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.experiment.ABImGlobalPlaneExp;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.specact.experiment.TryReportTimingSettings;
import com.ss.android.ugc.aweme.specact.pendant.PendantConditionChangeCaller;
import com.ss.android.ugc.aweme.specact.pendant.ReportTaskResultManager;
import com.ss.android.ugc.aweme.specact.pendant.manager.PendantBubbleManager;
import com.ss.android.ugc.aweme.specact.pendant.manager.PendantTaskTrigger;
import com.ss.android.ugc.aweme.specact.pendant.manager.UniversalPendantManager;
import com.ss.android.ugc.aweme.specact.pendant.manager.UniversalPendantManager$tryShowFissionFeedPendant$2$5;
import com.ss.android.ugc.aweme.specact.pendant.manager.multi_resource.ActivityType;
import com.ss.android.ugc.aweme.specact.pendant.manager.multi_resource.MultiResourcesSelector;
import com.ss.android.ugc.aweme.specact.pendant.manager.multi_resource.TimeLimitedCountDown;
import com.ss.android.ugc.aweme.specact.pendant.manager.multi_resource.VideoTaskTimingSettings;
import com.ss.android.ugc.aweme.specact.pendant.revert.DisableShowBubble;
import com.ss.android.ugc.aweme.specact.pendant.revert.DisableShowProgress;
import com.ss.android.ugc.aweme.specact.pendant.revert.DisableShowText;
import com.ss.android.ugc.aweme.specact.pendant.setting.PendantAnimationFixAb;
import com.ss.android.ugc.aweme.specact.pendant.setting.PendantAvoidButton;
import com.ss.android.ugc.aweme.specact.pendant.view.PendantCanDrag;
import com.ss.android.ugc.aweme.specact.utils.ServerTimeUtil;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.aweme.task.core.api.ITaskService;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.campaign.float_pendant.FloatViewLayout;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.effectmanager.common.utils.JsonExtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS160S0110000_50;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public final class UniversalPendantManager implements C1FQA, InterfaceC1106390emw, ByteXGenericLifecycleObserver {

    /* renamed from: J, reason: collision with root package name */
    public static boolean f12746J;
    public static boolean K;
    public VideoTaskDetail A;
    public int B;
    public String C;
    public final ReportTaskResultManager D;
    public volatile boolean E;
    public final C2240171CfM F;
    public PendantBubbleManager G;
    public volatile boolean H;
    public final FragmentActivity a;
    public ResourceMaterial b;
    public final UgAwemeActivitySetting c;
    public C1FPK d;
    public final View e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12747m;
    public boolean n;
    public List<Integer> o;
    public C1139960ff5 p;
    public String q;
    public String r;
    public InterfaceC2310731FQe s;

    /* renamed from: t, reason: collision with root package name */
    public final C1FQ9 f12748t;
    public final C1FPV u;
    public C2184391AUg v;
    public final PendantStateManager w;
    public boolean x;
    public boolean y;
    public ITask z;
    public static boolean I = true;
    public static final List<String> L = new ArrayList();

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    @Override // X.C1FQA
    public final C1FPK LIZLLL() {
        return this.d;
    }

    @Override // X.C1FQA
    public final ResourceMaterial LJIJI() {
        return this.b;
    }

    @Override // X.C1FQA
    public final UgAwemeActivitySetting LJJIIJ() {
        return this.c;
    }

    public final String LJJIJ() {
        if (LJJIJLIJ()) {
            return "homepage_follow";
        }
        return "homepage_hot";
    }

    @Override // X.C1FQA
    public final boolean LIZJ() {
        View content;
        C1FPK c1fpk = this.d;
        if (c1fpk == null || (content = c1fpk.getContent()) == null || content.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1106390emw
    public final boolean LJ() {
        TimingTask timingTask;
        Boolean finishAll;
        ResourceMaterial resourceMaterial = this.b;
        if (resourceMaterial != null && (timingTask = resourceMaterial.getTimingTask()) != null && (finishAll = timingTask.getFinishAll()) != null) {
            return finishAll.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC1106390emw
    public final void LJIIZILJ() {
        ResourceMaterial resourceMaterial = this.b;
        if (resourceMaterial != null) {
            MutableLiveData<C1FQS> mutableLiveData = C2310641FPv.LIZ;
            C2310641FPv.LIZLLL(new C1FQ2(resourceMaterial, this.q, this, true));
        }
    }

    public final boolean LJJIL() {
        IPinchViewModel pinchViewModel = FeedPinchService.INSTANCE.getPinchViewModel(this.a, LJJIJ());
        if (pinchViewModel == null) {
            return false;
        }
        boolean zXA0 = pinchViewModel.XA0();
        boolean zEg1 = pinchViewModel.Eg1();
        if (!zXA0 && !zEg1) {
            return false;
        }
        return true;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        CampaignLogger.INSTANCE.d("newpendant", "activity in background");
        if (LJJIIZI(PendantConditionChangeCaller.ON_PAUSE_ONLY_CHECK) && !this.y) {
            this.x = true;
        }
    }

    @Override // X.C1FQA
    public final boolean LIZ() {
        try {
            UgAwemeActivitySetting ugAwemeActivitySetting = this.c;
            if (ugAwemeActivitySetting == null || !ugAwemeActivitySetting.isHighPriority()) {
                return false;
            }
            if (!LJJIJIIJI()) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.pen1.man.uni", "wils", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // X.InterfaceC1106390emw
    public final boolean LJIJJ() {
        ResourceMaterial resourceMaterial = this.b;
        if (resourceMaterial != null && resourceMaterial.getActivityType() == ActivityType.TIME_LIMITED.getType()) {
            MutableLiveData<C1FQS> mutableLiveData = C2310641FPv.LIZ;
            if ((C2310641FPv.LIZ() instanceof C2310681FPz) || (C2310641FPv.LIZ() instanceof TimeLimitedCountDown)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean LJJIJLIJ() {
        IMFPageAbility iMFPageAbility;
        KeyEventDispatcher.Component component = this.a;
        if (!(component instanceof IMainActivity) || ((IMainActivity) component).getCurFragment() == null || !(((IMainActivity) this.a).getCurFragment() instanceof InterfaceC2209291BSa) || (iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility()) == null) {
            return false;
        }
        return iMFPageAbility.mM();
    }

    public final boolean LJJJJL() {
        IMFPageAbility iMFPageAbility;
        KeyEventDispatcher.Component component = this.a;
        if ((component instanceof IMainActivity) && ((IMainActivity) component).getCurFragment() != null && (((IMainActivity) this.a).getCurFragment() instanceof InterfaceC2209291BSa) && (iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility()) != null && iMFPageAbility.onFeedPage()) {
            return true;
        }
        if (!LJJIJLIJ()) {
            return false;
        }
        return this.j;
    }

    public final void LJJJJZ() {
        ALambdaS881S0100000_50 aLambdaS881S0100000_50 = new ALambdaS881S0100000_50(this, 277);
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            CampaignLogger.INSTANCE.d("newpendant", "tryHideFissionFeedPendant in mainThread");
            aLambdaS881S0100000_50.invoke();
        } else {
            CampaignLogger.INSTANCE.d("newpendant", "tryHideFissionFeedPendant in other thread");
            Task.call(new ACallableS389S0100000_1(aLambdaS881S0100000_50, 20), Task.UI_THREAD_EXECUTOR);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        CampaignLogger.INSTANCE.d("newpendant", "activity in foreground");
        if (!this.y) {
            if (this.n) {
                C1FPK c1fpk = this.d;
                if (c1fpk != null) {
                    c1fpk.LJIJJ(null);
                }
                this.n = false;
            }
            LJI(false, PendantConditionChangeCaller.ON_RESUME);
        }
    }

    @Override // X.InterfaceC1106390emw
    public final int LJII() {
        int iIntValue;
        int i;
        TimingTask timingTask;
        HashMap<String, List<VideoTaskDetail>> videoTaskDetails;
        TimingTask timingTask2;
        Integer completedCount;
        ResourceMaterial resourceMaterial = this.b;
        if (resourceMaterial != null && (timingTask2 = resourceMaterial.getTimingTask()) != null && (completedCount = timingTask2.getCompletedCount()) != null) {
            iIntValue = completedCount.intValue();
        } else {
            iIntValue = 0;
        }
        ResourceMaterial resourceMaterial2 = this.b;
        if (resourceMaterial2 != null && (timingTask = resourceMaterial2.getTimingTask()) != null && (videoTaskDetails = timingTask.getVideoTaskDetails()) != null) {
            loop0: for (Map.Entry<String, List<VideoTaskDetail>> entry : videoTaskDetails.entrySet()) {
                String key = entry.getKey();
                List<VideoTaskDetail> value = entry.getValue();
                if (C1149970fvE.LIZ(key) && value != null) {
                    i = 0;
                    for (Object obj : value) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        if (!((VideoTaskDetail) obj).getHasDone()) {
                            break loop0;
                        }
                        i = i2;
                    }
                }
            }
            i = -1;
        } else {
            i = -1;
        }
        if (iIntValue != i && i != -1) {
            CampaignLogger.INSTANCE.e("PendantTaskFloatManager", "completedCount与nextTaskIndex不匹配！");
            return -2;
        }
        return iIntValue;
    }

    @Override // X.InterfaceC1106390emw
    public final void LJIILL() {
        ResourceMaterial resourceMaterial;
        CapsuleContent capsuleContent;
        ProgressBar progressBar;
        String firstShowBubbleText;
        CampaignLogger.INSTANCE.i("newpendant", "showFirstStartBubble: ");
        String activityId = this.q;
        Keva keva = C1149970fvE.LIZ;
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Keva keva2 = C1149970fvE.LIZ;
        if (!keva2.getBoolean(C1149970fvE.LIZIZ(activityId, "first_start"), false)) {
            MutableLiveData<C1FQS> mutableLiveData = C2310641FPv.LIZ;
            if ((C2310641FPv.LIZ() instanceof C1FQ3) && (resourceMaterial = this.b) != null && (capsuleContent = resourceMaterial.getCapsuleContent()) != null && (progressBar = capsuleContent.getProgressBar()) != null && (firstShowBubbleText = progressBar.getFirstShowBubbleText()) != null) {
                LIZIZ(firstShowBubbleText);
                String activityId2 = this.q;
                Intrinsics.checkNotNullParameter(activityId2, "activityId");
                keva2.storeBoolean(C1149970fvE.LIZIZ(activityId2, "first_start"), true);
            }
        }
    }

    @Override // X.InterfaceC1106390emw
    public final void LJJI() {
        ResourceMaterial resourceMaterial;
        CapsuleContent capsuleContent;
        ProgressBar progressBar;
        String processPauseBubbleText;
        String activityId = this.q;
        Keva keva = C1149970fvE.LIZ;
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Keva keva2 = C1149970fvE.LIZ;
        if (!keva2.getBoolean(C1149970fvE.LIZIZ(activityId, "first_pause"), false)) {
            MutableLiveData<C1FQS> mutableLiveData = C2310641FPv.LIZ;
            if ((C2310641FPv.LIZ() instanceof C1FQ3) && (resourceMaterial = this.b) != null && (capsuleContent = resourceMaterial.getCapsuleContent()) != null && (progressBar = capsuleContent.getProgressBar()) != null && (processPauseBubbleText = progressBar.getProcessPauseBubbleText()) != null) {
                LIZIZ(processPauseBubbleText);
                String activityId2 = this.q;
                Intrinsics.checkNotNullParameter(activityId2, "activityId");
                keva2.storeBoolean(C1149970fvE.LIZIZ(activityId2, "first_pause"), true);
            }
        }
    }

    public final void LJJJJJ() {
        Integer numValueOf;
        this.x = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResourceChange-");
        C1FPK c1fpk = this.d;
        Boolean boolValueOf = null;
        if (c1fpk != null) {
            numValueOf = Integer.valueOf(c1fpk.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" - collapse=");
        C1FPK c1fpk2 = this.d;
        if (c1fpk2 != null) {
            boolValueOf = Boolean.valueOf(c1fpk2.getCollapsed());
        }
        sb.append(boolValueOf);
        StringBuilderCache.release(sb);
        new Throwable();
        C1FPK c1fpk3 = this.d;
        if (c1fpk3 != null && c1fpk3.getCollapsed()) {
            C1FPK c1fpk4 = this.d;
            if (c1fpk4 != null) {
                c1fpk4.LJIJJ(new ALambdaS881S0100000_50(this, 275));
                return;
            }
            return;
        }
        LJI(false, PendantConditionChangeCaller.RESOURCE_CHANGE);
    }

    public final void LJJJJLI() {
        C1FPS c1fps;
        try {
            C1FPK c1fpk = this.d;
            if (c1fpk != null && (c1fps = c1fpk.s) != null && c1fps.LJIIJ()) {
                if (this.x) {
                    this.x = false;
                    String str = C2310571FPo.LIZ;
                    C2310571FPo.LJII(this.c, this.a, LJJIJ(), this.b, this.u, this.d);
                }
                if (this.d != null && I) {
                    MutableLiveData<C1FQS> mutableLiveData = C2310641FPv.LIZ;
                    if (C2310641FPv.LIZ() != null) {
                        LJJJI();
                    }
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.spe.pen1.man.uni", "s", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.C1FQA
    public final void LJIL() {
        Pair<Float, Float> pair;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.e("newpendant", "UniversalPendantManager onReplaceManager()", new Throwable("pendant disappear"));
        C1FPK c1fpk = this.d;
        if (c1fpk != null) {
            float translationY = c1fpk.getTranslationY();
            if (!c1fpk.getAttachToEdgeLeft() && c1fpk.getCollapsed()) {
                pair = TuplesKt.to(Float.valueOf(c1fpk.getX() - C1141140fgz.LIZ()), Float.valueOf(translationY));
            } else {
                pair = TuplesKt.to(Float.valueOf(c1fpk.getX()), Float.valueOf(translationY));
            }
            C2240181CfN.LIZ = pair;
            C2240181CfN.LIZJ = c1fpk.getAttachToEdgeLeft();
            View view = this.e;
            if (view instanceof FrameLayout) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) view, c1fpk);
                campaignLogger.w("newpendant", "detachFromParent success.");
            } else {
                campaignLogger.w("newpendant", "detachFromParent failed. parent is not FrameLayout.");
            }
        } else {
            campaignLogger.w("newpendant", "detachFromParent failed. pendant view is null");
        }
        this.f12747m = true;
        this.d = null;
        MutableLiveData<C1FQS> mutableLiveData = C2310641FPv.LIZ;
        C2310641FPv.LIZ.getValue();
        ((ArrayList) C2310641FPv.LIZIZ).clear();
        C2310641FPv.LIZLLL.clear();
        C2310481FPf.LIZIZ.clear();
        MultiResourcesSelector multiResourcesSelector = C2310481FPf.LIZ;
        if (multiResourcesSelector != null) {
            campaignLogger.i("selector", "clear，observable?.dispose()");
            ((HandlerThread) multiResourcesSelector.LJ.getValue()).quit();
        }
        EventBusWrapper.unregister(this);
        Reason reason = C1108560eqR.LIZ;
        C1108560eqR.LIZ(Reason.NO_ACTIVITY_SETTINGS);
    }

    public final boolean LJJIJIIJI() {
        Long startTime;
        long jLongValue;
        try {
            UgAwemeActivitySetting ugAwemeActivitySetting = this.c;
            Long endTime = null;
            if (ugAwemeActivitySetting != null) {
                startTime = ugAwemeActivitySetting.getStartTime();
            } else {
                startTime = null;
            }
            UgAwemeActivitySetting ugAwemeActivitySetting2 = this.c;
            if (ugAwemeActivitySetting2 != null) {
                endTime = ugAwemeActivitySetting2.getEndTime();
            }
            boolean zLIZ = SpecActUtilImpl.LIZIZ().LIZ(startTime, endTime, "活动挂件");
            long serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("是否在活动周期内?:");
            sb.append(zLIZ);
            sb.append(" 当前时间戳 ");
            sb.append(C0HHY.LIZ(serverTime));
            sb.append(" startTime: ");
            long jLongValue2 = 0;
            if (startTime == null) {
                jLongValue = 0;
            } else {
                jLongValue = startTime.longValue();
            }
            sb.append(C0HHY.LIZ(jLongValue));
            sb.append(" endTime: ");
            if (endTime != null) {
                jLongValue2 = endTime.longValue();
            }
            sb.append(C0HHY.LIZ(jLongValue2));
            campaignLogger.d("newpendant", StringBuilderCache.release(sb));
            return zLIZ;
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.pen1.man.uni", "inti", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("UniversalPendantManager shouldShowFissionFeedPendant: ");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            sb2.append(Unit.INSTANCE);
            campaignLogger2.d("newpendant", StringBuilderCache.release(sb2));
            return false;
        }
    }

    public final boolean LJJJJLL() {
        boolean z;
        Boolean boolValueOf;
        VideoTaskDetail videoTaskDetail;
        String secretToken;
        List<ITask> listLIZIZ;
        ReportTaskResultManager reportTaskResultManager;
        VideoTaskDetail videoTaskDetail2 = this.A;
        boolean z2 = false;
        if (videoTaskDetail2 == null || videoTaskDetail2.getHasDone() || (videoTaskDetail = this.A) == null || (secretToken = videoTaskDetail.getSecretToken()) == null || !StringUtilsKt.isNonNullOrEmpty(secretToken) || (((listLIZIZ = TaskServiceImpl.LJJII().LIZIZ("pendant_watch_video")) != null && !listLIZIZ.isEmpty()) || ((reportTaskResultManager = this.D) != null && reportTaskResultManager.LJ))) {
            z = false;
        } else {
            z = true;
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("taskDetail?.hasDone = ");
        VideoTaskDetail videoTaskDetail3 = this.A;
        Boolean boolValueOf2 = null;
        if (videoTaskDetail3 != null) {
            boolValueOf = Boolean.valueOf(videoTaskDetail3.getHasDone());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(", 当前有正在执行的看视频任务：");
        List<ITask> listLIZIZ2 = TaskServiceImpl.LJJII().LIZIZ("pendant_watch_video");
        if (listLIZIZ2 == null || listLIZIZ2.isEmpty()) {
            z2 = true;
        }
        sb.append(!z2);
        sb.append("，reportManager = ");
        sb.append(this.D);
        sb.append("reportManager?.inReportProcess = ");
        ReportTaskResultManager reportTaskResultManager2 = this.D;
        if (reportTaskResultManager2 != null) {
            boolValueOf2 = Boolean.valueOf(reportTaskResultManager2.LJ);
        }
        sb.append(boolValueOf2);
        campaignLogger.i("PendantTaskFloatManager", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("startTaskCheck() -> ");
        sb2.append(z);
        campaignLogger.i("PendantTaskFloatManager", StringBuilderCache.release(sb2));
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00d3  */
    @Override // X.InterfaceC1106390emw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF() {
        /*
            Method dump skipped, instructions count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.specact.pendant.manager.UniversalPendantManager.LJFF():void");
    }

    @Override // X.InterfaceC1106390emw
    public final boolean LJJII() {
        TimingTask timingTask;
        HashMap<String, List<VideoTaskDetail>> videoTaskDetails;
        Integer numValueOf;
        String strSubstring;
        String strSubstring2;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.d("PendantTaskFloatManager", "hasNextTask: start invoke");
        if (LJJIII() && !this.E) {
            ResourceMaterial resourceMaterial = this.b;
            if (resourceMaterial != null && (timingTask = resourceMaterial.getTimingTask()) != null && timingTask.getHasVideoTask() && (videoTaskDetails = timingTask.getVideoTaskDetails()) != null && !videoTaskDetails.isEmpty()) {
                for (Map.Entry<String, List<VideoTaskDetail>> entry : timingTask.getVideoTaskDetails().entrySet()) {
                    String key = entry.getKey();
                    List<VideoTaskDetail> value = entry.getValue();
                    CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("hasNextTask: key = ");
                    sb.append(key);
                    sb.append(", taskDetails?.size = ");
                    if (value != null) {
                        numValueOf = Integer.valueOf(value.size());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    campaignLogger2.d("PendantTaskFloatManager", StringBuilderCache.release(sb));
                    if (C1149970fvE.LIZ(key) && value != null) {
                        int i = 0;
                        for (Object obj : value) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            VideoTaskDetail videoTaskDetail = (VideoTaskDetail) obj;
                            CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("hasNextTask: 遍历，key = ");
                            sb2.append(key);
                            sb2.append(", index = ");
                            sb2.append(i);
                            sb2.append(", hasDone = ");
                            sb2.append(videoTaskDetail.getHasDone());
                            sb2.append(" task = ");
                            String secretToken = videoTaskDetail.getSecretToken();
                            if (secretToken != null) {
                                strSubstring = secretToken.substring(0, 20);
                                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            } else {
                                strSubstring = null;
                            }
                            sb2.append(strSubstring);
                            campaignLogger3.d("PendantTaskFloatManager", StringBuilderCache.release(sb2));
                            if (!videoTaskDetail.getHasDone()) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("hasNextTask: 找到下个未执行任务，key = ");
                                sb3.append(key);
                                sb3.append(", index = ");
                                sb3.append(i);
                                sb3.append(", task = ");
                                String secretToken2 = videoTaskDetail.getSecretToken();
                                if (secretToken2 != null) {
                                    strSubstring2 = secretToken2.substring(0, 20);
                                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                                } else {
                                    strSubstring2 = null;
                                }
                                sb3.append(strSubstring2);
                                campaignLogger3.d("PendantTaskFloatManager", StringBuilderCache.release(sb3));
                                Integer completedCount = timingTask.getCompletedCount();
                                if (completedCount == null || i != completedCount.intValue()) {
                                    campaignLogger3.e("PendantTaskFloatManager", "出现异常！找到的Task index与completedCount不匹配！");
                                }
                                this.A = videoTaskDetail;
                                this.B = i;
                                if (key == null) {
                                    key = "";
                                }
                                this.C = key;
                                return true;
                            }
                            i = i2;
                        }
                    }
                }
            }
            CampaignLogger.INSTANCE.d("PendantTaskFloatManager", "hasNextTask: no task");
            this.A = null;
            this.B = -1;
            return false;
        }
        campaignLogger.d("PendantTaskFloatManager", "hasNextTask: has no task, !shouldTiming() || stopTimingTaskBySync");
        return false;
    }

    @Override // X.InterfaceC1106390emw
    public final boolean LJJIII() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean zAreEqual;
        TimingTask timingTask;
        TimingTask timingTask2;
        boolean z5 = false;
        if (((Number) VideoTaskTimingSettings.LIZ.getValue()).intValue() == 0) {
            return false;
        }
        boolean zIsLogin = AccountProxyService.userService().isLogin();
        boolean zLIZJ = LIZJ();
        ResourceMaterial resourceMaterial = this.b;
        if (resourceMaterial != null && !resourceMaterial.getVisible()) {
            z = true;
        } else {
            z = false;
        }
        boolean z6 = !z;
        MutableLiveData<C1FQS> mutableLiveData = C2310641FPv.LIZ;
        MutableLiveData<C1FQS> mutableLiveData2 = C2310641FPv.LIZ;
        if (!(mutableLiveData2.getValue() instanceof TimeLimitedCountDown) && !(mutableLiveData2.getValue() instanceof C2310681FPz)) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean z7 = !z2;
        List<ITask> listLIZIZ = TaskServiceImpl.LJJII().LIZIZ("watch_video");
        if (listLIZIZ != null && !listLIZIZ.isEmpty()) {
            z3 = false;
        } else {
            z3 = true;
        }
        ResourceMaterial resourceMaterial2 = this.b;
        if (resourceMaterial2 != null && (timingTask2 = resourceMaterial2.getTimingTask()) != null && timingTask2.getHasVideoTask()) {
            z4 = true;
        } else {
            z4 = false;
        }
        ResourceMaterial resourceMaterial3 = this.b;
        if (resourceMaterial3 != null && (timingTask = resourceMaterial3.getTimingTask()) != null) {
            zAreEqual = Intrinsics.areEqual(timingTask.getFinishAll(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        boolean z8 = !zAreEqual;
        boolean z9 = !this.E;
        if (zIsLogin && zLIZJ && z6 && z7 && z3 && z4 && z8 && z9) {
            z5 = true;
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("login = ");
        sb.append(zIsLogin);
        sb.append(", pendantVisible = ");
        sb.append(zLIZJ);
        sb.append(", currentResourceVisible = ");
        sb.append(z6);
        sb.append(", nonTimeLimitedState = ");
        sb.append(z7);
        sb.append(", notWatchVideoTask = ");
        sb.append(z3);
        sb.append(", hasVideoTask = ");
        sb.append(z4);
        sb.append(", notFinishAll = ");
        sb.append(z8);
        sb.append(", notStopBySync = ");
        sb.append(z9);
        campaignLogger.i("PendantTaskFloatManager", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("shouldTiming: ");
        sb2.append(z5);
        campaignLogger.i("PendantTaskFloatManager", StringBuilderCache.release(sb2));
        return z5;
    }

    public final void LJJJI() {
        int i;
        String str = C2310571FPo.LIZ;
        C2310571FPo.LJI(true, false, this.c, this.a, LJJIJ(), this.b, this.u, this.d, this.s);
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pendant first show: current material = ");
        sb.append(this.b);
        campaignLogger.d("newpendant", StringBuilderCache.release(sb));
        I = false;
        C1FPK c1fpk = this.d;
        if (c1fpk != null && c1fpk.getTimeLimitState()) {
            i = 1;
        } else {
            i = 0;
        }
        String actId = this.q;
        UgAwemeActivitySetting ugAwemeActivitySetting = this.c;
        Intrinsics.checkNotNullParameter(actId, "actId");
        boolean zLIZIZ = C2310571FPo.LIZIZ(ugAwemeActivitySetting);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("act_id", actId);
        eventMapBuilderNewBuilder.appendParam("if_temp", i);
        eventMapBuilderNewBuilder.appendParam("is_in_activity_time", Boolean.valueOf(zLIZIZ));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_pendant_first_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.specact.pendant.manager.PendantMobHelper", "com.ss.android.ugc.aweme.specact.pendant.manager.PendantMobHelper", "mobPendantFirstShowEvent", "(Ljava/lang/String;ILcom/ss/android/ugc/aweme/global/config/settings/pojo/UgAwemeActivitySetting;)V", "0");
        C2184391AUg c2184391AUg = this.v;
        if (c2184391AUg != null && c2184391AUg.LIZ()) {
            campaignLogger.w("newpendant", "挂件第一次展示记录：处于豁免周期中，不记录展示事件");
            return;
        }
        campaignLogger.d("newpendant", "挂件第一次展示记录：不处于豁免周期中");
        C2310591FPq c2310591FPq = C19920412q7.LIZ;
        String actId2 = this.r;
        c2310591FPq.getClass();
        Intrinsics.checkNotNullParameter(actId2, "actId");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("recordPendantShow: actId=");
        sb2.append(actId2);
        campaignLogger.d("FissionSPManager", StringBuilderCache.release(sb2));
        long jLIZ = C2310591FPq.LIZ();
        Keva kevaLJIILIIL = c2310591FPq.LJIILIIL(actId2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("recordPendantShow: cl=");
        long j = jLIZ / 1000;
        sb3.append(C1149970fvE.LIZLLL(j));
        sb3.append(", keva.getLong(LATEST_CONTINUOUS_SHOW_DAY_END) = ");
        sb3.append(kevaLJIILIIL.getLong("latest_continuous_show_day_end", -1L));
        campaignLogger.d("FissionSPManager", StringBuilderCache.release(sb3));
        if (jLIZ - kevaLJIILIIL.getLong("latest_continuous_show_day_end", -1L) > 86400000) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("recordPendantShow: 不连续，重新记录开始和结束时间，cl = ");
            sb4.append(C1149970fvE.LIZLLL(j));
            campaignLogger.d("FissionSPManager", StringBuilderCache.release(sb4));
            kevaLJIILIIL.storeLong("latest_continuous_show_day_start", jLIZ);
            kevaLJIILIIL.storeLong("latest_continuous_show_day_end", jLIZ);
            return;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("recordPendantShow: 连续，更新结束时间，cl = ");
        sb5.append(C1149970fvE.LIZLLL(j));
        campaignLogger.d("FissionSPManager", StringBuilderCache.release(sb5));
        kevaLJIILIIL.storeLong("latest_continuous_show_day_end", jLIZ);
    }

    @Override // X.InterfaceC1106390emw
    public final void LJJIFFI(double d) {
        LJIIL((float) d);
    }

    @Override // X.C1FQA
    public final void LJIIIIZZ(boolean z) {
        if (this.i != z) {
            this.i = z;
            LJI(false, PendantConditionChangeCaller.LIVE_SKY_SHOWING_CHANGE);
        }
    }

    @Override // X.InterfaceC1106390emw
    public final void LJIIJJI(InterfaceC1102410egW task) {
        Intrinsics.checkNotNullParameter(task, "task");
        ReportTaskResultManager reportTaskResultManager = this.D;
        if (reportTaskResultManager != null) {
            String strLIZJ = task.LJII().LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            reportTaskResultManager.LJFF(this, strLIZJ, false, false);
        }
    }

    @Override // X.InterfaceC1106390emw
    public final void LJIILIIL(final Function0<Unit> actionBlock) {
        Intrinsics.checkNotNullParameter(actionBlock, "actionBlock");
        ResourceMaterial resourceMaterial = this.b;
        if (resourceMaterial != null) {
            LJJIIJZLJL(resourceMaterial, new C2310561FPn() { // from class: X.1FQW
                @Override // X.C2310561FPn
                public final LottieStruct LIZ(ResourceMaterial resourceMaterial2) {
                    Intrinsics.checkNotNullParameter(resourceMaterial2, "resourceMaterial");
                    return resourceMaterial2.getCapsuleChangeLottie();
                }
            }, new Runnable() { // from class: X.0JbQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    actionBlock.invoke();
                }
            });
        }
    }

    @Override // X.InterfaceC1106390emw
    public final void LJIJ(InterfaceC1102410egW interfaceC1102410egW) {
        ResourceMaterial resourceMaterial;
        if (interfaceC1102410egW != null && (resourceMaterial = this.b) != null) {
            MutableLiveData<C1FQS> mutableLiveData = C2310641FPv.LIZ;
            C2310641FPv.LIZLLL(new C1FQ3(resourceMaterial, this.q, interfaceC1102410egW, this, this));
        }
    }

    public final boolean LJJIJIIJIL(Aweme aweme) {
        if (aweme == null) {
            aweme = C2002107m4.al1(this.a);
        }
        if (aweme == null || !C1975207hj.LIZ(aweme)) {
            return false;
        }
        if (CommonAdDataBaseUtils.LJJJJL(aweme) && !CommonAdDataBaseUtils.LJJJJLI(aweme)) {
            return false;
        }
        return true;
    }

    @Override // X.C1FQA
    public final void LJIILJJIL(final FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            CampaignLogger.INSTANCE.d("newpendant", "context 为空");
        } else {
            Task.callInBackground(new ACallableS141S0200000_50(this, fragmentActivity, 6)).continueWith(new Continuation() { // from class: X.1FPe
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    List<Integer> expandedPendantFrameList;
                    List<Integer> foldedPendantFrameList;
                    List<String> capsuleColor;
                    int i;
                    List<String> bigPngFragmentsUrls;
                    List<String> smallPngFragmentsUrls;
                    List<UrlModel> resourceUrl;
                    Integer numValueOf;
                    UgNewFeedPendant newFeedPendant;
                    UgNewFeedPendant newFeedPendant2;
                    UgNewFeedPendant newFeedPendant3;
                    List<UrlModel> resourceUrl2;
                    Integer numValueOf2;
                    UgNewFeedPendant newFeedPendant4;
                    String lottieFileMd5;
                    List<String> lottieFileZip;
                    UgNewFeedPendant newFeedPendant5;
                    UgNewFeedPendant newFeedPendant6;
                    UgNewFeedPendant newFeedPendant7;
                    UgNewFeedPendant newFeedPendant8;
                    FragmentActivity fragmentActivity2;
                    IIMService iIMServiceCreateIIMServicebyMonsterPlugin;
                    Pair<Float, Float> pair;
                    Resources resources;
                    DisplayMetrics displayMetrics;
                    UgAwemeActivitySetting ugAwemeActivitySetting;
                    UgNewFeedPendant newFeedPendant9;
                    UgAwemeActivitySetting ugAwemeActivitySetting2;
                    UgNewFeedPendant newFeedPendant10;
                    UgNewFeedPendant newFeedPendant11;
                    Boolean bool = (Boolean) task.getResult();
                    if (this.a.f12747m) {
                        CampaignLogger.INSTANCE.w("newpendant", "init after replaced");
                        return null;
                    }
                    if (!bool.booleanValue()) {
                        return null;
                    }
                    C1FPY c1fpy = new C1FPY();
                    ALambdaS575S0200000_50 aLambdaS575S0200000_50 = new ALambdaS575S0200000_50(this.a, fragmentActivity, 57);
                    ALambdaS881S0100000_50 aLambdaS881S0100000_50 = new ALambdaS881S0100000_50(this.a, 280);
                    ALambdaS881S0100000_50 aLambdaS881S0100000_502 = new ALambdaS881S0100000_50(this.a, 279);
                    ALambdaS575S0200000_50 aLambdaS575S0200000_502 = new ALambdaS575S0200000_50(this.a, fragmentActivity, 58);
                    ALambdaS881S0100000_50 aLambdaS881S0100000_503 = new ALambdaS881S0100000_50(this.a, 281);
                    try {
                        UgAwemeActivitySetting ugAwemeActivitySetting3 = this.a.c;
                        if (ugAwemeActivitySetting3 != null && (newFeedPendant11 = ugAwemeActivitySetting3.getNewFeedPendant()) != null) {
                            expandedPendantFrameList = newFeedPendant11.getExpandedPendantFrameList();
                        } else {
                            expandedPendantFrameList = null;
                        }
                    } catch (NullValueException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.pen1.man.UniversalPendantManager$tryShowFissionFeedPendant$2", "the2", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                        expandedPendantFrameList = null;
                    }
                    try {
                        ugAwemeActivitySetting2 = this.a.c;
                    } catch (NullValueException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.spe.pen1.man.UniversalPendantManager$tryShowFissionFeedPendant$2", "the2", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                    }
                    if (ugAwemeActivitySetting2 != null && (newFeedPendant10 = ugAwemeActivitySetting2.getNewFeedPendant()) != null) {
                        foldedPendantFrameList = newFeedPendant10.getFoldedPendantFrameList();
                    } else {
                        foldedPendantFrameList = null;
                    }
                    UniversalPendantManager universalPendantManager = this.a;
                    c1fpy.LIZ = universalPendantManager.l;
                    c1fpy.LIZIZ = aLambdaS575S0200000_50;
                    c1fpy.LIZJ = aLambdaS881S0100000_50;
                    c1fpy.LIZLLL = aLambdaS575S0200000_502;
                    c1fpy.LJ = aLambdaS881S0100000_503;
                    c1fpy.LJFF = expandedPendantFrameList;
                    c1fpy.LJI = foldedPendantFrameList;
                    c1fpy.LJIIIIZZ = aLambdaS881S0100000_502;
                    try {
                        ugAwemeActivitySetting = universalPendantManager.c;
                    } catch (NullValueException e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.spe.pen1.man.UniversalPendantManager$tryShowFissionFeedPendant$2", "the2", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                    }
                    if (ugAwemeActivitySetting != null && (newFeedPendant9 = ugAwemeActivitySetting.getNewFeedPendant()) != null) {
                        capsuleColor = newFeedPendant9.getCapsuleColor();
                    } else {
                        capsuleColor = null;
                    }
                    c1fpy.LJII = capsuleColor;
                    C1FPX c1fpx = new C1FPX(c1fpy);
                    UniversalPendantManager universalPendantManager2 = this.a;
                    UniversalPendantManager universalPendantManager3 = this.a;
                    universalPendantManager2.d = new C1FPK(universalPendantManager3.h, c1fpx, fragmentActivity, universalPendantManager3.a);
                    C1FPK mUniversalPendantView = this.a.d;
                    Intrinsics.checkNotNull(mUniversalPendantView);
                    Intrinsics.checkNotNullParameter(mUniversalPendantView, "mUniversalPendantView");
                    C1758070vk2 c1758070vk2 = new C1758070vk2(0);
                    Context context = mUniversalPendantView.getContext();
                    if (context != null && (resources = context.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
                        float statusBarHeight = UIUtils.getStatusBarHeight(context);
                        if (displayMetrics.widthPixels > 720 && displayMetrics.heightPixels > 1280) {
                            c1758070vk2.LIZ = UIUtils.dip2Px(context, 64.0f) + statusBarHeight;
                            c1758070vk2.LIZIZ = displayMetrics.heightPixels - UIUtils.dip2Px(context, 300.0f);
                            c1758070vk2.LIZJ = statusBarHeight + UIUtils.dip2Px(context, 64.0f);
                            c1758070vk2.LIZLLL = displayMetrics.heightPixels - UIUtils.dip2Px(context, 395.0f);
                        } else {
                            c1758070vk2.LIZ = UIUtils.dip2Px(context, 54.0f) + statusBarHeight;
                            c1758070vk2.LIZIZ = displayMetrics.heightPixels - UIUtils.dip2Px(context, 260.0f);
                            c1758070vk2.LIZJ = statusBarHeight + UIUtils.dip2Px(context, 54.0f);
                            c1758070vk2.LIZLLL = displayMetrics.heightPixels - UIUtils.dip2Px(context, 400.0f);
                        }
                    }
                    C1108150epm c1108150epm = new C1108150epm(mUniversalPendantView);
                    C1130450fPk c1130450fPk = c1108150epm.LIZ;
                    c1130450fPk.LJJII = 200L;
                    c1130450fPk.LJJ = 2;
                    c1130450fPk.LJIIJ = true;
                    float f = c1758070vk2.LIZ;
                    float f2 = c1758070vk2.LIZIZ;
                    c1130450fPk.LJIILJJIL = f;
                    c1130450fPk.LJIILL = f2;
                    c1130450fPk.LJI = 0.0f;
                    c1130450fPk.LJII = 0.0f;
                    c1130450fPk.LJIIJJI = true;
                    float f3 = c1758070vk2.LIZJ;
                    float f4 = c1758070vk2.LIZLLL;
                    c1130450fPk.LJIILLIIL = f3;
                    c1130450fPk.LJIIZILJ = f4;
                    c1130450fPk.LJIIL = false;
                    c1130450fPk.LJIILIIL = false;
                    c1130450fPk.LJIL = true;
                    c1108150epm.LIZ.LJJIII = PendantCanDrag.LIZ();
                    boolean zLIZ = PendantCanDrag.LIZ();
                    C1130450fPk c1130450fPk2 = c1108150epm.LIZ;
                    c1130450fPk2.LJJIIJ = zLIZ;
                    c1108150epm.LIZIZ.setFloatViewConfig(c1130450fPk2);
                    final UniversalPendantManager universalPendantManager4 = this.a;
                    final C1FPK c1fpk = universalPendantManager4.d;
                    if (c1fpk != null) {
                        if (PendantAnimationFixAb.LIZ()) {
                            c1fpk.setVisibility(8);
                        }
                        c1fpk.setListener(new InterfaceC1102104Cq() { // from class: X.0fgx
                            @Override // X.InterfaceC1102104Cq
                            public final void LJIIL(float f5, float f6) {
                            }

                            @Override // X.InterfaceC1102104Cq
                            public final int LIZ() {
                                if (universalPendantManager4.d == null || c1fpk.getAttachToEdgeLeft() || PendantCanDrag.LIZLLL || !((Boolean) PendantCanDrag.LIZIZ.getValue()).booleanValue()) {
                                    return 0;
                                }
                                return C1141140fgz.LIZ();
                            }

                            @Override // X.InterfaceC1102104Cq
                            public final boolean LIZIZ(FloatViewLayout view) {
                                Intrinsics.checkNotNullParameter(view, "view");
                                return false;
                            }

                            @Override // X.InterfaceC1102104Cq
                            public final void LJII(FloatViewLayout view) {
                                Intrinsics.checkNotNullParameter(view, "view");
                            }

                            @Override // X.InterfaceC1102104Cq
                            public final int LJIIIIZZ(Pair<Float, Float> pair2) {
                                Intrinsics.checkNotNullParameter(pair2, "pair");
                                return 0;
                            }

                            @Override // X.InterfaceC1102104Cq
                            public final void LJIIJJI(FloatViewLayout view) {
                                Intrinsics.checkNotNullParameter(view, "view");
                            }

                            @Override // X.InterfaceC1102104Cq
                            public final void LJIILLIIL(FloatViewLayout view) {
                                Intrinsics.checkNotNullParameter(view, "view");
                            }

                            @Override // X.InterfaceC1102104Cq
                            public final void LJIIIZ(boolean z, FloatViewLayout view, MotionEvent event) {
                                Intrinsics.checkNotNullParameter(view, "view");
                                Intrinsics.checkNotNullParameter(event, "event");
                            }

                            @Override // X.InterfaceC1102104Cq
                            public final ValueAnimator LJIJ(FloatViewLayout view, Pair<Float, Float> finalPos, Function1<? super Integer, Unit> function) {
                                char c;
                                String aid;
                                int iIntValue;
                                int width;
                                Intrinsics.checkNotNullParameter(view, "view");
                                Intrinsics.checkNotNullParameter(finalPos, "finalPos");
                                Intrinsics.checkNotNullParameter(function, "function");
                                CampaignLogger.INSTANCE.d("why", "onRelease() called with: finalPos = [" + finalPos + "] + x,y [" + c1fpk.getX() + ", " + c1fpk.getY() + ']');
                                if (finalPos.getFirst().floatValue() == 0.0f) {
                                    c1fpk.setAttachToEdgeLeft(true);
                                } else {
                                    c1fpk.setAttachToEdgeLeft(false);
                                }
                                if (c1fpk.getCollapsed()) {
                                    return null;
                                }
                                if (c1fpk.getX() < (-view.getWidth()) / 2) {
                                    c = 1;
                                } else {
                                    float x = c1fpk.getX();
                                    Intrinsics.checkNotNull(view.getParent(), "null cannot be cast to non-null type android.view.View");
                                    if (x > ((View) r0).getWidth() - (view.getWidth() / 2)) {
                                        c = 2;
                                    } else {
                                        c = 0;
                                    }
                                }
                                Aweme awemeAl1 = C2002107m4.al1(universalPendantManager4.a);
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("enter_from", universalPendantManager4.LJJIJ());
                                if (awemeAl1 != null) {
                                    aid = awemeAl1.getAid();
                                } else {
                                    aid = null;
                                }
                                eventMapBuilderNewBuilder.appendParam("group_id", aid);
                                eventMapBuilderNewBuilder.appendParam("activity_id", universalPendantManager4.q);
                                Integer num = 1;
                                num.intValue();
                                if (c > 0) {
                                    iIntValue = num.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                eventMapBuilderNewBuilder.appendParam("is_fold", iIntValue);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_decoration_drag", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.specact.pendant.manager.UniversalPendantManager", "com.ss.android.ugc.aweme.specact.pendant.manager.UniversalPendantManager$tryShowFissionFeedPendant$2$2$1", "onRelease", "(Lcom/ss/android/ugc/campaign/float_pendant/FloatViewLayout;Lkotlin/Pair;Lkotlin/jvm/functions/Function1;)Landroid/animation/ValueAnimator;", "0");
                                if (c == 0) {
                                    return null;
                                }
                                if (c == 1) {
                                    width = -view.getWidth();
                                } else {
                                    int width2 = view.getWidth();
                                    Object parent = view.getParent();
                                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                                    width = ((View) parent).getWidth() + width2;
                                }
                                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(c1fpk.getX(), width);
                                final C1FPK c1fpk2 = c1fpk;
                                valueAnimatorOfFloat.setDuration(500L);
                                valueAnimatorOfFloat.addUpdateListener(new AUListenerS210S0100000_25(c1fpk2, 2));
                                Intrinsics.checkNotNull(valueAnimatorOfFloat);
                                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0fgy
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationCancel(Animator animator) {
                                        Intrinsics.checkNotNullParameter(animator, "animator");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationRepeat(Animator animator) {
                                        Intrinsics.checkNotNullParameter(animator, "animator");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationStart(Animator animator) {
                                        Intrinsics.checkNotNullParameter(animator, "animator");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animator) {
                                        Intrinsics.checkNotNullParameter(animator, "animator");
                                        if (((Boolean) PendantCanDrag.LIZIZ.getValue()).booleanValue()) {
                                            C1FPK c1fpk3 = c1fpk2;
                                            if (!c1fpk3.getAttachToEdgeLeft() && PendantCanDrag.LIZLLL) {
                                                return;
                                            }
                                            c1fpk3.setCanDrag(false);
                                            C1FPS c1fps = c1fpk3.s;
                                            if (c1fps == null) {
                                                return;
                                            }
                                            c1fps.LIZLLL(false);
                                        }
                                    }
                                });
                                return valueAnimatorOfFloat;
                            }
                        });
                    }
                    UniversalPendantManager universalPendantManager5 = this.a;
                    Activity activity = ViewUtils.getActivity(fragmentActivity);
                    Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    universalPendantManager5.G = new PendantBubbleManager((FragmentActivity) activity);
                    float statusBarHeight2 = UIUtils.getStatusBarHeight(fragmentActivity) + 0.0f;
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    campaignLogger.e("jjjj", "statusBarHeight = " + statusBarHeight2);
                    UniversalPendantManager universalPendantManager6 = this.a;
                    C1FPK c1fpk2 = universalPendantManager6.d;
                    if (c1fpk2 != null) {
                        View view = universalPendantManager6.e;
                        if (view instanceof FrameLayout) {
                            ((ViewGroup) view).addView(c1fpk2);
                            campaignLogger.w("newpendant", "attachToParent success.");
                        } else {
                            campaignLogger.w("newpendant", "attachToParent failed. parent is not FrameLayout.");
                        }
                        if (C2240181CfN.LIZIZ) {
                            C2240181CfN.LIZ = null;
                            C2240181CfN.LIZIZ = false;
                        }
                        if (PendantCanDrag.LIZ() && (pair = C2240181CfN.LIZ) != null) {
                            float fFloatValue = pair.getFirst().floatValue();
                            float fFloatValue2 = pair.getSecond().floatValue();
                            c1fpk2.setX(fFloatValue);
                            c1fpk2.setTranslationY(fFloatValue2);
                            c1fpk2.setAttachToEdgeLeft(C2240181CfN.LIZJ);
                        }
                    } else {
                        campaignLogger.w("newpendant", "attachToParent failed. pendant view is null");
                    }
                    int iPx2dip = UIUtils.px2dip(this.a.a, statusBarHeight2);
                    UniversalPendantManager universalPendantManager7 = this.a;
                    int screenWidth = UIUtils.getScreenWidth(universalPendantManager7.a);
                    if (UIUtils.getScreenHeight(universalPendantManager7.a) > 1280 && screenWidth > 720) {
                        i = 64;
                    } else {
                        i = 54;
                    }
                    int i2 = iPx2dip + i;
                    this.a.getClass();
                    if (C013T.LIZ || (C03AU.LIZ() && C855730Xaq.LIZJ.LIZ(1, "homepage_big_inbox") == 1 && ((iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false)) == null || iIMServiceCreateIIMServicebyMonsterPlugin.getImGlobalPlaneService() == null || !ABImGlobalPlaneExp.LIZ()))) {
                        i2 += 32;
                    }
                    C1FPK c1fpk3 = this.a.d;
                    Intrinsics.checkNotNull(c1fpk3);
                    ViewGroup.LayoutParams layoutParams = c1fpk3.getLayoutParams();
                    if (layoutParams instanceof FrameLayout.LayoutParams) {
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                        layoutParams2.topMargin = (int) UIUtils.dip2Px(this.a.a, i2);
                        layoutParams2.height = -2;
                        layoutParams2.width = -2;
                        C1FPK c1fpk4 = this.a.d;
                        Intrinsics.checkNotNull(c1fpk4);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1fpk4, layoutParams);
                    }
                    C1139960ff5 c1139960ff5 = new C1139960ff5();
                    UniversalPendantManager universalPendantManager8 = this.a;
                    universalPendantManager8.p = c1139960ff5;
                    int i3 = universalPendantManager8.h;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (i3 != 2 && i3 != 3) {
                                campaignLogger.e("newpendant", "下发的挂件类型有问题或者未下发");
                                String str = C2310571FPo.LIZ;
                                UniversalPendantManager universalPendantManager9 = this.a;
                                C2310571FPo.LJ(1, universalPendantManager9.a, universalPendantManager9.q);
                                return null;
                            }
                            UgAwemeActivitySetting ugAwemeActivitySetting4 = universalPendantManager8.c;
                            if (ugAwemeActivitySetting4 != null && (newFeedPendant7 = ugAwemeActivitySetting4.getNewFeedPendant()) != null && newFeedPendant7.isMulti()) {
                                campaignLogger.i("PendantTaskFloatManager", "playable(type=" + this.a.h + ") pendant init");
                                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                                if ((currentActivity instanceof FragmentActivity) && (fragmentActivity2 = (FragmentActivity) currentActivity) != null) {
                                    ((C1103190ehm) ViewModelProviders.of(fragmentActivity2).get(C1103190ehm.class)).a.observe(fragmentActivity2, new C512400JwR(new ALambdaS934S0100000_50(this.a, 231)));
                                } else {
                                    campaignLogger.i("PendantTaskFloatManager", "task observer, (AppMonitor.getCurrentActivity() as? FragmentActivity) == null");
                                }
                                C1103080ehb c1103080ehb = PendantTaskTrigger.Companion;
                                UniversalPendantManager$tryShowFissionFeedPendant$2$5 universalPendantManager$tryShowFissionFeedPendant$2$5 = new UniversalPendantManager$tryShowFissionFeedPendant$2$5(this.a);
                                c1103080ehb.getClass();
                                PendantTaskTrigger.businessCondition = universalPendantManager$tryShowFissionFeedPendant$2$5;
                                UniversalPendantManager universalPendantManager10 = this.a;
                                UgAwemeActivitySetting ugAwemeActivitySetting5 = universalPendantManager10.c;
                                ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25(universalPendantManager10, 326);
                                ALambdaS856S0100000_25 aLambdaS856S0100000_252 = new ALambdaS856S0100000_25(this.a, 327);
                                if (ugAwemeActivitySetting5 == null || (newFeedPendant8 = ugAwemeActivitySetting5.getNewFeedPendant()) == null || newFeedPendant8.getFirstMaterialOrNull() == null) {
                                    return null;
                                }
                                campaignLogger.d("FlowerPendantManager", "initPendantMaterial start");
                                C2310481FPf.LIZ = new MultiResourcesSelector(ugAwemeActivitySetting5, universalPendantManager10, aLambdaS856S0100000_25, aLambdaS856S0100000_252);
                                campaignLogger.i("selector", "initSettings: doInit 3");
                                MultiResourcesSelector multiResourcesSelector = C2310481FPf.LIZ;
                                if (multiResourcesSelector == null) {
                                    return null;
                                }
                                MultiResourcesSelector.LIZ(multiResourcesSelector, false, 7);
                                return null;
                            }
                            campaignLogger.d("newpendant", "UniversalPendantManager init normal playable(type=" + this.a.h + ") pendant");
                            UniversalPendantManager universalPendantManager11 = this.a;
                            Context context2 = fragmentActivity;
                            UgAwemeActivitySetting ugAwemeActivitySetting6 = universalPendantManager11.c;
                            if (ugAwemeActivitySetting6 != null && (newFeedPendant6 = ugAwemeActivitySetting6.getNewFeedPendant()) != null) {
                                lottieFileMd5 = newFeedPendant6.getLottieFileMd5();
                            } else {
                                lottieFileMd5 = null;
                            }
                            UgAwemeActivitySetting ugAwemeActivitySetting7 = this.a.c;
                            if (ugAwemeActivitySetting7 != null && (newFeedPendant5 = ugAwemeActivitySetting7.getNewFeedPendant()) != null) {
                                lottieFileZip = newFeedPendant5.getLottieFileZip();
                            } else {
                                lottieFileZip = null;
                            }
                            universalPendantManager11.LJJJ(context2, c1139960ff5, lottieFileMd5, lottieFileZip, null, null);
                            return null;
                        }
                        try {
                            C1FPH c1fph = new C1FPH();
                            UgAwemeActivitySetting ugAwemeActivitySetting8 = universalPendantManager8.c;
                            if (ugAwemeActivitySetting8 != null && (newFeedPendant4 = ugAwemeActivitySetting8.getNewFeedPendant()) != null) {
                                resourceUrl2 = newFeedPendant4.getResourceUrl();
                                if (resourceUrl2 != null && resourceUrl2.size() == 2) {
                                    campaignLogger.d("newpendant", "执行加载Webp");
                                    c1fph.LJI = resourceUrl2.get(0);
                                    c1fph.LJII = resourceUrl2.get(1);
                                    C1FPK c1fpk5 = this.a.d;
                                    if (c1fpk5 == null) {
                                        return null;
                                    }
                                    c1fpk5.LJ(new C1FPG(c1fph), null);
                                    return null;
                                }
                            } else {
                                resourceUrl2 = null;
                            }
                            String str2 = C2310571FPo.LIZ;
                            UniversalPendantManager universalPendantManager12 = this.a;
                            C2310571FPo.LJ(2, universalPendantManager12.a, universalPendantManager12.q);
                            StringBuilder sb = new StringBuilder("png setting is not match, urlModels.size=");
                            if (resourceUrl2 == null) {
                                numValueOf2 = null;
                            } else {
                                numValueOf2 = Integer.valueOf(resourceUrl2.size());
                            }
                            sb.append(numValueOf2);
                            campaignLogger.e("newpendant", sb.toString());
                            return null;
                        } catch (NullValueException e4) {
                            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.spe.pen1.man.UniversalPendantManager$tryShowFissionFeedPendant$2", "the2", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                            String str3 = C2310571FPo.LIZ;
                            UniversalPendantManager universalPendantManager13 = this.a;
                            C2310571FPo.LJ(2, universalPendantManager13.a, universalPendantManager13.q);
                            CampaignLogger.INSTANCE.e("newpendant", "没有读取到webp相关资源，展示挂件失败");
                            return null;
                        }
                    }
                    try {
                        C1FPH c1fph2 = new C1FPH();
                        UgAwemeActivitySetting ugAwemeActivitySetting9 = universalPendantManager8.c;
                        if (ugAwemeActivitySetting9 != null && (newFeedPendant3 = ugAwemeActivitySetting9.getNewFeedPendant()) != null) {
                            bigPngFragmentsUrls = newFeedPendant3.getBigPngFragmentsUrls();
                        } else {
                            bigPngFragmentsUrls = null;
                        }
                        c1fph2.LJIIIIZZ = bigPngFragmentsUrls;
                        UgAwemeActivitySetting ugAwemeActivitySetting10 = this.a.c;
                        if (ugAwemeActivitySetting10 != null && (newFeedPendant2 = ugAwemeActivitySetting10.getNewFeedPendant()) != null) {
                            smallPngFragmentsUrls = newFeedPendant2.getSmallPngFragmentsUrls();
                        } else {
                            smallPngFragmentsUrls = null;
                        }
                        c1fph2.LJIIIZ = smallPngFragmentsUrls;
                        UgAwemeActivitySetting ugAwemeActivitySetting11 = this.a.c;
                        if (ugAwemeActivitySetting11 != null && (newFeedPendant = ugAwemeActivitySetting11.getNewFeedPendant()) != null) {
                            resourceUrl = newFeedPendant.getResourceUrl();
                            if (resourceUrl != null && resourceUrl.size() == 2) {
                                campaignLogger.d("newpendant", "执行加载图片");
                                c1fph2.LJI = resourceUrl.get(0);
                                c1fph2.LJII = resourceUrl.get(1);
                                C1FPK c1fpk6 = this.a.d;
                                if (c1fpk6 == null) {
                                    return null;
                                }
                                c1fpk6.LJ(new C1FPG(c1fph2), null);
                                return null;
                            }
                        } else {
                            resourceUrl = null;
                        }
                        String str4 = C2310571FPo.LIZ;
                        UniversalPendantManager universalPendantManager14 = this.a;
                        C2310571FPo.LJ(2, universalPendantManager14.a, universalPendantManager14.q);
                        StringBuilder sb2 = new StringBuilder("png setting is not match, urlModels.size=");
                        if (resourceUrl == null) {
                            numValueOf = null;
                        } else {
                            numValueOf = Integer.valueOf(resourceUrl.size());
                        }
                        sb2.append(numValueOf);
                        campaignLogger.e("newpendant", sb2.toString());
                        return null;
                    } catch (NullValueException e5) {
                        CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.spe.pen1.man.UniversalPendantManager$tryShowFissionFeedPendant$2", "the2", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                        String str5 = C2310571FPo.LIZ;
                        UniversalPendantManager universalPendantManager15 = this.a;
                        C2310571FPo.LJ(2, universalPendantManager15.a, universalPendantManager15.q);
                        CampaignLogger.INSTANCE.e("newpendant", "png setting is not match " + e5);
                        return null;
                    }
                }
            }, Task.UI_THREAD_EXECUTOR);
        }
    }

    @Override // X.C1FQA
    public final void LJIILLIIL(boolean z) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UniversalPendantManager setEnable:");
        sb.append(z);
        campaignLogger.d("SpecificActivity", StringBuilderCache.release(sb));
        C1FPK c1fpk = this.d;
        if (c1fpk != null) {
            c1fpk.setPendantDisable(z);
        }
        if (z) {
            LJJJJZ();
        }
    }

    public final boolean LJJIJIL(Aweme aweme) {
        if ((aweme != null || (aweme = C2002107m4.al1(this.a)) != null) && aweme.getAwemeActivity() != null) {
            AwemeActivity awemeActivity = aweme.getAwemeActivity();
            Intrinsics.checkNotNull(awemeActivity);
            if (!TextUtils.isEmpty(awemeActivity.getActivityId())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJJJJI(int i) {
        Long lValueOf;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("key", this.C);
        linkedHashMap.put("index", Integer.valueOf(this.B));
        VideoTaskDetail videoTaskDetail = this.A;
        if (videoTaskDetail != null) {
            lValueOf = Long.valueOf(videoTaskDetail.getVideoDuration());
        } else {
            lValueOf = null;
        }
        linkedHashMap.put("duration", lValueOf);
        C2310611FPs.LIZ(this.a, i, "start_pendant_watch_video_task", linkedHashMap);
    }

    public final void LJJJJIZL(Aweme aweme) {
        String desc;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAwemeChanged, aweme=");
        if (aweme != null) {
            desc = aweme.getDesc();
        } else {
            desc = null;
        }
        sb.append(desc);
        campaignLogger.d("newpendant", StringBuilderCache.release(sb));
        LJI(true, PendantConditionChangeCaller.AWEME_CHANGE);
        if (aweme != null && !LJJIIZI(PendantConditionChangeCaller.AWEME_CHANGE_ONLY_CHECK)) {
            this.x = true;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveTaskEvent(C1103840eip event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZ, "watch_video")) {
            LJI(true, PendantConditionChangeCaller.VIDEO_TASK_CHANGE);
            ITask iTask = this.z;
            if (iTask != null) {
                TaskServiceImpl.LJJII().LJIL(iTask);
            }
        }
    }

    @Override // X.C1FQQ
    public final void LIZIZ(final String str) {
        C1FPK c1fpk;
        final PendantBubbleManager pendantBubbleManager;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("挂件气泡展示 ");
        sb.append(str);
        campaignLogger.d("why", StringBuilderCache.release(sb));
        if (((Boolean) DisableShowBubble.LIZ.getValue()).booleanValue()) {
            campaignLogger.d("why", "已经禁用气泡能力");
            return;
        }
        if (this.d != null && str.length() != 0 && (c1fpk = this.d) != null && (pendantBubbleManager = this.G) != null) {
            final FragmentActivity context = this.a;
            final View content = c1fpk.getContent();
            Intrinsics.checkNotNullExpressionValue(content, "<get-content>(...)");
            Intrinsics.checkNotNullParameter(context, "context");
            ThreadUtils.LIZIZ(new Runnable() { // from class: X.0mR3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (Intrinsics.areEqual(pendantBubbleManager.LIZ.f.getValue(), Boolean.FALSE)) {
                        return;
                    }
                    PendantBubbleManager pendantBubbleManager2 = pendantBubbleManager;
                    DuxPopover duxPopover = pendantBubbleManager2.LIZIZ;
                    if (duxPopover != null) {
                        duxPopover.LJFF();
                        pendantBubbleManager2.LIZIZ = null;
                    }
                    DuxPopover.Builder builder = new DuxPopover.Builder(context);
                    final String str2 = str;
                    final Activity activity = context;
                    builder.LJIJJLI = new InterfaceC1036180cxh() { // from class: X.0enu
                        @Override // X.InterfaceC1036180cxh
                        public final void bubbleShow() {
                            C2310611FPs.LIZ(activity, 0, "pendant_bubble_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushMessage.KEY_CONTENT, str2)));
                        }
                    };
                    builder.setBgColor(C555070Lj4.LIZ(R.color.__res_0x7f0601d2));
                    builder.LJIJ = C555070Lj4.LIZ(R.color.ConstTextInverse);
                    TextView textView = new TextView(context);
                    String str3 = str;
                    textView.setTextColor(-1);
                    textView.setText(str3);
                    float f = 10;
                    float f2 = 4;
                    textView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    builder.setView(textView);
                    builder.setUseDefaultView(false);
                    builder.setAutoDismissDelayMillis(5000L);
                    builder.setOutSideTouchable(false);
                    builder.LJJIJIIJI = TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                    DuxPopover duxPopoverBuild = builder.build();
                    final PendantBubbleManager pendantBubbleManager3 = pendantBubbleManager;
                    pendantBubbleManager3.LIZIZ = duxPopoverBuild;
                    duxPopoverBuild.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.0mR4
                        @Override // android.widget.PopupWindow.OnDismissListener
                        public final void onDismiss() {
                            pendantBubbleManager3.LIZIZ = null;
                        }
                    });
                    duxPopoverBuild.show(content, 48, false, 0.0f, -MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
            });
        }
    }

    @Override // X.InterfaceC1106390emw
    public final void LJIIJ(String capsuleText) {
        String textColor;
        CapsuleContent capsuleContent;
        DefaultContent defaultContent;
        ResourceMaterial resourceMaterial;
        Intrinsics.checkNotNullParameter(capsuleText, "capsuleText");
        ResourceMaterial resourceMaterial2 = this.b;
        if (resourceMaterial2 != null && resourceMaterial2.getActivityType() == ActivityType.NORMAL.getType() && (resourceMaterial = this.b) != null) {
            CampaignLogger.INSTANCE.i("newpendant", "onFinishAll task, set state: NonTimeLimitedNormal");
            MutableLiveData<C1FQS> mutableLiveData = C2310641FPv.LIZ;
            C2310641FPv.LIZLLL(new C1FQ2(resourceMaterial, this.q, this, false));
        }
        MutableLiveData<C1FQS> mutableLiveData2 = C2310641FPv.LIZ;
        MutableLiveData<C1FQS> mutableLiveData3 = C2310641FPv.LIZ;
        if (!(mutableLiveData3.getValue() instanceof TimeLimitedCountDown) && !(mutableLiveData3.getValue() instanceof C2310681FPz)) {
            ResourceMaterial resourceMaterial3 = this.b;
            if (resourceMaterial3 != null && (capsuleContent = resourceMaterial3.getCapsuleContent()) != null && (defaultContent = capsuleContent.getDefaultContent()) != null) {
                textColor = defaultContent.getTextColor();
            } else {
                textColor = null;
            }
            LJJIIZ(capsuleText, null, textColor);
        }
    }

    @Override // X.C1FQQ
    public final void LJIIL(final float f) {
        final C1FPS c1fps;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showProgress() called with: progress = [");
        sb.append(f);
        sb.append(']');
        campaignLogger.d("why", StringBuilderCache.release(sb));
        Lazy lazy = DisableShowProgress.LIZ;
        if (((Boolean) DisableShowProgress.LIZ.getValue()).booleanValue()) {
            campaignLogger.d("why", "已经禁用进度条输出");
            return;
        }
        C1FPK c1fpk = this.d;
        if (c1fpk != null && (c1fps = c1fpk.s) != null) {
            C1149970fvE.LJI(new Runnable() { // from class: X.1FPU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1FPS c1fps2 = c1fps;
                    c1fps2.LIZ(c1fps2.w, f);
                    C1FPS c1fps3 = c1fps;
                    c1fps3.LIZ(c1fps3.x, f);
                    c1fps.n.b.setValue(2);
                    c1fps.l.setVisibility(8);
                }
            });
        }
    }

    public final boolean LJJIJL(Aweme aweme) {
        Lazy lazy = PendantAvoidButton.LIZ;
        if (!((Boolean) PendantAvoidButton.LIZ.getValue()).booleanValue()) {
            return false;
        }
        if ((aweme == null && (aweme = C2002107m4.al1(this.a)) == null) || aweme.getAwemeActivity() == null) {
            return false;
        }
        AwemeActivity awemeActivity = aweme.getAwemeActivity();
        Intrinsics.checkNotNull(awemeActivity);
        if (TextUtils.isEmpty(awemeActivity.getActivityTag())) {
            return false;
        }
        AwemeActivity awemeActivity2 = aweme.getAwemeActivity();
        Intrinsics.checkNotNull(awemeActivity2);
        if (TextUtils.isEmpty(awemeActivity2.getActivityType())) {
            return false;
        }
        return true;
    }

    public static final void LJJJJJL(ResourceMaterial resourceMaterial) {
        TimingTask timingTask;
        HashMap<String, List<VideoTaskDetail>> videoTaskDetails;
        Integer completedCount;
        String strSubstring;
        if (resourceMaterial != null && (timingTask = resourceMaterial.getTimingTask()) != null && (videoTaskDetails = timingTask.getVideoTaskDetails()) != null) {
            for (Map.Entry<String, List<VideoTaskDetail>> entry : videoTaskDetails.entrySet()) {
                String key = entry.getKey();
                List<VideoTaskDetail> value = entry.getValue();
                if (value != null) {
                    int i = 0;
                    for (Object obj : value) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        VideoTaskDetail videoTaskDetail = (VideoTaskDetail) obj;
                        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("key = ");
                        sb.append(key);
                        sb.append(", index = ");
                        sb.append(i);
                        sb.append(", hasDone = ");
                        sb.append(videoTaskDetail.getHasDone());
                        sb.append(", completedCount = ");
                        TimingTask timingTask2 = resourceMaterial.getTimingTask();
                        Boolean finishAll = null;
                        if (timingTask2 != null) {
                            completedCount = timingTask2.getCompletedCount();
                        } else {
                            completedCount = null;
                        }
                        sb.append(completedCount);
                        sb.append(" token = ");
                        String secretToken = videoTaskDetail.getSecretToken();
                        if (secretToken != null) {
                            strSubstring = secretToken.substring(0, 20);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        } else {
                            strSubstring = null;
                        }
                        sb.append(strSubstring);
                        sb.append(", finishAll = ");
                        TimingTask timingTask3 = resourceMaterial.getTimingTask();
                        if (timingTask3 != null) {
                            finishAll = timingTask3.getFinishAll();
                        }
                        sb.append(finishAll);
                        campaignLogger.d("PendantTaskFloatManager", StringBuilderCache.release(sb));
                        i = i2;
                    }
                }
            }
        }
    }

    @Override // X.C1FQQ
    public final void LJIIIZ(ResourceMaterial selectedResource) {
        LottieStruct lottieStruct;
        Intrinsics.checkNotNullParameter(selectedResource, "selectedResource");
        LottieStruct lottieStruct2 = selectedResource.getLottieStruct();
        ResourceMaterial resourceMaterial = this.b;
        if (resourceMaterial != null) {
            lottieStruct = resourceMaterial.getLottieStruct();
        } else {
            lottieStruct = null;
        }
        if (Intrinsics.areEqual(lottieStruct2, lottieStruct)) {
            this.b = selectedResource.copy(selectedResource.lottieStruct, selectedResource.id, selectedResource.activityType, selectedResource.activityName, selectedResource.effectTime, selectedResource.pendantType, selectedResource.multiSchema, selectedResource.capsuleChangeLottie, selectedResource.capsuleContent, selectedResource.timingTask, selectedResource.bySettings, selectedResource.sideBarCaption, selectedResource.cycleId, selectedResource.versionId, selectedResource.currentTime, false, selectedResource.hasTimeCounted, selectedResource.countdownTime, selectedResource.realStartTime);
            LJI(false, PendantConditionChangeCaller.HIDE_RESOURCE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x023a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJIIZI(com.ss.android.ugc.aweme.specact.pendant.PendantConditionChangeCaller r11) {
        /*
            Method dump skipped, instructions count: 573
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.specact.pendant.manager.UniversalPendantManager.LJJIIZI(com.ss.android.ugc.aweme.specact.pendant.PendantConditionChangeCaller):boolean");
    }

    @Override // X.InterfaceC1106390emw
    public final void LJJ(final int i, final boolean z) {
        if (i == 0) {
            return;
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.d("PendantTaskFloatManager", "====updateTaskDoneState: start update currentSelectedMaterial====");
        ResourceMaterial resourceMaterial = this.b;
        if (resourceMaterial != null) {
            LJJJJZI(i, z, resourceMaterial);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("currentSelectedMaterial = null or empty, ");
            sb.append(this.b);
            campaignLogger.i("PendantTaskFloatManager", StringBuilderCache.release(sb));
        }
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.1FPl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<ResourceMaterial> resourceMaterialList;
                UgNewFeedPendant newFeedPendant;
                List<ResourceMaterial> list;
                UgNewFeedPendant newFeedPendant2;
                List<ResourceMaterial> resourceMaterialList2;
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                campaignLogger2.d("PendantTaskFloatManager", "====updateTaskDoneState: start update mActivitySetting?.newFeedPendant?.resourceMaterialList====");
                UgAwemeActivitySetting ugAwemeActivitySetting = this.a.c;
                List<ResourceMaterial> list2 = null;
                if (ugAwemeActivitySetting != null && (newFeedPendant2 = ugAwemeActivitySetting.getNewFeedPendant()) != null && (resourceMaterialList2 = newFeedPendant2.getResourceMaterialList()) != null) {
                    UniversalPendantManager universalPendantManager = this.a;
                    int i2 = i;
                    boolean z2 = z;
                    for (ResourceMaterial resourceMaterial2 : resourceMaterialList2) {
                        Intrinsics.checkNotNull(resourceMaterial2);
                        universalPendantManager.getClass();
                        UniversalPendantManager.LJJJJZI(i2, z2, resourceMaterial2);
                    }
                } else {
                    UniversalPendantManager universalPendantManager2 = this.a;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("mActivitySetting?.newFeedPendant?.resourceMaterialList = null or empty, ");
                    UgAwemeActivitySetting ugAwemeActivitySetting2 = universalPendantManager2.c;
                    if (ugAwemeActivitySetting2 != null && (newFeedPendant = ugAwemeActivitySetting2.getNewFeedPendant()) != null) {
                        resourceMaterialList = newFeedPendant.getResourceMaterialList();
                    } else {
                        resourceMaterialList = null;
                    }
                    sb2.append(resourceMaterialList);
                    campaignLogger2.i("PendantTaskFloatManager", StringBuilderCache.release(sb2));
                }
                CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
                campaignLogger3.d("PendantTaskFloatManager", "====updateTaskDoneState: start update MultiResourcePendantManager.multiResourcesSelector?.list====");
                MultiResourcesSelector multiResourcesSelector = C2310481FPf.LIZ;
                if (multiResourcesSelector != null && (list = multiResourcesSelector.LJIIIIZZ) != null) {
                    UniversalPendantManager universalPendantManager3 = this.a;
                    int i3 = i;
                    boolean z3 = z;
                    for (ResourceMaterial resourceMaterial3 : list) {
                        universalPendantManager3.getClass();
                        UniversalPendantManager.LJJJJZI(i3, z3, resourceMaterial3);
                    }
                } else {
                    StringBuilder sb3 = new StringBuilder("MultiResourcePendantManager.multiResourcesSelector?.list? = null or empty, ");
                    MultiResourcesSelector multiResourcesSelector2 = C2310481FPf.LIZ;
                    if (multiResourcesSelector2 != null) {
                        list2 = multiResourcesSelector2.LJIIIIZZ;
                    }
                    sb3.append(list2);
                    campaignLogger3.i("PendantTaskFloatManager", sb3.toString());
                }
                final UniversalPendantManager universalPendantManager4 = this.a;
                universalPendantManager4.getClass();
                Schedulers.io().scheduleDirect(new Runnable() { // from class: X.1FPm
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        UgNewFeedPendant newFeedPendant3;
                        List<ResourceMaterial> resourceMaterialList3;
                        List<ResourceMaterial> list3;
                        CampaignLogger campaignLogger4 = CampaignLogger.INSTANCE;
                        campaignLogger4.d("PendantTaskFloatManager", "====更新完成，打印一下====");
                        campaignLogger4.d("PendantTaskFloatManager", "currentSelectedMaterial: ");
                        ResourceMaterial resourceMaterial4 = universalPendantManager4.b;
                        if (resourceMaterial4 != null) {
                            UniversalPendantManager.LJJJJJL(resourceMaterial4);
                        }
                        campaignLogger4.d("PendantTaskFloatManager", "===============");
                        campaignLogger4.d("PendantTaskFloatManager", "MultiResourcePendantManager.multiResourcesSelector?.list: ");
                        MultiResourcesSelector multiResourcesSelector3 = C2310481FPf.LIZ;
                        if (multiResourcesSelector3 != null && (list3 = multiResourcesSelector3.LJIIIIZZ) != null) {
                            Iterator<ResourceMaterial> it = list3.iterator();
                            while (it.hasNext()) {
                                UniversalPendantManager.LJJJJJL(it.next());
                            }
                        }
                        CampaignLogger campaignLogger5 = CampaignLogger.INSTANCE;
                        campaignLogger5.d("PendantTaskFloatManager", "===============");
                        campaignLogger5.d("PendantTaskFloatManager", "mActivitySetting?.newFeedPendant?.resourceMaterialList: ");
                        UgAwemeActivitySetting ugAwemeActivitySetting3 = universalPendantManager4.c;
                        if (ugAwemeActivitySetting3 != null && (newFeedPendant3 = ugAwemeActivitySetting3.getNewFeedPendant()) != null && (resourceMaterialList3 = newFeedPendant3.getResourceMaterialList()) != null) {
                            Iterator<T> it2 = resourceMaterialList3.iterator();
                            while (it2.hasNext()) {
                                System.out.print(it2.next());
                            }
                        }
                        CampaignLogger campaignLogger6 = CampaignLogger.INSTANCE;
                        campaignLogger6.d("PendantTaskFloatManager", "===============");
                        campaignLogger6.d("PendantTaskFloatManager", "====更新完成，打印完成====");
                    }
                });
            }
        });
    }

    public final void LJJIZ(Context context, String str) {
        PendantBubbleManager pendantBubbleManager = this.G;
        if (pendantBubbleManager != null) {
            DuxPopover duxPopover = pendantBubbleManager.LIZIZ;
            if (duxPopover != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
            }
            pendantBubbleManager.LIZIZ = null;
        }
        if (!TextUtils.isEmpty(str)) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UniversalPendantManager tryShowFissionFeedPendant: 非限时活动 multiSchema=");
            sb.append(str);
            campaignLogger.d("newpendant", StringBuilderCache.release(sb));
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, str);
            smartRouteBuildRoute.withCallback(new AbsOpenResultCallback() { // from class: X.1FPj
                @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
                public final void onSuccess() {
                    String str2 = C2310571FPo.LIZ;
                    UniversalPendantManager universalPendantManager = this.LIZ;
                    UgAwemeActivitySetting ugAwemeActivitySetting = universalPendantManager.c;
                    FragmentActivity fragmentActivity = universalPendantManager.a;
                    String strLJJIJ = universalPendantManager.LJJIJ();
                    UniversalPendantManager universalPendantManager2 = this.LIZ;
                    C2310571FPo.LIZJ(ugAwemeActivitySetting, fragmentActivity, strLJJIJ, universalPendantManager2.b, universalPendantManager2.u, universalPendantManager2.d);
                }
            });
            smartRouteBuildRoute.open();
            return;
        }
        SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(context, "//webview/");
        UgAwemeActivitySetting ugAwemeActivitySetting = this.c;
        Intrinsics.checkNotNull(ugAwemeActivitySetting);
        smartRouteBuildRoute2.withParam(Uri.parse(ugAwemeActivitySetting.getNewFeedPendant().getSecondH5Link()));
        smartRouteBuildRoute2.withCallback(new AbsOpenResultCallback() { // from class: X.1FPk
            @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
            public final void onSuccess() {
                String str2 = C2310571FPo.LIZ;
                UniversalPendantManager universalPendantManager = this.LIZ;
                UgAwemeActivitySetting ugAwemeActivitySetting2 = universalPendantManager.c;
                FragmentActivity fragmentActivity = universalPendantManager.a;
                String strLJJIJ = universalPendantManager.LJJIJ();
                UniversalPendantManager universalPendantManager2 = this.LIZ;
                C2310571FPo.LIZJ(ugAwemeActivitySetting2, fragmentActivity, strLJJIJ, universalPendantManager2.b, universalPendantManager2.u, universalPendantManager2.d);
            }
        });
        smartRouteBuildRoute2.open();
    }

    public final void LJJJIL(int i, C2310561FPn c2310561FPn) {
        boolean z;
        if (c2310561FPn != null && c2310561FPn.LIZ) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("animation_type", 2));
            LuckyActivityStageManager.INSTANCE.getClass();
            mapMutableMapOf.putAll(JsonExtKt.toMap(LuckyActivityStageManager.LJ()));
            C2310611FPs.LIZ(this.a, i, "pendant_animation", mapMutableMapOf);
            return;
        }
        if (c2310561FPn == null || !c2310561FPn.LIZIZ) {
            return;
        }
        Map mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("animation_type", 1));
        LuckyActivityStageManager.INSTANCE.getClass();
        mapMutableMapOf2.putAll(JsonExtKt.toMap(LuckyActivityStageManager.LJ()));
        C2310611FPs.LIZ(this.a, i, "pendant_animation", mapMutableMapOf2);
    }

    @Override // X.C1FQA
    public final void LJI(boolean z, PendantConditionChangeCaller caller) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(caller, "caller");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doCheckWhenConditionChange call from ");
        sb.append(caller.getTag());
        campaignLogger.i("newpendant", StringBuilderCache.release(sb));
        if (LJJIIZI(caller)) {
            ALambdaS160S0110000_50 aLambdaS160S0110000_50 = new ALambdaS160S0110000_50(this, z, 2);
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                campaignLogger.d("newpendant", "tryReshowOrCollapseFissionFeedPendant in mainThread");
                aLambdaS160S0110000_50.invoke();
            } else {
                campaignLogger.d("newpendant", "tryReshowOrCollapseFissionFeedPendant in other thread");
                Task.call(new ACallableS389S0100000_1(aLambdaS160S0110000_50, 21), Task.UI_THREAD_EXECUTOR);
            }
            try {
                objCreateFailure = null;
                if (!((Boolean) TryReportTimingSettings.LIZ.getValue()).booleanValue()) {
                    campaignLogger.i("PendantTaskFloatManager", "doCheckWhenConditionChange: without check shouldTiming: invoke method: tryReportAndStartTask()");
                    ReportTaskResultManager reportTaskResultManager = this.D;
                    if (reportTaskResultManager != null) {
                        reportTaskResultManager.LJII(this, null, Boolean.FALSE);
                        objCreateFailure = Unit.INSTANCE;
                    }
                } else if (LJJIII()) {
                    campaignLogger.i("PendantTaskFloatManager", "doCheckWhenConditionChange: shouldTiming: invoke method: tryReportAndStartTask()");
                    ReportTaskResultManager reportTaskResultManager2 = this.D;
                    if (reportTaskResultManager2 != null) {
                        reportTaskResultManager2.LJII(this, null, Boolean.FALSE);
                        objCreateFailure = Unit.INSTANCE;
                    }
                } else {
                    campaignLogger.i("PendantTaskFloatManager", "doCheckWhenConditionChange: shouldTiming = false");
                    objCreateFailure = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.spe.pen1.man.uni", "dochwhcon18cha", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                CampaignLogger.INSTANCE.e("newpendant", "doCheckWhenConditionChange: error", thM1869exceptionOrNullimpl);
            }
            Result.m1865boximpl(objCreateFailure);
            return;
        }
        LJJJJZ();
    }

    public static void LJJJJ(int i, int i2, ResourceMaterial resourceMaterial) {
        String text;
        String businessId;
        String componentId;
        SideBarCaption sideBarCaption;
        SideBarCaption sideBarCaption2;
        SideBarCaption sideBarCaption3;
        ServerTimeUtil.LIZ.getClass();
        long jLIZ = ServerTimeUtil.LIZ();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("timestamp", Long.valueOf(jLIZ));
        linkedHashMap.put("code", Integer.valueOf(i2));
        if (resourceMaterial != null && (sideBarCaption3 = resourceMaterial.getSideBarCaption()) != null) {
            text = sideBarCaption3.getText();
        } else {
            text = null;
        }
        linkedHashMap.put("side_bar_text", text);
        if (resourceMaterial != null && (sideBarCaption2 = resourceMaterial.getSideBarCaption()) != null) {
            businessId = sideBarCaption2.getBusinessId();
        } else {
            businessId = null;
        }
        linkedHashMap.put("side_bar_business_id", businessId);
        if (resourceMaterial != null && (sideBarCaption = resourceMaterial.getSideBarCaption()) != null) {
            componentId = sideBarCaption.getComponentId();
        } else {
            componentId = null;
        }
        linkedHashMap.put("side_bar_component_id", componentId);
        LuckyActivityStageManager.INSTANCE.getClass();
        linkedHashMap.putAll(JsonExtKt.toMap(LuckyActivityStageManager.LJ()));
        C2310611FPs.LIZ(null, i, "pendant_close_side_bar_show", linkedHashMap);
    }

    @Override // X.C1FQQ
    public final void LJJIIZ(final String str, final Float f, String str2) {
        final C1FPS c1fps;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showText() called with: text = [");
        sb.append(str);
        sb.append(']');
        campaignLogger.d("why", StringBuilderCache.release(sb));
        if (((Boolean) DisableShowText.LIZ.getValue()).booleanValue()) {
            campaignLogger.d("why", "已经禁用文本输出");
            return;
        }
        C1FPK c1fpk = this.d;
        if (c1fpk != null && (c1fps = c1fpk.s) != null && c1fps.p) {
            C1149970fvE.LJI(new Runnable() { // from class: X.1FPT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    String str3 = str;
                    if (str3 != null && str3.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        c1fps.l.setVisibility(8);
                        return;
                    }
                    Float f2 = f;
                    if (f2 != null) {
                        C1FPS c1fps2 = c1fps;
                        c1fps2.LIZ(c1fps2.x, f2.floatValue());
                        c1fps.n.b.setValue(1);
                    } else {
                        c1fps.x.setVisibility(8);
                        c1fps.n.b.setValue(0);
                    }
                    c1fps.w.setVisibility(8);
                    c1fps.l.setVisibility(0);
                    c1fps.l.setText(str);
                }
            });
        }
        C1FPK c1fpk2 = this.d;
        if (c1fpk2 != null) {
            c1fpk2.setTextColor(C454830Hlm.LIZ(str2, -1));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0046  */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.1CfM] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public UniversalPendantManager(android.view.View r9, androidx.fragment.app.FragmentActivity r10, com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting r11) {
        /*
            r8 = this;
            java.lang.String r0 = "layout"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "fragmentActivity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r8.<init>()
            r8.a = r10
            r8.c = r11
            r8.e = r9
            r0 = 3
            r8.g = r0
            r6 = -1
            r8.h = r6
            X.0ff5 r0 = new X.0ff5
            r0.<init>()
            r8.p = r0
            java.lang.String r5 = ""
            r8.q = r5
            r8.r = r5
            r7 = 0
            if (r11 == 0) goto L46
            com.ss.android.ugc.aweme.global.config.settings.pojo.UgNewFeedPendant r0 = r11.getNewFeedPendant()     // Catch: com.bytedance.ies.NullValueException -> L3a
            if (r0 == 0) goto L46
            java.lang.Boolean r0 = r0.getKCapsule()     // Catch: com.bytedance.ies.NullValueException -> L3a
            if (r0 == 0) goto L46
            boolean r2 = r0.booleanValue()     // Catch: com.bytedance.ies.NullValueException -> L3a
            goto L47
        L3a:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.spe.pen1.man.uni"
            java.lang.String r2 = "<i"
            java.lang.String r1 = "com/bytedance/ies/NullValueException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L46:
            r2 = 0
        L47:
            androidx.fragment.app.FragmentActivity r0 = r8.a
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r0)
            java.lang.Class<X.1FPV> r0 = X.C1FPV.class
            androidx.lifecycle.ViewModel r1 = r1.get(r0)
            X.1FPV r1 = (X.C1FPV) r1
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting> r0 = r1.e
            r0.setValue(r11)
            r8.u = r1
            com.ss.android.ugc.aweme.specact.pendant.manager.PendantStateManager r0 = new com.ss.android.ugc.aweme.specact.pendant.manager.PendantStateManager
            r0.<init>(r2)
            r8.w = r0
            r0 = 1
            r8.x = r0
            r8.B = r6
            r8.C = r5
            com.ss.android.ugc.aweme.utils.EventBusWrapper.register(r8)
            X.1FQ9 r0 = new X.1FQ9
            r0.<init>()
            r8.f12748t = r0
            com.ss.android.ugc.aweme.specact.pendant.ReportTaskResultManager r1 = new com.ss.android.ugc.aweme.specact.pendant.ReportTaskResultManager
            androidx.fragment.app.FragmentActivity r0 = r8.a
            r1.<init>(r8, r0)
            r8.D = r1
            X.0M0g r1 = X.AbstractC21647719h2.w
            androidx.fragment.app.FragmentActivity r0 = r8.a
            r1.getClass()
            X.19h2 r3 = X.C565630M0g.LIZ(r0)
            androidx.fragment.app.FragmentActivity r2 = r8.a
            Y.AObjectS185S0100000_50 r1 = new Y.AObjectS185S0100000_50
            r0 = 25
            r1.<init>(r8, r0)
            r3.Cl1(r2, r1)
            androidx.fragment.app.FragmentActivity r0 = r8.a
            X.19h2 r3 = X.C565630M0g.LIZ(r0)
            androidx.fragment.app.FragmentActivity r2 = r8.a
            Y.AObserverS276S0100000_50 r1 = new Y.AObserverS276S0100000_50
            r0 = 4
            r1.<init>(r8, r0)
            r3.tl1(r2, r1)
            com.ss.android.ugc.aweme.service.TabChangeService r1 = com.ss.android.ugc.aweme.service.TabChangeServiceImpl.LIZJ()
            androidx.fragment.app.FragmentActivity r0 = r8.a
            X.1BQH r1 = r1.LIZ(r0)
            X.1FQ4 r0 = new X.1FQ4
            r0.<init>()
            r1.x7(r0)
            androidx.fragment.app.FragmentActivity r0 = r8.a
            androidx.lifecycle.Lifecycle r0 = r0.getLifecycle()
            r0.addObserver(r8)
            com.ss.android.ugc.aweme.specact.pendant.manager.UniversalPendantManager.f12746J = r7
            com.ss.android.ugc.aweme.specact.pendant.manager.UniversalPendantManager.K = r7
            X.1CfM r0 = new X.1CfM
            r0.<init>()
            r8.F = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.specact.pendant.manager.UniversalPendantManager.<init>(android.view.View, androidx.fragment.app.FragmentActivity, com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting):void");
    }

    public static void LJJJJZI(int i, boolean z, ResourceMaterial resourceMaterial) {
        HashMap<String, List<VideoTaskDetail>> videoTaskDetails;
        boolean z2;
        if (i != 0 && resourceMaterial != null) {
            TimingTask timingTask = resourceMaterial.getTimingTask();
            if (timingTask != null) {
                if (timingTask.getHasVideoTask() && (videoTaskDetails = timingTask.getVideoTaskDetails()) != null && !videoTaskDetails.isEmpty()) {
                    for (Map.Entry<String, List<VideoTaskDetail>> entry : timingTask.getVideoTaskDetails().entrySet()) {
                        String key = entry.getKey();
                        List<VideoTaskDetail> value = entry.getValue();
                        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("updateTaskDoneState: key = ");
                        sb.append(key);
                        sb.append(", taskDetails = ");
                        sb.append(timingTask.getVideoTaskDetails().size());
                        campaignLogger.d("PendantTaskFloatManager", StringBuilderCache.release(sb));
                        if (C1149970fvE.LIZ(key)) {
                            timingTask.setCompletedCount(Integer.valueOf(i));
                            timingTask.setFinishAll(Boolean.valueOf(z));
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("updateTaskDoneState: key = ");
                            sb2.append(key);
                            sb2.append(", completedCount = ");
                            sb2.append(i);
                            campaignLogger.d("PendantTaskFloatManager", StringBuilderCache.release(sb2));
                            if (value != null) {
                                int i2 = 0;
                                for (Object obj : value) {
                                    int i3 = i2 + 1;
                                    if (i2 < 0) {
                                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                                    }
                                    VideoTaskDetail videoTaskDetail = (VideoTaskDetail) obj;
                                    if (i2 < i) {
                                        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("updateTaskDoneState: index = ");
                                        sb3.append(i2);
                                        sb3.append(", need update: ");
                                        if (i2 < i) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        sb3.append(z2);
                                        campaignLogger2.d("PendantTaskFloatManager", StringBuilderCache.release(sb3));
                                        videoTaskDetail.setHasDone(true);
                                    }
                                    i2 = i3;
                                }
                            }
                        }
                    }
                    return;
                }
                CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("updateResourceTaskDone: (timingTask.hasVideoTask && !timingTask.videoTaskDetails.isNullOrEmpty())=false, timingTask.hasVideoTask = ");
                sb4.append(timingTask.getHasVideoTask());
                sb4.append(" , timingTask.videoTaskDetails.size = ");
                sb4.append(timingTask.getVideoTaskDetails().size());
                campaignLogger3.i("PendantTaskFloatManager", StringBuilderCache.release(sb4));
                return;
            }
            CampaignLogger campaignLogger4 = CampaignLogger.INSTANCE;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("updateResourceTaskDone: (resourceMaterial?.timingTask?)=null, resourceMaterial?.timingTask? = ");
            sb5.append(resourceMaterial.getTimingTask());
            campaignLogger4.i("PendantTaskFloatManager", StringBuilderCache.release(sb5));
            return;
        }
        CampaignLogger campaignLogger5 = CampaignLogger.INSTANCE;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("updateResourceTaskDone: completedCount = ");
        sb6.append(i);
        sb6.append(", resourceMaterial = ");
        sb6.append(resourceMaterial);
        sb6.append(", finishAll = ");
        sb6.append(z);
        campaignLogger5.i("PendantTaskFloatManager", StringBuilderCache.release(sb6));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0078  */
    @Override // X.C1FQQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJZLJL(final com.ss.android.ugc.aweme.global.config.settings.pojo.ResourceMaterial r43, final X.C2310561FPn r44, final java.lang.Runnable r45) {
        /*
            Method dump skipped, instructions count: 570
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.specact.pendant.manager.UniversalPendantManager.LJJIIJZLJL(com.ss.android.ugc.aweme.global.config.settings.pojo.ResourceMaterial, X.1FPn, java.lang.Runnable):void");
    }

    @Override // X.C1FQA
    public final void LJIJJLI(int i, int i2, Boolean bool, String str) {
        boolean z;
        String str2;
        String textColor;
        CapsuleContent capsuleContent;
        DefaultContent defaultContent;
        if (!LIZJ()) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateBySync: isPendantVisible() = ");
            sb.append(LIZJ());
            campaignLogger.d("newpendant", StringBuilderCache.release(sb));
            return;
        }
        ResourceMaterial resourceMaterial = this.b;
        if (resourceMaterial != null && i2 == resourceMaterial.getActivityType()) {
            z = true;
        } else {
            z = false;
        }
        Integer numValueOf = null;
        if (!z) {
            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateBySync: activityType = ");
            sb2.append(i2);
            sb2.append(", currentSelectedMaterial?.activityType = ");
            ResourceMaterial resourceMaterial2 = this.b;
            if (resourceMaterial2 != null) {
                numValueOf = Integer.valueOf(resourceMaterial2.getActivityType());
            }
            sb2.append(numValueOf);
            campaignLogger2.d("newpendant", StringBuilderCache.release(sb2));
            return;
        }
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
                        CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("updateBySync: stopTimingTask = ");
                        sb3.append(bool);
                        campaignLogger3.d("newpendant", StringBuilderCache.release(sb3));
                        return;
                    }
                    ITask iTask = this.z;
                    if (iTask != null) {
                        this.E = true;
                        ITaskService iTaskServiceLJJII = TaskServiceImpl.LJJII();
                        if (iTaskServiceLJJII != null) {
                            CampaignLogger.INSTANCE.d("newpendant", "updateBySync: 收到推送，停止计时任务");
                            iTaskServiceLJJII.LJIIIIZZ(iTask);
                            iTaskServiceLJJII.LJIJJLI(iTask);
                            iTaskServiceLJJII.LIZJ(iTask);
                            iTaskServiceLJJII.LJIILL(iTask);
                        }
                        ResourceMaterial resourceMaterial3 = this.b;
                        if (resourceMaterial3 != null) {
                            MutableLiveData<C1FQS> mutableLiveData = C2310641FPv.LIZ;
                            C2310641FPv.LIZLLL(new C1FQ2(resourceMaterial3, this.q, this, true));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            CampaignLogger campaignLogger4 = CampaignLogger.INSTANCE;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("updateBySync: 收到推送，更新气泡文案: ");
            sb4.append(str);
            campaignLogger4.d("newpendant", StringBuilderCache.release(sb4));
            if (str == null) {
                str = "";
            }
            LIZIZ(str);
            return;
        }
        MutableLiveData<C1FQS> mutableLiveData2 = C2310641FPv.LIZ;
        MutableLiveData<C1FQS> mutableLiveData3 = C2310641FPv.LIZ;
        if ((mutableLiveData3.getValue() instanceof C1FQ2) || (mutableLiveData3.getValue() instanceof C2310681FPz)) {
            CampaignLogger campaignLogger5 = CampaignLogger.INSTANCE;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("updateBySync: 收到推送，更新胶囊区文案: ");
            sb5.append(str);
            campaignLogger5.d("newpendant", StringBuilderCache.release(sb5));
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            ResourceMaterial resourceMaterial4 = this.b;
            if (resourceMaterial4 != null && (capsuleContent = resourceMaterial4.getCapsuleContent()) != null && (defaultContent = capsuleContent.getDefaultContent()) != null) {
                textColor = defaultContent.getTextColor();
            } else {
                textColor = null;
            }
            LJJIIZ(str2, null, textColor);
            Reason reason = C1108560eqR.LIZ;
            if (str == null) {
                str = "";
            }
            C1108560eqR.LIZJ = str;
        }
    }

    public final void LJJJ(Context context, C1139960ff5 c1139960ff5, String str, List<String> list, C2310561FPn c2310561FPn, InterfaceC2310391FOw interfaceC2310391FOw) {
        C2310461FPd c2310461FPd = new C2310461FPd(c2310561FPn, new C1FPH(), c1139960ff5, this, interfaceC2310391FOw);
        try {
            if (str != null && list != null) {
                c1139960ff5.LIZIZ(this.q, str, list);
                c1139960ff5.LIZJ(context, c2310461FPd);
                return;
            }
            String str2 = C2310571FPo.LIZ;
            C2310571FPo.LJ(2, this.a, this.q);
            Reason reason = C1108560eqR.LIZ;
            C1108560eqR.LIZ(Reason.MD5_OR_ZIP_URL_NULL);
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("playable(type=");
            sb.append(this.h);
            sb.append(") resource setting is null, md5=");
            sb.append(str);
            sb.append(", zipUrl=");
            sb.append(list);
            campaignLogger.e("newpendant", StringBuilderCache.release(sb));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.pen1.man.uni", "lores2andbilot", "java/lang/Exception", ProfileManager.VERSION);
            Reason reason2 = C1108560eqR.LIZ;
            C1108560eqR.LIZ(Reason.CRASH_IN_SHOW_RESOURCE);
            CrashlyticsWrapper.catchException(e);
        }
    }
}
