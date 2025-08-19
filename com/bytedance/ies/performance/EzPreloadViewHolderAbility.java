package com.bytedance.ies.performance;

import O.O;
import X.C0X2M;
import X.C0X2N;
import X.C0X2O;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.ies.performance.EzPreloadViewHolderAbility;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* loaded from: classes14.dex */
public final class EzPreloadViewHolderAbility extends RecyclerView.OnScrollListener implements CoroutineScope {
    public final int a;
    public final RecyclerView b;
    public final String c;
    public final boolean d;
    public final CompletableJob e;
    public final AtomicInteger f;
    public final CoroutineContext g;
    public final C0X2N h;
    public final ConcurrentHashMap<Integer, CopyOnWriteArrayList<RecyclerView.ViewHolder>> i;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.g;
    }

    @DebugMetadata(c = "com.bytedance.ies.performance.EzPreloadViewHolderAbility$onScrolled$1", f = "EzPreloadViewHolderAbility.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.ies.performance.EzPreloadViewHolderAbility$onScrolled$1, reason: invalid class name */
    /* loaded from: classes53.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ RecyclerView $recyclerView;
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ EzPreloadViewHolderAbility this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(RecyclerView recyclerView, EzPreloadViewHolderAbility ezPreloadViewHolderAbility, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$recyclerView = recyclerView;
            this.this$0 = ezPreloadViewHolderAbility;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$recyclerView, this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LinearLayoutManager linearLayoutManager;
            int iFindFirstVisibleItemPosition;
            LinearLayoutManager linearLayoutManager2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                RecyclerView recyclerView = this.$recyclerView;
                EzPreloadViewHolderAbility ezPreloadViewHolderAbility = this.this$0;
                try {
                    RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                    if (layoutManager instanceof LinearLayoutManager) {
                        linearLayoutManager = (LinearLayoutManager) layoutManager;
                    } else {
                        linearLayoutManager = null;
                    }
                    int iFindLastVisibleItemPosition = -1;
                    if (linearLayoutManager == null) {
                        iFindFirstVisibleItemPosition = -1;
                    } else {
                        iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                    }
                    RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
                    if ((layoutManager2 instanceof LinearLayoutManager) && (linearLayoutManager2 = (LinearLayoutManager) layoutManager2) != null) {
                        iFindLastVisibleItemPosition = linearLayoutManager2.findLastVisibleItemPosition();
                    }
                    ezPreloadViewHolderAbility.LLJJIJIL(recyclerView, iFindFirstVisibleItemPosition, iFindLastVisibleItemPosition);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.pe.EzPreloadViewHolderAbility$onScrolled$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void LLJJJJ(int i, RecyclerView.ViewHolder viewHolder) {
        int size;
        RecyclerView.LayoutParams layoutParamsGenerateLayoutParams;
        synchronized (this.i) {
            CopyOnWriteArrayList<RecyclerView.ViewHolder> copyOnWriteArrayList = this.i.get(Integer.valueOf(i));
            if (copyOnWriteArrayList != null) {
                size = copyOnWriteArrayList.size();
            } else {
                size = 0;
            }
            if (size >= this.a) {
                return;
            }
            CopyOnWriteArrayList<RecyclerView.ViewHolder> copyOnWriteArrayList2 = this.i.get(Integer.valueOf(i));
            if (copyOnWriteArrayList2 == null) {
                copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
                this.i.put(Integer.valueOf(i), copyOnWriteArrayList2);
            }
            copyOnWriteArrayList2.add(viewHolder);
            C0X2M.LIZ("EzPreloadAbility" + this.c, "putCache: viewHolder: " + viewHolder + " type: " + i);
            try {
                RecyclerView.LayoutManager layoutManager = this.b.getLayoutManager();
                if (layoutManager != null && (!(viewHolder.itemView.getLayoutParams() instanceof RecyclerView.LayoutParams)) && (layoutParamsGenerateLayoutParams = layoutManager.generateLayoutParams(viewHolder.itemView.getLayoutParams())) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewHolder.itemView, layoutParamsGenerateLayoutParams);
                }
                Reflect.on(viewHolder.itemView.getLayoutParams()).set("mViewHolder", viewHolder);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.pe.ezp3", "puca", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = C0X2O.LIZ;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJJJIL(androidx.recyclerview.widget.RecyclerView r18, int r19) throws java.lang.SecurityException {
        /*
            r17 = this;
            r16 = r18
            androidx.recyclerview.widget.RecyclerView$Adapter r4 = r16.getAdapter()
            if (r4 != 0) goto L9
            return
        L9:
            r8 = r19
            int r3 = r4.getItemViewType(r8)
            r5 = r17
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, java.util.concurrent.CopyOnWriteArrayList<androidx.recyclerview.widget.RecyclerView$ViewHolder>> r1 = r5.i
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            java.lang.Object r0 = r1.get(r0)
            java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
            r14 = 0
            if (r0 == 0) goto L4e
            int r1 = r0.size()
        L24:
            int r0 = r5.a
            java.lang.String r9 = "EzPreloadAbility"
            if (r1 < r0) goto L50
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r9)
            java.lang.String r0 = r5.c
            r1.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            java.lang.String r0 = " type cache is full"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C0X2M.LIZ(r2, r0)
            return
        L4e:
            r1 = 0
            goto L24
        L50:
            androidx.recyclerview.widget.RecyclerView$RecycledViewPool r0 = r16.getRecycledViewPool()
            int r0 = r0.getRecycledViewCount(r3)
            r13 = 1
            java.lang.String r7 = " type: "
            java.lang.String r6 = "position: "
            if (r0 <= r13) goto Lc8
            androidx.recyclerview.widget.RecyclerView$RecycledViewPool r0 = r16.getRecycledViewPool()
            androidx.recyclerview.widget.RecyclerView$ViewHolder r10 = r0.getRecycledView(r3)
            if (r10 == 0) goto Lc8
            java.lang.Class r1 = r10.getClass()
        L6d:
            if (r1 == 0) goto Lc6
            java.lang.Class<androidx.recyclerview.widget.RecyclerView$ViewHolder> r0 = androidx.recyclerview.widget.RecyclerView.ViewHolder.class
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L101
            java.lang.reflect.Method[] r12 = r1.getDeclaredMethods()
            java.lang.String r0 = "getDeclaredMethods(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r0)
            int r11 = r12.length
            r2 = 0
        L82:
            if (r2 >= r11) goto L9a
            r1 = r12[r2]
            java.lang.String r15 = r1.getName()
            java.lang.String r0 = "resetInternal"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r15, r0)
            if (r0 == 0) goto Lfe
            r1.setAccessible(r13)
            java.lang.Object[] r0 = new java.lang.Object[r14]
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r1, r10, r0)
        L9a:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r9)
            java.lang.String r0 = r5.c
            r1.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r6)
            r1.append(r8)
            r1.append(r7)
            r1.append(r3)
            java.lang.String r0 = " ViewHolder is found from recycledViewPoll"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C0X2M.LIZ(r2, r0)
        Lc6:
            if (r10 != 0) goto Lfa
        Lc8:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r9)
            java.lang.String r0 = r5.c
            r1.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r6)
            r1.append(r8)
            r1.append(r7)
            r1.append(r3)
            java.lang.String r0 = " createViewHolder"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C0X2M.LIZ(r2, r0)
            r0 = r16
            androidx.recyclerview.widget.RecyclerView$ViewHolder r10 = r4.createViewHolder(r0, r3)
        Lfa:
            r5.LLJJJJ(r3, r10)
            return
        Lfe:
            int r2 = r2 + 1
            goto L82
        L101:
            java.lang.Class r1 = r1.getSuperclass()
            goto L6d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.performance.EzPreloadViewHolderAbility.LLJJJIL(androidx.recyclerview.widget.RecyclerView, int):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (!this.d) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(recyclerView, this, null), 3, null);
    }

    public final void LLJJIJIL(RecyclerView recyclerview, int i, int i2) {
        int itemCount;
        Intrinsics.checkNotNullParameter(recyclerview, "recyclerview");
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(0, (i - this.a) - 1);
        RecyclerView.Adapter adapter = recyclerview.getAdapter();
        if (adapter != null) {
            itemCount = adapter.getItemCount();
        } else {
            itemCount = -1;
        }
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(itemCount, (this.a + i2) - 1);
        Pair pair = TuplesKt.to(Integer.valueOf(iCoerceAtLeast), Integer.valueOf(i - 1));
        Pair pair2 = TuplesKt.to(Integer.valueOf(i2 + 1), Integer.valueOf(iCoerceAtMost));
        try {
            int iIntValue = ((Number) pair.getFirst()).intValue();
            int iIntValue2 = ((Number) pair.getSecond()).intValue();
            if (iIntValue <= iIntValue2) {
                while (true) {
                    LLJJJIL(recyclerview, iIntValue);
                    if (iIntValue == iIntValue2) {
                        break;
                    } else {
                        iIntValue++;
                    }
                }
            }
            int iIntValue3 = ((Number) pair2.getFirst()).intValue();
            int iIntValue4 = ((Number) pair2.getSecond()).intValue();
            if (iIntValue3 > iIntValue4) {
                return;
            }
            while (true) {
                LLJJJIL(recyclerview, iIntValue3);
                if (iIntValue3 != iIntValue4) {
                    iIntValue3++;
                } else {
                    return;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.pe.ezp3", "pre", "java/lang/Exception", ProfileManager.VERSION);
            String tag = O.C("EzPreloadAbility", this.c);
            Intrinsics.checkNotNullParameter(tag, "tag");
            Lazy lazy = C0X2O.LIZ;
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0X2N] */
    public EzPreloadViewHolderAbility(int i, final RecyclerView recyclerView, final String monitorSceneName, boolean z) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(monitorSceneName, "monitorSceneName");
        this.a = i;
        this.b = recyclerView;
        this.c = monitorSceneName;
        this.d = z;
        CompletableJob completableJobJob$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        this.e = completableJobJob$default;
        this.f = new AtomicInteger(0);
        ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(new ThreadFactory() { // from class: X.0X0F
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                EzPreloadViewHolderAbility ezPreloadViewHolderAbility = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("EzList_");
                sb.append(ezPreloadViewHolderAbility.c);
                sb.append("_Preload-");
                sb.append(ezPreloadViewHolderAbility.f.incrementAndGet());
                return new TransmitThread(runnable, StringBuilderCache.release(sb));
            }
        });
        Intrinsics.checkNotNullExpressionValue(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.g = ExecutorsKt.from(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor).plus(completableJobJob$default);
        this.h = new RecyclerView.ViewCacheExtension(this, recyclerView, monitorSceneName) { // from class: X.0X2N
            public final EzPreloadViewHolderAbility LIZ;
            public final RecyclerView LIZIZ;
            public final String LIZJ;

            {
                Intrinsics.checkNotNullParameter(this, "ability");
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(monitorSceneName, "monitorSceneName");
                this.LIZ = this;
                this.LIZIZ = recyclerView;
                this.LIZJ = monitorSceneName;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ViewCacheExtension
            public final View getViewForPositionAndType(RecyclerView.Recycler recycler, int i2, int i3) {
                RecyclerView.ViewHolder next;
                Intrinsics.checkNotNullParameter(recycler, "recycler");
                CopyOnWriteArrayList<RecyclerView.ViewHolder> copyOnWriteArrayList = this.LIZ.i.get(Integer.valueOf(i3));
                if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
                    next = copyOnWriteArrayList.iterator().next();
                    copyOnWriteArrayList.remove(next);
                } else {
                    next = null;
                }
                if (next != null && next.getItemViewType() == i3) {
                    View view = next.itemView;
                    try {
                        if (this.LIZIZ.getChildViewHolder(view) != null) {
                            C0X2M.LIZ("EzViewCacheExtension" + this.LIZJ, "getViewFromViewCache: position: " + i2 + " type: " + i3);
                            return view;
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                        return null;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.pe.ezv1", "gvfoposandty", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                return null;
            }
        };
        this.i = new ConcurrentHashMap<>();
    }
}
