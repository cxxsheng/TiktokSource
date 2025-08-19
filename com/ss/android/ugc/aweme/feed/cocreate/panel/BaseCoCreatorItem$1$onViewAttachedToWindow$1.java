package com.ss.android.ugc.aweme.feed.cocreate.panel;

import X.C0HHR;
import X.C1463605hP;
import X.C21618619cL;
import android.view.View;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.ugc.aweme.CoCreatorStruct;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.cocreate.panel.BaseCoCreatorItem$1$onViewAttachedToWindow$1", f = "CoCreatorItemVH.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes22.dex */
public final class BaseCoCreatorItem$1$onViewAttachedToWindow$1 extends SuspendLambda implements Function2<FollowStatus, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C21618619cL this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseCoCreatorItem$1$onViewAttachedToWindow$1(C21618619cL c21618619cL, Continuation<? super BaseCoCreatorItem$1$onViewAttachedToWindow$1> continuation) {
        super(2, continuation);
        this.this$0 = c21618619cL;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BaseCoCreatorItem$1$onViewAttachedToWindow$1 baseCoCreatorItem$1$onViewAttachedToWindow$1 = new BaseCoCreatorItem$1$onViewAttachedToWindow$1(this.this$0, continuation);
        baseCoCreatorItem$1$onViewAttachedToWindow$1.L$0 = obj;
        return baseCoCreatorItem$1$onViewAttachedToWindow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FollowStatus followStatus, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(followStatus, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        int i;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            FollowStatus followStatus = (FollowStatus) this.L$0;
            CoCreatorStruct coCreatorStruct = this.this$0.f4533m;
            if (coCreatorStruct != null) {
                str = coCreatorStruct.uid;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, followStatus.getUserId())) {
                CoCreatorStruct coCreatorStruct2 = this.this$0.f4533m;
                if (coCreatorStruct2 != null) {
                    coCreatorStruct2.followStatus = followStatus.getFollowStatus();
                }
                C21618619cL c21618619cL = this.this$0;
                CoCreatorStruct coCreatorStruct3 = c21618619cL.f4533m;
                if (coCreatorStruct3 != null) {
                    c21618619cL.k2(coCreatorStruct3);
                    if (C0HHR.LIZIZ(c21618619cL.b) && ((i = coCreatorStruct3.followStatus) == 1 || i == 2)) {
                        View itemView = c21618619cL.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                        C1463605hP.LIZ(itemView, "关注成功");
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
