package com.bytedance.android.ug.legacy.desktopguide.requestmethod;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.ug.legacy.desktopguide.requestmethod.DesktopAppNormalRequestMethod", f = "DesktopAppNormalRequestMethod.kt", i = {0, 0}, l = {79}, m = "requestData", n = {"this", "sceneDesktopRequestData"}, s = {"L$0", "L$1"})
/* loaded from: classes19.dex */
public final class DesktopAppNormalRequestMethod$requestData$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DesktopAppNormalRequestMethod this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DesktopAppNormalRequestMethod$requestData$1(DesktopAppNormalRequestMethod desktopAppNormalRequestMethod, Continuation<? super DesktopAppNormalRequestMethod$requestData$1> continuation) {
        super(continuation);
        this.this$0 = desktopAppNormalRequestMethod;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, this);
    }
}
