package com.ss.android.ugc.aweme.im.sdk.group.utils;

import X.C0FQE;
import X.C1723450uqC;
import X.C1748690vUu;
import X.C1838840xqJ;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.group.utils.GroupInfoHelper$getNonPublicGroupCount$1", f = "GroupInfoHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class GroupInfoHelper$getNonPublicGroupCount$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<Integer, Unit> $callback;
    public final /* synthetic */ int $maxCount;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GroupInfoHelper$getNonPublicGroupCount$1(int i, Function1<? super Integer, Unit> function1, Continuation<? super GroupInfoHelper$getNonPublicGroupCount$1> continuation) {
        super(2, continuation);
        this.$maxCount = i;
        this.$callback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GroupInfoHelper$getNonPublicGroupCount$1 groupInfoHelper$getNonPublicGroupCount$1 = new GroupInfoHelper$getNonPublicGroupCount$1(this.$maxCount, this.$callback, continuation);
        groupInfoHelper$getNonPublicGroupCount$1.L$0 = obj;
        return groupInfoHelper$getNonPublicGroupCount$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int size;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.L$0;
            final Ref.IntRef intRef = new Ref.IntRef();
            int i = this.$maxCount;
            if (i < 0) {
                i = UserPublishActiveness.INVALID_VALUE;
            }
            long sortOrder = Long.MAX_VALUE;
            boolean z = true;
            int i2 = 0;
            while (intRef.element < i) {
                List<Conversation> listLJIILLIIL = C1723450uqC.LIZ().LJIILLIIL(sortOrder, Long.parseLong(C0FQE.LIZ()), 1, 100);
                if (listLJIILLIIL != null) {
                    size = listLJIILLIIL.size();
                } else {
                    size = 0;
                }
                if (C1748690vUu.LIZIZ(listLJIILLIIL)) {
                    Intrinsics.checkNotNull(listLJIILLIIL);
                    sortOrder = ((Conversation) listLJIILLIIL.get(size - 1)).getSortOrder();
                } else {
                    sortOrder = 0;
                }
                if (size == 100 && sortOrder > 0) {
                    z = true;
                } else {
                    z = false;
                }
                i2++;
                if (listLJIILLIIL != null) {
                    for (Conversation conversation : listLJIILLIIL) {
                        if (ConversationExtKt.LLJJ(conversation) && ConversationExtKt.LLILL(conversation) && !C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversation)) {
                            intRef.element++;
                        }
                    }
                }
                if (i2 >= 20 || !z) {
                    break;
                }
            }
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_CHAT;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getNonPublicGroupCount maxCount:");
            sb.append(this.$maxCount);
            sb.append(", fetchCount:");
            sb.append(i2);
            sb.append(", hasMore:");
            sb.append(z);
            sb.append(", nextCursor:");
            sb.append(sortOrder);
            sb.append(", result totalCount:");
            sb.append(intRef.element);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            final Function1<Integer, Unit> function1 = this.$callback;
            NoticeSessionUtilsKt.runOnMain(obj2, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.group.utils.GroupInfoHelper$getNonPublicGroupCount$1.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    function1.invoke(Integer.valueOf(intRef.element));
                    return Unit.INSTANCE;
                }
            });
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
