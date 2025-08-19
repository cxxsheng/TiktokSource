package com.ss.android.ugc.aweme.pad_impl.init;

import X.C2254331D5g;
import X.C786790Umw;
import X.C789890Urw;
import X.ComponentCallbacksC1221950hnK;
import X.HandlerC1221880hnD;
import X.RunnableC1221970hnM;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.dux.common.DuxConfig;
import com.bytedance.dux.common.PadAdaptScene;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.ALambdaS551S0200000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class FoldInitTask implements LegoTask {
    public final HandlerC1221880hnD a;
    public final HashMap<Integer, View.OnLayoutChangeListener> b;
    public final FoldInitTask$foldActivityLifecycleCallback$1 c;
    public final ComponentCallbacksC1221950hnK d;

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
    public final int targetProcess() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.MAIN;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.ss.android.ugc.aweme.pad_impl.init.FoldInitTask$foldActivityLifecycleCallback$1] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0hnK] */
    public FoldInitTask() {
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkNotNullExpressionValue(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "getMainLooper(...)");
        HandlerC1221880hnD handlerC1221880hnD = new HandlerC1221880hnD(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
        QmiHandler.setName2(handlerC1221880hnD, "FoldInitTask_<init>_mHandler");
        this.a = handlerC1221880hnD;
        this.b = new HashMap<>();
        this.c = new Application.ActivityLifecycleCallbacks() { // from class: com.ss.android.ugc.aweme.pad_impl.init.FoldInitTask$foldActivityLifecycleCallback$1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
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
                FoldInitTask foldInitTask = this.a;
                ALambdaS551S0200000_26 aLambdaS551S0200000_26 = new ALambdaS551S0200000_26(activity, foldInitTask, 39);
                foldInitTask.getClass();
                ThreadPoolHelper.getIOExecutor().submit(new RunnableC1221970hnM(aLambdaS551S0200000_26, foldInitTask));
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                FoldInitTask foldInitTask = this.a;
                ALambdaS551S0200000_26 aLambdaS551S0200000_26 = new ALambdaS551S0200000_26(activity, foldInitTask, 40);
                foldInitTask.getClass();
                ThreadPoolHelper.getIOExecutor().submit(new RunnableC1221970hnM(aLambdaS551S0200000_26, foldInitTask));
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                Rect rect;
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (C2254331D5g.LIZIZ.LJ().contains(activity.getClass().getName())) {
                    return;
                }
                Window window = activity.getWindow();
                if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                    rect = new Rect(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getLeft(), viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getTop(), viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getRight(), viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getBottom());
                } else {
                    rect = new Rect();
                }
                DuxWindowAdaptManager.INSTANCE.getClass();
                DuxWindowAdaptManager.LJIJJLI(activity, rect, rect);
            }
        };
        this.d = new ComponentCallbacks() { // from class: X.0hnK
            @Override // android.content.ComponentCallbacks
            public final void onLowMemory() {
            }

            @Override // android.content.ComponentCallbacks
            public final void onConfigurationChanged(Configuration newConfig) {
                Intrinsics.checkNotNullParameter(newConfig, "newConfig");
                this.a.a.sendEmptyMessageDelayed(1, 200L);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        Application application;
        IFoldCommonServiceDelegate iFoldCommonServiceDelegate = IFoldCommonServiceDelegate.INSTANCE;
        if (iFoldCommonServiceDelegate.isFoldDevice()) {
            DuxConfig.LIZIZ = true;
            DuxConfig.LIZJ = iFoldCommonServiceDelegate.getFoldType();
            C2254331D5g c2254331D5g = C2254331D5g.LIZIZ;
            DuxConfig.LIZLLL = c2254331D5g.LIZLLL();
            PadAdaptScene padAdaptScene = PadAdaptScene.BOTTOM_NOTICE;
            Boolean bool = Boolean.TRUE;
            Map<PadAdaptScene, Boolean> map = MapsKt__MapsKt.mapOf(new Pair(PadAdaptScene.PUSH, Boolean.valueOf(c2254331D5g.LIZIZ())), new Pair(padAdaptScene, bool), new Pair(PadAdaptScene.DIALOG, bool), new Pair(PadAdaptScene.PANEL, bool), new Pair(PadAdaptScene.INFO_PANEL, Boolean.valueOf(c2254331D5g.LIZ())), new Pair(PadAdaptScene.PICKER_PANEL, bool), new Pair(PadAdaptScene.ACTION_PANEL, bool), new Pair(PadAdaptScene.FILTER_PANEL, bool), new Pair(PadAdaptScene.BASIC_PANEL, bool), new Pair(PadAdaptScene.SELECTION_PANEL, bool));
            Intrinsics.checkNotNullParameter(map, "map");
            DuxConfig.LJFF = map;
            C789890Urw c789890Urw = C789890Urw.LIZIZ;
            c789890Urw.init(context);
            c789890Urw.LIZ(C786790Umw.LIZJ);
        }
        Context applicationContext = null;
        if (context != null) {
            applicationContext = context.getApplicationContext();
        }
        if ((applicationContext instanceof Application) && (application = (Application) applicationContext) != null) {
            this.a.r = Integer.valueOf(iFoldCommonServiceDelegate.getFoldStatusV2());
            application.registerComponentCallbacks(this.d);
            application.registerActivityLifecycleCallbacks(this.c);
        }
        ThreadPoolHelper.getIOExecutor().submit(new RunnableC1221970hnM(AFLambdaS345S0000000_47.get$arr$(109), this));
    }
}
