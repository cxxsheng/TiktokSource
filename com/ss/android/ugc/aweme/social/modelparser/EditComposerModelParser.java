package com.ss.android.ugc.aweme.social.modelparser;

import X.C0G9Q;
import X.C0GU1;
import X.C0L7O;
import X.C0L9O;
import X.C0LA6;
import X.C0MDO;
import X.C1FEZ;
import X.C1G59;
import X.C530450KkS;
import X.C702820Ran;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.experiment.StoryOptimizeSwitch;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.social.infini.InfiniModelImagesParser;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes5.dex */
public final class EditComposerModelParser {
    public final Context LIZ;
    public final C0L7O LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final Workspace LJ;
    public final Pair<Integer, Integer> LJFF;

    public final Object LIZ(Continuation<? super Intent> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new EditComposerModelParser$composeIntent$2$1(this, cancellableContinuationImpl, null), 3, null);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:350:0x05d2  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x05fd  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0603  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x060b  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0611 A[PHI: r6
      0x0611: PHI (r6v3 java.lang.String) = (r6v2 java.lang.String), (r6v5 java.lang.String) binds: [B:371:0x060e, B:355:0x05e4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r4v40, types: [T, com.ss.android.ugc.aweme.familiar.canvas.CanvasExtra] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(android.content.Intent r39) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1658
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.modelparser.EditComposerModelParser.LIZJ(android.content.Intent):void");
    }

    public final Object LIZLLL(Intent intent, Continuation<? super Unit> continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new EditComposerModelParser$parseImages$2$1$1(this, safeContinuation, new C0G9Q(this.LIZIZ), intent, null), 3, null);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return orThrow;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(kotlin.jvm.functions.Function2<? super android.content.Intent, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r7, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.social.modelparser.EditComposerModelParser$composeVideoModel$1
            if (r0 == 0) goto L65
            r5 = r8
            com.ss.android.ugc.aweme.social.modelparser.EditComposerModelParser$composeVideoModel$1 r5 = (com.ss.android.ugc.aweme.social.modelparser.EditComposerModelParser$composeVideoModel$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L65
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r5.label
            r3 = 2
            r0 = 1
            if (r2 == 0) goto L38
            if (r2 == r0) goto L4d
            if (r2 != r3) goto L6b
            java.lang.Object r2 = r5.L$1
            java.lang.Object r0 = r5.L$0
            kotlin.ResultKt.throwOnFailure(r1)
        L29:
            android.content.Intent r0 = (android.content.Intent) r0
            r2.getClass()
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r1 = X.C750130TNw.LJII(r0)
            java.lang.String r0 = "fromIntent(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L38:
            kotlin.ResultKt.throwOnFailure(r1)
            X.0TNw r2 = new X.0TNw
            r2.<init>()
            r5.L$0 = r7
            r5.L$1 = r2
            r5.label = r0
            java.lang.Object r1 = r6.LIZ(r5)
            if (r1 != r4) goto L56
            return r4
        L4d:
            java.lang.Object r2 = r5.L$1
            java.lang.Object r7 = r5.L$0
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            kotlin.ResultKt.throwOnFailure(r1)
        L56:
            r5.L$0 = r1
            r5.L$1 = r2
            r5.label = r3
            java.lang.Object r0 = r7.invoke(r1, r5)
            if (r0 != r4) goto L63
            return r4
        L63:
            r0 = r1
            goto L29
        L65:
            com.ss.android.ugc.aweme.social.modelparser.EditComposerModelParser$composeVideoModel$1 r5 = new com.ss.android.ugc.aweme.social.modelparser.EditComposerModelParser$composeVideoModel$1
            r5.<init>(r6, r8)
            goto L12
        L6b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.modelparser.EditComposerModelParser.LIZIZ(kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object LJ(Intent intent, Continuation<? super Unit> continuation) {
        C702820Ran c702820Ran = new C702820Ran(this.LIZIZ);
        if (this.LIZIZ.LJII != null) {
            Context context = this.LIZ;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, C0MDO.LIZ, null, new ModelImportParser$parseImport$2$1(c702820Ran, (Activity) context, intent, safeContinuation, null), 2, null);
            Object orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            if (orThrow != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                orThrow = Unit.INSTANCE;
            }
            if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return orThrow;
            }
        }
        return Unit.INSTANCE;
    }

    public final Object LJFF(Intent intent, Continuation<? super Unit> continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        String str = this.LIZIZ.LIZ;
        if (str == null) {
            str = new String();
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new EditComposerModelParser$parseInfiniComposerShare$2$1(this, intent, safeContinuation, str, null), 3, null);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return orThrow;
        }
        return Unit.INSTANCE;
    }

    public final Object LJI(Intent intent, Continuation<? super Unit> continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        String str = this.LIZIZ.LIZ;
        if (str == null) {
            str = new String();
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new EditComposerModelParser$parseInfiniImages$2$1$1(this, safeContinuation, new InfiniModelImagesParser(this.LIZIZ, str), intent, str, null), 3, null);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return orThrow;
        }
        return Unit.INSTANCE;
    }

    public final Object LJII(C0LA6 c0la6, Continuation<? super Unit> continuation) {
        C0GU1 c0gu1LIZIZ;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        C1G59.LIZJ(C530450KkS.LIZIZ, "VideoComposerAdapter -> prepareInnerSource: start");
        if (StoryOptimizeSwitch.LJII()) {
            c0gu1LIZIZ = EffectPlatformExtension.LIZLLL();
        } else {
            c0gu1LIZIZ = EffectPlatformExtension.LIZIZ(this.LIZ, true, null);
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new EditComposerModelParser$prepareStickersSource$2$1(c0la6, safeContinuation, c0gu1LIZIZ, this, new LinkedHashMap(), null), 3, null);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return orThrow;
        }
        return Unit.INSTANCE;
    }

    public EditComposerModelParser(Context context, C0L7O modelWrapper, boolean z, int i) {
        boolean z2;
        if ((i & 4) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        z = (i & 8) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(modelWrapper, "modelWrapper");
        this.LIZ = context;
        this.LIZIZ = modelWrapper;
        this.LIZJ = z2;
        this.LIZLLL = z;
        this.LJ = C1FEZ.LIZ();
        this.LJFF = C0L9O.LIZ(context);
    }
}
