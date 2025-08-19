package kotlin.jvm.internal;

import X.C0GOW;
import X.C0GOY;
import X.C0GRI;
import X.C0GTH;
import X.C0GWQ;
import X.C0R93;
import X.C0RVP;
import X.C0RXV;
import X.C0RZF;
import X.C1098190eZi;
import X.C1G59;
import X.C2268221DjV;
import X.C416630GFe;
import X.C416640GFf;
import X.C416920GGh;
import X.C418110GKw;
import X.C418330GLs;
import X.C421050GWe;
import X.C421070GWg;
import X.C424240GdX;
import X.C426110GgY;
import X.C426320Ggt;
import X.C426470Gh8;
import X.C426560GhH;
import X.C429090GlM;
import X.C429110GlO;
import X.C432630Gr4;
import X.C434060GtN;
import X.C676260QXt;
import X.C677850Qbc;
import X.C756900Tfp;
import X.InterfaceC417840GJv;
import X.InterfaceC424300Gdd;
import X.InterfaceC426440Gh5;
import X.InterfaceC426510GhC;
import X.InterfaceC432780GrJ;
import X.InterfaceC679930Qey;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.AIGCUgcFusionChecker;
import com.ss.android.ugc.aweme.aigc.LocalAigcProcessResponse;
import com.ss.android.ugc.aweme.aigc.loading.AIGCLoadingEnum;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingRetryState;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneType;
import com.ss.android.ugc.aweme.aigc.model.AICreationCheckResult;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcClickType;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.album.api.impl.AICreationLoraChosenResultImpl;
import com.ss.android.ugc.aweme.album.importpipeline.Tarot;
import com.ss.android.ugc.aweme.album.importpipeline.TarotV2;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.external.ui.RecordServiceImpl;
import com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService;
import com.ss.android.ugc.aweme.inspire.detail.RecordInspireBottomPresenterLogic;
import com.ss.android.ugc.aweme.inspire.detail.model.RecordInspireDetailFeedMobParam;
import com.ss.android.ugc.aweme.inspire.detail.model.TmpMaterialDetail;
import com.ss.android.ugc.aweme.rv.IFetcherCallback;
import com.ss.android.ugc.aweme.rv.IPanel;
import com.ss.android.ugc.aweme.rv.LoadType;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.servicimpl.aicreation.AICreateEffectHistoryCategory;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCUgcFusionToEditPageJumper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.social.creationrouter.OpenAlbumOnlyRouter;
import com.ss.android.ugc.aweme.social.creationrouter.OpenAlbumOnlyRouter$startChooseMedia$1;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.tools.cutsamemv.data.Category;
import com.ss.android.ugc.aweme.tools.cutsamemv.detail.MvDetailActivity;
import com.ss.android.ugc.aweme.tools.cutsamemv.helper.MobHelper;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.CoverTemplateRestoreHandler;
import com.ss.android.ugc.aweme.tools.draft.repository.task.SaveDraftTask;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.logic.AIGCEffectLoadingBusinessImpl;
import com.ss.android.ugc.aweme.tools.mvtemplate.MvChooseMediaEntranceService;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.SingleObserver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS283S0300000_9;
import kotlin.jvm.internal.ALambdaS30S1201000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes2.dex */
public class ALambdaS283S0300000_9 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS283S0300000_9(C416630GFe c416630GFe, AICreationTaskInfo aICreationTaskInfo, AIGCEffectLoadingBusinessImpl aIGCEffectLoadingBusinessImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = c416630GFe;
        this.l1 = aICreationTaskInfo;
        this.l2 = aIGCEffectLoadingBusinessImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS283S0300000_9(C0GRI c0gri, AiProfileModelResponse aiProfileModelResponse, C424240GdX c424240GdX, int i) {
        super(0);
        this.$t = i;
        this.l1 = c0gri;
        this.l0 = aiProfileModelResponse;
        this.l2 = c424240GdX;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS283S0300000_9(C0GTH c0gth, CreationData creationData, C0R93 c0r93, int i) {
        super(0);
        this.$t = i;
        this.l2 = c0gth;
        this.l0 = creationData;
        this.l1 = c0r93;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS283S0300000_9(C421050GWe c421050GWe, C421050GWe c421050GWe2, AICreateEffectHistoryCategory aICreateEffectHistoryCategory, IFetcherCallback<? super C0GWQ> iFetcherCallback) {
        super(0);
        this.$t = iFetcherCallback;
        this.l2 = c421050GWe;
        this.l1 = c421050GWe2;
        this.l0 = aICreateEffectHistoryCategory;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS283S0300000_9(C426470Gh8 c426470Gh8, C426470Gh8<InterfaceC426510GhC> c426470Gh82, C429110GlO c429110GlO, Function1<? super Integer, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l0 = c426470Gh8;
        this.l1 = c426470Gh82;
        this.l2 = c429110GlO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS283S0300000_9(Activity activity, InfiniComposer infiniComposer, CreationData creationData, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
        this.l2 = infiniComposer;
        this.l1 = creationData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS283S0300000_9(Context context, RecordServiceImpl recordServiceImpl, RecordConfig recordConfig, int i) {
        super(0);
        this.$t = i;
        this.l1 = context;
        this.l2 = recordServiceImpl;
        this.l0 = recordConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS283S0300000_9(Context context, Context context2, ArrayList<String> arrayList, CancellableContinuation<? super List<AICreationCheckResult>> cancellableContinuation) {
        super(0);
        this.$t = cancellableContinuation;
        this.l1 = context;
        this.l2 = context2;
        this.l0 = arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS283S0300000_9(FragmentActivity fragmentActivity, TmpMaterialDetail tmpMaterialDetail, C421070GWg c421070GWg, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = tmpMaterialDetail;
        this.l2 = c421070GWg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS283S0300000_9(RecordInspireBottomPresenterLogic recordInspireBottomPresenterLogic, TmpMaterialDetail tmpMaterialDetail, RecordInspireDetailFeedMobParam recordInspireDetailFeedMobParam, int i) {
        super(0);
        this.$t = i;
        this.l2 = recordInspireBottomPresenterLogic;
        this.l0 = tmpMaterialDetail;
        this.l1 = recordInspireDetailFeedMobParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS283S0300000_9(IFetcherCallback iFetcherCallback, IFetcherCallback<? super C0GWQ> iFetcherCallback2, LoadType loadType, C0GWQ c0gwq) {
        super(0);
        this.$t = c0gwq;
        this.l0 = iFetcherCallback;
        this.l2 = iFetcherCallback2;
        this.l1 = loadType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS283S0300000_9(OpenAlbumOnlyRouter openAlbumOnlyRouter, Activity activity, Creation creation, int i) {
        super(0);
        this.$t = i;
        this.l2 = openAlbumOnlyRouter;
        this.l0 = activity;
        this.l1 = creation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS283S0300000_9(InfiniAICreationNewComponent infiniAICreationNewComponent, InfiniAICreationNewComponent infiniAICreationNewComponent2, Effect effect, Function1<? super Effect, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l2 = infiniAICreationNewComponent;
        this.l0 = infiniAICreationNewComponent2;
        this.l1 = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS283S0300000_9(SingleObserver singleObserver, SingleObserver<? super C429090GlM> singleObserver2, CoverTemplateRestoreHandler coverTemplateRestoreHandler, List<SlideGenericTemplateModel> list) {
        super(0);
        this.$t = list;
        this.l1 = singleObserver;
        this.l2 = singleObserver2;
        this.l0 = coverTemplateRestoreHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS283S0300000_9(Exception exc, Integer num, C0GOY c0goy, int i) {
        super(0);
        this.$t = i;
        this.l0 = exc;
        this.l1 = num;
        this.l2 = c0goy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS283S0300000_9(Exception exc, Integer num, AICreationLoraChosenResultImpl aICreationLoraChosenResultImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = exc;
        this.l1 = num;
        this.l2 = aICreationLoraChosenResultImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS283S0300000_9(Function1 function1, Function1<? super Boolean, Unit> function12, Tarot tarot, TarotV2 tarotV2) {
        super(0);
        this.$t = tarotV2;
        this.l0 = function1;
        this.l1 = function12;
        this.l2 = tarot;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS283S0300000_9(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, InterfaceC679930Qey interfaceC679930Qey, C0GOW<List<AICreationCheckResult>> c0gow) {
        super(0);
        this.$t = c0gow;
        this.l1 = booleanRef;
        this.l2 = booleanRef2;
        this.l0 = interfaceC679930Qey;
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
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS283S0300000_9 aLambdaS283S0300000_9) {
        if (!((Ref.BooleanRef) aLambdaS283S0300000_9.l1).element) {
            ((InterfaceC679930Qey) aLambdaS283S0300000_9.l2).T1(30);
            ((C0GOW) aLambdaS283S0300000_9.l0).onStart();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS283S0300000_9 aLambdaS283S0300000_9) {
        if (!((Ref.BooleanRef) aLambdaS283S0300000_9.l1).element) {
            ((InterfaceC679930Qey) aLambdaS283S0300000_9.l2).T1(30);
            ((C0GOW) aLambdaS283S0300000_9.l0).onStart();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS283S0300000_9 aLambdaS283S0300000_9) {
        ((IFetcherCallback) aLambdaS283S0300000_9.l0).onFetchSuccess((LoadType) aLambdaS283S0300000_9.l2, (C0GWQ) aLambdaS283S0300000_9.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS283S0300000_9 aLambdaS283S0300000_9) {
        C421050GWe c421050GWe = (C421050GWe) aLambdaS283S0300000_9.l2;
        String name = ((AICreateEffectHistoryCategory) aLambdaS283S0300000_9.l1).getName();
        final IFetcherCallback iFetcherCallback = (IFetcherCallback) aLambdaS283S0300000_9.l0;
        C421050GWe.LIZIZ(c421050GWe, 0, 0, name, new IFetcherCallback<C0GWQ>() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationCreatePanelHistoryEffectFetcher$loadFirst$1$1
            @Override // com.ss.android.ugc.aweme.rv.IFetcherCallback
            public final void onFetchSuccess(LoadType type, IPanel iPanel) {
                C0GWQ data = (C0GWQ) iPanel;
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(data, "data");
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS283S0300000_9((IFetcherCallback) iFetcherCallback, (IFetcherCallback<? super C0GWQ>) type, (LoadType) data, (C0GWQ) 10));
            }

            @Override // com.ss.android.ugc.aweme.rv.IFetcherCallback
            public final void onFetchFailed(LoadType type, int i, String str) {
                Intrinsics.checkNotNullParameter(type, "type");
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS30S1201000_9(iFetcherCallback, type, i, str, 0));
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS283S0300000_9 aLambdaS283S0300000_9) {
        ((IFetcherCallback) aLambdaS283S0300000_9.l0).onFetchSuccess((LoadType) aLambdaS283S0300000_9.l2, (C0GWQ) aLambdaS283S0300000_9.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS283S0300000_9 aLambdaS283S0300000_9) {
        C2268221DjV.LIZ().LJJIIJ().LIZIZ((Activity) aLambdaS283S0300000_9.l0, (InfiniComposer) aLambdaS283S0300000_9.l2, (CreationData) aLambdaS283S0300000_9.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS283S0300000_9 aLambdaS283S0300000_9) {
        C2268221DjV.LIZ().LJJIIJ().LIZIZ((Activity) ((AIGCUgcFusionToEditPageJumper) aLambdaS283S0300000_9.l2).LIZLLL, (InfiniComposer) aLambdaS283S0300000_9.l1, (CreationData) aLambdaS283S0300000_9.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS283S0300000_9 aLambdaS283S0300000_9) {
        OpenAlbumOnlyRouter openAlbumOnlyRouter = (OpenAlbumOnlyRouter) aLambdaS283S0300000_9.l2;
        Activity activity = (Activity) aLambdaS283S0300000_9.l0;
        Creation creation = (Creation) aLambdaS283S0300000_9.l1;
        openAlbumOnlyRouter.getClass();
        C434060GtN.LIZ(activity, new OpenAlbumOnlyRouter$startChooseMedia$1(creation, activity));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS283S0300000_9 aLambdaS283S0300000_9) {
        return ((InterfaceC426510GhC) ((C426470Gh8) aLambdaS283S0300000_9.l0).LIZ).LIZIZ(((C429110GlO) aLambdaS283S0300000_9.l1).LIZIZ, (Function1) aLambdaS283S0300000_9.l2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS283S0300000_9 aLambdaS283S0300000_9) {
        final CancellableContinuation cancellableContinuation = (CancellableContinuation) aLambdaS283S0300000_9.l0;
        AIGCUgcFusionChecker.LIZ((Context) aLambdaS283S0300000_9.l1, (ArrayList) aLambdaS283S0300000_9.l2, new IFetchEffectListener() { // from class: X.0G9h
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final /* bridge */ /* synthetic */ void onSuccess(Effect effect) {
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                if (cancellableContinuation.isActive()) {
                    CancellableContinuation<List<AICreationCheckResult>> cancellableContinuation2 = cancellableContinuation;
                    List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    Result.m1866constructorimpl(listEmptyList);
                    cancellableContinuation2.resumeWith(listEmptyList);
                }
            }
        }, new C0GOW<List<? extends AICreationCheckResult>>() { // from class: X.0GMZ
            @Override // X.C0GOW
            public final void onProgress(int i, int i2) {
            }

            @Override // X.C0GOW
            public final void onStart() {
            }

            @Override // X.C0GOW
            public final void onError(Exception exc, Integer num) {
                if (cancellableContinuation.isActive()) {
                    CancellableContinuation<List<AICreationCheckResult>> cancellableContinuation2 = cancellableContinuation;
                    List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    Result.m1866constructorimpl(listEmptyList);
                    cancellableContinuation2.resumeWith(listEmptyList);
                }
            }

            @Override // X.C0GOW
            public final void LIZ(List validIndices, List invalidIndices, List<? extends AICreationCheckResult> validResult, List<? extends AICreationCheckResult> invalidResult, String str) {
                Intrinsics.checkNotNullParameter(validIndices, "validIndices");
                Intrinsics.checkNotNullParameter(invalidIndices, "invalidIndices");
                Intrinsics.checkNotNullParameter(validResult, "validResult");
                Intrinsics.checkNotNullParameter(invalidResult, "invalidResult");
                if (cancellableContinuation.isActive()) {
                    CancellableContinuation<List<AICreationCheckResult>> cancellableContinuation2 = cancellableContinuation;
                    Result.m1866constructorimpl(validResult);
                    cancellableContinuation2.resumeWith(validResult);
                }
            }
        }, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS283S0300000_9 aLambdaS283S0300000_9) {
        ((InfiniAICreationNewComponent) aLambdaS283S0300000_9.l2).c.LJI((Effect) aLambdaS283S0300000_9.l0);
        ((Function1) aLambdaS283S0300000_9.l1).invoke((Effect) aLambdaS283S0300000_9.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS283S0300000_9 aLambdaS283S0300000_9) {
        ((UnifyAIGCEditLoadingUIComponent) aLambdaS283S0300000_9.l2).Z0((UnifyAIGCLoadingSceneType) aLambdaS283S0300000_9.l1, (Function0) aLambdaS283S0300000_9.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS283S0300000_9 aLambdaS283S0300000_9) {
        C0GTH c0gth = (C0GTH) aLambdaS283S0300000_9.l2;
        CreationData creationData = (CreationData) aLambdaS283S0300000_9.l0;
        c0gth.getClass();
        C0GTH.LIZLLL(creationData);
        ((C0R93) aLambdaS283S0300000_9.l1).LIZIZ(null, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS283S0300000_9 aLambdaS283S0300000_9) {
        Function1 function1 = (Function1) aLambdaS283S0300000_9.l0;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        Tarot tarot = (Tarot) aLambdaS283S0300000_9.l1;
        if (tarot != null) {
            tarot.LIZIZ();
        }
        TarotV2 tarotV2 = (TarotV2) aLambdaS283S0300000_9.l2;
        if (tarotV2 != null) {
            tarotV2.LIZIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS283S0300000_9 aLambdaS283S0300000_9) {
        ToolsLogUtil.e(C1098190eZi.LIZIZ, "CoverTemplateRestoreHandler GenericTemplate downloadResource timeout");
        CreativeMonitorExperiment.LJII("generic_template_handler_downloadResource_time_out", new ALambdaS893S0100000_9((List) aLambdaS283S0300000_9.l0, 723));
        ((SingleObserver) aLambdaS283S0300000_9.l1).onSuccess(new C429090GlM(-10001, null, null, true, 5, null, 48));
        ((CoverTemplateRestoreHandler) aLambdaS283S0300000_9.l2).LJ();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS283S0300000_9 aLambdaS283S0300000_9) {
        ((AIGCEffectLoadingBusinessImpl) aLambdaS283S0300000_9.l2).LJJI(new C418330GLs((UnifyAIGCLoadingSceneDisplay) null, AIGCLoadingEnum.AIGC_EXIT, (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (UnifyAIGCEditLoadingRetryState) (0 == true ? 1 : 0), (AigcClickType) aLambdaS283S0300000_9.l1, (AICreationTaskInfo) (0 == true ? 1 : 0), (Function0) (0 == true ? 1 : 0), (C416920GGh) (0 == true ? 1 : 0), 1981));
        Function0 function0 = (Function0) aLambdaS283S0300000_9.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS283S0300000_9 aLambdaS283S0300000_9) {
        InterfaceC417840GJv interfaceC417840GJvLJIJJ = ((AIGCEffectLoadingBusinessImpl) aLambdaS283S0300000_9.l2).LJIJJ();
        if (interfaceC417840GJvLJIJJ != null) {
            AICreationTaskInfo aICreationTaskInfo = (AICreationTaskInfo) aLambdaS283S0300000_9.l1;
            LocalAigcProcessResponse localAigcProcessResponse = (LocalAigcProcessResponse) aLambdaS283S0300000_9.l0;
            if (localAigcProcessResponse == null) {
                localAigcProcessResponse = new LocalAigcProcessResponse(null, null, MapsKt__MapsKt.emptyMap(), null, null, null, null, null);
            }
            interfaceC417840GJvLJIJJ.vh(new C416640GFf(aICreationTaskInfo, localAigcProcessResponse));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS283S0300000_9 aLambdaS283S0300000_9) {
        int code;
        C0RVP c0rvp = (C0RVP) aLambdaS283S0300000_9.l2;
        if (c0rvp != null) {
            GenericTemplate genericTemplate = (GenericTemplate) aLambdaS283S0300000_9.l1;
            NPError nPError = (NPError) aLambdaS283S0300000_9.l0;
            if (nPError != null) {
                code = nPError.getCode();
            } else {
                code = -1;
            }
            c0rvp.onFailed(genericTemplate, new ExceptionResult(code), null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS283S0300000_9 aLambdaS283S0300000_9) {
        int code;
        IFetchEffectListener iFetchEffectListener = (IFetchEffectListener) aLambdaS283S0300000_9.l2;
        if (iFetchEffectListener != null) {
            GenericTemplate genericTemplate = (GenericTemplate) aLambdaS283S0300000_9.l1;
            NPError nPError = (NPError) aLambdaS283S0300000_9.l0;
            if (nPError != null) {
                code = nPError.getCode();
            } else {
                code = -1;
            }
            iFetchEffectListener.onFail(genericTemplate, new ExceptionResult(code));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS283S0300000_9 aLambdaS283S0300000_9) {
        Context context = (Context) aLambdaS283S0300000_9.l1;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        MvChooseMediaEntranceService.LIZJ((Activity) context, ((RecordServiceImpl) aLambdaS283S0300000_9.l2).basicIntent((RecordConfig) aLambdaS283S0300000_9.l0), (RecordConfig) aLambdaS283S0300000_9.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS283S0300000_9 aLambdaS283S0300000_9) {
        C0RZF c0rzfLIZ = C756900Tfp.LIZ();
        Context context = (Context) aLambdaS283S0300000_9.l1;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        c0rzfLIZ.LJJIJ((Activity) context, ((RecordServiceImpl) aLambdaS283S0300000_9.l2).basicIntent((RecordConfig) aLambdaS283S0300000_9.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS283S0300000_9 aLambdaS283S0300000_9) {
        ShareProxyService.shareService().shareSticker((FragmentActivity) aLambdaS283S0300000_9.l0, ((TmpMaterialDetail) aLambdaS283S0300000_9.l1).getEffect(), ((TmpMaterialDetail) aLambdaS283S0300000_9.l1).getAwemeId(), null, "", "inspiration_card");
        C421070GWg c421070GWg = (C421070GWg) aLambdaS283S0300000_9.l2;
        TmpMaterialDetail tmpMaterialDetail = (TmpMaterialDetail) aLambdaS283S0300000_9.l1;
        c421070GWg.getClass();
        CreativeMonitorExperiment.LJII("click_more_button", new ALambdaS482S0200000_9(tmpMaterialDetail, c421070GWg, 39));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS283S0300000_9 aLambdaS283S0300000_9) {
        int iIntValue;
        C421050GWe c421050GWe = (C421050GWe) aLambdaS283S0300000_9.l2;
        Pair pair = (Pair) ((HashMap) c421050GWe.LIZIZ).get(((AICreateEffectHistoryCategory) aLambdaS283S0300000_9.l1).getName());
        int iIntValue2 = 0;
        if (pair != null) {
            iIntValue = ((Number) pair.getSecond()).intValue();
        } else {
            iIntValue = 0;
        }
        Integer num = (Integer) ((HashMap) ((C421050GWe) aLambdaS283S0300000_9.l2).LIZJ).get(((AICreateEffectHistoryCategory) aLambdaS283S0300000_9.l1).getName());
        if (num != null) {
            iIntValue2 = num.intValue();
        }
        String name = ((AICreateEffectHistoryCategory) aLambdaS283S0300000_9.l1).getName();
        final IFetcherCallback iFetcherCallback = (IFetcherCallback) aLambdaS283S0300000_9.l0;
        C421050GWe.LIZIZ(c421050GWe, iIntValue, iIntValue2, name, new IFetcherCallback<C0GWQ>() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationCreatePanelHistoryEffectFetcher$loadMore$1$1
            @Override // com.ss.android.ugc.aweme.rv.IFetcherCallback
            public final void onFetchSuccess(LoadType type, IPanel iPanel) {
                C0GWQ data = (C0GWQ) iPanel;
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(data, "data");
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS283S0300000_9((IFetcherCallback) iFetcherCallback, (IFetcherCallback<? super C0GWQ>) type, (LoadType) data, (C0GWQ) 12));
            }

            @Override // com.ss.android.ugc.aweme.rv.IFetcherCallback
            public final void onFetchFailed(LoadType type, int i, String str) {
                Intrinsics.checkNotNullParameter(type, "type");
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS30S1201000_9(iFetcherCallback, type, i, str, 1));
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS283S0300000_9 aLambdaS283S0300000_9) {
        int iIntValue;
        C0GRI c0gri = (C0GRI) aLambdaS283S0300000_9.l1;
        if (c0gri != null) {
            AiPortraitModelStruct model = ((AiProfileModelResponse) aLambdaS283S0300000_9.l0).getModel();
            Intrinsics.checkNotNull(model);
            Integer remainingTimes = ((AiProfileModelResponse) aLambdaS283S0300000_9.l0).getRemainingTimes();
            if (remainingTimes != null) {
                iIntValue = remainingTimes.intValue();
            } else {
                iIntValue = 0;
            }
            c0gri.RO0(model, iIntValue, R.anim.__res_0x7f0101d9, R.anim.__res_0x7f0101d8, "inspiration_tab", ((C424240GdX) aLambdaS283S0300000_9.l2).a.getName());
        }
        InterfaceC424300Gdd interfaceC424300GddInvoke = ((C424240GdX) aLambdaS283S0300000_9.l2).b.LJIILJJIL.invoke();
        if (interfaceC424300GddInvoke != null) {
            interfaceC424300GddInvoke.kC();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS283S0300000_9 aLambdaS283S0300000_9) {
        C418110GKw c418110GKw = C418110GKw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startLocalCheck: real check, e = ");
        sb.append((Exception) aLambdaS283S0300000_9.l0);
        sb.append(", errorCode = ");
        sb.append((Integer) aLambdaS283S0300000_9.l1);
        C1G59.LJII(c418110GKw, "AICreationLoraChosenResultImpl", StringBuilderCache.release(sb));
        Activity activity = ((AICreationLoraChosenResultImpl) aLambdaS283S0300000_9.l2).a;
        C677850Qbc c677850Qbc = new C677850Qbc();
        c677850Qbc.LIZ.LIZ = ((AICreationLoraChosenResultImpl) aLambdaS283S0300000_9.l2).a.getString(R.string.__res_0x7f110425);
        c677850Qbc.LIZ.LIZJ = new C676260QXt(48, 0.0d, 6);
        CreativeStyleToastFactory.LIZ(activity, c677850Qbc).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS283S0300000_9 aLambdaS283S0300000_9) {
        C418110GKw c418110GKw = C418110GKw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startLocalCheck: real check, e = ");
        sb.append((Exception) aLambdaS283S0300000_9.l0);
        sb.append(", errorCode = ");
        sb.append((Integer) aLambdaS283S0300000_9.l1);
        C1G59.LJII(c418110GKw, "AICreationLoraRefImgChosenResultImpl", StringBuilderCache.release(sb));
        Activity activity = ((C0GOY) aLambdaS283S0300000_9.l2).a;
        C677850Qbc c677850Qbc = new C677850Qbc();
        c677850Qbc.LIZ.LIZ = ((C0GOY) aLambdaS283S0300000_9.l2).a.getString(R.string.__res_0x7f110425);
        c677850Qbc.LIZ.LIZJ = new C676260QXt(48, 0.0d, 6);
        CreativeStyleToastFactory.LIZ(activity, c677850Qbc).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS283S0300000_9 aLambdaS283S0300000_9) {
        NewFaceStickerBean effect;
        String aiEnterFrom;
        RecordInspireBottomPresenterLogic recordInspireBottomPresenterLogic = (RecordInspireBottomPresenterLogic) aLambdaS283S0300000_9.l2;
        TmpMaterialDetail tmpMaterialDetail = (TmpMaterialDetail) aLambdaS283S0300000_9.l0;
        RecordInspireDetailFeedMobParam recordInspireDetailFeedMobParam = (RecordInspireDetailFeedMobParam) aLambdaS283S0300000_9.l1;
        recordInspireBottomPresenterLogic.getClass();
        NewFaceStickerBean effect2 = tmpMaterialDetail.getEffect();
        if (effect2 != null && effect2.id != null && (effect = tmpMaterialDetail.getEffect()) != null && effect.extra != null) {
            if (recordInspireDetailFeedMobParam == null || (aiEnterFrom = recordInspireDetailFeedMobParam.getAiEnterFrom()) == null) {
                aiEnterFrom = "aigc_create_page";
            }
            FragmentActivity fragmentActivity = recordInspireBottomPresenterLogic.LJIIJJI;
            if (fragmentActivity != null) {
                IRecordInspireDetailService iRecordInspireDetailServiceLJJJJLI = C2268221DjV.LIZ().LJJJJLI();
                String str = tmpMaterialDetail.getEffect().id;
                Intrinsics.checkNotNull(str);
                String str2 = tmpMaterialDetail.getEffect().extra;
                Intrinsics.checkNotNull(str2);
                String str3 = tmpMaterialDetail.getEffect().name;
                if (str3 == null) {
                    str3 = "";
                }
                iRecordInspireDetailServiceLJJJJLI.LJJIJIIJI(fragmentActivity, str, str2, str3, aiEnterFrom, recordInspireBottomPresenterLogic.LJIIL);
            }
            CreativeMonitorExperiment.LJII("lora_ai_shoot_invite_friends", new ALambdaS60S1000000_9(aiEnterFrom, 9));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS283S0300000_9 aLambdaS283S0300000_9) {
        C426320Ggt<VideoPublishEditModel> c426320Ggt = ((SaveDraftTask) aLambdaS283S0300000_9.l2).LIZ;
        List list = (List) aLambdaS283S0300000_9.l0;
        Intrinsics.checkNotNull(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((InterfaceC426440Gh5) ((C426470Gh8) it.next()).LIZ).LIZLLL(c426320Ggt);
        }
        if (((DraftSaveFrom) aLambdaS283S0300000_9.l1) == DraftSaveFrom.PRE_PUBLISH) {
            C0RXV.LJ();
        } else {
            C0RXV.LIZLLL();
        }
        C426560GhH c426560GhHLIZ = ((SaveDraftTask) aLambdaS283S0300000_9.l2).LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append((DraftSaveFrom) aLambdaS283S0300000_9.l1);
        sb.append(" creation id = ");
        sb.append(((SaveDraftTask) aLambdaS283S0300000_9.l2).LIZIZ.LJJIII());
        sb.append(" save successfully");
        c426560GhHLIZ.LIZ(StringBuilderCache.release(sb));
        String strLJJIJIIJI = ((SaveDraftTask) aLambdaS283S0300000_9.l2).LIZIZ.LJJIJIIJI();
        if (strLJJIJIIJI != null) {
            Keva keva = C426110GgY.LIZIZ;
            Set<String> stringSet = keva.getStringSet("key_draft_db_upgrade_part_damaged_drafts", new LinkedHashSet());
            if (stringSet.remove(strLJJIJIIJI)) {
                keva.storeStringSet("key_draft_db_upgrade_part_damaged_drafts", stringSet);
                DraftMobUtils.LJIILJJIL(((SaveDraftTask) aLambdaS283S0300000_9.l2).LIZIZ);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$25(kotlin.jvm.internal.ALambdaS283S0300000_9 r9) {
        /*
            java.lang.Object r0 = r9.l0
            X.0GFe r0 = (X.C416630GFe) r0
            boolean r0 = r0.LIZIZ
            r4 = 0
            if (r0 == 0) goto La5
            java.lang.Object r0 = r9.l1
            com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo r0 = (com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo) r0
            if (r0 == 0) goto L4d
            int r0 = r0.getTaskStatus()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            if (r2 == 0) goto L4d
            int r1 = r2.intValue()
            r0 = 3
            if (r1 == r0) goto L99
            int r1 = r2.intValue()
            r0 = 4
            if (r1 == r0) goto L99
            int r1 = r2.intValue()
            r0 = -1
            if (r1 != r0) goto L4d
            kotlinx.coroutines.CoroutineDispatcher r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            kotlinx.coroutines.CoroutineScope r3 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r0)
            com.ss.android.ugc.aweme.tools.infini.effect.ai.logic.AIGCEffectLoadingBusinessImpl$queryResultCallbackWhenComplete$1$1 r6 = new com.ss.android.ugc.aweme.tools.infini.effect.ai.logic.AIGCEffectLoadingBusinessImpl$queryResultCallbackWhenComplete$1$1
            java.lang.Object r2 = r9.l0
            X.0GFe r2 = (X.C416630GFe) r2
            java.lang.Object r1 = r9.l2
            com.ss.android.ugc.aweme.tools.infini.effect.ai.logic.AIGCEffectLoadingBusinessImpl r1 = (com.ss.android.ugc.aweme.tools.infini.effect.ai.logic.AIGCEffectLoadingBusinessImpl) r1
            java.lang.Object r0 = r9.l1
            com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo r0 = (com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo) r0
            r6.<init>(r2, r1, r0, r4)
            r7 = 3
            r5 = r4
            r8 = r4
            kotlinx.coroutines.BuildersKt.launch$default(r3, r4, r5, r6, r7, r8)
        L4d:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[process results]: query process: taskId: "
            r1.append(r0)
            java.lang.Object r0 = r9.l1
            com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo r0 = (com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo) r0
            if (r0 == 0) goto L97
            java.lang.String r0 = r0.getTaskId()
        L60:
            r1.append(r0)
            java.lang.String r0 = " status: "
            r1.append(r0)
            java.lang.Object r0 = r9.l1
            com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo r0 = (com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo) r0
            if (r0 == 0) goto L95
            int r0 = r0.getTaskStatus()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L76:
            r1.append(r0)
            java.lang.String r0 = " effectId: "
            r1.append(r0)
            java.lang.Object r0 = r9.l1
            com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo r0 = (com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo) r0
            if (r0 == 0) goto L88
            java.lang.String r4 = r0.getEffectId()
        L88:
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C417920GKd.LJII(r0)
        L92:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L95:
            r0 = r4
            goto L76
        L97:
            r0 = r4
            goto L60
        L99:
            java.lang.Object r1 = r9.l2
            com.ss.android.ugc.aweme.tools.infini.effect.ai.logic.AIGCEffectLoadingBusinessImpl r1 = (com.ss.android.ugc.aweme.tools.infini.effect.ai.logic.AIGCEffectLoadingBusinessImpl) r1
            java.lang.Object r0 = r9.l0
            X.0GFe r0 = (X.C416630GFe) r0
            r1.LJIILJJIL(r0)
            goto L4d
        La5:
            java.lang.Object r2 = r9.l1
            com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo r2 = (com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo) r2
            if (r2 == 0) goto Lc1
            java.lang.Object r0 = r9.l2
            com.ss.android.ugc.aweme.tools.infini.effect.ai.logic.AIGCEffectLoadingBusinessImpl r0 = (com.ss.android.ugc.aweme.tools.infini.effect.ai.logic.AIGCEffectLoadingBusinessImpl) r0
            X.0GJv r1 = r0.LJIJJ()
            if (r1 == 0) goto Lc1
            X.0GHx r0 = new X.0GHx
            r0.<init>(r2)
            r1.vh(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L92
        Lc1:
            java.lang.Object r1 = r9.l2
            com.ss.android.ugc.aweme.tools.infini.effect.ai.logic.AIGCEffectLoadingBusinessImpl r1 = (com.ss.android.ugc.aweme.tools.infini.effect.ai.logic.AIGCEffectLoadingBusinessImpl) r1
            java.lang.String r0 = "[startQueryTaskStatus] query success, but taskInfo is null"
            r1.LJJ(r0)
            goto L92
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS283S0300000_9.invoke$25(kotlin.jvm.internal.ALambdaS283S0300000_9):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS283S0300000_9 aLambdaS283S0300000_9) {
        String str;
        String name;
        String stringExtra;
        Bundle bundle = new Bundle();
        MvDetailActivity mvDetailActivity = (MvDetailActivity) aLambdaS283S0300000_9.l2;
        NewMvItem newMvItem = (NewMvItem) aLambdaS283S0300000_9.l1;
        if (MvDetailActivity.L4(mvDetailActivity.y)) {
            str = "sf_activity";
        } else {
            str = mvDetailActivity.w;
        }
        bundle.putString("mv_source", str);
        Category category = mvDetailActivity.u;
        String str2 = null;
        if (category != null) {
            name = category.getName();
        } else {
            name = null;
        }
        bundle.putString("mv_tab", String.valueOf(name));
        bundle.putInt("mv_location", mvDetailActivity.f13085t + 1);
        bundle.putString("mv_request_id", newMvItem.getMvRequestId());
        bundle.putLong("mv_click_start_time", System.currentTimeMillis());
        bundle.putString("mv_enter_method", mvDetailActivity.x);
        bundle.putString("content_type", mvDetailActivity.C);
        bundle.putString("mv_type", newMvItem.mvTypeStr());
        bundle.putString("interest_method", mvDetailActivity.D);
        bundle.putString("enter_way", mvDetailActivity.E);
        bundle.putString("category_name", mvDetailActivity.F);
        bundle.putString("shoot_way", mvDetailActivity.z);
        Integer num = mvDetailActivity.K;
        if (num != null) {
            bundle.putInt("activity_video_type", num.intValue());
        }
        String str3 = mvDetailActivity.L;
        if (str3 != null) {
            bundle.putString("activity_extra_json", str3);
        }
        String str4 = mvDetailActivity.M;
        if (str4 != null) {
            bundle.putString("activity_mob_json", str4);
        }
        bundle.putString("quick_flash_sticker_id", mvDetailActivity.R);
        bundle.putString("quick_flash_text_info", mvDetailActivity.S);
        bundle.putInt("flash_style_type", mvDetailActivity.T);
        Intent intent = ((MvDetailActivity) aLambdaS283S0300000_9.l2).getIntent();
        if (intent != null && (stringExtra = intent.getStringExtra("mv_entrance")) != null && stringExtra.length() > 0) {
            str2 = stringExtra;
        }
        InterfaceC432780GrJ interfaceC432780GrJ = C432630Gr4.LIZIZ;
        if (interfaceC432780GrJ != null) {
            MvDetailActivity mvDetailActivity2 = (MvDetailActivity) aLambdaS283S0300000_9.l2;
            NewMvItem newMvItem2 = (NewMvItem) aLambdaS283S0300000_9.l1;
            Function1<? super Boolean, Unit> function1 = (Function1) aLambdaS283S0300000_9.l0;
            if (str2 == null) {
                str2 = "mv_icon";
            }
            interfaceC432780GrJ.LIZJ(mvDetailActivity2, newMvItem2, function1, str2, bundle);
        }
        NewMvItem newMvItem3 = (NewMvItem) aLambdaS283S0300000_9.l1;
        MvDetailActivity mvDetailActivity3 = (MvDetailActivity) aLambdaS283S0300000_9.l2;
        MobHelper.LJIIIIZZ(newMvItem3, "mv_icon", mvDetailActivity3.w, Integer.valueOf(mvDetailActivity3.f13085t), ((MvDetailActivity) aLambdaS283S0300000_9.l2).u);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS283S0300000_9(IFetchEffectListener iFetchEffectListener, GenericTemplate genericTemplate, NPError nPError, int i) {
        super(0);
        this.$t = i;
        this.l2 = iFetchEffectListener;
        this.l1 = genericTemplate;
        this.l0 = nPError;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS283S0300000_9(AIGCUgcFusionToEditPageJumper aIGCUgcFusionToEditPageJumper, InfiniComposer infiniComposer, CreationData creationData, int i) {
        super(0);
        this.$t = i;
        this.l2 = aIGCUgcFusionToEditPageJumper;
        this.l1 = infiniComposer;
        this.l0 = creationData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS283S0300000_9(AIGCEffectLoadingBusinessImpl aIGCEffectLoadingBusinessImpl, AIGCEffectLoadingBusinessImpl aIGCEffectLoadingBusinessImpl2, AigcClickType aigcClickType, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l2 = aIGCEffectLoadingBusinessImpl;
        this.l1 = aIGCEffectLoadingBusinessImpl2;
        this.l0 = aigcClickType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS283S0300000_9(SaveDraftTask saveDraftTask, SaveDraftTask saveDraftTask2, DraftSaveFrom draftSaveFrom, List<C426470Gh8<InterfaceC426440Gh5>> list) {
        super(0);
        this.$t = list;
        this.l2 = saveDraftTask;
        this.l1 = saveDraftTask2;
        this.l0 = draftSaveFrom;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS283S0300000_9(MvDetailActivity mvDetailActivity, MvDetailActivity mvDetailActivity2, NewMvItem newMvItem, Function1<? super Boolean, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l2 = mvDetailActivity;
        this.l1 = mvDetailActivity2;
        this.l0 = newMvItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS283S0300000_9(AIGCEffectLoadingBusinessImpl aIGCEffectLoadingBusinessImpl, AICreationTaskInfo aICreationTaskInfo, LocalAigcProcessResponse localAigcProcessResponse, int i) {
        super(0);
        this.$t = i;
        this.l2 = aIGCEffectLoadingBusinessImpl;
        this.l1 = aICreationTaskInfo;
        this.l0 = localAigcProcessResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS283S0300000_9(UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent, UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent2, UnifyAIGCLoadingSceneType unifyAIGCLoadingSceneType, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l2 = unifyAIGCEditLoadingUIComponent;
        this.l1 = unifyAIGCEditLoadingUIComponent2;
        this.l0 = unifyAIGCLoadingSceneType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS283S0300000_9(C0RVP c0rvp, GenericTemplate genericTemplate, NPError nPError, int i) {
        super(0);
        this.$t = i;
        this.l2 = c0rvp;
        this.l1 = genericTemplate;
        this.l0 = nPError;
    }
}
