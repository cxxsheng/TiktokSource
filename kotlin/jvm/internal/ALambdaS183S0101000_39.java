package kotlin.jvm.internal;

import X.AnonymousClass1258;
import X.C1921480zzb;
import X.C19643711ma;
import X.C19820912a4;
import X.C826900WPd;
import X.InterfaceC1370205Ht;
import X.InterfaceC197421125w;
import Y.ACListenerS67S0101000_39;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseReason;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseStatus;
import com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener;
import com.bytedance.android.gamecp.business.comment.adapter.GamePromoteCommentDetailBarViewHolder;
import com.bytedance.android.gamecp.business.gamedetail.page.root.GameDetailPreRequestUtil;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.introducecard.IGamePromoteCard;
import com.bytedance.android.gamecp.hybrid_impl.jsb.RegisterGamePromoteDownloadResultModel;
import com.bytedance.android.gamecp.live_impl.card.GamePromoteCardWidget;
import com.bytedance.android.livesdkapi.minigame.IPushStream;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameDialogHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameNetworkListenerHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGamePlayEventHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.CommercializeHelper;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.gamecp.cloudgame_impl.view.CloudGameAccountUpgradeDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.minigame.merge.bdp.service.live.LiveStreamProxyImpl;
import com.tt.miniapphost.AppBrandLogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes35.dex */
public class ALambdaS183S0101000_39 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS183S0101000_39(int i, CloudGameNetworkListenerHelper cloudGameNetworkListenerHelper, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = cloudGameNetworkListenerHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS183S0101000_39(IGameDownloadListener iGameDownloadListener, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = iGameDownloadListener;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS183S0101000_39(Runnable runnable, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = runnable;
        this.i1 = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS183S0101000_39 aLambdaS183S0101000_39) {
        ((GamePromoteCommentDetailBarViewHolder) aLambdaS183S0101000_39.l0).d.setProgress(aLambdaS183S0101000_39.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS183S0101000_39 aLambdaS183S0101000_39) {
        ((IGameDownloadListener) aLambdaS183S0101000_39.l0).LJIJJ(aLambdaS183S0101000_39.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS183S0101000_39 aLambdaS183S0101000_39) {
        ((IGameDownloadListener) aLambdaS183S0101000_39.l0).LJIJJ(aLambdaS183S0101000_39.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS183S0101000_39 aLambdaS183S0101000_39) {
        boolean z = GameDetailPreRequestUtil.LIZ;
        GameDetailPreRequestUtil.LJIILLIIL(aLambdaS183S0101000_39.i1 - 1, (Runnable) aLambdaS183S0101000_39.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS183S0101000_39 aLambdaS183S0101000_39) {
        ((CommercializeHelper) aLambdaS183S0101000_39.l0).LJIIJ(aLambdaS183S0101000_39.i1 - 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS183S0101000_39 aLambdaS183S0101000_39) {
        IGamePromoteCard iGamePromoteCardLJI = ((GamePromoteCardWidget) aLambdaS183S0101000_39.l0).LJI();
        if (iGamePromoteCardLJI != null) {
            iGamePromoteCardLJI.shouldCloseExplainCard(aLambdaS183S0101000_39.i1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS183S0101000_39 aLambdaS183S0101000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((C19820912a4) aLambdaS183S0101000_39.l0).LIZIZ);
        sb.append(" can't show because CustomPopViewTask keeps ON_SHOWED for more than ");
        sb.append(aLambdaS183S0101000_39.i1);
        sb.append(" seconds, show check dialog.");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS183S0101000_39 aLambdaS183S0101000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CustomPopViewTask ");
        sb.append(((C19820912a4) aLambdaS183S0101000_39.l0).LIZIZ);
        sb.append(" keeps ON_SHOWED for more than ");
        sb.append(aLambdaS183S0101000_39.i1);
        sb.append(" seconds, show check dialog.");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS183S0101000_39 aLambdaS183S0101000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call hideSeiMessage:, proxy=");
        sb.append(((LiveStreamProxyImpl) aLambdaS183S0101000_39.l0).LIZ);
        AppBrandLogger.i("GLive.host.stream", StringBuilderCache.release(sb));
        IPushStream iPushStream = ((LiveStreamProxyImpl) aLambdaS183S0101000_39.l0).LIZ;
        if (iPushStream != null) {
            iPushStream.hideSeiMessage(LiveStreamProxyImpl.LIZ(aLambdaS183S0101000_39.i1));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.11me] */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS183S0101000_39 aLambdaS183S0101000_39) {
        C19643711ma c19643711ma = (C19643711ma) aLambdaS183S0101000_39.l0;
        RegisterGamePromoteDownloadResultModel registerGamePromoteDownloadResultModel = new RegisterGamePromoteDownloadResultModel();
        int i = aLambdaS183S0101000_39.i1;
        registerGamePromoteDownloadResultModel.LIZ(RegisterGamePromoteDownloadResultModel.Code.Success);
        ?? r1 = new Object() { // from class: X.11me

            @SerializedName("token")
            public Number LIZ;

            public final void LIZ(Number number) {
                this.LIZ = number;
            }
        };
        r1.LIZ(Integer.valueOf(i));
        registerGamePromoteDownloadResultModel.LIZIZ(r1);
        c19643711ma.finishWithResult(registerGamePromoteDownloadResultModel);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS183S0101000_39 aLambdaS183S0101000_39) {
        Context context;
        AnonymousClass1258 anonymousClass1258 = (AnonymousClass1258) aLambdaS183S0101000_39.l0;
        CloudGameDialogHelper cloudGameDialogHelper = anonymousClass1258.LJ;
        InterfaceC197421125w interfaceC197421125w = anonymousClass1258.LIZ;
        if (interfaceC197421125w != null) {
            context = interfaceC197421125w.context();
        } else {
            context = null;
        }
        cloudGameDialogHelper.LJIIZILJ(aLambdaS183S0101000_39.i1, context, null, new ALambdaS870S0100000_39((AnonymousClass1258) aLambdaS183S0101000_39.l0, 236));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS183S0101000_39 aLambdaS183S0101000_39) {
        Context context;
        final CloudGameDialogHelper cloudGameDialogHelper = ((CloudGamePlayEventHelper) aLambdaS183S0101000_39.l0).a.LJ;
        final int i = aLambdaS183S0101000_39.i1;
        InterfaceC197421125w interfaceC197421125w = cloudGameDialogHelper.a.LIZ;
        if (interfaceC197421125w != null && (context = interfaceC197421125w.context()) != null) {
            CloudGameAccountUpgradeDialog cloudGameAccountUpgradeDialog = new CloudGameAccountUpgradeDialog(context, new InterfaceC1370205Ht() { // from class: X.1265
                @Override // X.InterfaceC1370205Ht
                public final void LIZ() {
                    CloudGameCloseReason.Companion companion = CloudGameCloseReason.Companion;
                    CloudGameCloseStatus cloudGameCloseStatus = CloudGameCloseStatus.FAIL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("init fail(errorCode: ");
                    sb.append(i);
                    sb.append(')');
                    CloudGameCloseReason cloudGameCloseReasonFromFail = companion.fromFail("account_upgrade_exit", cloudGameCloseStatus, StringBuilderCache.release(sb), true);
                    InterfaceC197421125w interfaceC197421125w2 = cloudGameDialogHelper.a.LIZ;
                    if (interfaceC197421125w2 != null) {
                        interfaceC197421125w2.LJJIIZ(cloudGameCloseReasonFromFail);
                    }
                }

                @Override // X.InterfaceC1370205Ht
                public final void LIZIZ() {
                    CloudGameStartParam cloudGameStartParamLJIJJ;
                    InterfaceC197421125w interfaceC197421125w2;
                    InterfaceC197421125w interfaceC197421125w3 = cloudGameDialogHelper.a.LIZ;
                    if (interfaceC197421125w3 != null && (cloudGameStartParamLJIJJ = interfaceC197421125w3.LJIJJ()) != null && (interfaceC197421125w2 = cloudGameDialogHelper.a.LIZ) != null) {
                        C12AB c12ab = new C12AB();
                        c12ab.LIZ = true;
                        interfaceC197421125w2.LJIIIIZZ(cloudGameStartParamLJIJJ, "account_upgrade", c12ab);
                    }
                }
            });
            cloudGameDialogHelper.LJIIL(cloudGameAccountUpgradeDialog);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(cloudGameAccountUpgradeDialog);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS183S0101000_39 aLambdaS183S0101000_39) {
        Context context;
        if (aLambdaS183S0101000_39.i1 < C1921480zzb.LIZ.getValue().LIZ()) {
            CloudGameDialogHelper cloudGameDialogHelper = ((CloudGameNetworkListenerHelper) aLambdaS183S0101000_39.l0).a.LJ;
            int i = aLambdaS183S0101000_39.i1;
            InterfaceC197421125w interfaceC197421125w = cloudGameDialogHelper.a.LIZ;
            if (interfaceC197421125w != null && (context = interfaceC197421125w.context()) != null) {
                Dialog dialogLJIIJJI = HostProxy.getHostService().getHostBusiness().LJIIJJI(context, C826900WPd.LJIIJ(R.string.__res_0x7f1134d6), C826900WPd.LJIIJ(R.string.__res_0x7f1134d5), C826900WPd.LJIIJ(R.string.__res_0x7f1134d3), new DialogInterface.OnClickListener() { // from class: X.1237
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i2) {
                        dialogInterface.dismiss();
                    }
                }, C826900WPd.LJIIJ(R.string.__res_0x7f1134d4), new ACListenerS67S0101000_39(i, cloudGameDialogHelper, 1));
                cloudGameDialogHelper.LJIIL(dialogLJIIJJI);
                if (dialogLJIIJJI != null) {
                    dialogLJIIJJI.setCancelable(true);
                    dialogLJIIJJI.setCanceledOnTouchOutside(false);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialogLJIIJJI);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS183S0101000_39(C19820912a4 c19820912a4, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = c19820912a4;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS183S0101000_39(AnonymousClass1258 anonymousClass1258, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = anonymousClass1258;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS183S0101000_39(LiveStreamProxyImpl liveStreamProxyImpl, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = liveStreamProxyImpl;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS183S0101000_39(C19643711ma c19643711ma, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = c19643711ma;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS183S0101000_39(CloudGamePlayEventHelper cloudGamePlayEventHelper, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = cloudGamePlayEventHelper;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS183S0101000_39(GamePromoteCardWidget gamePromoteCardWidget, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = gamePromoteCardWidget;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS183S0101000_39(GamePromoteCommentDetailBarViewHolder gamePromoteCommentDetailBarViewHolder, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = gamePromoteCommentDetailBarViewHolder;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS183S0101000_39(CommercializeHelper commercializeHelper, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = commercializeHelper;
        this.i1 = i;
    }
}
