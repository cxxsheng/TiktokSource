package com.ss.android.ugc.tools.template;

import X.C699860RQn;
import com.bytedance.creationkit.jni.NPDynamicSlotInfo;
import com.bytedance.creationkit.jni.NPDynamicSlotPreprocessType;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.setting.UnifyLoadingTimeConsumingModel;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.template.ToolAigcTemplateSupportAsync;
import com.ss.android.ugc.aweme.template.ToolsAigcTemplateFollowBlockUI;
import com.ss.ugc.aweme.pixelplastic.AiPortraitTemplateEditInfo;
import com.ss.ugc.aweme.pixelplastic.AigcItem;
import com.ss.ugc.aweme.pixelplastic.AigcSlotParams;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticAigcInfo;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes2.dex */
public final class TemplateExtensionKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(878));

    public static final String LIZJ(NPDynamicSlotInfo nPDynamicSlotInfo) {
        Intrinsics.checkNotNullParameter(nPDynamicSlotInfo, "<this>");
        if (nPDynamicSlotInfo.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.PreAIGCAvatar)) {
            return "aigc_role";
        }
        if (!nPDynamicSlotInfo.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.PreAIGC) && !nPDynamicSlotInfo.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.PreAIGCI2T)) {
            return "";
        }
        return "album_pic";
    }

    public static final AigcSlotParams LIZLLL(NPDynamicSlotInfo nPDynamicSlotInfo, int i) {
        Intrinsics.checkNotNullParameter(nPDynamicSlotInfo, "<this>");
        int detectType = nPDynamicSlotInfo.getDetectType();
        String recommendMaterialID = nPDynamicSlotInfo.getRecommendMaterialID();
        ArrayList arrayList = new ArrayList();
        ArrayList<String> preAIGCIds = nPDynamicSlotInfo.getPreAIGCIds();
        Intrinsics.checkNotNullExpressionValue(preAIGCIds, "getPreAIGCIds(...)");
        Iterator<String> it = preAIGCIds.iterator();
        while (it.hasNext()) {
            arrayList.add(new AigcItem(UUID.randomUUID().toString(), null, null, it.next(), null, null, null, null, null, null, "", -1, LIZJ(nPDynamicSlotInfo), Boolean.FALSE));
        }
        ArrayList<String> preAIGCPaths = nPDynamicSlotInfo.getPreAIGCPaths();
        Intrinsics.checkNotNullExpressionValue(preAIGCPaths, "getPreAIGCPaths(...)");
        Iterator<String> it2 = preAIGCPaths.iterator();
        while (it2.hasNext()) {
            arrayList.add(new AigcItem(UUID.randomUUID().toString(), null, null, null, it2.next(), null, null, null, null, null, "", -1, LIZJ(nPDynamicSlotInfo), Boolean.FALSE));
        }
        return new AigcSlotParams(i, detectType, null, recommendMaterialID, arrayList);
    }

    public static final long LIZ(CKGenericTemplateModel cKGenericTemplateModel, boolean z, boolean z2) {
        Object obj;
        String str;
        String strLJIIIZ;
        if (cKGenericTemplateModel == null) {
            return -1L;
        }
        Map<String, Object> business_data = cKGenericTemplateModel.getBusiness_data();
        if (business_data != null) {
            obj = business_data.get(MiPushMessage.KEY_EXTRA);
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        int iLJ = C699860RQn.LJ(-1, str, "aigc_generate_time_consuming");
        if (iLJ > 0) {
            return iLJ * 1000;
        }
        if (z || (!z2 && (strLJIIIZ = ExtensionKt.LJIIIZ(cKGenericTemplateModel)) != null && StringsKt__StringsKt.contains$default((CharSequence) strLJIIIZ, (CharSequence) "AI_AVATAR", false, 2, (Object) null))) {
            return ((UnifyLoadingTimeConsumingModel) LIZ.getValue()).getHighConsuming();
        }
        return ((Number) AiTemplateAsyncConsumeDuration.LIZ.getValue()).longValue();
    }

    public static final void LIZIZ(PixelPlasticAigcInfo pixelPlasticAigcInfo, List<PixelRequireMaterial> list, CKGenericTemplateModel model, boolean z, List<AiPortraitTemplateEditInfo> editInfoList) {
        boolean z2;
        boolean z3;
        boolean z4;
        Intrinsics.checkNotNullParameter(pixelPlasticAigcInfo, "<this>");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(editInfoList, "editInfoList");
        boolean z5 = false;
        if (list != null) {
            z2 = false;
            z3 = false;
            for (PixelRequireMaterial pixelRequireMaterial : list) {
                if (pixelRequireMaterial.isAigc()) {
                    z2 = true;
                }
                if (Intrinsics.areEqual(pixelRequireMaterial.getAigcCreateRoleType(), "aigc_role")) {
                    z3 = true;
                }
            }
        } else {
            z2 = false;
            z3 = false;
        }
        pixelPlasticAigcInfo.setAiPortraitTemplateInfos(editInfoList);
        pixelPlasticAigcInfo.setTemplateId(model.getTemplate_id());
        if (z3) {
            pixelPlasticAigcInfo.setAigcBlockingUI(true);
            pixelPlasticAigcInfo.setAigcPortraitTemplate(true);
        } else if (z2) {
            if (((Boolean) ToolsAigcTemplateFollowBlockUI.LIZ.getValue()).booleanValue() && ToolAigcTemplateSupportAsync.LIZ()) {
                z4 = true;
                pixelPlasticAigcInfo.setAigcBlockingUI(z4);
            } else {
                if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (((PixelRequireMaterial) it.next()).getAsyncAIEffect()) {
                            z4 = true;
                            break;
                        }
                    }
                }
                z4 = false;
                pixelPlasticAigcInfo.setAigcBlockingUI(z4);
            }
        }
        if (pixelPlasticAigcInfo.getAigcBlockingUI()) {
            if (!(editInfoList instanceof Collection) || !editInfoList.isEmpty()) {
                Iterator<T> it2 = editInfoList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (Intrinsics.areEqual(((AiPortraitTemplateEditInfo) it2.next()).isFinishedModel(), Boolean.FALSE)) {
                            z5 = true;
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            pixelPlasticAigcInfo.setTemplateConsumeDuration(Long.valueOf(LIZ(model, z, !z5)));
        }
    }
}
