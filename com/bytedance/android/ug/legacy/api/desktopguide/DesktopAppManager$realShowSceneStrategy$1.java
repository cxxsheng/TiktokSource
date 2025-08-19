package com.bytedance.android.ug.legacy.api.desktopguide;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager", f = "DesktopAppManager.kt", i = {0, 0, 0, 0}, l = {490}, m = "realShowSceneStrategy", n = {"this", "sceneDesktopRequestData", "sceneName", "sceneStrategyConfig"}, s = {"L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes19.dex */
public final class DesktopAppManager$realShowSceneStrategy$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DesktopAppManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DesktopAppManager$realShowSceneStrategy$1(DesktopAppManager desktopAppManager, Continuation<? super DesktopAppManager$realShowSceneStrategy$1> continuation) {
        super(continuation);
        this.this$0 = desktopAppManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIILL(null, this);
    }
}
