package com.ss.android.ugc.aweme.fund.transfer.panel;

import X.C06TU;
import X.C1298250jmO;
import X.C1AXP;
import X.C23435090c;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS21S0300000_20;
import Y.ACListenerS42S0300000_46;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToastV2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.fund.redpacket.settings.IMRedPacketCommonConfig;
import com.ss.android.ugc.aweme.fund.transfer.TransferReceiveActivity;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferDetailResponse;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferReceiveParams;
import com.ss.android.ugc.aweme.fund.transfer.viewmodel.TransferReceiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.qrcode.view.LoadingDialog;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS242S1100000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes42.dex */
public final class TransferReceiveNotifyPanel extends BaseTransferReceivePanel {
    public final TransferReceiveActivity LJJIIJ;
    public final ViewGroup LJJIIJZLJL;
    public final AvatarImageView LJJIIZ;
    public final DuxTextView LJJIIZI;
    public final DuxTextView LJJIJ;
    public final LinearLayout LJJIJIIJI;
    public final DuxButton LJJIJIIJIL;
    public final DuxButton LJJIJIL;
    public final LoadingDialog LJJIJL;
    public final String LJJIJLIJ;
    public final String LJJIL;
    public final Lazy LJJIZ;
    public final Function1<View, Unit> LJJJ;

    @Override // com.ss.android.ugc.aweme.fund.transfer.panel.BaseTransferReceivePanel
    public final int LJII() {
        return R.layout.__res_0x7f0d1b67;
    }

    @Override // com.ss.android.ugc.aweme.fund.transfer.panel.BaseTransferReceivePanel
    public final void LIZIZ() {
        super.LIZIZ();
        LoadingDialog loadingDialog = this.LJJIJL;
        if (loadingDialog != null) {
            loadingDialog.dismiss();
        }
    }

