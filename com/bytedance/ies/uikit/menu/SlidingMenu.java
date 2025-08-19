package com.bytedance.ies.uikit.menu;

import X.C0XNL;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.VelocityTrackerCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;

/* loaded from: classes46.dex */
public class SlidingMenu extends RelativeLayout {
    public static boolean DEBUG;
    public boolean mActionbarOverlay;
    public int mActivePointerId;
    public OnClickCloseListener mClickCloseListener;
    public OnCloseListener mCloseListener;
    public boolean mEnabled;
    public int mFlingDistance;
    public Handler mHandler;
    public boolean mIgnoreContentsBackground;
    public float mInitialMotionX;
    public boolean mIsBeingDragged;
    public boolean mIsUnableToDrag;
    public float mLastMotionX;
    public float mLastMotionY;
    public int mMaximumVelocity;
    public int mMinimumVelocity;
    public OnOpenListener mOpenListener;
    public boolean mQuickReturn;
    public int mTouchSlop;
    public VelocityTracker mVelocityTracker;
    public CustomViewAbove mViewAbove;
    public CustomViewBehind mViewBehind;

    public interface CanvasTransformer {
        void transformCanvas(Canvas canvas, float f);
    }

    public interface OnClickCloseListener {
        void onClickClose();
    }

    public interface OnCloseListener {
        void onClose();
    }

    public interface OnClosedListener {
        void onClosed();
    }

    public interface OnOpenListener {
        void onOpen();
    }

    public interface OnOpenedListener {
        void onOpened();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_uikit_menu_SlidingMenu_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(this, motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_uikit_menu_SlidingMenu_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.bytedance.ies.uikit.menu.SlidingMenu.SavedState.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }
        };
        public final int mItem;

        public int getItem() {
            return this.mItem;
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.mItem = parcel.readInt();
        }

