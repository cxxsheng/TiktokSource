package com.lynx.tasm.behavior.ui.list;

import X.C0XNL;
import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.ui.view.UIComponent;
import defpackage.v2;

/* loaded from: classes46.dex */
public class ListViewHolder extends RecyclerView.ViewHolder {
    public final WrapView mRootView;
    public long operationID;

    public interface MeasureListener {
        void onMeasureCompleted(String str, int i, int i2);
    }

    public static class WrapView extends FrameLayout {
        public int mAdapterPosition;
        public boolean mComponentInitMeasure;
        public int mDirection;
        public int mEstimatedHeight;
        public int mEstimatedWidth;
        public int mLayoutStatus;
        public int mMainAxisGap;
        public MeasureListener mMeasureListener;
        public UIComponent mUIComponent;

        public boolean com_lynx_tasm_behavior_ui_list_ListViewHolder$WrapView__onTouchEvent$___twin___(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return com_lynx_tasm_behavior_ui_list_ListViewHolder$WrapView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
        }

        public MeasureListener getMeasureListener() {
            return this.mMeasureListener;
        }

        public UIComponent getUIComponent() {
            return this.mUIComponent;
        }

        public void setComponentInitMeasure(boolean z) {
            this.mComponentInitMeasure = z;
        }

        @Override // android.view.View
        public void setLayoutDirection(int i) {
            this.mDirection = i;
        }

        public void setMeasureListener(MeasureListener measureListener) {
            this.mMeasureListener = measureListener;
        }

        public WrapView(Context context) {
            super(context);
            this.mEstimatedHeight = 400;
            this.mEstimatedWidth = -1;
        }

        public static boolean com_lynx_tasm_behavior_ui_list_ListViewHolder$WrapView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(WrapView wrapView, MotionEvent motionEvent) {
            Boolean boolValueOf = Boolean.valueOf(wrapView.com_lynx_tasm_behavior_ui_list_ListViewHolder$WrapView__onTouchEvent$___twin___(motionEvent));
            if (boolValueOf != null) {
                boolean zBooleanValue = boolValueOf.booleanValue();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        v2.LIZJ(zBooleanValue, motionEvent, wrapView);
                    }
                } catch (Exception unused) {
                }
                return zBooleanValue;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }

