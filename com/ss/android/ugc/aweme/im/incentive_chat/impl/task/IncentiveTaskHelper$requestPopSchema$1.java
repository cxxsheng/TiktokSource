package com.ss.android.ugc.aweme.im.incentive_chat.impl.task;

import com.bytedance.scene.Scene;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.incentive_chat.impl.task.IncentiveTaskHelper", f = "IncentiveTaskHelper.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {95, 124}, m = "requestPopSchema", n = {"this", "group", Scene.SCENE_SERVICE, "taskId", "timeOut", "popValidTimeFromReward", "startTime", "round", "this", "group", Scene.SCENE_SERVICE, "taskId", "timeOut", "popValidTimeFromReward", "startTime", "round"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "J$0", "I$2", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "J$0", "I$2"})
/* loaded from: classes47.dex */
public final class IncentiveTaskHelper$requestPopSchema$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public int I$2;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ IncentiveTaskHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveTaskHelper$requestPopSchema$1(IncentiveTaskHelper incentiveTaskHelper, Continuation<? super IncentiveTaskHelper$requestPopSchema$1> continuation) {
        super(continuation);
        this.this$0 = incentiveTaskHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, null, this);
    }
}
