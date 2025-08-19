package com.bytedance.android.window.shop.holder.factory;

import X.C0NL6;
import X.C597610NPg;
import X.C597620NPh;
import X.C606080Nj9;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.android.window.shop.widget.ECStructView;
import com.bytedance.android.window.shop.widget.ECStructViewPlanA;
import com.bytedance.android.window.shop.widget.WindowStatusView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowProductHolderFactory$windowHolderCreators$5 extends FunctionReferenceImpl implements Function2<Fragment, C606080Nj9, C597610NPg> {
    public WindowProductHolderFactory$windowHolderCreators$5(Object obj) {
        super(2, obj, WindowProductHolderFactory.class, "createStatusHolder", "createStatusHolder(Landroidx/fragment/app/Fragment;Lcom/bytedance/android/ec/window/base/common/typeddata/WindowTypedDataCache;)Lcom/bytedance/android/window/shop/holder/WindowStatusViewHolder;", 0);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0NPg] */
    @Override // kotlin.jvm.functions.Function2
    public final C597610NPg invoke(final Fragment p0, final C606080Nj9 p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.receiver.getClass();
        Context contextRequireContext = p0.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        final WindowStatusView windowStatusView = new WindowStatusView(contextRequireContext, null, 6);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(windowStatusView, new RecyclerView.LayoutParams(-1, -1));
        return new C0NL6<C597620NPh>(p0, windowStatusView, p1) { // from class: X.0NPg
            public final Fragment r;
            public final WindowStatusView s;

            @Override // X.C0NL6
            public final boolean o2() {
                return true;
            }

            @Override // X.C0NL6
            public final void l2(C0NPE c0npe) {
                View eCStructViewPlanA;
                C597620NPh vo = (C597620NPh) c0npe;
                Intrinsics.checkNotNullParameter(vo, "vo");
                if (C597630NPi.LIZIZ() == 1) {
                    if (Intrinsics.areEqual(vo.k, C606820NkL.LIZJ)) {
                        if (vo.j == WindowLayoutType.SINGLECOLUMN) {
                            Context contextRequireContext2 = this.r.requireContext();
                            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                            eCStructViewPlanA = new C2163708Sy(contextRequireContext2);
                        } else {
                            Context contextRequireContext3 = this.r.requireContext();
                            Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                            eCStructViewPlanA = new ECStructViewPlanA(contextRequireContext3, null);
                        }
                    } else {
                        Context contextRequireContext4 = this.r.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
                        eCStructViewPlanA = new ECStructView(contextRequireContext4) { // from class: X.08Sx
                            @Override // com.bytedance.android.window.shop.widget.ECStructView
                            public final ECStructView.StructType[][] LIZ() {
                                ECStructView.StructType structType = ECStructView.StructType.A;
                                ECStructView.StructType structType2 = ECStructView.StructType.C;
                                ECStructView.StructType[] structTypeArr = {structType, structType2, structType, structType2};
                                ECStructView.StructType structType3 = ECStructView.StructType.B;
                                return new ECStructView.StructType[][]{structTypeArr, new ECStructView.StructType[]{structType3, structType, structType3, structType}};
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(contextRequireContext4, null);
                                Intrinsics.checkNotNullParameter(contextRequireContext4, "context");
                            }

                            @Override // com.bytedance.android.window.shop.widget.ECStructView, android.view.View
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
                                        CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.w.ECStructViewPlanB", "com_bytedance_android_window_shop_widget_ECStructViewPlanB_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    return zBooleanValue;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }
                        };
                    }
                    this.s.setLoading(eCStructViewPlanA);
                }
                WindowStatusView windowStatusView2 = this.s;
                windowStatusView2.setVisibility(0);
                windowStatusView2.setECStatus(0);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(windowStatusView);
                Intrinsics.checkNotNullParameter(p0, "fragment");
                Intrinsics.checkNotNullParameter(windowStatusView, "statusView");
                Intrinsics.checkNotNullParameter(p1, "config");
                this.r = p0;
                this.s = windowStatusView;
            }
        };
    }
}
