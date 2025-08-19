package com.ss.android.ugc.aweme.goldbooster.taskpage.newcontainer;

import X.AnonymousClass1463;
import X.C1144230fly;
import X.C1154420g2P;
import X.C1155860g4j;
import X.C1155910g4o;
import X.C1157800g7r;
import X.C1157810g7s;
import X.C1157820g7t;
import X.C1157830g7u;
import X.C1157850g7w;
import X.InterfaceC714370RtQ;
import android.animation.Animator;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.MutableContextWrapper;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.common.Scenes;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.IViewService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.IInterceptVideoPlay;
import com.ss.android.ugc.aweme.feed.panel.video_intercept.InterceptVideoPlayImpl;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster.taskpage.newcontainer.IViewLifeCycleListener;
import com.ss.android.ugc.aweme.goldbooster.taskpage.newcontainer.LynxViewContainerManager;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.subjects.BehaviorSubject;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class LynxViewContainerManager {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static BulletContainerView LIZLLL;
    public static C1157800g7r LJ;
    public static final CopyOnWriteArrayList<IViewLifeCycleListener> LJFF = new CopyOnWriteArrayList<>();
    public static final C1157850g7w LJI = new IBulletLifeCycle.Base() { // from class: X.0g7w
        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
        public final void onBulletViewCreate() {
            super.onBulletViewCreate();
            ALog.i("LynxViewContainerManager", "onBulletViewCreate");
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
        public final void onBulletViewRelease() {
            super.onBulletViewRelease();
            ALog.i("LynxViewContainerManager", "onBulletViewRelease");
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
        public final void onOpen() {
            super.onOpen();
            ALog.i("LynxViewContainerManager", "onOpen");
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            super.onLoadStart(uri, iBulletContainer);
            ALog.i("LynxViewContainerManager", "onLoadStart");
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            super.onLoadUriSuccess(uri, iKitViewService);
            ALog.i("LynxViewContainerManager", "onLoadUriSuccess");
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onLoadFail(Uri uri, Throwable e) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(e, "e");
            super.onLoadFail(uri, e);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onLoadFail ");
            sb.append(e);
            ALog.i("LynxViewContainerManager", StringBuilderCache.release(sb));
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onKitViewDestroy(Uri uri, IKitViewService iKitViewService, Throwable th) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            super.onKitViewDestroy(uri, iKitViewService, th);
            ALog.i("LynxViewContainerManager", "onKitViewDestroy");
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
            super.onLoadModelSuccess(uri, iKitViewService, schemaModelUnion);
            ALog.i("LynxViewContainerManager", "onLoadModelSuccess");
        }
    };
    public static final C1157810g7s LJII = new Animator.AnimatorListener() { // from class: X.0g7s
        public DelegateAnimatorListener _d_p;

        public static void LIZ() {
            Object parent;
            Context context;
            Float fValueOf;
            Activity activity;
            ViewGroup viewGroup;
            Object parent2;
            Context context2;
            FragmentActivity fragmentActivity;
            View view;
            C0XIN c0xin;
            Object parent3;
            Object context3;
            View view2;
            C0XIN c0xin2;
            View view3;
            ViewPropertyAnimator viewPropertyAnimatorAnimate;
            BulletContainerView bulletContainerView = LynxViewContainerManager.LIZLLL;
            if (bulletContainerView != null) {
                bulletContainerView.clearAnimation();
            }
            BulletContainerView bulletContainerView2 = LynxViewContainerManager.LIZLLL;
            ViewParent parent4 = null;
            FragmentActivity fragmentActivity2 = null;
            if (bulletContainerView2 != null && (viewPropertyAnimatorAnimate = bulletContainerView2.animate()) != null) {
                viewPropertyAnimatorAnimate.setListener(null);
            }
            ALog.i("LynxViewContainerManager", "dealAnimationEnd");
            BulletContainerView bulletContainerView3 = LynxViewContainerManager.LIZLLL;
            if (bulletContainerView3 != null) {
                parent = bulletContainerView3.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof View) && (view3 = (View) parent) != null) {
                context = view3.getContext();
            } else {
                context = null;
            }
            BulletContainerView bulletContainerView4 = LynxViewContainerManager.LIZLLL;
            if (bulletContainerView4 != null) {
                fValueOf = Float.valueOf(bulletContainerView4.getTranslationX());
            } else {
                fValueOf = null;
            }
            if (Intrinsics.areEqual(fValueOf, 0.0f)) {
                ComponentCallbacks2 componentCallbacks2LIZIZ = LynxViewContainerManager.LIZIZ();
                if ((componentCallbacks2LIZIZ instanceof C0XIN) && (c0xin2 = (C0XIN) componentCallbacks2LIZIZ) != null) {
                    c0xin2.registerActivityOnKeyDownListener(LynxViewContainerManager.LJIIIIZZ);
                }
                BulletContainerView bulletContainerView5 = LynxViewContainerManager.LIZLLL;
                if (bulletContainerView5 != null) {
                    bulletContainerView5.onEnterForeground();
                }
                LynxViewContainerManager.LIZ(IViewLifeCycleListener.Event.VIEW_RESUME);
                ALog.i("LynxViewContainerManager", "onEnterForeground");
                if (context instanceof AnonymousClass1463) {
                    LynxViewContainerManager.LIZIZ = true;
                    IInterceptVideoPlay iInterceptVideoPlayLIZJ = InterceptVideoPlayImpl.LIZJ();
                    BulletContainerView bulletContainerView6 = LynxViewContainerManager.LIZLLL;
                    if (bulletContainerView6 != null) {
                        parent3 = bulletContainerView6.getParent();
                    } else {
                        parent3 = null;
                    }
                    if ((parent3 instanceof View) && (view2 = (View) parent3) != null) {
                        context3 = view2.getContext();
                    } else {
                        context3 = null;
                    }
                    if (context3 instanceof FragmentActivity) {
                        fragmentActivity2 = (FragmentActivity) context3;
                    }
                    iInterceptVideoPlayLIZJ.LIZIZ(true, "ug_task_page_container", "LynxViewContainerManager", fragmentActivity2, false, false, null);
                    return;
                }
                if (context instanceof IMainActivity) {
                    LynxViewContainerManager.LIZJ = true;
                    IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
                    if (iGoldBoosterServiceLIZ == null) {
                        return;
                    }
                    BehaviorSubject<Boolean> behaviorSubjectLuckyCatFragmentChange = iGoldBoosterServiceLIZ.luckyCatFragmentChange();
                    Boolean bool = Boolean.TRUE;
                    behaviorSubjectLuckyCatFragmentChange.onNext(bool);
                    iGoldBoosterServiceLIZ.luckyCatVisibleChange().onNext(bool);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("other scene: ");
                sb.append(context);
                ALog.i("LynxViewContainerManager", StringBuilderCache.release(sb));
                return;
            }
            ComponentCallbacks2 componentCallbacks2LIZIZ2 = LynxViewContainerManager.LIZIZ();
            if ((componentCallbacks2LIZIZ2 instanceof C0XIN) && (c0xin = (C0XIN) componentCallbacks2LIZIZ2) != null) {
                c0xin.unRegisterActivityOnKeyDownListener(LynxViewContainerManager.LJIIIIZZ);
            }
            BulletContainerView bulletContainerView7 = LynxViewContainerManager.LIZLLL;
            if (bulletContainerView7 != null) {
                bulletContainerView7.onEnterBackground();
            }
            LynxViewContainerManager.LIZ(IViewLifeCycleListener.Event.VIEW_PAUSE);
            ALog.i("LynxViewContainerManager", "onEnterBackground");
            BulletContainerView bulletContainerView8 = LynxViewContainerManager.LIZLLL;
            if (bulletContainerView8 != null) {
                bulletContainerView8.setVisibility(8);
            }
            if (context instanceof AnonymousClass1463) {
                LynxViewContainerManager.LIZIZ = false;
                IInterceptVideoPlay iInterceptVideoPlayLIZJ2 = InterceptVideoPlayImpl.LIZJ();
                BulletContainerView bulletContainerView9 = LynxViewContainerManager.LIZLLL;
                if (bulletContainerView9 != null) {
                    parent2 = bulletContainerView9.getParent();
                } else {
                    parent2 = null;
                }
                if ((parent2 instanceof View) && (view = (View) parent2) != null) {
                    context2 = view.getContext();
                } else {
                    context2 = null;
                }
                if (context2 instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) context2;
                } else {
                    fragmentActivity = null;
                }
                iInterceptVideoPlayLIZJ2.LIZIZ(false, "ug_task_page_container", "LynxViewContainerManager", fragmentActivity, false, true, null);
            } else if (context instanceof IMainActivity) {
                LynxViewContainerManager.LIZJ = false;
                IGoldBoosterService iGoldBoosterServiceLIZ2 = GoldBoosterDowngradeImpl.LIZ();
                if (iGoldBoosterServiceLIZ2 != null) {
                    BehaviorSubject<Boolean> behaviorSubjectLuckyCatFragmentChange2 = iGoldBoosterServiceLIZ2.luckyCatFragmentChange();
                    Boolean bool2 = Boolean.FALSE;
                    behaviorSubjectLuckyCatFragmentChange2.onNext(bool2);
                    iGoldBoosterServiceLIZ2.luckyCatVisibleChange().onNext(bool2);
                }
            } else {
                if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                    activity.finish();
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("other scene: ");
                sb2.append(context);
                ALog.i("LynxViewContainerManager", StringBuilderCache.release(sb2));
            }
            BulletContainerView bulletContainerView10 = LynxViewContainerManager.LIZLLL;
            if (bulletContainerView10 != null) {
                parent4 = bulletContainerView10.getParent();
            }
            if (!(parent4 instanceof ViewGroup) || (viewGroup = (ViewGroup) parent4) == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, LynxViewContainerManager.LIZLLL);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            ALog.i("LynxViewContainerManager", "onAnimationCancel");
            LIZ();
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            ALog.i("LynxViewContainerManager", "onAnimationEnd");
            LIZ();
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            ALog.i("LynxViewContainerManager", "onAnimationRepeat");
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animation) {
            Integer numValueOf;
            BulletContainerView bulletContainerView;
            Intrinsics.checkNotNullParameter(animation, "animation");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onAnimationStart");
            BulletContainerView bulletContainerView2 = LynxViewContainerManager.LIZLLL;
            if (bulletContainerView2 != null) {
                numValueOf = Integer.valueOf(bulletContainerView2.getVisibility());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            ALog.i("LynxViewContainerManager", StringBuilderCache.release(sb));
            BulletContainerView bulletContainerView3 = LynxViewContainerManager.LIZLLL;
            if ((bulletContainerView3 != null && bulletContainerView3.getVisibility() == 0) || (bulletContainerView = LynxViewContainerManager.LIZLLL) == null) {
                return;
            }
            bulletContainerView.setVisibility(0);
        }
    };
    public static final C1157820g7t LJIIIIZZ = new InterfaceC714370RtQ() { // from class: X.0g7t
        @Override // X.InterfaceC714370RtQ
        public final boolean onKeyDown(int i, KeyEvent keyEvent) {
            boolean z;
            String string;
            if (i == 4) {
                Iterator<IViewLifeCycleListener> it = LynxViewContainerManager.LJFF.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (it.next().onBackPressed()) {
                            break;
                        }
                    } else if (LynxViewContainerManager.LJI()) {
                        LynxViewContainerManager.LJ();
                    }
                }
                z = true;
            } else {
                z = false;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            Intrinsics.checkNotNull(boolValueOf, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue = boolValueOf.booleanValue();
            if (zBooleanValue) {
                C0XNK c0xnk = C0XNK.LJII;
                String[] strArr = new String[2];
                strArr[0] = String.valueOf(i);
                if (keyEvent != null) {
                    string = keyEvent.toString();
                } else {
                    string = null;
                }
                strArr[1] = string;
                c0xnk.LJIILIIL("onKeyDown", false, strArr);
            }
            return zBooleanValue;
        }
    };

    public static Activity LIZIZ() {
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity == null) {
            return AppMonitor.INSTANCE.getCurrentActivity();
        }
        return topActivity;
    }

    public static boolean LJI() {
        BulletContainerView bulletContainerView = LIZLLL;
        if (bulletContainerView != null && bulletContainerView.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public static void LJIIIIZZ() {
        ThreadUtilsKt.runOnMainThread(AFLambdaS323S0000000_25.get$arr$(313));
    }

    public static void LJ() {
        BulletContainerView bulletContainerView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorTranslationX;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator listener;
        ALog.i("LynxViewContainerManager", " 隐藏任务页");
        BulletContainerView bulletContainerView2 = LIZLLL;
        if ((bulletContainerView2 == null || bulletContainerView2.getVisibility() != 8) && (bulletContainerView = LIZLLL) != null && (viewPropertyAnimatorAnimate = bulletContainerView.animate()) != null && (viewPropertyAnimatorTranslationX = viewPropertyAnimatorAnimate.translationX(ScreenUtils.getScreenWidth(bulletContainerView.getContext()))) != null && (duration = viewPropertyAnimatorTranslationX.setDuration(300L)) != null && (listener = duration.setListener(LJII)) != null) {
            listener.start();
        }
    }

    public static void LJIIJ() {
        ViewPropertyAnimator viewPropertyAnimatorTranslationX;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator listener;
        BulletContainerView bulletContainerView = LIZLLL;
        if (bulletContainerView != null) {
            if (bulletContainerView.getTranslationX() != ScreenUtils.getScreenWidth(bulletContainerView.getContext())) {
                bulletContainerView.setTranslationX(ScreenUtils.getScreenWidth(bulletContainerView.getContext()));
            }
            ALog.i("LynxViewContainerManager", "触发动画1");
            ViewPropertyAnimator viewPropertyAnimatorAnimate = bulletContainerView.animate();
            if (viewPropertyAnimatorAnimate != null && (viewPropertyAnimatorTranslationX = viewPropertyAnimatorAnimate.translationX(0.0f)) != null && (duration = viewPropertyAnimatorTranslationX.setDuration(300L)) != null && (listener = duration.setListener(LJII)) != null) {
                listener.start();
            }
        }
    }

    public static Uri LIZLLL(String str) {
        Uri uri;
        try {
            uri = Uri.parse(C1155910g4o.LIZ(C1155860g4j.LIZIZ(str)));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.tas1.new2.lyn109", "guri", "java/lang/Throwable", ProfileManager.VERSION);
            uri = Uri.parse(str);
        }
        Intrinsics.checkNotNull(uri);
        return uri;
    }

    public static boolean LJII(Activity activity) {
        Object parent;
        View view;
        if (activity != null) {
            BulletContainerView bulletContainerView = LIZLLL;
            Context context = null;
            if (bulletContainerView != null) {
                parent = bulletContainerView.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof View) && (view = (View) parent) != null) {
                context = view.getContext();
            }
            if (Intrinsics.areEqual(context, activity)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LIZ(IViewLifeCycleListener.Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = C1157830g7u.LIZ[event.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        Iterator<IViewLifeCycleListener> it = LJFF.iterator();
                        while (it.hasNext()) {
                            it.next().onDestroy();
                        }
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                Iterator<IViewLifeCycleListener> it2 = LJFF.iterator();
                while (it2.hasNext()) {
                    it2.next().onPause();
                }
                return;
            }
            Iterator<IViewLifeCycleListener> it3 = LJFF.iterator();
            while (it3.hasNext()) {
                it3.next().onResume();
            }
            return;
        }
        Iterator<IViewLifeCycleListener> it4 = LJFF.iterator();
        while (it4.hasNext()) {
            it4.next().LIZ(LIZLLL);
        }
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0g7r] */
    public static BulletContainerView LJFF(Activity activity, Uri uri) {
        Application application;
        ALog.i("LynxViewContainerManager", "initLynxViewContainer");
        boolean z = C1154420g2P.LIZ;
        if (!C1154420g2P.LIZJ) {
            C1154420g2P.LIZJ = true;
            IViewLifeCycleListener iViewLifeCycleListener = new IViewLifeCycleListener() { // from class: X.0g2N
                @Override // com.ss.android.ugc.aweme.goldbooster.taskpage.newcontainer.IViewLifeCycleListener
                public final void onPause() {
                    C1154420g2P.LIZ = false;
                }

                @Override // com.ss.android.ugc.aweme.goldbooster.taskpage.newcontainer.IViewLifeCycleListener
                public final void onResume() {
                }

                @Override // com.ss.android.ugc.aweme.goldbooster.taskpage.newcontainer.IViewLifeCycleListener
                public final void onDestroy() {
                    EventCenter.unregisterJsEventSubscriber("luckycatTaskPageBackEvent", C1154420g2P.LJFF);
                    EventCenter.unregisterJsEventSubscriber("luckycatTaskPageTriggerBackEvent", C1154420g2P.LJI);
                    C1154420g2P.LIZIZ = null;
                }

                @Override // com.ss.android.ugc.aweme.goldbooster.taskpage.newcontainer.IViewLifeCycleListener
                public final boolean onBackPressed() {
                    String sessionId;
                    if (C1154420g2P.LIZ) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        JSONObject jSONObject = new JSONObject();
                        try {
                            BulletContainerView bulletContainerView = C1154420g2P.LIZIZ;
                            if (bulletContainerView != null) {
                                sessionId = bulletContainerView.getSessionId();
                            } else {
                                sessionId = null;
                            }
                            jSONObject.put("instance_id", sessionId);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.tas1.new2.lyn132", "dointbace", "java/lang/Throwable", ProfileManager.VERSION);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("error msg = ");
                            sb.append(th.getMessage());
                            ALog.e("LynxViewContainerManager", StringBuilderCache.release(sb));
                        }
                        EventCenter.enqueueEvent(new Event("leavePageBackEvent", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
                        TransmitHandler transmitHandler = C1154420g2P.LIZLLL;
                        RunnableC1154440g2R runnableC1154440g2R = C1154420g2P.LJ;
                        QmiHandler.removeCallbacks2(transmitHandler, runnableC1154440g2R);
                        transmitHandler.postDelayed(runnableC1154440g2R, 1000L);
                        return true;
                    }
                    return false;
                }

                @Override // com.ss.android.ugc.aweme.goldbooster.taskpage.newcontainer.IViewLifeCycleListener
                public final void LIZ(BulletContainerView bulletContainerView) {
                    C1154420g2P.LIZIZ = bulletContainerView;
                    ALog.i("LynxViewContainerManager", "registerJsEventSubscriber is called.");
                    EventCenter.registerJsEventSubscriber("luckycatTaskPageBackEvent", C1154420g2P.LJFF);
                    EventCenter.registerJsEventSubscriber("luckycatTaskPageTriggerBackEvent", C1154420g2P.LJI);
                }
            };
            CopyOnWriteArrayList<IViewLifeCycleListener> copyOnWriteArrayList = LJFF;
            if (!copyOnWriteArrayList.contains(iViewLifeCycleListener)) {
                copyOnWriteArrayList.add(iViewLifeCycleListener);
            }
        }
        if (LJ == null) {
            AppMonitor.INSTANCE.getCurrentActivity();
            LJ = new Application.ActivityLifecycleCallbacks() { // from class: X.0g7r
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity activity2, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity2) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivitySaveInstanceState(Activity activity2, Bundle outState) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                    Intrinsics.checkNotNullParameter(outState, "outState");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStarted(Activity activity2) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStopped(Activity activity2) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityPaused(Activity activity2) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                    if (LynxViewContainerManager.LJII(activity2) && LynxViewContainerManager.LJI()) {
                        BulletContainerView bulletContainerView = LynxViewContainerManager.LIZLLL;
                        if (bulletContainerView != null) {
                            bulletContainerView.onEnterBackground();
                        }
                        LynxViewContainerManager.LIZ(IViewLifeCycleListener.Event.VIEW_PAUSE);
                        ALog.i("LynxViewContainerManager", "onEnterBackground");
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityResumed(Activity activity2) {
                    Context context;
                    MutableContextWrapper mutableContextWrapper;
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                    if (LynxViewContainerManager.LJII(activity2) && LynxViewContainerManager.LJI()) {
                        BulletContainerView bulletContainerView = LynxViewContainerManager.LIZLLL;
                        if (bulletContainerView != null) {
                            bulletContainerView.onEnterForeground();
                        }
                        LynxViewContainerManager.LIZ(IViewLifeCycleListener.Event.VIEW_RESUME);
                        ALog.i("LynxViewContainerManager", "onEnterForeground");
                    }
                    boolean z2 = activity2 instanceof IMainActivity;
                    LynxViewContainerManager.LIZ = z2;
                    BulletContainerView bulletContainerView2 = LynxViewContainerManager.LIZLLL;
                    FragmentActivity fragmentActivity = null;
                    if (bulletContainerView2 != null) {
                        context = bulletContainerView2.getContext();
                    } else {
                        context = null;
                    }
                    if ((context instanceof MutableContextWrapper) && (mutableContextWrapper = (MutableContextWrapper) context) != null) {
                        mutableContextWrapper.setBaseContext(activity2);
                    }
                    if ((activity2 instanceof AnonymousClass1463) && !LynxViewContainerManager.LJI() && LynxViewContainerManager.LIZIZ) {
                        LynxViewContainerManager.LIZIZ = false;
                        IInterceptVideoPlay iInterceptVideoPlayLIZJ = InterceptVideoPlayImpl.LIZJ();
                        if (activity2 instanceof FragmentActivity) {
                            fragmentActivity = (FragmentActivity) activity2;
                        }
                        iInterceptVideoPlayLIZJ.LIZIZ(false, "ug_task_page_container", "LynxViewContainerManager", fragmentActivity, false, true, null);
                    }
                    if (z2 && !LynxViewContainerManager.LJI() && LynxViewContainerManager.LIZJ) {
                        LynxViewContainerManager.LIZJ = false;
                        IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
                        if (iGoldBoosterServiceLIZ != null) {
                            BehaviorSubject<Boolean> behaviorSubjectLuckyCatFragmentChange = iGoldBoosterServiceLIZ.luckyCatFragmentChange();
                            Boolean bool = Boolean.FALSE;
                            behaviorSubjectLuckyCatFragmentChange.onNext(bool);
                            iGoldBoosterServiceLIZ.luckyCatVisibleChange().onNext(bool);
                        }
                    }
                }
            };
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            if ((applicationContext instanceof Application) && (application = (Application) applicationContext) != null) {
                application.registerActivityLifecycleCallbacks(LJ);
            }
        }
        BulletContainerView bulletContainerView = new BulletContainerView(new MutableContextWrapper(activity), null, 0);
        bulletContainerView.setMCurrentScene(Scenes.AbsActivity);
        bulletContainerView.bind("BDUG_BID");
        IViewService iViewService = (IViewService) ServiceCenter.Companion.instance().get("BDUG_BID", IViewService.class);
        if (iViewService != null) {
            bulletContainerView.setLoadingView(iViewService);
            bulletContainerView.setErrorView(iViewService, AFLambdaS323S0000000_25.get$arr$(312), new ALambdaS856S0100000_25(bulletContainerView, 196));
        }
        bulletContainerView.loadUri(uri, null, LJI);
        bulletContainerView.setId(R.id.r9u);
        SceneContextHookUtil.setViewInvokePoint(bulletContainerView, "com.ss.android.ugc.aweme.goldbooster.taskpage.newcontainer.LynxViewContainerManager.initLynxViewContainer()");
        return bulletContainerView;
    }

    public static BulletContainerView LIZJ(Activity ownerActivity, String url, String from) {
        Context context;
        ViewParent parent;
        BulletContainerView bulletContainerView;
        ViewGroup viewGroup;
        MutableContextWrapper mutableContextWrapper;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(ownerActivity, "ownerActivity");
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getOrCreateContainerView");
        sb.append(url);
        sb.append(", ownerActivity");
        sb.append(ownerActivity);
        ALog.i("LynxViewContainerManager", StringBuilderCache.release(sb));
        BulletContainerView bulletContainerView2 = LIZLLL;
        if (bulletContainerView2 != null && bulletContainerView2.hasKitView()) {
            BulletContainerView bulletContainerView3 = LIZLLL;
            if (bulletContainerView3 != null) {
                context = bulletContainerView3.getContext();
            } else {
                context = null;
            }
            if ((context instanceof MutableContextWrapper) && (mutableContextWrapper = (MutableContextWrapper) context) != null) {
                mutableContextWrapper.setBaseContext(ownerActivity);
            }
            BulletContainerView bulletContainerView4 = LIZLLL;
            if (bulletContainerView4 != null) {
                parent = bulletContainerView4.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, LIZLLL);
            }
            if (Intrinsics.areEqual(from, "from_out_link") && (bulletContainerView = LIZLLL) != null) {
                bulletContainerView.loadUri(LIZLLL(url), null, LJI);
            }
        } else {
            BulletContainerView bulletContainerView5 = LIZLLL;
            if (bulletContainerView5 != null && !bulletContainerView5.hasKitView()) {
                LJIIIIZZ();
            }
            BulletContainerView bulletContainerViewLJFF = LJFF(ownerActivity, LIZLLL(url));
            bulletContainerViewLJFF.setTranslationX(ScreenUtils.getScreenWidth(bulletContainerViewLJFF.getContext()));
            LIZLLL = bulletContainerViewLJFF;
            LIZ(IViewLifeCycleListener.Event.VIEW_CREATED);
        }
        return LIZLLL;
    }

    public static void LJIIIZ(final Context context, final String url, final String from) {
        boolean z;
        BulletContainerView bulletContainerView;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showLynxContainerView activity:");
        sb.append(context);
        sb.append(", url: ");
        sb.append(url);
        sb.append(", from");
        sb.append(from);
        ALog.i("LynxViewContainerManager", StringBuilderCache.release(sb));
        if (LIZLLL == null) {
            z = true;
        } else {
            z = false;
        }
        C1144230fly.LJ("lynxview", from, z, false);
        if (!(context instanceof AnonymousClass1463) && !(context instanceof IMainActivity)) {
            if (LJI() && (bulletContainerView = LIZLLL) != null && bulletContainerView.hasKitView() && Intrinsics.areEqual(from, "from_out_link") && LIZ) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("当前页面是任务页,并且来自外部链接，需要重行加载URL");
                sb2.append(url);
                sb2.append(", context: ");
                sb2.append(context);
                ALog.i("LynxViewContainerManager", StringBuilderCache.release(sb2));
                ThreadUtils.LIZIZ(new Runnable() { // from class: X.0g7v
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        BulletContainerView bulletContainerView2 = LynxViewContainerManager.LIZLLL;
                        if (bulletContainerView2 != null) {
                            bulletContainerView2.loadUri(LynxViewContainerManager.LIZLLL(url), null, LynxViewContainerManager.LJI);
                        }
                    }
                });
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("当前页面非任务页,需要启动新页面");
            sb3.append(url);
            sb3.append(", context: ");
            sb3.append(context);
            ALog.i("LynxViewContainerManager", StringBuilderCache.release(sb3));
            if (context == null && (context = LIZIZ()) == null) {
                context = AppContextManager.INSTANCE.getApplicationContext();
            }
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) TaskPageViewActivity.class);
            intent.putExtra("enter_from", from);
            intent.putExtra("url", url);
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            intent.addFlags(67108864);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            return;
        }
        ThreadUtils.LIZIZ(new Runnable(context, url, from) { // from class: X.0g7q
            public CallbackRunnable _d_p;
            public final /* synthetic */ Context a;
            public final /* synthetic */ String b;

            @Override // java.lang.Runnable
            public final void run() {
                Activity activity;
                ViewGroup viewGroup;
                ViewParent parent;
                ViewGroup viewGroup2;
                boolean z2 = LynxViewContainerManager.LIZ;
                Context context2 = this.a;
                String str = this.b;
                ViewParent parent2 = null;
                if ((context2 instanceof Activity) && (activity = (Activity) context2) != null && (viewGroup = (ViewGroup) activity.findViewById(android.R.id.content)) != null) {
                    BulletContainerView bulletContainerView2 = LynxViewContainerManager.LIZLLL;
                    if (bulletContainerView2 != null && bulletContainerView2.hasKitView()) {
                        BulletContainerView bulletContainerView3 = LynxViewContainerManager.LIZLLL;
                        if (bulletContainerView3 != null) {
                            parent = bulletContainerView3.getParent();
                        } else {
                            parent = null;
                        }
                        if (!Intrinsics.areEqual(parent, viewGroup)) {
                            BulletContainerView bulletContainerView4 = LynxViewContainerManager.LIZLLL;
                            if (bulletContainerView4 != null) {
                                parent2 = bulletContainerView4.getParent();
                            }
                            if ((parent2 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent2) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, LynxViewContainerManager.LIZLLL);
                            }
                            viewGroup.addView(LynxViewContainerManager.LIZLLL, -1, -1);
                        }
                    } else {
                        BulletContainerView bulletContainerView5 = LynxViewContainerManager.LIZLLL;
                        if (bulletContainerView5 != null && !bulletContainerView5.hasKitView()) {
                            LynxViewContainerManager.LJIIIIZZ();
                        }
                        BulletContainerView bulletContainerViewLJFF = LynxViewContainerManager.LJFF((Activity) context2, LynxViewContainerManager.LIZLLL(str));
                        bulletContainerViewLJFF.setTranslationX(ScreenUtils.getScreenWidth(context2));
                        LynxViewContainerManager.LIZLLL = bulletContainerViewLJFF;
                        viewGroup.addView(bulletContainerViewLJFF, -1, -1);
                        LynxViewContainerManager.LIZ(IViewLifeCycleListener.Event.VIEW_CREATED);
                    }
                    LynxViewContainerManager.LJIIJ();
                }
            }
        });
    }
}
