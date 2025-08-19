package com.ss.android.ugc.gamora.editor.cover.text.effect;

import com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextBean;
import com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextFontBean;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.cover.text.effect.EffectTextMgr$getEffectTextFromNet$2", f = "EffectTextMgr.kt", i = {0, 1, 1, 1, 1, 2, 2, 2}, l = {262, 265, 268}, m = "invokeSuspend", n = {"panelData", "panelData", "$this$invokeSuspend_u24lambda_u241", "needDownloadBeans", "it", "panelData", "$this$invokeSuspend_u24lambda_u241", "needDownloadBeans"}, s = {"L$0", "L$0", "L$3", "L$4", "L$6", "L$0", "L$3", "L$4"})
/* loaded from: classes10.dex */
public final class EffectTextMgr$getEffectTextFromNet$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends EffectTextBean>>, Object> {
    public final /* synthetic */ boolean $download;
    public final /* synthetic */ List<EffectTextFontBean> $fontBeanList;
    public final /* synthetic */ String $panel;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public boolean Z$0;
    public int label;
    public final /* synthetic */ EffectTextMgr this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EffectTextMgr$getEffectTextFromNet$2(EffectTextMgr effectTextMgr, String str, boolean z, List<EffectTextFontBean> list, Continuation<? super EffectTextMgr$getEffectTextFromNet$2> continuation) {
        super(2, continuation);
        this.this$0 = effectTextMgr;
        this.$panel = str;
        this.$download = z;
        this.$fontBeanList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EffectTextMgr$getEffectTextFromNet$2(this.this$0, this.$panel, this.$download, this.$fontBeanList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends EffectTextBean>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<EffectTextBean>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<EffectTextBean>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00b9 A[Catch: Exception -> 0x0155, TryCatch #2 {Exception -> 0x0155, blocks: (B:8:0x002b, B:24:0x00b3, B:26:0x00b9, B:40:0x010b, B:41:0x0112, B:43:0x0118, B:44:0x013f, B:45:0x0151, B:22:0x009f, B:23:0x00a2, B:17:0x006b, B:19:0x0099), top: B:56:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e2 A[Catch: Exception -> 0x0157, TryCatch #1 {Exception -> 0x0157, blocks: (B:30:0x00da, B:32:0x00e2, B:33:0x00eb), top: B:54:0x00da }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00eb A[Catch: Exception -> 0x0157, TryCatch #1 {Exception -> 0x0157, blocks: (B:30:0x00da, B:32:0x00e2, B:33:0x00eb), top: B:54:0x00da }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0109  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00e2 -> B:24:0x00b3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0102 -> B:36:0x0105). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.cover.text.effect.EffectTextMgr$getEffectTextFromNet$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
