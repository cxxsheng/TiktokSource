package com.ss.android.ugc.gamora.editor.effectsticker.fetcher;

import X.C0TRM;
import X.C1875260yn3;
import X.C1875270yn4;
import X.C1875870yo2;
import X.C2268221DjV;
import X.C422910GbO;
import Y.AConsumerS124S0100000_37;
import Y.AOSubscribeS199S0300000_37;
import Y.AOSubscribeS375S0200000_37;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.domainservice.extractor.FeatureExtractorConfig;
import com.bytedance.creationkit.domainservice.extractor.ILAAfterEffectExtractorConfig;
import com.bytedance.creationkit.domainservice.extractor.ILAC1500ExtractorConfig;
import com.bytedance.creationkit.domainservice.extractor.ILAC3300ExtExtractorConfig;
import com.bytedance.creationkit.domainservice.extractor.ILAC3300ExtractorConfig;
import com.bytedance.creationkit.domainservice.extractor.ILAClip12830MExtractorConfig;
import com.bytedance.creationkit.domainservice.extractor.ILAClip128ExtractorConfig;
import com.bytedance.creationkit.domainservice.extractor.ILAFaceExtractorConfig;
import com.bytedance.creationkit.domainservice.extractor.ILAVidaAESExtractorConfig;
import com.bytedance.creationkit.domainservice.extractor.VEExtractorConfig;
import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.creationkit.domainservice.model.MaterialFeatureBean;
import com.bytedance.ies.ckresource_combined_impl.gson.GsonUtils;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendData;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.property.RecommendTemplateInterfaceOptimize;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateFetcherRequest;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplatePanelData;
import com.ss.android.ugc.aweme.sticker.repository.params.TemplateRequestModel;
import com.ss.android.ugc.aweme.sticker.template.IGenericTemplateRepository;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditPageSupportSlideGenericTemplateRightDefaultName;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import io.reactivex.Observable;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DefaultGenericTemplateRepository implements IGenericTemplateRepository {
    public final Function0<List<Asset>> LIZ;
    public final Function0<C1875260yn3> LIZIZ;
    public final EditEffectPanelPerfMonitor LIZJ;
    public final Function0<Pair<List<MaterialFeatureBean>, String>> LIZLLL;
    public final Function0<C1875260yn3> LJ;
    public final Function0<C1875260yn3> LJFF;
    public final Lazy LJI;
    public final Lazy LJII;

    @Override // com.ss.android.ugc.aweme.sticker.template.IGenericTemplateRepository
    public final DefaultGenericTemplateResourceDownloader LIZIZ() {
        return new DefaultGenericTemplateResourceDownloader(this.LIZJ);
    }

    public final C1875260yn3 LJ() {
        return (C1875260yn3) this.LJI.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.template.IGenericTemplateRepository
    public final Observable<CKGenericTemplateRecommendData> LIZJ(GenericTemplateFetcherRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Observable<CKGenericTemplateRecommendData> observableCreate = Observable.create(new AOSubscribeS375S0200000_37(request, this, 6));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    @Override // com.ss.android.ugc.aweme.sticker.template.IGenericTemplateRepository
    public final Observable<CKGenericTemplateRecommendData> LJFF(GenericTemplateFetcherRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Observable<CKGenericTemplateRecommendData> observableCreate = Observable.create(new AOSubscribeS375S0200000_37(request, this, 5));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    @Override // com.ss.android.ugc.aweme.sticker.template.IGenericTemplateRepository
    public final Observable<GenericTemplatePanelData> LIZLLL(TemplateRequestModel request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.LIZJ.LJII.put("time_stamp_fetch_default_list_data_start", String.valueOf(System.currentTimeMillis()));
        C2268221DjV.LIZ().LJJJLZIJ();
        Observable<GenericTemplatePanelData> observableDoOnError = AppGenericTemplateService.LIZ.LJJJ(request).doOnNext(new AConsumerS124S0100000_37((Function1) new ALambdaS510S0200000_37(request, this, 98), 53)).doOnError(new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(this, 596), 53));
        Intrinsics.checkNotNullExpressionValue(observableDoOnError, "doOnError(...)");
        return observableDoOnError;
    }

    @Override // com.ss.android.ugc.aweme.sticker.template.IGenericTemplateRepository
    public final Observable<CKGenericTemplateRecommendData> LIZ(GenericTemplateFetcherRequest request) {
        String str;
        C1875260yn3 c1875260yn3;
        String str2;
        String str3;
        String str4;
        String str5;
        Intrinsics.checkNotNullParameter(request, "request");
        boolean z = request.LJ;
        String str6 = ProfileManager.VERSION;
        if (!z) {
            String strLIZ = EditPageSupportSlideGenericTemplateRightDefaultName.LIZ();
            FeatureExtractorConfig featureExtractorConfig = new FeatureExtractorConfig(new VEExtractorConfig(true, 50, TuplesKt.to(540, 960), false, false, false), new ILAClip128ExtractorConfig(false, true), new ILAC3300ExtractorConfig(false, true), new ILAClip12830MExtractorConfig(false, true), MapsKt__MapsKt.emptyMap(), false, new ILAFaceExtractorConfig(false, true), new ILAVidaAESExtractorConfig(false, true), new ILAAfterEffectExtractorConfig(false, true), new ILAC3300ExtExtractorConfig(false, true), new ILAC1500ExtractorConfig(false, true));
            GsonUtils gsonUtils = GsonUtils.LIZIZ;
            String json = GsonProtectorUtils.toJson(gsonUtils.getINSTANCE(), CollectionsKt__CollectionsKt.arrayListOf(strLIZ));
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            Gson instance = gsonUtils.getINSTANCE();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(strLIZ, 0);
            String json2 = GsonProtectorUtils.toJson(instance, linkedHashMap);
            Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
            Gson instance2 = gsonUtils.getINSTANCE();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put(strLIZ, Integer.valueOf(C1875870yo2.LIZ()));
            String json3 = GsonProtectorUtils.toJson(instance2, linkedHashMap2);
            Intrinsics.checkNotNullExpressionValue(json3, "toJson(...)");
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.put("recommend_mix_sort", 1);
            Object obj = LJ().LIZIZ.LJFF.get("shoot_way");
            if (obj != null) {
                linkedHashMap3.put("shoot_way", obj);
            }
            Object obj2 = LJ().LIZIZ.LJFF.get("context_info");
            if (obj2 != null) {
                linkedHashMap3.put("context_info", obj2);
            }
            if (!C0TRM.LJIJI()) {
                str6 = "0";
            }
            linkedHashMap3.put("need_personal_recommend", str6);
            Object obj3 = LJ().LIZIZ.LJFF.get("template_ids");
            if (obj3 != null) {
                linkedHashMap3.put("template_ids", obj3);
            }
            if (!RecommendTemplateInterfaceOptimize.LIZ()) {
                linkedHashMap3.put("show_filtered_templates", Boolean.TRUE);
            }
            if (C422910GbO.LIZ()) {
                linkedHashMap3.put("get_collect_status", Boolean.TRUE);
            }
            Object obj4 = LJ().LIZIZ.LJFF.get("recommend_scene");
            if ((obj4 instanceof String) && (str5 = (String) obj4) != null && StringExtKt.isNotNullOrEmpty(str5)) {
                linkedHashMap3.put("recommend_scene", str5);
            }
            Object obj5 = LJ().LIZIZ.LJFF.get("shield_template");
            if ((obj5 instanceof String) && (str4 = (String) obj5) != null && StringExtKt.isNotNullOrEmpty(str4)) {
                linkedHashMap3.put("shield_template", str4);
            }
            c1875260yn3 = new C1875260yn3(featureExtractorConfig, new C1875270yn4(json, json2, json3, linkedHashMap3, 24));
        } else {
            Object obj6 = LJ().LIZIZ.LJFF.get("need_personal_recommend");
            if (obj6 instanceof String) {
                str = (String) obj6;
            } else {
                str = null;
            }
            if (StringExtKt.isNotNullOrEmpty(str)) {
                C0TRM.LJIJI();
            }
            FeatureExtractorConfig featureExtractorConfig2 = new FeatureExtractorConfig(new VEExtractorConfig(true, 50, TuplesKt.to(540, 960), false, false, false), new ILAClip128ExtractorConfig(false, true), new ILAC3300ExtractorConfig(false, true), new ILAClip12830MExtractorConfig(false, true), MapsKt__MapsKt.emptyMap(), false, new ILAFaceExtractorConfig(false, true), new ILAVidaAESExtractorConfig(false, true), new ILAAfterEffectExtractorConfig(false, true), new ILAC3300ExtExtractorConfig(false, true), new ILAC1500ExtractorConfig(false, true));
            GsonUtils gsonUtils2 = GsonUtils.LIZIZ;
            String json4 = GsonProtectorUtils.toJson(gsonUtils2.getINSTANCE(), CollectionsKt__CollectionsKt.arrayListOf("effect"));
            Intrinsics.checkNotNullExpressionValue(json4, "toJson(...)");
            Gson instance3 = gsonUtils2.getINSTANCE();
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            linkedHashMap4.put("effect", 0);
            String json5 = GsonProtectorUtils.toJson(instance3, linkedHashMap4);
            Intrinsics.checkNotNullExpressionValue(json5, "toJson(...)");
            Gson instance4 = gsonUtils2.getINSTANCE();
            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
            linkedHashMap5.put("effect", Integer.valueOf(C1875870yo2.LIZ()));
            String json6 = GsonProtectorUtils.toJson(instance4, linkedHashMap5);
            Intrinsics.checkNotNullExpressionValue(json6, "toJson(...)");
            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
            Object obj7 = LJ().LIZIZ.LJFF.get("shoot_way");
            if (obj7 != null) {
                linkedHashMap6.put("shoot_way", obj7);
            }
            Object obj8 = LJ().LIZIZ.LJFF.get("context_info");
            if (obj8 != null) {
                linkedHashMap6.put("context_info", obj8);
            }
            if (!C0TRM.LJIJI()) {
                str6 = "0";
            }
            linkedHashMap6.put("need_personal_recommend", str6);
            Object obj9 = LJ().LIZIZ.LJFF.get("template_ids");
            if (obj9 != null) {
                linkedHashMap6.put("template_ids", obj9);
            }
            if (C422910GbO.LIZ()) {
                linkedHashMap6.put("get_collect_status", Boolean.TRUE);
            }
            if (!RecommendTemplateInterfaceOptimize.LIZ()) {
                linkedHashMap6.put("show_filtered_templates", Boolean.TRUE);
            }
            Object obj10 = LJ().LIZIZ.LJFF.get("recommend_scene");
            if ((obj10 instanceof String) && (str3 = (String) obj10) != null && StringExtKt.isNotNullOrEmpty(str3)) {
                linkedHashMap6.put("recommend_scene", str3);
            }
            Object obj11 = LJ().LIZIZ.LJFF.get("shield_template");
            if ((obj11 instanceof String) && (str2 = (String) obj11) != null && StringExtKt.isNotNullOrEmpty(str2)) {
                linkedHashMap6.put("shield_template", str2);
            }
            c1875260yn3 = new C1875260yn3(featureExtractorConfig2, new C1875270yn4(json4, json5, json6, linkedHashMap6, 24));
        }
        this.LIZJ.LJII.put("time_stamp_fetch_default_list_data_start", String.valueOf(System.currentTimeMillis()));
        Observable<CKGenericTemplateRecommendData> observableCreate = Observable.create(new AOSubscribeS199S0300000_37(request, this, c1875260yn3, 1));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    public /* synthetic */ DefaultGenericTemplateRepository(Function0 function0, Function0 function02, EditEffectPanelPerfMonitor editEffectPanelPerfMonitor, Function0 function03, Function0 function04) {
        this(function0, function02, editEffectPanelPerfMonitor, function03, function04, AFLambdaS335S0000000_37.get$arr$(761));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DefaultGenericTemplateRepository(Function0<? extends List<? extends Asset>> materialsFun, Function0<C1875260yn3> genericTemplateRecommendFun, EditEffectPanelPerfMonitor editEffectPanelPerfMonitor, Function0<? extends Pair<? extends List<MaterialFeatureBean>, String>> materialFeatureResultFun, Function0<C1875260yn3> genericTemplateRecommendForMultiPhotoFun, Function0<C1875260yn3> genericTemplateRecommendForMixMediaFun) {
        Intrinsics.checkNotNullParameter(materialsFun, "materialsFun");
        Intrinsics.checkNotNullParameter(genericTemplateRecommendFun, "genericTemplateRecommendFun");
        Intrinsics.checkNotNullParameter(editEffectPanelPerfMonitor, "editEffectPanelPerfMonitor");
        Intrinsics.checkNotNullParameter(materialFeatureResultFun, "materialFeatureResultFun");
        Intrinsics.checkNotNullParameter(genericTemplateRecommendForMultiPhotoFun, "genericTemplateRecommendForMultiPhotoFun");
        Intrinsics.checkNotNullParameter(genericTemplateRecommendForMixMediaFun, "genericTemplateRecommendForMixMediaFun");
        this.LIZ = materialsFun;
        this.LIZIZ = genericTemplateRecommendFun;
        this.LIZJ = editEffectPanelPerfMonitor;
        this.LIZLLL = materialFeatureResultFun;
        this.LJ = genericTemplateRecommendForMultiPhotoFun;
        this.LJFF = genericTemplateRecommendForMixMediaFun;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 517));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 518));
    }
}
