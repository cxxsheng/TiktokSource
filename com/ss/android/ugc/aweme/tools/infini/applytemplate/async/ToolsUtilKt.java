package com.ss.android.ugc.aweme.tools.infini.applytemplate.async;

import X.AbstractC2274071Dsw;
import X.C0GJP;
import X.C0GOD;
import X.C0R65;
import X.C1748690vUu;
import X.C422500Gaj;
import X.C429830GmY;
import X.C545170LJo;
import X.InterfaceC2273981Dsn;
import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcAsyncTemplateInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.ugc.aweme.pixelplastic.AiPortraitTemplateEditInfo;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticAigcInfo;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticModel;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ToolsUtilKt {
    public static final String LIZJ() {
        String strLIZLLL = C0GJP.LIZLLL();
        if (strLIZLLL != null && strLIZLLL.length() != 0) {
            return strLIZLLL;
        }
        String strLIZIZ = C0GJP.LIZIZ();
        if (strLIZIZ != null && strLIZIZ.length() != 0) {
            return strLIZIZ;
        }
        return "";
    }

    public static final boolean LJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        return C1748690vUu.LIZ(LIZLLL(creationData));
    }

    public static final String LIZLLL(CreationData creationData) {
        String templateId;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        PixelPlasticAigcInfo pixelPlasticAigcInfoLJFF = LJFF(creationData);
        boolean z = false;
        if (pixelPlasticAigcInfoLJFF != null && pixelPlasticAigcInfoLJFF.getAigcBlockingUI()) {
            z = true;
        }
        if (!z || (templateId = pixelPlasticAigcInfoLJFF.getTemplateId()) == null) {
            return "";
        }
        return templateId;
    }

    public static final void LJI(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[aigc_async_template] ");
        sb.append(msg);
        C545170LJo.LIZIZ(StringBuilderCache.release(sb));
    }

    public static final PixelPlasticAigcInfo LJFF(CreationData creationData) {
        InfiniEditEffectData editPageEffectData;
        AigcInfoModel aigcInfoModel;
        AigcAsyncTemplateInfo aigcAsyncTemplateInfo;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (creationData.fromDraft()) {
            InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.getOrNull(creationData.getEditorData().getPackData(), 0);
            if (infiniPackData == null || (editPageEffectData = infiniPackData.getEditPageEffectData()) == null || (aigcInfoModel = editPageEffectData.getAigcInfoModel()) == null || (aigcAsyncTemplateInfo = aigcInfoModel.getAigcAsyncTemplateInfo()) == null) {
                return null;
            }
            return aigcAsyncTemplateInfo.getPixelPlasticAigcInfo();
        }
        PixelPlasticModel pixelPlasticModel = creationData.getPixelPlasticModel();
        if (pixelPlasticModel == null) {
            return null;
        }
        return pixelPlasticModel.getPixelPlasticAigcInfo();
    }

    public static final String LIZIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        PixelPlasticAigcInfo pixelPlasticAigcInfoLJFF = LJFF(creationData);
        if (pixelPlasticAigcInfoLJFF != null && pixelPlasticAigcInfoLJFF.getAigcPortraitTemplate()) {
            List<AiPortraitTemplateEditInfo> aiPortraitTemplateInfos = pixelPlasticAigcInfoLJFF.getAiPortraitTemplateInfos();
            if (aiPortraitTemplateInfos != null) {
                for (AiPortraitTemplateEditInfo aiPortraitTemplateEditInfo : aiPortraitTemplateInfos) {
                    if (C1748690vUu.LIZ(aiPortraitTemplateEditInfo.getModelId())) {
                        String modelId = aiPortraitTemplateEditInfo.getModelId();
                        if (modelId != null) {
                            return modelId;
                        }
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            return LIZJ();
        }
        return LIZJ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void LIZ(ObjectContainer diContainer) {
        boolean z;
        AbstractC2274071Dsw abstractC2274071DswLLZLL;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Unit unit = null;
        Activity activity = (Activity) diContainer.LJII(null, Activity.class);
        C0GOD c0god = (C0GOD) diContainer.LJIILIIL(null, C0GOD.class);
        Intent intent = new Intent();
        intent.putExtra("edit_to_record_time", System.currentTimeMillis());
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LJIIIZ() && (activity instanceof C0R65) && ((C0R65) activity).LJJJJZI()) {
            z = true;
        } else {
            z = false;
        }
        SingleCreativeCallScope singleCreativeCallScope = new SingleCreativeCallScope(z);
        if (singleCreativeCallScope.getEnable()) {
            CallResult callResult = singleCreativeCallScope.getCallResult();
            InterfaceC2273981Dsn interfaceC2273981DsnLIZ = C429830GmY.LIZ(activity);
            if (interfaceC2273981DsnLIZ != null && (abstractC2274071DswLLZLL = interfaceC2273981DsnLIZ.LLZLL()) != null) {
                abstractC2274071DswLLZLL.LLLFF(-1, intent);
                unit = Unit.INSTANCE;
            }
            callResult.setValue(unit);
        }
        if (!singleCreativeCallScope.getEnable()) {
            CallResult callResult2 = singleCreativeCallScope.getCallResult();
            activity.setResult(-1, intent);
            callResult2.setValue(Unit.INSTANCE);
        }
        if (singleCreativeCallScope.getCallResult().getValue() != null) {
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            new C422500Gaj(diContainer, (FragmentActivity) activity).LIZ(new ALambdaS840S0100000_9(c0god, 336));
        } else {
            "single_creation , singleCreationRecordEditMerge call value is null !!!".toString();
            throw new IllegalStateException("single_creation , singleCreationRecordEditMerge call value is null !!!");
        }
    }
}
