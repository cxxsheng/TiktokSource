package com.ss.android.ugc.aweme.tools.infini.flow;

import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC383470Ety;
import X.InterfaceC422360GaV;
import X.InterfaceC680210QfQ;
import X.InterfaceC748860TIz;
import com.bytedance.als.LogicComponent;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.services.composer.AiPublishCoverInfo;
import com.ss.android.ugc.aweme.services.composer.GetCoverInfoCallBack;
import com.ss.android.ugc.aweme.services.composer.ISearchAiPublishService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.ComposerPassData;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.PassDataType;
import com.ss.android.ugc.aweme.services.composer.flow.result.AiSearchPublishModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creative.AISearchCoverModel;
import com.ss.ugc.aweme.creative.CoverImgModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.vivo.push.BuildConfig;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS422S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes11.dex */
public final class AISearchCustomCoverComponent extends LogicComponent<InterfaceC748860TIz> implements InterfaceC680210QfQ, InterfaceC748860TIz {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final Lazy d;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC748860TIz
    public final void cancelFetchCoverInfo() {
        ISearchAiPublishService iSearchAiPublishService = (ISearchAiPublishService) this.d.getValue();
        if (iSearchAiPublishService != null) {
            iSearchAiPublishService.cancelFetchCoverInfo();
        }
    }

    public final CreationData getCreationData() {
        return (CreationData) this.b.getValue(this, e[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        ISearchAiPublishService iSearchAiPublishService = (ISearchAiPublishService) this.d.getValue();
        if (iSearchAiPublishService != null) {
            iSearchAiPublishService.cancelFetchCoverInfo();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AISearchCustomCoverComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AISearchCustomCoverComponent.class, "AICoverPublishApi", "getAICoverPublishApi()Lcom/ss/android/ugc/aweme/tools/infini/flow/AISearchCustomCoverPublishApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        BizData bizData;
        AiSearchPublishModel aiSearchPublishModel;
        CoverImgModel coverImgModel;
        CoverImgModel coverImgModel2;
        BizDataCompat bizDataCompat;
        Map<PassDataType, ComposerPassData> composerPassData;
        super.onCreate();
        CreationData creationData = getCreationData();
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        Creation creation = creationData.getCreation();
        ComposerPassData composerPassData2 = null;
        if (creation != null) {
            bizData = creation.getBizData();
        } else {
            bizData = null;
        }
        if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null && (composerPassData = bizDataCompat.getComposerPassData()) != null) {
            composerPassData2 = composerPassData.get(PassDataType.AI_SEARCH_PUBLISH_MODEL);
        }
        if ((composerPassData2 instanceof AiSearchPublishModel) && (aiSearchPublishModel = (AiSearchPublishModel) composerPassData2) != null) {
            String preId = aiSearchPublishModel.getPreId();
            if (aiSearchPublishModel.getNeedCustomCover() && LoaderUtil.INSTANCE.isNotNullOrEmpty(preId)) {
                final long jCurrentTimeMillis = System.currentTimeMillis();
                PublishModel publishModel = getCreationData().getPublishModel();
                if (publishModel == null || publishModel.getCoverImgModel() == null) {
                    getCreationData().getPublishModel().setCoverImgModel(new CoverImgModel(null, null, null, null));
                }
                PublishModel publishModel2 = getCreationData().getPublishModel();
                if ((publishModel2 == null || (coverImgModel2 = publishModel2.getCoverImgModel()) == null || coverImgModel2.getAiSearchCoverModel() == null) && (coverImgModel = getCreationData().getPublishModel().getCoverImgModel()) != null) {
                    Boolean bool = Boolean.FALSE;
                    coverImgModel.setAiSearchCoverModel(new AISearchCoverModel(null, null, null, "AI搜文案", null, null, bool, null, null, null, bool, bool, null, null, bool, preId));
                }
                ISearchAiPublishService iSearchAiPublishService = (ISearchAiPublishService) this.d.getValue();
                if (iSearchAiPublishService != null) {
                    if (preId == null) {
                        preId = "";
                    }
                    iSearchAiPublishService.fetchCoverInfo(preId, new GetCoverInfoCallBack() { // from class: com.ss.android.ugc.aweme.tools.infini.flow.AISearchCustomCoverComponent.onCreate.1
                        @Override // com.ss.android.ugc.aweme.services.composer.GetCoverInfoCallBack
                        public final void onError(Exception e2) {
                            AISearchCoverModel aiSearchCoverModel;
                            Intrinsics.checkNotNullParameter(e2, "e");
                            CoverImgModel coverImgModel3 = this.getCreationData().getPublishModel().getCoverImgModel();
                            if (coverImgModel3 != null && (aiSearchCoverModel = coverImgModel3.getAiSearchCoverModel()) != null) {
                                aiSearchCoverModel.setErrMsg("读取封面失败");
                            }
                            System.currentTimeMillis();
                        }

                        @Override // com.ss.android.ugc.aweme.services.composer.GetCoverInfoCallBack
                        public final void onSuccess(AiPublishCoverInfo data) {
                            AISearchCoverModel aiSearchCoverModel;
                            Intrinsics.checkNotNullParameter(data, "data");
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            String str = null;
                            if (StringsKt__StringsJVMKt.equals$default(data.getErrorMsg(), "gen_failed", false, 2, null)) {
                                str = "服务端获取图片失败";
                            } else if (StringsKt__StringsJVMKt.equals$default(data.getErrorMsg(), "loading", false, 2, null)) {
                                str = "服务端生成图片未完成";
                            }
                            CoverImgModel coverImgModel3 = this.getCreationData().getPublishModel().getCoverImgModel();
                            if (coverImgModel3 != null && (aiSearchCoverModel = coverImgModel3.getAiSearchCoverModel()) != null) {
                                aiSearchCoverModel.setText(data.getQuery());
                                aiSearchCoverModel.setAiSearchCover(data.getCoverUrl());
                                aiSearchCoverModel.setAiSearchBackground(data.getBackgroundUrl());
                                aiSearchCoverModel.setEffectId(data.getEffectId());
                                aiSearchCoverModel.setTemplateId(data.getTemplateId());
                                aiSearchCoverModel.setFetchTime(Long.valueOf(jCurrentTimeMillis2));
                                aiSearchCoverModel.setServerGenCost(data.getCoverGenCost());
                                aiSearchCoverModel.setErrMsg(str);
                            }
                            if (LoaderUtil.INSTANCE.isNotNullOrEmpty(data.getCoverUrl())) {
                                AISearchCustomCoverComponent aISearchCustomCoverComponent = this;
                                InterfaceC422360GaV interfaceC422360GaV = (InterfaceC422360GaV) aISearchCustomCoverComponent.c.getValue(aISearchCustomCoverComponent, AISearchCustomCoverComponent.e[1]);
                                String coverUrl = data.getCoverUrl();
                                Intrinsics.checkNotNull(coverUrl);
                                interfaceC422360GaV.v10(coverUrl, data.getBackgroundUrl(), data.getEffectId(), AFLambdaS422S0000000_9.get$arr$(74));
                            }
                        }
                    });
                }
            }
        }
    }

    public AISearchCustomCoverComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, CreationData.class);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC422360GaV.class);
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(BuildConfig.VERSION_CODE));
    }
}
