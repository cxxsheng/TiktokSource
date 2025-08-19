package kotlin.jvm.internal;

import X.C405450FoK;
import X.C432050Gq8;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendData;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendList;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCBusinessMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCCoreMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcSceneMobEnum;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcSourceMobEnum;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcTypeMobEnum;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.model.CreationParamsConfig;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateFetcherRequest;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.teen.host.utils.TeenPluginUtils;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.task.service.AigcUgcFusionServiceTaskBizImpl;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideGenericTemplateComponent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;

/* loaded from: classes2.dex */
public class ALambdaS20S0310000_9 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS20S0310000_9 aLambdaS20S0310000_9, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setBizData(CreationDslKt.bizData(new ALambdaS20S0310000_9(aLambdaS20S0310000_9.z3, (boolean) aLambdaS20S0310000_9.l2, (Uri) aLambdaS20S0310000_9.l1, (Set<String>) aLambdaS20S0310000_9.l0, (CreationParamsConfig) 0)));
        creation.setCamera(CreationDslKt.camera(new ALambdaS482S0200000_9((Set) aLambdaS20S0310000_9.l1, (Set<String>) aLambdaS20S0310000_9.l2, (Uri) 105)));
        creation.setPublish(CreationDslKt.publish(new ALambdaS485S0200000_12((Set) aLambdaS20S0310000_9.l1, (Set<String>) aLambdaS20S0310000_9.l2, (Uri) 283)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS20S0310000_9 aLambdaS20S0310000_9, Object obj) {
        Function3 function3;
        int i;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Lazy lazy = TeenPluginUtils.LIZ;
        int installedVersion = TeenPluginUtils.LIZ().getInstalledVersion("com.ss.android.ugc.aweme.teen");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryInstallTeenPlugin onSuccess isInstallAfter = ");
        sb.append(zBooleanValue);
        sb.append(" version = ");
        sb.append(installedVersion);
        sb.append(" isTimeOut = ");
        sb.append(((Ref.BooleanRef) aLambdaS20S0310000_9.l1).element);
        C405450FoK.LIZ(4, "TeenPluginUtils", StringBuilderCache.release(sb));
        Runnable runnable = (Runnable) ((Ref.ObjectRef) aLambdaS20S0310000_9.l2).element;
        if (runnable != null) {
            QmiHandler.removeCallbacks2(TeenPluginUtils.LIZIZ, runnable);
        }
        if (!((Ref.BooleanRef) aLambdaS20S0310000_9.l1).element && (function3 = (Function3) aLambdaS20S0310000_9.l0) != null) {
            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
            if (zBooleanValue) {
                i = 0;
            } else {
                i = -19992223;
            }
            function3.invoke(boolValueOf, Integer.valueOf(i), Boolean.valueOf(!aLambdaS20S0310000_9.z3));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS20S0310000_9 aLambdaS20S0310000_9, Object obj) {
        int i;
        Object aigcGenerateResourceType;
        AigcSceneMobEnum aigcSceneMobEnum;
        AigcTypeMobEnum aigcTypeMobEnum;
        AIGCMobParams setAIGCMobParams = (AIGCMobParams) obj;
        Intrinsics.checkNotNullParameter(setAIGCMobParams, "$this$setAIGCMobParams");
        AIGCCoreMobParams coreMobParams = setAIGCMobParams.getCoreMobParams();
        boolean z = aLambdaS20S0310000_9.z3;
        List list = (List) aLambdaS20S0310000_9.l1;
        if (coreMobParams.getAigcSource() == null) {
            coreMobParams.setAigcSource(AigcSourceMobEnum.DyUgc);
        }
        int size = 0;
        if (coreMobParams.getAigcType() == null) {
            if (z) {
                if (list != null && !list.isEmpty()) {
                    aigcTypeMobEnum = AigcTypeMobEnum.AILoraUgcRef;
                } else {
                    aigcTypeMobEnum = AigcTypeMobEnum.AILoraUgc;
                }
            } else {
                aigcTypeMobEnum = AigcTypeMobEnum.AIEffectUGC;
            }
            coreMobParams.setAigcType(aigcTypeMobEnum);
        }
        if (coreMobParams.getAigcScene() == null) {
            if (z) {
                aigcSceneMobEnum = AigcSceneMobEnum.AIPortrait;
            } else {
                aigcSceneMobEnum = AigcSceneMobEnum.AIEffectUGC;
            }
            coreMobParams.setAigcScene(aigcSceneMobEnum);
        }
        AIGCBusinessMobParams businessMobParams = setAIGCMobParams.getBusinessMobParams();
        List list2 = (List) aLambdaS20S0310000_9.l1;
        AIGCUgcFusionToolsData.ContentType contentType = (AIGCUgcFusionToolsData.ContentType) aLambdaS20S0310000_9.l0;
        AigcUgcFusionServiceTaskBizImpl aigcUgcFusionServiceTaskBizImpl = (AigcUgcFusionServiceTaskBizImpl) aLambdaS20S0310000_9.l2;
        if (list2 == null || ((list2 instanceof Collection) && list2.isEmpty())) {
            i = 0;
        } else {
            Iterator it = list2.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((AigcRefImageResource) it.next()).getType() == AigcRefImageResource.Type.Local && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        businessMobParams.setUploadMediaCnt(i);
        businessMobParams.setClientStartTime(System.currentTimeMillis());
        Iterator<AigcMediaEnum> it2 = AigcMediaEnum.getEntries().iterator();
        while (true) {
            aigcGenerateResourceType = null;
            if (!it2.hasNext()) {
                break;
            }
            AigcMediaEnum next = it2.next();
            String value = next.getValue();
            AICreationEditModel aiCreationEditModel = aigcUgcFusionServiceTaskBizImpl.LIZ().getAiCreationEditModel();
            if (aiCreationEditModel != null) {
                aigcGenerateResourceType = aiCreationEditModel.getAigcGenerateResourceType();
            }
            if (Intrinsics.areEqual(value, aigcGenerateResourceType)) {
                aigcGenerateResourceType = next;
                break;
            }
        }
        businessMobParams.setAigcMediaEnum((AigcMediaEnum) aigcGenerateResourceType);
        businessMobParams.setInputMediaEnum(Integer.valueOf(contentType.getValue()));
        if (list2 != null) {
            size = list2.size();
        }
        businessMobParams.setRefImageCnt(size);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS20S0310000_9 aLambdaS20S0310000_9, Object obj) {
        String str;
        int i;
        Pair pair;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        if (((GenericTemplateFetcherRequest) aLambdaS20S0310000_9.l1).getFetchDefaultEffect()) {
            str = "effect";
        } else {
            str = ((InfiniSlideSlipBottomStickerComponent) aLambdaS20S0310000_9.l2).y4;
        }
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, str);
        creativeMobEvent.appendParam("success", aLambdaS20S0310000_9.z3 ? 1 : 0);
        InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent = (InfiniSlideSlipBottomStickerComponent) aLambdaS20S0310000_9.l2;
        CKGenericTemplateRecommendData cKGenericTemplateRecommendData = (CKGenericTemplateRecommendData) aLambdaS20S0310000_9.l0;
        infiniSlideSlipBottomStickerComponent.getClass();
        int i2 = 0;
        if (cKGenericTemplateRecommendData == null) {
            pair = TuplesKt.to(0, 0);
        } else {
            HashMap<String, CKGenericTemplateRecommendList> data_map = cKGenericTemplateRecommendData.getData_map();
            if (data_map != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<Map.Entry<String, CKGenericTemplateRecommendList>> it = data_map.entrySet().iterator();
                while (it.hasNext()) {
                    List<CKGenericTemplateModel> template = it.next().getValue().getTemplate();
                    if (template == null) {
                        template = CollectionsKt__CollectionsKt.emptyList();
                    }
                    CollectionsKt__MutableCollectionsKt.addAll(arrayList, template);
                }
                Iterator it2 = arrayList.iterator();
                i = 0;
                while (it2.hasNext()) {
                    if (GenericTemplateExtKt.LIZIZ(Integer.valueOf((int) ((CKGenericTemplateModel) it2.next()).getType()))) {
                        i2++;
                    } else {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            pair = TuplesKt.to(Integer.valueOf(i2), Integer.valueOf(i));
        }
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        creativeMobEvent.appendParam("mv_template_cont", iIntValue);
        creativeMobEvent.appendParam("effect_count", iIntValue2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS20S0310000_9 aLambdaS20S0310000_9, Object obj) {
        String str;
        int i;
        Pair pair;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        if (((GenericTemplateFetcherRequest) aLambdaS20S0310000_9.l1).getFetchDefaultEffect()) {
            str = "effect";
        } else {
            str = (String) ((InfiniSlideGenericTemplateComponent) aLambdaS20S0310000_9.l2).p2.getValue();
        }
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, str);
        creativeMobEvent.appendParam("success", aLambdaS20S0310000_9.z3 ? 1 : 0);
        InfiniSlideGenericTemplateComponent infiniSlideGenericTemplateComponent = (InfiniSlideGenericTemplateComponent) aLambdaS20S0310000_9.l2;
        CKGenericTemplateRecommendData cKGenericTemplateRecommendData = (CKGenericTemplateRecommendData) aLambdaS20S0310000_9.l0;
        infiniSlideGenericTemplateComponent.getClass();
        int i2 = 0;
        if (cKGenericTemplateRecommendData == null) {
            pair = TuplesKt.to(0, 0);
        } else {
            HashMap<String, CKGenericTemplateRecommendList> data_map = cKGenericTemplateRecommendData.getData_map();
            if (data_map != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<Map.Entry<String, CKGenericTemplateRecommendList>> it = data_map.entrySet().iterator();
                while (it.hasNext()) {
                    List<CKGenericTemplateModel> template = it.next().getValue().getTemplate();
                    if (template == null) {
                        template = CollectionsKt__CollectionsKt.emptyList();
                    }
                    CollectionsKt__MutableCollectionsKt.addAll(arrayList, template);
                }
                Iterator it2 = arrayList.iterator();
                i = 0;
                while (it2.hasNext()) {
                    if (GenericTemplateExtKt.LIZIZ(Integer.valueOf((int) ((CKGenericTemplateModel) it2.next()).getType()))) {
                        i2++;
                    } else {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            pair = TuplesKt.to(Integer.valueOf(i2), Integer.valueOf(i));
        }
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        creativeMobEvent.appendParam("mv_template_cont", iIntValue);
        creativeMobEvent.appendParam("effect_count", iIntValue2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS20S0310000_9 aLambdaS20S0310000_9, Object obj) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        if (aLambdaS20S0310000_9.z3) {
            bizData.setShootWay("push");
            bizData.setEnterFrom("push");
        }
        String queryParameter4 = ((Uri) aLambdaS20S0310000_9.l2).getQueryParameter("from");
        if (queryParameter4 == null || queryParameter4.length() == 0) {
            queryParameter4 = "schema";
        }
        if (!TextUtils.isEmpty(((Uri) aLambdaS20S0310000_9.l2).getQueryParameter("enter_from"))) {
            queryParameter4 = ((Uri) aLambdaS20S0310000_9.l2).getQueryParameter("enter_from");
        }
        if (!TextUtils.isEmpty(((Uri) aLambdaS20S0310000_9.l2).getQueryParameter("shoot_way"))) {
            queryParameter4 = ((Uri) aLambdaS20S0310000_9.l2).getQueryParameter("shoot_way");
        }
        String queryParameter5 = ((Uri) aLambdaS20S0310000_9.l2).getQueryParameter("type");
        if (Intrinsics.areEqual(queryParameter5, "duet_video") && !C432050Gq8.LIZIZ((Uri) aLambdaS20S0310000_9.l2)) {
            queryParameter4 = "duet";
        } else if (Intrinsics.areEqual(queryParameter5, "xigua_video")) {
            queryParameter4 = "longvideo_micro_app";
        }
        bizData.setShootWay(queryParameter4);
        bizData.activity(new ALambdaS482S0200000_9((Set) aLambdaS20S0310000_9.l1, (Set<String>) aLambdaS20S0310000_9.l2, (Uri) 104));
        Set set = (Set) aLambdaS20S0310000_9.l1;
        if (set != null && !set.isEmpty()) {
            for (String str : (Set) aLambdaS20S0310000_9.l1) {
                if (str != null) {
                    switch (str.hashCode()) {
                        case -1137465135:
                            if (!str.equals("shoot_enter_from") || (queryParameter3 = ((Uri) aLambdaS20S0310000_9.l2).getQueryParameter("shoot_enter_from")) == null) {
                                break;
                            } else {
                                bizData.setShootEnterFrom(queryParameter3);
                                break;
                            }
                            break;
                        case -867519525:
                            if (str.equals("react_id")) {
                                bizData.setReactId(((Uri) aLambdaS20S0310000_9.l2).getQueryParameter("react_id"));
                                break;
                            } else {
                                break;
                            }
                        case -818786127:
                            if (!str.equals("enter_from") || (queryParameter2 = ((Uri) aLambdaS20S0310000_9.l2).getQueryParameter("enter_from")) == null) {
                                break;
                            } else {
                                bizData.setEnterFrom(queryParameter2);
                                break;
                            }
                            break;
                        case -685906904:
                            if (!str.equals("enter_method") || (queryParameter = ((Uri) aLambdaS20S0310000_9.l2).getQueryParameter("enter_method")) == null) {
                                break;
                            } else {
                                bizData.setEnterMethod(queryParameter);
                                break;
                            }
                    }
                }
            }
        }
        bizData.mainShoot(new ALambdaS106S0400000_28((Uri) aLambdaS20S0310000_9.l2, (Uri) aLambdaS20S0310000_9.l1, (Set<String>) aLambdaS20S0310000_9.l0, (CreationParamsConfig) bizData, (BizDataDsl) 5));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS20S0310000_9(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Ref.ObjectRef<Runnable> objectRef, Function3<? super Boolean, ? super Integer, ? super Boolean, Unit> function3, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l1 = booleanRef;
        this.l2 = booleanRef2;
        this.l0 = objectRef;
        this.z3 = function3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S0310000_9(GenericTemplateFetcherRequest genericTemplateFetcherRequest, InfiniSlideGenericTemplateComponent infiniSlideGenericTemplateComponent, boolean z, CKGenericTemplateRecommendData cKGenericTemplateRecommendData, int i) {
        super(1);
        this.$t = i;
        this.l1 = genericTemplateFetcherRequest;
        this.l2 = infiniSlideGenericTemplateComponent;
        this.z3 = z;
        this.l0 = cKGenericTemplateRecommendData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S0310000_9(GenericTemplateFetcherRequest genericTemplateFetcherRequest, InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent, boolean z, CKGenericTemplateRecommendData cKGenericTemplateRecommendData, int i) {
        super(1);
        this.$t = i;
        this.l1 = genericTemplateFetcherRequest;
        this.l2 = infiniSlideSlipBottomStickerComponent;
        this.z3 = z;
        this.l0 = cKGenericTemplateRecommendData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS20S0310000_9(boolean z, boolean z2, Uri uri, Set<String> set, CreationParamsConfig creationParamsConfig) {
        super(1);
        this.$t = creationParamsConfig;
        this.z3 = z;
        this.l2 = z2;
        this.l1 = uri;
        this.l0 = set;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS20S0310000_9(boolean z, boolean z2, List<AigcRefImageResource> list, AIGCUgcFusionToolsData.ContentType contentType, AigcUgcFusionServiceTaskBizImpl aigcUgcFusionServiceTaskBizImpl) {
        super(1);
        this.$t = aigcUgcFusionServiceTaskBizImpl;
        this.z3 = z;
        this.l1 = z2;
        this.l0 = list;
        this.l2 = contentType;
    }
}
