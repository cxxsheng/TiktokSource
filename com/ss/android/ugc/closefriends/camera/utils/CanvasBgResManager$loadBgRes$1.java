package com.ss.android.ugc.closefriends.camera.utils;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.closefriends.camera.utils.CanvasBgResManager", f = "CanvasBgResManager.kt", i = {}, l = {30}, m = "loadBgRes", n = {}, s = {})
/* loaded from: classes2.dex */
public final class CanvasBgResManager$loadBgRes$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CanvasBgResManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CanvasBgResManager$loadBgRes$1(CanvasBgResManager canvasBgResManager, Continuation<? super CanvasBgResManager$loadBgRes$1> continuation) {
        super(continuation);
        this.this$0 = canvasBgResManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, this);
    }
}
