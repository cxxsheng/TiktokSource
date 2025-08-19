package com.bytedance.android.window.shop.widget;

import X.C0XNL;
import X.C2246208kL;
import X.C2246508kO;
import X.C357840Dtj;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.widget.NoneSymmetryDecoration;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.android.window.shop.home.presenter.ECWindowInfoLinearManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class WindowEveryoneTalkCard extends ConstraintLayout {
    public ECDraweeView a;
    public RecyclerView b;
    public View c;

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4_u_res_0x7f0acacb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4_s_res_0x7f0acac9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4_t_res_0x7f0acaca);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.b = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.w.WindowEveryoneTalkCard", "com_bytedance_android_window_shop_widget_WindowEveryoneTalkCard_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowEveryoneTalkCard(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void D1(final List<C2246508kO> impressionWords, Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(impressionWords, "impressionWords");
        RecyclerView recyclerView = this.b;
        ECDraweeView eCDraweeView = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recycleView");
            recyclerView = null;
        }
        recyclerView.setAdapter(new C2246208kL());
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recycleView");
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(new ECWindowInfoLinearManager());
        RecyclerView recyclerView3 = this.b;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recycleView");
            recyclerView3 = null;
        }
        recyclerView3.addItemDecoration(new NoneSymmetryDecoration(getContext(), 0.0f, C357840Dtj.LIZIZ(4), 0.0f, 0.0f, AFLambdaS356S0000000_4.get$arr$(130)));
        RecyclerView recyclerView4 = this.b;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recycleView");
            recyclerView4 = null;
        }
        RecyclerView.Adapter adapter = recyclerView4.getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.bytedance.android.window.shop.home.adapter.WindowAutoScrollViewAdapter");
        C2246208kL c2246208kL = (C2246208kL) adapter;
        ALambdaS888S0100000_4 aLambdaS888S0100000_4 = new ALambdaS888S0100000_4((Function1) function1, 83);
        c2246208kL.getClass();
        c2246208kL.b = aLambdaS888S0100000_4;
        ((ArrayList) c2246208kL.a).clear();
        c2246208kL.notifyDataSetChanged();
        ((ArrayList) c2246208kL.a).addAll(impressionWords);
        c2246208kL.notifyItemRangeInserted(0, impressionWords.size());
        RecyclerView recyclerView5 = this.b;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recycleView");
            recyclerView5 = null;
        }
        TimonTransmit.android_view_View_post(recyclerView5, new Runnable() { // from class: X.08kN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final ECWindowInfoLinearManager eCWindowInfoLinearManager;
                C2246208kL c2246208kL2;
                StaggeredGridLayoutManager staggeredGridLayoutManager;
                int[] iArrFindLastCompletelyVisibleItemPositions;
                RecyclerView recyclerView6 = this.a.b;
                RecyclerView recyclerView7 = null;
                if (recyclerView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recycleView");
                    recyclerView6 = null;
                }
                RecyclerView.LayoutManager layoutManager = recyclerView6.getLayoutManager();
                if ((layoutManager instanceof StaggeredGridLayoutManager) && (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager) != null && (iArrFindLastCompletelyVisibleItemPositions = staggeredGridLayoutManager.findLastCompletelyVisibleItemPositions(null)) != null) {
                    for (int i : iArrFindLastCompletelyVisibleItemPositions) {
                        if (i == impressionWords.size() - 1) {
                            return;
                        }
                    }
                }
                RecyclerView recyclerView8 = this.a.b;
                if (recyclerView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recycleView");
                    recyclerView8 = null;
                }
                RecyclerView.Adapter adapter2 = recyclerView8.getAdapter();
                if ((adapter2 instanceof C2246208kL) && (c2246208kL2 = (C2246208kL) adapter2) != null) {
                    List<C2246508kO> list = c2246208kL2.a;
                    ((ArrayList) list).addAll(list);
                    c2246208kL2.notifyDataSetChanged();
                }
                RecyclerView recyclerView9 = this.a.b;
                if (recyclerView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recycleView");
                    recyclerView9 = null;
                }
                RecyclerView.LayoutManager layoutManager2 = recyclerView9.getLayoutManager();
                if ((layoutManager2 instanceof ECWindowInfoLinearManager) && (eCWindowInfoLinearManager = (ECWindowInfoLinearManager) layoutManager2) != null) {
                    RecyclerView recyclerView10 = this.a.b;
                    if (recyclerView10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("recycleView");
                    } else {
                        recyclerView7 = recyclerView10;
                    }
                    int size = impressionWords.size();
                    final int iLIZIZ = C357840Dtj.LIZIZ(6);
                    Intrinsics.checkNotNullParameter(recyclerView7, "recyclerView");
                    final Context context = recyclerView7.getContext();
                    LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.0OHW
                        @Override // androidx.recyclerview.widget.LinearSmoothScroller
                        public final int getHorizontalSnapPreference() {
                            return -1;
                        }

                        @Override // androidx.recyclerview.widget.LinearSmoothScroller
                        public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                            Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
                            return eCWindowInfoLinearManager.a / displayMetrics.densityDpi;
                        }

                        @Override // androidx.recyclerview.widget.LinearSmoothScroller
                        public final int calculateTimeForDeceleration(int i2) {
                            return (int) Math.ceil(calculateTimeForScrolling(i2));
                        }

                        @Override // androidx.recyclerview.widget.LinearSmoothScroller
                        public final int calculateDyToMakeVisible(View view, int i2) {
                            return super.calculateDyToMakeVisible(view, i2) + iLIZIZ;
                        }

                        @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
                        public final void onTargetFound(View targetView, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
                            Intrinsics.checkNotNullParameter(targetView, "targetView");
                            Intrinsics.checkNotNullParameter(state, "state");
                            Intrinsics.checkNotNullParameter(action, "action");
                            int iCalculateDxToMakeVisible = calculateDxToMakeVisible(targetView, -1);
                            int iCalculateDyToMakeVisible = calculateDyToMakeVisible(targetView, getVerticalSnapPreference());
                            int iCalculateTimeForDeceleration = calculateTimeForDeceleration((int) Math.sqrt((iCalculateDxToMakeVisible * iCalculateDxToMakeVisible) + (iCalculateDyToMakeVisible * iCalculateDyToMakeVisible)));
                            if (iCalculateTimeForDeceleration > 0) {
                                action.update(-iCalculateDxToMakeVisible, -iCalculateDyToMakeVisible, iCalculateTimeForDeceleration, this.mLinearInterpolator);
                            }
                        }
                    };
                    linearSmoothScroller.setTargetPosition(size);
                    eCWindowInfoLinearManager.startSmoothScroll(linearSmoothScroller);
                }
            }
        });
        View view = this.c;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entrance");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(function1, (Function1<? super View, Unit>) 983));
        ECDraweeView eCDraweeView2 = this.a;
        if (eCDraweeView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_TITLE);
        } else {
            eCDraweeView = eCDraweeView2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(eCDraweeView, new ACListenerS40S0100000_2(function1, (Function1<? super View, Unit>) 984));
    }
}
