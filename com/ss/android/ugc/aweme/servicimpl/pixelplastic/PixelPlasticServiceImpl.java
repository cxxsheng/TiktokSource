package com.ss.android.ugc.aweme.servicimpl.pixelplastic;

import X.C0U83;
import X.C2268221DjV;
import X.C422880GbL;
import X.C423010GbY;
import X.C545170LJo;
import X.C672880QKt;
import X.C893080Ytz;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.ies.ckresource_combined_impl.CKResource;
import com.bytedance.ies.ckresource_combined_impl.gson.GsonUtils;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateIdRequest;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateList;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.nle.editor_jni.NLETemplateJNI;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.external.pixelplastic.IPixelPlasticService;
import com.ss.android.ugc.aweme.servicimpl.pixelplastic.NoteLaunchAlbumAb;
import com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticServiceImpl;
import com.ss.android.ugc.aweme.servicimpl.pixelplastic.smart.config.ToolsTemplateFetchErrorShowToast;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import com.ss.android.ugc.tools.template.TemplateExtensionKt;
import com.ss.ugc.aweme.creation.LandingStrategy;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.creative.RecordInspireModel;
import com.ss.ugc.aweme.pixelplastic.AiPortraitTemplateEditInfo;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticAigcInfo;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticContextModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticRequestId;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes2.dex */
public final class PixelPlasticServiceImpl implements IPixelPlasticService {
    public static final PixelPlasticServiceImpl LIZ = new PixelPlasticServiceImpl();
    public static final ConcurrentHashMap<String, CKGenericTemplateModel> LIZIZ;
    public static final Lazy LIZJ;

    @Override // com.ss.android.ugc.aweme.services.external.pixelplastic.IPixelPlasticService
    public final boolean imageAlbumNoteEditUsePixelTemplate() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.external.pixelplastic.IPixelPlasticService
    public final String getFeatureBits() {
        return C423010GbY.LIZ();
    }

