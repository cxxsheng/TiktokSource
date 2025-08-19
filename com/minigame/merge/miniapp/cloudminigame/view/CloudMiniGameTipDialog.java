package com.minigame.merge.miniapp.cloudminigame.view;

import X.C0JFA;
import X.C0JFD;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.game.health.ui.AbsDialog;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class CloudMiniGameTipDialog extends AbsDialog {
    public static final C0JFD Companion = new Object() { // from class: X.0JFD
    };
    public final BdpAppContext appContext;
    public final C0JFA config;
    public View.OnClickListener curNegativeBtnClickListener;
    public View.OnClickListener curPositiveBtnClickListener;
    public TextView negativeBtn;
    public TextView positiveBtn;

    public final void show() {
        final FragmentActivity fragmentActivity;
        Activity currentActivity = this.appContext.getCurrentActivity();
        if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null) {
            if (((ForeBackgroundService) this.appContext.getService(ForeBackgroundService.class)).isBackground()) {
                ((ForeBackgroundService) this.appContext.getService(ForeBackgroundService.class)).registerForeBackgroundListener(new ForeBackgroundService.ForeBackgroundListener() { // from class: X.0JFB
                    @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
                    public final void onBackground() {
                    }

                    @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
                    public final void onBackgroundOverLimitTime() {
                    }

                    @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
                    public final void onForeground() {
                        this.LIZ.realShow(fragmentActivity);
                        ((ForeBackgroundService) this.LIZ.appContext.getService(ForeBackgroundService.class)).unregisterForeBackgroundListener(this);
                    }
                });
                return;
            } else {
                realShow(fragmentActivity);
                return;
            }
        }
        BdpLogger.e("CloudMiniGameTipDialog", "pop CloudMiniGameTipDialog failed, fragment activity is null");
    }

    public final void realShow(FragmentActivity fragmentActivity) {
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "fragmentActivity.supportFragmentManager");
        if (!isAdded() && !fragmentActivity.isFinishing() && !fragmentActivity.isDestroyed() && !supportFragmentManager.isStateSaved() && !supportFragmentManager.isDestroyed()) {
            show(supportFragmentManager, (String) null);
        } else {
            BdpLogger.e("CloudMiniGameTipDialog", "pop CloudMiniGameTipDialog failed, fragment activity is null");
        }
    }

    public final void setNegativeBtnClickListener(View.OnClickListener negativeBtnClickListener) {
        Intrinsics.checkNotNullParameter(negativeBtnClickListener, "negativeBtnClickListener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setNegativeBtnClickListener btn = ");
        sb.append(this.negativeBtn);
        BdpLogger.i("CloudMiniGameTipDialog", StringBuilderCache.release(sb));
        TextView textView = this.negativeBtn;
        if (textView == null) {
            this.curNegativeBtnClickListener = negativeBtnClickListener;
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, negativeBtnClickListener);
        }
    }

    public final void setPositiveBtnClickListener(View.OnClickListener positiveBtnClickListener) {
        Intrinsics.checkNotNullParameter(positiveBtnClickListener, "positiveBtnClickListener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPositiveBtnClickListener btn = ");
        sb.append(this.positiveBtn);
        BdpLogger.i("CloudMiniGameTipDialog", StringBuilderCache.release(sb));
        TextView textView = this.positiveBtn;
        if (textView == null) {
            this.curPositiveBtnClickListener = positiveBtnClickListener;
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, positiveBtnClickListener);
        }
    }

    private final void initView(View view) {
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qt6)).setText(this.config.LIZ);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qt5)).setText(this.config.LIZIZ);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qt2);
        this.positiveBtn = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qt4);
        if (TextUtils.isEmpty(this.config.LIZJ)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            TextView textView = this.positiveBtn;
            if (textView != null) {
                textView.setVisibility(8);
            }
        } else {
            TextView textView2 = this.positiveBtn;
            if (textView2 != null) {
                textView2.setText(this.config.LIZJ);
            }
            TextView textView3 = this.positiveBtn;
            if (textView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, this.curPositiveBtnClickListener);
            }
            this.curPositiveBtnClickListener = null;
        }
        this.negativeBtn = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qt3);
        if (TextUtils.isEmpty(this.config.LIZLLL)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            TextView textView4 = this.negativeBtn;
            if (textView4 != null) {
                textView4.setVisibility(8);
                return;
            }
            return;
        }
        TextView textView5 = this.negativeBtn;
        if (textView5 != null) {
            textView5.setText(this.config.LIZLLL);
        }
        TextView textView6 = this.negativeBtn;
        if (textView6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView6, this.curNegativeBtnClickListener);
        }
        this.curNegativeBtnClickListener = null;
    }

    public CloudMiniGameTipDialog(BdpAppContext appContext, C0JFA config) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(config, "config");
        this.appContext = appContext;
        this.config = config;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        Window window2;
        WindowManager.LayoutParams attributes;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window2 = dialog.getWindow()) != null && (attributes = window2.getAttributes()) != null) {
            attributes.gravity = 17;
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setDimAmount(0.5f);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null) {
            dialog3.setCancelable(false);
        }
        initView(view);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2482, viewGroup, false);
    }
}
