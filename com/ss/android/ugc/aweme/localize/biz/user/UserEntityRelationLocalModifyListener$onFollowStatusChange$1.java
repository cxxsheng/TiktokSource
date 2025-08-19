package com.ss.android.ugc.aweme.localize.biz.user;

import androidx.core.view.MotionEventCompat;
import com.bytedance.scene.Scene;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.biz.user.UserEntityRelationLocalModifyListener", f = "UserEntityRelationLocalModifyListener.kt", i = {0, 0, 0}, l = {MotionEventCompat.AXIS_GENERIC_8, MotionEventCompat.AXIS_GENERIC_14}, m = "onFollowStatusChange", n = {"this", Scene.SCENE_SERVICE, "model"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes54.dex */
public final class UserEntityRelationLocalModifyListener$onFollowStatusChange$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ UserEntityRelationLocalModifyListener this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserEntityRelationLocalModifyListener$onFollowStatusChange$1(UserEntityRelationLocalModifyListener userEntityRelationLocalModifyListener, Continuation<? super UserEntityRelationLocalModifyListener$onFollowStatusChange$1> continuation) {
        super(continuation);
        this.this$0 = userEntityRelationLocalModifyListener;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, null, this);
    }
}
