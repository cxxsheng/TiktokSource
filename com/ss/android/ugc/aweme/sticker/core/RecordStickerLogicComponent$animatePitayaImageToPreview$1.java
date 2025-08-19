package com.ss.android.ugc.aweme.sticker.core;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent", f = "RecordStickerLogicComponent.kt", i = {0, 0, 0}, l = {2395}, m = "animatePitayaImageToPreview", n = {"this", "key", "sticker"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes9.dex */
public final class RecordStickerLogicComponent$animatePitayaImageToPreview$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ RecordStickerLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordStickerLogicComponent$animatePitayaImageToPreview$1(RecordStickerLogicComponent recordStickerLogicComponent, Continuation<? super RecordStickerLogicComponent$animatePitayaImageToPreview$1> continuation) {
        super(continuation);
        this.this$0 = recordStickerLogicComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.h1(null, null, null, null, null, this, null);
    }
}
