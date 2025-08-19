package kotlin.jvm.internal;

import X.C0GIP;
import X.C0GIS;
import X.C0GQE;
import X.C418540GMn;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.EnableAIVideoNoticeButtonOpt;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.movie.half.HalfMovieDetailFragment;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.DataConfigDSL;
import com.ss.android.ugc.aweme.services.composer.common.MVDataConfigCompat;
import com.ss.android.ugc.aweme.services.composer.common.MainShootBizData;
import com.ss.android.ugc.aweme.services.external.draft.FunExtKt;
import com.ss.android.ugc.aweme.services.external.pixelplastic.IPixelPlasticService;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.serviceimpl.template.AsyncTemplateUtilKt;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.serviceimpl.template.AsyncTemplateUtilKt$downloadAigcTemplateResource$1$1;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.MobExtensionKt;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent$saveDraftListener$4$2$3$3$3;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditSlideEffectMobHelper;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.MVDataConfig;
import com.ss.ugc.aweme.creation.MVTargetPageType;
import com.ss.ugc.aweme.creative.RecordSegmentStickerModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticContextModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticEnterFrom;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticExtra;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticPerformanceMob;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes2.dex */
public class ALambdaS16S1400000_9 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS16S1400000_9 aLambdaS16S1400000_9, Object obj) {
        DataConfigDSL dataConfig = (DataConfigDSL) obj;
        Intrinsics.checkNotNullParameter(dataConfig, "$this$dataConfig");
        dataConfig.mvData(new ALambdaS16S1400000_9(aLambdaS16S1400000_9.s0, (String) aLambdaS16S1400000_9.l4, (HalfMovieDetailFragment) aLambdaS16S1400000_9.l1, (Map<String, Object>) aLambdaS16S1400000_9.l3, (PixelPlasticEnterFrom) aLambdaS16S1400000_9.l2, (HashMap<String, Object>) 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS16S1400000_9 aLambdaS16S1400000_9, Object obj) {
        MVDataConfigCompat mvData = (MVDataConfigCompat) obj;
        Intrinsics.checkNotNullParameter(mvData, "$this$mvData");
        mvData.setTemplateId(aLambdaS16S1400000_9.s0);
        mvData.setTargetPageType(MVTargetPageType.MVTARGETPAGETYPE_ALBUM);
        mvData.setPicTemplate(Boolean.valueOf(((HalfMovieDetailFragment) aLambdaS16S1400000_9.l4).isNote));
        mvData.setCommenParams((Map) aLambdaS16S1400000_9.l1);
        mvData.setAlbumPrevPage(((PixelPlasticEnterFrom) aLambdaS16S1400000_9.l3).getName());
        mvData.setMvSource((PixelPlasticEnterFrom) aLambdaS16S1400000_9.l3);
        mvData.setMvDetailType("feed_detail");
        mvData.setFromMvSource((PixelPlasticEnterFrom) aLambdaS16S1400000_9.l3);
        mvData.setFeaturesParams((HashMap) aLambdaS16S1400000_9.l2);
        mvData.setDynamicTemplateTransitionPath(((HalfMovieDetailFragment) aLambdaS16S1400000_9.l4).templateTransitionPath);
        mvData.setMusicIdList(CollectionsKt__CollectionsKt.mutableListOf(String.valueOf(((HalfMovieDetailFragment) aLambdaS16S1400000_9.l4).getMusicId())));
        mvData.setDynamicTemplate(Integer.valueOf(((HalfMovieDetailFragment) aLambdaS16S1400000_9.l4).isDynamicTemplateFromAweme));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS16S1400000_9 aLambdaS16S1400000_9, Object obj) {
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scene:");
        sb.append(aLambdaS16S1400000_9.s0);
        sb.append(" downloadAigcTemplateResource success");
        AsyncTemplateUtilKt.LIZJ(StringBuilderCache.release(sb));
        AICreationQueueServiceImpl.LIZ.updateTaskInfoStatus(CollectionsKt__CollectionsKt.mutableListOf(AICreationTaskInfo.LIZ((AICreationTaskInfo) aLambdaS16S1400000_9.l2, null, null, 3, null, 0, null, null, false, 16777207)));
        FunExtKt.syncGet(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new AsyncTemplateUtilKt$downloadAigcTemplateResource$1$1((AwemeDraft) aLambdaS16S1400000_9.l3, (C0GQE) aLambdaS16S1400000_9.l4, null));
        ((Function1) aLambdaS16S1400000_9.l1).invoke((C0GQE) aLambdaS16S1400000_9.l4);
        MobExtensionKt.LIZ(1, aLambdaS16S1400000_9.s0, ((AICreationTaskInfo) aLambdaS16S1400000_9.l2).getEffectId(), "success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS16S1400000_9 aLambdaS16S1400000_9, Object obj) {
        String originalPropId;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((AwemeDraft) aLambdaS16S1400000_9.l1).LJJIII());
        creativeMobEvent.appendParam("prop_list", ((RecordSegmentStickerModel) aLambdaS16S1400000_9.l3).getStickerId());
        creativeMobEvent.appendParam("status", "success");
        creativeMobEvent.appendParam("aigc_type", aLambdaS16S1400000_9.s0);
        AIGCUGCLORAData aIGCUGCLORAData = (AIGCUGCLORAData) aLambdaS16S1400000_9.l4;
        String fromPropId = null;
        if (aIGCUGCLORAData != null) {
            originalPropId = aIGCUGCLORAData.getOriginalPropId();
        } else {
            originalPropId = null;
        }
        creativeMobEvent.appendParam("original_prop_id", originalPropId);
        EditPageSlideEffectMobModel editPageSlideEffectMobModel = (EditPageSlideEffectMobModel) aLambdaS16S1400000_9.l2;
        if (editPageSlideEffectMobModel != null) {
            fromPropId = editPageSlideEffectMobModel.getFromPropId();
        }
        creativeMobEvent.appendParam("from_prop_id", fromPropId);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS16S1400000_9 aLambdaS16S1400000_9, Object obj) {
        String draftDirFilePath;
        Effect effect;
        IExternalService orNull;
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        C0GIS submitTaskManager;
        AwemeDraft it = (AwemeDraft) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((UnifyAIGCEditTaskLogicComponent) aLambdaS16S1400000_9.l4).E0("save draft success");
        if (EnableAIVideoNoticeButtonOpt.LIZIZ && (effect = (Effect) aLambdaS16S1400000_9.l2) != null && C418540GMn.LJJIJL(effect) && (orNull = IExternalService.Companion.getOrNull()) != null && (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) != null && (submitTaskManager = iAICreationQueueServiceAiCreationQueueService.getSubmitTaskManager()) != null && submitTaskManager.LIZLLL().length() > 0) {
            String strLIZLLL = submitTaskManager.LIZLLL();
            String strLJJIJIIJI = it.LJJIJIIJI();
            Intrinsics.checkNotNullExpressionValue(strLJJIJIIJI, "getDraftPrimaryKey(...)");
            submitTaskManager.LIZIZ(strLIZLLL, strLJJIJIIJI);
        }
        ((Function0) aLambdaS16S1400000_9.l3).invoke();
        C0GIP c0gip = (C0GIP) aLambdaS16S1400000_9.l1;
        if (c0gip == null || (draftDirFilePath = c0gip.LIZLLL) == null) {
            draftDirFilePath = ((UnifyAIGCEditTaskLogicComponent) aLambdaS16S1400000_9.l4).getCreationData().getEditorData().getPackData().get(0).getOriginDataList().get(0).getDraftDirFilePath();
        }
        ThreadExtensionKt.postOnUIThread(1000L, new ALambdaS138S1200000_9((UnifyAIGCEditTaskLogicComponent) aLambdaS16S1400000_9.l4, (Effect) aLambdaS16S1400000_9.l2, draftDirFilePath, 16));
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new UnifyAIGCEditTaskLogicComponent$saveDraftListener$4$2$3$3$3(it, (UnifyAIGCEditTaskLogicComponent) aLambdaS16S1400000_9.l4, (C0GIP) aLambdaS16S1400000_9.l1, draftDirFilePath, null), 2, null);
        ((UnifyAIGCEditTaskLogicComponent) aLambdaS16S1400000_9.l4).s0(1, aLambdaS16S1400000_9.s0, "success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS16S1400000_9 aLambdaS16S1400000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Pair<Integer, Integer> pairLIZJ = ((EditSlideEffectMobHelper) aLambdaS16S1400000_9.l4).a.LIZJ();
        creativeMobEvent.appendParam((Map<? extends String, ? extends String>) aLambdaS16S1400000_9.l1);
        creativeMobEvent.appendParam("tab_type", aLambdaS16S1400000_9.s0);
        creativeMobEvent.appendParam("mv_source", CollectionsKt___CollectionsKt.joinToString$default((List) aLambdaS16S1400000_9.l3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, new ALambdaS893S0100000_9((EditSlideEffectMobHelper) aLambdaS16S1400000_9.l4, 1041), 30, null));
        Integer second = null;
        creativeMobEvent.appendParam("mv_index", CollectionsKt___CollectionsKt.joinToString$default((List) aLambdaS16S1400000_9.l2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        creativeMobEvent.appendParam("mv_request_id", CollectionsKt___CollectionsKt.joinToString$default((List) aLambdaS16S1400000_9.l3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS362S0000000_9.get$arr$(579), 30, null));
        creativeMobEvent.appendParam("mv_type", CollectionsKt___CollectionsKt.joinToString$default((List) aLambdaS16S1400000_9.l3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS362S0000000_9.get$arr$(580), 30, null));
        creativeMobEvent.appendParam("mv_list", CollectionsKt___CollectionsKt.joinToString$default((List) aLambdaS16S1400000_9.l3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS362S0000000_9.get$arr$(581), 30, null));
        Integer first = null;
        if (pairLIZJ != null) {
            second = pairLIZJ.getSecond();
        }
        creativeMobEvent.appendParam("pic_cnt", String.valueOf(second));
        if (pairLIZJ != null) {
            first = pairLIZJ.getFirst();
        }
        creativeMobEvent.appendParam("video_cnt", String.valueOf(first));
        creativeMobEvent.appendParam("skip_cnt", ((List) aLambdaS16S1400000_9.l3).size());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS16S1400000_9 aLambdaS16S1400000_9, Object obj) {
        MVDataConfigCompat mVDataConfigCompat;
        String enterFrom;
        PixelPlasticEnterFrom mvSource;
        PixelPlasticEnterFrom fromMvSource;
        String mvDetailType;
        int iIntValue;
        Map<String, Object> featuresParams;
        MVDataConfigCompat mVDataConfigCompat2;
        Integer numIsDynamicTemplate;
        List<String> musicIdList;
        BizDataCompat bizDataCompat;
        MainShootBizData mainShootBizData;
        MVDataConfigCompat mVDataConfigCompat3;
        BizDataCompat bizDataCompat2;
        MainShootBizData mainShootBizData2;
        String groupId;
        MVDataConfigCompat mVDataConfigCompat4;
        MVDataConfigCompat mVDataConfigCompat5;
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        IPixelPlasticService iPixelPlasticServicePixelPlasticService = execute.pixelPlasticService();
        Activity activity = (Activity) aLambdaS16S1400000_9.l1;
        String templateId = ((MVDataConfig) aLambdaS16S1400000_9.l4).getTemplateId();
        String str = "";
        if (templateId == null) {
            templateId = "";
        }
        boolean zAreEqual = Intrinsics.areEqual(((MVDataConfig) aLambdaS16S1400000_9.l4).isPicTemplate(), Boolean.TRUE);
        String shootWay = ((BizData) aLambdaS16S1400000_9.l2).getShootWay();
        if (shootWay == null) {
            shootWay = "default_composer_mv";
        }
        MVDataConfig mVDataConfig = (MVDataConfig) aLambdaS16S1400000_9.l4;
        if (mVDataConfig instanceof MVDataConfigCompat) {
            mVDataConfigCompat = (MVDataConfigCompat) mVDataConfig;
        } else {
            mVDataConfigCompat = null;
        }
        String str2 = "fast_cross_trigger";
        if ((mVDataConfigCompat == null || (enterFrom = mVDataConfigCompat.getAlbumPrevPage()) == null) && (enterFrom = ((BizData) aLambdaS16S1400000_9.l2).getEnterFrom()) == null) {
            enterFrom = "fast_cross_trigger";
        }
        MVDataConfig mVDataConfig2 = (MVDataConfig) aLambdaS16S1400000_9.l4;
        if (!(mVDataConfig2 instanceof MVDataConfigCompat) || (mVDataConfigCompat5 = (MVDataConfigCompat) mVDataConfig2) == null || (mvSource = mVDataConfigCompat5.getMvSource()) == null) {
            mvSource = PixelPlasticEnterFrom.PublishButton.INSTANCE;
        }
        MVDataConfig mVDataConfig3 = (MVDataConfig) aLambdaS16S1400000_9.l4;
        if (!(mVDataConfig3 instanceof MVDataConfigCompat) || (mVDataConfigCompat4 = (MVDataConfigCompat) mVDataConfig3) == null || (fromMvSource = mVDataConfigCompat4.getFromMvSource()) == null) {
            fromMvSource = PixelPlasticEnterFrom.PublishButton.INSTANCE;
        }
        String enterFrom2 = ((BizData) aLambdaS16S1400000_9.l2).getEnterFrom();
        if (enterFrom2 != null) {
            str2 = enterFrom2;
        }
        PixelPlasticPerformanceMob pixelPlasticPerformanceMob = new PixelPlasticPerformanceMob(System.currentTimeMillis(), 0L, 0L, 0L, false, 0L, false, 0, 0L, false, false, "", 0L, false, 0L, 0L, "", 0L, false, "", 0L, 0L, 0L, -1L);
        BizData bizData = (BizData) aLambdaS16S1400000_9.l2;
        if ((bizData instanceof BizDataCompat) && (bizDataCompat2 = (BizDataCompat) bizData) != null && (mainShootBizData2 = bizDataCompat2.getMainShootBizData()) != null && (groupId = mainShootBizData2.getGroupId()) != null) {
            str = groupId;
        }
        String plusIconType = null;
        String str3 = null;
        String dynamicTemplateTransitionPath = null;
        PixelPlasticExtra pixelPlasticExtra = new PixelPlasticExtra(str, null, null);
        MVDataConfig mVDataConfig4 = (MVDataConfig) aLambdaS16S1400000_9.l4;
        if ((mVDataConfig4 instanceof MVDataConfigCompat) && (mVDataConfigCompat3 = (MVDataConfigCompat) mVDataConfig4) != null) {
            mvDetailType = mVDataConfigCompat3.getMvDetailType();
        } else {
            mvDetailType = null;
        }
        BizData bizData2 = (BizData) aLambdaS16S1400000_9.l2;
        if ((bizData2 instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData2) != null && (mainShootBizData = bizDataCompat.getMainShootBizData()) != null) {
            plusIconType = mainShootBizData.getPlusIconType();
        }
        MVDataConfig mVDataConfig5 = (MVDataConfig) aLambdaS16S1400000_9.l4;
        if ((mVDataConfig5 instanceof MVDataConfigCompat) && mVDataConfig5 != null && (musicIdList = mVDataConfig5.getMusicIdList()) != null) {
            str3 = (String) CollectionsKt___CollectionsKt.getOrNull(musicIdList, 0);
        }
        MVDataConfig mVDataConfig6 = (MVDataConfig) aLambdaS16S1400000_9.l4;
        if ((mVDataConfig6 instanceof MVDataConfigCompat) && mVDataConfig6 != null && (numIsDynamicTemplate = mVDataConfig6.isDynamicTemplate()) != null) {
            iIntValue = numIsDynamicTemplate.intValue();
        } else {
            iIntValue = 0;
        }
        MVDataConfig mVDataConfig7 = (MVDataConfig) aLambdaS16S1400000_9.l4;
        if ((mVDataConfig7 instanceof MVDataConfigCompat) && mVDataConfig7 != null) {
            dynamicTemplateTransitionPath = mVDataConfig7.getDynamicTemplateTransitionPath();
        }
        PixelPlasticContextModel pixelPlasticContextModel = new PixelPlasticContextModel(shootWay, aLambdaS16S1400000_9.s0, enterFrom, mvSource, str2, mvDetailType, pixelPlasticPerformanceMob, pixelPlasticExtra, fromMvSource, null, null, plusIconType, str3, iIntValue, dynamicTemplateTransitionPath);
        HashMap map = (HashMap) aLambdaS16S1400000_9.l3;
        MVDataConfig mVDataConfig8 = (MVDataConfig) aLambdaS16S1400000_9.l4;
        if ((mVDataConfig8 instanceof MVDataConfigCompat) && (mVDataConfigCompat2 = (MVDataConfigCompat) mVDataConfig8) != null) {
            featuresParams = mVDataConfigCompat2.getFeaturesParams();
        } else {
            featuresParams = null;
        }
        IPixelPlasticService.DefaultImpls.launchToAlbum$default(iPixelPlasticServicePixelPlasticService, activity, templateId, zAreEqual, pixelPlasticContextModel, null, false, 0, map, featuresParams, 112, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS16S1400000_9(Activity activity, Activity activity2, MVDataConfig mVDataConfig, BizData bizData, String str, HashMap<String, Object> map) {
        super(1);
        this.$t = map;
        this.l1 = activity;
        this.l4 = activity2;
        this.l2 = mVDataConfig;
        this.s0 = bizData;
        this.l3 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS16S1400000_9(EditSlideEffectMobHelper editSlideEffectMobHelper, EditSlideEffectMobHelper editSlideEffectMobHelper2, Map<String, String> map, String str, List<Effect> list, List<Integer> list2) {
        super(1);
        this.$t = list2;
        this.l4 = editSlideEffectMobHelper;
        this.l1 = editSlideEffectMobHelper2;
        this.s0 = map;
        this.l3 = str;
        this.l2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS16S1400000_9(String str, String str2, AICreationTaskInfo aICreationTaskInfo, Function1<? super C0GQE, Unit> function1, C0GQE c0gqe, AwemeDraft awemeDraft) {
        super(1);
        this.$t = awemeDraft;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = aICreationTaskInfo;
        this.l4 = function1;
        this.l3 = c0gqe;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS16S1400000_9(String str, String str2, HalfMovieDetailFragment halfMovieDetailFragment, Map<String, Object> map, PixelPlasticEnterFrom pixelPlasticEnterFrom, HashMap<String, Object> map2) {
        super(1);
        this.$t = map2;
        this.s0 = str;
        this.l4 = str2;
        this.l1 = halfMovieDetailFragment;
        this.l3 = map;
        this.l2 = pixelPlasticEnterFrom;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S1400000_9(AwemeDraft awemeDraft, RecordSegmentStickerModel recordSegmentStickerModel, String str, AIGCUGCLORAData aIGCUGCLORAData, EditPageSlideEffectMobModel editPageSlideEffectMobModel, int i) {
        super(1);
        this.$t = i;
        this.l1 = awemeDraft;
        this.l3 = recordSegmentStickerModel;
        this.s0 = str;
        this.l4 = aIGCUGCLORAData;
        this.l2 = editPageSlideEffectMobModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS16S1400000_9(UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent, UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent2, Effect effect, Function0<Unit> function0, C0GIP c0gip, String str) {
        super(1);
        this.$t = str;
        this.l4 = unifyAIGCEditTaskLogicComponent;
        this.l2 = unifyAIGCEditTaskLogicComponent2;
        this.l3 = effect;
        this.l1 = function0;
        this.s0 = c0gip;
    }
}
