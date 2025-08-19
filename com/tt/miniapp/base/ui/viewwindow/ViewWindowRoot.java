package com.tt.miniapp.base.ui.viewwindow;

import X.C0XNL;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.frontendapiinterface.IBackPress;
import com.tt.frontendapiinterface.OnStartPageListener;
import com.tt.frontendapiinterface.PriorityDispatchBackPressedHandler;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.base.ui.viewwindow.ViewWindow;
import com.tt.miniapp.base.ui.viewwindow.ViewWindowRoot;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public abstract class ViewWindowRoot<VIEW_WINDOW extends ViewWindow<VIEW_WINDOW, VIEW_WINDOW_ROOT>, VIEW_WINDOW_ROOT extends ViewWindowRoot<VIEW_WINDOW, VIEW_WINDOW_ROOT>> extends FrameLayout implements IBackPress, ByteXGenericLifecycleObserver {
    public static final Companion Companion = new Companion();
    public volatile boolean cancelRemoveViewsFlag;
    public FragmentActivity mAttachActivity;
    public WeakReference<FragmentActivity> mBindActivityRef;
    public final FrameLayout mBulletWindowContainer;
    public final Context mContext;
    public final FrameLayout mDialogContainer;
    public final ArrayList<PriorityDispatchBackPressedHandler> mDispatchBackPressedHandlerList;
    public final FrameLayout mFloatingCapsuleViewContainer;
    public final HashSet<LifecycleListener> mLifeCycleListeners;
    public final FrameLayout mMenuViewWindowContainer;
    public final LinkedList<VIEW_WINDOW> mMenuViewWindowList;
    public final FrameLayout mNormalViewWindowContainer;
    public final LinkedList<VIEW_WINDOW> mNormalViewWindowList;
    public final ArrayList<OnStartPageListener> mStartPageListenerList;

    public static final class Companion {
    }

    public interface LifecycleListener {
        void onActivityDestroy();

        void onActivityPause();

        void onActivityResume();

        void onAttachToWindow();

        void onDetachToWindow();
    }

    public void clearPageStatus() {
    }

    public boolean com_tt_miniapp_base_ui_viewwindow_ViewWindowRoot__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.tt.frontendapiinterface.IBackPress
    public boolean onBackPressed(int i, ExitReason exitReason, String str) {
        Intrinsics.checkNotNullParameter(exitReason, "exitReason");
        return false;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            dispatchOnActivityPause();
            return;
        }
        if (event == Lifecycle.Event.ON_RESUME) {
            dispatchOnActivityResume();
        } else if (event == Lifecycle.Event.ON_STOP) {
            dispatchOnActivityStop();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            dispatchOnActivityDestroy();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_base_ui_viewwindow_ViewWindowRoot_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final FragmentActivity getActivity() {
        return this.mAttachActivity;
    }

    public final FrameLayout getDialogContainer() {
        return this.mDialogContainer;
    }

    public final FrameLayout getFloatingCapsuleViewContainer() {
        return this.mFloatingCapsuleViewContainer;
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final FrameLayout getMDialogContainer() {
        return this.mDialogContainer;
    }

    public final ArrayList<PriorityDispatchBackPressedHandler> getMDispatchBackPressedHandlerList() {
        return this.mDispatchBackPressedHandlerList;
    }

    public final FrameLayout getMFloatingCapsuleViewContainer() {
        return this.mFloatingCapsuleViewContainer;
    }

    public final LinkedList<VIEW_WINDOW> getMMenuViewWindowList() {
        return this.mMenuViewWindowList;
    }

    public final LinkedList<VIEW_WINDOW> getMNormalViewWindowList() {
        return this.mNormalViewWindowList;
    }

    public final ArrayList<OnStartPageListener> getMStartPageListenerList() {
        return this.mStartPageListenerList;
    }

    public final int getMenuViewWindowCount() {
        return this.mMenuViewWindowList.size();
    }

    public final int getNormalViewWindowCount() {
        return this.mNormalViewWindowList.size();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void dispatchOnActivityStop() {
        ViewWindow topNormalViewWindow = getTopNormalViewWindow();
        if (topNormalViewWindow != null) {
            topNormalViewWindow.doStop();
        }
    }

    public Lifecycle getActivityLifecycle() {
        FragmentActivity fragmentActivity = this.mAttachActivity;
        if (fragmentActivity != null) {
            return fragmentActivity.getLifecycle();
        }
        return null;
    }

    public final List<VIEW_WINDOW> getAllStacksViewList() {
        return CollectionsKt___CollectionsKt.plus((Collection) this.mNormalViewWindowList, (Iterable) this.mMenuViewWindowList);
    }

    public final VIEW_WINDOW getTopMenuViewWindow() {
        return (VIEW_WINDOW) CollectionsKt___CollectionsKt.lastOrNull((List) this.mMenuViewWindowList);
    }

    public final VIEW_WINDOW getTopNormalViewWindow() {
        return (VIEW_WINDOW) CollectionsKt___CollectionsKt.lastOrNull((List) this.mNormalViewWindowList);
    }

    public final VIEW_WINDOW getTopViewInAllStacks() {
        VIEW_WINDOW view_window = (VIEW_WINDOW) getTopMenuViewWindow();
        if (view_window == null) {
            return (VIEW_WINDOW) getTopNormalViewWindow();
        }
        return view_window;
    }

    public final int getViewWindowCountInAllStacks() {
        return getNormalViewWindowCount() + getMenuViewWindowCount();
    }

    private final void notifyStartPageListener() {
        Iterator<OnStartPageListener> it = this.mStartPageListenerList.iterator();
        while (it.hasNext()) {
            it.next().onStartPage();
        }
    }

    public final void closeBulletView() {
        int childCount = this.mBulletWindowContainer.getChildCount();
        for (int i = 0; i < childCount; i++) {
            UIUtils.removeParentView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.mBulletWindowContainer, i));
        }
    }

    public void dispatchAttachWindow() {
        Iterator<LifecycleListener> it = this.mLifeCycleListeners.iterator();
        while (it.hasNext()) {
            it.next().onAttachToWindow();
        }
    }

    public void dispatchDetachWindow() {
        Iterator<LifecycleListener> it = this.mLifeCycleListeners.iterator();
        while (it.hasNext()) {
            it.next().onDetachToWindow();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        Lifecycle lifecycle;
        super.onDetachedFromWindow();
        FragmentActivity fragmentActivity = this.mAttachActivity;
        if (fragmentActivity != null && (lifecycle = fragmentActivity.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        this.mAttachActivity = null;
        dispatchDetachWindow();
    }

    public final boolean dispatchBackPressed() {
        CollectionsKt__MutableCollectionsJVMKt.sort(this.mDispatchBackPressedHandlerList);
        Iterator<PriorityDispatchBackPressedHandler> it = this.mDispatchBackPressedHandlerList.iterator();
        while (it.hasNext()) {
            if (it.next().dispatchBackPressed()) {
                return true;
            }
        }
        return false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void dispatchOnActivityDestroy() {
        Iterator<VIEW_WINDOW> it = this.mNormalViewWindowList.iterator();
        while (it.hasNext()) {
            it.next().doOnActivityDestroy();
        }
        Iterator<LifecycleListener> it2 = this.mLifeCycleListeners.iterator();
        while (it2.hasNext()) {
            it2.next().onActivityDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void dispatchOnActivityPause() {
        ViewWindow topNormalViewWindow = getTopNormalViewWindow();
        if (topNormalViewWindow != null) {
            topNormalViewWindow.doOnActivityPause();
            topNormalViewWindow.doPause(0);
        }
        Iterator<LifecycleListener> it = this.mLifeCycleListeners.iterator();
        while (it.hasNext()) {
            it.next().onActivityPause();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void dispatchOnActivityResume() {
        ViewWindow topNormalViewWindow = getTopNormalViewWindow();
        if (topNormalViewWindow != null) {
            topNormalViewWindow.doOnActivityResume();
            topNormalViewWindow.doResume(0);
        }
        Iterator<LifecycleListener> it = this.mLifeCycleListeners.iterator();
        while (it.hasNext()) {
            it.next().onActivityResume();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        FragmentActivity fragmentActivity;
        Lifecycle lifecycle;
        super.onAttachedToWindow();
        Activity activity = UIUtils.getActivity(this);
        if (activity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) activity;
        } else {
            WeakReference<FragmentActivity> weakReference = this.mBindActivityRef;
            if (weakReference != null) {
                fragmentActivity = weakReference.get();
            } else {
                fragmentActivity = null;
            }
        }
        this.mAttachActivity = fragmentActivity;
        if (fragmentActivity != null && (lifecycle = fragmentActivity.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        dispatchAttachWindow();
    }

    public final void setCancelRemoveViewsFlag(boolean z) {
        this.cancelRemoveViewsFlag = z;
    }

    public final void bindActivityRef(WeakReference<FragmentActivity> activityRef) {
        Intrinsics.checkNotNullParameter(activityRef, "activityRef");
        this.mBindActivityRef = activityRef;
    }

    private final boolean removeNormalViewWindowWithLock(VIEW_WINDOW view_window) {
        boolean zRemove;
        synchronized (this.mNormalViewWindowList) {
            zRemove = this.mNormalViewWindowList.remove(view_window);
        }
        return zRemove;
    }

    public final void addDispatchBackPressedHandler(PriorityDispatchBackPressedHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.mDispatchBackPressedHandlerList.add(handler);
    }

    public final void addLifeCycleListener(LifecycleListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mLifeCycleListeners.add(listener);
    }

    public final void addStartPageListener(OnStartPageListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mStartPageListenerList.add(listener);
    }

    public void onChildViewSwipedBack(VIEW_WINDOW viewWindow) {
        Intrinsics.checkNotNullParameter(viewWindow, "viewWindow");
        closeViewWindow(viewWindow);
    }

    public final void removeDispatchBackPressedHandler(PriorityDispatchBackPressedHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.mDispatchBackPressedHandlerList.remove(handler);
    }

    public final void removeLifeCycleListener(LifecycleListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mLifeCycleListeners.remove(listener);
    }

    public final void removeStartPageListener(OnStartPageListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mStartPageListenerList.remove(listener);
    }

    public void onChildViewSwipedCancel(VIEW_WINDOW viewWindow) {
        Intrinsics.checkNotNullParameter(viewWindow, "viewWindow");
        ViewWindow viewWindowFindPreviousViewWindow = findPreviousViewWindow(viewWindow);
        if (viewWindowFindPreviousViewWindow != null) {
            viewWindowFindPreviousViewWindow.setVisibility(4);
        }
    }

    public void onChildViewSwipedStart(VIEW_WINDOW viewWindow) {
        Intrinsics.checkNotNullParameter(viewWindow, "viewWindow");
        ViewWindow viewWindowFindPreviousViewWindow = findPreviousViewWindow(viewWindow);
        if (viewWindowFindPreviousViewWindow != null) {
            viewWindowFindPreviousViewWindow.setVisibility(0);
        }
    }

    public final void showBulletContainer(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (v.getParent() == null) {
            this.mBulletWindowContainer.addView(v);
        }
    }

    public final VIEW_WINDOW findPreviousViewWindow(VIEW_WINDOW view_window) {
        int iIndexOf = this.mMenuViewWindowList.indexOf(view_window);
        if (iIndexOf > 0) {
            return this.mMenuViewWindowList.get(iIndexOf - 1);
        }
        if (iIndexOf == 0) {
            return (VIEW_WINDOW) getTopNormalViewWindow();
        }
        int iIndexOf2 = this.mNormalViewWindowList.indexOf(view_window);
        if (iIndexOf2 > 0) {
            return this.mNormalViewWindowList.get(iIndexOf2 - 1);
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewWindowRoot(Context mContext) {
        super(mContext);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.mContext = mContext;
        this.mNormalViewWindowList = new LinkedList<>();
        this.mMenuViewWindowList = new LinkedList<>();
        this.mDispatchBackPressedHandlerList = new ArrayList<>();
        this.mStartPageListenerList = new ArrayList<>();
        FrameLayout frameLayout = new FrameLayout(mContext);
        this.mMenuViewWindowContainer = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(mContext);
        this.mBulletWindowContainer = frameLayout2;
        FrameLayout frameLayout3 = new FrameLayout(mContext);
        this.mNormalViewWindowContainer = frameLayout3;
        FrameLayout frameLayout4 = new FrameLayout(getContext());
        this.mFloatingCapsuleViewContainer = frameLayout4;
        FrameLayout frameLayout5 = new FrameLayout(getContext());
        this.mDialogContainer = frameLayout5;
        addView(frameLayout3);
        addView(frameLayout2);
        addView(frameLayout);
        addView(frameLayout5);
        addView(frameLayout4);
        this.mLifeCycleListeners = new HashSet<>();
    }

    public final void closeViewWindow(VIEW_WINDOW v) {
        Intrinsics.checkNotNullParameter(v, "v");
        ViewWindow topViewInAllStacks = getTopViewInAllStacks();
        ViewWindow viewWindowFindPreviousViewWindow = findPreviousViewWindow(v);
        if (!this.mMenuViewWindowList.remove(v) && !removeNormalViewWindowWithLock(v)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Closing a invalid view window: ");
            sb.append(v);
            DebugUtil.logOrThrow("ViewWindowRoot", StringBuilderCache.release(sb));
        } else {
            UIUtils.removeParentView(v);
        }
        if (v == topViewInAllStacks) {
            v.doPause(1);
            ViewWindow topViewInAllStacks2 = getTopViewInAllStacks();
            if (topViewInAllStacks2 != null) {
                topViewInAllStacks2.doResume(1);
            }
        }
        if (v.getVisibility() == 0 && viewWindowFindPreviousViewWindow != null) {
            viewWindowFindPreviousViewWindow.setVisibility(0);
        }
        v.doFinish();
    }

    public final void showNormalViewWindow(VIEW_WINDOW v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (v.getParent() == null) {
            ViewWindow topNormalViewWindow = getTopNormalViewWindow();
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type VIEW_WINDOW_ROOT of com.tt.miniapp.base.ui.viewwindow.ViewWindowRoot");
            v.doOnCreate(this);
            synchronized (this.mNormalViewWindowList) {
                this.mNormalViewWindowList.addLast(v);
            }
            this.mNormalViewWindowContainer.addView(v);
            if (getTopViewInAllStacks() == v) {
                if (topNormalViewWindow != null) {
                    topNormalViewWindow.doPause(1);
                }
                v.doResume(1);
            }
            if (topNormalViewWindow != null && topNormalViewWindow.getVisibility() == 4) {
                v.setVisibility(4);
            }
            ViewWindow viewWindowFindPreviousViewWindow = findPreviousViewWindow(v);
            if (viewWindowFindPreviousViewWindow != null) {
                viewWindowFindPreviousViewWindow.setVisibility(4);
            }
            notifyStartPageListener();
            return;
        }
        throw new RuntimeException("view is already added on window");
    }

    public static boolean com_tt_miniapp_base_ui_viewwindow_ViewWindowRoot_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ViewWindowRoot viewWindowRoot, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(viewWindowRoot.com_tt_miniapp_base_ui_viewwindow_ViewWindowRoot__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, viewWindowRoot);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.ba.ui.vie24.ViewWindowRoot", "com_tt_miniapp_base_ui_viewwindow_ViewWindowRoot_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void destroyAllViewWindow(long j, final boolean z, final MiniAppContext miniAppContext) {
        ViewWindow topViewInAllStacks = getTopViewInAllStacks();
        if (topViewInAllStacks != null) {
            topViewInAllStacks.doPause(1);
        }
        setCancelRemoveViewsFlag(false);
        BdpPool.postMain(j, new Runnable(this) { // from class: com.tt.miniapp.base.ui.viewwindow.ViewWindowRoot.destroyAllViewWindow.1
            public CallbackRunnable _d_p;
            public final /* synthetic */ ViewWindowRoot<VIEW_WINDOW, VIEW_WINDOW_ROOT> this$0;

            {
                this.this$0 = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                JsRuntimeService jsRuntimeService;
                if (this.this$0.cancelRemoveViewsFlag) {
                    return;
                }
                LinkedList<VIEW_WINDOW> mMenuViewWindowList = this.this$0.getMMenuViewWindowList();
                ViewWindowRoot<VIEW_WINDOW, VIEW_WINDOW_ROOT> viewWindowRoot = this.this$0;
                Iterator<VIEW_WINDOW> it = mMenuViewWindowList.iterator();
                while (it.hasNext()) {
                    VIEW_WINDOW next = it.next();
                    next.doFinish();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewWindowRoot.mMenuViewWindowContainer, next);
                }
                this.this$0.getMMenuViewWindowList().clear();
                LinkedList<VIEW_WINDOW> mNormalViewWindowList = this.this$0.getMNormalViewWindowList();
                ViewWindowRoot<VIEW_WINDOW, VIEW_WINDOW_ROOT> viewWindowRoot2 = this.this$0;
                Iterator<VIEW_WINDOW> it2 = mNormalViewWindowList.iterator();
                while (it2.hasNext()) {
                    VIEW_WINDOW next2 = it2.next();
                    next2.doFinish();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewWindowRoot2.mNormalViewWindowContainer, next2);
                }
                LinkedList<VIEW_WINDOW> mNormalViewWindowList2 = this.this$0.getMNormalViewWindowList();
                ViewWindowRoot<VIEW_WINDOW, VIEW_WINDOW_ROOT> viewWindowRoot3 = this.this$0;
                synchronized (mNormalViewWindowList2) {
                    viewWindowRoot3.getMNormalViewWindowList().clear();
                }
                this.this$0.closeBulletView();
                if (z) {
                    this.this$0.clearPageStatus();
                    MiniAppContext miniAppContext2 = miniAppContext;
                    if (miniAppContext2 != null && (jsRuntimeService = (JsRuntimeService) miniAppContext2.getService(JsRuntimeService.class)) != null) {
                        jsRuntimeService.sendMsgToJsCore("onAppDestroyPages", null);
                    }
                }
            }
        });
    }

    public void dispatchActivityResult(int i, int i2, Intent data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Iterator<VIEW_WINDOW> it = this.mNormalViewWindowList.iterator();
        while (it.hasNext()) {
            it.next().doOnActivityResult(i, i2, data);
        }
    }

    public final void closeViewWindowWithAnim(final VIEW_WINDOW v, int i, final Animation.AnimationListener animationListener) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(v, "v");
        ViewWindow topViewInAllStacks = getTopViewInAllStacks();
        ViewWindow viewWindowFindPreviousViewWindow = findPreviousViewWindow(v);
        if (!this.mMenuViewWindowList.remove(v) && !removeNormalViewWindowWithLock(v)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Closing a invalid view window: ");
            sb.append(v);
            DebugUtil.logOrThrow("ViewWindowRoot", StringBuilderCache.release(sb));
        }
        if (v == topViewInAllStacks) {
            v.doPause(1);
            ViewWindow topViewInAllStacks2 = getTopViewInAllStacks();
            if (topViewInAllStacks2 != null) {
                topViewInAllStacks2.doResume(1);
            }
        }
        if (v.getVisibility() == 0 && viewWindowFindPreviousViewWindow != null) {
            viewWindowFindPreviousViewWindow.setVisibility(0);
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.mContext, i);
        animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.tt.miniapp.base.ui.viewwindow.ViewWindowRoot$closeViewWindowWithAnim$1$1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
                Animation.AnimationListener animationListener2 = animationListener;
                if (animationListener2 != null) {
                    animationListener2.onAnimationRepeat(animation);
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                Animation.AnimationListener animationListener2 = animationListener;
                if (animationListener2 != null) {
                    animationListener2.onAnimationStart(animation);
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                FrameLayout frameLayout = this;
                final ViewWindow viewWindow = v;
                TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: com.tt.miniapp.base.ui.viewwindow.ViewWindowRoot$closeViewWindowWithAnim$1$1$onAnimationEnd$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        UIUtils.removeParentView(viewWindow);
                        viewWindow.doFinish();
                    }
                });
                Animation.AnimationListener animationListener2 = animationListener;
                if (animationListener2 != null) {
                    animationListener2.onAnimationEnd(animation);
                }
            }
        });
        v.startAnimation(animationLoadAnimation);
    }

    public final void showMenuViewWindowWithAnim(final VIEW_WINDOW v, int i, final Animation.AnimationListener animationListener) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(v, "v");
        if (v.getParent() == null) {
            ViewWindow topViewInAllStacks = getTopViewInAllStacks();
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type VIEW_WINDOW_ROOT of com.tt.miniapp.base.ui.viewwindow.ViewWindowRoot");
            v.doOnCreate(this);
            this.mMenuViewWindowList.addLast(v);
            this.mMenuViewWindowContainer.addView(v);
            if (topViewInAllStacks != null) {
                topViewInAllStacks.doPause(1);
            }
            v.doResume(1);
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.mContext, i);
            animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.tt.miniapp.base.ui.viewwindow.ViewWindowRoot$showMenuViewWindowWithAnim$1$1
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                    Animation.AnimationListener animationListener2 = animationListener;
                    if (animationListener2 != null) {
                        animationListener2.onAnimationRepeat(animation);
                    }
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                    Animation.AnimationListener animationListener2 = animationListener;
                    if (animationListener2 != null) {
                        animationListener2.onAnimationStart(animation);
                    }
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    ViewWindow viewWindowFindPreviousViewWindow = this.findPreviousViewWindow(v);
                    if (viewWindowFindPreviousViewWindow != null) {
                        viewWindowFindPreviousViewWindow.setVisibility(4);
                    }
                    Animation.AnimationListener animationListener2 = animationListener;
                    if (animationListener2 != null) {
                        animationListener2.onAnimationEnd(animation);
                    }
                }
            });
            v.startAnimation(animationLoadAnimation);
            notifyStartPageListener();
            return;
        }
        throw new RuntimeException("view is already added on window");
    }

    public final void showNormalViewWindowWithAnim(final VIEW_WINDOW v, int i, final Animation.AnimationListener animationListener) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(v, "v");
        if (v.getParent() == null) {
            ViewWindow topNormalViewWindow = getTopNormalViewWindow();
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type VIEW_WINDOW_ROOT of com.tt.miniapp.base.ui.viewwindow.ViewWindowRoot");
            v.doOnCreate(this);
            synchronized (this.mNormalViewWindowList) {
                this.mNormalViewWindowList.addLast(v);
            }
            this.mNormalViewWindowContainer.addView(v);
            if (getTopViewInAllStacks() == v) {
                if (topNormalViewWindow != null) {
                    topNormalViewWindow.doPause(1);
                }
                v.doResume(1);
            }
            if (topNormalViewWindow != null && topNormalViewWindow.getVisibility() == 4) {
                v.setVisibility(4);
            }
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.mContext, i);
            animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.tt.miniapp.base.ui.viewwindow.ViewWindowRoot$showNormalViewWindowWithAnim$2$1
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                    Animation.AnimationListener animationListener2 = animationListener;
                    if (animationListener2 != null) {
                        animationListener2.onAnimationRepeat(animation);
                    }
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                    Animation.AnimationListener animationListener2 = animationListener;
                    if (animationListener2 != null) {
                        animationListener2.onAnimationStart(animation);
                    }
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    ViewWindow viewWindowFindPreviousViewWindow = this.findPreviousViewWindow(v);
                    if (viewWindowFindPreviousViewWindow != null) {
                        viewWindowFindPreviousViewWindow.setVisibility(4);
                    }
                    Animation.AnimationListener animationListener2 = animationListener;
                    if (animationListener2 != null) {
                        animationListener2.onAnimationEnd(animation);
                    }
                }
            });
            v.startAnimation(animationLoadAnimation);
            notifyStartPageListener();
            return;
        }
        throw new RuntimeException("view is already added on window");
    }

    public static /* synthetic */ void closeViewWindowWithAnim$default(ViewWindowRoot viewWindowRoot, ViewWindow viewWindow, int i, Animation.AnimationListener animationListener, int i2, Object obj) throws Resources.NotFoundException {
        if (obj == null) {
            if ((i2 & 4) != 0) {
                animationListener = null;
            }
            viewWindowRoot.closeViewWindowWithAnim(viewWindow, i, animationListener);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: closeViewWindowWithAnim");
    }

    public static /* synthetic */ void destroyAllViewWindow$default(ViewWindowRoot viewWindowRoot, long j, boolean z, MiniAppContext miniAppContext, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                miniAppContext = null;
            }
            viewWindowRoot.destroyAllViewWindow(j, z, miniAppContext);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: destroyAllViewWindow");
    }
}
