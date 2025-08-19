package com.ss.android.ugc.aweme.resize;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.resize.StickerBitmapResizeHelperKt$resizeStickerBitmaps$1", f = "StickerBitmapResizeHelper.kt", i = {0, 0}, l = {90}, m = "invokeSuspend", n = {"result", "index$iv"}, s = {"L$0", "I$1"})
/* loaded from: classes54.dex */
public final class StickerBitmapResizeHelperKt$resizeStickerBitmaps$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int[] $compileSize;
    public final /* synthetic */ List<String> $newPaths;
    public final /* synthetic */ List<String> $originPaths;
    public final /* synthetic */ Function1<List<String>, Unit> $resultProcessor;
    public final /* synthetic */ int $type;
    public int I$0;
    public int I$1;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StickerBitmapResizeHelperKt$resizeStickerBitmaps$1(List<String> list, Function1<? super List<String>, Unit> function1, List<String> list2, int[] iArr, int i, Continuation<? super StickerBitmapResizeHelperKt$resizeStickerBitmaps$1> continuation) {
        super(2, continuation);
        this.$newPaths = list;
        this.$resultProcessor = function1;
        this.$originPaths = list2;
        this.$compileSize = iArr;
        this.$type = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StickerBitmapResizeHelperKt$resizeStickerBitmaps$1(this.$newPaths, this.$resultProcessor, this.$originPaths, this.$compileSize, this.$type, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008e A[Catch: FileNotFoundException -> 0x00ec, TRY_ENTER, TRY_LEAVE, TryCatch #3 {FileNotFoundException -> 0x00ec, blocks: (B:17:0x0081, B:22:0x008e), top: B:52:0x0081 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0054 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.util.ArrayList] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0085 -> B:48:0x0088). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.resize.StickerBitmapResizeHelperKt$resizeStickerBitmaps$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
