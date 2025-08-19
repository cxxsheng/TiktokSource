package com.ss.android.ugc.aweme.localize.biz.friend;

import androidx.core.view.MotionEventCompat;
import com.bytedance.scene.Scene;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.biz.friend.FriendEntityRelationLocalModifyListener", f = "FriendEntityRelationLocalModifyListener.kt", i = {1, 1, 1, 1}, l = {MotionEventCompat.AXIS_TILT, 30, MotionEventCompat.AXIS_GENERIC_4}, m = "onFollowStatusChange", n = {"this", Scene.SCENE_SERVICE, "model", "isBizAccount"}, s = {"L$0", "L$1", "L$2", "I$0"})
/* loaded from: classes54.dex */
public final class FriendEntityRelationLocalModifyListener$onFollowStatusChange$1 extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FriendEntityRelationLocalModifyListener this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FriendEntityRelationLocalModifyListener$onFollowStatusChange$1(FriendEntityRelationLocalModifyListener friendEntityRelationLocalModifyListener, Continuation<? super FriendEntityRelationLocalModifyListener$onFollowStatusChange$1> continuation) {
        super(continuation);
        this.this$0 = friendEntityRelationLocalModifyListener;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, null, this);
    }
}
