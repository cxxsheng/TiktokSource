package com.ss.android.ugc.aweme.tools.infini.effect.ai.retry.lora;

import X.C0GID;
import X.C0GN1;
import X.C0GN3;
import X.C0GNA;
import X.C416920GGh;
import X.C417700GJh;
import X.C418540GMn;
import X.C418650GMy;
import android.app.Activity;
import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitUserModelStruct;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationRetryContext;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class LoraRetryAction {
    public final Activity LIZ;
    public final C416920GGh LIZIZ;
    public final CreationData LIZJ;
    public final EditPageSlideEffectMobModel LIZLLL;
    public final String LJ;
    public final C0GN1 LJFF;
    public final C0GNA LJI;

    /* JADX WARN: Code restructure failed: missing block: B:90:0x019e, code lost:
    
        if (r8 == null) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01a0, code lost:
    
        r2 = r12.LIZ;
        r4 = r12.LJFF;
        r9 = r5;
        r11 = r12;
        r13 = r3;
        r14 = r20;
        r8 = new com.ss.android.ugc.aweme.tools.infini.effect.ai.retry.lora.LoraRetryAction$start$3(r9, r16, r11, r0, r13, r14);
        r7.L$0 = null;
        r7.L$1 = null;
        r7.L$2 = null;
        r7.L$3 = null;
        r7.L$4 = null;
        r7.label = 2;
        com.ss.android.ugc.aweme.services.IExternalService.Companion.getOrDefault$default(com.ss.android.ugc.aweme.services.IExternalService.Companion, null, 1, null).aigcLoraService().chooseModel(r2, com.ss.android.ugc.aweme.services.external.IAIGCLoraService.Business.Camera, new com.ss.android.ugc.aweme.tools.infini.effect.ai.retry.lora.LoraRetryAction$startChoosePortrait$2(r8), "使用该形象", new com.ss.android.ugc.aweme.services.external.IAIGCLoraService.MultiPortraitMobParam(r4.LIZ, r4.LIZLLL, "", X.C0GJ5.LIZ.intValue(), null, r4.LIZJ), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01f4, code lost:
    
        if (kotlin.Unit.INSTANCE != r1) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01f6, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:76:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(kotlin.coroutines.Continuation<? super kotlin.Unit> r26) {
        /*
            Method dump skipped, instructions count: 555
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.retry.lora.LoraRetryAction.LIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public LoraRetryAction(Activity activity, C416920GGh retryData, CreationData creationData, EditPageSlideEffectMobModel editSlideModel, String str, C0GN1 mobParams, C0GN3 launchFlows) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(retryData, "retryData");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(editSlideModel, "editSlideModel");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(launchFlows, "launchFlows");
        this.LIZ = activity;
        this.LIZIZ = retryData;
        this.LIZJ = creationData;
        this.LIZLLL = editSlideModel;
        this.LJ = str;
        this.LJFF = mobParams;
        this.LJI = launchFlows;
    }

    public final void LIZIZ(Activity activity, EditPageSlideEffectMobModel editPageSlideEffectMobModel, C416920GGh c416920GGh, AICreationRetryContext aICreationRetryContext, C0GNA c0gna, AiPortraitModelListResponse aiPortraitModelListResponse, Effect effect, boolean z, C0GN1 c0gn1) {
        Integer numValueOf;
        List<AiPortraitModelStruct> modelListImpl;
        C0GID c0gid = c416920GGh.LIZJ;
        String strLJIIJ = null;
        if (c0gid != null && (numValueOf = Integer.valueOf(c0gid.LIZJ)) != null) {
            if (numValueOf.intValue() == 2) {
                AiPortraitUserModelStruct modelInfoImpl = aiPortraitModelListResponse.getModelInfoImpl();
                if (modelInfoImpl != null && (modelListImpl = modelInfoImpl.getModelListImpl()) != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : modelListImpl) {
                        if (((AiPortraitModelStruct) obj).getTaskStatusImpl() != AiPortraitTaskStatusEnum.AiPortraitFailed.getValue()) {
                            arrayList.add(obj);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        editPageSlideEffectMobModel.setAigcCreateWay(c0gn1.LIZIZ);
                        this.LIZJ.getEditReportModel().setEnterFrom(C417700GJh.LIZ(this.LIZJ.getEditReportModel().getEnterFrom()));
                        c0gna.LIZIZ();
                        return;
                    }
                }
                if (effect != null) {
                    strLJIIJ = C418540GMn.LJIIJ(effect);
                }
                new C418650GMy(aICreationRetryContext, aiPortraitModelListResponse, effect, strLJIIJ, z, c0gn1).LIZ(activity, editPageSlideEffectMobModel);
                return;
            }
            if (numValueOf.intValue() == 4) {
                if (effect != null) {
                    strLJIIJ = C418540GMn.LJIIJ(effect);
                }
                new C418650GMy(aICreationRetryContext, aiPortraitModelListResponse, effect, strLJIIJ, z, true, c0gn1).LIZ(activity, editPageSlideEffectMobModel);
            } else if (numValueOf.intValue() == 3) {
                if (effect != null) {
                    strLJIIJ = C418540GMn.LJIIJ(effect);
                }
                new C418650GMy(aICreationRetryContext, aiPortraitModelListResponse, effect, strLJIIJ, z, c0gn1).LIZ(activity, editPageSlideEffectMobModel);
            }
        }
    }
}
