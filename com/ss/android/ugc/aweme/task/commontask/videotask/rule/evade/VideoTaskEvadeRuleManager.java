package com.ss.android.ugc.aweme.task.commontask.videotask.rule.evade;

import X.C1103020ehV;
import X.C1103110ehe;
import X.C1103120ehf;
import X.InterfaceC1101920efj;
import X.InterfaceC1102140eg5;
import X.InterfaceC1102410egW;
import X.InterfaceC784100Uib;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.task.commontask.videotask.rule.PageRuleV2;
import com.ss.android.ugc.aweme.task.commontask.videotask.rule.api.BaseRuleManager;
import com.ss.android.ugc.aweme.task.commontask.videotask.rule.evade.VideoTaskEvadeRuleManager;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.aweme.task.core.api.ITaskService;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.aweme.task.utils.ThreadPoolUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS43S0310000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes19.dex */
public class VideoTaskEvadeRuleManager extends BaseRuleManager implements InterfaceC1102140eg5 {
    public final boolean defaultEvade;
    public boolean mTaskFinish;
    public Function0<Unit> needRestartTimerInDetail;
    public final String key = "default";
    public final ArrayList<String> matchScene = new ArrayList<>();
    public final String TAG = "VideoTaskEvadeRuleManager";
    public String mLastPage = "";
    public boolean canRefresh = true;

    @Override // com.ss.android.ugc.aweme.task.commontask.videotask.rule.api.BaseRuleManager
    public boolean getDefaultRuleValue() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.task.commontask.videotask.rule.api.BaseRuleManager
    public boolean operateRule(boolean z, boolean z2) {
        return z || z2;
    }

    @Override // X.InterfaceC1102140eg5
    public void unbind() {
    }

    public final boolean getCanRefresh() {
        return this.canRefresh;
    }

    public boolean getDefaultEvade() {
        return this.defaultEvade;
    }

    public final String getKey() {
        return this.key;
    }

    public final ArrayList<String> getMatchScene() {
        return this.matchScene;
    }

    public final Function0<Unit> getNeedRestartTimerInDetail() {
        return this.needRestartTimerInDetail;
    }

    @Override // com.ss.android.ugc.aweme.task.commontask.videotask.rule.api.BaseRuleManager
    public String getTAG() {
        return this.TAG;
    }

