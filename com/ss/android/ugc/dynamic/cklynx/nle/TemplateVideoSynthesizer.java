package com.ss.android.ugc.dynamic.cklynx.nle;

import X.AbstractC1388270m7a;
import X.C1388430m7q;
import android.os.CancellationSignal;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;

/* loaded from: classes24.dex */
public final class TemplateVideoSynthesizer {
    public static final TemplateVideoSynthesizer LIZ = new TemplateVideoSynthesizer();
    public static final Map<String, CancellationSignal> LIZIZ = new LinkedHashMap();
    public static int LIZJ;

    public static final void LIZLLL(INLEMediaSession iNLEMediaSession, NLEEditor nLEEditor) {
        INLEPlayer iNLEPlayerLJIIIIZZ = iNLEMediaSession.LJIIIIZZ();
        if (iNLEPlayerLJIIIIZZ != null) {
            iNLEPlayerLJIIIIZZ.LLILZ();
        }
        INLEPlayer iNLEPlayerLJIIIIZZ2 = iNLEMediaSession.LJIIIIZZ();
        if (iNLEPlayerLJIIIIZZ2 != null) {
            iNLEPlayerLJIIIIZZ2.S0();
        }
        INLEPlayer iNLEPlayerLJIIIIZZ3 = iNLEMediaSession.LJIIIIZZ();
        if (iNLEPlayerLJIIIIZZ3 != null) {
            iNLEPlayerLJIIIIZZ3.destroy();
        }
        nLEEditor.LIZLLL();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZIZ(final java.lang.String r10, kotlin.coroutines.Continuation<? super X.AbstractC1388270m7a<com.ss.android.ugc.effectmanager.effect.model.Effect>> r11) {
        /*
            com.ss.android.ugc.dynamic.cklynx.nle.TemplateVideoSynthesizer r1 = com.ss.android.ugc.dynamic.cklynx.nle.TemplateVideoSynthesizer.LIZ
            r0 = 647(0x287, float:9.07E-43)
            kotlin.jvm.internal.AFLambdaS356S0000000_4 r7 = kotlin.jvm.internal.AFLambdaS356S0000000_4.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS356S0000000_4 r7 = (kotlin.jvm.internal.AFLambdaS356S0000000_4) r7
            r1.getClass()
            kotlin.coroutines.SafeContinuation r3 = new kotlin.coroutines.SafeContinuation
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r11)
            r3.<init>(r0)
            X.0KkS r6 = X.C530450KkS.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "enter fetchEffect effectId:"
            r1.append(r0)
            r1.append(r10)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r5 = "TemplateVideoSynthesizer"
            X.C1G59.LJIILJJIL(r6, r5, r0)
            android.app.Application r2 = X.C2268221DjV.LIZIZ()
            java.lang.String r0 = "getApplication(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            r0 = 411(0x19b, float:5.76E-43)
            kotlin.jvm.internal.AFLambdaS387S0000000_29 r1 = kotlin.jvm.internal.AFLambdaS387S0000000_29.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS387S0000000_29 r1 = (kotlin.jvm.internal.AFLambdaS387S0000000_29) r1
            r0 = 1
            X.0GU1 r8 = com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension.LIZIZ(r2, r0, r1)
            kotlin.Lazy r0 = com.ss.android.ugc.dynamic.cklynx.nle.GlobalEffectCache.LIZ
            java.lang.String r0 = "effectId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            kotlin.Lazy r9 = com.ss.android.ugc.dynamic.cklynx.nle.GlobalEffectCache.LIZIZ
            java.lang.Object r0 = r9.getValue()
            java.util.Map r0 = (java.util.Map) r0
            java.lang.Object r0 = r0.get(r10)
            java.lang.ref.SoftReference r0 = (java.lang.ref.SoftReference) r0
            r2 = 0
            if (r0 == 0) goto L61
            java.lang.Object r2 = r0.get()
            com.ss.android.ugc.effectmanager.effect.model.Effect r2 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r2
        L61:
            java.lang.String r4 = ""
            if (r0 == 0) goto L67
            if (r2 != 0) goto L9c
        L67:
            kotlin.Lazy r0 = com.ss.android.ugc.dynamic.cklynx.nle.GlobalEffectCache.LIZ
            java.lang.Object r0 = r0.getValue()
            com.bytedance.keva.Keva r0 = (com.bytedance.keva.Keva) r0
            java.lang.String r2 = r0.getString(r10, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            int r0 = r2.length()
            if (r0 == 0) goto Lce
            kotlin.Lazy r0 = com.ss.android.ugc.dynamic.cklynx.nle.GlobalEffectCache.LIZJ
            java.lang.Object r1 = r0.getValue()
            com.google.gson.Gson r1 = (com.google.gson.Gson) r1
            java.lang.Class<com.ss.android.ugc.effectmanager.effect.model.Effect> r0 = com.ss.android.ugc.effectmanager.effect.model.Effect.class
            java.lang.Object r2 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r1, r2, r0)
            com.ss.android.ugc.effectmanager.effect.model.Effect r2 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r2
            if (r2 == 0) goto Lce
            java.lang.Object r1 = r9.getValue()
            java.util.Map r1 = (java.util.Map) r1
            java.lang.ref.SoftReference r0 = new java.lang.ref.SoftReference
            r0.<init>(r2)
            r1.put(r10, r0)
        L9c:
            boolean r0 = r8.LJIJI(r2)
            if (r0 == 0) goto Lce
            X.0m7Y r0 = new X.0m7Y
            r0.<init>(r2)
            kotlin.Result.m1866constructorimpl(r0)
            r3.resumeWith(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "fetchEffect hit cache effectId:"
            r1.append(r0)
            r1.append(r10)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1G59.LJIILJJIL(r6, r5, r0)
        Lc0:
            java.lang.Object r1 = r3.getOrThrow()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto Lcd
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r11)
        Lcd:
            return r1
        Lce:
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0RZS r0 = r0.LJIILLIIL()
            X.0RRU r0 = r0.getEffectService()
            com.ss.android.ugc.aweme.sticker.fetcher.IStickerFetchWithMusic r1 = r0.stickerFetcher(r8)
            X.0m7Z r0 = new X.0m7Z
            r0.<init>()
            r1.fetchEffect(r10, r4, r0)
            goto Lc0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.dynamic.cklynx.nle.TemplateVideoSynthesizer.LIZIZ(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void LJ(AtomicBoolean atomicBoolean, Continuation<? super AbstractC1388270m7a<String>> continuation, AbstractC1388270m7a<String> abstractC1388270m7a) {
        if (atomicBoolean.compareAndSet(false, true)) {
            Result.m1866constructorimpl(abstractC1388270m7a);
            continuation.resumeWith(abstractC1388270m7a);
        }
    }

    public static Object LJFF(C1388430m7q c1388430m7q, CancellationSignal cancellationSignal, Function1 function1, Continuation continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new TemplateVideoSynthesizer$synthesize$2(c1388430m7q, cancellationSignal, function1, null), continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0153  */
    /* JADX WARN: Type inference failed for: r14v6, types: [com.bytedance.ies.nle.editor_jni.INLEMediaSession] */
    /* JADX WARN: Type inference failed for: r14v8, types: [com.bytedance.ies.nle.editor_jni.INLEMediaSession] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x00af -> B:12:0x0038). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00de -> B:27:0x00f8). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.util.List r12, com.bytedance.ies.nle.editor_jni.NLEEditor r13, com.bytedance.ies.nlemediajava.nlesession.NLEMediaSessionJava r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.dynamic.cklynx.nle.TemplateVideoSynthesizer.LIZ(java.util.List, com.bytedance.ies.nle.editor_jni.NLEEditor, com.bytedance.ies.nlemediajava.nlesession.NLEMediaSessionJava, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0324  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(com.bytedance.ies.nle.editor_jni.NLETemplateModel r31, X.C1388430m7q r32, android.os.CancellationSignal r33, kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r34, kotlin.coroutines.Continuation<? super X.AbstractC1388270m7a<java.lang.String>> r35) {
        /*
            Method dump skipped, instructions count: 819
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.dynamic.cklynx.nle.TemplateVideoSynthesizer.LIZJ(com.bytedance.ies.nle.editor_jni.NLETemplateModel, X.0m7q, android.os.CancellationSignal, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
