package com.ss.android.ugc.aweme.specact.pendant.manager.multi_resource;

import X.C19920412q7;
import X.C1FQA;
import X.C1FQQ;
import X.C2184391AUg;
import X.C2310481FPf;
import X.C2310591FPq;
import X.C2310611FPs;
import X.C2310641FPv;
import Y.AConsumerS128S0100000_41;
import android.app.Activity;
import android.os.Handler;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.NullValueException;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.stage.ActivityStageBean;
import com.bytedance.ug.sdk.luckydog.api.stage.IActivityStatusListener;
import com.bytedance.ug.sdk.luckydog.api.stage.LuckyActivityStageManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.FeedFragmentPanelServiceImpl;
import com.ss.android.ugc.aweme.feed.service.RecommendFeedComponentServiceImpl;
import com.ss.android.ugc.aweme.global.config.settings.pojo.CapsuleContent;
import com.ss.android.ugc.aweme.global.config.settings.pojo.DefaultContent;
import com.ss.android.ugc.aweme.global.config.settings.pojo.LottieStruct;
import com.ss.android.ugc.aweme.global.config.settings.pojo.ResourceMaterial;
import com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting;
import com.ss.android.ugc.aweme.global.config.settings.pojo.UgNewFeedPendant;
import com.ss.android.ugc.aweme.specact.experiment.MultiStageEndOptimize;
import com.ss.android.ugc.aweme.specact.experiment.MultiStageStartOptimize;
import com.ss.android.ugc.aweme.specact.pendant.IRecommendFeedComponentService;
import com.ss.android.ugc.aweme.specact.pendant.manager.UniversalPendantManager;
import com.ss.android.ugc.aweme.specact.pendant.manager.multi_resource.ActivityType;
import com.ss.android.ugc.aweme.specact.pendant.manager.multi_resource.FeedPendantMockCapsuleAb;
import com.ss.android.ugc.aweme.specact.pendant.manager.multi_resource.MultiResourcesSelector;
import com.ss.android.ugc.aweme.specact.pendant.manager.multi_resource.TimeLimitedCountDown;
import com.ss.android.ugc.aweme.specact.utils.ServerTimeUtil;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.aweme.task.core.api.ITaskService;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.effectmanager.common.utils.JsonExtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class MultiResourcesSelector {
    public static final Lazy<Keva> LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(461));
    public static long LJIIL = Long.MAX_VALUE;
    public final UgAwemeActivitySetting LIZ;
    public final C1FQQ LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public ResourceMaterial LJI;
    public ResourceMaterial LJII;
    public List<ResourceMaterial> LJIIIIZZ;
    public final MultiResourcesSelector$dynamicChangeListener$1 LJIIIZ;
    public boolean LJIIJ;

    /* JADX WARN: Removed duplicated region for block: B:168:0x055b  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x05e1  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0a9a A[LOOP:8: B:313:0x0a94->B:315:0x0a9a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0aca  */
    /* JADX WARN: Removed duplicated region for block: B:432:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(final com.ss.android.ugc.aweme.specact.pendant.manager.multi_resource.MultiResourcesSelector r46, boolean r47, int r48) {
        /*
            Method dump skipped, instructions count: 2918
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.specact.pendant.manager.multi_resource.MultiResourcesSelector.LIZ(com.ss.android.ugc.aweme.specact.pendant.manager.multi_resource.MultiResourcesSelector, boolean, int):void");
    }

    public static UniversalPendantManager LIZJ() {
        C1FQA lastFissionFeedPendantManager;
        FeedFragmentPanelServiceImpl feedFragmentPanelServiceImplLIZ;
        IRecommendFeedComponentService iRecommendFeedComponentServiceLIZIZ = RecommendFeedComponentServiceImpl.LIZIZ();
        if (iRecommendFeedComponentServiceLIZIZ != null && (feedFragmentPanelServiceImplLIZ = iRecommendFeedComponentServiceLIZIZ.LIZ()) != null) {
            lastFissionFeedPendantManager = feedFragmentPanelServiceImplLIZ.getLastFissionFeedPendantManager();
        } else {
            lastFissionFeedPendantManager = null;
        }
        if (!(lastFissionFeedPendantManager instanceof UniversalPendantManager)) {
            return null;
        }
        return (UniversalPendantManager) lastFissionFeedPendantManager;
    }

    public final void LJIIIZ(final Function0<Unit> function0) {
        ((Handler) this.LJFF.getValue()).post(new Runnable() { // from class: X.03j3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MultiResourcesSelector schedule:  子线程调度");
                sb.append(function0);
                sb.append("，当前线程=");
                sb.append(ThreadMethodProxy.currentThread());
                campaignLogger.i("selector", StringBuilderCache.release(sb));
                function0.invoke();
            }
        });
    }

    public final void LIZLLL(final ResourceMaterial resourceMaterial) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideHint: hideLabel() called with: currentLabel = [");
        sb.append(resourceMaterial);
        sb.append(']');
        campaignLogger.d("selector", StringBuilderCache.release(sb));
        Lazy lazy = MultiStageEndOptimize.LIZ;
        if (((Boolean) MultiStageEndOptimize.LIZ.getValue()).booleanValue()) {
            if (resourceMaterial.getNearbyNext() != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("hideHint: 下一个展示在即，先不隐藏了 = [");
                sb2.append(resourceMaterial);
                sb2.append(']');
                campaignLogger.d("selector", StringBuilderCache.release(sb2));
                return;
            }
            return;
        }
        AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.1FQC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1FQS c1fqsLIZ;
                MutableLiveData<C1FQS> mutableLiveData = C2310641FPv.LIZ;
                if (!(C2310641FPv.LIZ() instanceof TimeLimitedCountDown) && (c1fqsLIZ = C2310641FPv.LIZ()) != null) {
                    c1fqsLIZ.LIZ();
                }
                this.LIZIZ.LJIIIZ(resourceMaterial);
            }
        });
    }

    public final void LJIIJJI(final ResourceMaterial resourceMaterial) {
        String id;
        if (((Boolean) MultiStageStartOptimize.LIZ.getValue()).booleanValue() && resourceMaterial.isSame(this.LJII)) {
            CampaignLogger.INSTANCE.d("selector", "showHint: 当前正在展示的阶段素材内容与要展示的素材相同, 阶段不变，不进行show resource操作");
            int iLIZIZ = C2310641FPv.LIZIZ(C2310641FPv.LIZ());
            ResourceMaterial resourceMaterial2 = this.LJII;
            if (resourceMaterial2 != null) {
                id = resourceMaterial2.getId();
            } else {
                id = null;
            }
            LJIIIIZZ(1, iLIZIZ, id, C2310641FPv.LIZIZ(C2310641FPv.LIZ()), resourceMaterial.getId(), this.LJII, resourceMaterial);
            return;
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showLabel() called with: currentLabel = [");
        sb.append(resourceMaterial);
        sb.append(']');
        campaignLogger.d("selector", StringBuilderCache.release(sb));
        AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.1FPx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final MultiResourcesSelector multiResourcesSelector = this;
                final ResourceMaterial resourceMaterial3 = resourceMaterial;
                multiResourcesSelector.getClass();
                final boolean z = true;
                if (((Boolean) FeedPendantMockCapsuleAb.LIZ.getValue()).booleanValue()) {
                    if (multiResourcesSelector.LJIIJ) {
                        multiResourcesSelector.LJIIJ = false;
                        multiResourcesSelector.LIZIZ.LJJIIJZLJL(resourceMaterial3, new C2310561FPn(false, true, false, 13), new Runnable() { // from class: X.1FQN
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                multiResourcesSelector.LIZIZ.LIZIZ("");
                                multiResourcesSelector.LIZIZ.LJJIIZ("当前状态不错", null, "#FFFFFF");
                            }
                        });
                        ThreadUtils.LIZJ(5000L, new Runnable() { // from class: X.1FQR
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                multiResourcesSelector.LIZIZ.LJIIL(1.0f);
                            }
                        });
                        ThreadUtils.LIZJ(ImSdkSlowDbOpCostLimitSettings.DEFAULT, new Runnable() { // from class: X.1FQK
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                MultiResourcesSelector multiResourcesSelector2 = multiResourcesSelector;
                                C1FQQ c1fqq = multiResourcesSelector2.LIZIZ;
                                ResourceMaterial resourceMaterial4 = (ResourceMaterial) CollectionsKt___CollectionsKt.last((List) multiResourcesSelector2.LJIIIIZZ);
                                C2310561FPn c2310561FPn = new C2310561FPn() { // from class: X.1FQY
                                    @Override // X.C2310561FPn
                                    public final LottieStruct LIZ(ResourceMaterial resourceMaterial5) {
                                        Intrinsics.checkNotNullParameter(resourceMaterial5, "resourceMaterial");
                                        return resourceMaterial5.getCapsuleChangeLottie();
                                    }
                                };
                                final MultiResourcesSelector multiResourcesSelector3 = multiResourcesSelector;
                                c1fqq.LJJIIJZLJL(resourceMaterial4, c2310561FPn, new Runnable() { // from class: X.1FQM
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        multiResourcesSelector3.LIZIZ.LIZIZ("任务完任务完成成");
                                        multiResourcesSelector3.LIZIZ.LJJIIZ("总算完成了任务", Float.valueOf(0.9f), "FFFFFF");
                                    }
                                });
                            }
                        });
                        ThreadUtils.LIZJ(15000L, new Runnable() { // from class: X.1FQV
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                multiResourcesSelector.LIZIZ.LIZIZ("临时任务来袭了");
                            }
                        });
                        return;
                    }
                    return;
                }
                CampaignLogger.INSTANCE.d("selector", "applyResource: start set state");
                Lazy<Keva> lazy = MultiResourcesSelector.LJIIJJI;
                String activityId = multiResourcesSelector.LIZ.getActivityId();
                if (activityId != null) {
                    Keva value = MultiResourcesSelector.LJIIJJI.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    String[] stringArray = value.getStringArray("activityIds", new String[0]);
                    Intrinsics.checkNotNull(stringArray);
                    if (ArraysKt___ArraysKt.toMutableSet(stringArray).contains(activityId) && ((Number) FeedPendantMockCapsuleAb.LIZIZ.getValue()).intValue() != 2) {
                        z = false;
                    }
                }
                multiResourcesSelector.LIZIZ.LJJIIJZLJL(resourceMaterial3, new C2310561FPn(false, z, false, 13), new Runnable() { // from class: X.1FPp
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String id2;
                        String id3;
                        FragmentActivity fragmentActivity;
                        String enterFrom;
                        C1FPK c1fpk;
                        String id4;
                        String id5;
                        String activityId2;
                        String aid;
                        String str;
                        String id6;
                        CapsuleContent capsuleContent;
                        DefaultContent defaultContent;
                        String text;
                        UniversalPendantManager universalPendantManagerLIZJ;
                        List<ITask> listLIZIZ;
                        UniversalPendantManager universalPendantManagerLIZJ2;
                        List listLJIILIIL;
                        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                        campaignLogger2.i("selector", "applyResource: showResource播放动画后的回调");
                        if (z) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("这是一个新挂件，需要执行入场动画 = [");
                            sb2.append(multiResourcesSelector.LIZ.getActivityId());
                            sb2.append(']');
                            campaignLogger2.d("selector", StringBuilderCache.release(sb2));
                            Lazy<Keva> lazy2 = MultiResourcesSelector.LJIIJJI;
                            String activityId3 = multiResourcesSelector.LIZ.getActivityId();
                            if (activityId3 != null) {
                                Lazy<Keva> lazy3 = MultiResourcesSelector.LJIIJJI;
                                Keva value2 = lazy3.getValue();
                                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                                String[] stringArray2 = value2.getStringArray("activityIds", new String[0]);
                                Intrinsics.checkNotNull(stringArray2);
                                Set mutableSet = ArraysKt___ArraysKt.toMutableSet(stringArray2);
                                if (!mutableSet.contains(activityId3)) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("saveHasShownPendantActivityId() called with: id = [");
                                    sb3.append(activityId3);
                                    sb3.append("]  ");
                                    sb3.append(stringArray2);
                                    campaignLogger2.d("why", StringBuilderCache.release(sb3));
                                    mutableSet.add(activityId3);
                                    Keva value3 = lazy3.getValue();
                                    Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                                    value3.storeStringArray("activityIds", (String[]) mutableSet.toArray(new String[0]));
                                }
                            }
                        }
                        ResourceMaterial resourceMaterial4 = resourceMaterial3;
                        String activityId4 = multiResourcesSelector.LIZ.getActivityId();
                        Intrinsics.checkNotNullExpressionValue(activityId4, "getActivityId(...)");
                        boolean z2 = true;
                        C1FQS c1fq2 = new C1FQ2(resourceMaterial4, activityId4, multiResourcesSelector.LIZIZ, true);
                        if (resourceMaterial3.getActivityType() == ActivityType.NORMAL.getType()) {
                            multiResourcesSelector.getClass();
                            ITaskService iTaskServiceLJJII = TaskServiceImpl.LJJII();
                            if ((((iTaskServiceLJJII == null || (listLJIILIIL = iTaskServiceLJJII.LJIILIIL()) == null || !listLJIILIIL.isEmpty()) && (universalPendantManagerLIZJ = MultiResourcesSelector.LIZJ()) != null && universalPendantManagerLIZJ.LJJII()) || ((universalPendantManagerLIZJ2 = MultiResourcesSelector.LIZJ()) != null && universalPendantManagerLIZJ2.LJJII())) && AccountProxyService.userService().isLogin() && ((listLIZIZ = TaskServiceImpl.LJJII().LIZIZ("watch_video")) == null || listLIZIZ.isEmpty())) {
                                campaignLogger2.i("selector", "applyResource: has Task, setState NonTimeLimitedTask");
                                Function0<Unit> function0 = multiResourcesSelector.LIZLLL;
                                if (function0 != null) {
                                    function0.invoke();
                                    return;
                                }
                                return;
                            }
                            ResourceMaterial resourceMaterial5 = resourceMaterial3;
                            String activityId5 = multiResourcesSelector.LIZ.getActivityId();
                            Intrinsics.checkNotNullExpressionValue(activityId5, "getActivityId(...)");
                            c1fq2 = new C1FQ2(resourceMaterial5, activityId5, multiResourcesSelector.LIZIZ, true);
                            Function0<Unit> function02 = multiResourcesSelector.LIZJ;
                            if (function02 != null) {
                                function02.invoke();
                            }
                            campaignLogger2.i("selector", "applyResource: has Task, setState NonTimeLimitedNormal");
                        } else {
                            int activityType = resourceMaterial3.getActivityType();
                            ActivityType activityType2 = ActivityType.TIME_LIMITED;
                            if (activityType == activityType2.getType() && resourceMaterial3.getCountdownTime() != 0 && resourceMaterial3.hasCountdown()) {
                                ResourceMaterial resourceMaterial6 = resourceMaterial3;
                                String activityId6 = multiResourcesSelector.LIZ.getActivityId();
                                Intrinsics.checkNotNullExpressionValue(activityId6, "getActivityId(...)");
                                c1fq2 = new TimeLimitedCountDown(resourceMaterial6, activityId6, resourceMaterial3.getCountdownTime(), multiResourcesSelector.LIZIZ);
                                campaignLogger2.i("selector", "applyResource: has Task, setState TimeLimitedCountDown");
                            } else if (resourceMaterial3.getActivityType() == activityType2.getType() && resourceMaterial3.getCountdownTime() == 0) {
                                ResourceMaterial resourceMaterial7 = resourceMaterial3;
                                String activityId7 = multiResourcesSelector.LIZ.getActivityId();
                                Intrinsics.checkNotNullExpressionValue(activityId7, "getActivityId(...)");
                                c1fq2 = new C2310681FPz(resourceMaterial7, activityId7, multiResourcesSelector.LIZIZ);
                                campaignLogger2.i("selector", "applyResource: has Task, setState TimeLimitedNormal");
                            }
                        }
                        MutableLiveData<C1FQS> mutableLiveData = C2310641FPv.LIZ;
                        int iLIZIZ2 = C2310641FPv.LIZIZ(C2310641FPv.LIZ());
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("applyResource: set state 1:");
                        sb4.append(c1fq2);
                        campaignLogger2.i("selector", StringBuilderCache.release(sb4));
                        if (!Intrinsics.areEqual(c1fq2, C2310641FPv.LIZ())) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("applyResource: set state 2:");
                            sb5.append(c1fq2);
                            campaignLogger2.i("selector", StringBuilderCache.release(sb5));
                            C2310641FPv.LIZLLL(c1fq2);
                        }
                        MultiResourcesSelector multiResourcesSelector2 = multiResourcesSelector;
                        ResourceMaterial resourceMaterial8 = multiResourcesSelector2.LJII;
                        String cycleId = null;
                        if (resourceMaterial8 != null) {
                            id2 = resourceMaterial8.getId();
                        } else {
                            id2 = null;
                        }
                        int iLIZIZ3 = C2310641FPv.LIZIZ(C2310641FPv.LIZ());
                        ResourceMaterial resourceMaterial9 = resourceMaterial3;
                        if (resourceMaterial9 != null) {
                            id3 = resourceMaterial9.getId();
                        } else {
                            id3 = null;
                        }
                        multiResourcesSelector2.LJIIIIZZ(0, iLIZIZ2, id2, iLIZIZ3, id3, multiResourcesSelector.LJII, resourceMaterial3);
                        multiResourcesSelector.LJII = resourceMaterial3.someDeepCopy();
                        String str2 = C2310571FPo.LIZ;
                        UgAwemeActivitySetting ugAwemeActivitySetting = multiResourcesSelector.LIZ;
                        UniversalPendantManager universalPendantManagerLIZJ3 = MultiResourcesSelector.LIZJ();
                        if (universalPendantManagerLIZJ3 != null) {
                            fragmentActivity = universalPendantManagerLIZJ3.a;
                        } else {
                            fragmentActivity = null;
                        }
                        multiResourcesSelector.getClass();
                        UniversalPendantManager universalPendantManagerLIZJ4 = MultiResourcesSelector.LIZJ();
                        String str3 = "";
                        if (universalPendantManagerLIZJ4 == null) {
                            enterFrom = "";
                        } else {
                            enterFrom = universalPendantManagerLIZJ4.LJJIJ();
                        }
                        ResourceMaterial resourceMaterial10 = resourceMaterial3;
                        multiResourcesSelector.getClass();
                        UniversalPendantManager universalPendantManagerLIZJ5 = MultiResourcesSelector.LIZJ();
                        if (universalPendantManagerLIZJ5 != null) {
                            c1fpk = universalPendantManagerLIZJ5.d;
                        } else {
                            c1fpk = null;
                        }
                        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                        if (resourceMaterial10 != null) {
                            id4 = resourceMaterial10.getId();
                        } else {
                            id4 = null;
                        }
                        if (Intrinsics.areEqual(id4, C2310571FPo.LIZ)) {
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("mobMaterialShow: 已经上报过该素材的show埋点，本次不上报，material id = ");
                            if (resourceMaterial10 != null) {
                                cycleId = resourceMaterial10.getId();
                            }
                            sb6.append(cycleId);
                            campaignLogger2.e("selector", StringBuilderCache.release(sb6));
                            return;
                        }
                        if (resourceMaterial10 == null || (id5 = resourceMaterial10.getId()) == null) {
                            id5 = "";
                        }
                        C2310571FPo.LIZ = id5;
                        if (c1fpk == null || c1fpk.getCollapsed()) {
                            z2 = false;
                        }
                        if (ugAwemeActivitySetting == null) {
                            activityId2 = "";
                        } else {
                            try {
                                activityId2 = ugAwemeActivitySetting.getActivityId();
                            } catch (NullValueException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.pen1.man.PendantMobHelper", "mobMaterialShow", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                            }
                            if (activityId2 == null) {
                                activityId2 = "";
                            }
                        }
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        Aweme awemeAl1 = C2002107m4.al1(fragmentActivity);
                        if (awemeAl1 == null || (aid = awemeAl1.getAid()) == null) {
                            aid = "";
                        }
                        eventMapBuilderNewBuilder.appendParam("group_id", aid);
                        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
                        eventMapBuilderNewBuilder.appendParam("activity_id", activityId2);
                        if (z2 && !UniversalPendantManager.f12746J) {
                            str = "big";
                        } else {
                            str = "small";
                        }
                        eventMapBuilderNewBuilder.appendParam("decoration_type", str);
                        C2310651FPw.LIZ(eventMapBuilderNewBuilder, fragmentActivity, false, resourceMaterial10, 2);
                        if (resourceMaterial10 != null) {
                            cycleId = resourceMaterial10.getCycleId();
                        }
                        eventMapBuilderNewBuilder.appendParam("rid", cycleId);
                        if (resourceMaterial10 == null || (id6 = resourceMaterial10.getId()) == null) {
                            id6 = "";
                        }
                        eventMapBuilderNewBuilder.appendParam("material_id", id6);
                        if (resourceMaterial10 != null && (capsuleContent = resourceMaterial10.getCapsuleContent()) != null && (defaultContent = capsuleContent.getDefaultContent()) != null && (text = defaultContent.getText()) != null) {
                            str3 = text;
                        }
                        eventMapBuilderNewBuilder.appendParam("text", str3);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_decoration_material_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.specact.pendant.manager.PendantMobHelper", "com.ss.android.ugc.aweme.specact.pendant.manager.PendantMobHelper", "mobMaterialShow", "(Lcom/ss/android/ugc/aweme/global/config/settings/pojo/UgAwemeActivitySetting;Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Lcom/ss/android/ugc/aweme/global/config/settings/pojo/ResourceMaterial;Lcom/ss/android/ugc/aweme/specact/pendant/UniversalPendantView;)V", "0");
                    }
                });
            }
        });
    }

    public final void LJII(int i) {
        String activityName;
        String id;
        Integer numValueOf;
        Integer numValueOf2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ServerTimeUtil.LIZ.getClass();
        linkedHashMap.put("timestamp", Long.valueOf(ServerTimeUtil.LIZ()));
        ResourceMaterial resourceMaterial = this.LJII;
        Activity activity = null;
        if (resourceMaterial != null) {
            activityName = resourceMaterial.getActivityName();
        } else {
            activityName = null;
        }
        linkedHashMap.put("activity_name", activityName);
        linkedHashMap.put("activity_id", this.LIZ.getActivityId());
        ResourceMaterial resourceMaterial2 = this.LJII;
        if (resourceMaterial2 != null) {
            id = resourceMaterial2.getId();
        } else {
            id = null;
        }
        linkedHashMap.put("material_id", id);
        ResourceMaterial resourceMaterial3 = this.LJII;
        if (resourceMaterial3 != null) {
            numValueOf = Integer.valueOf(resourceMaterial3.getVersionId());
        } else {
            numValueOf = null;
        }
        linkedHashMap.put("cid", numValueOf);
        ResourceMaterial resourceMaterial4 = this.LJII;
        if (resourceMaterial4 != null) {
            numValueOf2 = Integer.valueOf(resourceMaterial4.getVersionId());
        } else {
            numValueOf2 = null;
        }
        linkedHashMap.put("version_id", numValueOf2);
        LuckyActivityStageManager.INSTANCE.getClass();
        linkedHashMap.putAll(JsonExtKt.toMap(LuckyActivityStageManager.LJ()));
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity instanceof FragmentActivity) {
            activity = currentActivity;
        }
        C2310611FPs.LIZ(activity, i, "pendant_disappear_by_empty_data", linkedHashMap);
    }

    public static void LJ(String str, List list) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("========【");
        sb.append(str);
        sb.append("】resourcesMaterialLinker list=======");
        campaignLogger.d("selector", StringBuilderCache.release(sb));
        for (Object obj : list) {
            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("\t\t");
            sb2.append(obj);
            sb2.append('\n');
            campaignLogger2.d("selector", StringBuilderCache.release(sb2));
        }
        CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("########【");
        sb3.append(str);
        sb3.append("】resourcesMaterialLinker list#######");
        campaignLogger3.d("selector", StringBuilderCache.release(sb3));
    }

    public static void LJIIJ(long j, Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setTimer() called with: duration = [");
        sb.append(j);
        sb.append(']');
        campaignLogger.d("selector", StringBuilderCache.release(sb));
        C2310481FPf.LIZIZ.add(Observable.timer(j + 1, TimeUnit.SECONDS).subscribeOn(Schedulers.single()).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS907S0100000_23(runnable, 464), 59)));
    }

    public final boolean LIZIZ(String str, String str2) throws NullValueException {
        UniversalPendantManager universalPendantManagerLIZJ;
        C2184391AUg c2184391AUg;
        UgNewFeedPendant newFeedPendant = this.LIZ.getNewFeedPendant();
        boolean zLJIIIIZZ = true;
        if (newFeedPendant != null && newFeedPendant.isFrequentAndMobMaterial() && (universalPendantManagerLIZJ = LIZJ()) != null && (c2184391AUg = universalPendantManagerLIZJ.v) != null && str != null) {
            C2310591FPq c2310591FPq = C19920412q7.LIZ;
            UgAwemeActivitySetting ugAwemeActivitySetting = this.LIZ;
            c2310591FPq.getClass();
            zLJIIIIZZ = C2310591FPq.LJIIIIZZ(str, c2184391AUg, ugAwemeActivitySetting, str2);
        }
        if (!zLJIIIIZZ) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("挂件素材被频控！materialId=");
            sb.append(str);
            campaignLogger.e("selector", StringBuilderCache.release(sb));
            return zLJIIIIZZ;
        }
        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("挂件素材未被频控！materialId=");
        sb2.append(str);
        campaignLogger2.i("selector", StringBuilderCache.release(sb2));
        return zLJIIIIZZ;
    }

    public final void LJI(int i, ResourceMaterial resourceMaterial, String str) {
        String id;
        String text;
        String activityName;
        String cycleId;
        CapsuleContent capsuleContent;
        DefaultContent defaultContent;
        ServerTimeUtil.LIZ.getClass();
        long jLIZ = ServerTimeUtil.LIZ();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("timestamp", Long.valueOf(jLIZ));
        linkedHashMap.put("activity_id", this.LIZ.getActivityId());
        if (resourceMaterial == null || (id = resourceMaterial.getId()) == null) {
            id = "";
        }
        linkedHashMap.put("material_id", id);
        if (resourceMaterial != null && (capsuleContent = resourceMaterial.getCapsuleContent()) != null && (defaultContent = capsuleContent.getDefaultContent()) != null) {
            text = defaultContent.getText();
        } else {
            text = null;
        }
        linkedHashMap.put(MiPushMessage.KEY_CONTENT, text);
        if (resourceMaterial != null) {
            activityName = resourceMaterial.getActivityName();
        } else {
            activityName = null;
        }
        linkedHashMap.put("activity_name", activityName);
        if (resourceMaterial != null) {
            cycleId = resourceMaterial.getCycleId();
        } else {
            cycleId = null;
        }
        linkedHashMap.put("cid", cycleId);
        linkedHashMap.put("activity_name_to_map", str);
        LuckyActivityStageManager.INSTANCE.getClass();
        linkedHashMap.putAll(JsonExtKt.toMap(LuckyActivityStageManager.LJ()));
        C2310611FPs.LIZ(null, i, "pendant_activity_stage_data_match_material_fail", linkedHashMap);
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [com.ss.android.ugc.aweme.specact.pendant.manager.multi_resource.MultiResourcesSelector$dynamicChangeListener$1] */
    public MultiResourcesSelector(UgAwemeActivitySetting settings, UniversalPendantManager actionListener, Function0 function0, Function0 function02) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(actionListener, "actionListener");
        this.LIZ = settings;
        this.LIZIZ = actionListener;
        this.LIZJ = function0;
        this.LIZLLL = function02;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(264));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 498));
        LJIIIZ(new ALambdaS881S0100000_50(this, 282));
        this.LJIIIIZZ = new ArrayList();
        this.LJIIIZ = new IActivityStatusListener() { // from class: com.ss.android.ugc.aweme.specact.pendant.manager.multi_resource.MultiResourcesSelector$dynamicChangeListener$1
            @Override // com.bytedance.ug.sdk.luckydog.api.stage.IActivityStatusListener
            public final void onActivityBlock(ActivityStageBean activityStageBean) {
                Intrinsics.checkNotNullParameter(activityStageBean, "activityStageBean");
            }

            @Override // com.bytedance.ug.sdk.luckydog.api.stage.IActivityStatusListener
            public final void onActivityEnd(ActivityStageBean activityStageBean) {
                Intrinsics.checkNotNullParameter(activityStageBean, "activityStageBean");
            }

            @Override // com.bytedance.ug.sdk.luckydog.api.stage.IActivityStatusListener
            public final void onActivityStart(ActivityStageBean activityStageBean, long j) {
                Intrinsics.checkNotNullParameter(activityStageBean, "activityStageBean");
            }

            @Override // com.bytedance.ug.sdk.luckydog.api.stage.IActivityStatusListener
            public final void LIZ(ArrayList<ActivityStageBean> arrayList) {
                Lazy<Keva> lazy = MultiResourcesSelector.LJIIJJI;
                ServerTimeUtil.LIZ.getClass();
                MultiResourcesSelector.LJIIL = ServerTimeUtil.LIZ();
                MultiResourcesSelector multiResourcesSelector = this.LIZ;
                multiResourcesSelector.LJIIIZ(new ALambdaS575S0200000_50((ArrayList) arrayList, (ArrayList<ActivityStageBean>) multiResourcesSelector, (MultiResourcesSelector) 59));
            }
        };
        this.LJIIJ = true;
    }

    public static void LJFF(int i, int i2, String str, String str2, String str3, Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("material_id", str2);
        linkedHashMap.put("target_material_id", str3);
        linkedHashMap.put("size", Integer.valueOf(i));
        linkedHashMap.put("target_size", Integer.valueOf(i2));
        ServerTimeUtil.LIZ.getClass();
        linkedHashMap.put("timestamp", Long.valueOf(ServerTimeUtil.LIZ()));
        linkedHashMap.putAll(map);
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (!(currentActivity instanceof FragmentActivity)) {
            currentActivity = null;
        }
        C2310611FPs.LIZ(currentActivity, 0, str, linkedHashMap);
    }

    public final void LJIIIIZZ(int i, int i2, String str, int i3, String str2, ResourceMaterial resourceMaterial, ResourceMaterial resourceMaterial2) {
        String activityId;
        String activityName;
        String activityName2;
        String text;
        String text2;
        String cycleId;
        String cycleId2;
        CapsuleContent capsuleContent;
        DefaultContent defaultContent;
        CapsuleContent capsuleContent2;
        DefaultContent defaultContent2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        UgAwemeActivitySetting ugAwemeActivitySetting = this.LIZ;
        if (ugAwemeActivitySetting != null) {
            activityId = ugAwemeActivitySetting.getActivityId();
        } else {
            activityId = null;
        }
        linkedHashMap.put("activity_id", activityId);
        linkedHashMap.put("pendant_state", Integer.valueOf(i2));
        linkedHashMap.put("material_id", str);
        linkedHashMap.put("target_material_id", str2);
        linkedHashMap.put("target_pendant_state", Integer.valueOf(i3));
        if (resourceMaterial != null) {
            activityName = resourceMaterial.getActivityName();
        } else {
            activityName = null;
        }
        linkedHashMap.put("activity_name", activityName);
        if (resourceMaterial2 != null) {
            activityName2 = resourceMaterial2.getActivityName();
        } else {
            activityName2 = null;
        }
        linkedHashMap.put("target_activity_name", activityName2);
        if (resourceMaterial != null && (capsuleContent2 = resourceMaterial.getCapsuleContent()) != null && (defaultContent2 = capsuleContent2.getDefaultContent()) != null) {
            text = defaultContent2.getText();
        } else {
            text = null;
        }
        linkedHashMap.put(MiPushMessage.KEY_CONTENT, text);
        if (resourceMaterial2 != null && (capsuleContent = resourceMaterial2.getCapsuleContent()) != null && (defaultContent = capsuleContent.getDefaultContent()) != null) {
            text2 = defaultContent.getText();
        } else {
            text2 = null;
        }
        linkedHashMap.put("target_content", text2);
        if (resourceMaterial != null) {
            cycleId = resourceMaterial.getCycleId();
        } else {
            cycleId = null;
        }
        linkedHashMap.put("cid", cycleId);
        if (resourceMaterial2 != null) {
            cycleId2 = resourceMaterial2.getCycleId();
        } else {
            cycleId2 = null;
        }
        linkedHashMap.put("target_cid", cycleId2);
        LuckyActivityStageManager.INSTANCE.getClass();
        linkedHashMap.putAll(JsonExtKt.toMap(LuckyActivityStageManager.LJ()));
        C2310611FPs.LIZ(null, i, "pendant_stage_change", linkedHashMap);
    }
}
