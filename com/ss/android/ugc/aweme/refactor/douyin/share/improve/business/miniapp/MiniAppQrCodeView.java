package com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.miniapp;

import X.InterfaceC1094520eTn;
import android.app.Activity;
import android.graphics.Bitmap;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.share.config.QrCodeDynamicModel;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class MiniAppQrCodeView implements InterfaceC1094520eTn {
    public static final MiniAppQrCodeView LIZ = new MiniAppQrCodeView();

    @Override // X.InterfaceC1094520eTn
    public final int LIZIZ() {
        return 24;
    }

    @Override // X.InterfaceC1094520eTn
    public final void LJ(int i, ShareQrcodeConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    public static final class Wrapper {
        public final View target;

        public final View getTarget() {
            return this.target;
        }

        public final int getHeight() {
            return this.target.getLayoutParams().height;
        }

        public final int getWidth() {
            return this.target.getLayoutParams().width;
        }

        public Wrapper(View target) {
            Intrinsics.checkNotNullParameter(target, "target");
            this.target = target;
        }

        public final void setHeight(int i) {
            ViewGroup.LayoutParams layoutParams = this.target.getLayoutParams();
            layoutParams.height = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.target, layoutParams);
        }

        public final void setWidth(int i) {
            ViewGroup.LayoutParams layoutParams = this.target.getLayoutParams();
            layoutParams.width = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.target, layoutParams);
        }
    }

    @Override // X.InterfaceC1094520eTn
    public final ViewGroup LIZLLL(ShareQrcodeConfig config) {
        final ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(config, "config");
        Activity context = config.getContext();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2538, new FrameLayout(context));
        if (!(viewInflate instanceof ViewGroup) || (viewGroup = (ViewGroup) viewInflate) == null) {
            return null;
        }
        QrShowInfo qrShowInfo = config.getQrShowInfo();
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2o8_res_0x7f0aba70)).setText(qrShowInfo.f);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2o6_res_0x7f0aba6e)).setText(qrShowInfo.g);
        DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.uje);
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext()));
            dmtStatusView.setVisibility(0);
            dmtStatusView.showLoading();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.r_q), new View.OnClickListener() { // from class: X.04oU
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1252704oU.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1252704oU viewOnClickListenerC1252704oU, View view) {
                String simpleName;
                viewOnClickListenerC1252704oU.getClass();
                ALog.i("MiniAppQrCodeView", "onClick qrcode view");
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1252704oU.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.re.dou.sha.imp.bu.m.MiniAppQrCodeView$getShowView$1$2", "com_ss_android_ugc_aweme_refactor_douyin_share_improve_business_miniapp_MiniAppQrCodeView$getShowView$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        final ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.lk__res_0x7f0a4e97);
        TimonTransmit.android_view_View_post(imageView, new Runnable() { // from class: X.03bY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int screenWidth = UIUtils.getScreenWidth(viewGroup.getContext());
                imageView.getLayoutParams().height = (int) (imageView.getWidth() * (UIUtils.getScreenHeight(viewGroup.getContext()) / screenWidth));
            }
        });
        return viewGroup;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v26, types: [T, java.lang.String] */
    @Override // X.InterfaceC1094520eTn
    public final ViewGroup LIZ(ShareQrcodeConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        ImageView imageView = null;
        if (Intrinsics.areEqual(((LinkedHashMap) config.LJII).get("channel"), "chat_merge")) {
            Activity context = config.getContext();
            QrCodeDynamicModel dymModel = config.getDymModel();
            QrShowInfo qrShowInfo = config.getQrShowInfo();
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2536, (ViewGroup) null);
            Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) viewInflate;
            viewGroup.setBackgroundColor(ResUtilKt.getColor(R.color.white));
            ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ll8);
            if (imageView2 != null) {
                imageView2.setImageBitmap((Bitmap) ((LinkedHashMap) dymModel.LIZ).get(Integer.valueOf(R.id.ll8)));
            }
            ImageView imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.lk__res_0x7f0a4e97);
            if (imageView3 != null) {
                imageView3.setImageBitmap((Bitmap) ((LinkedHashMap) dymModel.LIZ).get(Integer.valueOf(R.id.lk__res_0x7f0a4e97)));
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2o8_res_0x7f0aba70)).setText(qrShowInfo.f);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2o6_res_0x7f0aba6e)).setText(qrShowInfo.g);
            SpannableString spannableString = new SpannableString(ResUtilKt.getString(R.string.__res_0x7f118159));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(ResUtilKt.getColor(R.color.__res_0x7f0601ae)), 2, 6, 17);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 2, 6, 17);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2_a_res_0x7f0abdee)).setText(spannableString);
            viewGroup.measure(View.MeasureSpec.makeMeasureSpec((int) UIUtils.dip2Px(context, 280.0f), 1073741824), View.MeasureSpec.makeMeasureSpec((int) UIUtils.dip2Px(context, 704.0f), 1073741824));
            viewGroup.layout(0, 0, viewGroup.getMeasuredWidth(), viewGroup.getMeasuredHeight());
            return viewGroup;
        }
        Activity context2 = config.getContext();
        QrCodeDynamicModel dymModel2 = config.getDymModel();
        QrShowInfo qrShowInfo2 = config.getQrShowInfo();
        View viewInflate2 = LayoutInflater.from(context2).inflate(R.layout.__res_0x7f0d2537, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate2, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup2 = (ViewGroup) viewInflate2;
        viewGroup2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#EDEFF2"));
        ImageView imageView4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.ll8);
        if (imageView4 != null) {
            imageView4.setImageBitmap((Bitmap) ((LinkedHashMap) dymModel2.LIZ).get(Integer.valueOf(R.id.ll8)));
        }
        ImageView imageView5 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.lk__res_0x7f0a4e97);
        if (imageView5 != null) {
            imageView5.setImageBitmap((Bitmap) ((LinkedHashMap) dymModel2.LIZ).get(Integer.valueOf(R.id.lk__res_0x7f0a4e97)));
            imageView = imageView5;
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._2o8_res_0x7f0aba70)).setText(qrShowInfo2.f);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._2o6_res_0x7f0aba6e)).setText(qrShowInfo2.g);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = ResUtilKt.getString(R.string.__res_0x7f118153);
        }
        SpannableString spannableString2 = new SpannableString((String) callScope.getCallResult().value);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString2, new ForegroundColorSpan(ResUtilKt.getColor(R.color.__res_0x7f0601ae)), 3, 5, 17);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString2, new StyleSpan(1), 3, 5, 17);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._2_b_res_0x7f0abdef)).setText(spannableString2);
        int screenWidth = UIUtils.getScreenWidth(context2);
        int screenHeight = UIUtils.getScreenHeight(context2);
        float f = screenWidth;
        float fDip2Px = f - (UIUtils.dip2Px(context2, 55.0f) * 2);
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = (int) fDip2Px;
            }
            ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = (int) ((fDip2Px / f) * screenHeight);
            }
        }
        viewGroup2.measure(View.MeasureSpec.makeMeasureSpec(ScreenUtils.getScreenWidth(context2), 1073741824), View.MeasureSpec.makeMeasureSpec(ScreenUtils.getScreenHeight(context2), Integer.MIN_VALUE));
        viewGroup2.layout(0, 0, viewGroup2.getMeasuredWidth(), viewGroup2.getMeasuredHeight());
        return viewGroup2;
    }

    @Override // X.InterfaceC1094520eTn
    public final void LIZJ(boolean z, ShareQrcodeConfig config) {
        DmtStatusView dmtStatusView;
        Intrinsics.checkNotNullParameter(config, "config");
        config.getQrShowInfo().setQrDataLoadFinish(z);
        ViewGroup viewGroupLIZ = config.getDymModel().LIZ();
        if (viewGroupLIZ != null && (dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ, R.id.uje)) != null) {
            dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext()));
            dmtStatusView.setVisibility(8);
        }
    }
}
