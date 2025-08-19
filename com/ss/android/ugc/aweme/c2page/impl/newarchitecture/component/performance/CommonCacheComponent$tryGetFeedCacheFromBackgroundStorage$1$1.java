package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.performance;

import X.AbstractC552260LeX;
import X.C0G0D;
import X.C1BBR;
import X.C1BBY;
import X.C569140MDt;
import com.ss.android.ugc.aweme.c2page.common.mob.Constants$PlaceholderFailedReason;
import com.ss.android.ugc.aweme.c2page.common.mob.Constants$PlaceholderSuccessReason;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.event.monitor.C2CacheAction;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.LayoutStrategy;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.mob.MobComponent;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedCommonCacheManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.performance.CommonCacheComponent$tryGetFeedCacheFromBackgroundStorage$1$1", f = "CommonCacheComponent.kt", i = {0, 0}, l = {174, 181}, m = "invokeSuspend", n = {"cacheValue", "st"}, s = {"L$0", "J$0"})
/* loaded from: classes6.dex */
public final class CommonCacheComponent$tryGetFeedCacheFromBackgroundStorage$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.BooleanRef $fromExtraData;
    public final /* synthetic */ Ref.BooleanRef $isFromApiPreload;
    public final /* synthetic */ AbstractC552260LeX<?> $this_apply;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ CommonCacheComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonCacheComponent$tryGetFeedCacheFromBackgroundStorage$1$1(CommonCacheComponent commonCacheComponent, Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, AbstractC552260LeX<?> abstractC552260LeX, Continuation<? super CommonCacheComponent$tryGetFeedCacheFromBackgroundStorage$1$1> continuation) {
        super(2, continuation);
        this.this$0 = commonCacheComponent;
        this.$isFromApiPreload = booleanRef;
        this.$fromExtraData = booleanRef2;
        this.$this_apply = abstractC552260LeX;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CommonCacheComponent$tryGetFeedCacheFromBackgroundStorage$1$1(this.this$0, this.$isFromApiPreload, this.$fromExtraData, this.$this_apply, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006d A[RETURN] */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.util.Collection] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r13.label
            r5 = 2
            r12 = 0
            r1 = 1
            if (r0 == 0) goto L23
            if (r0 == r1) goto L15
            if (r0 != r5) goto Lba
            kotlin.ResultKt.throwOnFailure(r14)
        L12:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L15:
            long r2 = r13.J$0
            java.lang.Object r9 = r13.L$1
            kotlin.jvm.internal.Ref$ObjectRef r9 = (kotlin.jvm.internal.Ref.ObjectRef) r9
            java.lang.Object r7 = r13.L$0
            kotlin.jvm.internal.Ref$ObjectRef r7 = (kotlin.jvm.internal.Ref.ObjectRef) r7
            kotlin.ResultKt.throwOnFailure(r14)
            goto L88
        L23:
            kotlin.ResultKt.throwOnFailure(r14)
            kotlin.jvm.internal.Ref$ObjectRef r9 = new kotlin.jvm.internal.Ref$ObjectRef
            r9.<init>()
            com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.performance.CommonCacheComponent r0 = r13.this$0
            kotlin.Lazy r0 = r0.o
            java.lang.Object r0 = r0.getValue()
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            if (r0 == 0) goto Lb8
            java.lang.Object r0 = r0.invoke()
            java.util.List r0 = (java.util.List) r0
        L3d:
            r9.element = r0
            if (r0 == 0) goto L6e
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L6e
            kotlin.jvm.internal.Ref$BooleanRef r0 = r13.$fromExtraData
            r0.element = r1
            com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.performance.CommonCacheComponent r0 = r13.this$0
            r0.getClass()
        L50:
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.performance.CommonCacheComponent$tryGetFeedCacheFromBackgroundStorage$1$1$1 r6 = new com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.performance.CommonCacheComponent$tryGetFeedCacheFromBackgroundStorage$1$1$1
            X.0LeX<?> r7 = r13.$this_apply
            com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.performance.CommonCacheComponent r8 = r13.this$0
            kotlin.jvm.internal.Ref$BooleanRef r10 = r13.$fromExtraData
            kotlin.jvm.internal.Ref$BooleanRef r11 = r13.$isFromApiPreload
            r6.<init>(r7, r8, r9, r10, r11, r12)
            r13.L$0 = r12
            r13.L$1 = r12
            r13.label = r5
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r0, r6, r13)
            if (r0 != r4) goto L12
            return r4
        L6e:
            long r2 = java.lang.System.currentTimeMillis()
            com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.performance.CommonCacheComponent r0 = r13.this$0
            com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedCommonCacheManager r0 = r0.LJJIIZI()
            r13.L$0 = r9
            r13.L$1 = r9
            r13.J$0 = r2
            r13.label = r1
            java.lang.Object r14 = r0.LIZJ(r13)
            if (r14 != r4) goto L87
            return r4
        L87:
            r7 = r9
        L88:
            r9.element = r14
            kotlin.jvm.internal.Ref$BooleanRef r1 = r13.$isFromApiPreload
            com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.performance.CommonCacheComponent r0 = r13.this$0
            com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedCommonCacheManager r0 = r0.LJJIIZI()
            boolean r0 = r0.LJIILIIL()
            r1.element = r0
            com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.performance.CommonCacheComponent r0 = r13.this$0
            r0.getClass()
            java.lang.StringBuilder r6 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "get cachePb cost "
            r6.append(r0)
            long r0 = java.lang.System.currentTimeMillis()
            long r0 = r0 - r2
            r6.append(r0)
            java.lang.String r0 = "ms..."
            r6.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r6)
            r9 = r7
            goto L50
        Lb8:
            r0 = r12
            goto L3d
        Lba:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.performance.CommonCacheComponent$tryGetFeedCacheFromBackgroundStorage$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.performance.CommonCacheComponent$tryGetFeedCacheFromBackgroundStorage$1$1$1", f = "CommonCacheComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.performance.CommonCacheComponent$tryGetFeedCacheFromBackgroundStorage$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Ref.ObjectRef<List<Aweme>> $cacheValue;
        public final /* synthetic */ Ref.BooleanRef $fromExtraData;
        public final /* synthetic */ Ref.BooleanRef $isFromApiPreload;
        public final /* synthetic */ AbstractC552260LeX<?> $this_apply;
        public int label;
        public final /* synthetic */ CommonCacheComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AbstractC552260LeX<?> abstractC552260LeX, CommonCacheComponent commonCacheComponent, Ref.ObjectRef<List<Aweme>> objectRef, Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_apply = abstractC552260LeX;
            this.this$0 = commonCacheComponent;
            this.$cacheValue = objectRef;
            this.$fromExtraData = booleanRef;
            this.$isFromApiPreload = booleanRef2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$this_apply, this.this$0, this.$cacheValue, this.$fromExtraData, this.$isFromApiPreload, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r0v62, types: [T, java.util.List] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Integer numBoxInt;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (!((ArrayList) this.$this_apply.nl1()).isEmpty()) {
                    MobEventsKt.LJIILIIL(C1BBR.LJII(this.this$0), Constants$PlaceholderSuccessReason.DATA_IS_NOT_EMPTY, null, null, null);
                    this.this$0.LJIILIIL().M70(new C569140MDt(this.this$0.h, C2CacheAction.LOAD_DISK_CACHE_FAIL, null, null, null, C2FeedCommonCacheManager.CacheFailedDetail.LOAD_TOO_SLOW.getDetail(), 60), IDispatcher.EventType.NONE);
                    return Unit.INSTANCE;
                }
                List<Aweme> list = this.$cacheValue.element;
                if (list != null) {
                    numBoxInt = Boxing.boxInt(list.size());
                } else {
                    numBoxInt = null;
                }
                if (C0G0D.LJI(numBoxInt) > 0) {
                    if (this.this$0.LJJIJIIJIL()) {
                        this.this$0.LJJIIJZLJL(this.$cacheValue.element);
                    }
                    C1BBY c1bbyLJII = C1BBR.LJII(this.this$0);
                    Constants$PlaceholderSuccessReason constants$PlaceholderSuccessReason = Constants$PlaceholderSuccessReason.READ_LOCAL_CACHE;
                    Long lBoxLong = Boxing.boxLong(this.this$0.LJJIIZI().LJFF);
                    this.this$0.LJJIIZI().getClass();
                    MobEventsKt.LJIILIIL(c1bbyLJII, constants$PlaceholderSuccessReason, lBoxLong, Boxing.boxBoolean(false), Boxing.boxBoolean(this.this$0.LJJIIZI().LJI));
                    this.this$0.LJIILIIL().M70(new C569140MDt(this.this$0.h, C2CacheAction.LOAD_DISK_CACHE_SUCCESS, Boxing.boxBoolean(this.$fromExtraData.element), Boxing.boxBoolean(this.$isFromApiPreload.element), Boxing.boxBoolean(this.this$0.LJJIIZI().LJI), null, 68), IDispatcher.EventType.NONE);
                    Ref.ObjectRef<List<Aweme>> objectRef = this.$cacheValue;
                    LayoutStrategy layoutStrategy = this.this$0.LJIILIIL().getArguments().LIZ.LIZ.LJI.LIZJ;
                    List<Aweme> listEmptyList = this.$cacheValue.element;
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    objectRef.element = CollectionsKt___CollectionsKt.toMutableList((Collection) layoutStrategy.LIZ(listEmptyList));
                    this.$this_apply.pl1((List) this.$cacheValue.element, true, false);
                    this.this$0.LJIILIIL().getArguments().LIZ.LIZ.LJI.LIZJ.LIZIZ();
                    this.this$0.getClass();
                } else {
                    MobEventsKt.LJIIL(C1BBR.LJII(this.this$0), Constants$PlaceholderFailedReason.LOCAL_CACHE_SIZE_ZERO);
                    if (this.this$0.LJJIJIIJI()) {
                        CommonCacheComponent commonCacheComponent = this.this$0;
                        commonCacheComponent.c = true;
                        commonCacheComponent.LJJIJIL();
                    } else {
                        this.this$0.LJIILIIL().M70(new C569140MDt(this.this$0.h, C2CacheAction.LOAD_DISK_CACHE_FAIL, null, null, null, C2FeedCommonCacheManager.CacheFailedDetail.CACHE_VALUE_ERROR.getDetail(), 60), IDispatcher.EventType.NONE);
                        this.$this_apply.qU(null);
                        ((MobComponent) this.this$0.LJIILIIL().N20(Reflection.getOrCreateKotlinClass(MobComponent.class))).h.LIZJ = System.currentTimeMillis();
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