    static {
        C2268221DjV.LIZ().LJJJLZIJ();
        AppGenericTemplateService.LIZ.LJJIJL();
        LIZIZ = new ConcurrentHashMap<>();
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(527));
    }

    public static boolean LJIIIZ(List list) {
        if (list == null) {
            return false;
        }
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!(!C672880QKt.LIZ((PixelRequireMaterial) it.next()))) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void LJIIJJI(Context context) {
        Lazy lazy = ToolsTemplateFetchErrorShowToast.LIZIZ;
        if (((C422880GbL) lazy.getValue()).LIZ() && ((C422880GbL) lazy.getValue()).LIZJ().length() > 0) {
            CreativeStyleToastFactory.LIZJ(context, ((C422880GbL) lazy.getValue()).LIZJ());
        }
    }

    public static String LIZLLL(Map map, String str) {
        Object obj;
        if (map != null) {
            obj = map.get(str);
        } else {
            obj = null;
        }
        if (!(obj instanceof String)) {
            return null;
        }
        return (String) obj;
    }

    public static Intent LIZ(PixelPlasticModel pixelPlasticModel, Map map) {
        Creation creation;
        LandingStrategy landingStrategy;
        String strLIZLLL;
        Map map2;
        Intent intent = new Intent();
        if (map != null) {
            Object obj = map.get("extra_record_inspire_model");
            if (!(obj instanceof RecordInspireModel)) {
                obj = null;
            }
            RecordInspireModel recordInspireModel = (RecordInspireModel) obj;
            if (recordInspireModel != null) {
                intent.putExtra("extra_record_inspire_model", (Parcelable) recordInspireModel);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            String strLIZLLL2 = LIZLLL(map, "trends_page_sucai_type");
            if (strLIZLLL2 != null) {
                linkedHashMap.put("trends_page_sucai_type", strLIZLLL2);
            }
            String strLIZLLL3 = LIZLLL(map, "shoot_enter_method");
            if (strLIZLLL3 != null) {
                linkedHashMap.put("shoot_enter_method", strLIZLLL3);
            }
            Object obj2 = map.get("pass_through_mob_params");
            if ((obj2 instanceof Map) && (map2 = (Map) obj2) != null) {
                for (Map.Entry entry : map2.entrySet()) {
                    linkedHashMap.put(String.valueOf(entry.getKey()), String.valueOf(entry.getValue()));
                }
            }
        }
        intent.putExtra("pass_through_mob_params", FormatExtensionKtKt.toJSONString(linkedHashMap));
        if (map != null && (strLIZLLL = LIZLLL(map, "activity_mob_json")) != null) {
            intent.putExtra("activity_mob_json", strLIZLLL);
        }
        if (map != null) {
            Object obj3 = map.get("creation");
            if ((obj3 instanceof Creation) && (creation = (Creation) obj3) != null) {
                intent.putExtra("creation", creation);
                PublishComposer publish = creation.getPublish();
                if (publish != null && (landingStrategy = publish.getLandingStrategy()) != null) {
                    boolean noLanding = landingStrategy.getNoLanding();
                    intent.putExtra("extra_publish_no_landing", noLanding);
                    if (noLanding) {
                        intent.putExtra("extra_publish_no_landing_stack", PublishNoLandingStack.Companion.getPublishNoLandingStack(landingStrategy.getScheme()));
                    }
                    String scheme = landingStrategy.getScheme();
                    if (scheme != null) {
                        intent.putExtra("extra_publish_no_landing_schema", scheme);
                    }
                }
                return intent;
            }
        }
        intent.putExtra("creation", CreationDslKt.creation(new ALambdaS482S0200000_9(pixelPlasticModel, (PixelPlasticModel) map, (Map<String, ? extends Object>) 90)));
        return intent;
    }

    public static void LIZJ(List list, HashMap map, IEffectPlatformBaseListener iEffectPlatformBaseListener) {
        String json = GsonUtil.toJson(list);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        String strLJIILL = C2268221DjV.LIZ().LJLJJL().LJIILL();
        String json2 = GsonProtectorUtils.toJson(GsonUtils.LIZIZ.getINSTANCE(), NLETemplateJNI.NLETemplateModel_getSupportFeatureList());
        Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
        CKResource.LJIIIIZZ.fetchGenericTemplateByIds(new CKGenericTemplateIdRequest(json, strLJIILL, json2, null, 56), map, iEffectPlatformBaseListener);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C756170Tee LIZIZ(java.lang.String r9, java.util.List r10, int[] r11) {
        /*
            r4 = -1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            r2 = 1
            r6 = 0
            if (r11 == 0) goto L2b
            java.lang.Integer r0 = kotlin.collections.ArraysKt.getOrNull(r11, r6)
            if (r0 == 0) goto L6f
            int r0 = r0.intValue()
        L13:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r0 = kotlin.collections.ArraysKt.getOrNull(r11, r2)
            if (r0 == 0) goto L21
            int r4 = r0.intValue()
        L21:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            if (r1 != 0) goto L2f
        L2b:
            kotlin.Pair r1 = kotlin.TuplesKt.to(r3, r3)
        L2f:
            java.lang.Object r0 = r1.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r4 = r0.intValue()
            java.lang.Object r0 = r1.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r5 = r0.intValue()
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r10)
            com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial r0 = (com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial) r0
            if (r0 == 0) goto L6d
            boolean r0 = r0.getPrepare()
            if (r0 != r2) goto L6d
            r3 = 1
        L52:
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r10)
            com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial r0 = (com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial) r0
            if (r0 == 0) goto L5e
            int r6 = r0.getDuration()
        L5e:
            X.0Qar r8 = X.C677380Qar.LIZ
            X.0Tee r0 = new X.0Tee
            r7 = 0
            r10 = 0
            r11 = 4360(0x1108, float:6.11E-42)
            r1 = r9
            r2 = r1
            r9 = r1
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r0
        L6d:
            r3 = 0
            goto L52
        L6f:
            r0 = -1
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticServiceImpl.LIZIZ(java.lang.String, java.util.List, int[]):X.0Tee");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJI(com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct r6, java.lang.String r7, kotlin.coroutines.Continuation<? super kotlin.Pair<java.lang.String, int[]>> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticServiceImpl$loadPortraitCover$1
            if (r0 == 0) goto L81
            r3 = r8
            com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticServiceImpl$loadPortraitCover$1 r3 = (com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticServiceImpl$loadPortraitCover$1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L81
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r4 = r3.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r1 = 1
            if (r0 == 0) goto L6f
            if (r0 != r1) goto L8c
            java.lang.Object r7 = r3.L$1
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r6 = r3.L$0
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct r6 = (com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct) r6
            kotlin.ResultKt.throwOnFailure(r4)
        L2a:
            java.lang.String r4 = (java.lang.String) r4
            if (r4 != 0) goto L30
            java.lang.String r4 = ""
        L30:
            int r0 = r4.length()
            if (r0 > 0) goto L37
            r1 = 0
        L37:
            r3 = 0
            if (r1 == 0) goto L87
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r6.getModeIdImpl()
            r1.append(r0)
            java.lang.String r0 = "_0.png"
            r1.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0Gi3 r0 = r0.LJLL()
            com.ss.android.ugc.aweme.tools.draft.repository.DraftPathService r1 = r0.LJ(r7)
            com.ss.android.ugc.aweme.draft.repository.DraftResourceType r0 = com.ss.android.ugc.aweme.draft.repository.DraftResourceType.INFINI_PREVIEW
            java.io.File r0 = r1.LIZJ(r4, r2, r0)
            if (r0 == 0) goto L66
            java.lang.String r3 = r0.getAbsolutePath()
        L66:
            int[] r0 = X.C540660L2f.LIZLLL(r4)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r3, r0)
            return r0
        L6f:
            kotlin.ResultKt.throwOnFailure(r4)
            com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader r0 = com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader.LIZ
            r3.L$0 = r6
            r3.L$1 = r7
            r3.label = r1
            java.lang.Object r4 = r0.LJIIJJI(r6, r3)
            if (r4 != r2) goto L2a
            return r2
        L81:
            com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticServiceImpl$loadPortraitCover$1 r3 = new com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticServiceImpl$loadPortraitCover$1
            r3.<init>(r5, r8)
            goto L12
        L87:
            kotlin.Pair r0 = kotlin.TuplesKt.to(r3, r3)
            return r0
        L8c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticServiceImpl.LJI(com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.ss.android.ugc.aweme.services.external.pixelplastic.IPixelPlasticService
    public final void fetchPixelPlasticModel(List<String> ids, boolean z, HashMap<String, Object> map, final IEffectPlatformBaseListener<Object> listener) {
        long j;
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (z) {
            j = 5;
        } else {
            j = 4;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(ids, 10));
        Iterator<T> it = ids.iterator();
        while (it.hasNext()) {
            arrayList.add(new PixelPlasticRequestId((String) it.next(), Long.valueOf(j)));
        }
        LIZJ(arrayList, map, new IEffectPlatformBaseListener<CKGenericTemplateList>() { // from class: X.0G0z
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onSuccess(CKGenericTemplateList response) {
                Intrinsics.checkNotNullParameter(response, "response");
                listener.onSuccess(response);
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onFail(CKGenericTemplateList cKGenericTemplateList, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                listener.onFail(cKGenericTemplateList, exception);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.services.external.pixelplastic.IPixelPlasticService
    public final void fetchPixelPlasticModelWithCache(List<String> ids, boolean z, HashMap<String, Object> map, final IEffectPlatformBaseListener<Object> listener) {
        long j;
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ConcurrentHashMap<String, CKGenericTemplateModel> concurrentHashMap = LIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, CKGenericTemplateModel> entry : concurrentHashMap.entrySet()) {
            if (ids.contains(entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        final ArrayList arrayList = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(((Map.Entry) it.next()).getValue());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : ids) {
            if (LIZIZ.get(obj) == null) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            listener.onSuccess(new CKGenericTemplateList(arrayList));
            return;
        }
        if (z) {
            j = 5;
        } else {
            j = 4;
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(new PixelPlasticRequestId((String) it2.next(), Long.valueOf(j)));
        }
        LIZJ(arrayList3, map, new IEffectPlatformBaseListener<CKGenericTemplateList>() { // from class: X.0G0y
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onSuccess(CKGenericTemplateList cKGenericTemplateList) {
                CKGenericTemplateList response = cKGenericTemplateList;
                Intrinsics.checkNotNullParameter(response, "response");
                List<CKGenericTemplateModel> template_list = response.getTemplate_list();
                if (template_list != null) {
                    for (CKGenericTemplateModel cKGenericTemplateModel : template_list) {
                        String template_id = cKGenericTemplateModel.getTemplate_id();
                        if (template_id != null) {
                            PixelPlasticServiceImpl.LIZIZ.put(template_id, cKGenericTemplateModel);
                        }
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                List<CKGenericTemplateModel> list = arrayList;
                List<CKGenericTemplateModel> template_list2 = response.getTemplate_list();
                if (template_list2 != null) {
                    arrayList4.addAll(template_list2);
                }
                arrayList4.addAll(list);
                listener.onSuccess(new CKGenericTemplateList(arrayList4));
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onFail(CKGenericTemplateList cKGenericTemplateList, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                listener.onFail(cKGenericTemplateList, exception);
            }
        });
    }

    public static PixelPlasticModel LJIIJ(PixelPlasticModel pixelPlasticModel, List list, CKGenericTemplateModel cKGenericTemplateModel, AiPortraitModelStruct aiPortraitModelStruct, String str) {
        boolean z;
        PixelPlasticAigcInfo pixelPlasticAigcInfo = pixelPlasticModel.getPixelPlasticAigcInfo();
        if (pixelPlasticAigcInfo == null) {
            pixelPlasticAigcInfo = new PixelPlasticAigcInfo(null, false, false, null, null);
        }
        boolean zLIZ = C0U83.LIZ(new GenericTemplate(cKGenericTemplateModel));
        String modeIdImpl = aiPortraitModelStruct.getModeIdImpl();
        if (aiPortraitModelStruct.getTaskStatusImpl() == AiPortraitTaskStatusEnum.AiPortraitFinished.getValue()) {
            z = true;
        } else {
            z = false;
        }
        TemplateExtensionKt.LIZIZ(pixelPlasticAigcInfo, list, cKGenericTemplateModel, zLIZ, CollectionsKt__CollectionsJVMKt.listOf(new AiPortraitTemplateEditInfo(modeIdImpl, str, Boolean.valueOf(z))));
        return pixelPlasticModel.copy(pixelPlasticModel.sdkModel, pixelPlasticModel.contextModel, pixelPlasticModel.mvId, pixelPlasticModel.pixelMaterialGCC, pixelPlasticModel.pixelMaterialEditInfo, pixelPlasticAigcInfo, pixelPlasticModel.applyTemplateVeDiffInfos);
    }

    public static void LJIIIIZZ(final PixelPlasticContextModel pixelPlasticContextModel, final String str, final boolean z, final long j, final String str2, final int i) {
        CreativeMonitorExperiment.LJII("tools_template_detail_fetch_model_info", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticServiceImpl$mobFetchCKModel$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("creation_id", pixelPlasticContextModel.getCreationId());
                creativeMobEvent.appendParam("enter_from", pixelPlasticContextModel.getEnterFrom());
                creativeMobEvent.appendParam("shoot_way", pixelPlasticContextModel.getShootWay());
                creativeMobEvent.appendParam("mv_source", pixelPlasticContextModel.getMvSource());
                creativeMobEvent.appendParam("mv_type", 14);
                creativeMobEvent.appendParam("mv_id", str);
                creativeMobEvent.appendParam("status", z ? 1 : 0);
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("error_msg", str2);
                creativeMobEvent.appendParam("error_code", i);
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(boolean r11, android.app.Activity r12, com.ss.ugc.aweme.pixelplastic.PixelPlasticModel r13, java.util.Map r14, com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r15, java.util.Map r16) {
        /*
            r0 = 1
            r5 = r15
            java.util.List r6 = com.ss.android.ugc.aweme.tools.infini.launch.PixelPlasticPackComposer2NLEModelKt.LIZJ(r5, r0)
            r8 = r16
            r7 = r14
            r4 = r13
            r3 = r12
            if (r6 == 0) goto L95
            boolean r0 = r6 instanceof java.util.Collection
            if (r0 == 0) goto L7d
            r0 = r6
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L7d
        L1a:
            r9 = 0
        L1b:
            boolean r0 = r6 instanceof java.util.Collection
            if (r0 == 0) goto L65
            r0 = r6
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L65
        L28:
            r10 = 1
        L29:
            boolean r0 = r6 instanceof java.util.Collection
            if (r0 == 0) goto L41
            r0 = r6
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L41
        L36:
            if (r11 == 0) goto L98
            com.ss.android.ugc.aweme.pixelplastic.album.NotePixelPlasticEnterAlbumAction r0 = new com.ss.android.ugc.aweme.pixelplastic.album.NotePixelPlasticEnterAlbumAction
            r0.<init>(r3, r4, r7, r9)
            r0.LIZ()
            return
        L41:
            java.util.Iterator r2 = r6.iterator()
        L45:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L36
            java.lang.Object r0 = r2.next()
            com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial r0 = (com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial) r0
            java.lang.String r1 = r0.getAigcCreateRoleType()
            java.lang.String r0 = "aigc_role"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L45
            boolean r11 = LJIIIZ(r6)
            LJ(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
        L65:
            java.util.Iterator r1 = r6.iterator()
        L69:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L28
            java.lang.Object r0 = r1.next()
            com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial r0 = (com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial) r0
            boolean r0 = r0.getNeedPersonPic()
            if (r0 != 0) goto L69
            r10 = 0
            goto L29
        L7d:
            java.util.Iterator r1 = r6.iterator()
        L81:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1a
            java.lang.Object r0 = r1.next()
            com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial r0 = (com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial) r0
            boolean r0 = r0.getNeedPersonPic()
            if (r0 == 0) goto L81
            r9 = 1
            goto L1b
        L95:
            r9 = 0
            r10 = 0
            goto L36
        L98:
            boolean r5 = LJIIIZ(r6)
            com.ss.android.ugc.aweme.pixelplastic.album.PixelPlasticEnterAlbumAction r1 = new com.ss.android.ugc.aweme.pixelplastic.album.PixelPlasticEnterAlbumAction
            r2 = r3
            r3 = r4
            r4 = r7
            r6 = r9
            r7 = r10
            r8 = r8
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r1.LIZ()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticServiceImpl.LJFF(boolean, android.app.Activity, com.ss.ugc.aweme.pixelplastic.PixelPlasticModel, java.util.Map, com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel, java.util.Map):void");
    }

    @Override // com.ss.android.ugc.aweme.services.external.pixelplastic.IPixelPlasticService
    public final boolean launchToAlbum(Activity activity, Object model, boolean z, PixelPlasticContextModel contextModel, HashMap<String, Object> map, Map<String, ? extends Object> map2) {
        CKGenericTemplateModel cKGenericTemplateModel;
        String template_id;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(contextModel, "contextModel");
        if (model instanceof CKGenericTemplateModel) {
            cKGenericTemplateModel = (CKGenericTemplateModel) model;
        } else {
            cKGenericTemplateModel = null;
        }
        if (cKGenericTemplateModel == null || (template_id = cKGenericTemplateModel.getTemplate_id()) == null) {
            return false;
        }
        LJII(contextModel, template_id, true, true, 0L, "", -1);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String json = GsonUtil.toJson(cKGenericTemplateModel);
        if (json == null) {
            json = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("launchToAlbumID fetchPixelPlasticModel onSuccess: type = ");
        sb.append(cKGenericTemplateModel.getType());
        sb.append(' ');
        sb.append(json);
        sb.append("} ");
        C545170LJo.LIZ(StringBuilderCache.release(sb));
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        contextModel.getPerformanceMob().setFetchModelInfo(jCurrentTimeMillis2);
        LJFF(z, activity, new PixelPlasticModel(json, contextModel, template_id, null, null, null, null), map, cKGenericTemplateModel, map2);
        LJIIIIZZ(contextModel, template_id, true, jCurrentTimeMillis2, "success", 0);
        return true;
    }

    public static void LJII(final PixelPlasticContextModel pixelPlasticContextModel, final String str, final boolean z, final boolean z2, final long j, final String str2, final int i) {
        CreativeMonitorExperiment.LJII("tools_template_enter_alum_performance", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticServiceImpl$mobEnterAlbumPerformance$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("creation_id", pixelPlasticContextModel.getCreationId());
                creativeMobEvent.appendParam("enter_from", pixelPlasticContextModel.getEnterFrom());
                creativeMobEvent.appendParam("shoot_way", pixelPlasticContextModel.getShootWay());
                creativeMobEvent.appendParam("mv_source", pixelPlasticContextModel.getMvSource());
                creativeMobEvent.appendParam("mv_type", 14);
                creativeMobEvent.appendParam("mv_id", str);
                creativeMobEvent.appendParam("event_status", !z ? 1 : 0);
                creativeMobEvent.appendParam("success", z2 ? 1 : 0);
                creativeMobEvent.appendParam("fetch_model_duration", j);
                creativeMobEvent.appendParam("error_msg", str2);
                creativeMobEvent.appendParam("error_code", i);
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJ(Activity activity, PixelPlasticModel pixelPlasticModel, CKGenericTemplateModel cKGenericTemplateModel, List list, Map map, Map map2, boolean z, boolean z2, boolean z3) {
        if (activity instanceof ComponentActivity) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(C893080Ytz.LIZJ((LifecycleOwner) activity, true)), null, null, new PixelPlasticServiceImpl$handleAIPortraitTemplate$2(activity, list, pixelPlasticModel, cKGenericTemplateModel, map, z3, z, z2, map2, null), 3, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.pixelplastic.IPixelPlasticService
    public final void launchToAlbum(final Activity activity, final String id, final boolean z, final PixelPlasticContextModel contextModel, HashMap<String, Object> map, boolean z2, int i, final Map<String, ? extends Object> map2, final Map<String, ? extends Object> map3) {
        long j;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(contextModel, "contextModel");
        LJII(contextModel, id, true, true, 0L, "", -1);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (z) {
            if (z2) {
                j = i;
            } else {
                j = 5;
            }
        } else {
            j = 4;
        }
        LIZJ(CollectionsKt__CollectionsKt.arrayListOf(new PixelPlasticRequestId(id, Long.valueOf(j))), map, new IEffectPlatformBaseListener<CKGenericTemplateList>() { // from class: X.0GbJ
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onSuccess(CKGenericTemplateList cKGenericTemplateList) {
                CKGenericTemplateModel cKGenericTemplateModel;
                String loki_id;
                Object obj;
                String string;
                String req_id;
                Object obj2;
                String string2;
                CKGenericTemplateList response = cKGenericTemplateList;
                Intrinsics.checkNotNullParameter(response, "response");
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                List<CKGenericTemplateModel> template_list = response.getTemplate_list();
                if (template_list != null && (cKGenericTemplateModel = (CKGenericTemplateModel) CollectionsKt___CollectionsKt.getOrNull(template_list, 0)) != null) {
                    Map<String, Object> map4 = map2;
                    boolean z3 = z;
                    PixelPlasticContextModel pixelPlasticContextModel = contextModel;
                    Activity activity2 = activity;
                    String str = id;
                    Map<String, Object> map5 = map3;
                    if (map4 != null) {
                        if (map4.containsKey("mv_request_id") && (((req_id = cKGenericTemplateModel.getReq_id()) == null || StringsKt__StringsKt.isBlank(req_id)) && (obj2 = map4.get("mv_request_id")) != null && (string2 = obj2.toString()) != null)) {
                            cKGenericTemplateModel.setReq_id(string2);
                        }
                        if (map4.containsKey("mv_loki_id") && (((loki_id = cKGenericTemplateModel.getLoki_id()) == null || StringsKt__StringsKt.isBlank(loki_id)) && (obj = map4.get("mv_loki_id")) != null && (string = obj.toString()) != null)) {
                            cKGenericTemplateModel.setLoki_id(string);
                        }
                    }
                    if (((Boolean) NoteLaunchAlbumAb.LIZ.getValue()).booleanValue() && !z3 && cKGenericTemplateModel.getType() == 5) {
                        z3 = true;
                    }
                    String json = GsonUtil.toJson(cKGenericTemplateModel);
                    if (json == null) {
                        json = "";
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("launchToAlbumID fetchPixelPlasticModel onSuccess: type = ");
                    sb.append(cKGenericTemplateModel.getType());
                    sb.append(' ');
                    sb.append(json);
                    sb.append("} ");
                    C545170LJo.LIZ(StringBuilderCache.release(sb));
                    pixelPlasticContextModel.setDynamicTemplate((int) cKGenericTemplateModel.getSub_type());
                    pixelPlasticContextModel.getPerformanceMob().setFetchModelInfo(jCurrentTimeMillis2);
                    PixelPlasticServiceImpl pixelPlasticServiceImpl = PixelPlasticServiceImpl.LIZ;
                    PixelPlasticServiceImpl.LJFF(z3, activity2, new PixelPlasticModel(json, pixelPlasticContextModel, str, null, null, null, null), map4, cKGenericTemplateModel, map5);
                    PixelPlasticServiceImpl.LJIIIIZZ(pixelPlasticContextModel, str, true, jCurrentTimeMillis2, "success", 0);
                    return;
                }
                String str2 = id;
                PixelPlasticContextModel pixelPlasticContextModel2 = contextModel;
                Activity activity3 = activity;
                PixelPlasticServiceImpl pixelPlasticServiceImpl2 = PixelPlasticServiceImpl.LIZ;
                PixelPlasticServiceImpl.LJIIIIZZ(pixelPlasticContextModel2, str2, false, jCurrentTimeMillis2, "success but template_list is null", 0);
                PixelPlasticServiceImpl.LJII(pixelPlasticContextModel2, str2, false, false, jCurrentTimeMillis2, "success but template_list is null", -1);
                C545170LJo.LIZ("launchToAlbumID fetchPixelPlasticModel success but template_list is null");
                PixelPlasticServiceImpl.LJIIJJI(activity3);
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onFail(CKGenericTemplateList cKGenericTemplateList, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                PixelPlasticServiceImpl pixelPlasticServiceImpl = PixelPlasticServiceImpl.LIZ;
                String str = id;
                PixelPlasticContextModel pixelPlasticContextModel = contextModel;
                String str2 = exception.LIZIZ;
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                PixelPlasticServiceImpl.LJIIIIZZ(pixelPlasticContextModel, str, false, jCurrentTimeMillis2, str2, exception.LIZ);
                String str4 = id;
                PixelPlasticContextModel pixelPlasticContextModel2 = contextModel;
                String str5 = exception.LIZIZ;
                if (str5 != null) {
                    str3 = str5;
                }
                PixelPlasticServiceImpl.LJII(pixelPlasticContextModel2, str4, false, false, jCurrentTimeMillis2, str3, exception.LIZ);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("launchToAlbumID fetchPixelPlasticModel onFail: ");
                sb.append(exception.LIZ);
                sb.append(' ');
                sb.append(exception.LIZIZ);
                C545170LJo.LIZ(StringBuilderCache.release(sb));
                PixelPlasticServiceImpl.LJIIJJI(activity);
            }
        });
    }
}
