package com.ss.android.ugc.aweme.editSticker.effectPlatform;

import O.O;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.CukaieManifest;
import java.io.File;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* loaded from: classes2.dex */
public final class EffectExtKt {
    public static final boolean LIZIZ(Effect effect) {
        File[] fileArrListFiles;
        String name;
        Intrinsics.checkNotNullParameter(effect, "<this>");
        try {
            File file = new File(effect.getUnzipPath());
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                for (File file2 : fileArrListFiles) {
                    if (file2 != null) {
                        name = file2.getName();
                    } else {
                        name = null;
                    }
                    if (Intrinsics.areEqual(name, "config.json")) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.eff24.EffectExtKt", "isUnzipEffectResExistSync", "java/lang/Exception", ProfileManager.VERSION);
            CukaieManifest.LJFF().e(O.C("EffectExt isUnzipEffectResExistSync, effect id : ", effect.getEffectId(), " , exception : ", Log.getStackTraceString(e)));
            return false;
        }
    }

    public static final Object LIZ(Effect effect, ContinuationImpl continuationImpl) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new EffectExtKt$isUnzipEffectResExistAsync$2(effect, null), continuationImpl);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZJ(com.ss.android.ugc.effectmanager.effect.model.Effect r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.editSticker.effectPlatform.EffectExtKt$unzipEffectRes$1
            if (r0 == 0) goto L5d
            r5 = r7
            com.ss.android.ugc.aweme.editSticker.effectPlatform.EffectExtKt$unzipEffectRes$1 r5 = (com.ss.android.ugc.aweme.editSticker.effectPlatform.EffectExtKt$unzipEffectRes$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L5d
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r2 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r3 = 2
            r0 = 1
            if (r1 == 0) goto L28
            if (r1 == r0) goto L36
            if (r1 != r3) goto L63
            kotlin.ResultKt.throwOnFailure(r2)
        L25:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L28:
            kotlin.ResultKt.throwOnFailure(r2)
            r5.L$0 = r6
            r5.label = r0
            java.lang.Object r2 = LIZ(r6, r5)
            if (r2 != r4) goto L3d
            return r4
        L36:
            java.lang.Object r6 = r5.L$0
            com.ss.android.ugc.effectmanager.effect.model.Effect r6 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r6
            kotlin.ResultKt.throwOnFailure(r2)
        L3d:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r0 = r2.booleanValue()
            if (r0 == 0) goto L48
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L48:
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.editSticker.effectPlatform.EffectExtKt$unzipEffectRes$2 r1 = new com.ss.android.ugc.aweme.editSticker.effectPlatform.EffectExtKt$unzipEffectRes$2
            r0 = 0
            r1.<init>(r6, r0)
            r5.L$0 = r0
            r5.label = r3
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r5)
            if (r0 != r4) goto L25
            return r4
        L5d:
            com.ss.android.ugc.aweme.editSticker.effectPlatform.EffectExtKt$unzipEffectRes$1 r5 = new com.ss.android.ugc.aweme.editSticker.effectPlatform.EffectExtKt$unzipEffectRes$1
            r5.<init>(r7)
            goto L12
        L63:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.editSticker.effectPlatform.EffectExtKt.LIZJ(com.ss.android.ugc.effectmanager.effect.model.Effect, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