    public final void LJIILLIIL(String str) {
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(this.LJJIIJ);
            duxAlertDialogBuilder.title(str);
            duxAlertDialogBuilder.positiveButton(C23435090c.LIZJ(R.string.__res_0x7f114284), new ALambdaS242S1100000_46(this, str, 0));
            duxAlertDialogBuilder.show();
            TransferReceiveParams transferReceiveParams = LJIIL().a;
            Intrinsics.checkNotNull(transferReceiveParams);
            C1AXP.LJI("wallet_im_transfer_send_remind_pop_show", transferReceiveParams, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(MiPushMessage.KEY_CONTENT, str)));
            return;
        }
        C1298250jmO.LIZ(this.LJJIIJ, C23435090c.LIZJ(R.string.__res_0x7f11480f));
    }

    @Override // com.ss.android.ugc.aweme.fund.transfer.panel.BaseTransferReceivePanel
    public final void LJIILIIL(TransferReceiveParams params) throws Resources.NotFoundException {
        String userAvatar;
        Long lValueOf;
        boolean z;
        String strLIZJ;
        int transferStatus;
        Intrinsics.checkNotNullParameter(params, "params");
        super.LJIILIIL(params);
        AvatarImageView avatarImageView = this.LJJIIZ;
        TransferDetailResponse transferDetailResponse = this.LJJIFFI;
        if (transferDetailResponse != null) {
            userAvatar = transferDetailResponse.getUserAvatar();
        } else {
            userAvatar = null;
        }
        ImFrescoHelper.LIZIZ(avatarImageView, userAvatar, "TransferOpenPanel");
        AvatarImageView avatarIv = this.LJJIIZ;
        Intrinsics.checkNotNullExpressionValue(avatarIv, "avatarIv");
        Function1<String, Function1<View, Unit>> function1 = this.LJJIII;
        TransferDetailResponse transferDetailResponse2 = this.LJJIFFI;
        if (transferDetailResponse2 != null) {
            lValueOf = Long.valueOf(transferDetailResponse2.getCreateUid());
        } else {
            lValueOf = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(avatarIv, new ACListenerS16S0200000_2(avatarIv, function1.invoke(String.valueOf(lValueOf)), 590));
        Object[] objArr = new Object[1];
        String strLJIIJ = LJIIJ(null);
        if (strLJIIJ.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            strLJIIJ = C23435090c.LIZ(R.string.__res_0x7f1147d3);
        }
        objArr[0] = strLJIIJ;
        LIZ(LJIIIIZZ(), C23435090c.LIZLLL(R.string.__res_0x7f114c3b, objArr), C23435090c.LIZJ(R.string.__res_0x7f114c14));
        DuxTextView duxTextView = this.LJJIJ;
        TransferDetailResponse transferDetailResponse3 = this.LJJIFFI;
        if (transferDetailResponse3 == null || (strLIZJ = transferDetailResponse3.getRefundDesc()) == null || strLIZJ.length() == 0) {
            strLIZJ = C23435090c.LIZJ(R.string.__res_0x7f114c19);
        }
        duxTextView.setText(strLIZJ);
        LJI().setBackgroundResource(R.drawable.__res_0x7f08288d);
        IMRedPacketCommonConfig.LIZ.getClass();
        if (IMRedPacketCommonConfig.LIZ().getShowTransferRemind()) {
            DuxTextView remindReceiveTv = this.LJJIIZI;
            Intrinsics.checkNotNullExpressionValue(remindReceiveTv, "remindReceiveTv");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remindReceiveTv, new ACListenerS16S0200000_2(remindReceiveTv, this.LJJJ, 591));
            this.LJJIIZI.setVisibility(0);
        } else {
            this.LJJIIZI.setVisibility(8);
        }
        LJI().setVisibility(0);
        this.LJJIIZ.setVisibility(8);
        this.LJJIJ.setVisibility(0);
        TransferReceiveViewModel transferReceiveViewModelLJIIL = LJIIL();
        ((LiveData) transferReceiveViewModelLJIIL.n.getValue()).observe(this.LJJIIJ, new C06TU(new ALambdaS930S0100000_46(this, 460)));
        ((LiveData) transferReceiveViewModelLJIIL.f10313m.getValue()).observe(this.LJJIIJ, new C06TU(new ALambdaS930S0100000_46(this, 461)));
        ((LiveData) transferReceiveViewModelLJIIL.l.getValue()).observe(this.LJJIIJ, new C06TU(new ALambdaS904S0100000_20(this, 223)));
        if (Intrinsics.areEqual(params.getEntrance(), "wallet")) {
            Object[] objArr2 = new Object[1];
            String strLJIIJ2 = LJIIJ(null);
            if (strLJIIJ2.length() == 0) {
                strLJIIJ2 = C23435090c.LIZ(R.string.__res_0x7f1147d3);
            }
            objArr2[0] = strLJIIJ2;
            LIZ(LJIIIIZZ(), C23435090c.LIZLLL(R.string.__res_0x7f114c3c, objArr2), C23435090c.LIZJ(R.string.__res_0x7f114c14));
            this.LJJIJIIJI.setVisibility(0);
            DuxButton duxButton = this.LJJIJIL;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS21S0300000_20(duxButton, this, params, 23));
            DuxButton duxButton2 = this.LJJIJIIJIL;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton2, new ACListenerS42S0300000_46(duxButton2, this, params, 4));
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, this.LIZ, C23435090c.LIZJ(R.string.__res_0x7f114c39), null, null, 0, false, null, false, 252, null);
        } else {
            this.LJJIJIIJI.setVisibility(8);
        }
        TransferDetailResponse detailResponse = params.getDetailResponse();
        if (detailResponse != null) {
            transferStatus = detailResponse.getTransferStatus();
        } else {
            transferStatus = -1;
        }
        C1AXP.LJIIIIZZ(transferStatus, params);
    }

    public final void LJIILL(String str, String str2) {
        TransferReceiveParams transferReceiveParams = LJIIL().a;
        Intrinsics.checkNotNull(transferReceiveParams);
        Pair[] pairArr = new Pair[2];
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to(MiPushMessage.KEY_CONTENT, str);
        pairArr[1] = TuplesKt.to("button_name", str2);
        C1AXP.LJI("wallet_im_transfer_send_remind_pop_click", transferReceiveParams, MapsKt__MapsKt.mapOf(pairArr));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransferReceiveNotifyPanel(TransferReceiveActivity activity, ViewGroup rootView) {
        super(activity, rootView);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LJJIIJ = activity;
        this.LJJIIJZLJL = rootView;
        this.LJJIIZ = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.iv_avatar);
        this.LJJIIZI = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._25p_res_0x7f0abd0a);
        this.LJJIJ = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._25c_res_0x7f0abcfd);
        this.LJJIJIIJI = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.cp3);
        this.LJJIJIIJIL = (DuxButton) LIZLLL(R.id.cpq);
        this.LJJIJIL = (DuxButton) LIZLLL(R.id.cpu);
        this.LJJIJL = new LoadingDialog(activity);
        this.LJJIJLIJ = C23435090c.LIZJ(R.string.__res_0x7f114c21);
        this.LJJIL = C23435090c.LIZJ(R.string.__res_0x7f1147fe);
        this.LJJIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 722));
        this.LJJJ = new ALambdaS930S0100000_46(this, 462);
    }
}
