package com.ss.android.ugc.aweme.im.sdk.group.tag;

import X.C1748920vVH;
import X.C1749220vVl;
import X.C1749500vWD;
import com.bd.im.model.group.tag.UserTagModel;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagRequestParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagFromCacheDBChain$process$2", f = "GetGroupMemberTagEngine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes29.dex */
public final class GroupMemberTagFromCacheDBChain$process$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1749500vWD $contextParams;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupMemberTagFromCacheDBChain$process$2(C1749500vWD c1749500vWD, Continuation<? super GroupMemberTagFromCacheDBChain$process$2> continuation) {
        super(2, continuation);
        this.$contextParams = c1749500vWD;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupMemberTagFromCacheDBChain$process$2(this.$contextParams, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.ArrayList] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ?? EmptyList;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1749500vWD c1749500vWD = this.$contextParams;
            GroupMemberTagRequestParams groupMemberTagRequestParams = c1749500vWD.LIZIZ;
            if (groupMemberTagRequestParams.LJIIIIZZ == GroupMemberTagRequestParams.ResultType.MEMBER) {
                List<IMMember> list = c1749500vWD.LIZJ.LIZIZ;
                if (list != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        if (((IMMember) obj2).getTagModelMap() == null) {
                            arrayList.add(obj2);
                        }
                    }
                    EmptyList = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String secUid = ((IMContact) it.next()).getSecUid();
                        if (secUid != null) {
                            EmptyList.add(secUid);
                        }
                    }
                } else {
                    EmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                Map<String, Map<String, UserTagModel>> mapLIZIZ = C1748920vVH.LIZIZ(groupMemberTagRequestParams.LIZIZ, EmptyList);
                C1749220vVl c1749220vVl = this.$contextParams.LIZJ;
                c1749220vVl.getClass();
                Intrinsics.checkNotNullParameter(mapLIZIZ, "<set-?>");
                c1749220vVl.LIZJ = mapLIZIZ;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
