package com.ss.android.ugc.aweme.tools.draft.security.base;

import X.C1898800zP1;
import Y.AConsumerS124S0100000_37;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.shortvideo.xbiz.CreationXBizConfig;
import com.ss.android.ugc.aweme.shortvideo.xbiz.XBizEvent;
import com.ss.android.ugc.aweme.tools.draft.security.database.XBizDBService;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;

/* loaded from: classes32.dex */
public final class XBizMessageProcessor {
    public final XBizMessenger LIZ;
    public final Lazy LIZIZ;
    public final C1898800zP1 LIZJ;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draft.security.base.XBizMessageProcessor$1", f = "XBizMessageProcessor.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.draft.security.base.XBizMessageProcessor$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return XBizMessageProcessor.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* renamed from: com.ss.android.ugc.aweme.tools.draft.security.base.XBizMessageProcessor$1$2, reason: invalid class name */
        /* loaded from: classes49.dex */
        public static final class AnonymousClass2<T> implements FlowCollector {
            public final /* synthetic */ XBizMessageProcessor a;

            public AnonymousClass2(XBizMessageProcessor xBizMessageProcessor) {
                this.a = xBizMessageProcessor;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
            /* JADX WARN: Removed duplicated region for block: B:172:0x061f  */
            /* JADX WARN: Removed duplicated region for block: B:178:0x0664  */
            /* JADX WARN: Removed duplicated region for block: B:183:0x0689  */
            /* JADX WARN: Removed duplicated region for block: B:186:0x0693  */
            /* JADX WARN: Removed duplicated region for block: B:191:0x06b8  */
            /* JADX WARN: Removed duplicated region for block: B:195:0x06e2  */
            /* JADX WARN: Removed duplicated region for block: B:201:0x0708  */
            /* JADX WARN: Removed duplicated region for block: B:204:0x0719  */
            /* JADX WARN: Removed duplicated region for block: B:219:0x07c7  */
            /* JADX WARN: Removed duplicated region for block: B:233:0x08e8  */
            /* JADX WARN: Removed duplicated region for block: B:236:0x08f4  */
            /* JADX WARN: Removed duplicated region for block: B:239:0x0915  */
            /* JADX WARN: Removed duplicated region for block: B:242:0x0926  */
            /* JADX WARN: Removed duplicated region for block: B:244:0x092b  */
            /* JADX WARN: Removed duplicated region for block: B:248:0x094e  */
            /* JADX WARN: Removed duplicated region for block: B:257:0x097f  */
            /* JADX WARN: Removed duplicated region for block: B:258:0x0981  */
            /* JADX WARN: Removed duplicated region for block: B:260:0x0995  */
            /* JADX WARN: Removed duplicated region for block: B:263:0x09ab  */
            /* JADX WARN: Removed duplicated region for block: B:269:0x0a01  */
            /* JADX WARN: Removed duplicated region for block: B:272:0x0a0e  */
            /* JADX WARN: Removed duplicated region for block: B:30:0x00f9  */
            /* JADX WARN: Removed duplicated region for block: B:39:0x015b A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:46:0x01c1  */
            /* JADX WARN: Removed duplicated region for block: B:81:0x033f  */
            /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r12v16, types: [X.1IBX, X.1IBZ, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r13v0, types: [com.ss.android.ugc.aweme.shortvideo.xbiz.XBizEvent, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r13v15 */
            /* JADX WARN: Type inference failed for: r13v23, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r13v32, types: [com.ss.android.ugc.aweme.shortvideo.xbiz.XBizEvent] */
            /* JADX WARN: Type inference failed for: r13v33 */
            /* JADX WARN: Type inference failed for: r13v46 */
            /* JADX WARN: Type inference failed for: r13v47 */
            /* JADX WARN: Type inference failed for: r13v54 */
            /* JADX WARN: Type inference failed for: r13v55 */
            /* JADX WARN: Type inference failed for: r13v68 */
            /* JADX WARN: Type inference failed for: r13v69 */
            /* JADX WARN: Type inference failed for: r16v8, types: [X.1IBW] */
            /* JADX WARN: Type inference failed for: r1v28, types: [X.1IBd] */
            /* JADX WARN: Type inference failed for: r2v18, types: [X.1IBa, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r2v19, types: [X.1IBb] */
            /* JADX WARN: Type inference failed for: r2v20, types: [X.1IBY] */
            /* JADX WARN: Type inference failed for: r2v21, types: [X.1IBY] */
            /* JADX WARN: Type inference failed for: r2v22, types: [X.1IBg, X.1IBh, X.1IBl] */
            /* JADX WARN: Type inference failed for: r2v23, types: [X.1IBW] */
            /* JADX WARN: Type inference failed for: r3v16, types: [X.1IBg, X.1IBh, X.1IBp] */
            /* JADX WARN: Type inference failed for: r3v17, types: [X.1IBg, X.1IBh, X.1IBn] */
            /* JADX WARN: Type inference failed for: r3v18, types: [X.1IBg, X.1IBh, X.1IBm] */
            /* JADX WARN: Type inference failed for: r3v22, types: [X.1IBg, X.1IBk] */
            /* JADX WARN: Type inference failed for: r3v5, types: [X.1IBh] */
            /* JADX WARN: Type inference failed for: r3v7, types: [X.1IBh] */
            /* JADX WARN: Type inference failed for: r5v11, types: [X.1IBh] */
            /* JADX WARN: Type inference failed for: r5v20, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r5v28, types: [X.1IBX, X.1IBZ, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r5v30 */
            /* JADX WARN: Type inference failed for: r6v35, types: [X.1IBh] */
            /* JADX WARN: Type inference failed for: r6v6, types: [X.1IBh] */
            /* JADX WARN: Type inference failed for: r6v8, types: [X.1IBh] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:182:0x0687 -> B:189:0x06b2). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:183:0x0689 -> B:184:0x068d). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:233:0x08e8 -> B:246:0x0948). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0136 -> B:37:0x013b). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0139 -> B:37:0x013b). Please report as a decompilation issue!!! */
            @Override // kotlinx.coroutines.flow.FlowCollector
            /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(com.ss.android.ugc.aweme.shortvideo.xbiz.XBizEvent r21, kotlin.coroutines.Continuation<? super kotlin.Unit> r22) {
                /*
                    Method dump skipped, instructions count: 2614
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draft.security.base.XBizMessageProcessor.AnonymousClass1.AnonymousClass2.emit(com.ss.android.ugc.aweme.shortvideo.xbiz.XBizEvent, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draft.security.base.XBizMessageProcessor$1$1", f = "XBizMessageProcessor.kt", i = {0}, l = {74}, m = "invokeSuspend", n = {"attempt"}, s = {"J$0"})
        /* renamed from: com.ss.android.ugc.aweme.tools.draft.security.base.XBizMessageProcessor$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C03821 extends SuspendLambda implements Function4<FlowCollector<? super XBizEvent>, Throwable, Long, Continuation<? super Boolean>, Object> {
            public /* synthetic */ long J$0;
            public int label;

            public C03821(Continuation<? super C03821> continuation) {
                super(4, continuation);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super XBizEvent> flowCollector, Throwable th, Long l, Continuation<? super Boolean> continuation) {
                return invoke(flowCollector, th, l.longValue(), continuation);
            }

            public final Object invoke(FlowCollector<? super XBizEvent> flowCollector, Throwable th, long j, Continuation<? super Boolean> continuation) {
                C03821 c03821 = new C03821(continuation);
                c03821.J$0 = j;
                return c03821.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                long j;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                boolean z = true;
                if (i != 0) {
                    if (i == 1) {
                        j = this.J$0;
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    j = this.J$0;
                    long jLIZIZ = CreationXBizConfig.LIZ().LIZIZ();
                    this.J$0 = j;
                    this.label = 1;
                    if (DelayKt.delay(jLIZIZ, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                if (j >= CreationXBizConfig.LIZ().LIZJ()) {
                    z = false;
                }
                return Boxing.boxBoolean(z);
            }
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
                SharedFlow<XBizEvent> sharedFlow = XBizMessageProcessor.this.LIZ.LIZIZ;
                C03821 c03821 = new C03821(null);
                Intrinsics.checkNotNull(sharedFlow, "null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T of kotlinx.coroutines.flow.LintKt.retryWhen>");
                Flow flowRetryWhen = FlowKt.retryWhen(sharedFlow, c03821);
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(XBizMessageProcessor.this);
                this.label = 1;
                if (flowRetryWhen.collect(anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final XBizDBService LIZ() {
        return (XBizDBService) this.LIZIZ.getValue();
    }

    public XBizMessageProcessor(XBizMessenger messenger) {
        Intrinsics.checkNotNullParameter(messenger, "messenger");
        this.LIZ = messenger;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(678));
        this.LIZJ = new C1898800zP1(CreationXBizConfig.LIZ().LIZ());
        Observable.interval(CreationXBizConfig.LIZ().LIZ(), TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS897S0100000_13(this, 652), 45));
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(X.C761100Tmb r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.tools.draft.security.base.XBizMessageProcessor$processFileInfo$1
            if (r0 == 0) goto Ld0
            r3 = r10
            com.ss.android.ugc.aweme.tools.draft.security.base.XBizMessageProcessor$processFileInfo$1 r3 = (com.ss.android.ugc.aweme.tools.draft.security.base.XBizMessageProcessor$processFileInfo$1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Ld0
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r7 = r3.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r2 = 3
            r5 = 2
            r6 = 1
            java.lang.String r1 = "error"
            if (r0 == 0) goto L45
            if (r0 == r6) goto L79
            if (r0 == r5) goto Lc5
            if (r0 != r2) goto Ld7
            java.lang.Object r9 = r3.L$0
            X.0Tmb r9 = (X.C761100Tmb) r9
            kotlin.ResultKt.throwOnFailure(r7)
        L2e:
            kotlin.Pair r7 = (kotlin.Pair) r7
        L30:
            java.lang.Object r0 = r7.getFirst()
            java.lang.String r0 = (java.lang.String) r0
            r9.LJFF(r0)
            java.lang.Object r0 = r7.getSecond()
            java.lang.String r0 = (java.lang.String) r0
            r9.LJIIJ(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L45:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.String r0 = r9.LIZLLL()
            if (r0 != 0) goto L4f
            r0 = r1
        L4f:
            java.lang.String r0 = com.ss.android.ugc.aweme.tools.draft.security.events.FileInfoKt.LIZ(r0)
            r9.LJIIL(r0)
            java.lang.String r0 = r9.LIZJ()
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L6e
            java.lang.String r0 = r9.LIZJ()
            if (r0 != 0) goto L67
            r0 = r1
        L67:
            java.lang.String r0 = com.ss.android.ugc.aweme.tools.draft.security.events.FileInfoKt.LIZ(r0)
            r9.LJIILL(r0)
        L6e:
            r3.L$0 = r9
            r3.label = r6
            java.lang.Object r0 = com.ss.android.ugc.aweme.tools.draft.security.events.FileInfoKt.LIZJ(r9, r3)
            if (r0 != r4) goto L80
            return r4
        L79:
            java.lang.Object r9 = r3.L$0
            X.0Tmb r9 = (X.C761100Tmb) r9
            kotlin.ResultKt.throwOnFailure(r7)
        L80:
            java.lang.String r0 = r9.LIZLLL()
            boolean r0 = com.ss.android.ugc.tools.utils.FileAdapterUtils.LJIJJLI(r0)
            if (r0 != 0) goto Lba
            java.lang.String r0 = r9.LIZJ()
            boolean r0 = com.ss.android.ugc.tools.utils.FileAdapterUtils.LJIJJLI(r0)
            if (r0 != 0) goto Lba
            java.lang.String r0 = r9.LIZLLL()
            boolean r0 = com.ss.android.ugc.aweme.tools.draft.security.events.FileInfoKt.LJ(r0)
            if (r0 != 0) goto Lba
            java.lang.String r0 = r9.LIZJ()
            boolean r0 = com.ss.android.ugc.aweme.tools.draft.security.events.FileInfoKt.LJ(r0)
            if (r0 != 0) goto Lba
            java.lang.String r0 = r9.LIZLLL()
            if (r0 == 0) goto Laf
            r1 = r0
        Laf:
            r3.L$0 = r9
            r3.label = r2
            java.lang.Object r7 = com.ss.android.ugc.aweme.tools.draft.security.events.FileInfoKt.LIZIZ(r1, r3)
            if (r7 != r4) goto L2e
            return r4
        Lba:
            r3.L$0 = r9
            r3.label = r5
            java.lang.Object r7 = com.ss.android.ugc.aweme.tools.draft.security.events.FileInfoKt.LJFF(r9, r3)
            if (r7 != r4) goto Lcc
            return r4
        Lc5:
            java.lang.Object r9 = r3.L$0
            X.0Tmb r9 = (X.C761100Tmb) r9
            kotlin.ResultKt.throwOnFailure(r7)
        Lcc:
            kotlin.Pair r7 = (kotlin.Pair) r7
            goto L30
        Ld0:
            com.ss.android.ugc.aweme.tools.draft.security.base.XBizMessageProcessor$processFileInfo$1 r3 = new com.ss.android.ugc.aweme.tools.draft.security.base.XBizMessageProcessor$processFileInfo$1
            r3.<init>(r8, r10)
            goto L12
        Ld7:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draft.security.base.XBizMessageProcessor.LIZIZ(X.0Tmb, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(X.C1898780zOz r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.tools.draft.security.base.XBizMessageProcessor$processUploadInfo$1
            if (r0 == 0) goto Lab
            r5 = r10
            com.ss.android.ugc.aweme.tools.draft.security.base.XBizMessageProcessor$processUploadInfo$1 r5 = (com.ss.android.ugc.aweme.tools.draft.security.base.XBizMessageProcessor$processUploadInfo$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lab
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r7 = 3
            r4 = 2
            r3 = 1
            r2 = 0
            if (r0 == 0) goto L44
            if (r0 == r3) goto L77
            if (r0 == r4) goto L8f
            if (r0 != r7) goto Lb2
            java.lang.Object r9 = r5.L$0
            X.0zOz r9 = (X.C1898780zOz) r9
            kotlin.ResultKt.throwOnFailure(r1)
        L2d:
            kotlin.Pair r1 = (kotlin.Pair) r1
        L2f:
            java.lang.Object r0 = r1.getFirst()
            java.lang.String r0 = (java.lang.String) r0
            r9.LIZIZ(r0)
            java.lang.Object r0 = r1.getSecond()
            java.lang.String r0 = (java.lang.String) r0
            r9.LIZJ(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L44:
            kotlin.ResultKt.throwOnFailure(r1)
            java.lang.String r0 = r9.LIZ()
            java.lang.String r1 = "error"
            if (r0 != 0) goto L50
            r0 = r1
        L50:
            java.lang.String r0 = com.ss.android.ugc.aweme.tools.draft.security.events.FileInfoKt.LIZ(r0)
            r9.LIZLLL(r0)
            java.lang.String r0 = r9.LIZ()
            boolean r0 = com.ss.android.ugc.tools.utils.FileAdapterUtils.LJIJJLI(r0)
            if (r0 == 0) goto L99
            X.0Tmb r0 = new X.0Tmb
            java.lang.String r1 = r9.LIZ()
            r0.<init>(r1, r2, r2)
            r5.L$0 = r9
            r5.L$1 = r0
            r5.label = r3
            java.lang.Object r1 = com.ss.android.ugc.aweme.tools.draft.security.events.FileInfoKt.LIZJ(r0, r5)
            if (r1 != r6) goto L82
            return r6
        L77:
            java.lang.Object r0 = r5.L$1
            X.0Tmb r0 = (X.C761100Tmb) r0
            java.lang.Object r9 = r5.L$0
            X.0zOz r9 = (X.C1898780zOz) r9
            kotlin.ResultKt.throwOnFailure(r1)
        L82:
            r5.L$0 = r9
            r5.L$1 = r2
            r5.label = r4
            java.lang.Object r1 = com.ss.android.ugc.aweme.tools.draft.security.events.FileInfoKt.LJFF(r0, r5)
            if (r1 != r6) goto L96
            return r6
        L8f:
            java.lang.Object r9 = r5.L$0
            X.0zOz r9 = (X.C1898780zOz) r9
            kotlin.ResultKt.throwOnFailure(r1)
        L96:
            kotlin.Pair r1 = (kotlin.Pair) r1
            goto L2f
        L99:
            java.lang.String r0 = r9.LIZ()
            if (r0 == 0) goto La0
            r1 = r0
        La0:
            r5.L$0 = r9
            r5.label = r7
            java.lang.Object r1 = com.ss.android.ugc.aweme.tools.draft.security.events.FileInfoKt.LIZIZ(r1, r5)
            if (r1 != r6) goto L2d
            return r6
        Lab:
            com.ss.android.ugc.aweme.tools.draft.security.base.XBizMessageProcessor$processUploadInfo$1 r5 = new com.ss.android.ugc.aweme.tools.draft.security.base.XBizMessageProcessor$processUploadInfo$1
            r5.<init>(r8, r10)
            goto L12
        Lb2:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draft.security.base.XBizMessageProcessor.LIZJ(X.0zOz, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
