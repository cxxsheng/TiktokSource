package com.ss.android.ugc.aweme.homepage.combine.data;

import com.bytedance.scene.Scene;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.combine.data.HomeCombineDataManager", f = "HomeCombineDataManager.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {201, 206}, m = "fetchDataInternal", n = {"this", "params", Scene.SCENE_SERVICE, "reqModules", "publicResultParams", "retryCount", "requestId", "requestTimestamp"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "J$0"})
/* loaded from: classes6.dex */
public final class HomeCombineDataManager$fetchDataInternal$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ HomeCombineDataManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeCombineDataManager$fetchDataInternal$1(HomeCombineDataManager homeCombineDataManager, Continuation<? super HomeCombineDataManager$fetchDataInternal$1> continuation) {
        super(continuation);
        this.this$0 = homeCombineDataManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJ(null, null, 0, this);
    }
}
