package com.bytedance.android.window.shop.holder.factory;

import X.C0NJZ;
import X.C0NL6;
import X.C596040NJf;
import X.C606080Nj9;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowHeaderHolderFactory$windowHolderCreators$5 extends FunctionReferenceImpl implements Function2<Fragment, C606080Nj9, C596040NJf> {
    public WindowHeaderHolderFactory$windowHolderCreators$5(Object obj) {
        super(2, obj, WindowHeaderHolderFactory.class, "createMarginHolder", "createMarginHolder(Landroidx/fragment/app/Fragment;Lcom/bytedance/android/ec/window/base/common/typeddata/WindowTypedDataCache;)Lcom/bytedance/android/window/shop/holder/WindowHeaderEmptyAreaHolder;", 0);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0NJf] */
    @Override // kotlin.jvm.functions.Function2
    public final C596040NJf invoke(final Fragment p0, C606080Nj9 p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.receiver.getClass();
        return new C0NL6<C0NJZ>(p0) { // from class: X.0NJf
            /* JADX WARN: Illegal instructions before constructor call */
            {
                Intrinsics.checkNotNullParameter(p0, "fragment");
                Context contextRequireContext = p0.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                super(new View(contextRequireContext) { // from class: X.03yh
                    @Override // android.view.View
                    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
                        return false;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(contextRequireContext);
                        Intrinsics.checkNotNullParameter(contextRequireContext, "context");
                    }

                    @Override // android.view.View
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
                                CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.hol.WindowHeaderEmptyAreaHolder$ClickTransparentView", "com_bytedance_android_window_shop_holder_WindowHeaderEmptyAreaHolder$ClickTransparentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                });
            }

            @Override // X.C0NL6
            public final void l2(C0NPE c0npe) {
                C0NJZ vo = (C0NJZ) c0npe;
                Intrinsics.checkNotNullParameter(vo, "vo");
                View view = this.itemView;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = ECDensityUtil.INSTANCE.getDp(Double.valueOf(vo.j));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
        };
    }
}
