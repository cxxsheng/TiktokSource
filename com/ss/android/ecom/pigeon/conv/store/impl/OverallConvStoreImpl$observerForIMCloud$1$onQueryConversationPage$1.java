package com.ss.android.ecom.pigeon.conv.store.impl;

import X.C0LTK;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ecom.pigeon.conv.store.impl.OverallConvStoreImpl$observerForIMCloud$1$onQueryConversationPage$1", f = "OverallConvStoreImpl.kt", i = {}, l = {94}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class OverallConvStoreImpl$observerForIMCloud$1$onQueryConversationPage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $hasMore;
    public Object L$0;
    public int label;
    public final /* synthetic */ OverallConvStoreImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverallConvStoreImpl$observerForIMCloud$1$onQueryConversationPage$1(OverallConvStoreImpl overallConvStoreImpl, boolean z, Continuation<? super OverallConvStoreImpl$observerForIMCloud$1$onQueryConversationPage$1> continuation) {
        super(2, continuation);
        this.this$0 = overallConvStoreImpl;
        this.$hasMore = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OverallConvStoreImpl$observerForIMCloud$1$onQueryConversationPage$1(this.this$0, this.$hasMore, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ecom.pigeon.conv.store.impl.OverallConvStoreImpl$observerForIMCloud$1$onQueryConversationPage$1$1", f = "OverallConvStoreImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ecom.pigeon.conv.store.impl.OverallConvStoreImpl$observerForIMCloud$1$onQueryConversationPage$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Map.Entry<Integer, List<IMProxyConversation>> $entry;
        public final /* synthetic */ boolean $hasMore;
        public int label;
        public final /* synthetic */ OverallConvStoreImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(OverallConvStoreImpl overallConvStoreImpl, Map.Entry<Integer, ? extends List<? extends IMProxyConversation>> entry, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = overallConvStoreImpl;
            this.$entry = entry;
            this.$hasMore = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$entry, this.$hasMore, continuation);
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
                C0LTK c0ltk = this.this$0.LIZJ().get(this.$entry.getKey());
                if (c0ltk != null) {
                    c0ltk.LIZIZ(this.$entry.getValue(), this.$hasMore);
                    return Unit.INSTANCE;
                }
                return null;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                it = (Iterator) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            List<IMProxyConversation> allConversationSync = this.this$0.LIZ.getConversationListModel().getAllConversationSync();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj2 : allConversationSync) {
                Integer numBoxInt = Boxing.boxInt(((IMProxyConversation) obj2).getInboxType());
                Object arrayList = linkedHashMap.get(numBoxInt);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(numBoxInt, arrayList);
                }
                ((List) arrayList).add(obj2);
            }
            it = linkedHashMap.entrySet().iterator();
        }
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, entry, this.$hasMore, null);
            this.L$0 = it;
            this.label = 1;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
