package com.ss.android.ugc.aweme.poi.bridge.xbridge;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeCreationAssetMethod", f = "LifeCreationAssetMethod.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {271, 288}, m = "handleEditResult", n = {"this", "result", "context", "externalService", "params", "callback", "itemList", "picItem", "this", "result", "context", "externalService", "callback", "itemList", "videoItem"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7"})
/* loaded from: classes5.dex */
public final class LifeCreationAssetMethod$handleEditResult$1 extends ContinuationImpl {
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
    public final /* synthetic */ LifeCreationAssetMethod this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeCreationAssetMethod$handleEditResult$1(LifeCreationAssetMethod lifeCreationAssetMethod, Continuation<? super LifeCreationAssetMethod$handleEditResult$1> continuation) {
        super(continuation);
        this.this$0 = lifeCreationAssetMethod;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(null, null, null, null, null, this);
    }
}
