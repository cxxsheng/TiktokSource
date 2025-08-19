package kotlin.jvm.internal;

import X.C1315910kEs;
import X.C1626380sJd;
import X.C1626410sJg;
import X.C1847130y3g;
import X.C2397831In4;
import X.C535900KtF;
import X.C733670SjS;
import X.C858660XfZ;
import X.InterfaceC1315840kEl;
import X.InterfaceC2334821GKv;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.openplatform.impl.miniappaudience.applog.AudienceMiniAppAppLogContextService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.explaincard.AudienceLynxExplainCardContextService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.explaincard.ExplainCardAnimType;
import com.bytedance.android.live.room.api.messagewindow.anim.CardAnimType;
import com.bytedance.android.live.room.api.messagewindow.builder.card.CommonCardBuilder;
import com.bytedance.android.live.room.api.messagewindow.model.CommonCardInitScene;
import com.bytedance.android.livesdk.chatroom.viewmodule.welfare.ToolbarAudienceWelfareBehavior;
import com.bytedance.sdk.account.common.model.SendAuth$Response;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.comment.model.CameraCommentInputStruct;
import com.ss.android.ugc.aweme.compliance.api.config.TokenEnum;
import com.ss.android.ugc.aweme.compliance.api.services.settings.IComplianceSettingsService;
import com.ss.android.ugc.aweme.compliance.common.serviceimpl.ComplianceSettingsServiceImpl;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.ComplianceSetting;
import com.ss.android.ugc.aweme.experiment.ShouldStudioCommentIncludeText;
import com.ss.android.ugc.aweme.familiar.BtnAction;
import com.ss.android.ugc.aweme.familiar.EditNextBtnConfig;
import com.ss.android.ugc.aweme.familiar.EditUiConfig;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.PipeLineBackendPipeLine2;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.PipeLineBackendPipeLine3;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.PipeLineBackendPipeLine4;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.social.edit.EditComposerSilentStickerParser;
import com.ss.android.ugc.aweme.social.modelparser.ModelSilentStickerParser;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes50.dex */
public class ALambdaS525S0200000_53 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS525S0200000_53(Context context, ModelSilentStickerParser modelSilentStickerParser, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l1 = modelSilentStickerParser;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS525S0200000_53(Fragment fragment, Fragment fragment2, Function1<? super CameraCommentInputStruct, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l0 = fragment;
        this.l1 = fragment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS525S0200000_53(CreationData creationData, C2397831In4 c2397831In4, int i) {
        super(1);
        this.$t = i;
        this.l0 = creationData;
        this.l1 = c2397831In4;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS525S0200000_53 aLambdaS525S0200000_53, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ((PipeLineBackendPipeLine4) aLambdaS525S0200000_53.l1).LIZIZ.LIZ(it, (C1847130y3g) aLambdaS525S0200000_53.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS525S0200000_53 aLambdaS525S0200000_53, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ((PipeLineBackendPipeLine4) aLambdaS525S0200000_53.l1).LIZJ.LIZ(it, (C1847130y3g) aLambdaS525S0200000_53.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS525S0200000_53 aLambdaS525S0200000_53, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ((PipeLineBackendPipeLine4) aLambdaS525S0200000_53.l1).LIZLLL.LIZ(it, (C1847130y3g) aLambdaS525S0200000_53.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS525S0200000_53 aLambdaS525S0200000_53, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ((PipeLineBackendPipeLine2) aLambdaS525S0200000_53.l1).LIZIZ.LIZ(it, (C1847130y3g) aLambdaS525S0200000_53.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS525S0200000_53 aLambdaS525S0200000_53, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ((PipeLineBackendPipeLine3) aLambdaS525S0200000_53.l1).LIZIZ.LIZ(it, (C1847130y3g) aLambdaS525S0200000_53.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS525S0200000_53 aLambdaS525S0200000_53, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ((PipeLineBackendPipeLine3) aLambdaS525S0200000_53.l1).LIZJ.LIZ(it, (C1847130y3g) aLambdaS525S0200000_53.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS525S0200000_53 aLambdaS525S0200000_53, Object obj) {
        boolean z;
        CardAnimType it = (CardAnimType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it == CardAnimType.ENTER) {
            AudienceMiniAppAppLogContextService audienceMiniAppAppLogContextService = (AudienceMiniAppAppLogContextService) ((AudienceLynxExplainCardContextService) aLambdaS525S0200000_53.l1).getOpenPlatformContext().LIZIZ(AudienceMiniAppAppLogContextService.class);
            if (((C1626410sJg) aLambdaS525S0200000_53.l0).LIZJ == CommonCardInitScene.ROOM_ENTER) {
                z = true;
            } else {
                z = false;
            }
            audienceMiniAppAppLogContextService.reportMpLivePopupCardShowAnimStart(z, true, ExplainCardAnimType.SELF_CARD);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS525S0200000_53 aLambdaS525S0200000_53, Object obj) {
        boolean z;
        CardAnimType it = (CardAnimType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it == CardAnimType.ENTER) {
            AudienceMiniAppAppLogContextService audienceMiniAppAppLogContextService = (AudienceMiniAppAppLogContextService) ((AudienceLynxExplainCardContextService) aLambdaS525S0200000_53.l1).getOpenPlatformContext().LIZIZ(AudienceMiniAppAppLogContextService.class);
            if (((C1626410sJg) aLambdaS525S0200000_53.l0).LIZJ == CommonCardInitScene.ROOM_ENTER) {
                z = true;
            } else {
                z = false;
            }
            audienceMiniAppAppLogContextService.reportMpLivePopupCardShowAnimEnd(z, true, ExplainCardAnimType.SELF_CARD);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS525S0200000_53 aLambdaS525S0200000_53, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C535900KtF.LJ("AUTH_AuthViewModel", "fetch did success");
        IComplianceSettingsService iComplianceSettingsServiceLJIIIIZZ = ComplianceSettingsServiceImpl.LJIIIIZZ();
        C1315910kEs c1315910kEsLIZJ = new C858660XfZ(TokenEnum.HIGH_PRIORITY_DIALOG_STATE_CHANGED).LIZJ();
        BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel$startAuth$8$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        };
        final AuthLevelViewModel authLevelViewModel = (AuthLevelViewModel) aLambdaS525S0200000_53.l1;
        final InterfaceC2334821GKv interfaceC2334821GKv = (InterfaceC2334821GKv) aLambdaS525S0200000_53.l0;
        iComplianceSettingsServiceLJIIIIZZ.LIZ(c1315910kEsLIZJ, bDNetworkTagContextProviderAdapter, new InterfaceC1315840kEl() { // from class: X.1GL3
            @Override // X.InterfaceC1315840kEl
            public final void onFailed() {
                C535900KtF.LJ("AUTH_AuthViewModel", "getComplianceSettingWithCallback onFailed");
                SendAuth$Response sendAuth$Response = new SendAuth$Response();
                sendAuth$Response.errorCode = -3;
                sendAuth$Response.errorMsg = "网络异常,请重试";
                interfaceC2334821GKv.onAuthFailed(sendAuth$Response);
            }

            @Override // X.InterfaceC1315840kEl
            public final void LIZ(ComplianceSetting complianceSetting) {
                C535900KtF.LJ("AUTH_AuthViewModel", "getComplianceSettingWithCallback onSuccess");
                if (authLevelViewModel.pl1()) {
                    final AuthLevelViewModel authLevelViewModel2 = authLevelViewModel;
                    ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1GL2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            authLevelViewModel2.ql1();
                        }
                    });
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS525S0200000_53 aLambdaS525S0200000_53, Object obj) {
        C733670SjS config = (C733670SjS) obj;
        Intrinsics.checkNotNullParameter(config, "config");
        return C733670SjS.LIZ(config, new ALambdaS884S0100000_53((Context) aLambdaS525S0200000_53.l0, 69), new ALambdaS937S0100000_53((EditComposerSilentStickerParser) aLambdaS525S0200000_53.l1, 111), null, new ALambdaS935S0100000_51((EditComposerSilentStickerParser) aLambdaS525S0200000_53.l1, 258), null, false, null, 1012);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS525S0200000_53 aLambdaS525S0200000_53, Object obj) {
        C733670SjS config = (C733670SjS) obj;
        Intrinsics.checkNotNullParameter(config, "config");
        return C733670SjS.LIZ(config, new ALambdaS884S0100000_53((Context) aLambdaS525S0200000_53.l0, 74), new ALambdaS937S0100000_53((ModelSilentStickerParser) aLambdaS525S0200000_53.l1, 116), null, new ALambdaS935S0100000_51((ModelSilentStickerParser) aLambdaS525S0200000_53.l1, 270), null, false, null, 1012);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS525S0200000_53 aLambdaS525S0200000_53, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (CreationReviewerExtKt.LLIIIZ((CreationData) aLambdaS525S0200000_53.l0)) {
            ((C2397831In4) aLambdaS525S0200000_53.l1).b.LIZLLL().LJII();
        } else {
            ((C2397831In4) aLambdaS525S0200000_53.l1).b.LIZLLL().LIZJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS525S0200000_53 aLambdaS525S0200000_53, Object obj) {
        C1626380sJd initAnimCallback = (C1626380sJd) obj;
        Intrinsics.checkNotNullParameter(initAnimCallback, "$this$initAnimCallback");
        initAnimCallback.LIZ = new ALambdaS525S0200000_53((AudienceLynxExplainCardContextService) aLambdaS525S0200000_53.l1, (C1626410sJg) aLambdaS525S0200000_53.l0, 0);
        initAnimCallback.LIZIZ = new ALambdaS525S0200000_53((AudienceLynxExplainCardContextService) aLambdaS525S0200000_53.l1, (C1626410sJg) aLambdaS525S0200000_53.l0, 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS525S0200000_53 aLambdaS525S0200000_53, Object obj) {
        CommonCardBuilder assemble = (CommonCardBuilder) obj;
        Intrinsics.checkNotNullParameter(assemble, "$this$assemble");
        assemble.LIZ = ((C1626410sJg) aLambdaS525S0200000_53.l0).LIZ;
        assemble.LIZIZ = new ALambdaS936S0100000_52((ToolbarAudienceWelfareBehavior) aLambdaS525S0200000_53.l1, 66);
        AFLambdaS413S0000000_53 callback = AFLambdaS413S0000000_53.get$arr$(71);
        Intrinsics.checkNotNullParameter(callback, "callback");
        assemble.LIZJ = callback;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS525S0200000_53 aLambdaS525S0200000_53, Object obj) {
        EditUiConfig uiConfig = (EditUiConfig) obj;
        Intrinsics.checkNotNullParameter(uiConfig, "$this$uiConfig");
        uiConfig.shareBtnConfig(AFLambdaS413S0000000_53.get$arr$(253));
        uiConfig.saveConfig(AFLambdaS413S0000000_53.get$arr$(254));
        uiConfig.quickPublishConfig(AFLambdaS413S0000000_53.get$arr$(255));
        uiConfig.nextBtnConfig(new ALambdaS525S0200000_53((Fragment) aLambdaS525S0200000_53.l0, (Fragment) aLambdaS525S0200000_53.l1, (Function1<? super CameraCommentInputStruct, Unit>) 5));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS525S0200000_53 aLambdaS525S0200000_53, Object obj) {
        CommonCardBuilder assemble = (CommonCardBuilder) obj;
        Intrinsics.checkNotNullParameter(assemble, "$this$assemble");
        assemble.LIZ = ((C1626410sJg) aLambdaS525S0200000_53.l0).LIZ;
        assemble.LIZIZ = new ALambdaS936S0100000_52((AudienceLynxExplainCardContextService) aLambdaS525S0200000_53.l1, 15);
        assemble.LIZJ = new ALambdaS937S0100000_53((AudienceLynxExplainCardContextService) aLambdaS525S0200000_53.l1, 9);
        assemble.LJ = new ALambdaS937S0100000_53((AudienceLynxExplainCardContextService) aLambdaS525S0200000_53.l1, 10);
        assemble.LIZLLL = new ALambdaS525S0200000_53((AudienceLynxExplainCardContextService) aLambdaS525S0200000_53.l1, (C1626410sJg) aLambdaS525S0200000_53.l0, 2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS525S0200000_53 aLambdaS525S0200000_53, Object obj) {
        String str;
        EditNextBtnConfig nextBtnConfig = (EditNextBtnConfig) obj;
        Intrinsics.checkNotNullParameter(nextBtnConfig, "$this$nextBtnConfig");
        nextBtnConfig.setVisibility(0);
        Lazy lazy = ShouldStudioCommentIncludeText.LIZ;
        if (((Boolean) lazy.getValue()).booleanValue()) {
            str = "完成";
        } else {
            str = "发布评论";
        }
        nextBtnConfig.setText(str);
        if (!((Boolean) lazy.getValue()).booleanValue()) {
            nextBtnConfig.setAction(BtnAction.PUBLISH_WITHOUT_GO_NEXT);
        }
        if (((Boolean) lazy.getValue()).booleanValue()) {
            nextBtnConfig.actionHook(new ALambdaS600S0200000_24((Fragment) aLambdaS525S0200000_53.l0, (Fragment) aLambdaS525S0200000_53.l1, (Function1<? super CameraCommentInputStruct, Unit>) 4));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS525S0200000_53(PipeLineBackendPipeLine4 pipeLineBackendPipeLine4, PipeLineBackendPipeLine4<INPUT, OUT, OUT2, OUT3, OUT4> pipeLineBackendPipeLine42, C1847130y3g c1847130y3g) {
        super(1);
        this.$t = c1847130y3g;
        this.l1 = pipeLineBackendPipeLine4;
        this.l0 = pipeLineBackendPipeLine42;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS525S0200000_53(PipeLineBackendPipeLine2 pipeLineBackendPipeLine2, PipeLineBackendPipeLine2<INPUT, OUT, OUT2> pipeLineBackendPipeLine22, C1847130y3g c1847130y3g) {
        super(1);
        this.$t = c1847130y3g;
        this.l1 = pipeLineBackendPipeLine2;
        this.l0 = pipeLineBackendPipeLine22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS525S0200000_53(AudienceLynxExplainCardContextService audienceLynxExplainCardContextService, C1626410sJg c1626410sJg, int i) {
        super(1);
        this.$t = i;
        this.l1 = audienceLynxExplainCardContextService;
        this.l0 = c1626410sJg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS525S0200000_53(PipeLineBackendPipeLine3 pipeLineBackendPipeLine3, PipeLineBackendPipeLine3<INPUT, OUT, OUT2, OUT3> pipeLineBackendPipeLine32, C1847130y3g c1847130y3g) {
        super(1);
        this.$t = c1847130y3g;
        this.l1 = pipeLineBackendPipeLine3;
        this.l0 = pipeLineBackendPipeLine32;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS525S0200000_53(AuthLevelViewModel authLevelViewModel, InterfaceC2334821GKv interfaceC2334821GKv, int i) {
        super(1);
        this.$t = i;
        this.l1 = authLevelViewModel;
        this.l0 = interfaceC2334821GKv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS525S0200000_53(C1626410sJg c1626410sJg, AudienceLynxExplainCardContextService audienceLynxExplainCardContextService, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1626410sJg;
        this.l1 = audienceLynxExplainCardContextService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS525S0200000_53(Context context, EditComposerSilentStickerParser editComposerSilentStickerParser, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l1 = editComposerSilentStickerParser;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS525S0200000_53(C1626410sJg c1626410sJg, ToolbarAudienceWelfareBehavior toolbarAudienceWelfareBehavior, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1626410sJg;
        this.l1 = toolbarAudienceWelfareBehavior;
    }
}
