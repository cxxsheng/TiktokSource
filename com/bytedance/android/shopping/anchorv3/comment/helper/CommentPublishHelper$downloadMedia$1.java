package com.bytedance.android.shopping.anchorv3.comment.helper;

import X.C2333608yR;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.shopping.anchorv3.comment.helper.CommentPublishHelper$downloadMedia$1", f = "CommentPublishHelper.kt", i = {0}, l = {299, 304, 305}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class CommentPublishHelper$downloadMedia$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function2<List<String>, List<String>, Unit> $callback;
    public final /* synthetic */ List<C2333608yR> $imagePathEntry;
    public final /* synthetic */ List<C2333608yR> $videoPathEntry;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CommentPublishHelper$downloadMedia$1(List<C2333608yR> list, List<C2333608yR> list2, Function2<? super List<String>, ? super List<String>, Unit> function2, Continuation<? super CommentPublishHelper$downloadMedia$1> continuation) {
        super(2, continuation);
        this.$imagePathEntry = list;
        this.$videoPathEntry = list2;
        this.$callback = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CommentPublishHelper$downloadMedia$1 commentPublishHelper$downloadMedia$1 = new CommentPublishHelper$downloadMedia$1(this.$imagePathEntry, this.$videoPathEntry, this.$callback, continuation);
        commentPublishHelper$downloadMedia$1.L$0 = obj;
        return commentPublishHelper$downloadMedia$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.android.shopping.anchorv3.comment.helper.CommentPublishHelper$downloadMedia$1$3", f = "CommentPublishHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.shopping.anchorv3.comment.helper.CommentPublishHelper$downloadMedia$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function2<List<String>, List<String>, Unit> $callback;
        public final /* synthetic */ List<C2333608yR> $imagePathEntry;
        public final /* synthetic */ List<C2333608yR> $videoPathEntry;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(Function2<? super List<String>, ? super List<String>, Unit> function2, List<C2333608yR> list, List<C2333608yR> list2, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$callback = function2;
            this.$imagePathEntry = list;
            this.$videoPathEntry = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$callback, this.$imagePathEntry, this.$videoPathEntry, continuation);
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
                Function2<List<String>, List<String>, Unit> function2 = this.$callback;
                List<C2333608yR> list = this.$imagePathEntry;
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    String str = ((C2333608yR) it.next()).LIZIZ;
                    if (str != null) {
                        arrayList.add(str);
                    }
                }
                List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                List<C2333608yR> list2 = this.$videoPathEntry;
                ArrayList arrayList2 = new ArrayList();
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    String str2 = ((C2333608yR) it2.next()).LIZIZ;
                    if (str2 != null) {
                        arrayList2.add(str2);
                    }
                }
                function2.invoke(mutableList, CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00ac A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r13.label
            r4 = 10
            r11 = 3
            r3 = 2
            r6 = 1
            r8 = 0
            if (r0 == 0) goto L1a
            if (r0 == r6) goto L56
            if (r0 == r3) goto L92
            if (r0 != r11) goto Lad
            kotlin.ResultKt.throwOnFailure(r14)
        L17:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L1a:
            kotlin.ResultKt.throwOnFailure(r14)
            java.lang.Object r7 = r13.L$0
            kotlinx.coroutines.CoroutineScope r7 = (kotlinx.coroutines.CoroutineScope) r7
            java.util.List<X.08yR> r1 = r13.$imagePathEntry
            java.util.ArrayList r2 = new java.util.ArrayList
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r4)
            r2.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L30:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L4b
            java.lang.Object r0 = r1.next()
            X.08yR r0 = (X.C2333608yR) r0
            com.bytedance.android.shopping.anchorv3.comment.helper.CommentPublishHelper$downloadMedia$1$1$1 r10 = new com.bytedance.android.shopping.anchorv3.comment.helper.CommentPublishHelper$downloadMedia$1$1$1
            r10.<init>(r0, r8)
            r9 = r8
            r12 = r8
            kotlinx.coroutines.Deferred r0 = kotlinx.coroutines.BuildersKt.async$default(r7, r8, r9, r10, r11, r12)
            r2.add(r0)
            goto L30
        L4b:
            r13.L$0 = r7
            r13.label = r6
            java.lang.Object r0 = kotlinx.coroutines.AwaitKt.awaitAll(r2, r13)
            if (r0 != r5) goto L5d
            return r5
        L56:
            java.lang.Object r7 = r13.L$0
            kotlinx.coroutines.CoroutineScope r7 = (kotlinx.coroutines.CoroutineScope) r7
            kotlin.ResultKt.throwOnFailure(r14)
        L5d:
            java.util.List<X.08yR> r1 = r13.$videoPathEntry
            java.util.ArrayList r2 = new java.util.ArrayList
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r4)
            r2.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L6c:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L87
            java.lang.Object r0 = r1.next()
            X.08yR r0 = (X.C2333608yR) r0
            com.bytedance.android.shopping.anchorv3.comment.helper.CommentPublishHelper$downloadMedia$1$2$1 r10 = new com.bytedance.android.shopping.anchorv3.comment.helper.CommentPublishHelper$downloadMedia$1$2$1
            r10.<init>(r0, r8)
            r9 = r8
            r12 = r8
            kotlinx.coroutines.Deferred r0 = kotlinx.coroutines.BuildersKt.async$default(r7, r8, r9, r10, r11, r12)
            r2.add(r0)
            goto L6c
        L87:
            r13.L$0 = r8
            r13.label = r3
            java.lang.Object r0 = kotlinx.coroutines.AwaitKt.awaitAll(r2, r13)
            if (r0 != r5) goto L95
            return r5
        L92:
            kotlin.ResultKt.throwOnFailure(r14)
        L95:
            kotlinx.coroutines.MainCoroutineDispatcher r4 = kotlinx.coroutines.Dispatchers.getMain()
            com.bytedance.android.shopping.anchorv3.comment.helper.CommentPublishHelper$downloadMedia$1$3 r3 = new com.bytedance.android.shopping.anchorv3.comment.helper.CommentPublishHelper$downloadMedia$1$3
            kotlin.jvm.functions.Function2<java.util.List<java.lang.String>, java.util.List<java.lang.String>, kotlin.Unit> r2 = r13.$callback
            java.util.List<X.08yR> r1 = r13.$imagePathEntry
            java.util.List<X.08yR> r0 = r13.$videoPathEntry
            r3.<init>(r2, r1, r0, r8)
            r13.label = r11
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r4, r3, r13)
            if (r0 != r5) goto L17
            return r5
        Lad:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv3.comment.helper.CommentPublishHelper$downloadMedia$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
