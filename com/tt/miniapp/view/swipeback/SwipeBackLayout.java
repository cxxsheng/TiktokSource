package com.tt.miniapp.view.swipeback;

import X.C0XNL;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.core.view.KeyEventDispatcher;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DensityUtil;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.maplocate.IMapSwipeback;
import com.tt.miniapp.thread.ThreadUtil;
import com.tt.miniapp.view.swipeback.ViewDragHelper;
import com.tt.miniapphost.util.UIUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes46.dex */
public class SwipeBackLayout extends FrameLayout {
    public Context context;
    public boolean disableBackPress;
    public float dx;
    public float dy;
    public EdgeLevel edgeLevel;
    public boolean isFromActivityStackBack;
    public boolean isPointerDown;
    public FragmentActivity mActivity;
    public boolean mCheckBackgroundViewWhenTouch;
    public View mContentView;
    public int mCurrentSwipeOrientation;
    public int mEdgeFlag;
    public volatile boolean mEnable;
    public SwipeBackFragment mFragment;
    public ViewDragHelper mHelper;
    public OnSwipeBackListener mListener;
    public List<OnSwipeListener> mListeners;
    public Fragment mPreFragment;
    public float mScrimOpacity;
    public float mScrollFinishThreshold;
    public float mScrollPercent;
    public Drawable mShadowLeft;
    public Drawable mShadowRight;
    public int mSwipBackMaxDy;
    public int mSwipBackMinDx;
    public int mTargetOffsetX;
    public Rect mTmpRect;
    public float x_init;
    public float y_init;

    public enum EdgeLevel {
        MAX,
        MIN,
        MED
    }

    public interface OnSwipeBackListener {
        void onSwipeBack(Activity activity);
    }

    public interface OnSwipeListener {
        void onDragScrolled(float f);

        void onDragStateChange(int i);

