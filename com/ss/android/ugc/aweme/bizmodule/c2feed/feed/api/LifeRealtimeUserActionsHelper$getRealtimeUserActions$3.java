package com.ss.android.ugc.aweme.bizmodule.c2feed.feed.api;

import com.bytedance.scene.Scene;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.bizmodule.c2feed.feed.api.LifeRealtimeUserActionsHelper", f = "LifeRealtimeUserActionsHelper.kt", i = {0, 0, 0, 0}, l = {199}, m = "getRealtimeUserActions", n = {"pageType", Scene.SCENE_SERVICE, "realtimeActions", "pullType"}, s = {"L$0", "L$1", "L$2", "I$0"})
/* loaded from: classes17.dex */
public final class LifeRealtimeUserActionsHelper$getRealtimeUserActions$3 extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;

    public LifeRealtimeUserActionsHelper$getRealtimeUserActions$3(Continuation<? super LifeRealtimeUserActionsHelper$getRealtimeUserActions$3> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return LifeRealtimeUserActionsHelper.LIZ(null, 0, null, this);
    }
}
