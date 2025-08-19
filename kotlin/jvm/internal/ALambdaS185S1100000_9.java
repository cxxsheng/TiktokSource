package kotlin.jvm.internal;

import X.C0GK0;
import X.C0GL7;
import X.C0GU1;
import X.C0TQG;
import X.C1002310c54;
import X.C1776250wDM;
import X.C1G59;
import X.C1ICO;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C416920GGh;
import X.C418330GLs;
import X.C418540GMn;
import X.C431840Gpn;
import X.C677850Qbc;
import X.C761100Tmb;
import X.InterfaceC418200GLf;
import android.content.Context;
import android.text.InputFilter;
import android.widget.EditText;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader;
import com.ss.android.ugc.aweme.aicreation.AICreationNoticeBannerInfo;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.aigc.loading.AIGCLoadingEnum;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingRetryState;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcClickType;
import com.ss.android.ugc.aweme.inspire.detail.feed.RecordInspireDetailInfoModule;
import com.ss.android.ugc.aweme.inspire.model.InspireCategory;
import com.ss.android.ugc.aweme.property.AICreationQueuePushText;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.savelocal.DraftBoxSaveLocalViewModel;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.AIGCTemplateLoadingBusinessImpl;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.AICreationQueueDialog;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent2;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.QueueState;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditMainComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.logic.AIGCEffectLoadingBusinessImpl;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.ugcFusion.InfiniSlideAigcUgcFusionComponent;
import com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent;
import com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameTemplateLogicPresenter;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchHistoryOperation;
import com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchScene;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes2.dex */
public class ALambdaS185S1100000_9 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS185S1100000_9(RecordInspireDetailInfoModule.AnonymousClass1 anonymousClass1, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = anonymousClass1;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS185S1100000_9(BizDataSchemaCompat bizDataSchemaCompat, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = bizDataSchemaCompat;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS185S1100000_9(EditPageSlideEffectMobModel editPageSlideEffectMobModel, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = editPageSlideEffectMobModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS185S1100000_9(CreationData creationData, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = creationData;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS185S1100000_9(UnifyAIGCEditMainComponent unifyAIGCEditMainComponent, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = unifyAIGCEditMainComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS185S1100000_9(String str, AICreationQueueDialog aICreationQueueDialog, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = aICreationQueueDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS185S1100000_9(String str, InfiniAILivePhotoComponent infiniAILivePhotoComponent, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = infiniAILivePhotoComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS185S1100000_9(String str, String str2, Map<String, String> map) {
        super(0);
        this.$t = map;
        this.s0 = str;
        this.l1 = str2;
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
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS185S1100000_9 aLambdaS185S1100000_9) {
        C1002310c54.LIZJ(aLambdaS185S1100000_9.s0, (Map) aLambdaS185S1100000_9.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS185S1100000_9 aLambdaS185S1100000_9) {
        ((RecordInspireDetailInfoModule.AnonymousClass1) aLambdaS185S1100000_9.l1).W(aLambdaS185S1100000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS185S1100000_9 aLambdaS185S1100000_9) {
        ((RecordInspireDetailInfoModule.AnonymousClass1) aLambdaS185S1100000_9.l1).W(aLambdaS185S1100000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS185S1100000_9 aLambdaS185S1100000_9) {
        ((RecordInspireDetailInfoModule.AnonymousClass1) aLambdaS185S1100000_9.l1).W(aLambdaS185S1100000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS185S1100000_9 aLambdaS185S1100000_9) {
        ((RecordInspireDetailInfoModule.AnonymousClass1) aLambdaS185S1100000_9.l1).W(aLambdaS185S1100000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS185S1100000_9 aLambdaS185S1100000_9) {
        DraftBoxSaveLocalViewModel draftBoxSaveLocalViewModel = (DraftBoxSaveLocalViewModel) aLambdaS185S1100000_9.l1;
        String str = aLambdaS185S1100000_9.s0;
        draftBoxSaveLocalViewModel.getClass();
        DraftBoxSaveLocalViewModel.Yk1(str, "success restore draft");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS185S1100000_9 aLambdaS185S1100000_9) {
        AICreationEffectDownloader.LIZ.getClass();
        C0GU1 c0gu1LJFF = AICreationEffectDownloader.LJFF();
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(aLambdaS185S1100000_9.s0);
        final AICreationQueueDialog aICreationQueueDialog = (AICreationQueueDialog) aLambdaS185S1100000_9.l1;
        c0gu1LJFF.LIZJ(listListOf, false, null, new IFetchEffectListListener() { // from class: X.0GUm
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
            public final void onFail(ExceptionResult exceptionResult) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(List<Effect> list) {
                Effect effect;
                List<String> url_list;
                UrlModel urlModel;
                List<Effect> list2 = list;
                if (list2 != null && (effect = (Effect) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
                    TextView textView = aICreationQueueDialog.title;
                    SmartImageView smartImageView = null;
                    if (textView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_TITLE);
                        textView = null;
                    }
                    textView.setText(effect.getName());
                    List<UrlModel> covers = effect.getCovers();
                    if (covers != null && (urlModel = (UrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) covers)) != null) {
                        url_list = urlModel.getUrl_list();
                    } else {
                        url_list = null;
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(url_list));
                    CircleOptions.Builder builder = new CircleOptions.Builder();
                    builder.cornersRadius(UIUtils.dip2Px(24.0f));
                    lightenImageRequestBuilderLoad.circle(builder.build());
                    SmartImageView smartImageView2 = aICreationQueueDialog.image;
                    if (smartImageView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("image");
                    } else {
                        smartImageView = smartImageView2;
                    }
                    lightenImageRequestBuilderLoad.into(smartImageView);
                    lightenImageRequestBuilderLoad.display();
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS185S1100000_9 aLambdaS185S1100000_9) {
        String creationId = ((InfiniAICreationNewComponent) aLambdaS185S1100000_9.l1).getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "error";
        }
        return new C1ICO(creationId, C0TQG.LJIIJJI(((InfiniAICreationNewComponent) aLambdaS185S1100000_9.l1).getCreationData()), CollectionsKt__CollectionsJVMKt.listOf(new C761100Tmb(aLambdaS185S1100000_9.s0, "aigc_update", null)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS185S1100000_9 aLambdaS185S1100000_9) {
        AIGCEffectLoadingBusinessImpl aIGCEffectLoadingBusinessImpl = (AIGCEffectLoadingBusinessImpl) aLambdaS185S1100000_9.l1;
        String str = aLambdaS185S1100000_9.s0;
        C0GK0 c0gk0 = (C0GK0) aIGCEffectLoadingBusinessImpl.j.getValue(aIGCEffectLoadingBusinessImpl, AIGCEffectLoadingBusinessImpl.x[7]);
        if (c0gk0 != null) {
            c0gk0.ai1(new ALambdaS135S1100000_9(aIGCEffectLoadingBusinessImpl, str, 64), str, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS185S1100000_9 aLambdaS185S1100000_9) {
        AIGCEffectLoadingBusinessImpl aIGCEffectLoadingBusinessImpl = (AIGCEffectLoadingBusinessImpl) aLambdaS185S1100000_9.l1;
        UnifyAIGCLoadingSceneDisplay unifyAIGCLoadingSceneDisplay = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        AIGCLoadingEnum aIGCLoadingEnum = AIGCLoadingEnum.AIGC_ERROR;
        String string = aLambdaS185S1100000_9.s0;
        if (string == null) {
            string = aIGCEffectLoadingBusinessImpl.LJIILLIIL().getString(R.string.__res_0x7f11b4ee);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        aIGCEffectLoadingBusinessImpl.LJJI(new C418330GLs(unifyAIGCLoadingSceneDisplay, aIGCLoadingEnum, string, (String) (objArr7 == true ? 1 : 0), (String) (objArr6 == true ? 1 : 0), (UnifyAIGCEditLoadingRetryState) (objArr5 == true ? 1 : 0), (AigcClickType) (objArr4 == true ? 1 : 0), (AICreationTaskInfo) (objArr3 == true ? 1 : 0), (Function0) (objArr2 == true ? 1 : 0), (C416920GGh) (objArr == true ? 1 : 0), 2041));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS185S1100000_9 aLambdaS185S1100000_9) {
        String creationId = ((InfiniSlideAigcUgcFusionComponent) aLambdaS185S1100000_9.l1).getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "error";
        }
        return new C1ICO(creationId, C0TQG.LJIIJJI(((InfiniSlideAigcUgcFusionComponent) aLambdaS185S1100000_9.l1).getCreationData()), CollectionsKt__CollectionsJVMKt.listOf(new C761100Tmb(aLambdaS185S1100000_9.s0, "aigc_update", null)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS185S1100000_9 aLambdaS185S1100000_9) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        CutSameTemplateLogicPresenter cutSameTemplateLogicPresenter = (CutSameTemplateLogicPresenter) aLambdaS185S1100000_9.l1;
        String str = aLambdaS185S1100000_9.s0;
        String str2 = cutSameTemplateLogicPresenter.LIZJ;
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("shoot_way", str2);
        linkedHashMap.put("mv_id", str);
        linkedHashMap.put("type", "CutSameTemplateLogicPresenter_edit");
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS185S1100000_9 aLambdaS185S1100000_9) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        CutSameTemplateLogicPresenter cutSameTemplateLogicPresenter = (CutSameTemplateLogicPresenter) aLambdaS185S1100000_9.l1;
        String str = aLambdaS185S1100000_9.s0;
        String str2 = cutSameTemplateLogicPresenter.LIZJ;
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("shoot_way", str2);
        linkedHashMap.put("mv_id", str);
        linkedHashMap.put("type", "CutSameTemplateLogicPresenter_edit");
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS185S1100000_9 aLambdaS185S1100000_9) {
        Context mainActivity = ActivityStack.getMainActivity();
        if (mainActivity == null) {
            mainActivity = C2268221DjV.LIZIZ();
        }
        C677850Qbc c677850Qbc = new C677850Qbc();
        c677850Qbc.LIZ.LIZ = C2268221DjV.LIZIZ().getString(R.string.__res_0x7f11261f);
        CreativeStyleToastFactory.LIZ(mainActivity, c677850Qbc).show();
        CreativeMonitorExperiment.LJII("yearbook_loading_fail", new ALambdaS135S1100000_9((BizDataSchemaCompat) aLambdaS185S1100000_9.l1, aLambdaS185S1100000_9.s0, 81));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS185S1100000_9 aLambdaS185S1100000_9) {
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        C1G59.LJII(C1776250wDM.LIZIZ, "ai_creation_async", "notice show");
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) != null) {
            String strLJIIJ = C418540GMn.LJIIJ((Effect) aLambdaS185S1100000_9.l1);
            String str = aLambdaS185S1100000_9.s0;
            Intrinsics.checkNotNull(str);
            C431840Gpn c431840Gpn = AICreationQueuePushText.LIZ;
            iAICreationQueueServiceAiCreationQueueService.popTopNotice(new AICreationNoticeBannerInfo(strLJIIJ, str, AICreationQueuePushText.LIZJ, AICreationQueuePushText.LIZLLL, null, Boolean.FALSE, null, false, null, null));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS185S1100000_9 aLambdaS185S1100000_9) {
        String creationId = ((CreationData) aLambdaS185S1100000_9.l1).getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "error";
        }
        return new C1ICO(creationId, C0TQG.LJIIJJI((CreationData) aLambdaS185S1100000_9.l1), CollectionsKt__CollectionsJVMKt.listOf(new C761100Tmb(aLambdaS185S1100000_9.s0, "album_shoot", null)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS185S1100000_9 aLambdaS185S1100000_9) {
        AIGCTemplateLoadingBusinessImpl aIGCTemplateLoadingBusinessImpl = (AIGCTemplateLoadingBusinessImpl) aLambdaS185S1100000_9.l1;
        String str = aLambdaS185S1100000_9.s0;
        C0GK0 c0gk0 = (C0GK0) aIGCTemplateLoadingBusinessImpl.f.getValue(aIGCTemplateLoadingBusinessImpl, AIGCTemplateLoadingBusinessImpl.l[2]);
        if (c0gk0 != null) {
            c0gk0.ai1(new ALambdaS135S1100000_9(aIGCTemplateLoadingBusinessImpl, str, 58), str, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS185S1100000_9 aLambdaS185S1100000_9) {
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        String strLJIIJ;
        Effect effect;
        C1G59.LJII(C1776250wDM.LIZIZ, "ai_creation_async", "notice show");
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) != null) {
            EditPageSlideEffectMobModel editPageSlideEffectMobModel = (EditPageSlideEffectMobModel) aLambdaS185S1100000_9.l1;
            if (editPageSlideEffectMobModel != null && (effect = editPageSlideEffectMobModel.getEffect()) != null) {
                strLJIIJ = C418540GMn.LJIIJ(effect);
            } else {
                strLJIIJ = null;
            }
            String str = aLambdaS185S1100000_9.s0;
            C431840Gpn c431840Gpn = AICreationQueuePushText.LIZ;
            iAICreationQueueServiceAiCreationQueueService.popTopNotice(new AICreationNoticeBannerInfo(strLJIIJ, str, AICreationQueuePushText.LIZJ, AICreationQueuePushText.LIZLLL, null, Boolean.FALSE, null, false, null, null));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS185S1100000_9 aLambdaS185S1100000_9) {
        String effectId;
        Effect effectLJJIIZI;
        Effect effect;
        UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
        EditPageSlideEffectMobModel editPageSlideEffectMobModelA0 = ((UnifyAIGCEditMainComponent) aLambdaS185S1100000_9.l1).A0();
        if (editPageSlideEffectMobModelA0 != null && (effect = editPageSlideEffectMobModelA0.getEffect()) != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        if (UnifyAIGCEffectConfig.LJIJJLI(effectId) && (effectLJJIIZI = CreationReviewerExtKt.LJJIIZI(((UnifyAIGCEditMainComponent) aLambdaS185S1100000_9.l1).A0())) != null && C418540GMn.LJJJJIZL(effectLJJIIZI)) {
            UnifyAIGCEditMainComponent unifyAIGCEditMainComponent = (UnifyAIGCEditMainComponent) aLambdaS185S1100000_9.l1;
            unifyAIGCEditMainComponent.W0(new C418330GLs((UnifyAIGCLoadingSceneDisplay) null, AIGCLoadingEnum.AIGC_ERROR, C2274291DtI.LJFF(unifyAIGCEditMainComponent).getString(R.string.__res_0x7f11b4ea), (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (UnifyAIGCEditLoadingRetryState) (0 == true ? 1 : 0), (AigcClickType) (0 == true ? 1 : 0), (AICreationTaskInfo) (0 == true ? 1 : 0), (Function0) (0 == true ? 1 : 0), (C416920GGh) (0 == true ? 1 : 0), 2041));
        } else {
            InterfaceC418200GLf interfaceC418200GLfT0 = ((UnifyAIGCEditMainComponent) aLambdaS185S1100000_9.l1).t0();
            if (interfaceC418200GLfT0 != null) {
                interfaceC418200GLfT0.ub0(aLambdaS185S1100000_9.s0, QueueState.CountLimit);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS185S1100000_9 aLambdaS185S1100000_9) {
        AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ;
        if (Intrinsics.areEqual(aLambdaS185S1100000_9.s0, "result")) {
            boolean z = false;
            if (CreationReviewerExtKt.LJLLI(((InfiniAILivePhotoComponent) aLambdaS185S1100000_9.l1).getCreationData()) && ((aigcLivePhotoInfoLJJIIJ = CreationReviewerExtKt.LJJIIJ(((InfiniAILivePhotoComponent) aLambdaS185S1100000_9.l1).getCreationData())) == null || !aigcLivePhotoInfoLJJIIJ.isAigcRequestingUseErase())) {
                z = true;
            }
            return TuplesKt.to(Boolean.valueOf(z), "消除笔");
        }
        return TuplesKt.to(Boolean.valueOf(CreationReviewerExtKt.LJLLI(((InfiniAILivePhotoComponent) aLambdaS185S1100000_9.l1).getCreationData())), "消除笔");
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS185S1100000_9 aLambdaS185S1100000_9) {
        AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ;
        if (Intrinsics.areEqual(aLambdaS185S1100000_9.s0, "result")) {
            boolean z = false;
            if (CreationReviewerExtKt.LJLLILLLL(((InfiniAILivePhotoComponent) aLambdaS185S1100000_9.l1).getCreationData()) && ((aigcLivePhotoInfoLJJIIJ = CreationReviewerExtKt.LJJIIJ(((InfiniAILivePhotoComponent) aLambdaS185S1100000_9.l1).getCreationData())) == null || !aigcLivePhotoInfoLJJIIJ.isAigcRequestingUseExpand())) {
                z = true;
            }
            return TuplesKt.to(Boolean.valueOf(z), "扩图");
        }
        return TuplesKt.to(Boolean.valueOf(CreationReviewerExtKt.LJLLILLLL(((InfiniAILivePhotoComponent) aLambdaS185S1100000_9.l1).getCreationData())), "扩图");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS185S1100000_9 aLambdaS185S1100000_9) {
        String effectId;
        Effect effectLJJIIZI;
        Effect effect;
        UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
        EditPageSlideEffectMobModel editPageSlideEffectMobModelA0 = ((UnifyAIGCEditMainComponent) aLambdaS185S1100000_9.l1).A0();
        if (editPageSlideEffectMobModelA0 != null && (effect = editPageSlideEffectMobModelA0.getEffect()) != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        if (UnifyAIGCEffectConfig.LJIJJLI(effectId) && (effectLJJIIZI = CreationReviewerExtKt.LJJIIZI(((UnifyAIGCEditMainComponent) aLambdaS185S1100000_9.l1).A0())) != null && C418540GMn.LJJJJIZL(effectLJJIIZI)) {
            if (UnifyAIGCEffectConfig.LJIILL(((UnifyAIGCEditMainComponent) aLambdaS185S1100000_9.l1).getCreationData()) && UnifyAIGCEffectConfig.LJIIJJI(((UnifyAIGCEditMainComponent) aLambdaS185S1100000_9.l1).A0(), false)) {
                InfiniAICreationComponent2 infiniAICreationComponent2E0 = ((UnifyAIGCEditMainComponent) aLambdaS185S1100000_9.l1).E0();
                if (infiniAICreationComponent2E0 != null) {
                    infiniAICreationComponent2E0.rD(true);
                }
            } else {
                UnifyAIGCEditMainComponent unifyAIGCEditMainComponent = (UnifyAIGCEditMainComponent) aLambdaS185S1100000_9.l1;
                unifyAIGCEditMainComponent.W0(new C418330GLs((UnifyAIGCLoadingSceneDisplay) null, AIGCLoadingEnum.AIGC_PROGRESS, C0GL7.LIZ(C2274291DtI.LJ(unifyAIGCEditMainComponent), unifyAIGCEditMainComponent.getCreationData()), (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (UnifyAIGCEditLoadingRetryState) (0 == true ? 1 : 0), (AigcClickType) (0 == true ? 1 : 0), (AICreationTaskInfo) (0 == true ? 1 : 0), (Function0) (0 == true ? 1 : 0), (C416920GGh) (0 == true ? 1 : 0), 2041));
            }
        } else {
            InterfaceC418200GLf interfaceC418200GLfT0 = ((UnifyAIGCEditMainComponent) aLambdaS185S1100000_9.l1).t0();
            if (interfaceC418200GLfT0 != null) {
                interfaceC418200GLfT0.ub0(aLambdaS185S1100000_9.s0, QueueState.Waiting);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS185S1100000_9 aLambdaS185S1100000_9) {
        String name;
        String name2;
        InspireSearchScene inspireSearchScene = (InspireSearchScene) aLambdaS185S1100000_9.l1;
        String str = "";
        if (inspireSearchScene.C) {
            inspireSearchScene.getUiActions().LIZJ.invoke(InspireSearchHistoryOperation.DELETE, CollectionsKt__CollectionsJVMKt.listOf(aLambdaS185S1100000_9.s0));
            InspireCategory inspireCategoryT71 = ((InspireSearchScene) aLambdaS185S1100000_9.l1).g.t71();
            if (inspireCategoryT71 != null && (name2 = inspireCategoryT71.getName()) != null) {
                str = name2;
            }
            String tagName = aLambdaS185S1100000_9.s0;
            Intrinsics.checkNotNullParameter(tagName, "tagName");
            CreativeMonitorExperiment.LJII("delete_history_search_tag", new ALambdaS21S2000000_9(str, tagName, 38));
        } else {
            EditText editText = inspireSearchScene.f14012m;
            EditText editText2 = null;
            if (editText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etSearch");
                editText = null;
            }
            editText.setFilters(new InputFilter[0]);
            EditText editText3 = ((InspireSearchScene) aLambdaS185S1100000_9.l1).f14012m;
            if (editText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etSearch");
                editText3 = null;
            }
            editText3.setText(aLambdaS185S1100000_9.s0);
            EditText editText4 = ((InspireSearchScene) aLambdaS185S1100000_9.l1).f14012m;
            if (editText4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etSearch");
            } else {
                editText2 = editText4;
            }
            final InspireSearchScene inspireSearchScene2 = (InspireSearchScene) aLambdaS185S1100000_9.l1;
            TimonTransmit.android_view_View_post(editText2, new Runnable() { // from class: X.0Ge2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    EditText editText5 = inspireSearchScene2.f14012m;
                    if (editText5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("etSearch");
                        editText5 = null;
                    }
                    editText5.setFilters(new InputFilter[]{inspireSearchScene2.G});
                }
            });
            ((InspireSearchScene) aLambdaS185S1100000_9.l1).LLJJIJIIJIL("history_search_tag_click");
            InspireCategory inspireCategoryT712 = ((InspireSearchScene) aLambdaS185S1100000_9.l1).g.t71();
            if (inspireCategoryT712 != null && (name = inspireCategoryT712.getName()) != null) {
                str = name;
            }
            String tagName2 = aLambdaS185S1100000_9.s0;
            Intrinsics.checkNotNullParameter(tagName2, "tagName");
            CreativeMonitorExperiment.LJII("click_history_search_tag", new ALambdaS21S2000000_9(str, tagName2, 37));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS185S1100000_9(AIGCTemplateLoadingBusinessImpl aIGCTemplateLoadingBusinessImpl, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = aIGCTemplateLoadingBusinessImpl;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS185S1100000_9(DraftBoxSaveLocalViewModel draftBoxSaveLocalViewModel, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = draftBoxSaveLocalViewModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS185S1100000_9(CutSameTemplateLogicPresenter cutSameTemplateLogicPresenter, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = cutSameTemplateLogicPresenter;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS185S1100000_9(InfiniAICreationNewComponent infiniAICreationNewComponent, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = infiniAICreationNewComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS185S1100000_9(InspireSearchScene inspireSearchScene, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = inspireSearchScene;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS185S1100000_9(InfiniSlideAigcUgcFusionComponent infiniSlideAigcUgcFusionComponent, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = infiniSlideAigcUgcFusionComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS185S1100000_9(Effect effect, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = effect;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS185S1100000_9(AIGCEffectLoadingBusinessImpl aIGCEffectLoadingBusinessImpl, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = aIGCEffectLoadingBusinessImpl;
        this.s0 = str;
    }
}