        void onEdgeTouch(int i);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_view_swipeback_SwipeBackLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(this, motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_view_swipeback_SwipeBackLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void resetOffsetX() {
        this.mTargetOffsetX = 0;
    }

    public EdgeLevel getEdgeLevel() {
        return this.edgeLevel;
    }

    public boolean isEnableGesture() {
        return this.mEnable;
    }

    public void onSwipeBack() {
        OnSwipeBackListener onSwipeBackListener = this.mListener;
        if (onSwipeBackListener != null) {
            onSwipeBackListener.onSwipeBack(this.mActivity);
        }
    }

    private boolean isEnableReceiveTouch() {
        if (this.mEnable) {
            if (!this.mCheckBackgroundViewWhenTouch || getBackground() != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // android.view.View
    public void computeScroll() {
        float f = 1.0f - this.mScrollPercent;
        this.mScrimOpacity = f;
        if (f >= 0.0f && this.mHelper.continueSettling(true)) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    public void hiddenFragment() {
        Fragment fragment = this.mPreFragment;
        if (fragment != null && fragment.getView() != null) {
            this.mPreFragment.getView().setVisibility(8);
        }
    }

    private void init() {
        this.mHelper = ViewDragHelper.create(this, new ViewDragCallback());
        if (!UIUtils.isRTL(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication())) {
            setShadow(R.drawable.__res_0x7f0846d8, 1);
            setEdgeOrientation(1);
        } else {
            setShadow(R.drawable.__res_0x7f0846d8, 2);
            setEdgeOrientation(2);
        }
        setEdgeLevel(EdgeLevel.MIN);
        setBackground(null);
    }

    private void setContentView(View view) {
        this.mContentView = view;
    }

    public void setOnSwipeBackListener(OnSwipeBackListener onSwipeBackListener) {
        this.mListener = onSwipeBackListener;
    }

    public class ViewDragCallback extends ViewDragHelper.Callback {
        public ViewDragCallback() {
        }

        @Override // com.tt.miniapp.view.swipeback.ViewDragHelper.Callback
        public int getViewHorizontalDragRange(View view) {
            SwipeBackLayout swipeBackLayout = SwipeBackLayout.this;
            if (swipeBackLayout.mFragment != null) {
                return 1;
            }
            FragmentActivity fragmentActivity = swipeBackLayout.mActivity;
            if (fragmentActivity != null && (fragmentActivity instanceof SwipeBackActivity) && ((SwipeBackActivity) fragmentActivity).swipeBackPriority()) {
                return 1;
            }
            return 0;
        }

        @Override // com.tt.miniapp.view.swipeback.ViewDragHelper.Callback
        public void onViewDragStateChanged(int i) {
            super.onViewDragStateChanged(i);
            List<OnSwipeListener> list = SwipeBackLayout.this.mListeners;
            if (list != null && !list.isEmpty()) {
                Iterator<OnSwipeListener> it = SwipeBackLayout.this.mListeners.iterator();
                while (it.hasNext()) {
                    it.next().onDragStateChange(i);
                }
            }
        }

        @Override // com.tt.miniapp.view.swipeback.ViewDragHelper.Callback
        public void onEdgeTouched(int i, int i2) {
            super.onEdgeTouched(i, i2);
            SwipeBackLayout swipeBackLayout = SwipeBackLayout.this;
            if ((swipeBackLayout.mEdgeFlag & i) != 0) {
                swipeBackLayout.mCurrentSwipeOrientation = i;
            }
        }

        @Override // com.tt.miniapp.view.swipeback.ViewDragHelper.Callback
        public boolean tryCaptureView(View view, int i) {
            List<Fragment> fragments;
            SwipeBackLayout swipeBackLayout = SwipeBackLayout.this;
            boolean zIsEdgeTouched = swipeBackLayout.mHelper.isEdgeTouched(swipeBackLayout.mEdgeFlag, i);
            if (zIsEdgeTouched) {
                if (SwipeBackLayout.this.mHelper.isEdgeTouched(1, i)) {
                    SwipeBackLayout.this.mCurrentSwipeOrientation = 1;
                } else if (SwipeBackLayout.this.mHelper.isEdgeTouched(2, i)) {
                    SwipeBackLayout.this.mCurrentSwipeOrientation = 2;
                }
                List<OnSwipeListener> list = SwipeBackLayout.this.mListeners;
                if (list != null && !list.isEmpty()) {
                    Iterator<OnSwipeListener> it = SwipeBackLayout.this.mListeners.iterator();
                    while (it.hasNext()) {
                        it.next().onEdgeTouch(SwipeBackLayout.this.mCurrentSwipeOrientation);
                    }
                }
                SwipeBackLayout swipeBackLayout2 = SwipeBackLayout.this;
                Fragment fragment = swipeBackLayout2.mPreFragment;
                if (fragment == null) {
                    SwipeBackFragment swipeBackFragment = swipeBackLayout2.mFragment;
                    if (swipeBackFragment != null && (fragments = swipeBackFragment.getFragmentManager().getFragments()) != null && fragments.size() > 1) {
                        int iIndexOf = fragments.indexOf(SwipeBackLayout.this.mFragment) - 1;
                        while (true) {
                            if (iIndexOf >= 0) {
                                Fragment fragment2 = fragments.get(iIndexOf);
                                if (fragment2 != null && fragment2.getView() != null) {
                                    fragment2.getView().setVisibility(0);
                                    SwipeBackLayout.this.mPreFragment = fragment2;
                                    break;
                                }
                                iIndexOf--;
                            } else {
                                break;
                            }
                        }
                    }
                } else {
                    View view2 = fragment.getView();
                    if (view2 != null && view2.getVisibility() != 0) {
                        view2.setVisibility(0);
                        return zIsEdgeTouched;
                    }
                }
            }
            return zIsEdgeTouched;
        }

        @Override // com.tt.miniapp.view.swipeback.ViewDragHelper.Callback
        public int clampViewPositionHorizontal(View view, int i, int i2) {
            int i3 = SwipeBackLayout.this.mCurrentSwipeOrientation;
            if ((i3 & 1) != 0) {
                return Math.min(view.getWidth(), Math.max(i, 0));
            }
            if ((i3 & 2) == 0) {
                return 0;
            }
            return Math.min(0, Math.max(i, -view.getWidth()));
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
        @Override // com.tt.miniapp.view.swipeback.ViewDragHelper.Callback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onViewReleased(android.view.View r7, float r8, float r9) {
            /*
                r6 = this;
                if (r7 != 0) goto L3
                return
            L3:
                int r5 = r7.getWidth()
                com.tt.miniapp.view.swipeback.SwipeBackLayout r3 = com.tt.miniapp.view.swipeback.SwipeBackLayout.this
                int r4 = r3.mCurrentSwipeOrientation
                r0 = r4 & 1
                r1 = 0
                r2 = 0
                if (r0 == 0) goto L57
                int r0 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                if (r0 > 0) goto L1f
                if (r0 != 0) goto L76
                float r1 = r3.mScrollPercent
                float r0 = r3.mScrollFinishThreshold
                int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                if (r0 <= 0) goto L76
            L1f:
                android.graphics.drawable.Drawable r0 = r3.mShadowLeft
                int r0 = r0.getIntrinsicWidth()
                int r5 = r5 + r0
                int r3 = r5 + 10
            L28:
                if (r3 <= 0) goto L4a
                com.tt.miniapp.view.swipeback.SwipeBackLayout r0 = com.tt.miniapp.view.swipeback.SwipeBackLayout.this
                int r1 = r0.mTargetOffsetX
                androidx.fragment.app.FragmentActivity r0 = r0.mActivity
                int r0 = com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil.getScreenAvailableWidth(r0)
                int r0 = r0 / 4
                if (r1 >= r0) goto L4a
                com.tt.miniapp.view.swipeback.SwipeBackLayout r0 = com.tt.miniapp.view.swipeback.SwipeBackLayout.this
                float r0 = r0.dy
                float r1 = java.lang.Math.abs(r0)
                com.tt.miniapp.view.swipeback.SwipeBackLayout r0 = com.tt.miniapp.view.swipeback.SwipeBackLayout.this
                int r0 = r0.mTargetOffsetX
                float r0 = (float) r0
                int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                if (r0 <= 0) goto L4a
                r3 = 0
            L4a:
                com.tt.miniapp.view.swipeback.SwipeBackLayout r0 = com.tt.miniapp.view.swipeback.SwipeBackLayout.this
                com.tt.miniapp.view.swipeback.ViewDragHelper r0 = r0.mHelper
                r0.settleCapturedViewAt(r3, r2)
                com.tt.miniapp.view.swipeback.SwipeBackLayout r0 = com.tt.miniapp.view.swipeback.SwipeBackLayout.this
                r0.invalidate()
                return
            L57:
                r0 = r4 & 2
                if (r0 == 0) goto L76
                int r0 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                if (r0 < 0) goto L6b
                int r0 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                if (r0 != 0) goto L76
                float r1 = r3.mScrollPercent
                float r0 = r3.mScrollFinishThreshold
                int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                if (r0 <= 0) goto L76
            L6b:
                android.graphics.drawable.Drawable r0 = r3.mShadowRight
                int r0 = r0.getIntrinsicWidth()
                int r5 = r5 + r0
                int r0 = r5 + 10
                int r3 = -r0
                goto L28
            L76:
                r3 = 0
                goto L4a
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.view.swipeback.SwipeBackLayout.ViewDragCallback.onViewReleased(android.view.View, float, float):void");
        }

        @Override // com.tt.miniapp.view.swipeback.ViewDragHelper.Callback
        public void onViewPositionChanged(View view, int i, int i2, int i3, int i4) {
            Object objValueOf;
            super.onViewPositionChanged(view, i, i2, i3, i4);
            SwipeBackLayout swipeBackLayout = SwipeBackLayout.this;
            int i5 = swipeBackLayout.mCurrentSwipeOrientation;
            if ((i5 & 1) != 0) {
                swipeBackLayout.mScrollPercent = Math.abs(i / (swipeBackLayout.getWidth() + SwipeBackLayout.this.mShadowLeft.getIntrinsicWidth()));
                SwipeBackLayout.this.mTargetOffsetX = i;
            } else if ((i5 & 2) != 0) {
                swipeBackLayout.mScrollPercent = Math.abs(i / (swipeBackLayout.mContentView.getWidth() + SwipeBackLayout.this.mShadowRight.getIntrinsicWidth()));
            }
            SwipeBackLayout swipeBackLayout2 = SwipeBackLayout.this;
            float f = swipeBackLayout2.mScrollPercent;
            if (f >= 1.0d || f == 0.0d) {
                swipeBackLayout2.disableBackPress = false;
            } else {
                swipeBackLayout2.disableBackPress = true;
            }
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("SwipeBackLayout", "mScrollPercent:", Float.valueOf(f));
            }
            SwipeBackLayout.this.invalidate();
            List<OnSwipeListener> list = SwipeBackLayout.this.mListeners;
            if (list != null && !list.isEmpty() && SwipeBackLayout.this.mHelper.getViewDragState() == 1) {
                SwipeBackLayout swipeBackLayout3 = SwipeBackLayout.this;
                float f2 = swipeBackLayout3.mScrollPercent;
                if (f2 <= 1.0f && f2 > 0.0f) {
                    Iterator<OnSwipeListener> it = swipeBackLayout3.mListeners.iterator();
                    while (it.hasNext()) {
                        it.next().onDragScrolled(SwipeBackLayout.this.mScrollPercent);
                    }
                }
            }
            if (SwipeBackLayout.this.mScrollPercent > 1.0f) {
                if (DebugUtil.debug()) {
                    int i6 = SwipeBackLayout.this.mCurrentSwipeOrientation;
                    if ((i6 & 1) != 0) {
                        if (DebugUtil.DEBUGLOG) {
                            BdpLogger.d("SwipeBackLayout", "left:", Integer.valueOf(i), "getWidth():", Integer.valueOf(SwipeBackLayout.this.getWidth()), "mShadowLeft.getIntrinsicWidth():", Integer.valueOf(SwipeBackLayout.this.mShadowLeft.getIntrinsicWidth()));
                        }
                    } else if ((i6 & 2) != 0 && DebugUtil.DEBUGLOG) {
                        Object[] objArr = new Object[6];
                        objArr[0] = "left:";
                        objArr[1] = Integer.valueOf(i);
                        objArr[2] = "mContentView.getWidth() :";
                        objArr[3] = Integer.valueOf(SwipeBackLayout.this.mContentView.getWidth());
                        objArr[4] = "mShadowLeft.getIntrinsicWidth():";
                        Drawable drawable = SwipeBackLayout.this.mShadowLeft;
                        if (drawable != null) {
                            objValueOf = Integer.valueOf(drawable.getIntrinsicWidth());
                        } else {
                            objValueOf = "";
                        }
                        objArr[5] = objValueOf;
                        BdpLogger.d("SwipeBackLayout", objArr);
                    }
                }
                SwipeBackLayout swipeBackLayout4 = SwipeBackLayout.this;
                SwipeBackFragment swipeBackFragment = swipeBackLayout4.mFragment;
                if (swipeBackFragment != null) {
                    Fragment fragment = swipeBackLayout4.mPreFragment;
                    if (fragment instanceof SwipeBackFragment) {
                        ((SwipeBackFragment) fragment).mLocking = true;
                    }
                    if (!swipeBackFragment.isDetached()) {
                        SwipeBackLayout swipeBackLayout5 = SwipeBackLayout.this;
                        swipeBackLayout5.mFragment.mLocking = true;
                        swipeBackLayout5.resetOffsetX();
                        SwipeBackLayout.this.mFragment.mLocking = false;
                    }
                    SwipeBackLayout swipeBackLayout6 = SwipeBackLayout.this;
                    Fragment fragment2 = swipeBackLayout6.mPreFragment;
                    if (fragment2 instanceof SwipeBackFragment) {
                        ((SwipeBackFragment) fragment2).mLocking = false;
                    }
                    swipeBackLayout6.isFromActivityStackBack = false;
                    return;
                }
                if (swipeBackLayout4.mHelper.getViewDragState() == 0) {
                    return;
                }
                SwipeBackLayout.this.mHelper.setDragState(0);
                if (SwipeBackLayout.this.mActivity.isFinishing()) {
                    return;
                }
                SwipeBackLayout.this.onSwipeBack();
            }
        }
    }

    public void setEdgeLevel(int i) {
        validateEdgeLevel(i, null);
    }

    public SwipeBackLayout(Context context) {
        this(context, null);
    }

    public void removeSwipeListener(OnSwipeListener onSwipeListener) {
        List<OnSwipeListener> list = this.mListeners;
        if (list == null) {
            return;
        }
        list.remove(onSwipeListener);
    }

    public void setEdgeLevel(EdgeLevel edgeLevel) {
        this.edgeLevel = edgeLevel;
        validateEdgeLevel(0, edgeLevel);
    }

    public void addSwipeListener(OnSwipeListener onSwipeListener) {
        if (this.mListeners == null) {
            this.mListeners = new ArrayList();
        }
        this.mListeners.add(onSwipeListener);
    }

    public void setEdgeOrientation(int i) {
        this.mEdgeFlag = i;
        this.mHelper.setEdgeTrackingEnabled(i);
        if (i == 2 || i == 3) {
            setShadow(R.drawable.__res_0x7f0846d9, 2);
        }
    }

    public void setScrollThresHold(float f) {
        if (f < 1.0f && f > 0.0f) {
            this.mScrollFinishThreshold = f;
            return;
        }
        throw new IllegalArgumentException("Threshold value should be between 0 and 1.0");
    }

    public void attachToActivity(FragmentActivity fragmentActivity) {
        this.mActivity = fragmentActivity;
        this.mCheckBackgroundViewWhenTouch = false;
        TypedArray typedArrayObtainStyledAttributes = fragmentActivity.getTheme().obtainStyledAttributes(new int[]{android.R.attr.windowBackground});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(fragmentActivity.getWindow());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackgroundResource(resourceId);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
        addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
        setContentView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
        viewGroup.addView(this);
    }

    public void setEnableGesture(boolean z) {
        if (this.mEnable == z) {
            return;
        }
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("SwipeBackLayout", "setEnableGesture", Boolean.valueOf(z));
        }
        this.mEnable = z;
        if (!z) {
            resetOffsetX();
            if (getBackground() != null) {
                ThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.view.swipeback.SwipeBackLayout.2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        SwipeBackLayout.this.setBackground(null);
                    }
                }, 300L);
            }
        }
    }

    public void updateBackgroundView(BitmapDrawable bitmapDrawable) {
        if (bitmapDrawable != null && this.mEnable) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("SwipeBackLayout", "updateBackground");
            }
            setBackground(bitmapDrawable);
        } else {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("SwipeBackLayout", "clearBackground");
            }
            resetOffsetX();
            setBackground(null);
        }
    }

    public boolean com_tt_miniapp_view_swipeback_SwipeBackLayout__onInterceptTouchEvent$___twin___(MotionEvent motionEvent) {
        if (!isEnableReceiveTouch()) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        boolean zShouldInterceptTouchEvent = this.mHelper.shouldInterceptTouchEvent(motionEvent);
        boolean zIsEdgeTouched = this.mHelper.isEdgeTouched(1, motionEvent.getPointerId(0));
        if (motionEvent.getAction() == 0) {
            this.y_init = motionEvent.getY();
            this.x_init = motionEvent.getX();
        }
        if (this.mActivity instanceof IMapSwipeback) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1 && this.isPointerDown) {
                    this.isPointerDown = false;
                    return false;
                }
            } else if (!zIsEdgeTouched) {
                this.isPointerDown = true;
            }
            if (this.isPointerDown) {
                return false;
            }
            boolean zIsInBackArea = ((IMapSwipeback) this.mActivity).isInBackArea(motionEvent.getX(), motionEvent.getY());
            if (zIsEdgeTouched && !zIsInBackArea) {
                return true;
            }
        }
        return zShouldInterceptTouchEvent;
    }

    public boolean com_tt_miniapp_view_swipeback_SwipeBackLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        try {
            if (!isEnableReceiveTouch()) {
                return super.onTouchEvent(motionEvent);
            }
            if (motionEvent.getAction() == 1) {
                this.dy = motionEvent.getY() - this.y_init;
                this.dx = motionEvent.getX() - this.x_init;
            }
            KeyEventDispatcher.Component component = this.mActivity;
            if ((component instanceof IWebviewSwipeback) && ((IWebviewSwipeback) component).canGoBack()) {
                if (this.dx > this.mSwipBackMinDx && Math.abs(this.dy) < this.mSwipBackMaxDy) {
                    ((IWebviewSwipeback) this.mActivity).goBack();
                    return true;
                }
            } else {
                this.mHelper.processTouchEvent(motionEvent);
            }
            return true;
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.v.swipeback.SwipeBackLayout", "com_tt_miniapp_view_swipeback_SwipeBackLayout__onTouchEvent$___twin___", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            return true;
        }
    }

    public SwipeBackLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setFragment(SwipeBackFragment swipeBackFragment, View view) {
        this.mFragment = swipeBackFragment;
        this.mContentView = view;
    }

    public void setShadow(int i, int i2) {
        setShadow(ResUtils.getDrawable(i), i2);
    }

    public void attachToFragment(final SwipeBackFragment swipeBackFragment, View view) {
        if (this.mEnable) {
            swipeBackFragment.setSwipeBackEnable(false);
            BdpPool.postMain(300L, new Runnable() { // from class: com.tt.miniapp.view.swipeback.SwipeBackLayout.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    swipeBackFragment.setSwipeBackEnable(true);
                }
            });
        }
        addView(view);
        setFragment(swipeBackFragment, view);
    }

    public void setShadow(Drawable drawable, int i) {
        if ((i & 1) != 0) {
            this.mShadowLeft = drawable;
        } else if ((i & 2) != 0) {
            this.mShadowRight = drawable;
        }
        invalidate();
    }

    public static boolean com_tt_miniapp_view_swipeback_SwipeBackLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(SwipeBackLayout swipeBackLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(swipeBackLayout.com_tt_miniapp_view_swipeback_SwipeBackLayout__onInterceptTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, swipeBackLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.v.swipeback.SwipeBackLayout", "com_tt_miniapp_view_swipeback_SwipeBackLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static boolean com_tt_miniapp_view_swipeback_SwipeBackLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(SwipeBackLayout swipeBackLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(swipeBackLayout.com_tt_miniapp_view_swipeback_SwipeBackLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, swipeBackLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.v.swipeback.SwipeBackLayout", "com_tt_miniapp_view_swipeback_SwipeBackLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private void drawScrim(Canvas canvas, View view) {
        int i = ((int) (this.mScrimOpacity * 153.0f)) << 24;
        int i2 = this.mCurrentSwipeOrientation;
        if ((i2 & 1) != 0) {
            canvas.clipRect(0, 0, view.getLeft(), getHeight());
        } else if ((i2 & 2) != 0) {
            canvas.clipRect(view.getRight(), 0, getRight(), getHeight());
        }
        canvas.drawColor(i);
    }

    private void drawShadow(Canvas canvas, View view) {
        Rect rect = this.mTmpRect;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(view, rect);
        int i = this.mCurrentSwipeOrientation;
        if ((i & 1) != 0) {
            Drawable drawable = this.mShadowLeft;
            drawable.setBounds(rect.left - drawable.getIntrinsicWidth(), rect.top, rect.left, rect.bottom);
            this.mShadowLeft.setAlpha((int) (this.mScrimOpacity * 255.0f));
            this.mShadowLeft.draw(canvas);
            return;
        }
        if ((i & 2) == 0) {
            return;
        }
        Drawable drawable2 = this.mShadowRight;
        int i2 = rect.right;
        drawable2.setBounds(i2, rect.top, drawable2.getIntrinsicWidth() + i2, rect.bottom);
        this.mShadowRight.setAlpha((int) (this.mScrimOpacity * 255.0f));
        this.mShadowRight.draw(canvas);
    }

    private void validateEdgeLevel(int i, EdgeLevel edgeLevel) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) this.context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        if (i != 0) {
            this.mHelper.setmEdgeSize(i);
            return;
        }
        if (edgeLevel == EdgeLevel.MAX) {
            this.mHelper.setmEdgeSize(displayMetrics.widthPixels);
        } else if (edgeLevel == EdgeLevel.MED) {
            this.mHelper.setmEdgeSize(displayMetrics.widthPixels / 2);
        } else {
            if (edgeLevel != EdgeLevel.MIN) {
                return;
            }
            this.mHelper.setmEdgeSize((int) ((displayMetrics.density * 60.0f) + 0.5f));
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        if (view == this.mContentView) {
            z = true;
        } else {
            z = false;
        }
        boolean zDrawChild = super.drawChild(canvas, view, j);
        if (z && this.mScrimOpacity > 0.0f && this.mHelper.getViewDragState() != 0) {
            drawShadow(canvas, view);
            drawScrim(canvas, view);
        }
        return zDrawChild;
    }

    public SwipeBackLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mScrollFinishThreshold = 0.25f;
        this.mTmpRect = new Rect();
        this.mEnable = true;
        this.mCheckBackgroundViewWhenTouch = false;
        this.isFromActivityStackBack = false;
        this.mTargetOffsetX = 0;
        this.disableBackPress = false;
        this.y_init = 0.0f;
        this.dy = 0.0f;
        this.x_init = 0.0f;
        this.dx = 0.0f;
        this.mSwipBackMinDx = DensityUtil.dip2px(getContext(), 60.0f);
        this.mSwipBackMaxDy = DensityUtil.dip2px(getContext(), 320.0f);
        this.context = context;
        init();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        layoutChildren(i, i2, i3, i4, false);
    }

    public void layoutChildren(int i, int i2, int i3, int i4, boolean z) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int childCount = getChildCount();
        int i10 = i3 - i;
        int i11 = i4 - i2;
        for (int i12 = 0; i12 < childCount; i12++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i12);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                int measuredWidth = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth();
                int measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight();
                int i13 = layoutParams.gravity;
                if (i13 == -1) {
                    i13 = 8388659;
                }
                int i14 = i13 & 112;
                int absoluteGravity = Gravity.getAbsoluteGravity(i13, getLayoutDirection()) & 7;
                if (absoluteGravity != 1) {
                    if (absoluteGravity == 5 && !z) {
                        i5 = (i10 - measuredWidth) - layoutParams.rightMargin;
                        i6 = this.mTargetOffsetX;
                    } else {
                        i5 = layoutParams.leftMargin;
                        i6 = this.mTargetOffsetX;
                    }
                } else {
                    i5 = (((i10 - measuredWidth) / 2) + layoutParams.leftMargin) - layoutParams.rightMargin;
                    i6 = this.mTargetOffsetX;
                }
                int i15 = i5 + i6;
                if (i14 != 16) {
                    if (i14 == 48 || i14 != 80) {
                        i9 = layoutParams.topMargin;
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.layout(i15, i9, measuredWidth + i15, measuredHeight + i9);
                    } else {
                        i7 = i11 - measuredHeight;
                        i8 = layoutParams.bottomMargin;
                    }
                } else {
                    i7 = ((i11 - measuredHeight) / 2) + layoutParams.topMargin;
                    i8 = layoutParams.bottomMargin;
                }
                i9 = i7 - i8;
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.layout(i15, i9, measuredWidth + i15, measuredHeight + i9);
            }
        }
    }
}
