package com.ss.android.ugc.aweme.profile.tab3.core;

import X.AbstractC1328450kZ6;
import X.C0LQG;
import X.InterfaceC2262671DaY;
import X.InterfaceC2264641Ddj;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes54.dex */
public final class FireFoxDetailDataExtension extends CommonDataExtension<DetailFeedParam, InterfaceC2262671DaY> {

    @DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab3.core.FireFoxDetailDataExtension", f = "FireFoxDetailDataExtension.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_10}, m = "doLoadMore", n = {"this"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.profile.tab3.core.FireFoxDetailDataExtension$doLoadMore$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FireFoxDetailDataExtension.this.doLoadMore(this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab3.core.FireFoxDetailDataExtension", f = "FireFoxDetailDataExtension.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_2}, m = "doRefresh", n = {"this"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.profile.tab3.core.FireFoxDetailDataExtension$doRefresh$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2433061 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C2433061(Continuation<? super C2433061> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FireFoxDetailDataExtension.this.doRefresh(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        C0LQG c0lqgLJJJJJL;
        InterfaceC2262671DaY injectData = getInjectData();
        if (injectData != null && (c0lqgLJJJJJL = injectData.LJJJJJL()) != null) {
            return c0lqgLJJJJJL.LIZLLL;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        AbstractC1328450kZ6 adapter;
        InterfaceC2262671DaY injectData = getInjectData();
        if (injectData != null && (adapter = injectData.getAdapter()) != null) {
            return adapter.getData();
        }
        return null;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab3.core.FireFoxDetailDataExtension$doLoadMore$2", f = "FireFoxDetailDataExtension.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.profile.tab3.core.FireFoxDetailDataExtension$doLoadMore$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ List<Aweme> $result;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(List<? extends Aweme> list, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$result = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FireFoxDetailDataExtension.this.new AnonymousClass2(this.$result, continuation);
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
                FireFoxDetailDataExtension.this.dispatchDataToProfile(this.$result);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension, com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean onInit(InterfaceC2264641Ddj view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onInit(view);
        if (getInjectData() != null) {
            return true;
        }
        return false;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab3.core.FireFoxDetailDataExtension$doRefresh$2", f = "FireFoxDetailDataExtension.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.profile.tab3.core.FireFoxDetailDataExtension$doRefresh$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2433072 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ List<Aweme> $result;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2433072(List<? extends Aweme> list, Continuation<? super C2433072> continuation) {
            super(2, continuation);
            this.$result = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FireFoxDetailDataExtension.this.new C2433072(this.$result, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AbstractC1328450kZ6 adapter;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                InterfaceC2262671DaY injectData = FireFoxDetailDataExtension.this.getInjectData();
                if (injectData != null && (adapter = injectData.getAdapter()) != null) {
                    adapter.setData(this.$result);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void dispatchDataToProfile(List<? extends Aweme> list) {
        AbstractC1328450kZ6 adapter;
        AbstractC1328450kZ6 adapter2;
        List<Aweme> data;
        List mutableList;
        AbstractC1328450kZ6 adapter3;
        InterfaceC2262671DaY injectData = getInjectData();
        if (injectData != null && (adapter2 = injectData.getAdapter()) != null && (data = adapter2.getData()) != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) data)) != null) {
            mutableList.addAll(list);
            InterfaceC2262671DaY injectData2 = getInjectData();
            if (injectData2 != null && (adapter3 = injectData2.getAdapter()) != null) {
                adapter3.LLLLZI(mutableList);
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
        }
        InterfaceC2262671DaY injectData3 = getInjectData();
        if (injectData3 != null && (adapter = injectData3.getAdapter()) != null) {
            adapter.setData(list);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0059  */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doLoadMore(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.profile.tab3.core.FireFoxDetailDataExtension.AnonymousClass1
            if (r0 == 0) goto L59
            r4 = r11
            com.ss.android.ugc.aweme.profile.tab3.core.FireFoxDetailDataExtension$doLoadMore$1 r4 = (com.ss.android.ugc.aweme.profile.tab3.core.FireFoxDetailDataExtension.AnonymousClass1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L59
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L3e
            if (r1 != r0) goto L5f
            java.lang.Object r4 = r4.L$0
            com.ss.android.ugc.aweme.profile.tab3.core.FireFoxDetailDataExtension r4 = (com.ss.android.ugc.aweme.profile.tab3.core.FireFoxDetailDataExtension) r4
            kotlin.ResultKt.throwOnFailure(r3)
        L26:
            java.util.List r3 = (java.util.List) r3
            if (r3 != 0) goto L2e
        L2a:
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
        L2e:
            kotlinx.coroutines.MainCoroutineDispatcher r5 = kotlinx.coroutines.Dispatchers.getMain()
            r6 = 0
            com.ss.android.ugc.aweme.profile.tab3.core.FireFoxDetailDataExtension$doLoadMore$2 r7 = new com.ss.android.ugc.aweme.profile.tab3.core.FireFoxDetailDataExtension$doLoadMore$2
            r7.<init>(r3, r6)
            r8 = 2
            r9 = r6
            kotlinx.coroutines.BuildersKt.launch$default(r4, r5, r6, r7, r8, r9)
            return r3
        L3e:
            kotlin.ResultKt.throwOnFailure(r3)
            java.lang.Object r1 = r10.getInjectData()
            X.1DaY r1 = (X.InterfaceC2262671DaY) r1
            if (r1 == 0) goto L57
            r4.L$0 = r10
            r4.label = r0
            r0 = 0
            java.lang.Object r3 = r1.LJJJI(r0)
            if (r3 != r2) goto L55
            return r2
        L55:
            r4 = r10
            goto L26
        L57:
            r4 = r10
            goto L2a
        L59:
            com.ss.android.ugc.aweme.profile.tab3.core.FireFoxDetailDataExtension$doLoadMore$1 r4 = new com.ss.android.ugc.aweme.profile.tab3.core.FireFoxDetailDataExtension$doLoadMore$1
            r4.<init>(r11)
            goto L12
        L5f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab3.core.FireFoxDetailDataExtension.doLoadMore(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0058  */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doRefresh(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.profile.tab3.core.FireFoxDetailDataExtension.C2433061
            if (r0 == 0) goto L58
            r4 = r11
            com.ss.android.ugc.aweme.profile.tab3.core.FireFoxDetailDataExtension$doRefresh$1 r4 = (com.ss.android.ugc.aweme.profile.tab3.core.FireFoxDetailDataExtension.C2433061) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L58
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L3e
            if (r0 != r1) goto L5e
            java.lang.Object r4 = r4.L$0
            com.ss.android.ugc.aweme.profile.tab3.core.FireFoxDetailDataExtension r4 = (com.ss.android.ugc.aweme.profile.tab3.core.FireFoxDetailDataExtension) r4
            kotlin.ResultKt.throwOnFailure(r3)
        L26:
            java.util.List r3 = (java.util.List) r3
            if (r3 != 0) goto L2e
        L2a:
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
        L2e:
            kotlinx.coroutines.MainCoroutineDispatcher r5 = kotlinx.coroutines.Dispatchers.getMain()
            r6 = 0
            com.ss.android.ugc.aweme.profile.tab3.core.FireFoxDetailDataExtension$doRefresh$2 r7 = new com.ss.android.ugc.aweme.profile.tab3.core.FireFoxDetailDataExtension$doRefresh$2
            r7.<init>(r3, r6)
            r8 = 2
            r9 = r6
            kotlinx.coroutines.BuildersKt.launch$default(r4, r5, r6, r7, r8, r9)
            return r3
        L3e:
            kotlin.ResultKt.throwOnFailure(r3)
            java.lang.Object r0 = r10.getInjectData()
            X.1DaY r0 = (X.InterfaceC2262671DaY) r0
            if (r0 == 0) goto L56
            r4.L$0 = r10
            r4.label = r1
            java.lang.Object r3 = r0.LJJJJJ()
            if (r3 != r2) goto L54
            return r2
        L54:
            r4 = r10
            goto L26
        L56:
            r4 = r10
            goto L2a
        L58:
            com.ss.android.ugc.aweme.profile.tab3.core.FireFoxDetailDataExtension$doRefresh$1 r4 = new com.ss.android.ugc.aweme.profile.tab3.core.FireFoxDetailDataExtension$doRefresh$1
            r4.<init>(r11)
            goto L12
        L5e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab3.core.FireFoxDetailDataExtension.doRefresh(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
