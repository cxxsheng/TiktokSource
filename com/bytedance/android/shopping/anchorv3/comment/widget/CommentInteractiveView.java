package com.bytedance.android.shopping.anchorv3.comment.widget;

import X.C02YR;
import X.C0XNL;
import X.C15UM;
import X.C345000DXr;
import X.InterfaceC20565515So;
import Y.AConsumerS95S0100000_7;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.sdk.helper.ECHostUIService;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentLogParams;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentInteractiveView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class CommentInteractiveView extends FrameLayout {
    public static boolean j;
    public static final Lazy<List<Long>> k = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(65));
    public final TextView a;
    public final View b;
    public final ImageView c;
    public final TextView d;
    public final View e;
    public final TextView f;
    public final ViewStub g;
    public LinearLayout h;
    public long i;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (C02YR.LIZ() && !j) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0DvS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Activity activity;
                    CommentInteractiveView commentInteractiveView = this.a;
                    LinearLayout linearLayout = commentInteractiveView.h;
                    if (linearLayout != null && linearLayout.getVisibility() == 0) {
                        ECSPService eCSPService = ECSPService.INSTANCE;
                        if (!eCSPService.getBoolean("has_show_comment_publish_guide_bubble", false)) {
                            eCSPService.setBoolean("has_show_comment_publish_guide_bubble", true);
                            LinearLayout linearLayout2 = commentInteractiveView.h;
                            if (linearLayout2 != null) {
                                Context context = commentInteractiveView.getContext();
                                if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                                    Bundle bundle = new Bundle();
                                    bundle.putInt("text_color", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(commentInteractiveView.getContext(), R.color.__res_0x7f06027e));
                                    bundle.putInt("bg_color", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(commentInteractiveView.getContext(), R.color.__res_0x7f06013a));
                                    bundle.putFloat("text_size", 13.0f);
                                    bundle.putBoolean("need_arrow", true);
                                    bundle.putString("bubble_text", commentInteractiveView.getContext().getString(R.string.__res_0x7f111770));
                                    ECHostUIService.INSTANCE.showDuxPopover(activity, linearLayout2, bundle);
                                }
                            }
                        }
                        CommentInteractiveView.j = true;
                    }
                }
            });
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com4.w.CommentInteractiveView", "com_bytedance_android_shopping_anchorv3_comment_widget_CommentInteractiveView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentInteractiveView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0cee, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.eec);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d_2_res_0x7f0a2068);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d_3_res_0x7f0a2069);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d_8_res_0x7f0a206e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ecc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.eca), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ecb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.g = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.eb1);
    }

    public final void LIZ(long j2, boolean z) {
        if (z) {
            this.c.setImageResource(R.drawable.__res_0x7f0818e8);
            TextView textView = this.d;
            ResourceHelper.Companion companion = ResourceHelper.Companion;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setTextColor(companion.getColor(context, R.color.__res_0x7f06199c));
        } else {
            this.c.setImageResource(R.drawable.__res_0x7f0818e9);
            TextView textView2 = this.d;
            ResourceHelper.Companion companion2 = ResourceHelper.Companion;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView2.setTextColor(companion2.getColor(context2, R.color.__res_0x7f06196d));
        }
        if (j2 <= 0) {
            this.d.setText(R.string.__res_0x7f11171a);
        } else {
            this.d.setText(C345000DXr.LIZ(j2));
        }
    }

    public final void LIZIZ(CommentNodeVO commentNodeVO, InterfaceC20565515So interfaceC20565515So, boolean z) {
        final String commentEntrance;
        final String str;
        CommentLogParams logParams;
        if (z) {
            Lazy<List<Long>> lazy = k;
            if (lazy.getValue().contains(Long.valueOf(commentNodeVO.getId()))) {
                return;
            } else {
                lazy.getValue().add(Long.valueOf(commentNodeVO.getId()));
            }
        }
        CommentParams commentParamsLJI = interfaceC20565515So.LJI();
        if (commentParamsLJI == null || (logParams = commentParamsLJI.getLogParams()) == null || (commentEntrance = logParams.getCommentEntrance()) == null) {
            commentEntrance = "";
        }
        C15UM c15um = C15UM.LIZ;
        final Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final long productId = commentNodeVO.getProductId();
        final long id = commentNodeVO.getId();
        c15um.getClass();
        if (z) {
            str = "shaidan_guide_bar_show";
        } else {
            str = "shaidan_guide_bar_click";
        }
        Single.fromCallable(new Callable() { // from class: X.0Dvz
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C359250Dw0 c359250Dw0 = new C359250Dw0(str);
                String str2 = commentEntrance;
                Intrinsics.checkNotNullParameter(str2, "<set-?>");
                c359250Dw0.a = str2;
                c359250Dw0.b = productId;
                c359250Dw0.c = id;
                C0DMV.LIZ(c359250Dw0, context);
                c359250Dw0.buildLogParams();
                InterfaceC330220CqH.LIZ.getClass();
                c359250Dw0.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
                return c359250Dw0;
            }
        }).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(65), 108), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(66), 108));
    }
}
