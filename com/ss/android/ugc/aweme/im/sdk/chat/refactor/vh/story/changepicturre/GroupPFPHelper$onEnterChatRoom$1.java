package com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre;

import X.C1750190vXK;
import X.C527780Kg9;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper$onEnterChatRoom$1", f = "GroupPFPHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class GroupPFPHelper$onEnterChatRoom$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $conversationId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupPFPHelper$onEnterChatRoom$1(String str, Continuation<? super GroupPFPHelper$onEnterChatRoom$1> continuation) {
        super(2, continuation);
        this.$conversationId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupPFPHelper$onEnterChatRoom$1(this.$conversationId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ConcurrentHashSet<String> concurrentHashSetPutIfAbsent;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ConcurrentHashMap<String, ConcurrentHashSet<String>> concurrentHashMap = GroupPFPHelper.b;
            String str = this.$conversationId;
            ConcurrentHashSet<String> concurrentHashSet = concurrentHashMap.get(str);
            if (concurrentHashSet == null && (concurrentHashSetPutIfAbsent = concurrentHashMap.putIfAbsent(str, (concurrentHashSet = new ConcurrentHashSet<>()))) != null) {
                concurrentHashSet = concurrentHashSetPutIfAbsent;
            }
            ConcurrentHashSet<String> concurrentHashSet2 = concurrentHashSet;
            IMKevaConfig.Companion.getClass();
            Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(C1750190vXK.LIZ().getGroupPFPBatchSet(this.$conversationId));
            if (mutableSet.size() > 0) {
                concurrentHashSet2.addAll(mutableSet);
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_PFP;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onEnterChatRoom 旧kv为 batchIdSetKv cid = ");
                sb.append(this.$conversationId);
                sb.append(" size = ");
                sb.append(mutableSet.size());
                IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
            }
            Intrinsics.checkNotNull(concurrentHashSet2);
            Iterator<String> it = concurrentHashSet2.iterator();
            while (it.hasNext()) {
                String next = it.next();
                IMKevaConfig.Companion.getClass();
                IMKevaConfig iMKevaConfigLIZ = C1750190vXK.LIZ();
                Intrinsics.checkNotNull(next);
                C527780Kg9 groupPFPBatchInfo = iMKevaConfigLIZ.getGroupPFPBatchInfo(next);
                if (groupPFPBatchInfo != null) {
                    GroupPFPHelper.c.put(next, groupPFPBatchInfo);
                }
            }
            String str2 = this.$conversationId;
            IMModuleTag iMModuleTag2 = IMModuleTag.GROUP_PFP;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onEnterChatRoom 进入会话时获取KV中的batchSet 大小为 cid = ");
            sb2.append(str2);
            sb2.append(" size = ");
            sb2.append(mutableSet.size());
            IMLog2.LIZ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            GroupPFPHelper.b.put(this.$conversationId, concurrentHashSet2);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
