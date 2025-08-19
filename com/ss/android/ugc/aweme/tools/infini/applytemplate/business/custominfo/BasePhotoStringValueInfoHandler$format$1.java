package com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.BasePhotoStringValueInfoHandler", f = "ITemplateCustomInfoHandler.kt", i = {0, 0, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3}, l = {128, 132, 140, 149}, m = "format$suspendImpl", n = {"$this", "customSlotInfo", "$this", "customSlotInfo", "value", "$this", "customSlotInfo", "value", "textStickerMap", "$this", "customSlotInfo", "value", "textStickerMap", "$this$format_u24lambda_u244", "$this$format_u24lambda_u244_u24lambda_u243_u24lambda_u242", "stickerName"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$5", "L$7", "L$8"})
/* loaded from: classes5.dex */
public final class BasePhotoStringValueInfoHandler$format$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public Object L$8;
    public Object L$9;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ BasePhotoStringValueInfoHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePhotoStringValueInfoHandler$format$1(BasePhotoStringValueInfoHandler basePhotoStringValueInfoHandler, Continuation<? super BasePhotoStringValueInfoHandler$format$1> continuation) {
        super(continuation);
        this.this$0 = basePhotoStringValueInfoHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return BasePhotoStringValueInfoHandler.LIZLLL(this.this$0, null, null, this);
    }
}
