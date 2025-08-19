package com.ss.android.ugc.aweme.modules.videoInfo.panel;

import X.C2314108vI;
import Y.ACListenerS19S0200000_6;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class RelatedFeedDebugPanel extends AbsBottomDialogPanel {
    public final String debugInfo;

    @Override // com.ss.android.ugc.aweme.modules.videoInfo.panel.AbsBottomDialogPanel
    public String getInfoType() {
        return "debug";
    }

    @Override // com.ss.android.ugc.aweme.modules.videoInfo.panel.AbsBottomDialogPanel
    public void initContent(final FrameLayout contentContainer) {
        Intrinsics.checkNotNullParameter(contentContainer, "contentContainer");
        Context context = contentContainer.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final DuxTextView duxTextView = new DuxTextView(context, null, 0);
        TimonTransmit.android_view_View_post(duxTextView, new Runnable() { // from class: X.03dh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FrameLayout.LayoutParams layoutParams;
                ViewGroup.LayoutParams layoutParams2 = duxTextView.getLayoutParams();
                if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                    layoutParams.width = -1;
                    float f = 10;
                    contentContainer.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams);
                }
            }
        });
        duxTextView.setText(this.debugInfo);
        duxTextView.setTextSpec(DuxTextView.TextSpec.T1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS19S0200000_6(duxTextView, this, 105));
        contentContainer.addView(duxTextView);
    }

    @Override // com.ss.android.ugc.aweme.modules.videoInfo.panel.AbsBottomDialogPanel
    public void initTopTitle(FrameLayout topTitleContainer) {
        Intrinsics.checkNotNullParameter(topTitleContainer, "topTitleContainer");
        Context context = topTitleContainer.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final DuxTextView duxTextView = new DuxTextView(context, null, 0);
        TimonTransmit.android_view_View_post(duxTextView, new Runnable() { // from class: X.03di
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FrameLayout.LayoutParams layoutParams;
                ViewGroup.LayoutParams layoutParams2 = duxTextView.getLayoutParams();
                if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                    layoutParams.width = -1;
                    float f = 10;
                    layoutParams.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 45, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams);
                }
            }
        });
        duxTextView.setTextSpec(DuxTextView.TextSpec.H1);
        duxTextView.setText("debug信息，数据来源于aweme.extra");
        topTitleContainer.addView(duxTextView);
        Context context2 = topTitleContainer.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        final DuxImageView duxImageView = new DuxImageView(context2, null, 6, 0);
        TimonTransmit.android_view_View_post(duxImageView, new Runnable() { // from class: X.03df
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FrameLayout.LayoutParams layoutParams;
                ViewGroup.LayoutParams layoutParams2 = duxImageView.getLayoutParams();
                if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                    float f = 10;
                    layoutParams.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    layoutParams.gravity = 8388613;
                    float f2 = 40;
                    layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, layoutParams);
                }
            }
        });
        duxImageView.setImageResource(R.drawable.__res_0x7f082ecd);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS40S0100000_2(this, 3206));
        topTitleContainer.addView(duxImageView);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RelatedFeedDebugPanel(String str, C2314108vI panelParams) {
        super(panelParams);
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        this.debugInfo = str;
    }
}