        public SavedState(Parcelable parcelable, int i) {
            super(parcelable);
            this.mItem = i;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.mItem);
        }
    }

    private void startDrag() {
        this.mIsBeingDragged = true;
        this.mQuickReturn = false;
    }

    public void clearIgnoredViews() {
        this.mViewAbove.clearIgnoredViews();
    }

    public float getBehindScrollScale() {
        return this.mViewBehind.getScrollScale();
    }

    public View getContent() {
        return this.mViewAbove.getContent();
    }

    public int getCurrentItem() {
        return this.mViewAbove.getCurrentItem();
    }

    public View getMenu() {
        return this.mViewBehind.getContent();
    }

    public int getMode() {
        return this.mViewBehind.getMode();
    }

    public View getSecondaryMenu() {
        return this.mViewBehind.getSecondaryContent();
    }

    public int getTouchModeAbove() {
        return this.mViewAbove.getTouchMode();
    }

    public boolean isMenuOpen() {
        return this.mViewAbove.isMenuOpen();
    }

    public boolean isSlidingEnabled() {
        return this.mViewAbove.isSlidingEnabled();
    }

    public void showContent() {
        showContent(true);
    }

    public void showMenu() {
        showMenu(true);
    }

    public void showSecondaryMenu() {
        showSecondaryMenu(true);
    }

    public void toggle() {
        toggle(true);
    }

    public int getBehindOffset() {
        return ((RelativeLayout.LayoutParams) this.mViewBehind.getLayoutParams()).rightMargin;
    }

    public boolean isSecondaryMenuShowing() {
        if (this.mViewAbove.getCurrentItem() == 2) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        return new SavedState(super.onSaveInstanceState(), this.mViewAbove.getCurrentItem());
    }

    private void endDrag() {
        this.mQuickReturn = false;
        this.mIsBeingDragged = false;
        this.mIsUnableToDrag = false;
        this.mActivePointerId = -1;
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    public boolean isMenuShowing() {
        if (this.mViewAbove.getCurrentItem() != 0 && this.mViewAbove.getCurrentItem() != 2) {
            return false;
        }
        return true;
    }

    public void setIgnoreContentsBackground(boolean z) {
        this.mIgnoreContentsBackground = z;
    }

    public void setOnClickCloseListener(OnClickCloseListener onClickCloseListener) {
        this.mClickCloseListener = onClickCloseListener;
    }

    public void setOnCloseListener(OnCloseListener onCloseListener) {
        this.mCloseListener = onCloseListener;
    }

    public void setOnOpenListener(OnOpenListener onOpenListener) {
        this.mOpenListener = onOpenListener;
    }

    public void addIgnoredView(View view) {
        this.mViewAbove.addIgnoredView(view);
    }

    public void removeIgnoredView(View view) {
        this.mViewAbove.removeIgnoredView(view);
    }

    public void setAboveOffset(int i) {
        this.mViewAbove.setAboveOffset(i);
    }

    public void setBehindCanvasTransformer(CanvasTransformer canvasTransformer) {
        this.mViewBehind.setCanvasTransformer(canvasTransformer);
    }

    public void setBehindOffset(int i) {
        this.mViewBehind.setWidthOffset(i);
    }

    public void setFadeDegree(float f) {
        this.mViewBehind.setFadeDegree(f);
    }

    public void setFadeEnabled(boolean z) {
        this.mViewBehind.setFadeEnabled(z);
    }

    public void setMenu(View view) {
        this.mViewBehind.setContent(view);
    }

    public void setOnClosedListener(OnClosedListener onClosedListener) {
        this.mViewAbove.setOnClosedListener(onClosedListener);
    }

    public void setOnOpenedListener(OnOpenedListener onOpenedListener) {
        this.mViewAbove.setOnOpenedListener(onOpenedListener);
    }

    public void setRightBehindOffset(int i) {
        this.mViewBehind.setSecondaryWidthOffset(i);
    }

    public void setSecondaryMenu(View view) {
        this.mViewBehind.setSecondaryContent(view);
    }

    public void setSecondaryShadowDrawable(Drawable drawable) {
        this.mViewBehind.setSecondaryShadowDrawable(drawable);
    }

    public void setSelectedView(View view) {
        this.mViewBehind.setSelectedView(view);
    }

    public void setSelectorBitmap(Bitmap bitmap) {
        this.mViewBehind.setSelectorBitmap(bitmap);
    }

    public void setSelectorEnabled(boolean z) {
        this.mViewBehind.setSelectorEnabled(true);
    }

    public void setShadowDrawable(Drawable drawable) {
        this.mViewBehind.setShadowDrawable(drawable);
    }

    public void setShadowWidth(int i) {
        this.mViewBehind.setShadowWidth(i);
    }

    public void setSlidingEnabled(boolean z) {
        this.mEnabled = z;
        this.mViewAbove.setSlidingEnabled(z);
    }

    public void setContent(View view) {
        this.mViewAbove.setContent(view);
        showContent();
    }

    public void setSecondaryShadowDrawable(int i) {
        setSecondaryShadowDrawable(getContext().getResources().getDrawable(i));
    }

    public void setSelectorDrawable(int i) {
        this.mViewBehind.setSelectorBitmap(BitmapFactory.decodeResource(getResources(), i));
    }

    public void setShadowDrawable(int i) {
        setShadowDrawable(getContext().getResources().getDrawable(i));
    }

    public void setShadowWidthRes(int i) {
        setShadowWidth((int) getResources().getDimension(i));
    }

    public void showContent(boolean z) {
        this.mViewAbove.setCurrentItem(1, z);
    }

    public void showMenu(boolean z) {
        this.mViewAbove.setCurrentItem(0, z);
    }

    public void showSecondaryMenu(boolean z) {
        this.mViewAbove.setCurrentItem(2, z);
    }

    public void toggle(boolean z) {
        if (isMenuShowing()) {
            showContent(z);
        } else {
            showMenu(z);
        }
    }

    public SlidingMenu(Context context) {
        this(context, (AttributeSet) null);
    }

    @Override // android.view.View
    public boolean fitSystemWindows(Rect rect) {
        int i = rect.left;
        int i2 = rect.right;
        int i3 = rect.top;
        int i4 = rect.bottom;
        if (!this.mActionbarOverlay) {
            setPadding(i, i3, i2, i4);
            return true;
        }
        return true;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.mViewAbove.setCurrentItem(savedState.getItem());
    }

    public void setAboveOffsetRes(int i) {
        setAboveOffset((int) getContext().getResources().getDimension(i));
    }

    public void setBehindOffsetRes(int i) {
        setBehindOffset((int) getContext().getResources().getDimension(i));
    }

    public void setBehindScrollScale(float f) {
        if (f < 0.0f && f > 1.0f) {
            throw new IllegalStateException("ScrollScale must be between 0 and 1");
        }
        this.mViewBehind.setScrollScale(f);
    }

    public void setBehindWidthRes(int i) {
        setBehindWidth((int) getContext().getResources().getDimension(i));
    }

    public void setContent(int i) {
        setContent(LayoutInflater.from(getContext()).inflate(i, (ViewGroup) null));
    }

    public void setMenu(int i) {
        setMenu(LayoutInflater.from(getContext()).inflate(i, (ViewGroup) null));
    }

    public void setMode(int i) {
        if (i != 0 && i != 1 && i != 2) {
            throw new IllegalStateException("SlidingMenu mode must be LEFT, RIGHT, or LEFT_RIGHT");
        }
        this.mViewBehind.setMode(i);
    }

    public void setRightBehindOffsetRes(int i) {
        setRightBehindOffset((int) getContext().getResources().getDimension(i));
    }

    public void setSecondaryMenu(int i) {
        setSecondaryMenu(LayoutInflater.from(getContext()).inflate(i, (ViewGroup) null));
    }

    public void setTouchModeAbove(int i) {
        if (i != 1 && i != 0 && i != 2) {
            throw new IllegalStateException("TouchMode must be set to eitherTOUCHMODE_FULLSCREEN or TOUCHMODE_MARGIN or TOUCHMODE_NONE.");
        }
        this.mViewAbove.setTouchMode(i);
    }

    public void setTouchModeBehind(int i) {
        if (i != 1 && i != 0 && i != 2) {
            throw new IllegalStateException("TouchMode must be set to eitherTOUCHMODE_FULLSCREEN or TOUCHMODE_MARGIN or TOUCHMODE_NONE.");
        }
        this.mViewBehind.setTouchMode(i);
    }

    private void onSecondaryPointerUp(MotionEvent motionEvent) {
        int i;
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (MotionEventCompat.getPointerId(motionEvent, actionIndex) == this.mActivePointerId) {
            if (actionIndex == 0) {
                i = 1;
            } else {
                i = 0;
            }
            this.mLastMotionX = MotionEventCompat.getX(motionEvent, i);
            this.mActivePointerId = MotionEventCompat.getPointerId(motionEvent, i);
            VelocityTracker velocityTracker = this.mVelocityTracker;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public void manageLayers(float f) {
        final int i = 0;
        if (f > 0.0f && f < 1.0f) {
            i = 2;
        }
        if (i != getContent().getLayerType()) {
            this.mHandler.post(new Runnable() { // from class: com.bytedance.ies.uikit.menu.SlidingMenu.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    boolean z;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("changing layerType. hardware? ");
                    if (i == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb.append(z);
                    StringBuilderCache.release(sb);
                    SlidingMenu.this.getContent().setLayerType(i, null);
                    SlidingMenu.this.getMenu().setLayerType(i, null);
                    if (SlidingMenu.this.getSecondaryMenu() != null) {
                        SlidingMenu.this.getSecondaryMenu().setLayerType(i, null);
                    }
                }
            });
        }
    }

    public void setStatic(boolean z) {
        if (z) {
            setSlidingEnabled(false);
            this.mViewAbove.setCustomViewBehind(null);
            this.mViewAbove.setCurrentItem(1);
        } else {
            this.mViewAbove.setCurrentItem(1);
            this.mViewAbove.setCustomViewBehind(this.mViewBehind);
            setSlidingEnabled(true);
        }
    }

    private void determineDrag(MotionEvent motionEvent) {
        int i;
        int i2 = this.mActivePointerId;
        int pointerIndex = getPointerIndex(motionEvent, i2);
        if (i2 == -1) {
            return;
        }
        float x = MotionEventCompat.getX(motionEvent, pointerIndex);
        float f = x - this.mLastMotionX;
        float fAbs = Math.abs(f);
        float y = MotionEventCompat.getY(motionEvent, pointerIndex);
        float fAbs2 = Math.abs(y - this.mLastMotionY);
        if (isMenuOpen()) {
            i = this.mTouchSlop / 2;
        } else {
            i = this.mTouchSlop;
        }
        if (fAbs > i && fAbs > fAbs2 && this.mViewAbove.thisSlideAllowed(f)) {
            startDrag();
            this.mLastMotionX = x;
            this.mLastMotionY = y;
            this.mViewAbove.setScrollingCacheEnabled(true);
            return;
        }
        if (fAbs <= this.mTouchSlop) {
            return;
        }
        this.mIsUnableToDrag = true;
    }

    public void setBehindWidth(int i) {
        int width;
        Display defaultDisplay = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay();
        try {
            Point point = new Point();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Display.class.getMethod("getSize", Point.class), defaultDisplay, new Object[]{point});
            width = point.x;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.uik.men.SlidingMenu", "setBehindWidth", "java/lang/Exception", ProfileManager.VERSION);
            width = defaultDisplay.getWidth();
        }
        setBehindOffset(width - i);
    }

    public boolean com_bytedance_ies_uikit_menu_SlidingMenu__onInterceptTouchEvent$___twin___(MotionEvent motionEvent) {
        if (!this.mEnabled) {
            return false;
        }
        int action = motionEvent.getAction() & 255;
        if (action != 3 && action != 1) {
            if (action != 0) {
                if (!this.mIsUnableToDrag) {
                    if (action != 2) {
                        if (action == 6) {
                            onSecondaryPointerUp(motionEvent);
                        }
                    } else {
                        determineDrag(motionEvent);
                    }
                }
            } else {
                int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
                int pointerId = MotionEventCompat.getPointerId(motionEvent, actionIndex);
                this.mActivePointerId = pointerId;
                if (pointerId != -1) {
                    float x = MotionEventCompat.getX(motionEvent, actionIndex);
                    this.mInitialMotionX = x;
                    this.mLastMotionX = x;
                    this.mLastMotionY = MotionEventCompat.getY(motionEvent, actionIndex);
                    if (this.mViewAbove.thisTouchAllowed(motionEvent)) {
                        this.mIsBeingDragged = false;
                        this.mIsUnableToDrag = false;
                        this.mQuickReturn = false;
                        if (isMenuOpen() && this.mViewAbove.menuTouchInQuickReturn(motionEvent)) {
                            this.mQuickReturn = true;
                        }
                    } else {
                        this.mIsUnableToDrag = true;
                    }
                }
            }
            if (!this.mIsBeingDragged) {
                if (this.mVelocityTracker == null) {
                    this.mVelocityTracker = VelocityTracker.obtain();
                }
                this.mVelocityTracker.addMovement(motionEvent);
            }
            if (!this.mIsBeingDragged && !this.mQuickReturn) {
                return false;
            }
            return true;
        }
        endDrag();
        return false;
    }

    public boolean com_bytedance_ies_uikit_menu_SlidingMenu__onTouchEvent$___twin___(MotionEvent motionEvent) {
        if (!this.mEnabled) {
            return false;
        }
        if (!this.mIsBeingDragged && !this.mViewAbove.thisTouchAllowed(motionEvent)) {
            return false;
        }
        int action = motionEvent.getAction();
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        int i = action & 255;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 5) {
                            if (i == 6) {
                                onSecondaryPointerUp(motionEvent);
                                int pointerIndex = getPointerIndex(motionEvent, this.mActivePointerId);
                                if (this.mActivePointerId != -1) {
                                    this.mLastMotionX = MotionEventCompat.getX(motionEvent, pointerIndex);
                                }
                            }
                        } else {
                            int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
                            this.mLastMotionX = MotionEventCompat.getX(motionEvent, actionIndex);
                            this.mActivePointerId = MotionEventCompat.getPointerId(motionEvent, actionIndex);
                            return true;
                        }
                    } else if (this.mIsBeingDragged) {
                        CustomViewAbove customViewAbove = this.mViewAbove;
                        customViewAbove.setCurrentItemInternal(customViewAbove.getCurrentItem(), true, true);
                        this.mActivePointerId = -1;
                        endDrag();
                        return true;
                    }
                } else {
                    if (!this.mIsBeingDragged) {
                        determineDrag(motionEvent);
                        if (this.mIsUnableToDrag) {
                            return false;
                        }
                    }
                    if (this.mIsBeingDragged) {
                        int pointerIndex2 = getPointerIndex(motionEvent, this.mActivePointerId);
                        if (this.mActivePointerId != -1) {
                            float x = MotionEventCompat.getX(motionEvent, pointerIndex2);
                            float f = this.mLastMotionX - x;
                            this.mLastMotionX = x;
                            float scrollX = this.mViewAbove.getScrollX() + f;
                            float leftBound = this.mViewAbove.getLeftBound();
                            float rightBound = this.mViewAbove.getRightBound();
                            if (scrollX < leftBound) {
                                scrollX = leftBound;
                            } else if (scrollX > rightBound) {
                                scrollX = rightBound;
                            }
                            int i2 = (int) scrollX;
                            this.mLastMotionX += scrollX - i2;
                            this.mViewAbove.scrollTo(i2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
                            this.mViewAbove.pageScrolled(i2);
                            return true;
                        }
                    }
                }
            } else {
                if (this.mIsBeingDragged) {
                    VelocityTracker velocityTracker = this.mVelocityTracker;
                    velocityTracker.computeCurrentVelocity(1000, this.mMaximumVelocity);
                    int xVelocity = (int) VelocityTrackerCompat.getXVelocity(velocityTracker, this.mActivePointerId);
                    float scrollX2 = (this.mViewAbove.getScrollX() - this.mViewAbove.getDestScrollX()) / this.mViewBehind.getBehindWidth();
                    int pointerIndex3 = getPointerIndex(motionEvent, this.mActivePointerId);
                    if (this.mActivePointerId != -1) {
                        this.mViewAbove.setCurrentItemInternal(determineTargetPage(scrollX2, xVelocity, (int) (MotionEventCompat.getX(motionEvent, pointerIndex3) - this.mInitialMotionX)), true, true, xVelocity);
                    } else {
                        CustomViewAbove customViewAbove2 = this.mViewAbove;
                        customViewAbove2.setCurrentItemInternal(customViewAbove2.getCurrentItem(), true, true, xVelocity);
                    }
                    this.mActivePointerId = -1;
                    endDrag();
                    return true;
                }
                if (this.mQuickReturn && this.mViewAbove.menuTouchInQuickReturn(motionEvent)) {
                    OnClickCloseListener onClickCloseListener = this.mClickCloseListener;
                    if (onClickCloseListener != null) {
                        onClickCloseListener.onClickClose();
                    }
                    this.mViewAbove.setCurrentItem(1);
                    endDrag();
                    return true;
                }
            }
            return true;
        }
        this.mViewAbove.completeScroll();
        this.mActivePointerId = MotionEventCompat.getPointerId(motionEvent, MotionEventCompat.getActionIndex(motionEvent));
        float x2 = motionEvent.getX();
        this.mInitialMotionX = x2;
        this.mLastMotionX = x2;
        return true;
    }

    public SlidingMenu(Activity activity, int i) {
        this(activity, (AttributeSet) null);
        attachToActivity(activity, i);
    }

    public void attachToActivity(Activity activity, int i) {
        attachToActivity(activity, i, false);
    }

    public SlidingMenu(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private int getPointerIndex(MotionEvent motionEvent, int i) {
        int iFindPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, i);
        if (iFindPointerIndex == -1) {
            this.mActivePointerId = -1;
        }
        return iFindPointerIndex;
    }

    public static boolean com_bytedance_ies_uikit_menu_SlidingMenu_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(SlidingMenu slidingMenu, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(slidingMenu.com_bytedance_ies_uikit_menu_SlidingMenu__onInterceptTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, slidingMenu);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.men.SlidingMenu", "com_bytedance_ies_uikit_menu_SlidingMenu_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static boolean com_bytedance_ies_uikit_menu_SlidingMenu_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(SlidingMenu slidingMenu, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(slidingMenu.com_bytedance_ies_uikit_menu_SlidingMenu__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, slidingMenu);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.men.SlidingMenu", "com_bytedance_ies_uikit_menu_SlidingMenu_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private int determineTargetPage(float f, int i, int i2) {
        int currentItem = this.mViewAbove.getCurrentItem();
        if (Math.abs(i2) > this.mFlingDistance && Math.abs(i) > this.mMinimumVelocity) {
            if (i > 0) {
                if (i2 > 0) {
                    return currentItem - 1;
                }
                return currentItem;
            }
            if (i >= 0 || i2 >= 0) {
                return currentItem;
            }
            return currentItem + 1;
        }
        return Math.round(currentItem + f);
    }

    public void attachToActivity(Activity activity, int i, boolean z) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("slideStyle must be either SLIDING_WINDOW or SLIDING_CONTENT");
        }
        if (getParent() == null) {
            TypedArray typedArrayObtainStyledAttributes = activity.getTheme().obtainStyledAttributes(new int[]{R.attr.windowBackground});
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            typedArrayObtainStyledAttributes.recycle();
            if (i != 0) {
                this.mActionbarOverlay = z;
                ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.content);
                View childAt = viewGroup.getChildAt(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, childAt);
                viewGroup.addView(this);
                setContent(childAt);
                if (childAt.getBackground() == null && !this.mIgnoreContentsBackground) {
                    childAt.setBackgroundResource(resourceId);
                    return;
                }
                return;
            }
            this.mActionbarOverlay = false;
            ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
            ViewGroup viewGroup3 = (ViewGroup) viewGroup2.getChildAt(0);
            if (!this.mIgnoreContentsBackground) {
                viewGroup3.setBackgroundResource(resourceId);
            } else {
                View viewFindViewById = activity.findViewById(R.id.content);
                int childCount = viewGroup3.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt2 = viewGroup3.getChildAt(i2);
                    if (childAt2 != viewFindViewById && !(childAt2 instanceof ViewStub) && childAt2.getBackground() == null) {
                        childAt2.setBackgroundResource(resourceId);
                    }
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, viewGroup3);
            viewGroup2.addView(this);
            setContent(viewGroup3);
            return;
        }
        throw new IllegalStateException("This SlidingMenu appears to already be attached");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x010c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SlidingMenu(android.content.Context r8, android.util.AttributeSet r9, int r10) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.uikit.menu.SlidingMenu.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }
}
