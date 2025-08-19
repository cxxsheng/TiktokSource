package com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre;

import X.C1750190vXK;
import X.C527590Kfq;
import X.C527600Kfr;
import X.C527780Kg9;
import Y.AComparatorS66S0000000_12;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMGroupPFPConfigSettings;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper$onLeaveChatRoom$1", f = "GroupPFPHelper.kt", i = {}, l = {634}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class GroupPFPHelper$onLeaveChatRoom$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $conversationId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupPFPHelper$onLeaveChatRoom$1(String str, Continuation<? super GroupPFPHelper$onLeaveChatRoom$1> continuation) {
        super(2, continuation);
        this.$conversationId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupPFPHelper$onLeaveChatRoom$1(this.$conversationId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Long lBoxLong;
        Long lBoxLong2;
        ConcurrentHashSet<String> concurrentHashSetPutIfAbsent;
        Object orThrow = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(orThrow);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(orThrow);
            GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
            String str = this.$conversationId;
            this.label = 1;
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            if (str == null || str.length() == 0) {
                List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                Result.m1866constructorimpl(listEmptyList);
                safeContinuation.resumeWith(listEmptyList);
            }
            ConcurrentHashMap<String, ConcurrentHashSet<String>> concurrentHashMap = GroupPFPHelper.b;
            ConcurrentHashSet<String> concurrentHashSet = concurrentHashMap.get(str);
            if (concurrentHashSet == null && (concurrentHashSetPutIfAbsent = concurrentHashMap.putIfAbsent(str, (concurrentHashSet = new ConcurrentHashSet<>()))) != null) {
                concurrentHashSet = concurrentHashSetPutIfAbsent;
            }
            ConcurrentHashSet<String> concurrentHashSet2 = concurrentHashSet;
            ArrayList arrayList = new ArrayList();
            Intrinsics.checkNotNull(concurrentHashSet2);
            Iterator<String> it = concurrentHashSet2.iterator();
            while (it.hasNext()) {
                String next = it.next();
                C527780Kg9 c527780Kg9 = GroupPFPHelper.c.get(next);
                if (c527780Kg9 != null) {
                    arrayList.add(new C527590Kfq(next, c527780Kg9));
                }
            }
            if (!arrayList.isEmpty()) {
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_PFP;
                StringBuilder sb = new StringBuilder("groupPFPMsgInfoWrapperSortedList cid = ");
                sb.append(str);
                sb.append(" , 排序前 list = ");
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    C527590Kfq c527590Kfq = (C527590Kfq) it2.next();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str);
                    sb2.append('_');
                    C527780Kg9 c527780Kg92 = c527590Kfq.LIZIZ;
                    if (c527780Kg92 != null) {
                        lBoxLong2 = Boxing.boxLong(c527780Kg92.LJIIIIZZ);
                    } else {
                        lBoxLong2 = null;
                    }
                    sb2.append(lBoxLong2);
                    sb2.append('_');
                    sb2.append(c527590Kfq.LIZ);
                    arrayList2.add(StringBuilderCache.release(sb2));
                }
                sb.append(arrayList2);
                IMLog2.LIZ(iMModuleTag, sb.toString(), null);
                List<C527590Kfq> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS66S0000000_12(5));
                IMModuleTag iMModuleTag2 = IMModuleTag.GROUP_PFP;
                StringBuilder sb3 = new StringBuilder("groupPFPMsgInfoWrapperSortedList cid = ");
                sb3.append(str);
                sb3.append(" , 排序后 groupPFPBatchItem = ");
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
                for (C527590Kfq c527590Kfq2 : listSortedWith) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(str);
                    sb4.append('_');
                    C527780Kg9 c527780Kg93 = c527590Kfq2.LIZIZ;
                    if (c527780Kg93 != null) {
                        lBoxLong = Boxing.boxLong(c527780Kg93.LJIIIIZZ);
                    } else {
                        lBoxLong = null;
                    }
                    sb4.append(lBoxLong);
                    sb4.append('_');
                    sb4.append(c527590Kfq2.LIZ);
                    sb4.append('\n');
                    arrayList3.add(StringBuilderCache.release(sb4));
                }
                sb3.append(arrayList3);
                IMLog2.LIZ(iMModuleTag2, sb3.toString(), null);
                Result.m1866constructorimpl(listSortedWith);
                safeContinuation.resumeWith(listSortedWith);
            } else {
                List listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                Result.m1866constructorimpl(listEmptyList2);
                safeContinuation.resumeWith(listEmptyList2);
            }
            orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (orThrow == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List<C527590Kfq> list = (List) orThrow;
        Ref.IntRef intRef = new Ref.IntRef();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        IMModuleTag iMModuleTag3 = IMModuleTag.GROUP_PFP;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("onLeaveChatRoom sortedList size = ");
        sb5.append(list.size());
        IMLog2.LIZ(iMModuleTag3, StringBuilderCache.release(sb5), null);
        for (C527590Kfq c527590Kfq3 : list) {
            String str2 = c527590Kfq3.LIZ;
            C527780Kg9 c527780Kg94 = c527590Kfq3.LIZIZ;
            if (intRef.element < ((C527600Kfr) IMGroupPFPConfigSettings.LIZIZ.getValue()).LIZJ() && str2 != null && str2.length() != 0 && c527780Kg94 != null) {
                IMKevaConfig.Companion.getClass();
                C1750190vXK.LIZ().setGroupPFPBatchInfo(str2, c527780Kg94);
                linkedHashSet.add(str2);
                int i2 = intRef.element;
                intRef.element = i2 + 1;
                Boxing.boxInt(i2);
            } else {
                IMKevaConfig.Companion.getClass();
                C1750190vXK.LIZ().cleanGroupPFPBatchInfo(str2);
                if (c527780Kg94 != null) {
                    long jLIZ = c527780Kg94.LIZ();
                    if (jLIZ != 0) {
                        C1750190vXK.LIZ().cleanGroupPFPBatchIdLastRequestTime(String.valueOf(jLIZ));
                    }
                }
                GroupPFPHelper.c.remove(str2);
            }
        }
        IMModuleTag iMModuleTag4 = IMModuleTag.GROUP_PFP;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("onLeaveChatRoom 退出回话 reduce groupPFPMsgInfoLRU size = ");
        sb6.append(GroupPFPHelper.c.size());
        IMLog2.LIZ(iMModuleTag4, StringBuilderCache.release(sb6), null);
        IMKevaConfig.Companion.getClass();
        C1750190vXK.LIZ().setGroupPFPBatchSet(this.$conversationId, linkedHashSet);
        GroupPFPHelper.b.remove(this.$conversationId);
        return Unit.INSTANCE;
    }
}
