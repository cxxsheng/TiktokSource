package com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre;

import X.C527780Kg9;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GroupPFPBatchResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__IndentKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper$handleMessageInfoOtherResponse$1", f = "GroupPFPHelper.kt", i = {}, l = {414}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class GroupPFPHelper$handleMessageInfoOtherResponse$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $conversationId;
    public final /* synthetic */ GroupPFPBatchResponse $groupPFPInfo;
    public Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupPFPHelper$handleMessageInfoOtherResponse$1(GroupPFPBatchResponse groupPFPBatchResponse, String str, Continuation<? super GroupPFPHelper$handleMessageInfoOtherResponse$1> continuation) {
        super(2, continuation);
        this.$groupPFPInfo = groupPFPBatchResponse;
        this.$conversationId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupPFPHelper$handleMessageInfoOtherResponse$1(this.$groupPFPInfo, this.$conversationId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<C527780Kg9> listLJJLIIIJLLLLLLLZ;
        String str;
        Iterator it;
        Object objLJIIJ;
        ConcurrentHashSet<String> concurrentHashSetPutIfAbsent;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                it = (Iterator) this.L$1;
                str = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            GroupPFPBatchResponse groupPFPBatchResponse = this.$groupPFPInfo;
            if (groupPFPBatchResponse != null && (listLJJLIIIJLLLLLLLZ = groupPFPBatchResponse.LJJLIIIJLLLLLLLZ()) != null) {
                str = this.$conversationId;
                it = listLJJLIIIJLLLLLLLZ.iterator();
            }
            return Unit.INSTANCE;
        }
        while (it.hasNext()) {
            C527780Kg9 c527780Kg9 = (C527780Kg9) it.next();
            GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
            this.L$0 = str;
            this.L$1 = it;
            this.label = 1;
            long jLIZ = c527780Kg9.LIZ();
            if (jLIZ == 0) {
                objLJIIJ = Unit.INSTANCE;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('_');
                sb.append(jLIZ);
                String strRelease = StringBuilderCache.release(sb);
                GroupPFPHelper.LJIL(c527780Kg9.LJ(), str, "updateBatchInfoByMessageInfoOther");
                C527780Kg9 c527780Kg9LJFF = GroupPFPHelper.LJFF(Boxing.boxLong(jLIZ), str);
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_PFP;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" message/info/other\n                conversationId = ");
                sb2.append(str);
                sb2.append(" threadName = ");
                sb2.append(ThreadMethodProxy.currentThread().getName());
                sb2.append("\n                oldGroupPFPMsgInfo = ");
                sb2.append(c527780Kg9LJFF);
                sb2.append("\n                newGroupPFPMsgInfo = ");
                sb2.append(c527780Kg9);
                sb2.append("\n            ");
                IMLog2.LIZ(iMModuleTag, StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb2)), null);
                if (c527780Kg9LJFF != null) {
                    if (c527780Kg9.LJI() > c527780Kg9LJFF.LJI() || (c527780Kg9.LJI() == c527780Kg9LJFF.LJI() && c527780Kg9.LJFF() != c527780Kg9LJFF.LJFF())) {
                        if (c527780Kg9.LJIIIIZZ == -1) {
                            long j = c527780Kg9LJFF.LJIIIIZZ;
                            if (j > -1) {
                                c527780Kg9.LJIIIIZZ = j;
                            }
                        }
                        GroupPFPHelper.c.put(strRelease, c527780Kg9);
                        objLJIIJ = groupPFPHelper.LJIIJ(strRelease, c527780Kg9, "更新版本 - message/info/other", this);
                        if (objLJIIJ != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            objLJIIJ = Unit.INSTANCE;
                        }
                    } else {
                        objLJIIJ = Unit.INSTANCE;
                    }
                } else {
                    ConcurrentHashMap<String, ConcurrentHashSet<String>> concurrentHashMap = GroupPFPHelper.b;
                    ConcurrentHashSet<String> concurrentHashSet = concurrentHashMap.get(str);
                    if (concurrentHashSet == null && (concurrentHashSetPutIfAbsent = concurrentHashMap.putIfAbsent(str, (concurrentHashSet = new ConcurrentHashSet<>()))) != null) {
                        concurrentHashSet = concurrentHashSetPutIfAbsent;
                    }
                    concurrentHashSet.add(strRelease);
                    GroupPFPHelper.c.put(strRelease, c527780Kg9);
                    objLJIIJ = groupPFPHelper.LJIIJ(strRelease, c527780Kg9, "新增轮次信息 - message/info/other", this);
                    if (objLJIIJ != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        objLJIIJ = Unit.INSTANCE;
                    }
                }
            }
            if (objLJIIJ == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
