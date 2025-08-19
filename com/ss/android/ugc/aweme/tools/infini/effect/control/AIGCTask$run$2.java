package com.ss.android.ugc.aweme.tools.infini.effect.control;

import X.C0GFD;
import X.C0GPW;
import X.C0GQ2;
import X.C0GYJ;
import X.C0R93;
import X.C425030Geo;
import X.C425070Ges;
import X.C731830SgU;
import X.InterfaceC1876150yoU;
import com.bytedance.creationkit.jni.NPApplyTarget;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.property.ToolsImageTemplatePrepareTimeOutTime;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.ugc.aweme.pixelplastic.AigcItem;
import com.ss.ugc.aweme.pixelplastic.AigcSlotParams;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS130S0400000_9;
import kotlin.jvm.internal.ALambdaS89S0400000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.control.AIGCTask$run$2", f = "AIGCTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIGCTask$run$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CreationData $creationData;
    public final /* synthetic */ GenericTemplate $genericTemplate;
    public final /* synthetic */ C0R93 $nodeCallback;
    public final /* synthetic */ List<PixelRequireMaterial> $templateSlots;
    public final /* synthetic */ NPApplyTarget $toTarget;
    public int label;
    public final /* synthetic */ AIGCTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCTask$run$2(NPApplyTarget nPApplyTarget, List<PixelRequireMaterial> list, GenericTemplate genericTemplate, CreationData creationData, AIGCTask aIGCTask, C0R93 c0r93, Continuation<? super AIGCTask$run$2> continuation) {
        super(2, continuation);
        this.$toTarget = nPApplyTarget;
        this.$templateSlots = list;
        this.$genericTemplate = genericTemplate;
        this.$creationData = creationData;
        this.this$0 = aIGCTask;
        this.$nodeCallback = c0r93;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCTask$run$2(this.$toTarget, this.$templateSlots, this.$genericTemplate, this.$creationData, this.this$0, this.$nodeCallback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        ArrayList arrayList;
        C0GPW c0gpw;
        String template_id;
        int size;
        String str;
        String preAigcResult;
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList<NLETrack> arrayListLJJLIIIJL = this.$toTarget.getDraft().LJJLIIIJL();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
            NLETrack nLETrack = (NLETrack) CollectionsKt___CollectionsKt.getOrNull(arrayListLJJLIIIJL, 0);
            String template_id2 = null;
            if (nLETrack != null && (arrayListLJJLIIIJLLLLLLLZ = nLETrack.LJJLIIIJLLLLLLLZ()) != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListLJJLIIIJLLLLLLLZ, 10));
                Iterator<NLETrackSlot> it = arrayListLJJLIIIJLLLLLLLZ.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().LJJLIIIJILLIZJL().getResource().LJ());
                }
            } else {
                arrayList = null;
            }
            List<PixelRequireMaterial> list = this.$templateSlots;
            AIGCTask aIGCTask = this.this$0;
            GenericTemplate genericTemplate = this.$genericTemplate;
            int i = 0;
            for (Object obj2 : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                PixelRequireMaterial pixelRequireMaterial = (PixelRequireMaterial) obj2;
                if (pixelRequireMaterial.isAigc()) {
                    if (arrayList != null) {
                        size = arrayList.size();
                    } else {
                        size = 1;
                    }
                    int i3 = i % size;
                    if (arrayList != null && (str = (String) CollectionsKt___CollectionsKt.getOrNull(arrayList, i3)) != null) {
                        C731830SgU c731830SgU = C731830SgU.LIZJ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("3-- apply template:index = ");
                        sb.append(i);
                        sb.append("  ");
                        sb.append(str);
                        c731830SgU.LJIIJ(StringBuilderCache.release(sb));
                        AigcSlotParams aigc = pixelRequireMaterial.getAigc();
                        aIGCTask.getClass();
                        if (aigc != null) {
                            aigc.setOriginPathList(CollectionsKt__CollectionsJVMKt.listOf(str));
                            List<AigcItem> aigcItems = aigc.getAigcItems();
                            if (aigcItems != null) {
                                for (AigcItem aigcItem : aigcItems) {
                                    aigcItem.setImagePathList(CollectionsKt__CollectionsJVMKt.listOf(str));
                                    String preAigcPath = aigcItem.getPreAigcPath();
                                    if (preAigcPath != null && preAigcPath.length() > 0) {
                                        String preAigcPath2 = aigcItem.getPreAigcPath();
                                        Intrinsics.checkNotNull(preAigcPath2);
                                        String strLIZIZ = ((InterfaceC1876150yoU) aIGCTask.b.getValue()).LIZIZ(genericTemplate);
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append(strLIZIZ);
                                        sb2.append('/');
                                        sb2.append(preAigcPath2);
                                        String strLJIIZILJ = FileHelper.LJIIZILJ(StringBuilderCache.release(sb2));
                                        if (strLJIIZILJ != null && strLJIIZILJ.length() > 0) {
                                            aigcItem.setPreAigcJson(strLJIIZILJ);
                                        }
                                        AigcItem aigcItemLIZIZ = C425070Ges.LIZIZ(str, aigcItem);
                                        if (aigcItemLIZIZ != null) {
                                            preAigcResult = aigcItemLIZIZ.getPreAigcResult();
                                        } else {
                                            preAigcResult = null;
                                        }
                                        aigcItem.setPreAigcResult(preAigcResult);
                                    }
                                }
                            }
                        }
                    }
                }
                i = i2;
            }
            C731830SgU c731830SgU2 = C731830SgU.LIZJ;
            StringBuilder sb3 = new StringBuilder("3-- apply template:  ");
            CKGenericTemplateModel genericTemplateModel = this.$genericTemplate.getGenericTemplateModel();
            if (genericTemplateModel != null) {
                template_id2 = genericTemplateModel.getTemplate_id();
            }
            sb3.append(template_id2);
            sb3.append(" templateSlots = ");
            List<PixelRequireMaterial> list2 = this.$templateSlots;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(it2.next());
            }
            sb3.append(arrayList2);
            c731830SgU2.LJIIJ(sb3.toString());
            List<PixelRequireMaterial> list3 = this.$templateSlots;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : list3) {
                if (((PixelRequireMaterial) obj3).isAigc()) {
                    arrayList3.add(obj3);
                }
            }
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                AigcSlotParams aigc2 = ((PixelRequireMaterial) it3.next()).getAigc();
                Intrinsics.checkNotNull(aigc2);
                arrayList4.add(aigc2);
            }
            String creationId = this.$creationData.getEditContextModel().getCreationId();
            Intrinsics.checkNotNull(creationId);
            if (this.$creationData.getUiConfigData().getShowImageTemplatePanel()) {
                c0gpw = new C0GPW() { // from class: X.0GPZ
                };
            } else {
                c0gpw = C0GQ2.LIZIZ;
            }
            Lazy lazy = ToolsImageTemplatePrepareTimeOutTime.LIZ;
            long jLongValue = ((Number) lazy.getValue()).longValue();
            long jLongValue2 = ((Number) lazy.getValue()).longValue();
            CKGenericTemplateModel genericTemplateModel2 = this.$genericTemplate.getGenericTemplateModel();
            if (genericTemplateModel2 == null || (template_id = genericTemplateModel2.getTemplate_id()) == null) {
                template_id = "null";
            }
            C425030Geo.LIZIZ(new C0GYJ(creationId, new C0GFD(c0gpw, jLongValue, jLongValue2, template_id, null, "", null), arrayList4, false, false), new ALambdaS89S0400000_9(this.this$0, this.$genericTemplate, this.$creationData, this.$nodeCallback, 43), new ALambdaS130S0400000_9(this.this$0, (AIGCTask) this.$genericTemplate, (GenericTemplate) arrayList4, (List<AigcSlotParams>) this.$nodeCallback, (C0R93) 12));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
