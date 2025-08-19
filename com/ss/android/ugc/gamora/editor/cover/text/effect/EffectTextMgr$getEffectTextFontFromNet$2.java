package com.ss.android.ugc.gamora.editor.cover.text.effect;

import com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextFontBean;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.cover.text.effect.EffectTextMgr$getEffectTextFontFromNet$2", f = "EffectTextMgr.kt", i = {1, 1, 1}, l = {298, 301}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u241", "needDownloadBeans", "it"}, s = {"L$1", "L$2", "L$4"})
/* loaded from: classes10.dex */
public final class EffectTextMgr$getEffectTextFontFromNet$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends EffectTextFontBean>>, Object> {
    public final /* synthetic */ boolean $download;
    public final /* synthetic */ String $panel;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public boolean Z$0;
    public int label;
    public final /* synthetic */ EffectTextMgr this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EffectTextMgr$getEffectTextFontFromNet$2(EffectTextMgr effectTextMgr, String str, boolean z, Continuation<? super EffectTextMgr$getEffectTextFontFromNet$2> continuation) {
        super(2, continuation);
        this.this$0 = effectTextMgr;
        this.$panel = str;
        this.$download = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EffectTextMgr$getEffectTextFontFromNet$2(this.this$0, this.$panel, this.$download, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends EffectTextFontBean>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<EffectTextFontBean>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<EffectTextFontBean>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0077 A[Catch: Exception -> 0x00eb, TryCatch #0 {Exception -> 0x00eb, blocks: (B:22:0x0092, B:23:0x0095, B:17:0x0071, B:19:0x0077, B:28:0x00a4, B:29:0x00ab, B:31:0x00b1, B:32:0x00d8, B:25:0x009d, B:15:0x005e, B:16:0x0061, B:10:0x002c, B:12:0x0058), top: B:37:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009d A[Catch: Exception -> 0x00eb, TryCatch #0 {Exception -> 0x00eb, blocks: (B:22:0x0092, B:23:0x0095, B:17:0x0071, B:19:0x0077, B:28:0x00a4, B:29:0x00ab, B:31:0x00b1, B:32:0x00d8, B:25:0x009d, B:15:0x005e, B:16:0x0061, B:10:0x002c, B:12:0x0058), top: B:37:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a2  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x008f -> B:23:0x0095). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.cover.text.effect.EffectTextMgr$getEffectTextFontFromNet$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
