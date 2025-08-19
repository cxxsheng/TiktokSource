package com.ss.android.ugc.aweme.refactor.douyin.share.improve;

import X.C1070150dqU;
import X.C1093370eRw;
import X.C1093950eSs;
import X.C1254790ieI;
import X.C1273204rn;
import X.C1846510y2g;
import X.C1846530y2i;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C2256591DDy;
import X.InterfaceC1089280eLL;
import X.InterfaceC2256481DDn;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.common.keyboard.MeasureLinearLayout;
import com.ss.android.ugc.aweme.feed.service.INearbyService;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.service.IExternalShareService;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ImChannel;
import com.ss.android.ugc.aweme.refactor.main.share.improve.DynamicShareDialog;
import com.ss.android.ugc.aweme.share.ShareDependServiceImpl;
import com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage;
import com.ss.android.ugc.aweme.sharefeed.impl.ShareFeedImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePanelConfig;
import com.ss.android.ugc.aweme.sharer.ui.SkeletonShareDialog;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class CommonShareDialog extends SkeletonShareDialog implements InterfaceC2256481DDn {
    public final Activity activity;
    public ViewGroup bottomOfTitleContainer;
    public View bottomOfTitleView;
    public ImSharePanelController controller;
    public ImChannel imChannel;
    public InterfaceC1089280eLL realImChannel;

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    public final InterfaceC1089280eLL getRealImChannel() {
        return this.realImChannel;
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return C1273204rn.LIZ();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        ImSharePanelController imSharePanelController = this.controller;
        if (imSharePanelController != null && imSharePanelController.onBackPressed()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SkeletonShareDialog, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getShareService().LJIL(this, "a1128.b90453", 3, getConfig().getSharePackage(), "CommonShareDialog");
        super.dismiss();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_refactor_douyin_share_improve_CommonShareDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getShareService().LJIL(this, "a1128.b90453", 2, getConfig().getSharePackage(), "CommonShareDialog");
    }

    private final void setupBottomOfTitleView() {
        this.bottomOfTitleView = C1070150dqU.LIZ(getConfig().getBottomOfTitleViewTag(), getConfig().getSharePackage(), this.activity, this, false);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.x4u);
        this.bottomOfTitleContainer = viewGroup;
        if (viewGroup != null && this.bottomOfTitleView != null) {
            Intrinsics.checkNotNull(viewGroup);
            viewGroup.addView(this.bottomOfTitleView);
        }
    }

    private final void updateSharePanelWithUIChangeWithoutShare() {
        View viewFindViewById = findViewById(R.id.x0__res_0x7f0a9cc5);
        View viewFindViewById2 = findViewById(R.id.x47);
        ImageView imageView = (ImageView) findViewById(R.id.c19);
        View viewFindViewById3 = findViewById(R.id.x5d);
        if (viewFindViewById2 != null && viewFindViewById2.getVisibility() == 8) {
            if (viewFindViewById3 != null) {
                viewFindViewById3.setVisibility(8);
            }
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
            }
        } else {
            if (viewFindViewById3 != null) {
                viewFindViewById3.setVisibility(0);
            }
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
        }
        if (imageView != null) {
            imageView.setImageResource(R.drawable.__res_0x7f0826ad);
        }
    }

    public void initializeImShare() {
        IExternalShareService shareService;
        String str;
        Window window;
        C1846510y2g c1846510y2gLLIIIILZ = null;
        this.controller = new ImSharePanelController(provideSharePanel(), null);
        C1846530y2i c1846530y2iProvideSharePayload = provideSharePayload();
        if (c1846530y2iProvideSharePayload.LIZ() && (window = getWindow()) != null) {
            window.setSoftInputMode(48);
        }
        INearbyService iNearbyServiceLIZIZ = NearbyServiceImpl.LIZIZ();
        SharePackage sharePackage = c1846530y2iProvideSharePayload.LIZIZ;
        if (sharePackage instanceof AwemeSharePackage) {
            if (iNearbyServiceLIZIZ.LLLLLILLIL().LIZ(((AwemeSharePackage) sharePackage).a)) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            sharePackage.setLocal(str);
            sharePackage.setDistanceKm(iNearbyServiceLIZIZ.LLLLLILLIL().LIZLLL(((AwemeSharePackage) sharePackage).a, TokenCert.Companion.with("bpea-nearby_common_share_dialog_init_im_share_get_mob_distance_from_cache")));
        }
        IIMService iIMServiceLJIILLIIL = ShareDependServiceImpl.LJJLIIIJ().LJIILLIIL();
        if (iIMServiceLJIILLIIL != null && (shareService = iIMServiceLJIILLIIL.getShareService()) != null) {
            ImSharePanelController imSharePanelController = this.controller;
            Intrinsics.checkNotNull(imSharePanelController);
            c1846510y2gLLIIIILZ = shareService.LLIIIILZ(c1846530y2iProvideSharePayload, imSharePanelController, false);
        }
        this.realImChannel = c1846510y2gLLIIIILZ;
    }

    public C1093950eSs provideSharePanel() {
        Activity activity = this.activity;
        View viewFindViewById = findViewById(R.id.x47);
        Intrinsics.checkNotNull(viewFindViewById);
        View viewFindViewById2 = findViewById(R.id.x4s);
        Intrinsics.checkNotNull(viewFindViewById2);
        View viewFindViewById3 = findViewById(R.id.x4z);
        Intrinsics.checkNotNull(viewFindViewById3);
        return new C1093950eSs(activity, this, (ViewGroup) viewFindViewById, (ViewGroup) viewFindViewById2, viewFindViewById3, getConfig().getSharePackage(), getConfig().getImHooker(), getConfig().getListener(), null);
    }

    public C1846530y2i provideSharePayload() {
        Activity activity = this.activity;
        View viewFindViewById = findViewById(R.id.x5f);
        Intrinsics.checkNotNull(viewFindViewById);
        View viewFindViewById2 = findViewById(R.id.x4t);
        Intrinsics.checkNotNull(viewFindViewById2);
        View viewFindViewById3 = findViewById(R.id.x40);
        Intrinsics.checkNotNull(viewFindViewById3);
        SharePackage sharePackage = getConfig().getSharePackage();
        View viewFindViewById4 = findViewById(R.id.x4__res_0x7f0a9d66);
        Intrinsics.checkNotNull(viewFindViewById4);
        return new C1846530y2i(activity, sharePackage, (ViewGroup) viewFindViewById, (ViewGroup) viewFindViewById2, (FrameLayout) viewFindViewById3, this instanceof DynamicShareDialog, (MeasureLinearLayout) viewFindViewById4, getConfig().getExtra(), 0, getConfig().getTipsParams(), this.bottomOfTitleView, null, getConfig().getSchemeType(), 2304);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void updateSharingPanelWithUIChange() {
        /*
            r10 = this;
            r0 = 2131402093(0x7f0a9d6d, float:1.8425086E38)
            android.view.View r9 = r10.findViewById(r0)
            r0 = 2131402091(0x7f0a9d6b, float:1.8425082E38)
            android.view.View r5 = r10.findViewById(r0)
            r0 = 2131401925(0x7f0a9cc5, float:1.8424746E38)
            android.view.View r1 = r10.findViewById(r0)
            r0 = 2131401924(0x7f0a9cc4, float:1.8424744E38)
            android.view.View r8 = r10.findViewById(r0)
            android.widget.TextView r8 = (android.widget.TextView) r8
            r0 = 2131367928(0x7f0a17f8, float:1.8355792E38)
            android.view.View r7 = r10.findViewById(r0)
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            r0 = 2131362697(0x7f0a0389, float:1.8345182E38)
            android.view.View r6 = r10.findViewById(r0)
            r0 = 2131367929(0x7f0a17f9, float:1.8355794E38)
            android.view.View r2 = r10.findViewById(r0)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            r0 = 2131402081(0x7f0a9d61, float:1.8425062E38)
            android.view.View r0 = r10.findViewById(r0)
            r4 = 8
            r3 = 0
            if (r1 == 0) goto Lb3
            if (r0 == 0) goto Lb0
            int r0 = r0.getVisibility()
            if (r0 != r4) goto Lb0
            if (r9 == 0) goto Lb0
            int r0 = r9.getVisibility()
            if (r0 != r4) goto Lb0
            r0 = 0
        L54:
            r1.setVisibility(r0)
            int r0 = r1.getVisibility()
            if (r0 != 0) goto Lb3
            r0 = 1
        L5e:
            r1 = 2131240621(0x7f0826ad, float:1.8097582E38)
            if (r0 == 0) goto L6f
            if (r8 == 0) goto L6a
            java.lang.String r0 = "更多"
            r8.setText(r0)
        L6a:
            if (r7 == 0) goto L6f
            r7.setImageResource(r1)
        L6f:
            if (r2 == 0) goto L74
            r2.setImageResource(r1)
        L74:
            if (r6 == 0) goto Lae
            android.view.ViewGroup$LayoutParams r2 = r6.getLayoutParams()
        L7a:
            java.lang.String r0 = "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            android.widget.FrameLayout$LayoutParams r2 = (android.widget.FrameLayout.LayoutParams) r2
            r0 = 4611686018427387904(0x4000000000000000, double:2.0)
            int r0 = com.ss.android.ugc.aweme.base.utils.UnitUtils.dp2px(r0)
            r2.topMargin = r0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r6, r2)
            if (r9 == 0) goto La1
            int r0 = r9.getVisibility()
            if (r0 != r4) goto La1
            if (r5 == 0) goto L99
            r5.setVisibility(r3)
        L99:
            android.view.ViewGroup r0 = r10.bottomOfTitleContainer
            if (r0 == 0) goto La0
            r0.setVisibility(r3)
        La0:
            return
        La1:
            if (r5 == 0) goto La6
            r5.setVisibility(r4)
        La6:
            android.view.ViewGroup r0 = r10.bottomOfTitleContainer
            if (r0 == 0) goto La0
            r0.setVisibility(r4)
            return
        Lae:
            r2 = 0
            goto L7a
        Lb0:
            r0 = 8
            goto L54
        Lb3:
            r0 = 0
            goto L5e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.refactor.douyin.share.improve.CommonShareDialog.updateSharingPanelWithUIChange():void");
    }

    public final void setRealImChannel(InterfaceC1089280eLL interfaceC1089280eLL) {
        this.realImChannel = interfaceC1089280eLL;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_refactor_douyin_share_improve_CommonShareDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(SkeletonShareDialog skeletonShareDialog) {
        super.show();
        DialogLancet.injectIfEnable(skeletonShareDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_refactor_douyin_share_improve_CommonShareDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(SkeletonShareDialog skeletonShareDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_refactor_douyin_share_improve_CommonShareDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(skeletonShareDialog);
        C1254790ieI.LIZ(skeletonShareDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_refactor_douyin_share_improve_CommonShareDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(SkeletonShareDialog skeletonShareDialog) {
        Intrinsics.checkNotNull(skeletonShareDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(skeletonShareDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(skeletonShareDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_refactor_douyin_share_improve_CommonShareDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(skeletonShareDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_refactor_douyin_share_improve_CommonShareDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(SkeletonShareDialog skeletonShareDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_refactor_douyin_share_improve_CommonShareDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(skeletonShareDialog);
        } else {
            ModalEventMonitor.record(3, skeletonShareDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_refactor_douyin_share_improve_CommonShareDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(skeletonShareDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_refactor_douyin_share_improve_CommonShareDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(SkeletonShareDialog skeletonShareDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_refactor_douyin_share_improve_CommonShareDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(skeletonShareDialog);
        if (skeletonShareDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((skeletonShareDialog instanceof BottomSheetDialog) || (skeletonShareDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (skeletonShareDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(skeletonShareDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(skeletonShareDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_refactor_douyin_share_improve_CommonShareDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(SkeletonShareDialog skeletonShareDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_refactor_douyin_share_improve_CommonShareDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(skeletonShareDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((skeletonShareDialog instanceof Dialog) && skeletonShareDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(skeletonShareDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (skeletonShareDialog instanceof Dialog) && skeletonShareDialog != null) {
                c2252541CzJ.LJIIIIZZ(skeletonShareDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (skeletonShareDialog instanceof Dialog) && skeletonShareDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(skeletonShareDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (skeletonShareDialog instanceof Dialog) && skeletonShareDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(skeletonShareDialog));
        }
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SkeletonShareDialog, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        IIMService iIMServiceLJIILLIIL;
        super.onCreate(bundle);
        setupBottomOfTitleView();
        ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getShareService().LJIL(this, "a1128.b90453", 1, getConfig().getSharePackage(), "CommonShareDialog");
        if (getConfig().getSupportIm() && (iIMServiceLJIILLIIL = ShareDependServiceImpl.LJJLIIIJ().LJIILLIIL()) != null && !iIMServiceLJIILLIIL.isImReduction()) {
            initializeImShare();
            View viewFindViewById = findViewById(R.id.x1a);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
            ImChannel imChannel = this.imChannel;
            if (imChannel != null) {
                imChannel.e = this.realImChannel;
            }
            updateSharingPanelWithUIChange();
        } else {
            ImChannel imChannel2 = this.imChannel;
            if (imChannel2 != null) {
                imChannel2.i = false;
            }
            View viewFindViewById2 = findViewById(R.id.x1a);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(8);
            }
            updateSharePanelWithUIChangeWithoutShare();
        }
        C1093370eRw.LIZ(getConfig());
        String string = getConfig().getSharePackage().getExtras().getString("panel_name");
        if (string == null) {
            string = "";
        }
        ShareFeedImpl.LJJI().LJ(getConfig().getSchemeType(), string, getConfig().getChannels(), getConfig().getActions());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommonShareDialog(Activity activity, SharePanelConfig config) {
        this(activity, config, R.style.__res_0x7f120718);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d9  */
    /* JADX WARN: Type inference failed for: r0v14, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CommonShareDialog(android.app.Activity r10, com.ss.android.ugc.aweme.sharer.ui.SharePanelConfig r11, int r12) {
        /*
            r9 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "config"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            com.ss.android.ugc.aweme.pad_api.common.custom_view.IPadCustomViewService r0 = com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl.LIZIZ()
            r4 = 1
            int r0 = r0.LJIIIIZZ(r12, r4)
            r9.<init>(r10, r0, r11)
            r9.activity = r10
            java.util.List r0 = r11.getChannels()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r2 = r0.iterator()
        L25:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L37
            java.lang.Object r1 = r2.next()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ImChannel
            if (r0 == 0) goto L25
            r5.add(r1)
            goto L25
        L37:
            int r0 = r5.size()
            r8 = 0
            if (r0 != r4) goto L8e
            r0 = 1
        L3f:
            r3 = 0
            if (r0 == 0) goto L4f
            java.lang.Object r1 = r5.get(r8)
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ImChannel"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ImChannel r1 = (com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ImChannel) r1
            r9.imChannel = r1
        L4f:
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(r8)
            com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService r0 = r0.getExperimentService()
            boolean r0 = r0.LJZ()
            if (r0 == 0) goto L90
            boolean r0 = r11.getSupportIm()
            if (r0 == 0) goto L90
            r7 = 1
            java.util.List r0 = r11.getChannels()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r5 = r0.iterator()
        L71:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L93
            java.lang.Object r2 = r5.next()
            r0 = r2
            X.0eTI r0 = (X.InterfaceC1094210eTI) r0
            java.lang.String r1 = r0.key()
            java.lang.String r0 = "JsbShareImChannel"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L71
            r6.add(r2)
            goto L71
        L8e:
            r0 = 0
            goto L3f
        L90:
            r7 = 0
        L91:
            r2 = r3
            goto L9d
        L93:
            int r0 = r6.size()
            if (r0 != r4) goto L91
            java.lang.Object r2 = r6.get(r8)
        L9d:
            com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ImChannel r0 = r9.imChannel
            if (r0 == 0) goto Lbf
            com.ss.android.ugc.aweme.share.ShareDependService r0 = com.ss.android.ugc.aweme.share.ShareDependServiceImpl.LJJLIIIJ()
            com.ss.android.ugc.aweme.im.service.IIMService r0 = r0.LJIILLIIL()
            if (r0 == 0) goto Le5
            boolean r0 = r0.isImReduction()
            if (r0 != r4) goto Le5
        Lb1:
            java.util.List r1 = r11.getChannels()
            com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ImChannel r0 = r9.imChannel
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r1.remove(r0)
            r9.imChannel = r3
        Lbf:
            if (r2 == 0) goto Lc8
            java.util.List r0 = r11.getChannels()
            r0.remove(r2)
        Lc8:
            com.ss.aweme.paas.CallScope r2 = new com.ss.aweme.paas.CallScope
            r2.<init>()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            boolean r0 = r2.getHasMatched()
            if (r0 != 0) goto Le1
            com.ss.aweme.paas.CallResult r1 = r2.getCallResult()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r1.value = r0
        Le1:
            r2.getCallResult()
            return
        Le5:
            if (r7 == 0) goto Lbf
            goto Lb1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.refactor.douyin.share.improve.CommonShareDialog.<init>(android.app.Activity, com.ss.android.ugc.aweme.sharer.ui.SharePanelConfig, int):void");
    }
}
