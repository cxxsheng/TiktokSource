package com.ss.android.ugc.aweme.im.sdk.core;

import X.C0FS6;
import X.C378740EmL;
import X.C380880Epn;
import X.C381040Eq3;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS134S1100000_8;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository$sendFetchRequestListForNewRepo$1", f = "IMUserRepository.kt", i = {}, l = {1110}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class IMUserRepository$sendFetchRequestListForNewRepo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ArrayList<IMUser> $result;
    public final /* synthetic */ List<String> $secUidList;
    public final /* synthetic */ String $source;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMUserRepository$sendFetchRequestListForNewRepo$1(List<String> list, String str, ArrayList<IMUser> arrayList, Continuation<? super IMUserRepository$sendFetchRequestListForNewRepo$1> continuation) {
        super(2, continuation);
        this.$secUidList = list;
        this.$source = str;
        this.$result = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        IMUserRepository$sendFetchRequestListForNewRepo$1 iMUserRepository$sendFetchRequestListForNewRepo$1 = new IMUserRepository$sendFetchRequestListForNewRepo$1(this.$secUidList, this.$source, this.$result, continuation);
        iMUserRepository$sendFetchRequestListForNewRepo$1.L$0 = obj;
        return iMUserRepository$sendFetchRequestListForNewRepo$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository$sendFetchRequestListForNewRepo$1$1", f = "IMUserRepository.kt", i = {}, l = {1103}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository$sendFetchRequestListForNewRepo$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends IMUser>>, Object> {
        public final /* synthetic */ String $source;
        public final /* synthetic */ List<String> $toQuerySecUidList;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(List<String> list, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$toQuerySecUidList = list;
            this.$source = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$toQuerySecUidList, this.$source, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends IMUser>> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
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
                C378740EmL c378740EmLLIZ = C381040Eq3.LIZ(new ALambdaS134S1100000_8((List) this.$toQuerySecUidList, (List<String>) this.$source, (String) 7));
                IMContactAdaptDataLayer iMContactAdaptDataLayer = IMContactAdaptDataLayer.LIZ;
                this.label = 1;
                obj = iMContactAdaptDataLayer.LIZJ(c378740EmLLIZ, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return C0FS6.LIZIZ((C380880Epn) obj);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objAwaitAll = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objAwaitAll);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objAwaitAll);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            ArrayList arrayList = new ArrayList((int) Math.ceil(this.$secUidList.size() / 50));
            Ref.IntRef intRef = new Ref.IntRef();
            while (intRef.element < this.$secUidList.size()) {
                int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(50, this.$secUidList.size() - intRef.element);
                ArrayList arrayList2 = new ArrayList(iCoerceAtMost);
                List<String> list = this.$secUidList;
                int i2 = intRef.element;
                arrayList2.addAll(list.subList(i2, i2 + iCoerceAtMost));
                IMUserRepository.LIZ.getClass();
                List listLIZJ = IMUserRepository.LIZJ(arrayList2);
                if (!((ArrayList) listLIZJ).isEmpty()) {
                    arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, IMUserRepository.LJJIIJ(false), null, new AnonymousClass1(listLIZJ, this.$source, null), 2, null));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sendFetchRequestListForNewRepo, deferred added, index=");
                    sb.append(intRef.element);
                    C0FS6.LJFF(StringBuilderCache.release(sb));
                    intRef.element += iCoerceAtMost;
                }
            }
            this.label = 1;
            objAwaitAll = AwaitKt.awaitAll(arrayList, this);
            if (objAwaitAll == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List<List> list2 = (List) objAwaitAll;
        if (!list2.isEmpty()) {
            ArrayList<IMUser> arrayList3 = this.$result;
            for (List list3 : list2) {
                if (list3 != null) {
                    arrayList3.addAll(list3);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
