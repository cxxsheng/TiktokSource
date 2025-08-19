package com.ss.android.ugc.aweme.servicimpl.aicreation.camera;

import X.C0GOW;
import android.app.Activity;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageCheckResult;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageChecker;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraBusinessParams;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraMobParams;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS138S1200000_9;
import kotlin.jvm.internal.ALambdaS79S1300000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIGCCameraNextStageKt {
    public static final void LIZ(final Activity activity, final AICreationLoraBusinessParams aICreationLoraBusinessParams, final AICreationLoraMobParams aICreationLoraMobParams, final List<String> checkedPaths, List<String> imagePaths, final Function0<Unit> emptyResetCallback, final String from) {
        final String str;
        final Effect effect;
        final String str2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(checkedPaths, "checkedPaths");
        Intrinsics.checkNotNullParameter(imagePaths, "imagePaths");
        Intrinsics.checkNotNullParameter(emptyResetCallback, "emptyResetCallback");
        Intrinsics.checkNotNullParameter(from, "from");
        final ShortVideoContext shortVideoContext = null;
        if (aICreationLoraBusinessParams != null) {
            str = aICreationLoraBusinessParams.a;
            effect = aICreationLoraBusinessParams.c;
        } else {
            str = null;
            effect = null;
        }
        if (aICreationLoraMobParams != null) {
            str2 = aICreationLoraMobParams.a;
        } else {
            str2 = null;
        }
        if (aICreationLoraBusinessParams != null) {
            shortVideoContext = aICreationLoraBusinessParams.d;
        }
        AICreationLoraImageChecker.LIZIZ(activity, CollectionsKt___CollectionsKt.plus((Collection) checkedPaths, (Iterable) imagePaths), new IFetchEffectListener() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.camera.AIGCCameraNextStageKt$checkImages$1
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect2) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final /* bridge */ /* synthetic */ void onSuccess(Effect effect2) {
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect2, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS138S1200000_9(from, e, activity, 2));
            }
        }, "camera", new C0GOW<List<? extends AICreationLoraImageCheckResult>>() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.camera.AIGCCameraNextStageKt$checkImages$2
            @Override // X.C0GOW
            public final void onProgress(int i, int i2) {
            }

            @Override // X.C0GOW
            public final void onStart() {
            }

            @Override // X.C0GOW
            public final void onError(Exception exc, Integer num) {
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS79S1300000_9(from, exc, num, activity, 3));
            }

            /* JADX WARN: Removed duplicated region for block: B:38:0x0117  */
            /* JADX WARN: Removed duplicated region for block: B:52:0x0156 A[PHI: r17
              0x0156: PHI (r17v1 com.ss.ugc.aweme.creative.CreativeRecommendMobModel) = 
              (r17v0 com.ss.ugc.aweme.creative.CreativeRecommendMobModel)
              (r17v5 com.ss.ugc.aweme.creative.CreativeRecommendMobModel)
             binds: [B:50:0x0153, B:34:0x0109] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.C0GOW
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(java.util.List r27, java.util.List r28, java.util.List<? extends com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageCheckResult> r29, java.util.List<? extends com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageCheckResult> r30, java.lang.String r31) {
                /*
                    Method dump skipped, instructions count: 355
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.camera.AIGCCameraNextStageKt$checkImages$2.LIZ(java.util.List, java.util.List, java.lang.Object, java.lang.Object, java.lang.String):void");
            }
        }, false);
    }
}
