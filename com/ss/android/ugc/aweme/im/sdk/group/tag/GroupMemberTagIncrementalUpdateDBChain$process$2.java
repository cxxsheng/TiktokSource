package com.ss.android.ugc.aweme.im.sdk.group.tag;

import X.C1748920vVH;
import X.C1749220vVl;
import X.C1749500vWD;
import X.C1750190vXK;
import com.bd.im.model.group.tag.TagItem;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagIncrementalUpdateDBChain$process$2", f = "GetGroupMemberTagEngine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes29.dex */
public final class GroupMemberTagIncrementalUpdateDBChain$process$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1749500vWD $contextParams;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupMemberTagIncrementalUpdateDBChain$process$2(C1749500vWD c1749500vWD, Continuation<? super GroupMemberTagIncrementalUpdateDBChain$process$2> continuation) {
        super(2, continuation);
        this.$contextParams = c1749500vWD;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupMemberTagIncrementalUpdateDBChain$process$2(this.$contextParams, continuation);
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
            C1749500vWD c1749500vWD = this.$contextParams;
            C1749220vVl c1749220vVl = c1749500vWD.LIZJ;
            if (!c1749220vVl.LIZ) {
                IMLog2.LIZJ(IMModuleTag.GROUP_MEMBER_TAG, "GroupMemberTagIncrementalUpdateDBChain dataResult is not success");
                return Unit.INSTANCE;
            }
            C1748920vVH.LIZLLL(c1749500vWD.LIZIZ.LIZIZ, c1749220vVl.LIZJ);
            GroupMemberTagRequestParams groupMemberTagRequestParams = this.$contextParams.LIZIZ;
            if (groupMemberTagRequestParams.LJII) {
                Lazy lazy = GroupMemberTagManager.LIZ;
                LocalGroupMemberTagInfo localGroupMemberTagInfoLIZLLL = GroupMemberTagManager.LIZLLL(groupMemberTagRequestParams.LIZIZ);
                if (localGroupMemberTagInfoLIZLLL != null) {
                    C1749500vWD c1749500vWD2 = this.$contextParams;
                    localGroupMemberTagInfoLIZLLL.setTagItemMap(new LinkedHashMap());
                    Map<String, TagItem> tagItemMap = localGroupMemberTagInfoLIZLLL.getTagItemMap();
                    if (tagItemMap != null) {
                        tagItemMap.putAll(c1749500vWD2.LIZJ.LIZLLL);
                    }
                    String conversationId = c1749500vWD2.LIZIZ.LIZIZ;
                    Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                    ((ConcurrentHashMap) GroupMemberTagManager.LIZ.getValue()).put(conversationId, localGroupMemberTagInfoLIZLLL);
                    IMKevaConfig.Companion.getClass();
                    C1750190vXK.LIZ().setLocalGroupMemberTagInfo(conversationId, localGroupMemberTagInfoLIZLLL);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
