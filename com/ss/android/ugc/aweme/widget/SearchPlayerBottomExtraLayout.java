package com.ss.android.ugc.aweme.widget;

import X.C0LYJ;
import X.C0XNL;
import X.C0YN2;
import X.C890430Ypi;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.lynx.delegate.BulletWrapperView;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.DualColumnCoverStyleUi;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAutoMultiColumnExperiment;
import com.ss.android.ugc.aweme.search.layout.DrawChildOptFrameLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public final class SearchPlayerBottomExtraLayout extends DrawChildOptFrameLayout {
    public final Lazy a;

    private final FrameLayout getBulletWrapperView() {
        for (Object parent = getParent(); parent instanceof ViewGroup; parent = ((View) parent).getParent()) {
            if (parent instanceof BulletWrapperView) {
                return (FrameLayout) parent;
            }
            if (parent instanceof C890430Ypi) {
                return (FrameLayout) parent;
            }
        }
        return null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SearchPlayerBottomExtraLayout(Context context) {
        this(context, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.search.layout.DrawChildOptFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.SearchPlayerBottomExtraLayout", "com_ss_android_ugc_aweme_widget_SearchPlayerBottomExtraLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchPlayerBottomExtraLayout(Context context, int i) {
        super(context, null, 0, 8);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(413));
        ViewStub viewStub = new ViewStub(context);
        viewStub.setVisibility(8);
        viewStub.setId(R.id.xd3);
        SceneContextHookUtil.setViewInvokePoint(viewStub, "com.ss.android.ugc.aweme.widget.SearchPlayerBottomExtraLayout.initView()");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 80;
        addView(viewStub, layoutParams);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View view;
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xd3) == null) {
            FrameLayout bulletWrapperView = getBulletWrapperView();
            Object objLIZIZ = null;
            if (bulletWrapperView != null) {
                objLIZIZ = C0YN2.LIZIZ(bulletWrapperView, DualColumnCoverStyleUi.LJFF());
            }
            if ((objLIZIZ instanceof View) && (view = (View) objLIZIZ) != null) {
                if (((Boolean) this.a.getValue()).booleanValue() && SearchAutoMultiColumnExperiment.LIZ()) {
                    super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), 1073741824));
                    return;
                } else {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), 1073741824));
                    return;
                }
            }
            super.onMeasure(i, i2);
            return;
        }
        super.onMeasure(i, i2);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Object objLIZIZ;
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xd3) == null) {
            FrameLayout bulletWrapperView = getBulletWrapperView();
            View view = null;
            if (bulletWrapperView != null) {
                objLIZIZ = C0YN2.LIZIZ(bulletWrapperView, DualColumnCoverStyleUi.LJFF());
            } else {
                objLIZIZ = null;
            }
            if (objLIZIZ instanceof View) {
                view = (View) objLIZIZ;
            }
            if (bulletWrapperView != null && view != null) {
                C0LYJ c0lyjLJ = C0YN2.LJ(view, bulletWrapperView);
                C0LYJ c0lyjLJ2 = C0YN2.LJ(this, bulletWrapperView);
                int i5 = c0lyjLJ.LIZ - c0lyjLJ2.LIZ;
                int i6 = c0lyjLJ.LIZIZ - c0lyjLJ2.LIZIZ;
                super.onLayout(z, i5, i6, i5 + getMeasuredWidth(), i6 + getMeasuredHeight());
                if ((getMeasuredWidth() != view.getMeasuredWidth() || getMeasuredHeight() != view.getMeasuredHeight()) && ((Boolean) this.a.getValue()).booleanValue() && SearchAutoMultiColumnExperiment.LIZ()) {
                    TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0LYK
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.requestLayout();
                        }
                    });
                    return;
                }
                return;
            }
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        super.onLayout(z, i, i2, i3, i4);
    }
}
