package com.ss.android.ugc.gamora.editor.cover.text.effect;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.cover.text.effect.EffectTextMgr$getEffectTextDataFromNet$1", f = "EffectTextMgr.kt", i = {1}, l = {215, 217, 228}, m = "invokeSuspend", n = {"srcFontData"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class EffectTextMgr$getEffectTextDataFromNet$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $download;
    public final /* synthetic */ String $fontPanel;
    public final /* synthetic */ String $stylePanel;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ EffectTextMgr this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EffectTextMgr$getEffectTextDataFromNet$1(EffectTextMgr effectTextMgr, String str, boolean z, String str2, Continuation<? super EffectTextMgr$getEffectTextDataFromNet$1> continuation) {
        super(2, continuation);
        this.this$0 = effectTextMgr;
        this.$fontPanel = str;
        this.$download = z;
        this.$stylePanel = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EffectTextMgr$getEffectTextDataFromNet$1(this.this$0, this.$fontPanel, this.$download, this.$stylePanel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01b5 A[EDGE_INSN: B:57:0x01b5->B:53:0x01b5 BREAK  A[LOOP:1: B:42:0x0160->B:59:?]] */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[PHI: r9 r10
      PHI (r9v3 com.ss.android.ugc.gamora.editor.cover.text.effect.EffectTextMgr) = 
      (r9v2 com.ss.android.ugc.gamora.editor.cover.text.effect.EffectTextMgr)
      (r9v5 com.ss.android.ugc.gamora.editor.cover.text.effect.EffectTextMgr)
     binds: [B:29:0x00dd, B:9:0x0026] A[DONT_GENERATE, DONT_INLINE]
      PHI (r10v2 java.util.Iterator) = (r10v1 java.util.Iterator), (r10v3 java.util.Iterator) binds: [B:29:0x00dd, B:9:0x0026] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x010e -> B:8:0x0020). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.cover.text.effect.EffectTextMgr$getEffectTextDataFromNet$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
