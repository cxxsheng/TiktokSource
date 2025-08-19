package com.bytedance.android.window.shop.widget;

import X.C0XNL;
import X.C615860Nyv;
import Y.ACListenerS5S0300000_3;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowHeadBubbleDoubleCard extends ConstraintLayout {
    public TextView a;
    public TextView b;
    public SimpleDraweeView c;
    public SimpleDraweeView d;
    public SimpleDraweeView e;
    public View f;

    public final SimpleDraweeView getEntrance() {
        SimpleDraweeView simpleDraweeView = this.c;
        if (simpleDraweeView != null) {
            return simpleDraweeView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("entrance");
        return null;
    }

    public final TextView getSubTitle() {
        TextView textView = this.b;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("subTitle");
        return null;
    }

    public final TextView getTitle() {
        TextView textView = this.a;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_TITLE);
        return null;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hbk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        setTitle((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hbi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        setSubTitle((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ha__res_0x7f0a3375);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        setEntrance((SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hbf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hbh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hbb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
    }

    public final void setEntrance(SimpleDraweeView simpleDraweeView) {
        Intrinsics.checkNotNullParameter(simpleDraweeView, "<set-?>");
        this.c = simpleDraweeView;
    }

    public final void setSubTitle(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.b = textView;
    }

    public final void setTitle(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.a = textView;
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
                CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.w.WindowHeadBubbleDoubleCard", "com_bytedance_android_window_shop_widget_WindowHeadBubbleDoubleCard_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowHeadBubbleDoubleCard(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void D1(C615860Nyv bubbleVO, Function1<? super String, Unit> function1, Function2<? super String, ? super String, Unit> function2, Function4<? super View, ? super C615860Nyv, ? super Integer, ? super Function0<Unit>, Unit> function4, int i) {
        String string;
        ECUrlModel eCUrlModel;
        ECUrlModel eCUrlModel2;
        Intrinsics.checkNotNullParameter(bubbleVO, "bubbleVO");
        getTitle().setText(bubbleVO.LIZ);
        getSubTitle().setText(bubbleVO.LIZLLL);
        Integer num = bubbleVO.LJFF;
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        function2.invoke("bubble_show", string);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS5S0300000_3(function1, bubbleVO, function2, 14));
        SimpleDraweeView simpleDraweeView = this.d;
        if (simpleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productOne");
            simpleDraweeView = null;
        }
        List<? extends ECUrlModel> list = bubbleVO.LIZJ;
        if (list != null) {
            eCUrlModel = (ECUrlModel) CollectionsKt___CollectionsKt.getOrNull(list, 0);
        } else {
            eCUrlModel = null;
        }
        ImageHelper.LIZIZ(simpleDraweeView, eCUrlModel, null, null, null, null, null);
        SimpleDraweeView simpleDraweeView2 = this.e;
        if (simpleDraweeView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productTwo");
            simpleDraweeView2 = null;
        }
        List<? extends ECUrlModel> list2 = bubbleVO.LIZJ;
        if (list2 != null) {
            eCUrlModel2 = (ECUrlModel) CollectionsKt___CollectionsKt.getOrNull(list2, 1);
        } else {
            eCUrlModel2 = null;
        }
        ImageHelper.LIZIZ(simpleDraweeView2, eCUrlModel2, null, null, null, null, null);
        function4.invoke(this, bubbleVO, Integer.valueOf(i), null);
    }
}