    public VideoTaskEvadeRuleManager() {
        Application application;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if ((applicationContext instanceof Application) && (application = (Application) applicationContext) != null) {
            application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.ss.android.ugc.aweme.task.commontask.videotask.rule.evade.VideoTaskEvadeRuleManager.1
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity activity, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityPaused(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityResumed(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(outState, "outState");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStarted(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStopped(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    if (MainServiceImpl.createIMainServicebyMonsterPlugin(false).isMainPage(activity)) {
                        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
                        ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25(VideoTaskEvadeRuleManager.this, 353);
                        threadPoolUtils.getClass();
                        ThreadPoolUtils.LIZJ(aLambdaS856S0100000_25);
                    }
                }
            });
        }
    }

    public final void setCanRefresh(boolean z) {
        this.canRefresh = z;
    }

    public final void setNeedRestartTimerInDetail(Function0<Unit> function0) {
        this.needRestartTimerInDetail = function0;
    }

    @Override // com.ss.android.ugc.aweme.task.commontask.videotask.rule.api.BaseRuleManager
    public Object getRuleData(InterfaceC1102410egW task) {
        Intrinsics.checkNotNullParameter(task, "task");
        return task.LIZLLL().LJFF();
    }

    @Override // X.InterfaceC1102140eg5
    public boolean onFinishClick(String str) {
        ALog.i(getTAG(), "onFinishClick");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.task.commontask.videotask.rule.api.BaseRuleManager
    public void checkRule(ITask task, Function1<? super Boolean, Unit> onRuleChange) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(onRuleChange, "onRuleChange");
        checkRuleInner$default(this, task, onRuleChange, false, 4, null);
    }

    @Override // com.ss.android.ugc.aweme.task.commontask.videotask.rule.api.BaseRuleManager
    public void bindPageRule(final InterfaceC1102410egW task, InterfaceC1101920efj<Boolean> observer) {
        C1103110ehe c1103110eheLJII;
        List<String> listLIZIZ;
        List<String> listLIZIZ2;
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(observer, "observer");
        final ArrayList arrayList = new ArrayList();
        C1103110ehe c1103110eheLJII2 = task.LIZLLL().LJII();
        if ((c1103110eheLJII2 != null && (listLIZIZ = c1103110eheLJII2.LIZJ()) != null) || ((c1103110eheLJII = task.LIZLLL().LJII()) != null && (listLIZIZ = c1103110eheLJII.LIZIZ()) != null)) {
            arrayList.addAll(listLIZIZ);
        }
        if (arrayList.isEmpty()) {
            ALog.d(getTAG(), "bindPageRule show page is empty");
            return;
        }
        C1103120ehf c1103120ehfLJFF = task.LIZLLL().LJFF();
        if (c1103120ehfLJFF != null && (listLIZIZ2 = c1103120ehfLJFF.LIZIZ()) != null) {
            for (String str : listLIZIZ2) {
                arrayList.remove(str);
                String tag = getTAG();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bindPageRule evade page:");
                sb.append(str);
                ALog.d(tag, StringBuilderCache.release(sb));
            }
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        ArrayList<C1103020ehV> arrayList2 = getMBoundTask().get(task);
        if (arrayList2 != null) {
            arrayList2.add(new C1103020ehV(task, new PageRuleV2(new Function2<String, String, Boolean>() { // from class: com.ss.android.ugc.aweme.task.commontask.videotask.rule.evade.VideoTaskEvadeRuleManager.bindPageRule.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
                @Override // kotlin.jvm.functions.Function2
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ java.lang.Boolean invoke(java.lang.String r7, java.lang.String r8) {
                    /*
                        r6 = this;
                        java.lang.String r7 = (java.lang.String) r7
                        java.lang.String r8 = (java.lang.String) r8
                        java.util.ArrayList<java.lang.String> r0 = r2
                        boolean r0 = kotlin.collections.CollectionsKt.contains(r0, r7)
                        r2 = 1
                        r1 = 0
                        if (r0 == 0) goto Lc7
                        if (r7 == 0) goto L2b
                        int r3 = r7.hashCode()
                        r0 = -1335224239(0xffffffffb06a1851, float:-8.516326E-10)
                        if (r3 == r0) goto L66
                        r0 = -1049482625(0xffffffffc1722a7f, float:-15.135375)
                        if (r3 == r0) goto L35
                        r0 = 526379367(0x1f5fe967, float:4.7415153E-20)
                        if (r3 != r0) goto L2b
                        java.lang.String r0 = "nearby_groupbuy"
                        boolean r0 = r7.equals(r0)
                        if (r0 != 0) goto L3e
                    L2b:
                        kotlin.jvm.internal.Ref$BooleanRef r0 = r5
                        r0.element = r1
                    L2f:
                        r2 = r1
                    L30:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
                        return r0
                    L35:
                        java.lang.String r0 = "nearby"
                        boolean r0 = r7.equals(r0)
                        if (r0 != 0) goto L3e
                        goto L2b
                    L3e:
                        kotlin.jvm.internal.Ref$BooleanRef r0 = r5
                        r0.element = r1
                        com.ss.android.ugc.aweme.feed.service.INearbyService r0 = com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl.LIZIZ()
                        boolean r5 = r0.LJJIL()
                        com.ss.android.ugc.aweme.task.commontask.videotask.rule.evade.VideoTaskEvadeRuleManager r0 = r4
                        java.lang.String r4 = r0.getTAG()
                        java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "nearby is fullScreen:"
                        r3.append(r0)
                        r3.append(r5)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r3)
                        com.ss.android.agilelogger.ALog.d(r4, r0)
                        if (r5 != 0) goto L2f
                        goto L30
                    L66:
                        java.lang.String r0 = "detail"
                        boolean r0 = r7.equals(r0)
                        if (r0 == 0) goto L2b
                        X.0egW r0 = r3
                        X.0eiM r0 = r0.LIZLLL()
                        java.lang.String r5 = r0.LJIILIIL()
                        com.ss.android.ugc.aweme.task.commontask.videotask.rule.evade.VideoTaskEvadeRuleManager r0 = r4
                        java.lang.String r4 = r0.getTAG()
                        java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "refer:"
                        r3.append(r0)
                        r3.append(r8)
                        java.lang.String r0 = "|rule:"
                        r3.append(r0)
                        r3.append(r5)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r3)
                        com.ss.android.agilelogger.ALog.d(r4, r0)
                        if (r5 == 0) goto La8
                        int r0 = r5.length()
                        if (r0 == 0) goto La8
                        boolean r0 = r5.equals(r8)
                        if (r0 != 0) goto La8
                        r1 = 1
                    La8:
                        kotlin.jvm.internal.Ref$BooleanRef r0 = r5
                        boolean r0 = r0.element
                        if (r0 != 0) goto Lc1
                        com.ss.android.ugc.aweme.task.commontask.videotask.rule.evade.VideoTaskEvadeRuleManager r0 = r4
                        boolean r0 = r0.getCanRefresh()
                        if (r0 == 0) goto Lc1
                        com.ss.android.ugc.aweme.task.commontask.videotask.rule.evade.VideoTaskEvadeRuleManager r0 = r4
                        kotlin.jvm.functions.Function0 r0 = r0.getNeedRestartTimerInDetail()
                        if (r0 == 0) goto Lc1
                        r0.invoke()
                    Lc1:
                        kotlin.jvm.internal.Ref$BooleanRef r0 = r5
                        r0.element = r2
                        goto L2f
                    Lc7:
                        kotlin.jvm.internal.Ref$BooleanRef r0 = r5
                        r0.element = r1
                        goto L30
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.task.commontask.videotask.rule.evade.VideoTaskEvadeRuleManager.AnonymousClass3.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
                }
            })));
        }
    }

    public final void checkRuleInner(ITask task, Function1<? super Boolean, Unit> onRuleChange, boolean z) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(onRuleChange, "onRuleChange");
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS43S0310000_25 aLambdaS43S0310000_25 = new ALambdaS43S0310000_25(this, (VideoTaskEvadeRuleManager) task, (ITask) onRuleChange, (Function1<? super Boolean, Unit>) z, true);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LIZJ(aLambdaS43S0310000_25);
    }

    @Override // com.ss.android.ugc.aweme.task.commontask.videotask.rule.api.BaseRuleManager
    public void addTaskStateChangeListener(final InterfaceC1102410egW task, InterfaceC1101920efj<Boolean> observer, Function1<? super Boolean, Unit> onRuleChange) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Intrinsics.checkNotNullParameter(onRuleChange, "onRuleChange");
        ALog.d(getTAG(), "addTaskStateChangeListener");
        EventBusWrapper.register(this);
        ArrayList<C1103020ehV> arrayList = getMBoundTask().get(task);
        if (arrayList != null) {
            Iterator<C1103020ehV> it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                C1103020ehV next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                next.LIZIZ.LIZ(observer);
            }
        }
        checkRule(task, onRuleChange);
        ITaskService iTaskServiceLJJII = TaskServiceImpl.LJJII();
        if (iTaskServiceLJJII != null) {
            iTaskServiceLJJII.LJIIJJI(task, new InterfaceC784100Uib() { // from class: X.0ehT
                @Override // X.InterfaceC784100Uib
                public final void LIZ(ITask.State originState, ITask.State destState) {
                    Intrinsics.checkNotNullParameter(originState, "originState");
                    Intrinsics.checkNotNullParameter(destState, "destState");
                    if (CollectionsKt__CollectionsKt.arrayListOf(ITask.State.ERROR, ITask.State.FINISH, ITask.State.SUBMITTING, ITask.State.SUBMITTED).contains(destState)) {
                        ALog.d(this.LIZ.getTAG(), "onTaskStateChange error");
                        EventBusWrapper.unregister(this.LIZ);
                        this.LIZ.mTaskFinish = true;
                        ITaskService iTaskServiceLJJII2 = TaskServiceImpl.LJJII();
                        if (iTaskServiceLJJII2 != null) {
                            iTaskServiceLJJII2.LJIJI(task, this);
                        }
                        if (task.LIZ() == ITask.Lifecycle.EXPIRED) {
                            ArrayList<C1103020ehV> arrayList2 = this.LIZ.getMBoundTask().get(task);
                            if (arrayList2 != null) {
                                VideoTaskEvadeRuleManager videoTaskEvadeRuleManager = this.LIZ;
                                Iterator<C1103020ehV> it2 = arrayList2.iterator();
                                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                                while (it2.hasNext()) {
                                    C1103020ehV next2 = it2.next();
                                    Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                                    AbstractC1103060ehZ abstractC1103060ehZ = next2.LIZIZ;
                                    InterfaceC1101920efj<Boolean> mObserver = videoTaskEvadeRuleManager.getMObserver();
                                    if (mObserver != null) {
                                        abstractC1103060ehZ.LIZJ(mObserver);
                                    }
                                }
                            }
                            this.LIZ.getMBoundTask().remove(task);
                        }
                        String tag = this.LIZ.getTAG();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("has remove observer and state change listener for task ");
                        sb.append(task);
                        ALog.d(tag, StringBuilderCache.release(sb));
                        return;
                    }
                    if (destState == ITask.State.START) {
                        ALog.d(this.LIZ.getTAG(), "onTaskStateChange start");
                    } else {
                        if (destState != ITask.State.STOP) {
                            return;
                        }
                        ALog.d(this.LIZ.getTAG(), "onTaskStateChange stop");
                        this.LIZ.setMLastMatchRule(null);
                    }
                }
            });
        }
    }

    public static /* synthetic */ void checkRuleInner$default(VideoTaskEvadeRuleManager videoTaskEvadeRuleManager, ITask iTask, Function1 function1, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                z = false;
            }
            videoTaskEvadeRuleManager.checkRuleInner(iTask, function1, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkRuleInner");
    }
}
