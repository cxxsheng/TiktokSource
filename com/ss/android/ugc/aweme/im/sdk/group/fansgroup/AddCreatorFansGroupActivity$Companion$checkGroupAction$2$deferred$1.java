package com.ss.android.ugc.aweme.im.sdk.group.fansgroup;

import X.C559630LqQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.api.CreatorFansGroupApi;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GroupActionCheckResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.group.fansgroup.AddCreatorFansGroupActivity$Companion$checkGroupAction$2$deferred$1", f = "AddCreatorFansGroupActivity.kt", i = {}, l = {278}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class AddCreatorFansGroupActivity$Companion$checkGroupAction$2$deferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GroupActionCheckResponse>, Object> {
    public final /* synthetic */ int $source;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddCreatorFansGroupActivity$Companion$checkGroupAction$2$deferred$1(int i, Continuation<? super AddCreatorFansGroupActivity$Companion$checkGroupAction$2$deferred$1> continuation) {
        super(2, continuation);
        this.$source = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AddCreatorFansGroupActivity$Companion$checkGroupAction$2$deferred$1(this.$source, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GroupActionCheckResponse> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                CreatorFansGroupApi.LIZ.getClass();
                CreatorFansGroupApi creatorFansGroupApiLIZ = CreatorFansGroupApi.Companion.LIZ();
                Integer numBoxInt = Boxing.boxInt(1);
                Integer numBoxInt2 = Boxing.boxInt(this.$source);
                Integer numBoxInt3 = Boxing.boxInt(5);
                this.label = 1;
                obj = creatorFansGroupApiLIZ.getGroupActionCheck(numBoxInt, numBoxInt2, numBoxInt3, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return (GroupActionCheckResponse) obj;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.fan.AddCreatorFansGroupActivity$Companion$checkGroupAction$2$deferred$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
            return null;
        }
    }
}
