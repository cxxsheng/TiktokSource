package com.ss.android.ugc.aweme.im.sdk.core;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.ABIMBizAccountOtherFilterLight;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMRelationFilterLight;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.core.IMUserPreloader$initNegativeRelationAndBusinessIdCaches$1", f = "IMUserPreloader.kt", i = {}, l = {99}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class IMUserPreloader$initNegativeRelationAndBusinessIdCaches$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<Integer> $filteredSocialRelationSubTypeList;
    public final /* synthetic */ boolean $needProcessBusinessUsers;
    public final /* synthetic */ boolean $needProcessNegativeRelationUsers;
    public final /* synthetic */ String $source;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMUserPreloader$initNegativeRelationAndBusinessIdCaches$1(boolean z, boolean z2, String str, List<Integer> list, Continuation<? super IMUserPreloader$initNegativeRelationAndBusinessIdCaches$1> continuation) {
        super(2, continuation);
        this.$needProcessNegativeRelationUsers = z;
        this.$needProcessBusinessUsers = z2;
        this.$source = str;
        this.$filteredSocialRelationSubTypeList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IMUserPreloader$initNegativeRelationAndBusinessIdCaches$1(this.$needProcessNegativeRelationUsers, this.$needProcessBusinessUsers, this.$source, this.$filteredSocialRelationSubTypeList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.core.IMUserPreloader$initNegativeRelationAndBusinessIdCaches$1$1", f = "IMUserPreloader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.core.IMUserPreloader$initNegativeRelationAndBusinessIdCaches$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ List<Pair<String, String>> $businessIds;
        public final /* synthetic */ long $ioEndTime;
        public final /* synthetic */ long $ioStartTime1;
        public final /* synthetic */ long $ioStartTime2;
        public final /* synthetic */ boolean $needProcessBusinessUsers;
        public final /* synthetic */ boolean $needProcessNegativeRelationUsers;
        public final /* synthetic */ List<Pair<String, String>> $negativeRelationIds;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, List<Pair<String, String>> list, boolean z2, List<Pair<String, String>> list2, long j, long j2, long j3, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$needProcessNegativeRelationUsers = z;
            this.$negativeRelationIds = list;
            this.$needProcessBusinessUsers = z2;
            this.$businessIds = list2;
            this.$ioStartTime2 = j;
            this.$ioStartTime1 = j2;
            this.$ioEndTime = j3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$needProcessNegativeRelationUsers, this.$negativeRelationIds, this.$needProcessBusinessUsers, this.$businessIds, this.$ioStartTime2, this.$ioStartTime1, this.$ioEndTime, continuation);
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
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (this.$needProcessNegativeRelationUsers) {
                    List<Pair<String, String>> idList = this.$negativeRelationIds;
                    ABIMRelationFilterLight aBIMRelationFilterLight = ABIMRelationFilterLight.LIZ;
                    Intrinsics.checkNotNullParameter(idList, "idList");
                    IMLog.LIZIZ("FilterNegativeRelation", "initFilteredCache");
                    EventBusWrapper.register(ABIMRelationFilterLight.LIZ);
                    Iterator<T> it = idList.iterator();
                    while (it.hasNext()) {
                        Pair pair = (Pair) it.next();
                        ABIMRelationFilterLight.LIZ((String) pair.getFirst(), (String) pair.getSecond());
                    }
                    ABIMRelationFilterLight.LJ = true;
                }
                if (this.$needProcessBusinessUsers) {
                    List<Pair<String, String>> idList2 = this.$businessIds;
                    ABIMBizAccountOtherFilterLight aBIMBizAccountOtherFilterLight = ABIMBizAccountOtherFilterLight.LIZ;
                    Intrinsics.checkNotNullParameter(idList2, "idList");
                    IMLog.LIZIZ("FilterBusiness", "initFilteredCache");
                    EventBusWrapper.register(ABIMBizAccountOtherFilterLight.LIZ);
                    Iterator<T> it2 = idList2.iterator();
                    while (it2.hasNext()) {
                        Pair pair2 = (Pair) it2.next();
                        ABIMBizAccountOtherFilterLight.LIZ((String) pair2.getFirst(), (String) pair2.getSecond());
                    }
                    ABIMBizAccountOtherFilterLight.LJ = true;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("negativeRelationIds cost: ");
                sb.append(this.$ioStartTime2 - this.$ioStartTime1);
                sb.append("ms, businessIds cost: ");
                sb.append(this.$ioEndTime - this.$ioStartTime2);
                sb.append("ms, post to main cost: ");
                sb.append(jCurrentTimeMillis - this.$ioEndTime);
                sb.append("ms");
                IMLog.LIZIZ("FilterNegativeRelation|FilterBusiness", StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00d7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x012f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r32) {
        /*
            Method dump skipped, instructions count: 479
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.core.IMUserPreloader$initNegativeRelationAndBusinessIdCaches$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
