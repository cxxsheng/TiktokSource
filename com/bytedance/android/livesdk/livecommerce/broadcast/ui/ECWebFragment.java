package com.bytedance.android.livesdk.livecommerce.broadcast.ui;

import X.C0XNL;
import X.C20581215Yp;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment;
import com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import org.json.JSONException;

/* loaded from: classes14.dex */
public class ECWebFragment extends ECBaseDialogFragment<C20581215Yp> {
    public ImageView mBackImageView;
    public String mTitle;
    public TextView mTitleTextView;
    public String mUrl;
    public WebView mWebView;

    private void observeData() {
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment
    public int getAnimationType() {
        return 3;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment
    public int getLayoutId() {
        return R.layout.__res_0x7f0d0dd3;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/livecommerce/broadcast/ui/ECWebFragment";
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ECWebFragment";
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_livesdk_livecommerce_broadcast_ui_ECWebFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment
    public void onLoadingData() {
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment
    public void onLoadingError() {
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment
    public void onLoadingFinish() {
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment
    public boolean transparentDialogBackground() {
        return true;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment
    public ViewGroup.MarginLayoutParams newContentLayoutParams() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) (ECDisplayUtils.LIZ(getContext()) * getContentHeightRatio()));
        layoutParams.gravity = 80;
        return layoutParams;
    }

    private void findView() throws JSONException {
        View view = getView();
        if (view == null) {
            return;
        }
        this.mBackImageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_back);
        this.mTitleTextView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title);
        this.mWebView = (WebView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._5ai_res_0x7f0acb0f);
        this.mTitleTextView.setText(this.mTitle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(this.mWebView, new WebViewClient());
        this.mWebView.setWebChromeClient(new WebChromeClient() { // from class: X.0WQ0
            @Override // android.webkit.WebChromeClient
            public final void onReceivedTitle(WebView webView, String str) {
                this.LIZ.setTitle(str);
            }
        });
        WebSettings settings = this.mWebView.getSettings();
        settings.setJavaScriptEnabled(false);
        settings.setLoadsImagesAutomatically(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(this.mWebView, this.mUrl);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mBackImageView, this);
    }

    public void setTitle(String str) {
        this.mTitle = str;
        this.mTitleTextView.setText(str);
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment
    public C20581215Yp bindViewModel(Fragment fragment) {
        return (C20581215Yp) ViewModelProviders.of(this).get(C20581215Yp.class);
    }

    public void com_bytedance_android_livesdk_livecommerce_broadcast_ui_ECWebFragment__onClick$___twin___(View view) {
        super.onClick(view);
        if (view == this.mBackImageView) {
            dismiss();
        }
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment
    public void initArgs(Bundle bundle) {
        super.initArgs(bundle);
        if (bundle != null) {
            this.mTitle = bundle.getString(MiPushMessage.KEY_TITLE);
            this.mUrl = bundle.getString("url");
        }
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) throws JSONException {
        super.onActivityCreated(bundle);
        getViewModel().getClass();
        findView();
        observeData();
        getViewModel().getClass();
    }

    public static void com_bytedance_android_livesdk_livecommerce_broadcast_ui_ECWebFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ECWebFragment eCWebFragment, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_livesdk_livecommerce_broadcast_ui_ECWebFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(eCWebFragment, view);
        } else {
            OperateMonitor.onClick(view, eCWebFragment.getClass().getName());
            com_bytedance_android_livesdk_livecommerce_broadcast_ui_ECWebFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(eCWebFragment, view);
        }
    }

    public static ECWebFragment newInstance(String str, String str2) {
        ECWebFragment eCWebFragment = new ECWebFragment();
        Bundle bundle = new Bundle();
        bundle.putString(MiPushMessage.KEY_TITLE, str);
        bundle.putString("url", str2);
        eCWebFragment.setArguments(bundle);
        return eCWebFragment;
    }

    public static void com_bytedance_android_livesdk_livecommerce_broadcast_ui_ECWebFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ECWebFragment eCWebFragment, View view) {
        String simpleName;
        eCWebFragment.com_bytedance_android_livesdk_livecommerce_broadcast_ui_ECWebFragment__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(eCWebFragment.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.bro.ui.ECWebFragment", "com_bytedance_android_livesdk_livecommerce_broadcast_ui_ECWebFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
