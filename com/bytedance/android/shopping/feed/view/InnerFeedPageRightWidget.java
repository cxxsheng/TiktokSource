package com.bytedance.android.shopping.feed.view;

import X.C0D93;
import X.C0DAQ;
import X.C0DHV;
import X.C0XNL;
import X.C323670Cfi;
import X.InterfaceC2149008Nh;
import Y.ACListenerS20S0200000_7;
import Y.ACListenerS42S0100000_4;
import Y.ACallableS105S0200000_7;
import Y.AConsumerS95S0100000_7;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.repository.dto.InnerFlowPageStyleDTO;
import com.bytedance.android.shopping.anchorv3.repository.dto.PageStyle;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes53.dex */
public final class InnerFeedPageRightWidget extends FrameLayout {
    public final View a;
    public final View b;
    public final Lazy c;
    public final ImageView d;
    public C0DHV e;
    public ProductFeedViewModel f;

    public final C0DHV getMallResourceCard() {
        return this.e;
    }

    private final int getThreshold() {
        return ((Number) this.c.getValue()).intValue();
    }

    public final void setMallResourceCard(C0DHV c0dhv) {
        this.e = c0dhv;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.v.InnerFeedPageRightWidget", "com_bytedance_android_shopping_feed_view_InnerFeedPageRightWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(int i) {
        if (i > getThreshold()) {
            View view = this.a;
            if (view == null || view.getVisibility() != 0) {
                Context context = getContext();
                if (!C0DAQ.LIZLLL()) {
                    C0D93.LIZJ(new C323670Cfi(), context, null);
                } else {
                    Single.fromCallable(new ACallableS105S0200000_7(context, 2, 2)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
                }
                View view2 = this.a;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
            }
            View view3 = this.a;
            if (view3 != null) {
                view3.setAlpha(Math.max(1.0f, (i - getThreshold()) / MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 30, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                return;
            }
            return;
        }
        View view4 = this.a;
        if (view4 == null) {
            return;
        }
        view4.setVisibility(4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InnerFeedPageRightWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(context, 49));
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0d79, this);
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lsz);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ls0);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ls1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void LIZ(ProductFeedViewModel productViewModel, InterfaceC2149008Nh interfaceC2149008Nh) {
        PageStyle pageStyle;
        boolean z;
        Integer headerMallDisplay;
        Integer headerSearchDisplay;
        Intrinsics.checkNotNullParameter(productViewModel, "productViewModel");
        this.f = productViewModel;
        InnerFlowPageStyleDTO innerFlowPageStyleDTO = productViewModel.z;
        if (innerFlowPageStyleDTO != null) {
            pageStyle = innerFlowPageStyleDTO.getPageStyle();
        } else {
            pageStyle = null;
        }
        if (pageStyle != null && (headerSearchDisplay = pageStyle.getHeaderSearchDisplay()) != null && headerSearchDisplay.intValue() == 3) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Integer headerCartDisplay = pageStyle.getHeaderCartDisplay();
            if (headerCartDisplay != null && headerCartDisplay.intValue() == 1 && (headerMallDisplay = pageStyle.getHeaderMallDisplay()) != null && headerMallDisplay.intValue() == 1) {
                View view = this.b;
                if (view != null) {
                    view.setVisibility(0);
                }
                View view2 = this.b;
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS20S0200000_7(productViewModel, this, 20));
                }
            } else {
                View view3 = this.b;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
            }
        } else {
            View view4 = this.b;
            if (view4 != null) {
                view4.setVisibility(8);
            }
        }
        View view5 = this.a;
        if (view5 != null) {
            view5.setVisibility(0);
        }
        View view6 = this.a;
        if (view6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view6, new ACListenerS42S0100000_4(interfaceC2149008Nh, 43));
        }
    }
}
