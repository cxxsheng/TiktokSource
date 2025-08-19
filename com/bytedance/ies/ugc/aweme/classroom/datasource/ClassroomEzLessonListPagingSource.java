package com.bytedance.ies.ugc.aweme.classroom.datasource;

import X.C0XH1;
import X.C780850UdM;
import X.C845280Wz5;
import X.InterfaceC844280WxT;
import com.bytedance.ies.ezlist.paging.EzPagingSource;
import com.bytedance.ies.ugc.aweme.classroom.api.LessonListRequestParams;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* loaded from: classes14.dex */
public final class ClassroomEzLessonListPagingSource implements EzPagingSource<String, InterfaceC844280WxT> {
    public final long a;
    public final boolean b;
    public final int c;
    public final Long d;
    public final boolean e;
    public final C845280Wz5 f;

    @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomEzLessonListPagingSource", f = "ClassroomEzLessonListPagingSource.kt", i = {0}, l = {184, BuildConfig.VERSION_CODE}, m = "loadLatest", n = {"this"}, s = {"L$0"})
    /* renamed from: com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomEzLessonListPagingSource$loadLatest$1, reason: invalid class name */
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
            return ClassroomEzLessonListPagingSource.this.loadLatest(null, this);
        }
    }

    @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomEzLessonListPagingSource", f = "ClassroomEzLessonListPagingSource.kt", i = {0}, l = {BalanceExecutionNormalLow.ID, 166}, m = "loadMore", n = {"this"}, s = {"L$0"})
    /* renamed from: com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomEzLessonListPagingSource$loadMore$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2428731 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C2428731(Continuation<? super C2428731> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ClassroomEzLessonListPagingSource.this.loadMore(null, this);
        }
    }

    @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomEzLessonListPagingSource", f = "ClassroomEzLessonListPagingSource.kt", i = {1}, l = {126, 136, 142}, m = "refresh", n = {"this"}, s = {"L$0"})
    /* renamed from: com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomEzLessonListPagingSource$refresh$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2428751 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C2428751(Continuation<? super C2428751> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ClassroomEzLessonListPagingSource.this.refresh(null, this);
        }
    }

    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    public final Object getKey() {
        return EzPagingSource.DefaultImpls.getKey(this);
    }

    @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomEzLessonListPagingSource$loadLatest$2", f = "ClassroomEzLessonListPagingSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomEzLessonListPagingSource$loadLatest$2, reason: invalid class name */
    /* loaded from: classes53.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function4<Boolean, Boolean, List<? extends InterfaceC844280WxT>, Continuation<? super List<? extends InterfaceC844280WxT>>, Object> {
        public /* synthetic */ Object L$0;
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(4, continuation);
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Boolean bool2, List<? extends InterfaceC844280WxT> list, Continuation<? super List<? extends InterfaceC844280WxT>> continuation) {
            return invoke(bool.booleanValue(), bool2.booleanValue(), list, continuation);
        }

        public final Object invoke(boolean z, boolean z2, List<? extends InterfaceC844280WxT> list, Continuation<? super List<? extends InterfaceC844280WxT>> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.L$0 = list;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return CollectionsKt___CollectionsKt.toMutableList((Collection) this.L$0);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomEzLessonListPagingSource$loadMore$2", f = "ClassroomEzLessonListPagingSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomEzLessonListPagingSource$loadMore$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    public static final class C2428742 extends SuspendLambda implements Function4<Boolean, Boolean, List<? extends InterfaceC844280WxT>, Continuation<? super List<? extends InterfaceC844280WxT>>, Object> {
        public /* synthetic */ Object L$0;
        public /* synthetic */ boolean Z$0;
        public int label;

        public C2428742(Continuation<? super C2428742> continuation) {
            super(4, continuation);
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Boolean bool2, List<? extends InterfaceC844280WxT> list, Continuation<? super List<? extends InterfaceC844280WxT>> continuation) {
            return invoke(bool.booleanValue(), bool2.booleanValue(), list, continuation);
        }

        public final Object invoke(boolean z, boolean z2, List<? extends InterfaceC844280WxT> list, Continuation<? super List<? extends InterfaceC844280WxT>> continuation) {
            C2428742 c2428742 = ClassroomEzLessonListPagingSource.this.new C2428742(continuation);
            c2428742.Z$0 = z2;
            c2428742.L$0 = list;
            return c2428742.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                boolean z = this.Z$0;
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) this.L$0);
                ClassroomEzLessonListPagingSource classroomEzLessonListPagingSource = ClassroomEzLessonListPagingSource.this;
                if (!z) {
                    mutableList.add(classroomEzLessonListPagingSource.f);
                }
                return mutableList;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomEzLessonListPagingSource$refresh$2", f = "ClassroomEzLessonListPagingSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomEzLessonListPagingSource$refresh$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    public static final class C2428762 extends SuspendLambda implements Function4<Boolean, Boolean, List<? extends InterfaceC844280WxT>, Continuation<? super List<? extends InterfaceC844280WxT>>, Object> {
        public /* synthetic */ Object L$0;
        public /* synthetic */ boolean Z$0;
        public int label;

        public C2428762(Continuation<? super C2428762> continuation) {
            super(4, continuation);
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Boolean bool2, List<? extends InterfaceC844280WxT> list, Continuation<? super List<? extends InterfaceC844280WxT>> continuation) {
            return invoke(bool.booleanValue(), bool2.booleanValue(), list, continuation);
        }

        public final Object invoke(boolean z, boolean z2, List<? extends InterfaceC844280WxT> list, Continuation<? super List<? extends InterfaceC844280WxT>> continuation) {
            C2428762 c2428762 = ClassroomEzLessonListPagingSource.this.new C2428762(continuation);
            c2428762.Z$0 = z2;
            c2428762.L$0 = list;
            return c2428762.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                boolean z = this.Z$0;
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) this.L$0);
                if (!z) {
                    mutableList.add(ClassroomEzLessonListPagingSource.this.f);
                }
                return mutableList;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final LessonListRequestParams LIZIZ(C0XH1<String> c0xh1) throws NumberFormatException {
        int i;
        C780850UdM c780850UdM = LessonListRequestParams.Companion;
        Long lValueOf = Long.valueOf(this.a);
        c780850UdM.getClass();
        LessonListRequestParams lessonListRequestParams = new LessonListRequestParams();
        lessonListRequestParams.courseId(lValueOf);
        lessonListRequestParams.count(20);
        long j = 0;
        lessonListRequestParams.cursor(0L);
        lessonListRequestParams.direction(1);
        lessonListRequestParams.count(c0xh1.LIZ);
        if (this.e) {
            i = 2;
        } else {
            i = 0;
        }
        lessonListRequestParams.filterType(i);
        String str = c0xh1.LIZIZ;
        if (str != null) {
            j = Long.parseLong(str);
        }
        lessonListRequestParams.cursor(j);
        return lessonListRequestParams;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0073  */
    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadLatest(X.C0XH1<java.lang.String> r8, kotlin.coroutines.Continuation<? super com.bytedance.ies.ezlist.paging.EzPagingResult<java.lang.String, X.InterfaceC844280WxT>> r9) throws java.lang.NumberFormatException {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomEzLessonListPagingSource.AnonymousClass1
            if (r0 == 0) goto L73
            r6 = r9
            com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomEzLessonListPagingSource$loadLatest$1 r6 = (com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomEzLessonListPagingSource.AnonymousClass1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L73
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r2 = 1
            r4 = 2
            r3 = 0
            if (r0 == 0) goto L2c
            if (r0 == r2) goto L27
            if (r0 != r4) goto L79
            kotlin.ResultKt.throwOnFailure(r1)
        L26:
            return r1
        L27:
            java.lang.Object r2 = r6.L$0
            com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomEzLessonListPagingSource r2 = (com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomEzLessonListPagingSource) r2
            goto L58
        L2c:
            kotlin.ResultKt.throwOnFailure(r1)
            boolean r0 = r7.e
            if (r0 == 0) goto L3e
            com.bytedance.ies.ezlist.paging.EzPagingResult$Companion r1 = com.bytedance.ies.ezlist.paging.EzPagingResult.Companion
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            com.bytedance.ies.ezlist.paging.EzPagingResult$Success r0 = r1.success(r3, r3, r0)
            return r0
        L3e:
            com.bytedance.ies.ugc.aweme.classroom.api.LessonListRequestParams r1 = r7.LIZIZ(r8)
            r1.direction(r4)
            kotlin.Lazy r0 = com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApi.LIZ     // Catch: java.lang.Throwable -> L82
            r6.L$0 = r7     // Catch: java.lang.Throwable -> L82
            r6.label = r2     // Catch: java.lang.Throwable -> L82
            com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApi$RealApi r0 = com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApi.LIZIZ()     // Catch: java.lang.Throwable -> L82
            java.lang.Object r1 = r0.fetchLessonList(r1, r6)     // Catch: java.lang.Throwable -> L82
            if (r1 != r5) goto L56
            goto L81
        L56:
            r2 = r7
            goto L5b
        L58:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Throwable -> L82
        L5b:
            com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApiResponse r1 = (com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApiResponse) r1     // Catch: java.lang.Throwable -> L82
            java.lang.Object r1 = r1.getData()     // Catch: java.lang.Throwable -> L82
            com.bytedance.ies.ugc.aweme.classroom.bean.LessonListResponse r1 = (com.bytedance.ies.ugc.aweme.classroom.bean.LessonListResponse) r1     // Catch: java.lang.Throwable -> L82
            com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomEzLessonListPagingSource$loadLatest$2 r0 = new com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomEzLessonListPagingSource$loadLatest$2
            r0.<init>(r3)
            r6.L$0 = r3
            r6.label = r4
            java.lang.Object r1 = r2.LIZ(r1, r0, r6)
            if (r1 != r5) goto L26
            return r5
        L73:
            com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomEzLessonListPagingSource$loadLatest$1 r6 = new com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomEzLessonListPagingSource$loadLatest$1
            r6.<init>(r9)
            goto L12
        L79:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L81:
            return r5
        L82:
            r4 = move-exception
            java.lang.String r3 = "c.b.ie.u.aw.cla.dat3.cla1"
            java.lang.String r2 = "lolat"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r1 = "LessonListPagingSource"
            java.lang.String r0 = kotlin.ExceptionsKt__ExceptionsKt.stackTraceToString(r4)
            X.C844080Wx9.LIZIZ(r1, r0)
            com.bytedance.ies.ezlist.paging.EzPagingResult$Companion r0 = com.bytedance.ies.ezlist.paging.EzPagingResult.Companion
            com.bytedance.ies.ezlist.paging.EzPagingResult$Error r0 = r0.error(r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomEzLessonListPagingSource.loadLatest(X.0XH1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0073  */
    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadMore(X.C0XH1<java.lang.String> r8, kotlin.coroutines.Continuation<? super com.bytedance.ies.ezlist.paging.EzPagingResult<java.lang.String, X.InterfaceC844280WxT>> r9) throws java.lang.NumberFormatException {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomEzLessonListPagingSource.C2428731
            if (r0 == 0) goto L73
            r6 = r9
            com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomEzLessonListPagingSource$loadMore$1 r6 = (com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomEzLessonListPagingSource.C2428731) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L73
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 2
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L2c
            if (r0 == r2) goto L27
            if (r0 != r4) goto L79
            kotlin.ResultKt.throwOnFailure(r1)
        L26:
            return r1
        L27:
            java.lang.Object r2 = r6.L$0
            com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomEzLessonListPagingSource r2 = (com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomEzLessonListPagingSource) r2
            goto L58
        L2c:
            kotlin.ResultKt.throwOnFailure(r1)
            boolean r0 = r7.e
            if (r0 == 0) goto L3e
            com.bytedance.ies.ezlist.paging.EzPagingResult$Companion r1 = com.bytedance.ies.ezlist.paging.EzPagingResult.Companion
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            com.bytedance.ies.ezlist.paging.EzPagingResult$Success r0 = r1.success(r3, r3, r0)
            return r0
        L3e:
            com.bytedance.ies.ugc.aweme.classroom.api.LessonListRequestParams r1 = r7.LIZIZ(r8)
            r1.direction(r2)
            kotlin.Lazy r0 = com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApi.LIZ     // Catch: java.lang.Throwable -> L82
            r6.L$0 = r7     // Catch: java.lang.Throwable -> L82
            r6.label = r2     // Catch: java.lang.Throwable -> L82
            com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApi$RealApi r0 = com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApi.LIZIZ()     // Catch: java.lang.Throwable -> L82
            java.lang.Object r1 = r0.fetchLessonList(r1, r6)     // Catch: java.lang.Throwable -> L82
            if (r1 != r5) goto L56
            goto L81
        L56:
            r2 = r7
            goto L5b
        L58:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Throwable -> L82
        L5b:
            com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApiResponse r1 = (com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApiResponse) r1     // Catch: java.lang.Throwable -> L82
            java.lang.Object r1 = r1.getData()     // Catch: java.lang.Throwable -> L82
            com.bytedance.ies.ugc.aweme.classroom.bean.LessonListResponse r1 = (com.bytedance.ies.ugc.aweme.classroom.bean.LessonListResponse) r1     // Catch: java.lang.Throwable -> L82
            com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomEzLessonListPagingSource$loadMore$2 r0 = new com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomEzLessonListPagingSource$loadMore$2
            r0.<init>(r3)
            r6.L$0 = r3
            r6.label = r4
            java.lang.Object r1 = r2.LIZ(r1, r0, r6)
            if (r1 != r5) goto L26
            return r5
        L73:
            com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomEzLessonListPagingSource$loadMore$1 r6 = new com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomEzLessonListPagingSource$loadMore$1
            r6.<init>(r9)
            goto L12
        L79:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L81:
            return r5
        L82:
            r4 = move-exception
            java.lang.String r3 = "c.b.ie.u.aw.cla.dat3.cla1"
            java.lang.String r2 = "lomor"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r1 = "LessonListPagingSource"
            java.lang.String r0 = kotlin.ExceptionsKt__ExceptionsKt.stackTraceToString(r4)
            X.C844080Wx9.LIZIZ(r1, r0)
            com.bytedance.ies.ezlist.paging.EzPagingResult$Companion r0 = com.bytedance.ies.ezlist.paging.EzPagingResult.Companion
            com.bytedance.ies.ezlist.paging.EzPagingResult$Error r0 = r0.error(r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomEzLessonListPagingSource.loadMore(X.0XH1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f7  */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.List] */
    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object refresh(X.C0XH1<java.lang.String> r15, kotlin.coroutines.Continuation<? super com.bytedance.ies.ezlist.paging.EzPagingResult<java.lang.String, X.InterfaceC844280WxT>> r16) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomEzLessonListPagingSource.refresh(X.0XH1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0272 A[PHI: r1 r4 r6
      0x0272: PHI (r1v5 boolean) = (r1v1 boolean), (r1v6 boolean) binds: [B:181:0x02a2, B:166:0x0271] A[DONT_GENERATE, DONT_INLINE]
      0x0272: PHI (r4v5 java.util.ArrayList) = (r4v19 java.util.ArrayList), (r4v20 java.util.ArrayList) binds: [B:181:0x02a2, B:166:0x0271] A[DONT_GENERATE, DONT_INLINE]
      0x0272: PHI (r6v4 boolean) = (r6v1 boolean), (r6v5 boolean) binds: [B:181:0x02a2, B:166:0x0271] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02a0 A[PHI: r4
      0x02a0: PHI (r4v1 java.util.ArrayList) = (r4v14 java.util.ArrayList), (r4v28 java.util.ArrayList) binds: [B:161:0x0262, B:163:0x0268] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02a5 A[PHI: r1 r4
      0x02a5: PHI (r1v2 boolean) = (r1v1 boolean), (r1v5 boolean), (r1v5 boolean) binds: [B:181:0x02a2, B:168:0x0276, B:170:0x027c] A[DONT_GENERATE, DONT_INLINE]
      0x02a5: PHI (r4v3 java.util.ArrayList) = (r4v23 java.util.ArrayList), (r4v24 java.util.ArrayList), (r4v25 java.util.ArrayList) binds: [B:181:0x02a2, B:168:0x0276, B:170:0x027c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006c A[PHI: r2
      0x006c: PHI (r2v3 java.lang.String) = (r2v2 java.lang.String), (r2v5 java.lang.String), (r2v5 java.lang.String) binds: [B:28:0x0069, B:21:0x0050, B:23:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x016e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(com.bytedance.ies.ugc.aweme.classroom.bean.LessonListResponse r38, kotlin.jvm.functions.Function4<? super java.lang.Boolean, ? super java.lang.Boolean, ? super java.util.List<? extends X.InterfaceC844280WxT>, ? super kotlin.coroutines.Continuation<? super java.util.List<? extends X.InterfaceC844280WxT>>, ? extends java.lang.Object> r39, kotlin.coroutines.Continuation<? super com.bytedance.ies.ezlist.paging.EzPagingResult<java.lang.String, X.InterfaceC844280WxT>> r40) {
        /*
            Method dump skipped, instructions count: 700
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomEzLessonListPagingSource.LIZ(com.bytedance.ies.ugc.aweme.classroom.bean.LessonListResponse, kotlin.jvm.functions.Function4, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public ClassroomEzLessonListPagingSource(long j, boolean z, long j2, long j3, int i, Long l, boolean z2) {
        boolean z3;
        String str;
        this.a = j;
        this.b = z;
        this.c = i;
        this.d = l;
        this.e = z2;
        if (j3 >= j2) {
            z3 = true;
        } else {
            z3 = false;
        }
        long j4 = j3 + 1;
        if (z3) {
            str = "课程已更新完成";
        } else {
            str = "即将更新，敬请期待";
        }
        this.f = new C845280Wz5(str, Long.valueOf(j4), z3, 1);
    }
}
