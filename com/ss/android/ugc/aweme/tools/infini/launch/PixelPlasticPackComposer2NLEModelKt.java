package com.ss.android.ugc.aweme.tools.infini.launch;

import X.C1748690vUu;
import X.C1879550yty;
import X.C675960QWp;
import com.bytedance.creationkit.jni.NPApplyTarget;
import com.bytedance.creationkit.jni.NPDynamicSlotInfo;
import com.bytedance.creationkit.jni.NPDynamicSlotPreprocessType;
import com.bytedance.creationkit.jni.NPDynamicSlotType;
import com.bytedance.creationkit.jni.NPDynamicSlotUtil;
import com.bytedance.creationkit.jni.NPFollowShootParam;
import com.bytedance.creationkit.jni.NPSlotExtraType;
import com.bytedance.creationkit.jni.NPTemplateInfoContext;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.nle.editor_jni.NLEPoint;
import com.bytedance.ies.nle.editor_jni.NLEStyClip;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.tools.template.TemplateExtensionKt;
import com.ss.ugc.aweme.pixelplastic.AigcSlotParams;
import com.ss.ugc.aweme.pixelplastic.ItemCrop;
import com.ss.ugc.aweme.pixelplastic.MaterialConfig;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticMob;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PixelPlasticPackComposer2NLEModelKt {
    public static final ArrayList<NPFollowShootParam> LIZ(List<PixelRequireMaterial> list) {
        if (list != null && !list.isEmpty()) {
            ArrayList<NPFollowShootParam> arrayList = new ArrayList<>();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (((PixelRequireMaterial) obj).isSelected()) {
                    arrayList2.add(obj);
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                PixelRequireMaterial pixelRequireMaterial = (PixelRequireMaterial) it.next();
                NPFollowShootParam nPFollowShootParam = new NPFollowShootParam();
                nPFollowShootParam.setMutableSlotID(pixelRequireMaterial.getMutableSlotId());
                if (pixelRequireMaterial.isEdit()) {
                    ItemCrop crop = pixelRequireMaterial.getCrop();
                    if (crop == null) {
                        crop = new ItemCrop(0.0f, 0.0f, 1.0f, 1.0f);
                    }
                    Pair pairLIZIZ = C675960QWp.LIZIZ(crop.getUpperLeftX(), crop.getUpperLeftY());
                    Pair pairLIZIZ2 = C675960QWp.LIZIZ(crop.getLowerRightX(), crop.getUpperLeftY());
                    Pair pairLIZIZ3 = C675960QWp.LIZIZ(crop.getUpperLeftX(), crop.getLowerRightY());
                    Pair pairLIZIZ4 = C675960QWp.LIZIZ(crop.getLowerRightX(), crop.getLowerRightY());
                    NLEStyClip nLEStyClip = new NLEStyClip();
                    NLEPoint nLEPoint = new NLEPoint();
                    nLEPoint.LIZLLL(((Number) pairLIZIZ.getFirst()).floatValue());
                    nLEPoint.LJ(((Number) pairLIZIZ.getSecond()).floatValue());
                    nLEStyClip.LJI(nLEPoint);
                    NLEPoint nLEPoint2 = new NLEPoint();
                    nLEPoint2.LIZLLL(((Number) pairLIZIZ3.getFirst()).floatValue());
                    nLEPoint2.LJ(((Number) pairLIZIZ3.getSecond()).floatValue());
                    nLEStyClip.LJFF(nLEPoint2);
                    NLEPoint nLEPoint3 = new NLEPoint();
                    nLEPoint3.LIZLLL(((Number) pairLIZIZ2.getFirst()).floatValue());
                    nLEPoint3.LJ(((Number) pairLIZIZ2.getSecond()).floatValue());
                    nLEStyClip.LJIIIIZZ(nLEPoint3);
                    NLEPoint nLEPoint4 = new NLEPoint();
                    nLEPoint4.LIZLLL(((Number) pairLIZIZ4.getFirst()).floatValue());
                    nLEPoint4.LJ(((Number) pairLIZIZ4.getSecond()).floatValue());
                    nLEStyClip.LJII(nLEPoint4);
                    nPFollowShootParam.setClip(nLEStyClip);
                    nPFollowShootParam.setTimeClipStart(pixelRequireMaterial.getSourceStartTime());
                    nPFollowShootParam.setTimeClipEnd(pixelRequireMaterial.getSourceStartTime() + pixelRequireMaterial.getDuration());
                }
                arrayList.add(nPFollowShootParam);
            }
            return arrayList;
        }
        return null;
    }

    public static final List LIZIZ(NPApplyTarget toTarget, CKGenericTemplateModel cKGenericTemplateModel) {
        Integer numValueOf;
        Integer numValueOf2;
        Intrinsics.checkNotNullParameter(toTarget, "toTarget");
        if (cKGenericTemplateModel == null) {
            return null;
        }
        String strLIZIZ = C1879550yty.LIZIZ(cKGenericTemplateModel);
        int i = 0;
        if (strLIZIZ.length() <= 0) {
            strLIZIZ = null;
        }
        if (strLIZIZ != null) {
            ArrayList<NPDynamicSlotInfo> dynamicSlotInfosFromSummary = NPDynamicSlotUtil.getDynamicSlotInfosFromSummary(strLIZIZ, C1879550yty.LIZJ(cKGenericTemplateModel), toTarget);
            Intrinsics.checkNotNullExpressionValue(dynamicSlotInfosFromSummary, "getDynamicSlotInfosFromSummary(...)");
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(dynamicSlotInfosFromSummary, 10));
            Iterator<NPDynamicSlotInfo> it = dynamicSlotInfosFromSummary.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                NPDynamicSlotInfo next = it.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                NPDynamicSlotInfo nPDynamicSlotInfo = next;
                int duration = (int) nPDynamicSlotInfo.getDuration();
                boolean needPreprocess = nPDynamicSlotInfo.getNeedPreprocess();
                boolean zContains = nPDynamicSlotInfo.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.Gameplay);
                boolean zContains2 = nPDynamicSlotInfo.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.Matting);
                boolean zContains3 = nPDynamicSlotInfo.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.Rewind);
                boolean zContains4 = nPDynamicSlotInfo.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.Frozen);
                String reproductionId = nPDynamicSlotInfo.getReproductionId();
                String uuid = nPDynamicSlotInfo.getUUID();
                Intrinsics.checkNotNull(nPDynamicSlotInfo);
                AigcSlotParams aigcSlotParamsLIZLLL = TemplateExtensionKt.LIZLLL(nPDynamicSlotInfo, i2);
                String strLIZJ = TemplateExtensionKt.LIZJ(nPDynamicSlotInfo);
                boolean zContains5 = nPDynamicSlotInfo.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.PreAIGCI2T);
                boolean zContains6 = nPDynamicSlotInfo.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.PreAIGC);
                NPDynamicSlotType slotType = nPDynamicSlotInfo.getSlotType();
                if (slotType != null) {
                    numValueOf2 = Integer.valueOf(slotType.ordinal());
                } else {
                    numValueOf2 = null;
                }
                arrayList.add(new PixelRequireMaterial(duration, needPreprocess, zContains, zContains2, zContains3, reproductionId, uuid, null, strLIZJ, aigcSlotParamsLIZLLL, zContains4, zContains5, zContains6, new MaterialConfig(numValueOf2, Integer.valueOf(nPDynamicSlotInfo.getSlotTypeHint())), false, false, false, null, null, 0L, new ItemCrop(0.0f, 0.0f, 1.0f, 1.0f), null, C1748690vUu.LIZIZ(nPDynamicSlotInfo.getPreAIGCAsyncRequests()), false, new PixelPlasticMob(false, false, false, false, false)));
                i2 = i3;
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        String strLIZ = C1879550yty.LIZ(cKGenericTemplateModel);
        if (strLIZ.length() > 0) {
            ArrayList<NPDynamicSlotInfo> dynamicSlotInfosFromLVExtra = NPDynamicSlotUtil.getDynamicSlotInfosFromLVExtra(strLIZ);
            Intrinsics.checkNotNullExpressionValue(dynamicSlotInfosFromLVExtra, "getDynamicSlotInfosFromLVExtra(...)");
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(dynamicSlotInfosFromLVExtra, 10));
            Iterator<NPDynamicSlotInfo> it2 = dynamicSlotInfosFromLVExtra.iterator();
            while (it2.hasNext()) {
                NPDynamicSlotInfo next2 = it2.next();
                int i4 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                NPDynamicSlotInfo nPDynamicSlotInfo2 = next2;
                int duration2 = (int) nPDynamicSlotInfo2.getDuration();
                boolean needPreprocess2 = nPDynamicSlotInfo2.getNeedPreprocess();
                boolean zContains7 = nPDynamicSlotInfo2.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.Gameplay);
                boolean zContains8 = nPDynamicSlotInfo2.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.Matting);
                boolean zContains9 = nPDynamicSlotInfo2.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.Rewind);
                boolean zContains10 = nPDynamicSlotInfo2.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.Frozen);
                String reproductionId2 = nPDynamicSlotInfo2.getReproductionId();
                String uuid2 = nPDynamicSlotInfo2.getUUID();
                Intrinsics.checkNotNull(nPDynamicSlotInfo2);
                AigcSlotParams aigcSlotParamsLIZLLL2 = TemplateExtensionKt.LIZLLL(nPDynamicSlotInfo2, i);
                String strLIZJ2 = TemplateExtensionKt.LIZJ(nPDynamicSlotInfo2);
                boolean zContains11 = nPDynamicSlotInfo2.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.PreAIGCI2T);
                boolean zContains12 = nPDynamicSlotInfo2.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.PreAIGC);
                NPDynamicSlotType slotType2 = nPDynamicSlotInfo2.getSlotType();
                if (slotType2 != null) {
                    numValueOf = Integer.valueOf(slotType2.ordinal());
                } else {
                    numValueOf = null;
                }
                arrayList2.add(new PixelRequireMaterial(duration2, needPreprocess2, zContains7, zContains8, zContains9, reproductionId2, uuid2, null, strLIZJ2, aigcSlotParamsLIZLLL2, zContains10, zContains11, zContains12, new MaterialConfig(numValueOf, Integer.valueOf(nPDynamicSlotInfo2.getSlotTypeHint())), false, false, false, null, null, 0L, new ItemCrop(0.0f, 0.0f, 1.0f, 1.0f), null, C1748690vUu.LIZIZ(nPDynamicSlotInfo2.getPreAIGCAsyncRequests()), false, new PixelPlasticMob(false, false, false, false, false)));
                i = i4;
            }
            if (!arrayList2.isEmpty()) {
                return arrayList2;
            }
        }
        CreativeMonitorExperiment.LJII("pixel_plastic_gson_convert", new ALambdaS900S0100000_16(cKGenericTemplateModel, 1066));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.util.Collection, java.util.List<com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial>] */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.Collection, java.util.List<com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial>] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.util.ArrayList] */
    public static final List<PixelRequireMaterial> LIZJ(CKGenericTemplateModel ckGenericTemplateModel, boolean z) {
        boolean z2;
        ArrayList<NPDynamicSlotInfo> dynamicSlotInfosFromSummary;
        ?? EmptyList;
        Integer numValueOf;
        ArrayList<NPDynamicSlotInfo> dynamicSlotInfosFromSummary2;
        ?? EmptyList2;
        Integer numValueOf2;
        Intrinsics.checkNotNullParameter(ckGenericTemplateModel, "ckGenericTemplateModel");
        String strLIZIZ = C1879550yty.LIZIZ(ckGenericTemplateModel);
        int i = 0;
        if (strLIZIZ.length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            strLIZIZ = null;
        }
        if (strLIZIZ != null) {
            if (z) {
                NPTemplateInfoContext nPTemplateInfoContext = new NPTemplateInfoContext();
                nPTemplateInfoContext.setEnableCloneSlots(true);
                dynamicSlotInfosFromSummary2 = NPDynamicSlotUtil.getNonRecommendDynamicSlotInfosFromSummary(strLIZIZ, nPTemplateInfoContext, NPSlotExtraType.NLE_SUMMARY);
            } else {
                dynamicSlotInfosFromSummary2 = NPDynamicSlotUtil.getDynamicSlotInfosFromSummary(strLIZIZ);
            }
            if (dynamicSlotInfosFromSummary2 != null) {
                EmptyList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(dynamicSlotInfosFromSummary2, 10));
                Iterator<NPDynamicSlotInfo> it = dynamicSlotInfosFromSummary2.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    NPDynamicSlotInfo next = it.next();
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    NPDynamicSlotInfo nPDynamicSlotInfo = next;
                    int duration = (int) nPDynamicSlotInfo.getDuration();
                    boolean needPreprocess = nPDynamicSlotInfo.getNeedPreprocess();
                    boolean zContains = nPDynamicSlotInfo.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.Gameplay);
                    boolean zContains2 = nPDynamicSlotInfo.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.Matting);
                    boolean zContains3 = nPDynamicSlotInfo.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.Rewind);
                    String reproductionId = nPDynamicSlotInfo.getReproductionId();
                    String uuid = nPDynamicSlotInfo.getUUID();
                    boolean zContains4 = nPDynamicSlotInfo.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.Frozen);
                    Intrinsics.checkNotNull(nPDynamicSlotInfo);
                    AigcSlotParams aigcSlotParamsLIZLLL = TemplateExtensionKt.LIZLLL(nPDynamicSlotInfo, i2);
                    String strLIZJ = TemplateExtensionKt.LIZJ(nPDynamicSlotInfo);
                    boolean zContains5 = nPDynamicSlotInfo.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.PreAIGCI2T);
                    boolean zContains6 = nPDynamicSlotInfo.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.PreAIGC);
                    NPDynamicSlotType slotType = nPDynamicSlotInfo.getSlotType();
                    if (slotType != null) {
                        numValueOf2 = Integer.valueOf(slotType.ordinal());
                    } else {
                        numValueOf2 = null;
                    }
                    EmptyList2.add(new PixelRequireMaterial(duration, needPreprocess, zContains, zContains2, zContains3, reproductionId, uuid, null, strLIZJ, aigcSlotParamsLIZLLL, zContains4, zContains5, zContains6, new MaterialConfig(numValueOf2, Integer.valueOf(nPDynamicSlotInfo.getSlotTypeHint())), false, false, false, null, null, 0L, new ItemCrop(0.0f, 0.0f, 1.0f, 1.0f), null, C1748690vUu.LIZIZ(nPDynamicSlotInfo.getPreAIGCAsyncRequests()), false, new PixelPlasticMob(false, false, false, false, false)));
                    i2 = i3;
                }
            } else {
                EmptyList2 = CollectionsKt__CollectionsKt.emptyList();
            }
            if (!EmptyList2.isEmpty()) {
                return EmptyList2;
            }
        }
        String strLIZ = C1879550yty.LIZ(ckGenericTemplateModel);
        if (strLIZ.length() > 0) {
            if (z) {
                NPTemplateInfoContext nPTemplateInfoContext2 = new NPTemplateInfoContext();
                nPTemplateInfoContext2.setEnableCloneSlots(true);
                dynamicSlotInfosFromSummary = NPDynamicSlotUtil.getNonRecommendDynamicSlotInfosFromSummary(strLIZ, nPTemplateInfoContext2, NPSlotExtraType.LV_EXTRA);
            } else {
                dynamicSlotInfosFromSummary = NPDynamicSlotUtil.getDynamicSlotInfosFromSummary(strLIZ);
            }
            if (dynamicSlotInfosFromSummary != null) {
                EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(dynamicSlotInfosFromSummary, 10));
                Iterator<NPDynamicSlotInfo> it2 = dynamicSlotInfosFromSummary.iterator();
                while (it2.hasNext()) {
                    NPDynamicSlotInfo next2 = it2.next();
                    int i4 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    NPDynamicSlotInfo nPDynamicSlotInfo2 = next2;
                    int duration2 = (int) nPDynamicSlotInfo2.getDuration();
                    boolean needPreprocess2 = nPDynamicSlotInfo2.getNeedPreprocess();
                    boolean zContains7 = nPDynamicSlotInfo2.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.Gameplay);
                    boolean zContains8 = nPDynamicSlotInfo2.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.Matting);
                    boolean zContains9 = nPDynamicSlotInfo2.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.Rewind);
                    boolean zContains10 = nPDynamicSlotInfo2.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.Frozen);
                    String reproductionId2 = nPDynamicSlotInfo2.getReproductionId();
                    String uuid2 = nPDynamicSlotInfo2.getUUID();
                    Intrinsics.checkNotNull(nPDynamicSlotInfo2);
                    AigcSlotParams aigcSlotParamsLIZLLL2 = TemplateExtensionKt.LIZLLL(nPDynamicSlotInfo2, i);
                    String strLIZJ2 = TemplateExtensionKt.LIZJ(nPDynamicSlotInfo2);
                    boolean zContains11 = nPDynamicSlotInfo2.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.PreAIGCI2T);
                    boolean zContains12 = nPDynamicSlotInfo2.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.PreAIGC);
                    NPDynamicSlotType slotType2 = nPDynamicSlotInfo2.getSlotType();
                    if (slotType2 != null) {
                        numValueOf = Integer.valueOf(slotType2.ordinal());
                    } else {
                        numValueOf = null;
                    }
                    EmptyList.add(new PixelRequireMaterial(duration2, needPreprocess2, zContains7, zContains8, zContains9, reproductionId2, uuid2, null, strLIZJ2, aigcSlotParamsLIZLLL2, zContains10, zContains11, zContains12, new MaterialConfig(numValueOf, Integer.valueOf(nPDynamicSlotInfo2.getSlotTypeHint())), false, false, false, null, null, 0L, new ItemCrop(0.0f, 0.0f, 1.0f, 1.0f), null, C1748690vUu.LIZIZ(nPDynamicSlotInfo2.getPreAIGCAsyncRequests()), false, new PixelPlasticMob(false, false, false, false, false)));
                    i = i4;
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (!EmptyList.isEmpty()) {
                return EmptyList;
            }
        }
        CreativeMonitorExperiment.LJII("pixel_plastic_gson_convert", new ALambdaS900S0100000_16(ckGenericTemplateModel, 1067));
        return null;
    }
}