        /* JADX WARN: Type inference failed for: r0v33, types: [android.view.View] */
        @Override // android.widget.FrameLayout, android.view.View
        public void onMeasure(int i, int i2) {
            int measuredWidth;
            int measuredHeight;
            String itemKey;
            UIComponent uIComponent;
            if (this.mLayoutStatus == 0) {
                measuredWidth = this.mEstimatedWidth;
                if (measuredWidth <= 0) {
                    measuredWidth = View.MeasureSpec.getSize(i);
                }
                measuredHeight = this.mEstimatedHeight;
                if (this.mComponentInitMeasure && (uIComponent = this.mUIComponent) != null && uIComponent.getView() != 0 && this.mUIComponent.getView().isLayoutRequested()) {
                    this.mUIComponent.measureChildren();
                }
            } else {
                UIComponent uIComponent2 = this.mUIComponent;
                if (uIComponent2 != null) {
                    uIComponent2.measure();
                    if (2 == this.mLayoutStatus) {
                        this.mLayoutStatus = 3;
                    }
                    measuredWidth = this.mUIComponent.getMarginRight() + this.mUIComponent.getWidth() + this.mUIComponent.getMarginLeft();
                    measuredHeight = this.mUIComponent.getHeight() + this.mUIComponent.getMarginTop() + this.mUIComponent.getMarginBottom() + this.mMainAxisGap;
                    MeasureListener measureListener = this.mMeasureListener;
                    if (measureListener != null) {
                        measureListener.onMeasureCompleted(this.mUIComponent.getItemKey(), measuredWidth, measuredHeight);
                    }
                } else {
                    measuredWidth = getMeasuredWidth();
                    measuredHeight = getMeasuredHeight();
                }
            }
            setMeasuredDimension(measuredWidth, measuredHeight);
            if (UIList.DEBUG) {
                Object[] objArr = new Object[5];
                objArr[0] = Integer.valueOf(this.mAdapterPosition);
                UIComponent uIComponent3 = this.mUIComponent;
                if (uIComponent3 != null) {
                    itemKey = uIComponent3.getItemKey();
                } else {
                    itemKey = "";
                }
                objArr[1] = itemKey;
                objArr[2] = Integer.valueOf(getMeasuredWidth());
                objArr[3] = Integer.valueOf(getMeasuredHeight());
                objArr[4] = Integer.valueOf(this.mLayoutStatus);
                LLog.i("UIList", String.format("WrapView.onMeasure: position=%d, itemKey=%s, measuredSize=(w %d, h %d), mLayoutStatus=%d", objArr));
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v14, types: [android.view.View] */
        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        public void onLayout(boolean z, int i, int i2, int i3, int i4) {
            int i5;
            String itemKey;
            if (UIList.DEBUG) {
                Object[] objArr = new Object[7];
                objArr[0] = Integer.valueOf(this.mAdapterPosition);
                UIComponent uIComponent = this.mUIComponent;
                if (uIComponent != null) {
                    itemKey = uIComponent.getItemKey();
                } else {
                    itemKey = "";
                }
                objArr[1] = itemKey;
                objArr[2] = Integer.valueOf(i);
                objArr[3] = Integer.valueOf(i2);
                objArr[4] = Integer.valueOf(i3);
                objArr[5] = Integer.valueOf(i4);
                objArr[6] = Integer.valueOf(this.mLayoutStatus);
                LLog.i("UIList", String.format("WrapView.onLayout: position=%d, itemKey=%s, layout=(l %d, t %d, r %d, b %d), mLayoutStatus=%d", objArr));
            }
            UIComponent uIComponent2 = this.mUIComponent;
            if (uIComponent2 != null) {
                uIComponent2.setTop(0);
                this.mUIComponent.setLeft(0);
                this.mUIComponent.layout();
                int marginLeft = this.mUIComponent.getMarginLeft();
                int marginTop = this.mUIComponent.getMarginTop();
                int width = this.mUIComponent.getWidth();
                int height = this.mUIComponent.getHeight();
                if (this.mDirection == 1) {
                    i5 = (i3 - i) - width;
                } else {
                    i5 = 0;
                }
                ((ViewGroup) this.mUIComponent.getView()).layout(marginLeft + i5, marginTop, marginLeft + width + i5, height + marginTop);
                if (this.mUIComponent.getOverflow() != 0 && getParent() != null) {
                    ((ViewGroup) getParent()).setClipChildren(false);
                }
                Rect clipBounds = ViewCompat.getClipBounds(this.mUIComponent.getView());
                if (clipBounds != null) {
                    clipBounds.set(Math.min(clipBounds.left, i), Math.min(clipBounds.top, i2), Math.max(clipBounds.right, i3), Math.max(clipBounds.bottom, i4));
                    ViewCompat.setClipBounds(this, clipBounds);
                }
            }
        }
    }

    public UIComponent getUIComponent() {
        return this.mRootView.mUIComponent;
    }

    public void removeUIComponent() {
        UIComponent uIComponent = this.mRootView.mUIComponent;
        if (uIComponent != null) {
            String itemKey = uIComponent.getItemKey();
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.mRootView);
            } catch (NullPointerException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ListViewHolder removeUIComponent.the itemKey is ");
                sb.append(itemKey);
                sb.append(" errorMessage:");
                sb.append(e.getMessage());
                LLog.e("UIList", StringBuilderCache.release(sb));
            }
            this.mRootView.mUIComponent = null;
        }
    }

    public ListViewHolder(WrapView wrapView) {
        super(wrapView);
        this.mRootView = wrapView;
    }

    public void setEstimatedHeight(int i) {
        if (i > 0) {
            this.mRootView.mEstimatedHeight = i;
        }
    }

    public void setEstimatedWidth(int i) {
        if (i > 0) {
            this.mRootView.mEstimatedWidth = i;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.view.View] */
    public void setUIComponent(UIComponent uIComponent) {
        this.mRootView.mUIComponent = uIComponent;
        this.mRootView.addView((View) uIComponent.getView(), new FrameLayout.LayoutParams(-1, -2));
        this.mRootView.mAdapterPosition = getAdapterPosition();
    }
}
