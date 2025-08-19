package com.minigame.merge.miniapp.mix.loading;

import X.C298550BgI;
import Y.ACListenerS43S0100000_6;
import android.os.Bundle;
import android.text.method.ScrollingMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.minigame.merge.miniapp.game.health.ui.AbsDialog;
import com.minigame.merge.miniapp.mix.UnityPluginLoadingService;
import com.minigame.merge.miniapp.mix.loading.CustomLoadFailedDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public final class CustomLoadFailedDialog extends AbsDialog {
    public static final C298550BgI Companion = new Object() { // from class: X.0BgI
    };
    public final BdpAppContext appContext;
    public final int btnType;
    public final String errorMsg;
    public View rootView;
    public final Runnable showVisibility;

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public final int getBtnType() {
        return this.btnType;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    public final void closeAllDialog() {
        dismiss();
        ((UnityPluginLoadingService) this.appContext.getService(UnityPluginLoadingService.class)).hideLoading();
    }

    public final void adjustContentHeight(View view, TextView textView) {
        int measuredHeight;
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q9u);
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(view.getMeasuredHeight(), (int) DuxUnitExtensionKt.dp2px(406.0f));
        int bottom = textView.getBottom() - textView.getTop();
        int measuredHeight2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q9z).getMeasuredHeight();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q9w);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0) {
            measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        textView2.setMaxHeight(RangesKt___RangesKt.coerceAtLeast((int) ((((((iCoerceAtMost - bottom) - measuredHeight2) - measuredHeight) - view.getPaddingTop()) - view.getPaddingBottom()) - DuxUnitExtensionKt.dp2px(100.0f)), DuxUnitExtensionKt.dp2px(20)));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.rootView = view;
        setCancelable(false);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q9u);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q9w);
        final TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q9v);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q9t);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q9y);
        textView.setMovementMethod(ScrollingMovementMethod.getInstance());
        textView.setText(this.errorMsg);
        view.setVisibility(4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0BgF
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                TimonTransmit.android_view_View_removeCallbacks(view, this.showVisibility);
                TimonTransmit.android_view_View_postDelayed(view, this.showVisibility, 100L);
            }
        });
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0BgG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CustomLoadFailedDialog customLoadFailedDialog = this.a;
                View view2 = view;
                TextView leftBtn = textView2;
                Intrinsics.checkNotNullExpressionValue(leftBtn, "leftBtn");
                customLoadFailedDialog.adjustContentHeight(view2, leftBtn);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS43S0100000_6(this, 363));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS43S0100000_6(this, 364));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS43S0100000_6(this, 365));
        if (this.btnType == 1) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d252e, viewGroup, false);
    }

    public CustomLoadFailedDialog(BdpAppContext appContext, String errorMsg, int i) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.appContext = appContext;
        this.errorMsg = errorMsg;
        this.btnType = i;
        this.showVisibility = new Runnable() { // from class: X.0BgH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view = this.a.rootView;
                if (view != null) {
                    view.setVisibility(0);
                }
            }
        };
    }
}
