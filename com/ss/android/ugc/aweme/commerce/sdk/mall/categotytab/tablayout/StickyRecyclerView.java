package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.tablayout;

import X.C047S;
import X.C0NPT;
import X.C0NPW;
import X.C0NPX;
import X.C0XNL;
import Y.ASListenerS7S0100000_14;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.utils.CategorySettingCenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class StickyRecyclerView extends RecyclerView {
    public boolean a;
    public View b;
    public int c;
    public int d;
    public String e;

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        return 0.0f;
    }

    @Override // android.view.View
    public float getLeftFadingEdgeStrength() {
        return 0.0f;
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        return 0.0f;
    }

    public final View getCurrentStickyingView() {
        return this.b;
    }

    @Override // android.view.View
    public float getRightFadingEdgeStrength() {
        if (this.d == 0) {
            return 0.0f;
        }
        return super.getRightFadingEdgeStrength();
    }

    public final void setRightTransparentWidth(int i) {
        this.d = i;
    }

    public final void setStick(boolean z) {
        this.a = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void scrollToPosition(int i) {
        super.scrollToPosition(i);
        LJIJJLI(false);
    }

    public final void LJIJJLI(boolean z) {
        if (this.a && getLayoutManager() != null && getAdapter() != null) {
            setStickyView(z);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.clipRect(this.c, 0, getWidth(), getHeight());
        super.dispatchDraw(canvas);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.tab14.StickyRecyclerView", "com_ss_android_ugc_aweme_commerce_sdk_mall_categotytab_tablayout_StickyRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v27, types: [T, android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6, types: [T, android.view.View, android.widget.FrameLayout] */
    public final void setStickyView(boolean z) {
        boolean z2;
        final View view;
        C0NPW c0npw;
        C0NPX c0npx;
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        RecyclerView.Adapter adapter = getAdapter();
        if ((layoutManager instanceof LinearLayoutManager) && (adapter instanceof C0NPT)) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            int iFindFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
            int iLIZ = 0;
            if (this.b == null) {
                for (int iMax = Math.max(0, iFindFirstCompletelyVisibleItemPosition - 1); -1 < iMax; iMax--) {
                    if (((C0NPT) adapter).LJJIII(iMax)) {
                        z2 = true;
                        break;
                    }
                }
                z2 = false;
            } else {
                for (int iMax2 = Math.max(0, iFindFirstVisibleItemPosition); -1 < iMax2; iMax2--) {
                    if (((C0NPT) adapter).LJJIII(iMax2)) {
                        z2 = true;
                        break;
                    }
                }
                z2 = false;
            }
            ViewParent parent = getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) parent;
            int childCount = viewGroup.getChildCount();
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                ?? Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                if (Intrinsics.areEqual(Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag(), "StickyRecyclerItem")) {
                    Intrinsics.checkNotNull(Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type android.widget.FrameLayout");
                    objectRef.element = Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                    break;
                }
                i++;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
            if (z2) {
                if (!z) {
                    if (this.b != null && Intrinsics.areEqual(this.e, ((C0NPT) adapter).LJJJZ())) {
                        return;
                    }
                    if (this.b != null && this.c > 0) {
                        C0NPT c0npt = (C0NPT) adapter;
                        if (!c0npt.LJJJLL(this.e) && !c0npt.LJJJLL(c0npt.LJJJZ())) {
                            this.e = c0npt.LJJJZ();
                            return;
                        }
                    }
                }
                C0NPT c0npt2 = (C0NPT) adapter;
                this.e = c0npt2.LJJJZ();
                Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.tablayout.StickyRecyclerView.StickyAdapter");
                int i2 = iFindFirstVisibleItemPosition;
                while (true) {
                    if (-1 < i2) {
                        if (c0npt2.LJJIII(i2)) {
                            RecyclerView.ViewHolder viewHolderCreateViewHolder = adapter.createViewHolder(this, adapter.getItemViewType(i2));
                            Intrinsics.checkNotNullExpressionValue(viewHolderCreateViewHolder, "createViewHolder(...)");
                            adapter.onBindViewHolder(viewHolderCreateViewHolder, i2);
                            view = viewHolderCreateViewHolder.itemView;
                            break;
                        }
                        i2--;
                    } else {
                        view = null;
                        break;
                    }
                }
                int childCount2 = linearLayoutManager.getChildCount();
                int i3 = 0;
                while (true) {
                    if (i3 >= childCount2) {
                        break;
                    }
                    if (c0npt2.LJJIII(iFindFirstVisibleItemPosition + i3)) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3);
                        break;
                    }
                    i3++;
                }
                T t2 = objectRef.element;
                if (t2 != 0) {
                    ((View) t2).setVisibility(0);
                } else {
                    ?? frameLayout = new FrameLayout(getContext());
                    objectRef.element = frameLayout;
                    frameLayout.setTag("StickyRecyclerItem");
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
                    layoutParams.gravity = 16;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) objectRef.element, layoutParams);
                    ((View) objectRef.element).setX(getLeft());
                    viewGroup.addView((View) objectRef.element);
                }
                if (view != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) objectRef.element);
                    ((ViewGroup) objectRef.element).addView(view);
                    TimonTransmit.android_view_View_post((View) objectRef.element, new Runnable() { // from class: X.08Tx
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            view.requestLayout();
                            objectRef.element.requestLayout();
                        }
                    });
                }
                float f = 0.0f;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt == null) {
                    if (view != null) {
                        view.setTranslationX(f);
                    }
                } else if (view != null) {
                    int left = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft();
                    ((View) objectRef.element).measure(View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE));
                    int measuredWidth = ((View) objectRef.element).getMeasuredWidth();
                    if (1 <= left && left < measuredWidth) {
                        f = left - measuredWidth;
                    }
                    view.setTranslationX(f);
                }
                this.b = view;
                if (view != null) {
                    int measuredWidth2 = view.getMeasuredWidth();
                    Lazy lazy = CategorySettingCenter.LIZ;
                    if (((Boolean) CategorySettingCenter.LIZIZ.getValue()).booleanValue() && measuredWidth2 == 0) {
                        if ((view instanceof C0NPW) && (c0npw = (C0NPW) view) != null && (c0npx = c0npw.j) != null) {
                            iLIZ = C047S.LIZ(Float.valueOf((c0npx.LJFF * c0npx.LJII.length()) + 16));
                        }
                        measuredWidth2 = iLIZ;
                    }
                    this.c = Math.max(this.c, measuredWidth2 + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    return;
                }
                return;
            }
            View view2 = (View) objectRef.element;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            this.b = null;
            this.c = 0;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StickyRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickyRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        addOnScrollListener(new ASListenerS7S0100000_14(this, 30));
    }
}
