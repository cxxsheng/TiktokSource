package com.ss.avframework.livestreamv2;

import X.C0XNL;
import X.C1254720ieB;
import X.ViewOnTouchListenerC825390WJi;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes14.dex */
public class DragSurfaceView extends SurfaceView implements View.OnTouchListener {
    public int lastX;
    public int lastY;
    public Activity mActivity;
    public boolean mDragable;
    public boolean mIsFirstTouch;
    public boolean mIsScale;
    public onUpdataLocationListener mLocationListener;
    public int offset;
    public int oriBottom;
    public int oriLeft;
    public int oriRight;
    public int oriTop;
    public int screenHeight;
    public int screenWidth;
    public int viewOrigHeight;
    public int viewOrigWidth;

    public interface onUpdataLocationListener {
        void onUpdateLocation(float f, float f2, float f3, float f4);
    }

    public boolean com_ss_avframework_livestreamv2_DragSurfaceView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_avframework_livestreamv2_DragSurfaceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    private void initView() {
        setFocusable(true);
        setLongClickable(true);
        setClickable(true);
        INVOKESPECIAL_com_ss_avframework_livestreamv2_DragSurfaceView_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, this);
    }

    private int getTitleTopHeight() {
        Rect rect = new Rect();
        Activity activity = (Activity) getContext();
        this.mActivity = activity;
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()), rect);
            return rect.top;
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.dra47", "gtittophe", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }

    private ViewGroup.LayoutParams getNewLayoutParams() {
        if (getLayoutParams() instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) getLayoutParams();
            int i = this.oriLeft;
            layoutParams.leftMargin = i;
            int i2 = this.oriTop;
            layoutParams.topMargin = i2;
            layoutParams.width = this.oriRight - i;
            layoutParams.height = this.oriBottom - i2;
            return layoutParams;
        }
        if (getLayoutParams() instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) getLayoutParams();
            int i3 = this.oriLeft;
            layoutParams2.leftMargin = i3;
            int i4 = this.oriTop;
            layoutParams2.topMargin = i4;
            layoutParams2.width = this.oriRight - i3;
            layoutParams2.height = this.oriBottom - i4;
            return layoutParams2;
        }
        return null;
    }

    public void setDragable(boolean z) {
        this.mDragable = z;
    }

    public void setUpdateLocationListener(onUpdataLocationListener onupdatalocationlistener) {
        this.mLocationListener = onupdatalocationlistener;
    }

    @Override // android.view.View
    public void setOnTouchListener(final View.OnTouchListener onTouchListener) {
        INVOKESPECIAL_com_ss_avframework_livestreamv2_DragSurfaceView_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, new View.OnTouchListener() { // from class: X.0WXZ
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.a.lambda$setOnTouchListener$0(onTouchListener, view, motionEvent);
            }
        });
    }

    public DragSurfaceView(Context context) {
        super(context);
        this.mIsFirstTouch = true;
        this.offset = 20;
        initView();
    }

    private boolean onTouchInternal(View view, MotionEvent motionEvent) {
        return onTouch(view, motionEvent);
    }

    public static void INVOKESPECIAL_com_ss_avframework_livestreamv2_DragSurfaceView_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(SurfaceView surfaceView, View.OnTouchListener onTouchListener) {
        if (onTouchListener != null && C1254720ieB.LIZIZ) {
            onTouchListener = new ViewOnTouchListenerC825390WJi(onTouchListener);
        }
        super.setOnTouchListener(onTouchListener);
    }

    public DragSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mIsFirstTouch = true;
        this.offset = 20;
        initView();
    }

    public static boolean com_ss_avframework_livestreamv2_DragSurfaceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(DragSurfaceView dragSurfaceView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(dragSurfaceView.com_ss_avframework_livestreamv2_DragSurfaceView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, dragSurfaceView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.dra47", "com_ss_avframework_livestreamv2_DragSurfaceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private void scaleView(View view, int i) {
        int i2 = (this.viewOrigHeight * i) / this.viewOrigWidth;
        int i3 = this.oriRight + i;
        this.oriRight = i3;
        int i4 = this.oriBottom + i2;
        this.oriBottom = i4;
        int i5 = this.screenWidth;
        int i6 = this.offset;
        if (i3 > i5 - i6 || i4 > this.screenHeight - i6 || (i3 - this.oriLeft) - (i6 * 2) < 200 || (i4 - this.oriTop) - (i6 * 2) < 200) {
            this.oriRight = i3 - i;
            this.oriBottom = i4 - i2;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.mIsFirstTouch) {
            this.viewOrigHeight = view.getHeight();
            this.viewOrigWidth = view.getWidth();
            this.screenHeight = (getResources().getDisplayMetrics().heightPixels - 40) - getTitleTopHeight();
            this.screenWidth = getResources().getDisplayMetrics().widthPixels;
            this.mIsFirstTouch = false;
        }
        if (!this.mDragable) {
            return true;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.oriLeft = view.getLeft();
            this.oriRight = view.getRight();
            this.oriTop = view.getTop();
            this.oriBottom = view.getBottom();
            this.lastY = (int) motionEvent.getRawY();
            this.lastX = (int) motionEvent.getRawX();
            this.mIsScale = isScale(view, (int) motionEvent.getX(), (int) motionEvent.getY());
        } else if (action == 2) {
            int rawX = ((int) motionEvent.getRawX()) - this.lastX;
            int rawY = ((int) motionEvent.getRawY()) - this.lastY;
            if (this.mIsScale) {
                scaleView(view, rawX);
            } else {
                moveView(view, rawX, rawY);
            }
            view.layout(this.oriLeft, this.oriTop, this.oriRight, this.oriBottom);
            this.lastX = (int) motionEvent.getRawX();
            this.lastY = (int) motionEvent.getRawY();
            onUpdataLocationListener onupdatalocationlistener = this.mLocationListener;
            if (onupdatalocationlistener != null) {
                int i = this.screenWidth;
                float f = (this.oriRight * 1.0f) / i;
                int i2 = this.screenHeight;
                onupdatalocationlistener.onUpdateLocation((this.oriLeft * 1.0f) / i, f, (this.oriTop * 1.0f) / i2, (this.oriBottom * 1.0f) / i2);
            }
        } else if (action == 1) {
            ViewGroup.LayoutParams newLayoutParams = getNewLayoutParams();
            if (newLayoutParams != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, newLayoutParams);
            }
            this.mIsScale = false;
        }
        invalidate();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$setOnTouchListener$0(View.OnTouchListener onTouchListener, View view, MotionEvent motionEvent) {
        boolean zOnTouch = onTouchListener.onTouch(view, motionEvent);
        onTouchInternal(view, motionEvent);
        return zOnTouch;
    }

    public DragSurfaceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mIsFirstTouch = true;
        this.offset = 20;
        initView();
    }

    private boolean isScale(View view, int i, int i2) {
        int left = view.getLeft();
        int right = view.getRight();
        int bottom = view.getBottom();
        int top = view.getTop();
        if ((right - left) - i < 80 && (bottom - top) - i2 < 80) {
            return true;
        }
        return false;
    }

    private void moveView(View view, int i, int i2) {
        int i3 = this.oriLeft;
        int i4 = i3 + i;
        int i5 = this.offset;
        if (i4 > i5) {
            int i6 = this.oriRight;
            if (i6 + i < this.screenWidth - i5) {
                this.oriLeft = i3 + i;
                this.oriRight = i6 + i;
            }
        }
        int i7 = this.oriTop;
        if (i7 + i2 > i5) {
            int i8 = this.oriBottom;
            if (i8 + i2 < this.screenHeight - i5) {
                this.oriTop = i7 + i2;
                this.oriBottom = i8 + i2;
            }
        }
    }
}
