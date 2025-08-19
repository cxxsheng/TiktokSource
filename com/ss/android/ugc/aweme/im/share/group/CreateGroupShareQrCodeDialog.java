package com.ss.android.ugc.aweme.im.share.group;

import X.AbstractC20650215kX;
import X.AbstractC20650415kZ;
import X.C0FQE;
import X.C0IF6;
import X.C0IF9;
import X.C1280360jJX;
import X.C1754270vdu;
import X.C1838840xqJ;
import X.C1839070xqg;
import X.C1841940xvJ;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C1900440zRf;
import X.C20651215kh;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS50S0100000_13;
import Y.ACListenerS54S0200000_42;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.picker.ActionChain;
import com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog;
import com.ss.android.ugc.aweme.im.service.model.ChatEnterParams;
import com.ss.android.ugc.aweme.im.share.group.CreateGroupShareQrCodeDialog;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.share.DecorateQrChannel;
import com.ss.android.ugc.aweme.share.ShareQrCodeManager;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.AFLambdaS491S0000000_36;
import kotlin.jvm.internal.ALambdaS118S0400000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes38.dex */
public final class CreateGroupShareQrCodeDialog extends BaseBottomShareDialog {
    public static final C1839070xqg Companion = new Object() { // from class: X.0xqg
    };
    public final ShareQrcodeConfig config;
    public final Function0<Unit> dismissSelf;
    public View failLayout;
    public boolean isFailed;
    public final AbstractC20650215kX loadListener;
    public final Lazy localQrChannel$delegate;
    public final ShareQrCodeParams params;
    public final C0IF6 screenshotObserver;
    public final SharePackage sharePackage;
    public final Lazy wechatChannel$delegate;

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public int getContentResId() {
        return R.layout.__res_0x7f0d1779;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final void startShare() {
        ShareQrCodeManager.LIZIZ(this.config, this.loadListener);
    }

    public final DecorateQrChannel getLocalQrChannel() {
        return (DecorateQrChannel) this.localQrChannel$delegate.getValue();
    }

    public final DecorateQrChannel getWechatChannel() {
        return (DecorateQrChannel) this.wechatChannel$delegate.getValue();
    }

    private final void initListener() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.b96), new ACListenerS40S0100000_2(this, 2949));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._1kl_res_0x7f0ab36a), new ACListenerS50S0100000_13(this, 197));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.x0y), new ACListenerS50S0100000_13(this, 198));
        this.screenshotObserver.LIZLLL();
    }

    private final void logQrCodeGenerate() {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", "share_panel");
        c1849320y7D.LJJIFFI("enter_method", "group_invite_panel");
        c1849320y7D.LJJIFFI("token_type", C1838840xqJ.LIZIZ.create().LJIIIIZZ());
        c1849320y7D.LJJIFFI("qr_code_type", "shaped");
        C1866710yZG.LJFF("qr_code_generate", c1849320y7D.builder());
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        ChatEnterParams chatEnterParams;
        super.dismiss();
        this.screenshotObserver.LJ();
        String identifier = this.sharePackage.getIdentifier();
        Serializable serializable = this.sharePackage.getExtras().getSerializable("enter_relation_params");
        if (serializable instanceof ChatEnterParams) {
            chatEnterParams = (ChatEnterParams) serializable;
        } else {
            chatEnterParams = null;
        }
        enterChat(identifier, chatEnterParams);
        this.config.getQrShowInfo().setDismiss(true);
    }

    public final void logShareToWechat() {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", this.sharePackage.getIdentifier());
        c1849320y7D.LJJIFFI("enter_from", "share_panel");
        c1849320y7D.LJJIFFI("enter_method", "group_invite_panel");
        C1866710yZG.LJFF("share_to_wechat", c1849320y7D.builder());
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public void initView() {
        super.initView();
        ViewGroup viewGroupLJI = ShareQrCodeManager.LJI(this.config, "default");
        if (viewGroupLJI != null) {
            ((ViewGroup) findViewById(R.id.u___res_0x7f0a8b5f)).addView(viewGroupLJI);
        }
        if (this.config.getQrShowInfo().i != null) {
            IMExtKt.LJIILL(findViewById(R.id.u___res_0x7f0a8b60), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r1.getInt("qrcode_container_margin_top"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        ((DmtStatusView) findViewById(R.id.y0f)).setBuilder(DmtStatusView.Builder.createDefaultBuilder(getContext()));
        ((DmtStatusView) findViewById(R.id.y0f)).showLoading();
    }

    public final void afterLoad(boolean z) {
        if (z && isShowing()) {
            if (this.isFailed) {
                DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                DuxToastV2.makeShowSystemToast$default(duxToastV2, context, C1900440zRf.LJFF(R.string.__res_0x7f11403a), null, null, 0, false, null, false, 252, null);
                return;
            }
            ((DmtStatusView) findViewById(R.id.y0f)).reset(true);
            logQrCodeGenerate();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        BottomSheetBehavior bottomSheetBehaviorFrom;
        super.onCreate(bundle);
        View bottomSheetView = getBottomSheetView();
        if (bottomSheetView != null && (bottomSheetBehaviorFrom = BottomSheetBehavior.from(bottomSheetView)) != null) {
            bottomSheetBehaviorFrom.setState(3);
        }
        initListener();
        startShare();
        Function0<Unit> function0 = this.dismissSelf;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void logQrCodeSave(String str) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", "share_panel");
        c1849320y7D.LJJIFFI("enter_method", "group_invite_panel");
        c1849320y7D.LJJIFFI("platform", "weixin");
        c1849320y7D.LJJIFFI("token_type", C1838840xqJ.LIZIZ.create().LJIIIIZZ());
        c1849320y7D.LJJIFFI("qr_code_type", "shaped");
        c1849320y7D.LJJIFFI("previous_page", C1841940xvJ.LIZIZ(this.sharePackage));
        c1849320y7D.LJJIFFI("save_method", str);
        c1849320y7D.LJJIFFI("share_id", C0FQE.LIZ());
        c1849320y7D.LJIJJLI(System.currentTimeMillis(), "share_time");
        C1866710yZG.LJFF("qr_code_save", c1849320y7D.builder());
    }

    private final void enterChat(String str, ChatEnterParams chatEnterParams) {
        boolean enterChatWithFloatMode;
        ActionChain actionChain = new ActionChain(AFLambdaS491S0000000_36.get$arr$(3));
        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
        Context context = getContext();
        ChatEnterParams chatEnterParams2 = new ChatEnterParams();
        if (chatEnterParams != null) {
            enterChatWithFloatMode = chatEnterParams.getEnterChatWithFloatMode();
        } else {
            enterChatWithFloatMode = false;
        }
        chatEnterParams2.setEnterChatWithFloatMode(enterChatWithFloatMode);
        chatEnterParams2.setAutoFocus(true);
        chatEnterParams2.setWithFastEmoji(true);
        actionChain.LIZ(iChatRoomServiceLIZIZ.LJLI(context, actionChain, chatEnterParams2, null));
        actionChain.LIZIZ(str);
    }

    public final void performChannelAction(DecorateQrChannel decorateQrChannel, Function1<? super DecorateQrChannel, Unit> function1, Function1<? super DecorateQrChannel, Unit> function12) {
        if (!this.config.getQrShowInfo().j) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            DuxToastV2.makeShowSystemToast$default(duxToastV2, context, C1900440zRf.LJFF(R.string.__res_0x7f114287), null, null, 0, false, null, false, 252, null);
            return;
        }
        ShareQrCodeManager.LJFF(new ALambdaS118S0400000_42(decorateQrChannel, (DecorateQrChannel) this, (CreateGroupShareQrCodeDialog) function1, function12, (Function1<? super DecorateQrChannel, Unit>) 3), this.config);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateGroupShareQrCodeDialog(Context context, SharePackage sharePackage, Function0<Unit> function0) {
        super(context, R.style.__res_0x7f1208c9);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        this.sharePackage = sharePackage;
        this.dismissSelf = function0;
        this.screenshotObserver = new C0IF6(new C0IF9() { // from class: X.15kk
            @Override // X.C0IF9
            public final void refresh() {
                if (this.LIZ.config.getQrShowInfo().j) {
                    CreateGroupShareQrCodeDialog createGroupShareQrCodeDialog = this.LIZ;
                    if (!createGroupShareQrCodeDialog.isFailed) {
                        createGroupShareQrCodeDialog.logQrCodeSave("screenshot");
                    }
                }
            }
        });
        this.localQrChannel$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(184));
        this.wechatChannel$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(185));
        ShareQrCodeParams shareQrCodeParams = (ShareQrCodeParams) CreateGroupShareQrCodeParamsKt.LIZ.getValue();
        this.params = shareQrCodeParams;
        QrShowInfo qrShowInfoLJIIL = shareQrCodeParams.LJIIL(C1280360jJX.LIZIZ(context), sharePackage);
        qrShowInfoLJIIL.getClass();
        AbstractC20650415kZ abstractC20650415kZ = new AbstractC20650415kZ() { // from class: X.15ki
            @Override // X.AbstractC20650415kZ
            public final ViewGroup LIZIZ(ShareQrcodeConfig config) {
                Intrinsics.checkNotNullParameter(config, "config");
                CreateGroupShareQrCodeDialog createGroupShareQrCodeDialog = this.LIZ;
                return createGroupShareQrCodeDialog.params.LJIILJJIL(config, createGroupShareQrCodeDialog.sharePackage);
            }

            @Override // X.AbstractC20650415kZ
            public final ViewGroup LIZJ(ShareQrcodeConfig config) {
                Intrinsics.checkNotNullParameter(config, "config");
                CreateGroupShareQrCodeDialog createGroupShareQrCodeDialog = this.LIZ;
                return createGroupShareQrCodeDialog.params.LJIILL(config, createGroupShareQrCodeDialog.sharePackage);
            }

            @Override // X.AbstractC20650415kZ
            public final void LJ(ShareQrcodeConfig config) {
                Intrinsics.checkNotNullParameter(config, "config");
                this.LIZ.isFailed = false;
            }
        };
        int i = sharePackage.getExtras().getInt("bitmap_compress_format", Bitmap.CompressFormat.JPEG.ordinal());
        C20651215kh c20651215kh = new C20651215kh(abstractC20650415kZ);
        c20651215kh.LIZ(C1280360jJX.LIZIZ(context));
        c20651215kh.LIZIZ = 42;
        c20651215kh.LIZJ(qrShowInfoLJIIL);
        c20651215kh.LIZLLL(shareQrCodeParams.LJIIJ(sharePackage));
        c20651215kh.LJI = Integer.valueOf(sharePackage.getExtras().getInt("SHARE_QR_TYPE", 1));
        c20651215kh.LIZIZ(shareQrCodeParams.LJIIIIZZ(sharePackage));
        c20651215kh.LJIIJ = sharePackage.getIdentifier();
        c20651215kh.LJIIJJI = sharePackage.getExtras().getString("enter_from");
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) ArraysKt___ArraysKt.getOrNull(Bitmap.CompressFormat.values(), i);
        if (compressFormat != null || (compressFormat = Bitmap.CompressFormat.JPEG) != null) {
            c20651215kh.LJIIIZ = compressFormat;
        }
        this.config = new ShareQrcodeConfig(c20651215kh);
        this.loadListener = new AbstractC20650215kX() { // from class: X.15Oe
            @Override // X.AbstractC20650215kX
            public final void LIZIZ(int i2, boolean z) {
                this.LIZ.config.getQrShowInfo().setQrDataLoadFinish(z);
                CreateGroupShareQrCodeDialog createGroupShareQrCodeDialog = this.LIZ;
                createGroupShareQrCodeDialog.params.LJIL(createGroupShareQrCodeDialog.config, i2, z, createGroupShareQrCodeDialog.sharePackage);
                this.LIZ.afterLoad(z);
            }

            @Override // X.AbstractC20650215kX
            public final void LIZ(int i2, boolean z) {
                CreateGroupShareQrCodeDialog createGroupShareQrCodeDialog = this.LIZ;
                createGroupShareQrCodeDialog.isFailed = true;
                createGroupShareQrCodeDialog.config.getQrShowInfo().setQrDataLoadFinish(z);
                CreateGroupShareQrCodeDialog createGroupShareQrCodeDialog2 = this.LIZ;
                createGroupShareQrCodeDialog2.params.LJIJJLI(createGroupShareQrCodeDialog2.config, i2, z, createGroupShareQrCodeDialog2.sharePackage);
                CreateGroupShareQrCodeDialog createGroupShareQrCodeDialog3 = this.LIZ;
                if (createGroupShareQrCodeDialog3.failLayout == null) {
                    createGroupShareQrCodeDialog3.failLayout = ((ViewStub) createGroupShareQrCodeDialog3.findViewById(R.id.y_6)).inflate();
                    View viewFindViewById = this.LIZ.findViewById(R.id._1kh_res_0x7f0ab366);
                    if (viewFindViewById != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS54S0200000_42(this.LIZ, this, 32));
                    }
                }
                View view = this.LIZ.failLayout;
                if (view != null) {
                    ViewExtensionsKt.LJIIIIZZ(view);
                }
                this.LIZ.afterLoad(z);
            }
        };
    }
}
