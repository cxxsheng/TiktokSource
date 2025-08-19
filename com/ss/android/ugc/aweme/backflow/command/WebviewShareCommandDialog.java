package com.ss.android.ugc.aweme.backflow.command;

import X.C0XNL;
import X.C1350530l8i;
import X.C20716515vE;
import X.C3059010k;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.facebook.drawee.drawable.ScalingUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.backflow.views.ReportTextView;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes22.dex */
public class WebviewShareCommandDialog extends WebviewBaseShareCommandDialog {
    public TextView authorTV;
    public ImageView closeIV;
    public View.OnClickListener closeListener;
    public String command;
    public LinearLayout contentLayout;
    public RemoteImageView coverIV;
    public TextView ifOpen;
    public RelativeLayout llNoImageLayout;
    public TextView openBtn;
    public ReportTextView reportTextView;
    public TextView sharerTV;
    public String tag;
    public DmtTextView txtNo;
    public DmtTextView txtYes;

    private void mobTC21(String str) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_backflow_command_WebviewShareCommandDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C20716515vE.LIZJ = false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void initNoImageUI() {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r5.coverIV
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            r0 = -2
            r1.width = r0
            r1.height = r0
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r5.coverIV
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r1)
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r1 = r5.coverIV
            android.widget.ImageView$ScaleType r0 = android.widget.ImageView.ScaleType.FIT_XY
            r1.setScaleType(r0)
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r1 = r5.coverIV
            r0 = 2131253628(0x7f08597c, float:1.8123964E38)
            r1.setImageResource(r0)
            android.widget.RelativeLayout r0 = r5.llNoImageLayout
            r4 = 0
            r0.setVisibility(r4)
            android.widget.TextView r0 = r5.openBtn
            r1 = 8
            r0.setVisibility(r1)
            android.widget.ImageView r0 = r5.closeIV
            r0.setVisibility(r1)
            com.ss.android.ugc.aweme.share.command.Schema r0 = r5.mSchema
            java.lang.String r0 = r0.getShareUserName()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L42
            android.widget.LinearLayout r0 = r5.contentLayout
            r0.setPadding(r4, r4, r4, r4)
        L42:
            java.lang.String r2 = r5.type
            r2.getClass()
            int r0 = r2.hashCode()
            r1 = 1
            switch(r0) {
                case 110986: goto L57;
                case 3321850: goto L61;
                case 110541305: goto L6b;
                default: goto L4f;
            }
        L4f:
            java.lang.String r1 = ""
        L51:
            android.widget.TextView r0 = r5.ifOpen
            r0.setText(r1)
            return
        L57:
            java.lang.String r0 = "pic"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L4f
            r0 = 0
            goto L74
        L61:
            java.lang.String r0 = "link"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L4f
            r0 = 1
            goto L74
        L6b:
            java.lang.String r0 = "token"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L4f
            r0 = 2
        L74:
            r3 = 2131853692(0x7f11817c, float:1.9341038E38)
            switch(r0) {
                case 0: goto L7b;
                case 1: goto L88;
                case 2: goto L95;
                default: goto L7a;
            }
        L7a:
            goto L4f
        L7b:
            android.content.Context r2 = r5.mContext
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r0 = "二维码"
            r1[r4] = r0
            java.lang.String r1 = r2.getString(r3, r1)
            goto L51
        L88:
            android.content.Context r2 = r5.mContext
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r0 = "链接"
            r1[r4] = r0
            java.lang.String r1 = r2.getString(r3, r1)
            goto L51
        L95:
            android.content.Context r2 = r5.mContext
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r0 = "口令"
            r1[r4] = r0
            java.lang.String r1 = r2.getString(r3, r1)
            goto L51
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.backflow.command.WebviewShareCommandDialog.initNoImageUI():void");
    }

    private void initUI() {
        if (this.mSchema == null) {
            return;
        }
        if (TextUtils.isEmpty(this.mCoverUrl)) {
            initNoImageUI();
        } else {
            this.coverIV.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
            FrescoHelper.bindImage(this.coverIV, this.mCoverUrl);
        }
        if (TextUtils.isEmpty(this.mDes)) {
            this.authorTV.setVisibility(8);
        } else {
            this.authorTV.setText(this.mDes);
        }
        if (!TextUtils.isEmpty(this.mSchema.getShareUserName())) {
            this.sharerTV.setText(String.format(getContext().getString(R.string.__res_0x7f11819b), this.mSchema.getShareUserName()));
        } else {
            this.sharerTV.setVisibility(8);
        }
        if (!TextUtils.isEmpty(this.mSchema.getButtonText())) {
            this.openBtn.setText(this.mSchema.getButtonText());
        }
        if (C3059010k.LIZ()) {
            this.reportTextView.setVisibility(0);
            this.reportTextView.LJIL(this, this.type, this.tag, this.command);
        } else {
            this.reportTextView.setVisibility(8);
        }
    }

    public void setOnCloseListener(View.OnClickListener onClickListener) {
        this.closeListener = onClickListener;
    }

    public void com_ss_android_ugc_aweme_backflow_command_WebviewShareCommandDialog__onClick$___twin___(View view) {
        Schema schema;
        if (!view.equals(this.coverIV) && !view.equals(this.openBtn) && !view.equals(this.txtYes)) {
            if (!view.equals(this.closeIV) && !view.equals(this.txtNo)) {
                if (view.equals(this.sharerTV) && (schema = this.mSchema) != null) {
                    C1350530l8i.LIZ.LIZ(schema, "from_user", "webview", this.type, "open");
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), "//user/profile");
                    smartRouteBuildRoute.withParam("enter_from", "");
                    smartRouteBuildRoute.withParam("uid", this.mSchema.getShareUserId());
                    smartRouteBuildRoute.withParam("sec_user_id", this.mSchema.getSecUid());
                    smartRouteBuildRoute.open();
                    dismiss();
                    return;
                }
                return;
            }
            C1350530l8i.LIZ.LIZ(this.mSchema, "cross", "webview", this.type, "close");
            View.OnClickListener onClickListener = this.closeListener;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            mobTC21("cross");
            dismiss();
            return;
        }
        try {
            Schema schema2 = this.mSchema;
            if (schema2 != null) {
                C1350530l8i.LIZ.LIZ(schema2, "go", "webview", this.type, "open");
                mobTC21("open");
                goToSchema();
            }
            dismiss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.web67", "com_ss_android_ugc_aweme_backflow_command_WebviewShareCommandDialog__onClick$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.ss.android.ugc.aweme.backflow.command.WebviewBaseShareCommandDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d0bbe);
        this.contentLayout = (LinearLayout) findViewById(R.id.content_layout);
        this.coverIV = (RemoteImageView) findViewById(R.id.fca);
        this.authorTV = (TextView) findViewById(R.id.a_i_res_0x7f0a0cca);
        this.openBtn = (TextView) findViewById(R.id.sj3);
        this.sharerTV = (TextView) findViewById(R.id.x6__res_0x7f0a9db8);
        this.closeIV = (ImageView) findViewById(R.id.cjk);
        this.llNoImageLayout = (RelativeLayout) findViewById(R.id.pm__res_0x7f0a6826);
        this.reportTextView = (ReportTextView) findViewById(R.id.v3a);
        this.txtNo = (DmtTextView) findViewById(R.id.txt_no);
        this.txtYes = (DmtTextView) findViewById(R.id.txt_yes);
        this.ifOpen = (TextView) findViewById(R.id._2ga_res_0x7f0ab907);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.openBtn, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.coverIV, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.closeIV, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.sharerTV, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.txtNo, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.txtYes, this);
        initUI();
        C20716515vE.LIZJ = true;
    }

    public static void com_ss_android_ugc_aweme_backflow_command_WebviewShareCommandDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(WebviewShareCommandDialog webviewShareCommandDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_backflow_command_WebviewShareCommandDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(webviewShareCommandDialog, view);
        } else {
            OperateMonitor.onClick(view, webviewShareCommandDialog.getClass().getName());
            com_ss_android_ugc_aweme_backflow_command_WebviewShareCommandDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(webviewShareCommandDialog, view);
        }
    }

    public static void com_ss_android_ugc_aweme_backflow_command_WebviewShareCommandDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(WebviewShareCommandDialog webviewShareCommandDialog, View view) {
        String simpleName;
        webviewShareCommandDialog.com_ss_android_ugc_aweme_backflow_command_WebviewShareCommandDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(webviewShareCommandDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.web67", "com_ss_android_ugc_aweme_backflow_command_WebviewShareCommandDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public WebviewShareCommandDialog(Context context, String str, String str2, String str3) {
        super(context, str);
        this.tag = str2;
        this.command = str3;
    }
}
