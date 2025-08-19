package com.bytedance.android.ug.legacy.api.desktopguide;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager", f = "DesktopAppManager.kt", i = {0}, l = {754}, m = "getServerSceneStrategyConfig", n = {"sceneDesktopRequestData"}, s = {"L$0"})
/* loaded from: classes19.dex */
public final class DesktopAppManager$getServerSceneStrategyConfig$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DesktopAppManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DesktopAppManager$getServerSceneStrategyConfig$1(DesktopAppManager desktopAppManager, Continuation<? super DesktopAppManager$getServerSceneStrategyConfig$1> continuation) {
        super(continuation);
        this.this$0 = desktopAppManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIJ(null, null, this);
    }
}
