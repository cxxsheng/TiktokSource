package com.ss.android.ugc.aweme.share.dialog;

import X.C1254790ieI;
import X.C1261570ipE;
import X.C1280360jJX;
import X.C1865307Ce;
import X.C2027907qE;
import X.C20696315ry;
import X.C20696415rz;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import X.InterfaceC1093660eSP;
import X.InterfaceC1094210eTI;
import X.InterfaceC1147480frD;
import X.InterfaceC20695215rn;
import X.InterfaceC20696515s0;
import X.InterfaceC20696715s2;
import X.InterfaceC20696815s3;
import X.InterfaceC20701615sp;
import Y.ACListenerS261S0200000_42;
import Y.ACListenerS264S0000000_42;
import Y.ACListenerS54S0200000_42;
import Y.ACListenerS79S0100000_42;
import Y.ADListenerS722S0100000_42;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.common.collect.ImmutableList;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener;
import com.ss.android.ugc.aweme.pad_impl.business.ug.PadBusinessUGServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import com.ss.android.ugc.aweme.share.utils.ShareAppJumpUtils;
import com.ss.android.ugc.aweme.share.utils.ShareHelper;
import com.ss.android.ugc.aweme.share.utils.ShareManager;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ext.QzoneChannel;
import com.ss.android.ugc.aweme.sharer.ext.SaveLocalChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public abstract class BaseQRCodeShareDialog extends Dialog implements InterfaceC20701615sp {
    public InterfaceC1093660eSP channelShareListener;
    public CloseableReference<CloseableImage> closeableImageRef;
    public boolean isQRLoadFinish;
    public InterfaceC20696515s0 listener;
    public InterfaceC20695215rn mChannelFilter;
    public View mCloseImage;
    public Activity mContext;
    public DmtStatusView mDmtStatusView;
    public String mLastSavedFilePath;
    public OnMicroShareEventListener mListener;
    public InterfaceC20696715s2 mQRChannelShareListener;
    public InterfaceC20696815s3 mQRCodeGenerateListener;
    public ImageView mQrImage;
    public RelativeLayout mRoot;
    public HorizontalScrollView mShareContainer;
    public ViewGroup mShareContent;
    public View mShareListLayout;
    public TextView mShareToBtn;
    public View shareButtonContainer;
    public View shareTopLine;
    public InterfaceC1094210eTI singleShareChannel;

    public static /* synthetic */ void lambda$initBaseUI$4(View view) {
    }

    public static /* synthetic */ void lambda$initBaseUI$5(View view) {
    }

    public abstract void bindView();

    public abstract void clickShare(View view, InterfaceC1094210eTI interfaceC1094210eTI);

    public void com_ss_android_ugc_aweme_share_dialog_BaseQRCodeShareDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_share_dialog_BaseQRCodeShareDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_share_dialog_BaseQRCodeShareDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_share_dialog_BaseQRCodeShareDialog__onStop$___twin___() {
        super.onStop();
    }

    public abstract void getQRCode();

    public abstract int getResId();

    public abstract String getShareChannel();

    public abstract int getShareType();

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_share_dialog_BaseQRCodeShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    public abstract void initUI();

    public void onSetContentView() {
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_share_dialog_BaseQRCodeShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_share_dialog_BaseQRCodeShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public abstract boolean showSingleShare();

    public boolean canSave() {
        return this.isQRLoadFinish;
    }

    public boolean isQRLoadFinish() {
        return this.isQRLoadFinish;
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_share_dialog_BaseQRCodeShareDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        showLoading();
    }

    public void showLoading() {
        DmtStatusView dmtStatusView = this.mDmtStatusView;
        if (dmtStatusView != null) {
            dmtStatusView.showLoading();
        }
    }

    public void hideLoading() {
        DmtStatusView dmtStatusView = this.mDmtStatusView;
        if (dmtStatusView != null) {
            dmtStatusView.setVisibility(8);
        }
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        super.onBackPressed();
        InterfaceC20696715s2 interfaceC20696715s2 = this.mQRChannelShareListener;
        if (interfaceC20696715s2 != null) {
            interfaceC20696715s2.onCancel();
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        InterfaceC20696715s2 interfaceC20696715s2 = this.mQRChannelShareListener;
        if (interfaceC20696715s2 != null) {
            interfaceC20696715s2.onDismiss();
        }
        super.dismiss();
        this.listener = null;
        hideLoading();
    }

    private void setShareBtnText() {
        if (getShareType() == 7) {
            this.mShareToBtn.setText(this.mContext.getString(R.string.__res_0x7f117734));
        } else {
            this.mShareToBtn.setText(this.mContext.getString(R.string.__res_0x7f1181c7, this.singleShareChannel.label()));
        }
    }

    public List<InterfaceC1094210eTI> shareChannels() {
        ImmutableList immutableListOf = ImmutableList.of((SaveLocalChannel) new QQChannel(), (SaveLocalChannel) new QzoneChannel(), (SaveLocalChannel) new WechatChannel(), (SaveLocalChannel) new WechatMomentChannel(), new SaveLocalChannel());
        ArrayList arrayList = new ArrayList();
        Iterator it = immutableListOf.iterator();
        while (it.hasNext()) {
            InterfaceC1094210eTI interfaceC1094210eTI = (InterfaceC1094210eTI) it.next();
            if (interfaceC1094210eTI.isInstalled(this.mContext)) {
                arrayList.add(interfaceC1094210eTI);
            }
        }
        return arrayList;
    }

    public void doAnimate() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.mShareContent, 0);
        if (isShowing() && !showSingleShare()) {
            int measuredHeight = (this.mShareContent.getMeasuredHeight() - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight()) / 2;
            int iDip2Px = (int) UIUtils.dip2Px(this.mContext, 182.0f);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.animate().translationY((measuredHeight - ((int) UIUtils.dip2Px(this.mContext, 12.0f))) - iDip2Px).setDuration(200L).start();
            this.mShareListLayout.animate().translationY(0.0f).setDuration(200L).start();
        }
    }

    private void initBaseUI() {
        this.mCloseImage = findViewById(R.id.cjk);
        this.mShareContainer = (HorizontalScrollView) findViewById(R.id.share_container);
        this.mShareToBtn = (TextView) findViewById(R.id.x6d);
        this.mShareListLayout = findViewById(R.id.x4a);
        this.mRoot = (RelativeLayout) findViewById(R.id.x5w);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mCloseImage, new ACListenerS79S0100000_42(this, 64));
        this.shareTopLine = findViewById(R.id.x3__res_0x7f0a9d3e);
        this.shareButtonContainer = findViewById(R.id.x56);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.x1__res_0x7f0a9ceb);
        this.mShareContent = viewGroup;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0), new ACListenerS264S0000000_42(0));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mShareListLayout, new ACListenerS264S0000000_42(1));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.b5b), new ACListenerS79S0100000_42(this, 65));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mRoot, new ACListenerS79S0100000_42(this, 66));
        this.mDmtStatusView = (DmtStatusView) findViewById(R.id.uje);
        if (showSingleShare()) {
            this.mShareListLayout.setVisibility(8);
            this.shareButtonContainer.setVisibility(0);
            this.shareTopLine.setVisibility(0);
            findViewById(R.id.oc0).setBackgroundResource(R.color.SDQuaternary);
            CrashlyticsWrapper.log(4, "BaseQRCodeShareDialog", "show singleShare qrcode dialog.");
        } else {
            this.shareButtonContainer.setVisibility(8);
            this.shareTopLine.setVisibility(8);
            this.mShareToBtn.setVisibility(8);
            this.mCloseImage.setVisibility(8);
            CrashlyticsWrapper.log(4, "BaseQRCodeShareDialog", "show channel Share qrcode dialog.");
        }
        DmtStatusView dmtStatusView = this.mDmtStatusView;
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(getContext()));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001b A[PHI: r3
      0x001b: PHI (r3v3 char) = (r3v0 char), (r3v0 char), (r3v1 char), (r3v0 char), (r3v0 char), (r3v0 char), (r3v0 char), (r3v0 char) binds: [B:5:0x0018, B:36:0x00b9, B:37:0x00bb, B:32:0x00a6, B:28:0x0095, B:24:0x0084, B:20:0x0073, B:16:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void bindBaseView() {
        /*
            r5 = this;
            java.lang.String r0 = r5.getShareChannel()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r1 = 0
            if (r0 != 0) goto Lbe
            java.lang.String r4 = r5.getShareChannel()
            r4.getClass()
            int r0 = r4.hashCode()
            r2 = 2
            r3 = -1
            switch(r0) {
                case -1134307907: goto L5c;
                case -929929834: goto L6d;
                case -791575966: goto L7e;
                case 3616: goto L8f;
                case 108102557: goto La0;
                case 113011944: goto Lb3;
                default: goto L1b;
            }
        L1b:
            r4 = 0
            switch(r3) {
                case 0: goto L65;
                case 1: goto L76;
                case 2: goto L87;
                case 3: goto L98;
                case 4: goto Laa;
                case 5: goto L52;
                default: goto L1f;
            }
        L1f:
            r5.singleShareChannel = r4
        L21:
            X.0eTI r0 = r5.singleShareChannel
            if (r0 == 0) goto L34
            r5.setShareBtnText()
            android.widget.TextView r3 = r5.mShareToBtn
            Y.ACListenerS79S0100000_42 r2 = new Y.ACListenerS79S0100000_42
            r0 = 67
            r2.<init>(r5, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r3, r2)
        L34:
            android.view.ViewGroup r0 = r5.mShareContent
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r0, r1)
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r1 = (android.widget.FrameLayout.LayoutParams) r1
            r0 = 17
            r1.gravity = r0
            android.view.View r2 = r5.mShareListLayout
            android.app.Activity r1 = r5.mContext
            r0 = 1127743488(0x43380000, float:184.0)
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
            r2.setTranslationY(r0)
            return
        L52:
            com.ss.android.ugc.aweme.sharer.ext.WeiboChannel r3 = new com.ss.android.ugc.aweme.sharer.ext.WeiboChannel
            android.app.Activity r0 = r5.mContext
            r3.<init>(r0, r4, r2, r4)
            r5.singleShareChannel = r3
            goto L21
        L5c:
            java.lang.String r0 = "toutiao"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L65
            goto L1b
        L65:
            com.ss.android.ugc.aweme.sharer.ext.ToutiaoChannel r0 = new com.ss.android.ugc.aweme.sharer.ext.ToutiaoChannel
            r0.<init>()
            r5.singleShareChannel = r0
            goto L21
        L6d:
            java.lang.String r0 = "weixin_moments"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L76
            goto L1b
        L76:
            com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel r0 = new com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel
            r0.<init>()
            r5.singleShareChannel = r0
            goto L21
        L7e:
            java.lang.String r0 = "weixin"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L87
            goto L1b
        L87:
            com.ss.android.ugc.aweme.sharer.ext.WechatChannel r0 = new com.ss.android.ugc.aweme.sharer.ext.WechatChannel
            r0.<init>()
            r5.singleShareChannel = r0
            goto L21
        L8f:
            java.lang.String r0 = "qq"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L98
            goto L1b
        L98:
            com.ss.android.ugc.aweme.sharer.ext.QQChannel r0 = new com.ss.android.ugc.aweme.sharer.ext.QQChannel
            r0.<init>()
            r5.singleShareChannel = r0
            goto L21
        La0:
            java.lang.String r0 = "qzone"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto Laa
            goto L1b
        Laa:
            com.ss.android.ugc.aweme.sharer.ext.QzoneChannel r0 = new com.ss.android.ugc.aweme.sharer.ext.QzoneChannel
            r0.<init>()
            r5.singleShareChannel = r0
            goto L21
        Lb3:
            java.lang.String r0 = "weibo"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L1b
            r3 = 5
            goto L1b
        Lbe:
            android.widget.HorizontalScrollView r0 = r5.mShareContainer
            int r0 = r0.getChildCount()
            if (r0 != 0) goto L34
            android.widget.HorizontalScrollView r0 = r5.mShareContainer
            r5.initShareContainerView(r0)
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog.bindBaseView():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initBaseUI$7(View view) {
        dismiss();
    }

    public void setChannelFilter(InterfaceC20695215rn interfaceC20695215rn) {
        this.mChannelFilter = interfaceC20695215rn;
    }

    public BaseQRCodeShareDialog setChannelShareListener(InterfaceC1093660eSP interfaceC1093660eSP) {
        this.channelShareListener = interfaceC1093660eSP;
        return this;
    }

    public void setQRCodeGenerateListener(InterfaceC20696815s3 interfaceC20696815s3) {
        this.mQRCodeGenerateListener = interfaceC20696815s3;
    }

    public BaseQRCodeShareDialog(Context context) {
        this(context, R.style.__res_0x7f120ae7);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_share_dialog_BaseQRCodeShareDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(DialogInterface dialogInterface) {
        CloseableReference<CloseableImage> closeableReference = this.closeableImageRef;
        if (closeableReference != null) {
            CloseableReference.closeSafely(closeableReference);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_share_dialog_BaseQRCodeShareDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_share_dialog_BaseQRCodeShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(BaseQRCodeShareDialog baseQRCodeShareDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(baseQRCodeShareDialog, false);
        }
        baseQRCodeShareDialog.com_ss_android_ugc_aweme_share_dialog_BaseQRCodeShareDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_share_dialog_BaseQRCodeShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(BaseQRCodeShareDialog baseQRCodeShareDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(baseQRCodeShareDialog, true);
        }
        baseQRCodeShareDialog.com_ss_android_ugc_aweme_share_dialog_BaseQRCodeShareDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_share_dialog_BaseQRCodeShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(BaseQRCodeShareDialog baseQRCodeShareDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(baseQRCodeShareDialog, false);
        }
        baseQRCodeShareDialog.com_ss_android_ugc_aweme_share_dialog_BaseQRCodeShareDialog__onStop$___twin___();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initBaseUI$3(View view) {
        InterfaceC20696715s2 interfaceC20696715s2 = this.mQRChannelShareListener;
        if (interfaceC20696715s2 != null) {
            interfaceC20696715s2.onCancel();
        }
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initBaseUI$6(View view) {
        InterfaceC20696715s2 interfaceC20696715s2 = this.mQRChannelShareListener;
        if (interfaceC20696715s2 != null) {
            interfaceC20696715s2.onCancel();
        }
        dismiss();
    }

    public void getQRCodeFailed(Exception exc) {
        InterfaceC20696815s3 interfaceC20696815s3 = this.mQRCodeGenerateListener;
        if (interfaceC20696815s3 != null) {
            interfaceC20696815s3.onResult(false);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_share_dialog_BaseQRCodeShareDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_share_dialog_BaseQRCodeShareDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_share_dialog_BaseQRCodeShareDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_share_dialog_BaseQRCodeShareDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_share_dialog_BaseQRCodeShareDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$bindBaseView$1(View view) {
        if (canSave()) {
            clickShare(view, this.singleShareChannel);
        } else {
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f1172f8, 1).show();
        }
    }

    public void onQRImageLoadSuccess(Bitmap bitmap) {
        TextView textView;
        if (showSingleShare() && this.singleShareChannel != null && (textView = this.mShareToBtn) != null && TextUtils.isEmpty(textView.getText())) {
            setShareBtnText();
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_share_dialog_BaseQRCodeShareDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_share_dialog_BaseQRCodeShareDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
        if (dialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((dialog instanceof BottomSheetDialog) || (dialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (dialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        DialogLancet.addEyeProtectionMaskView(dialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(dialog);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.15rz] */
    public void onGetQRCodeInfoSuccess(QRCodeInfo qRCodeInfo) {
        this.listener = new C20696315ry(this, qRCodeInfo);
        CrashlyticsWrapper.log(4, "BaseQRCodeShareDialog", "get qrCode info success, start download qrcode image.");
        UrlModel urlModelLJJLJ = qRCodeInfo.LJJLJ();
        final InterfaceC20696515s0 interfaceC20696515s0 = this.listener;
        downLoadImage(urlModelLJJLJ, new BaseDataSubscriber<CloseableReference<CloseableImage>>(interfaceC20696515s0) { // from class: X.15rz
            public final WeakReference<InterfaceC20696515s0> LIZ;

            {
                this.LIZ = new WeakReference<>(interfaceC20696515s0);
            }

            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                InterfaceC20696515s0 interfaceC20696515s02;
                WeakReference<InterfaceC20696515s0> weakReference = this.LIZ;
                if (weakReference != null && (interfaceC20696515s02 = weakReference.get()) != null) {
                    interfaceC20696515s02.LIZ();
                }
            }

            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onNewResultImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                WeakReference<InterfaceC20696515s0> weakReference;
                InterfaceC20696515s0 interfaceC20696515s02;
                if (dataSource.isFinished() && (weakReference = this.LIZ) != null && (interfaceC20696515s02 = weakReference.get()) != null) {
                    interfaceC20696515s02.LIZIZ(dataSource);
                }
            }
        });
        this.mQrImage.setDrawingCacheEnabled(true);
    }

    public final String saveToGallery(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(UGFileUtilsKt.getExternalStorageDirectory("/Camera", true));
        sb.append("/");
        sb.append(new File(str).getName());
        String strRelease = StringBuilderCache.release(sb);
        if (UGFileUtilsKt.copyFile(str, strRelease, UGPermissionsCert.LIZ.getProviderQrcodeCert())) {
            return strRelease;
        }
        return "";
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_share_dialog_BaseQRCodeShareDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_share_dialog_BaseQRCodeShareDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((dialog instanceof Dialog) && dialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(dialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (dialog instanceof Dialog) && dialog != null) {
                c2252541CzJ.LJIIIIZZ(dialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (dialog instanceof Dialog) && dialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(dialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (dialog instanceof Dialog) && dialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(dialog));
        }
    }

    public void initShareContainerView(ViewGroup viewGroup) {
        InterfaceC20695215rn interfaceC20695215rn;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        for (InterfaceC1094210eTI interfaceC1094210eTI : shareChannels()) {
            if (interfaceC1094210eTI.isInstalled(this.mContext) && ((interfaceC20695215rn = this.mChannelFilter) == null || interfaceC20695215rn.LIZ(interfaceC1094210eTI))) {
                linearLayout.addView(ShareHelper.LIZ(this.mContext, interfaceC1094210eTI, new ACListenerS54S0200000_42(this, interfaceC1094210eTI, 45)));
            }
        }
        viewGroup.addView(linearLayout);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(getResId());
        int screenHeight = UIUtils.getScreenHeight(getContext());
        int statusBarHeight = UIUtils.getStatusBarHeight(this.mContext);
        int iLIZJ = PadBusinessUGServiceImpl.LIZLLL().LIZJ(screenHeight - statusBarHeight, statusBarHeight, getContext());
        if (iLIZJ <= 0) {
            iLIZJ = -1;
        }
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, iLIZJ);
            window.setGravity(80);
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.gravity = 80;
            window.setAttributes(attributes);
            setCanceledOnTouchOutside(true);
        }
        CrashlyticsWrapper.log(4, "BaseQRCodeShareDialog", "enter qrcode share dialog, start load layout.");
        initBaseUI();
        initUI();
        bindBaseView();
        getQRCode();
        bindView();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new ADListenerS722S0100000_42(this, 17));
    }

    public final void gotoOtherApp(String str, String str2) {
        gotoOtherApp(str, str2, null);
    }

    public BaseQRCodeShareDialog(Context context, int i) {
        super(context, i);
        this.mContext = C1280360jJX.LIZIZ(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initShareContainerView$2(InterfaceC1094210eTI interfaceC1094210eTI, View view) {
        if (canSave()) {
            clickShare(view, interfaceC1094210eTI);
        } else {
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f1172f8, 1).show();
        }
    }

    public static void downLoadImage(UrlModel urlModel, C20696415rz c20696415rz) {
        String next;
        if (urlModel == null) {
            return;
        }
        Iterator<String> it = urlModel.getUrlList().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (!StringUtils.isEmpty(next)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(next));
        imageRequestBuilderNewBuilderWithSource.setProgressiveRenderingEnabled(true);
        DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = Fresco.getImagePipeline().fetchDecodedImage(imageRequestBuilderNewBuilderWithSource.build(), null);
        if (c20696415rz != null) {
            dataSourceFetchDecodedImage.subscribe(c20696415rz, CallerThreadExecutor.getInstance());
        }
    }

    public final void shareImage(InterfaceC1094210eTI interfaceC1094210eTI, String str) {
        int i;
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(this.mContext) == null) {
            i = 0;
        } else {
            i = 1;
        }
        TerminalMonitor.monitorStatusRate("image_share_sdcard_visibility", i, null);
        if (interfaceC1094210eTI.isInstalled(getContext())) {
            if (getShareType() == 7) {
                saveToChannel(str, interfaceC1094210eTI.key(), interfaceC1094210eTI.label(), this.mListener);
            }
        } else {
            CrashlyticsWrapper.log(4, "BaseQRCodeShareDialog", "share to channel failed, because channel not installed.");
            DmtToast.makeNeutralToast(this.mContext, interfaceC1094210eTI.LJIIIZ(getContext()), 0).show();
        }
    }

    public final String saveImageToFile(String str, Bitmap bitmap) {
        if (str == null) {
            str = "";
        }
        try {
            int iLastIndexOf = str.lastIndexOf(95);
            StringBuilder sb = StringBuilderCache.get();
            int i = iLastIndexOf + 1;
            sb.append(str.substring(0, i));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str.substring(i));
            sb2.append(System.currentTimeMillis());
            sb.append(DigestUtils.md5Hex(StringBuilderCache.release(sb2)));
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(UGFileUtilsKt.getStorageDir("/share", true));
            sb3.append("/");
            sb3.append(strRelease);
            sb3.append(".png");
            String strRelease2 = StringBuilderCache.release(sb3);
            UGFileUtilsKt.saveBitmap(bitmap, strRelease2, UGPermissionsCert.LIZ.getProviderQrcodeCert());
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("save image to file success, file path: ");
            sb4.append(strRelease2);
            CrashlyticsWrapper.log(4, "BaseQRCodeShareDialog", StringBuilderCache.release(sb4));
            return strRelease2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.di.bas166", "saimtfi", "java/lang/Exception", ProfileManager.VERSION);
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f1172f9, 1).show();
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("save image to file error, exception: ");
            sb5.append(e);
            CrashlyticsWrapper.log(6, "BaseQRCodeShareDialog", StringBuilderCache.release(sb5));
            return null;
        }
    }

    public final void saveToChannel(String str, String str2, String str3) {
        saveToChannel(str, str2, str3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$gotoOtherApp$8(OnMicroShareEventListener onMicroShareEventListener, DialogInterface dialogInterface, int i) {
        dismiss();
        if (onMicroShareEventListener != null) {
            onMicroShareEventListener.onCancel(null);
        }
    }

    public final void gotoOtherApp(final String str, String str2, final OnMicroShareEventListener onMicroShareEventListener) {
        dismiss();
        if (str.equals("save_local")) {
            DmtToast.makeNeutralToast(this.mContext, R.string.__res_0x7f1105cd, 0).show();
        } else {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow(new AlertDialog.Builder(this.mContext, R.style.Theme_AppCompat_Light_Dialog_Alert).setTitle(R.string.__res_0x7f1105cd).setNegativeButton(R.string.__res_0x7f110cca, new ACListenerS261S0200000_42(onMicroShareEventListener, this, 5)).setPositiveButton(this.mContext.getString(R.string.__res_0x7f118018, str2), new DialogInterface.OnClickListener() { // from class: X.15s1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    this.a.lambda$gotoOtherApp$9(str, onMicroShareEventListener, dialogInterface, i);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$gotoOtherApp$9(String str, OnMicroShareEventListener onMicroShareEventListener, DialogInterface dialogInterface, int i) {
        InterfaceC1147480frD shareItem = ShareManager.inst().getShareItem(str);
        Activity activity = this.mContext;
        TokenCert cert = TokenCert.Companion.with("bpea-ug_appjump_out_app_share_image");
        Intrinsics.checkNotNullParameter(cert, "cert");
        ShareAppJumpUtils.LIZ(shareItem, activity, cert, true);
        if (onMicroShareEventListener != null) {
            onMicroShareEventListener.onSuccess(null);
        }
    }

    public final void saveToChannel(String str, String str2, String str3, OnMicroShareEventListener onMicroShareEventListener) {
        if (!TextUtils.isEmpty(saveToGallery(str))) {
            CrashlyticsWrapper.log(4, "BaseQRCodeShareDialog", "copy file to /Camera success, go to other app.");
            gotoOtherApp(str2, str3, onMicroShareEventListener);
        } else {
            dismiss();
            CrashlyticsWrapper.log(4, "BaseQRCodeShareDialog", "copy file to /Camera failed.");
            C2027907qE.LIZ(this.mContext, false);
        }
    }
}
