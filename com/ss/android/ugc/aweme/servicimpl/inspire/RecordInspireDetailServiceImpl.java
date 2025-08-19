package com.ss.android.ugc.aweme.servicimpl.inspire;

import X.C0GHO;
import X.C0GJ5;
import X.C0GY0;
import X.C2227308hI;
import X.C2268221DjV;
import X.C2318591FiY;
import X.C418540GMn;
import X.C432630Gr4;
import X.C432640Gr5;
import X.C433100Grp;
import X.C500380Jd3;
import X.C699860RQn;
import X.InterfaceC765020Tsv;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.LongSparseArray;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback;
import com.bytedance.creationkit.jni.NPPreset;
import com.bytedance.creationkit.jni.ResourcePriorityStrategy;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.ImagePiplinePriority;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.DetailFeedService;
import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionFollowRecordType;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitUserModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.extensions.anim.DetailCoverScaleInVHStyle;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailDataEvent;
import com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.service.FeedComponentServiceImpl;
import com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService;
import com.ss.android.ugc.aweme.inspire.IRecordInspireListRepo;
import com.ss.android.ugc.aweme.inspire.InspireEffectEnterAlbumAction;
import com.ss.android.ugc.aweme.inspire.InspireLogicApi;
import com.ss.android.ugc.aweme.inspire.detail.extension.RecordInspireDetailAnimExtension;
import com.ss.android.ugc.aweme.inspire.detail.extension.RecordInspireDetailComponentExtension;
import com.ss.android.ugc.aweme.inspire.detail.extension.RecordInspireDetailDataExtension;
import com.ss.android.ugc.aweme.inspire.detail.extension.RecordInspireDetailMobExtension;
import com.ss.android.ugc.aweme.inspire.detail.extension.RecordInspireDetailUIExtension;
import com.ss.android.ugc.aweme.inspire.detail.model.RecordInspireDetailFeedMobParam;
import com.ss.android.ugc.aweme.inspire.detail.model.RecordInspireDetailFeedParam;
import com.ss.android.ugc.aweme.inspire.model.InspirationMaterialType;
import com.ss.android.ugc.aweme.inspire.model.InspireCategory;
import com.ss.android.ugc.aweme.inspire.model.MaterialDetail;
import com.ss.android.ugc.aweme.inspire.model.RecordInspireDetailParam;
import com.ss.android.ugc.aweme.inspire.model.RecordInspireKt;
import com.ss.android.ugc.aweme.material.IFamiliarVideoCutService;
import com.ss.android.ugc.aweme.material.service.FamiliarVideoCutServiceImpl;
import com.ss.android.ugc.aweme.mv.CutSameMobForOffline;
import com.ss.android.ugc.aweme.property.AICreationLoraSupportLivePhoto;
import com.ss.android.ugc.aweme.rv.ICategory;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.external.IAIGCLoraService;
import com.ss.android.ugc.aweme.services.external.ui.IRecordService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCMobData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.tools.cutsamemv.data.Category;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.CutsameDataItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.DataConvertKt;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import com.ss.android.ugc.aweme.tools.mvtemplate.MvServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import com.ss.ugc.aweme.AwemeAigcStruct;
import com.ss.ugc.aweme.creative.RecordInspireModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticContextModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticEnterFrom;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticExtra;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticPerformanceMob;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS0S4500000_9;
import kotlin.jvm.internal.ALambdaS16S3100000_9;
import kotlin.jvm.internal.ALambdaS21S0401000_9;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class RecordInspireDetailServiceImpl implements IRecordInspireDetailService {
    public IRecordInspireListRepo LIZ;
    public InspireLogicApi LIZIZ;
    public boolean LIZJ;
    public Pair<String, Bitmap> LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(569));

    @Override // com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService
    public final void LJJIIZI() {
        this.LJI = false;
    }

    @Override // com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService
    public final void clearCoverCache() {
        this.LIZLLL = null;
    }

    @Override // com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService
    public final void updateShootSame() {
        this.LJFF = true;
    }

    @Override // com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService
    public final boolean LJJIJIIJIL() {
        return this.LJI;
    }

    @Override // com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService
    public final IRecordInspireListRepo getInspireRepo() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService
    public final boolean isCollectionChanged() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService
    public final void backToInspire() {
        InspireLogicApi inspireLogicApi = this.LIZIZ;
        if (inspireLogicApi != null) {
            inspireLogicApi.backToInspire();
        }
    }

    @Override // com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService
    public final boolean isEnterDetail() {
        boolean z = this.LJFF;
        this.LJFF = false;
        return z;
    }

    @Override // com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService
    public final boolean isShootSame() {
        boolean z = this.LJ;
        this.LJ = false;
        return z;
    }

    @Override // com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService
    public final void updateInspireLogic(InspireLogicApi inspireLogicApi) {
        this.LIZIZ = inspireLogicApi;
    }

    @Override // com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService
    public final void updateInspireRepo(IRecordInspireListRepo iRecordInspireListRepo) {
        this.LIZ = iRecordInspireListRepo;
    }

    @Override // com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService
    public final void setCollectionChanged(boolean z) {
        this.LIZJ = z;
        this.LJI = true;
    }

    @Override // com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService
    public final Boolean LJJJIL(long j) {
        LongSparseArray<Boolean> longSparseArray = C433100Grp.LIZIZ;
        if (longSparseArray != null) {
            return longSparseArray.get(j);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService
    public final Effect findEffectById(String effectId) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        InspireLogicApi inspireLogicApi = this.LIZIZ;
        if (inspireLogicApi != null) {
            return inspireLogicApi.findEffectById(effectId);
        }
        return null;
    }

    public static boolean LJ(Effect effect) {
        if (!AigcUgcFusionMainConfig.LIZ() || effect == null || !C418540GMn.LJJIJIL(effect) || AigcUgcFusionFollowRecordType.LIZ() != 1) {
            return false;
        }
        return C418540GMn.LIZIZ(effect);
    }

    @Override // com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService
    public final Boolean LJJIL(String effectId) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Map<String, Boolean> map = C433100Grp.LIZ;
        if (map != null) {
            return (Boolean) ((LinkedHashMap) map).get(effectId);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService
    public final Bitmap getDetailCoverByAid(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Pair<String, Bitmap> pair = this.LIZLLL;
        if (pair != null && Intrinsics.areEqual(pair.getFirst(), aid) && !pair.getSecond().isRecycled()) {
            return pair.getSecond();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService
    public final Object findTemplateById(String templateId, boolean z) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        InspireLogicApi inspireLogicApi = this.LIZIZ;
        if (inspireLogicApi != null) {
            return inspireLogicApi.findTemplateById(templateId, z);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService
    public final void preloadDetailCover(UrlModel urlModel, final String str) {
        if (urlModel == null || str == null) {
            return;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
        lightenImageRequestBuilderLoad.callerId("RecordInspireFakeCover");
        lightenImageRequestBuilderLoad.LJJIIJZLJL = ImagePiplinePriority.HIGH;
        lightenImageRequestBuilderLoad.loadBitmap(new ImageLoadListener() { // from class: X.0Gdq
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCanceled() {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onProgress(float f) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                C1275970jCS.LIZ(bitmap);
                if (bitmap != null && !bitmap.isRecycled() && bitmap.getWidth() > 0 && bitmap.getHeight() > 0) {
                    this.a.LIZLLL = TuplesKt.to(str, bitmap);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService
    public final void preloadTemplateStruct(String templateId, boolean z) {
        InspireLogicApi inspireLogicApi;
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        InspireLogicApi inspireLogicApi2 = this.LIZIZ;
        if ((inspireLogicApi2 == null || inspireLogicApi2.findTemplateById(templateId, z) == null) && (inspireLogicApi = this.LIZIZ) != null) {
            inspireLogicApi.preloadTemplateStruct(CollectionsKt__CollectionsJVMKt.listOf(templateId), z);
        }
    }

    public static PixelPlasticContextModel LIZLLL(boolean z, RecordConfig recordConfig) {
        PixelPlasticEnterFrom pixelPlasticEnterFrom;
        PixelPlasticEnterFrom pixelPlasticEnterFrom2;
        String shootway = recordConfig.getShootway();
        if (shootway == null) {
            shootway = "inspire";
        }
        String creationId = recordConfig.getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        String shootPreviousPage = recordConfig.getShootPreviousPage();
        String str = "record_inspire_card";
        if (shootPreviousPage == null) {
            shootPreviousPage = "record_inspire_card";
        }
        if (z) {
            pixelPlasticEnterFrom = PixelPlasticEnterFrom.InspireRecommend.INSTANCE;
        } else {
            pixelPlasticEnterFrom = PixelPlasticEnterFrom.InspireOldTemplate.INSTANCE;
        }
        if (z) {
            pixelPlasticEnterFrom2 = PixelPlasticEnterFrom.InspireRecommend.INSTANCE;
        } else {
            pixelPlasticEnterFrom2 = PixelPlasticEnterFrom.InspireOldTemplate.INSTANCE;
        }
        String enterFrom = recordConfig.getEnterFrom();
        if (enterFrom != null) {
            str = enterFrom;
        }
        return new PixelPlasticContextModel(shootway, creationId, shootPreviousPage, pixelPlasticEnterFrom, str, null, new PixelPlasticPerformanceMob(System.currentTimeMillis(), 0L, 0L, 0L, false, 0L, false, 0, 0L, false, false, "", 0L, false, 0L, 0L, "", 0L, false, "", 0L, 0L, 0L, -1L), new PixelPlasticExtra("", null, null), pixelPlasticEnterFrom2, null, PixelPlasticEnterFrom.InspireRecommend.INSTANCE, null, null, 0, null);
    }

    public final void LIZ(boolean z, AiPortraitModelListResponse aiPortraitModelListResponse) {
        Class<? extends FragmentActivity> detailActivityClass;
        boolean z2;
        AiPortraitUserModelStruct modelInfoImpl;
        Integer remainingCreateTimesImpl;
        AiPortraitUserModelStruct modelInfoImpl2;
        Integer dailyRemainingCreateTimesImpl;
        AiPortraitModelStruct aiPortraitModelStructLJ;
        DetailFeedService detailFeedService = (DetailFeedService) this.LJII.getValue();
        if (detailFeedService != null && (detailActivityClass = detailFeedService.getDetailActivityClass()) != null) {
            boolean z3 = true;
            if (aiPortraitModelListResponse == null || C0GHO.LJ(aiPortraitModelListResponse) == null || (((aiPortraitModelStructLJ = C0GHO.LJ(aiPortraitModelListResponse)) != null && aiPortraitModelStructLJ.getTaskStatusImpl() == AiPortraitTaskStatusEnum.AiPortraitFailed.getValue()) || aiPortraitModelListResponse.getStatusCodeImpl() != 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (aiPortraitModelListResponse != null && (modelInfoImpl = aiPortraitModelListResponse.getModelInfoImpl()) != null && (remainingCreateTimesImpl = modelInfoImpl.getRemainingCreateTimesImpl()) != null && remainingCreateTimesImpl.intValue() > 0 && aiPortraitModelListResponse != null && (modelInfoImpl2 = aiPortraitModelListResponse.getModelInfoImpl()) != null && (dailyRemainingCreateTimesImpl = modelInfoImpl2.getDailyRemainingCreateTimesImpl()) != null && dailyRemainingCreateTimesImpl.intValue() > 0) {
                z3 = false;
            }
            if (z && z2 && z3) {
                return;
            }
            Iterator it = ArrayIteratorKt.iterator(ActivityStack.getActivityStack());
            while (it.hasNext()) {
                Activity activity = (Activity) it.next();
                if (Intrinsics.areEqual(activity.getClass(), detailActivityClass)) {
                    activity.finish();
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList] */
    @Override // com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService
    public final void openInspireDetail(Context context, RecordInspireDetailParam param) {
        String aid;
        ?? EmptyList;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        this.LJFF = true;
        RecordInspireDetailFeedParam recordInspireDetailFeedParam = new RecordInspireDetailFeedParam(param.getCategory(), C0GY0.LIZJ(param.getDataList()), param.LJI, new RecordInspireDetailFeedMobParam(param.getAiEnterFrom(), param.LJIIIIZZ, param.LJIIIZ), param.LJIIJ, param.LJIIJJI);
        int i = param.LIZJ;
        if (i >= 0 && i < recordInspireDetailFeedParam.getDataList().size()) {
            recordInspireDetailFeedParam.setInitIndex(param.LIZJ);
        }
        Aweme selectedAweme = param.getSelectedAweme();
        if (selectedAweme != null) {
            aid = selectedAweme.getAid();
        } else {
            aid = null;
        }
        recordInspireDetailFeedParam.setAid(aid);
        DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
        detailFeedRouterBuildRoute.feedParam(recordInspireDetailFeedParam);
        List<MaterialDetail> dataList = param.getDataList();
        if (dataList != null && !dataList.isEmpty()) {
            List<MaterialDetail> dataList2 = param.getDataList();
            EmptyList = new ArrayList();
            for (MaterialDetail materialDetail : dataList2) {
                Aweme awemeLIZLLL = RecordInspireKt.LIZLLL(materialDetail);
                if (awemeLIZLLL != null || (awemeLIZLLL = RecordInspireKt.fakeAweme(materialDetail)) != null) {
                    EmptyList.add(awemeLIZLLL);
                }
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        detailFeedRouterBuildRoute.dataExtension(RecordInspireDetailDataExtension.class, EmptyList);
        detailFeedRouterBuildRoute.uiExtension(RecordInspireDetailUIExtension.class);
        detailFeedRouterBuildRoute.componentExtension(RecordInspireDetailComponentExtension.class);
        detailFeedRouterBuildRoute.mobExtension(RecordInspireDetailMobExtension.class);
        detailFeedRouterBuildRoute.animExtension(RecordInspireDetailAnimExtension.class);
        detailFeedRouterBuildRoute.addDetailPageReporter("RecordInspire", null, null);
        final Function1<Integer, Unit> exitDetailCallback = param.getExitDetailCallback();
        if (exitDetailCallback != null) {
            detailFeedRouterBuildRoute.listener(new IDetailFeedListener() { // from class: X.0M3H
                public List<? extends Aweme> a;

                @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
                public final void onExit() {
                    exitDetailCallback.invoke(-1);
                    this.a = null;
                }

                @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
                public final void LJLIIL(Aweme aweme) {
                    IDetailFeedListener.DefaultImpls.onFeedScroll(this, aweme);
                }

                @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
                public final void O1(DetailDataEvent event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    this.a = event.getData();
                }

                @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
                public final void LJIIJ(Aweme aweme) {
                    int iIndexOf;
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Function1<Integer, Unit> function1 = exitDetailCallback;
                    List<? extends Aweme> list = this.a;
                    if (list != null) {
                        iIndexOf = list.indexOf(aweme);
                    } else {
                        iIndexOf = -1;
                    }
                    function1.invoke(Integer.valueOf(iIndexOf));
                    this.a = null;
                }
            }, null);
        }
        if (param.getSelectedAweme() != null && param.getSelectedCoverView() != null && param.getSelectedCoverUrlModel() != null) {
            View selectedCoverView = param.getSelectedCoverView();
            Intrinsics.checkNotNull(selectedCoverView);
            UrlModel selectedCoverUrlModel = param.getSelectedCoverUrlModel();
            Intrinsics.checkNotNull(selectedCoverUrlModel);
            Aweme selectedAweme2 = param.getSelectedAweme();
            Intrinsics.checkNotNull(selectedAweme2);
            String aid2 = selectedAweme2.getAid();
            if (aid2 == null) {
                aid2 = "";
            }
            detailFeedRouterBuildRoute.animConfig(new DetailCoverScaleInVHStyle(selectedCoverView, selectedCoverUrlModel, aid2));
        }
        detailFeedRouterBuildRoute.open();
    }

    @Override // com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService
    public final void LJJIIZ(Function1 onSuccess, String effectId, Function0 onError) {
        Effect effectFindEffectById;
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        InspireLogicApi inspireLogicApi = this.LIZIZ;
        if (inspireLogicApi != null && (effectFindEffectById = inspireLogicApi.findEffectById(effectId)) != null) {
            onSuccess.invoke(effectFindEffectById);
            return;
        }
        InspireLogicApi inspireLogicApi2 = this.LIZIZ;
        if (inspireLogicApi2 != null) {
            inspireLogicApi2.LJJIIZ(onSuccess, effectId, onError);
        }
    }

    @Override // com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService
    public final void LJJJI(final Function2 function2, final CKGenericTemplateModel ckGenericTemplate, final Function0 function0) {
        Intrinsics.checkNotNullParameter(ckGenericTemplate, "ckGenericTemplate");
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null) {
            interfaceC765020TsvLIZ.LJJJLZIJ();
            final AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
            if (appGenericTemplateService != null) {
                if (appGenericTemplateService.isGenericTemplateReady(new GenericTemplate(ckGenericTemplate))) {
                    if (function0 != null) {
                        function0.invoke();
                        return;
                    }
                    return;
                }
                appGenericTemplateService.LJIIIIZZ(new GenericTemplate(ckGenericTemplate), ResourcePriorityStrategy.InsertFrontOnly, new NPGenericTemplatePresetProcessCallback() { // from class: X.0GbT
                    @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
                    public final void onFailure(NPError nPError) {
                        Integer numValueOf;
                        super.onFailure(nPError);
                        Function2<Integer, String, Unit> function22 = function2;
                        if (function22 != null) {
                            String msg = null;
                            if (nPError != null) {
                                numValueOf = Integer.valueOf(nPError.getCode());
                                msg = nPError.getMsg();
                            } else {
                                numValueOf = null;
                            }
                            function22.invoke(numValueOf, msg);
                        }
                    }

                    @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
                    public final void onSuccess(NPPreset nPPreset) {
                        super.onSuccess(nPPreset);
                        appGenericTemplateService.LJIIJJI(ckGenericTemplate.getTemplate_id(), nPPreset);
                        Function0<Unit> function02 = function0;
                        if (function02 != null) {
                            function02.invoke();
                        }
                    }
                });
                return;
            }
        }
        if (function2 != null) {
            function2.invoke(null, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService
    public final void LJJJJIZL(String effectId, Function0<Unit> onSuccess, Function0<Unit> onFail) {
        InspireLogicApi inspireLogicApi;
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        InspireLogicApi inspireLogicApi2 = this.LIZIZ;
        if ((inspireLogicApi2 == null || inspireLogicApi2.findEffectById(effectId) == null) && (inspireLogicApi = this.LIZIZ) != null) {
            inspireLogicApi.LLIIIJ(CollectionsKt__CollectionsJVMKt.listOf(effectId), onSuccess, onFail);
        }
    }

    @Override // com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService
    public final void cutSameApp(TemplateResponseItem templateResponseItem, String str, String str2, Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (templateResponseItem == null) {
            return;
        }
        this.LJ = true;
        CutsameDataItem cutsameDataItem = null;
        if (templateResponseItem.getVideo() != null) {
            cutsameDataItem = DataConvertKt.toNewMvItem(templateResponseItem, 13, "").getCutsameDataItem();
        }
        IFamiliarVideoCutService iFamiliarVideoCutServiceLJIJJ = FamiliarVideoCutServiceImpl.LJIJJ();
        String strValueOf = String.valueOf(templateResponseItem.getId());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (cutsameDataItem != null) {
            Integer numValueOf = Integer.valueOf(cutsameDataItem.getFreePaidTemplate());
            if (numValueOf.intValue() != -1) {
                linkedHashMap.put("free_paid_template", String.valueOf(numValueOf.intValue()));
            }
        }
        iFamiliarVideoCutServiceLJIJJ.LJIIIIZZ(activity, strValueOf, str, linkedHashMap);
    }

    @Override // com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService
    public final void LJJIJIIJI(FragmentActivity activity, String effectId, String extra, String effectName, String enterFrom, AiPortraitModelListResponse aiPortraitModelListResponse) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(effectName, "effectName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aigcLoraService().shootMultiPortraitWithFriends(IAIGCLoraService.Business.IM_GROUP_CHAT, activity, effectId, extra, true, effectName, new IAIGCLoraService.MultiPortraitMobParam("click_template_button", "", "", C0GJ5.LIZ.intValue(), null, "ai_template"), aiPortraitModelListResponse);
    }

    @Override // com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService
    public final void LJJIJIL(final String str, final String str2, final Activity activity, final RecordConfig recordConfig, final ICategory iCategory, final String str3, final String str4) {
        final Effect effectFindEffectById;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(recordConfig, "recordConfig");
        if (str == null) {
            return;
        }
        this.LJ = true;
        InspireLogicApi inspireLogicApi = this.LIZIZ;
        if (inspireLogicApi != null) {
            effectFindEffectById = inspireLogicApi.findEffectById(str);
        } else {
            effectFindEffectById = null;
        }
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).asyncService("RecordInspire", new IExternalService.ServiceLoadCallback() { // from class: X.0Gbf
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                InspireLogicApi inspireLogicApi2 = this.LIZ.LIZIZ;
                if (inspireLogicApi2 != null) {
                    inspireLogicApi2.LLJJIJI(str2, String.valueOf(InspirationMaterialType.ImageTemplate.getType()), str, iCategory, str3, str4);
                }
                service.uiService().recordService().startNoteImageTemplate(activity, effectFindEffectById, str, recordConfig);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService
    public final boolean LJJJJI(String str, ICategory iCategory, String str2, Context context, RecordConfig recordConfig, String str3, String str4) {
        Effect effectFindEffectById;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recordConfig, "recordConfig");
        if (str == null) {
            return false;
        }
        this.LJ = true;
        InspireLogicApi inspireLogicApi = this.LIZIZ;
        if (inspireLogicApi != null) {
            effectFindEffectById = inspireLogicApi.findEffectById(str);
            if (effectFindEffectById != null) {
                effectFindEffectById.setRecId(str2);
            }
        } else {
            effectFindEffectById = null;
        }
        InspireLogicApi inspireLogicApi2 = this.LIZIZ;
        if (inspireLogicApi2 == null) {
            return false;
        }
        return inspireLogicApi2.LLZZJLIL(str, iCategory, effectFindEffectById, str2, str3, str4);
    }

    @Override // com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService
    public final boolean LJJIZ(NewFaceStickerBean newFaceStickerBean, ICategory iCategory, String str, Context context, RecordConfig recordConfig, String str2, String str3) {
        String str4;
        Effect effectFindEffectById;
        InspireCategory inspireCategory;
        String name;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recordConfig, "recordConfig");
        if (newFaceStickerBean == null || (str4 = newFaceStickerBean.id) == null) {
            return false;
        }
        this.LJ = true;
        InspireLogicApi inspireLogicApi = this.LIZIZ;
        Integer numValueOf = null;
        if (inspireLogicApi != null) {
            effectFindEffectById = inspireLogicApi.findEffectById(str4);
            if (effectFindEffectById != null) {
                effectFindEffectById.setRecId(str);
            }
        } else {
            effectFindEffectById = null;
        }
        InspireLogicApi inspireLogicApi2 = this.LIZIZ;
        if (inspireLogicApi2 != null) {
            inspireLogicApi2.LLJJIJI(str, String.valueOf(InspirationMaterialType.Effect.getType()), str4, iCategory, str2, str3);
        }
        if (iCategory instanceof InspireCategory) {
            inspireCategory = (InspireCategory) iCategory;
        } else {
            inspireCategory = null;
        }
        Activity activity = (Activity) context;
        String strValueOf = String.valueOf(InspirationMaterialType.Effect.getType());
        if (inspireCategory != null) {
            name = inspireCategory.getName();
        } else {
            name = null;
        }
        RecordInspireModel recordInspireModel = new RecordInspireModel(str, strValueOf, str4, name, str2, str3);
        if (inspireCategory != null) {
            numValueOf = Integer.valueOf(inspireCategory.getId());
        }
        return new InspireEffectEnterAlbumAction(activity, recordConfig, recordInspireModel, effectFindEffectById, numValueOf).LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0154  */
    @Override // com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJL(java.lang.String r26, java.lang.String r27, java.lang.String r28, android.app.Activity r29, com.ss.android.ugc.aweme.services.external.ui.RecordConfig r30, com.ss.android.ugc.aweme.rv.ICategory r31, java.lang.String r32, java.lang.String r33) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.inspire.RecordInspireDetailServiceImpl.LJJIJL(java.lang.String, java.lang.String, java.lang.String, android.app.Activity, com.ss.android.ugc.aweme.services.external.ui.RecordConfig, com.ss.android.ugc.aweme.rv.ICategory, java.lang.String, java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService
    public final void LJJJJ(TemplateResponseItem templateResponseItem, String str, String str2, Activity activity, RecordConfig recordConfig, ICategory iCategory, int i, int i2, String str3, String str4) {
        String string;
        NewMvItem newMvItem;
        CutsameDataItem cutsameDataItem;
        CutsameDataItem cutsameDataItem2;
        String extra;
        InspireCategory inspireCategory;
        String strValueOf;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(recordConfig, "recordConfig");
        if (templateResponseItem != null && (string = Long.valueOf(templateResponseItem.getId()).toString()) != null) {
            this.LJ = true;
            String name = null;
            if (templateResponseItem.getVideo() != null && (newMvItem = DataConvertKt.toNewMvItem(templateResponseItem, i2, "")) != null && (cutsameDataItem = newMvItem.getCutsameDataItem()) != null && cutsameDataItem.isValidForNLETemplate() && (cutsameDataItem2 = newMvItem.getCutsameDataItem()) != null && (extra = cutsameDataItem2.getExtra()) != null && StringsKt__StringsKt.contains$default((CharSequence) extra, (CharSequence) "fragments", false, 2, (Object) null)) {
                if ((iCategory instanceof InspireCategory) && (inspireCategory = (InspireCategory) iCategory) != null) {
                    Category category = new Category(inspireCategory.getId(), inspireCategory.getName(), 1, Boolean.FALSE, Boolean.FALSE);
                    if (str == null) {
                        strValueOf = String.valueOf(InspirationMaterialType.VideoTemplateVimo.getType());
                    } else {
                        strValueOf = str;
                    }
                    InspireCategory inspireCategory2 = (InspireCategory) iCategory;
                    if (inspireCategory2 != null) {
                        name = inspireCategory2.getName();
                    }
                    RecordInspireModel recordInspireModel = new RecordInspireModel(str2, strValueOf, string, name, str3, str4);
                    if (C432630Gr4.LIZIZ == null) {
                        CameraComponentModel cameraComponentModel = new CameraComponentModel();
                        ShortVideoContext shortVideoContext = new ShortVideoContext(cameraComponentModel);
                        String creationId = recordConfig.getCreationId();
                        if (creationId == null) {
                            creationId = UUID.randomUUID().toString();
                            Intrinsics.checkNotNullExpressionValue(creationId, "toString(...)");
                        }
                        shortVideoContext.LJJJJZI(creationId);
                        EditReportModel editReportModel = new EditReportModel();
                        editReportModel.setShootWay(recordConfig.getShootway());
                        editReportModel.setContentType(recordConfig.getContentType());
                        editReportModel.setCreativeRecommendmobModel(C2318591FiY.LIZIZ());
                        shortVideoContext.f12357Y = editReportModel;
                        cameraComponentModel.I = shortVideoContext.F;
                        C432630Gr4.LIZJ(new MvServiceImpl(shortVideoContext));
                    }
                    Keva keva = C432640Gr5.LIZ;
                    C432640Gr5.LIZ(activity, newMvItem, new ALambdaS21S0401000_9(activity, newMvItem, category, i, recordInspireModel, 5), AFLambdaS305S0000000_9.get$arr$(526));
                } else {
                    return;
                }
            } else {
                FeedComponentServiceImpl.LIZ().LJIIIIZZ().startRecordMovie(activity, string, i2, i2, recordConfig);
            }
            CutSameMobForOffline.LIZ(new ALambdaS16S3100000_9(recordConfig, string, str2, str, 1));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x011b  */
    @Override // com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJ(java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, android.app.Activity r26, com.ss.android.ugc.aweme.services.external.ui.RecordConfig r27, java.lang.String r28, com.ss.android.ugc.aweme.rv.ICategory r29, java.lang.String r30, java.lang.String r31, java.lang.String r32) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.inspire.RecordInspireDetailServiceImpl.LJJIJ(java.lang.String, java.lang.String, java.lang.String, java.lang.String, android.app.Activity, com.ss.android.ugc.aweme.services.external.ui.RecordConfig, java.lang.String, com.ss.android.ugc.aweme.rv.ICategory, java.lang.String, java.lang.String, java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService
    public final boolean LJJIJLIJ(final NewFaceStickerBean newFaceStickerBean, final ICategory iCategory, final String str, final Activity activity, final RecordConfig recordConfig, final String aiEntrance, final String aiEnterFrom, final String aiCreatePage, final Aweme aweme, final AiPortraitModelListResponse aiPortraitModelListResponse, final String str2, final String str3, final String str4, final boolean z) {
        final String str5;
        Effect effectFindEffectById;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(recordConfig, "recordConfig");
        Intrinsics.checkNotNullParameter(aiEntrance, "aiEntrance");
        Intrinsics.checkNotNullParameter(aiEnterFrom, "aiEnterFrom");
        Intrinsics.checkNotNullParameter(aiCreatePage, "aiCreatePage");
        if (newFaceStickerBean != null && (str5 = newFaceStickerBean.id) != null) {
            InspireLogicApi inspireLogicApi = this.LIZIZ;
            if (inspireLogicApi != null && (effectFindEffectById = inspireLogicApi.findEffectById(str5)) != null) {
                return LIZIZ(this, iCategory, str, activity, recordConfig, str3, str4, z, aweme, aiCreatePage, aiEntrance, str2, aiPortraitModelListResponse, aiEnterFrom, newFaceStickerBean, effectFindEffectById);
            }
            InspireLogicApi inspireLogicApi2 = this.LIZIZ;
            if (inspireLogicApi2 != null) {
                inspireLogicApi2.LJJIIZ(new Function1<Effect, Unit>() { // from class: com.ss.android.ugc.aweme.servicimpl.inspire.RecordInspireDetailServiceImpl$effectAIGCShootSame$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Effect effect) {
                        Effect downloadedEffect = effect;
                        Intrinsics.checkNotNullParameter(downloadedEffect, "downloadedEffect");
                        InspireLogicApi inspireLogicApi3 = this.this$0.LIZIZ;
                        if (inspireLogicApi3 != null) {
                            inspireLogicApi3.LJJLIIIJILLIZJL(downloadedEffect, str5);
                        }
                        RecordInspireDetailServiceImpl.LIZIZ(this.this$0, iCategory, str, activity, recordConfig, str3, str4, z, aweme, aiCreatePage, aiEntrance, str2, aiPortraitModelListResponse, aiEnterFrom, newFaceStickerBean, downloadedEffect);
                        this.this$0.LIZ(false, aiPortraitModelListResponse);
                        return Unit.INSTANCE;
                    }
                }, str5, new ALambdaS0S4500000_9(this, str5, iCategory, str, activity, recordConfig, str3, str4, aiPortraitModelListResponse, 0));
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService
    public final boolean LJJJ(final NewFaceStickerBean newFaceStickerBean, final ICategory iCategory, final String str, final Activity activity, final RecordConfig recordConfig, final boolean z, final String aiEntrance, final String aiEnterFrom, final String aiCreatePage, final Aweme aweme, final AiPortraitModelListResponse aiPortraitModelListResponse, final String str2, final List<String> loraInspireCoverUrl, final String str3, final String str4) {
        final String str5;
        Effect effectFindEffectById;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(recordConfig, "recordConfig");
        Intrinsics.checkNotNullParameter(aiEntrance, "aiEntrance");
        Intrinsics.checkNotNullParameter(aiEnterFrom, "aiEnterFrom");
        Intrinsics.checkNotNullParameter(aiCreatePage, "aiCreatePage");
        Intrinsics.checkNotNullParameter(loraInspireCoverUrl, "loraInspireCoverUrl");
        if (newFaceStickerBean == null || (str5 = newFaceStickerBean.id) == null) {
            return false;
        }
        InspireLogicApi inspireLogicApi = this.LIZIZ;
        if (inspireLogicApi != null && (effectFindEffectById = inspireLogicApi.findEffectById(str5)) != null) {
            if (C418540GMn.LJJJIL(effectFindEffectById)) {
                LIZJ(this, aiPortraitModelListResponse, z, iCategory, str, aweme, newFaceStickerBean, activity, recordConfig, aiCreatePage, aiEntrance, str2, aiEnterFrom, str3, str4, loraInspireCoverUrl, effectFindEffectById);
                return false;
            }
            return LJJJJI(str5, iCategory, str, activity, recordConfig, str3, str4);
        }
        InspireLogicApi inspireLogicApi2 = this.LIZIZ;
        if (inspireLogicApi2 != null) {
            inspireLogicApi2.LJJIIZ(new Function1<Effect, Unit>() { // from class: com.ss.android.ugc.aweme.servicimpl.inspire.RecordInspireDetailServiceImpl$effectAILoraUgcShootSame$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Effect effect) {
                    Effect downloadedEffect = effect;
                    Intrinsics.checkNotNullParameter(downloadedEffect, "downloadedEffect");
                    InspireLogicApi inspireLogicApi3 = this.this$0.LIZIZ;
                    if (inspireLogicApi3 != null) {
                        inspireLogicApi3.LJJLIIIJILLIZJL(downloadedEffect, str5);
                    }
                    if (C418540GMn.LJJJIL(downloadedEffect)) {
                        RecordInspireDetailServiceImpl.LIZJ(this.this$0, aiPortraitModelListResponse, z, iCategory, str, aweme, newFaceStickerBean, activity, recordConfig, aiCreatePage, aiEntrance, str2, aiEnterFrom, str3, str4, loraInspireCoverUrl, downloadedEffect);
                    } else {
                        this.this$0.LJJJJI(str5, iCategory, str, activity, recordConfig, str3, str4);
                    }
                    this.this$0.LIZ(true, aiPortraitModelListResponse);
                    return Unit.INSTANCE;
                }
            }, str5, new ALambdaS0S4500000_9(this, str5, iCategory, str, activity, recordConfig, str3, str4, aiPortraitModelListResponse, 1));
        }
        return false;
    }

    public static final boolean LIZIZ(final RecordInspireDetailServiceImpl recordInspireDetailServiceImpl, final ICategory iCategory, final String str, final Activity activity, final RecordConfig recordConfig, final String str2, final String str3, final boolean z, final Aweme aweme, final String str4, final String str5, final String str6, final AiPortraitModelListResponse aiPortraitModelListResponse, final String str7, final NewFaceStickerBean newFaceStickerBean, final Effect effect) {
        String extra;
        String extra2;
        String effectId = null;
        if (effect != null) {
            extra = effect.getExtra();
        } else {
            extra = null;
        }
        if (C699860RQn.LIZJ(extra, "isAI", false)) {
            recordInspireDetailServiceImpl.LJ = true;
            if (effect != null) {
                extra2 = effect.getExtra();
            } else {
                extra2 = null;
            }
            final String strLJII = C699860RQn.LJII(extra2, "aigc_type");
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).asyncService("RecordInspire", new IExternalService.ServiceLoadCallback() { // from class: X.0Gbb
                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onDismiss() {
                    IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
                }

                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onFailed() {
                    IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
                }

                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onOK() {
                    IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
                }

                /* JADX WARN: Removed duplicated region for block: B:94:0x0298  */
                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onLoad(com.ss.android.ugc.aweme.services.AsyncAVService r93, long r94) {
                    /*
                        Method dump skipped, instructions count: 682
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C423040Gbb.onLoad(com.ss.android.ugc.aweme.services.AsyncAVService, long):void");
                }
            });
            return false;
        }
        if (effect != null) {
            effectId = effect.getEffectId();
        }
        return recordInspireDetailServiceImpl.LJJJJI(effectId, iCategory, str, activity, recordConfig, str2, str3);
    }

    public static final void LIZJ(RecordInspireDetailServiceImpl recordInspireDetailServiceImpl, AiPortraitModelListResponse aiPortraitModelListResponse, boolean z, final ICategory iCategory, final String str, final Aweme aweme, final NewFaceStickerBean newFaceStickerBean, final Activity activity, final RecordConfig recordConfig, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final List<String> list, final Effect effect) {
        final AiProfileModelResponse aiProfileModelResponseP0;
        AIGCUgcFusionToolsData.Flow flow;
        final boolean z2;
        final AiPortraitModelListResponse aiPortraitModelListResponseLLJJIJIIJIL = aiPortraitModelListResponse;
        recordInspireDetailServiceImpl.LJ = true;
        final String strLJII = C699860RQn.LJII(effect.getExtra(), "aigc_type");
        InspireLogicApi inspireLogicApi = recordInspireDetailServiceImpl.LIZIZ;
        if (inspireLogicApi != null) {
            aiProfileModelResponseP0 = inspireLogicApi.p0();
        } else {
            aiProfileModelResponseP0 = null;
        }
        if (aiPortraitModelListResponseLLJJIJIIJIL == null) {
            InspireLogicApi inspireLogicApi2 = recordInspireDetailServiceImpl.LIZIZ;
            if (inspireLogicApi2 != null) {
                aiPortraitModelListResponseLLJJIJIIJIL = inspireLogicApi2.LLJJIJIIJIL();
            } else {
                aiPortraitModelListResponseLLJJIJIIJIL = null;
            }
        }
        if (z && AigcUgcFusionFollowRecordType.LIZ() != 0) {
            flow = AIGCUgcFusionToolsData.Flow.TO_TOOLS;
        } else {
            flow = null;
        }
        final AIGCUgcFusionToolsData aIGCUgcFusionToolsDataLJJJZ = C418540GMn.LJJJZ(effect, flow, AIGCUgcFusionToolsData.ContentType.Portrait);
        if (!z && !LJ(effect)) {
            z2 = false;
        } else {
            z2 = true;
        }
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).asyncService("RecordInspire", new IExternalService.ServiceLoadCallback() { // from class: X.0Gba
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                InspireCategory inspireCategory;
                Map mapMapOf;
                String str8;
                String str9;
                String name;
                AiPortraitModelStruct model;
                AwemeAigcStruct awemeAigcStruct;
                String strLJII2;
                AwemeAigcStruct awemeAigcStruct2;
                Intrinsics.checkNotNullParameter(service, "service");
                ICategory iCategory2 = iCategory;
                String name2 = null;
                if (iCategory2 instanceof InspireCategory) {
                    inspireCategory = (InspireCategory) iCategory2;
                } else {
                    inspireCategory = null;
                }
                boolean z3 = true;
                if (inspireCategory != null) {
                    mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("extra_inspire_category_id", String.valueOf(inspireCategory.getId())), TuplesKt.to("extra_inspire_category_name", inspireCategory.getName()));
                } else {
                    mapMapOf = null;
                }
                effect.setRecId(str);
                Aweme aweme2 = aweme;
                if (aweme2 != null && (awemeAigcStruct2 = aweme2.aigcInfo) != null) {
                    str8 = awemeAigcStruct2.extra;
                } else {
                    str8 = null;
                }
                NewFaceStickerBean newFaceStickerBean2 = newFaceStickerBean;
                if (IExternalService.Companion.getOrDefault().abTestService().isAIGCSupportLivePhoto() && newFaceStickerBean2 != null && (strLJII2 = C699860RQn.LJII(newFaceStickerBean2.extra, "lora_resource_type")) != null) {
                    NewFaceStickerBean newFaceStickerBean3 = newFaceStickerBean;
                    if ((strLJII2.length() != 0 || (newFaceStickerBean3 != null && (strLJII2 = C699860RQn.LJII(newFaceStickerBean3.extra, "resource_type")) != null)) && strLJII2.length() == 0) {
                        AigcMediaEnum.Image.getValue();
                    }
                }
                if (str8 != null) {
                    try {
                        if (AICreationLoraSupportLivePhoto.LIZ()) {
                            new JSONObject(str8).optString("lora_resource_type", AigcMediaEnum.Image.getValue());
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.ins1.RecordInspireDetailServiceImpl$effectAILoraUgcShootSame$jumpToLoraUgc$1", "olo", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                Aweme aweme3 = aweme;
                if (aweme3 != null && (awemeAigcStruct = aweme3.aigcInfo) != null) {
                    str9 = awemeAigcStruct.extra;
                } else {
                    str9 = null;
                }
                String strLJIIJJI = C418540GMn.LJIIJJI(effect, str9);
                IRecordService iRecordServiceRecordService = service.uiService().recordService();
                Activity activity2 = activity;
                IRecordService iRecordServiceRecordService2 = service.uiService().recordService();
                String enterFrom = recordConfig.getEnterFrom();
                Intrinsics.checkNotNull(enterFrom);
                String shootway = recordConfig.getShootway();
                Intrinsics.checkNotNull(shootway);
                String shootEnterFrom = recordConfig.getShootEnterFrom();
                Intrinsics.checkNotNull(shootEnterFrom);
                Creation creationBuildCreationForAIGC$default = IRecordService.DefaultImpls.buildCreationForAIGC$default(iRecordServiceRecordService2, enterFrom, shootway, shootEnterFrom, recordConfig.getShootPreviousPage(), recordConfig.getPlusIconType(), recordConfig.getActivityVideoType(), recordConfig.getActivityExtraJsonContent(), recordConfig.getActivityMobJsonContent(), null, null, null, null, null, 7936, null);
                String effectId = effect.getEffectId();
                ArrayList arrayList = new ArrayList();
                String musicId = recordConfig.getMusicId();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("prop_inspiration_");
                if (inspireCategory != null) {
                    name = inspireCategory.getName();
                } else {
                    name = null;
                }
                sb.append(name);
                AIGCMobData aIGCMobData = new AIGCMobData(null, StringBuilderCache.release(sb), null, str2, null);
                LoraUgcPrompt loraUgcPromptLJJIIZI = C418540GMn.LJJIIZI(effect);
                AiProfileModelResponse aiProfileModelResponse = aiProfileModelResponseP0;
                if (aiProfileModelResponse == null || (model = aiProfileModelResponse.getModel()) == null || model.getTaskStatusImpl() != AiPortraitTaskStatusEnum.AiPortraitFinished.getValue()) {
                    z3 = false;
                }
                AIGCUGCLORAData aIGCUGCLORAData = new AIGCUGCLORAData(Boolean.TRUE, Boolean.FALSE, loraUgcPromptLJJIIZI, null, null, null, null, null, null, null, null, null, null, null, -1, null, null, null, null, Boolean.valueOf(z3), null, null, null, null, null, null, null, null);
                String strLJJIFFI = C418540GMn.LJJIFFI(effect);
                if (strLJJIFFI == null) {
                    strLJJIFFI = C418540GMn.LJJIFFI(effect);
                }
                Effect effect2 = effect;
                String str10 = str3;
                AICreationModel aICreationModel = new AICreationModel(true, effect2, effectId, arrayList, null, str10, str4, "aicreation_record_enter_from_inspire", musicId, null, aIGCMobData, strLJII, null, null, mapMapOf, null, null, aIGCUGCLORAData, str10, aiProfileModelResponseP0, aiPortraitModelListResponseLLJJIJIIJIL, null, null, null, null, null, null, strLJJIFFI, null, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), strLJIIJJI, null, null, null, null, aIGCUgcFusionToolsDataLJJJZ);
                String str11 = str5;
                String str12 = str;
                String strValueOf = String.valueOf(InspirationMaterialType.AigcEffect.getType());
                String effectId2 = effect.getEffectId();
                ICategory iCategory3 = iCategory;
                if (iCategory3 != null) {
                    name2 = iCategory3.getName();
                }
                IRecordService.DefaultImpls.startAICreationPage$default(iRecordServiceRecordService, activity2, creationBuildCreationForAIGC$default, aICreationModel, str11, new RecordInspireModel(str12, strValueOf, effectId2, name2, str6, str7), false, z2, aweme, null, list, null, null, 3360, null);
            }
        });
    }
}
