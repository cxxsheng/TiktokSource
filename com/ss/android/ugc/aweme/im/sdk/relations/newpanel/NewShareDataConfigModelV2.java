package com.ss.android.ugc.aweme.im.sdk.relations.newpanel;

import X.C0FQF;
import X.C1840570xt6;
import X.InterfaceC1840840xtX;
import X.InterfaceC498090JYm;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.base.BaseSearchableRelationModelV2;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.relationpanel.IMContactSelectDataConfig;
import com.ss.android.ugc.aweme.im.service.model.relationpanel.LoadallType;
import com.ss.android.ugc.aweme.im.thread.IMGrowthAsyncExtKt;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* loaded from: classes31.dex */
public final class NewShareDataConfigModelV2 extends BaseSearchableRelationModelV2 {
    public final IMContactSelectDataConfig e;
    public final boolean f;
    public final InterfaceC498090JYm g;
    public List<? extends IMContact> h;
    public boolean i;
    public Job j;
    public boolean k;
    public boolean l;

    @Override // X.InterfaceC1840830xtW
    public final void resetData() {
    }

    @Override // X.InterfaceC1840830xtW
    public final void refresh() {
        loadMore();
    }

    @Override // X.InterfaceC1840830xtW
    public final List<C1840570xt6> LIZ() {
        return new ArrayList();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.newpanel.base.BaseSearchableRelationModelV2
    public final List<IMContact> LIZJ() {
        return CollectionsKt___CollectionsKt.toMutableList((Collection) this.h);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.newpanel.base.BaseSearchableRelationModelV2
    public final void LIZIZ() {
        this.k = true;
        Job job = this.j;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    @Override // X.InterfaceC1840830xtW
    public final boolean hasMore() {
        if (this.f && this.g.hasMore()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1840830xtW
    public final void loadMore() {
        if (this.i) {
            return;
        }
        this.i = true;
        this.j = IMGrowthAsyncExtKt.LIZ(EmptyCoroutineContext.INSTANCE, new AnonymousClass1(null));
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.relations.newpanel.NewShareDataConfigModelV2$loadMore$1", f = "NewShareDataConfigModelV2.kt", i = {0, 1}, l = {69, 72, 76}, m = "invokeSuspend", n = {"monitor", "monitor"}, s = {"L$0", "L$0"})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.NewShareDataConfigModelV2$loadMore$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public Object L$0;
        public Object L$1;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NewShareDataConfigModelV2.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.relations.newpanel.NewShareDataConfigModelV2$loadMore$1$1", f = "NewShareDataConfigModelV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.NewShareDataConfigModelV2$loadMore$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C02861 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int label;
            public final /* synthetic */ NewShareDataConfigModelV2 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02861(NewShareDataConfigModelV2 newShareDataConfigModelV2, Continuation<? super C02861> continuation) {
                super(2, continuation);
                this.this$0 = newShareDataConfigModelV2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02861(this.this$0, continuation);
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
                    NewShareDataConfigModelV2 newShareDataConfigModelV2 = this.this$0;
                    newShareDataConfigModelV2.i = false;
                    InterfaceC1840840xtX<IMContact> interfaceC1840840xtX = newShareDataConfigModelV2.a;
                    if (interfaceC1840840xtX != null) {
                        List<IMContact> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) newShareDataConfigModelV2.h);
                        this.this$0.getClass();
                        interfaceC1840840xtX.zi1(mutableList, new ArrayList(), LoadallType.PAGE, this.this$0.g.hasMore());
                    }
                    NewShareDataConfigModelV2 newShareDataConfigModelV22 = this.this$0;
                    if (!newShareDataConfigModelV22.f && !newShareDataConfigModelV22.k && newShareDataConfigModelV22.g.hasMore()) {
                        this.this$0.loadMore();
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C0FQF c0fqf;
            String str;
            NewShareDataConfigModelV2 newShareDataConfigModelV2;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            ResultKt.throwOnFailure(obj);
                            return Unit.INSTANCE;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    newShareDataConfigModelV2 = (NewShareDataConfigModelV2) this.L$1;
                    c0fqf = (C0FQF) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    List<? extends IMContact> list = (List) obj;
                    newShareDataConfigModelV2.getClass();
                    Intrinsics.checkNotNullParameter(list, "<set-?>");
                    newShareDataConfigModelV2.h = list;
                } else {
                    newShareDataConfigModelV2 = (NewShareDataConfigModelV2) this.L$1;
                    c0fqf = (C0FQF) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    List<? extends IMContact> list2 = (List) obj;
                    newShareDataConfigModelV2.getClass();
                    Intrinsics.checkNotNullParameter(list2, "<set-?>");
                    newShareDataConfigModelV2.h = list2;
                }
            } else {
                ResultKt.throwOnFailure(obj);
                IMContactSelectDataConfig iMContactSelectDataConfig = NewShareDataConfigModelV2.this.e;
                if (iMContactSelectDataConfig == null || (str = iMContactSelectDataConfig.LIZIZ) == null) {
                    str = "";
                }
                c0fqf = new C0FQF("NewShareDataConfigModelV2", str);
                c0fqf.LIZ();
                newShareDataConfigModelV2 = NewShareDataConfigModelV2.this;
                if (newShareDataConfigModelV2.l) {
                    newShareDataConfigModelV2.l = false;
                    InterfaceC498090JYm interfaceC498090JYm = newShareDataConfigModelV2.g;
                    this.L$0 = c0fqf;
                    this.L$1 = newShareDataConfigModelV2;
                    this.label = 1;
                    obj = interfaceC498090JYm.LIZ(null, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    List<? extends IMContact> list22 = (List) obj;
                    newShareDataConfigModelV2.getClass();
                    Intrinsics.checkNotNullParameter(list22, "<set-?>");
                    newShareDataConfigModelV2.h = list22;
                } else if (!newShareDataConfigModelV2.f) {
                    InterfaceC498090JYm interfaceC498090JYm2 = newShareDataConfigModelV2.g;
                    Integer numBoxInt = Boxing.boxInt(CameraPositionSearchWaitTime.DEFAULT);
                    this.L$0 = c0fqf;
                    this.L$1 = newShareDataConfigModelV2;
                    this.label = 2;
                    obj = interfaceC498090JYm2.LIZ(numBoxInt, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    List<? extends IMContact> list3 = (List) obj;
                    newShareDataConfigModelV2.getClass();
                    Intrinsics.checkNotNullParameter(list3, "<set-?>");
                    newShareDataConfigModelV2.h = list3;
                }
            }
            Map<String, String> map = NewShareDataConfigModelV2.this.g.getMobExt();
            c0fqf.getClass();
            Intrinsics.checkNotNullParameter(map, "map");
            c0fqf.LJFF.putAll(map);
            c0fqf.LIZIZ(NewShareDataConfigModelV2.this.h.size());
            MainCoroutineDispatcher main = Dispatchers.getMain();
            C02861 c02861 = new C02861(NewShareDataConfigModelV2.this, null);
            this.L$0 = null;
            this.L$1 = null;
            this.label = 3;
            if (BuildersKt.withContext(main, c02861, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0039 A[PHI: r1
      0x0039: PHI (r1v3 java.lang.String) = (r1v0 java.lang.String), (r1v4 java.lang.String) binds: [B:21:0x0037, B:19:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006a A[PHI: r1
      0x006a: PHI (r1v1 java.lang.String) = (r1v0 java.lang.String), (r1v3 java.lang.String), (r1v3 java.lang.String), (r1v3 java.lang.String) binds: [B:21:0x0037, B:23:0x003b, B:25:0x003f, B:27:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public NewShareDataConfigModelV2(com.ss.android.ugc.aweme.im.service.model.ContactParams r6, com.ss.android.ugc.aweme.im.service.model.FilterData.Key r7) {
        /*
            r5 = this;
            java.lang.String r0 = "sourceKey"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r5.<init>()
            r4 = 0
            if (r6 == 0) goto L6f
            com.ss.android.ugc.aweme.im.service.model.ListParams r0 = r6.LJIIIZ
            if (r0 == 0) goto L6f
            com.ss.android.ugc.aweme.im.service.model.relationpanel.IMContactSelectDataConfig r0 = r0.LIZ
        L11:
            r5.e = r0
            if (r6 == 0) goto L6d
            com.ss.android.ugc.aweme.im.service.model.ListParams r0 = r6.LJIIIZ
            if (r0 == 0) goto L6d
            X.0xsH r0 = r0.LJJIJIIJI
            if (r0 == 0) goto L6d
            boolean r0 = r0.LIZ
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L23:
            boolean r3 = X.C098S.LIZIZ(r0)
            r5.f = r3
            X.0y2y r2 = X.C1846690y2y.LIZIZ
            if (r6 == 0) goto L35
            com.ss.android.ugc.aweme.im.service.model.ListParams r0 = r6.LJIIIZ
            if (r0 == 0) goto L35
            java.lang.String r1 = r0.LJJIJL
            if (r1 != 0) goto L39
        L35:
            java.lang.String r1 = ""
            if (r6 == 0) goto L6a
        L39:
            com.ss.android.ugc.aweme.im.service.model.ListParams r0 = r6.LJIIIZ
            if (r0 == 0) goto L6a
            X.0xsH r0 = r0.LJJIJIIJI
            if (r0 == 0) goto L6a
            int r0 = r0.LIZIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r0.intValue()
            if (r3 == 0) goto L6a
            int r0 = r0.intValue()
        L50:
            X.0JYm r0 = r2.LJIILIIL(r0, r1)
            r5.g = r0
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            r5.h = r0
            r0 = 1
            r5.l = r0
            if (r6 == 0) goto L67
            com.ss.android.ugc.aweme.im.service.model.SearchParams r0 = r6.LJI
            if (r0 == 0) goto L67
            X.0Etr<com.ss.android.ugc.aweme.im.service.model.IMContact> r4 = r0.LIZIZ
        L67:
            r5.c = r4
            return
        L6a:
            r0 = 25
            goto L50
        L6d:
            r0 = r4
            goto L23
        L6f:
            r0 = r4
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.NewShareDataConfigModelV2.<init>(com.ss.android.ugc.aweme.im.service.model.ContactParams, com.ss.android.ugc.aweme.im.service.model.FilterData$Key):void");
    }
}
