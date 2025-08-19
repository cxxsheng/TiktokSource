package com.bytedance.android.xr.widget;

import android.graphics.Bitmap;
import com.bytedance.android.xr.utils.XrViewUtils;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.bytedance.android.xr.widget.GroupCallPushAvatarView$loadCallerAvatar$1", f = "GroupCallPushAvatarView.kt", i = {}, l = {IMOptSubThreadExperiment.ALL_OPEN, 64}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class GroupCallPushAvatarView$loadCallerAvatar$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $callerUrl;
    public Object L$0;
    public int label;
    public final /* synthetic */ GroupCallPushAvatarView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupCallPushAvatarView$loadCallerAvatar$1(GroupCallPushAvatarView groupCallPushAvatarView, String str, Continuation<? super GroupCallPushAvatarView$loadCallerAvatar$1> continuation) {
        super(2, continuation);
        this.this$0 = groupCallPushAvatarView;
        this.$callerUrl = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupCallPushAvatarView$loadCallerAvatar$1(this.this$0, this.$callerUrl, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.android.xr.widget.GroupCallPushAvatarView$loadCallerAvatar$1$1", f = "GroupCallPushAvatarView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.xr.widget.GroupCallPushAvatarView$loadCallerAvatar$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ GroupCallPushAvatarView this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(GroupCallPushAvatarView groupCallPushAvatarView, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = groupCallPushAvatarView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                GroupCallPushAvatarView groupCallPushAvatarView = this.this$0;
                if (groupCallPushAvatarView.a != null) {
                    groupCallPushAvatarView.requestLayout();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GroupCallPushAvatarView groupCallPushAvatarView;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            groupCallPushAvatarView = (GroupCallPushAvatarView) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            groupCallPushAvatarView = this.this$0;
            String str = this.$callerUrl;
            this.L$0 = groupCallPushAvatarView;
            this.label = 1;
            obj = XrViewUtils.LIZJ(str, "GroupCallPushAvatarView", this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        groupCallPushAvatarView.a = (Bitmap) obj;
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
        this.L$0 = null;
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
