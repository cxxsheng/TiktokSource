package com.tt.miniapp.trade;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class TradeCommentItemView extends FrameLayout {
    public SimpleDraweeView drawable;
    public TextView textView;

    public boolean com_tt_miniapp_trade_TradeCommentItemView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_trade_TradeCommentItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TradeCommentItemView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void update(MicroAppChooseCommentModel data) {
        String avatarUrl;
        DraweeController controller;
        Intrinsics.checkNotNullParameter(data, "data");
        MicroAppChooseCommentUserModel commentUser = data.getCommentUser();
        String string = null;
        if (commentUser != null && (avatarUrl = commentUser.getAvatarUrl()) != null && avatarUrl.length() != 0) {
            SimpleDraweeView simpleDraweeView = this.drawable;
            if (simpleDraweeView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, new LinearLayout.LayoutParams((int) UIUtils.sp2Px(getContext(), 20.0f), (int) UIUtils.sp2Px(getContext(), 20.0f)));
            }
            SimpleDraweeView simpleDraweeView2 = this.drawable;
            if (simpleDraweeView2 != null) {
                GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(getResources());
                genericDraweeHierarchyBuilder.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                genericDraweeHierarchyBuilder.setRoundingParams(RoundingParams.asCircle());
                simpleDraweeView2.setHierarchy(genericDraweeHierarchyBuilder.build());
            }
            SimpleDraweeView simpleDraweeView3 = this.drawable;
            if (simpleDraweeView3 != null) {
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                SimpleDraweeView simpleDraweeView4 = this.drawable;
                if (simpleDraweeView4 != null) {
                    controller = simpleDraweeView4.getController();
                } else {
                    controller = null;
                }
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(controller);
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
                pipelineDraweeControllerBuilder.setUri(avatarUrl);
                simpleDraweeView3.setController(pipelineDraweeControllerBuilder.build());
            }
        }
        TextView textView = this.textView;
        if (textView != null) {
            String text = data.getText();
            if (text != null) {
                string = StringsKt__StringsKt.trim((CharSequence) text).toString();
            }
            textView.setText(string);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TradeCommentItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_tt_miniapp_trade_TradeCommentItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(TradeCommentItemView tradeCommentItemView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(tradeCommentItemView.com_tt_miniapp_trade_TradeCommentItemView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, tradeCommentItemView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.tra16.TradeCommentItemView", "com_tt_miniapp_trade_TradeCommentItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TradeCommentItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2521, this);
        this.drawable = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d_m_res_0x7f0a1fe0);
        this.textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.eea);
    }
}
