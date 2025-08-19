package com.ss.android.ugc.aweme.im.format.rips.publish;

import X.C1751770vZs;
import X.C2031507qo;
import X.C2522909ns;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.format.base.network.ExtraResponse;
import com.ss.android.ugc.aweme.im.format.utils.FormatRoomApi;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.format.rips.publish.FormatPublishHelper$publishMsgListV2$currentJob$1$1$publishId$1", f = "FormatPublishHelper.kt", i = {}, l = {185}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class FormatPublishHelper$publishMsgListV2$currentJob$1$1$publishId$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Long>, Object> {
    public final /* synthetic */ Long $avatarUid;
    public final /* synthetic */ List<C2522909ns> $contentList;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatPublishHelper$publishMsgListV2$currentJob$1$1$publishId$1(Long l, List<C2522909ns> list, Continuation<? super FormatPublishHelper$publishMsgListV2$currentJob$1$1$publishId$1> continuation) {
        super(2, continuation);
        this.$avatarUid = l;
        this.$contentList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FormatPublishHelper$publishMsgListV2$currentJob$1$1$publishId$1(this.$avatarUid, this.$contentList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Long> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.09Az] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final long jLongValue;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            FormatRoomApi formatRoomApi = C1751770vZs.LIZ;
            Long l = this.$avatarUid;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            final List<C2522909ns> list = this.$contentList;
            this.label = 1;
            obj = C1751770vZs.LIZ.getPublishVideoInfo(new Object(jLongValue, list) { // from class: X.09Az

                @SerializedName("avatar_uid")
                public final long LIZ;

                @SerializedName("message_data")
                public final List<C2522909ns> LIZIZ;

                public final Object[] LIZ() {
                    return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ};
                }

                public final boolean equals(Object obj2) {
                    if (this == obj2) {
                        return true;
                    }
                    if (obj2 instanceof C2371809Az) {
                        return CheckNpe.checkEqual(((C2371809Az) obj2).LIZ(), LIZ());
                    }
                    return false;
                }

                public final int hashCode() {
                    return Objects.hash(LIZ());
                }

                public final String toString() {
                    return CheckNpe.toStringFormat("GetPublishVideoRequest:%s,%s", LIZ());
                }

                {
                    Intrinsics.checkNotNullParameter(list, "messageData");
                    this.LIZ = jLongValue;
                    this.LIZIZ = list;
                }
            }, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Boxing.boxLong(((C2031507qo) ((ExtraResponse) obj).LIZ).LIZIZ());
    }
}
