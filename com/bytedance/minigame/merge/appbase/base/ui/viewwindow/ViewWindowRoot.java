package com.bytedance.minigame.merge.appbase.base.ui.viewwindow;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.minigame.merge.appbase.base.ui.viewwindow.ViewWindow;
import com.bytedance.minigame.merge.appbase.utils.BaseUIUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public abstract class ViewWindowRoot<T extends ViewWindow> {
    public static final Companion Companion = new Companion();
    public Activity activity;
    public boolean allowInterceptingActivityLifecycle;
    public final ViewWindowContainer container;
    public final Context mContext;
    public final LinkedList<T> mViewWindowList;

    public static final class Companion {
    }

    public void onViewWindowAllClosed() {
    }

    public final Activity getActivity() {
        return this.activity;
    }

    public final boolean getAllowInterceptingActivityLifecycle() {
        return this.allowInterceptingActivityLifecycle;
    }

    public final ViewWindowContainer getContainer() {
        return this.container;
    }

    public final Context getContext() {
        return this.mContext;
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final LinkedList<T> getMViewWindowList() {
        return this.mViewWindowList;
    }

    public final void dispatchOnActivityPause() {
        dispatchOnActivityPause(true);
    }

    public final void dispatchOnActivityResume() {
        dispatchOnActivityResume(true);
    }

    public int getActivityLifecycleState() {
        return ViewWindowManager.getActivityLifecycleState(this.activity);
    }

    public final int getViewWindowCount() {
        return this.mViewWindowList.size();
    }

    public final T getTopView() {
        return (T) CollectionsKt___CollectionsKt.lastOrNull((List) this.mViewWindowList);
    }

    public final void dispatchOnActivityDestroy() {
        Iterator<T> it = this.mViewWindowList.iterator();
        while (it.hasNext()) {
            it.next().doOnActivityDestroy();
        }
    }

    public boolean onBackPressed() {
        if (getViewWindowCount() > 1) {
            ViewWindow topView = getTopView();
            if (topView != null && !topView.onBackPressed()) {
                topView.finish();
            }
            return true;
        }
        return false;
    }

    public final void closeAllViewWindow() {
        Iterator<T> it = this.mViewWindowList.iterator();
        while (it.hasNext()) {
            T next = it.next();
            next.doPause(1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.container, next);
            next.doFinish();
        }
        this.mViewWindowList.clear();
    }

    public final void setAllowInterceptingActivityLifecycle(boolean z) {
        this.allowInterceptingActivityLifecycle = z;
    }

    public final void bindActivity(Activity a) {
        Intrinsics.checkNotNullParameter(a, "a");
        this.activity = a;
        dispatchActivityBind(a);
    }

    public void onChildViewSwipedBack(T viewWindow) {
        Intrinsics.checkNotNullParameter(viewWindow, "viewWindow");
        closeViewWindow(viewWindow);
    }

    private final void dispatchActivityBind(Activity activity) {
        Iterator<T> it = this.mViewWindowList.iterator();
        while (it.hasNext()) {
            it.next().doOnActivityBinded(activity);
        }
    }

    public final void dispatchOnActivityPause(boolean z) {
        ViewWindow topView = getTopView();
        if (topView != null) {
            if (z && this.allowInterceptingActivityLifecycle && !BaseUIUtils.isShowInScreen(topView)) {
                return;
            }
            topView.doOnActivityPause();
            topView.doPause(0);
        }
    }

    public final void dispatchOnActivityResume(boolean z) {
        ViewWindow topView = getTopView();
        if (topView != null) {
            if (z && this.allowInterceptingActivityLifecycle && !BaseUIUtils.isShowInScreen(topView)) {
                return;
            }
            topView.doOnActivityResume();
            topView.doResume(0);
        }
    }

    public ViewWindowRoot(Context mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.mContext = mContext;
        ViewWindowContainer viewWindowContainer = new ViewWindowContainer(mContext);
        this.container = viewWindowContainer;
        this.mViewWindowList = new LinkedList<>();
        if (BdpPool.isOnMain()) {
            viewWindowContainer.setOnAttachedToWindowListener(new ALambdaS901S0100000_17(this, 4));
            ViewWindowManager.registerViewWindowRoot(this);
            return;
        }
        throw new Error("Init must be called on UI Thread.");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void closeViewWindow(T r3) {
        /*
            r2 = this;
            java.lang.String r0 = "v"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.util.LinkedList<T extends com.bytedance.minigame.merge.appbase.base.ui.viewwindow.ViewWindow> r0 = r2.mViewWindowList
            r0.remove(r3)
            com.bytedance.minigame.merge.appbase.base.ui.viewwindow.ViewWindowContainer r0 = r2.container
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(r0, r3)
            r1 = 1
            r3.doPause(r1)
            com.bytedance.minigame.merge.appbase.base.ui.viewwindow.ViewWindow r0 = r2.getTopView()
            if (r0 == 0) goto L20
            r0.doResume(r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L23
        L20:
            r2.onViewWindowAllClosed()
        L23:
            r3.doFinish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.appbase.base.ui.viewwindow.ViewWindowRoot.closeViewWindow(com.bytedance.minigame.merge.appbase.base.ui.viewwindow.ViewWindow):void");
    }

    public final void showViewWindow(T v, Bundle bundle) {
        Intrinsics.checkNotNullParameter(v, "v");
        ViewWindow topView = getTopView();
        if (v == topView) {
            return;
        }
        v.setParams(bundle);
        if (v.getParent() != null) {
            if (v.getRoot() == this) {
                this.mViewWindowList.remove(v);
                this.mViewWindowList.addLast(v);
                v.bringToFront();
                if (topView != null) {
                    topView.doPause(1);
                }
                v.doResume(1);
                return;
            }
            throw new RuntimeException("view is already added on window");
        }
        v.doOnCreate(this);
        this.mViewWindowList.addLast(v);
        this.container.addView(v);
        if (topView != null) {
            topView.doPause(1);
        }
        v.doResume(1);
    }

    public final void dispatchActivityResult(int i, int i2, Intent data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Iterator<T> it = this.mViewWindowList.iterator();
        while (it.hasNext()) {
            it.next().doOnActivityResult(i, i2, data);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void closeViewWindowWithAnim(final T r3, int r4, final android.view.animation.Animation.AnimationListener r5) throws android.content.res.Resources.NotFoundException {
        /*
            r2 = this;
            java.lang.String r0 = "v"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.util.LinkedList<T extends com.bytedance.minigame.merge.appbase.base.ui.viewwindow.ViewWindow> r0 = r2.mViewWindowList
            r0.remove(r3)
            r1 = 1
            r3.doPause(r1)
            com.bytedance.minigame.merge.appbase.base.ui.viewwindow.ViewWindow r0 = r2.getTopView()
            if (r0 == 0) goto L1b
            r0.doResume(r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L1e
        L1b:
            r2.onViewWindowAllClosed()
        L1e:
            android.content.Context r0 = r2.mContext
            android.view.animation.Animation r1 = android.view.animation.AnimationUtils.loadAnimation(r0, r4)
            com.bytedance.minigame.merge.appbase.base.ui.viewwindow.ViewWindowRoot$closeViewWindowWithAnim$1$1 r0 = new com.bytedance.minigame.merge.appbase.base.ui.viewwindow.ViewWindowRoot$closeViewWindowWithAnim$1$1
            r0.<init>()
            r1.setAnimationListener(r0)
            r3.startAnimation(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.appbase.base.ui.viewwindow.ViewWindowRoot.closeViewWindowWithAnim(com.bytedance.minigame.merge.appbase.base.ui.viewwindow.ViewWindow, int, android.view.animation.Animation$AnimationListener):void");
    }

    public final void showViewWindowWithAnim(final T v, Bundle bundle, int i, final Animation.AnimationListener animationListener) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(v, "v");
        final ViewWindow topView = getTopView();
        if (v == topView) {
            return;
        }
        v.setParams(bundle);
        if (v.getParent() != null) {
            if (v.getRoot() == this) {
                this.mViewWindowList.remove(v);
                this.mViewWindowList.addLast(v);
                v.bringToFront();
            } else {
                throw new RuntimeException("view is already added on window");
            }
        } else {
            this.mViewWindowList.addLast(v);
            v.doOnCreate(this);
            this.container.addView(v);
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.mContext, i);
        animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.bytedance.minigame.merge.appbase.base.ui.viewwindow.ViewWindowRoot$showViewWindowWithAnim$1$1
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
                Animation.AnimationListener animationListener2 = animationListener;
                if (animationListener2 != null) {
                    animationListener2.onAnimationEnd(animation);
                }
                ViewWindowContainer container = this.getContainer();
                final ViewWindow viewWindow = topView;
                final ViewWindow viewWindow2 = v;
                TimonTransmit.android_view_View_post(container, new Runnable() { // from class: com.bytedance.minigame.merge.appbase.base.ui.viewwindow.ViewWindowRoot$showViewWindowWithAnim$1$1$onAnimationEnd$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewWindow viewWindow3 = viewWindow;
                        if (viewWindow3 != null) {
                            viewWindow3.doPause(1);
                        }
                        viewWindow2.doResume(1);
                    }
                });
            }
        });
        v.startAnimation(animationLoadAnimation);
    }
}
