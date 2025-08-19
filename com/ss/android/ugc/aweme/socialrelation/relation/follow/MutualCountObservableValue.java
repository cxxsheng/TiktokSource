package com.ss.android.ugc.aweme.socialrelation.relation.follow;

import X.C378090ElI;
import X.C382650Ese;
import X.C382660Esf;
import X.C382740Esn;
import X.InterfaceC19305910Yc;
import X.InterfaceC382620Esb;
import X.InterfaceC382750Eso;
import Y.AConsumerS96S0100000_8;
import Y.AFunctionS442S0100000_8;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.localize.biz.follow.LocalizeFollowEntity;
import com.ss.android.ugc.aweme.usercenter.model.ApiTable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes54.dex */
public final class MutualCountObservableValue implements InterfaceC382620Esb<Integer> {
    public final String LIZ;

    public MutualCountObservableValue(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ = key;
    }

    @Override // X.InterfaceC382620Esb
    public final Object LIZIZ(Continuation<? super Integer> continuation) {
        if (SettingsManager.getInstance().getBooleanValue("mutual_count_read_user_enable", false)) {
            int friendCount = AccountProxyService.userService().getCurUser().getFriendCount();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get key:");
            sb.append(this.LIZ);
            sb.append(", from: remote -> ");
            sb.append(friendCount);
            C382740Esn.LIZIZ("mutual_count", StringBuilderCache.release(sb));
            return Boxing.boxInt(friendCount);
        }
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new MutualCountObservableValue$value$2(this, null), continuation);
    }

    @Override // X.InterfaceC382620Esb
    public final InterfaceC19305910Yc LIZ(LifecycleOwner lifecycleOwner, Function1<? super Integer, Unit> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (SettingsManager.getInstance().getBooleanValue("mutual_count_read_user_enable", false)) {
            return new InterfaceC19305910Yc() { // from class: X.0Esg
                @Override // X.InterfaceC19305910Yc
                public final void cancel() {
                }
            };
        }
        return C382650Ese.LIZ(new InterfaceC382750Eso<C382660Esf, Integer>() { // from class: X.0Esj
            @Override // X.InterfaceC382750Eso
            public final String getDataTag() {
                return "mutual_follow_count";
            }

            @Override // X.InterfaceC382750Eso
            public final Disposable LIZ(C382760Esp c382760Esp, final C382730Esm observer2) {
                C382660Esf config = (C382660Esf) c382760Esp;
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(observer2, "observer");
                if (C378730EmK.LIZ()) {
                    final Flow flowLIZIZ = C378170ElQ.LIZ(Reflection.getOrCreateKotlinClass(LocalizeFollowEntity.class)).LIZIZ();
                    Disposable disposableSubscribe = C382950Et8.LIZIZ(new Flow<C378090ElI<Integer>>() { // from class: com.ss.android.ugc.aweme.socialrelation.relation.follow.MutualCountObservable$observeNewArch$$inlined$map$1
                        @Override // kotlinx.coroutines.flow.Flow
                        public final Object collect(FlowCollector<? super C378090ElI<Integer>> flowCollector, Continuation continuation) {
                            Object objCollect = flowLIZIZ.collect(new AnonymousClass2(flowCollector), continuation);
                            if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                return objCollect;
                            }
                            return Unit.INSTANCE;
                        }

                        /* renamed from: com.ss.android.ugc.aweme.socialrelation.relation.follow.MutualCountObservable$observeNewArch$$inlined$map$1$2, reason: invalid class name */
                        public static final class AnonymousClass2<T> implements FlowCollector {
                            public final /* synthetic */ FlowCollector a;

                            @DebugMetadata(c = "com.ss.android.ugc.aweme.socialrelation.relation.follow.MutualCountObservable$observeNewArch$$inlined$map$1$2", f = "MutualFollowCountObservableValue.kt", i = {}, l = {220, 219}, m = "emit", n = {}, s = {})
                            /* renamed from: com.ss.android.ugc.aweme.socialrelation.relation.follow.MutualCountObservable$observeNewArch$$inlined$map$1$2$1, reason: invalid class name */
                            public static final class AnonymousClass1 extends ContinuationImpl {
                                public Object L$0;
                                public int label;
                                public /* synthetic */ Object result;

                                public AnonymousClass1(Continuation continuation) {
                                    super(continuation);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    this.result = obj;
                                    this.label |= Integer.MIN_VALUE;
                                    return AnonymousClass2.this.emit(null, this);
                                }
                            }

                            public AnonymousClass2(FlowCollector flowCollector) {
                                this.a = flowCollector;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:21:0x0054  */
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
                                /*
                                    r8 = this;
                                    boolean r0 = r10 instanceof com.ss.android.ugc.aweme.socialrelation.relation.follow.MutualCountObservable$observeNewArch$$inlined$map$1.AnonymousClass2.AnonymousClass1
                                    if (r0 == 0) goto L54
                                    r7 = r10
                                    com.ss.android.ugc.aweme.socialrelation.relation.follow.MutualCountObservable$observeNewArch$$inlined$map$1$2$1 r7 = (com.ss.android.ugc.aweme.socialrelation.relation.follow.MutualCountObservable$observeNewArch$$inlined$map$1.AnonymousClass2.AnonymousClass1) r7
                                    int r2 = r7.label
                                    r1 = -2147483648(0xffffffff80000000, float:-0.0)
                                    r0 = r2 & r1
                                    if (r0 == 0) goto L54
                                    int r2 = r2 - r1
                                    r7.label = r2
                                L12:
                                    java.lang.Object r0 = r7.result
                                    java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                    int r1 = r7.label
                                    r5 = 0
                                    r4 = 2
                                    r3 = 1
                                    if (r1 == 0) goto L29
                                    if (r1 == r3) goto L42
                                    if (r1 != r4) goto L5a
                                    kotlin.ResultKt.throwOnFailure(r0)
                                L26:
                                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                    return r0
                                L29:
                                    kotlin.ResultKt.throwOnFailure(r0)
                                    kotlinx.coroutines.flow.FlowCollector r2 = r8.a
                                    kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
                                    com.ss.android.ugc.aweme.socialrelation.relation.follow.MutualCountObservable$observeNewArch$1$1 r0 = new com.ss.android.ugc.aweme.socialrelation.relation.follow.MutualCountObservable$observeNewArch$1$1
                                    r0.<init>(r5)
                                    r7.L$0 = r2
                                    r7.label = r3
                                    java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r7)
                                    if (r0 != r6) goto L49
                                    return r6
                                L42:
                                    java.lang.Object r2 = r7.L$0
                                    kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
                                    kotlin.ResultKt.throwOnFailure(r0)
                                L49:
                                    r7.L$0 = r5
                                    r7.label = r4
                                    java.lang.Object r0 = r2.emit(r0, r7)
                                    if (r0 != r6) goto L26
                                    return r6
                                L54:
                                    com.ss.android.ugc.aweme.socialrelation.relation.follow.MutualCountObservable$observeNewArch$$inlined$map$1$2$1 r7 = new com.ss.android.ugc.aweme.socialrelation.relation.follow.MutualCountObservable$observeNewArch$$inlined$map$1$2$1
                                    r7.<init>(r10)
                                    goto L12
                                L5a:
                                    java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                    r1.<init>(r0)
                                    throw r1
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.socialrelation.relation.follow.MutualCountObservable$observeNewArch$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                            }
                        }
                    }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS96S0100000_8(new ALambdaS481S0200000_8(config, (C382660Esf) observer2, (Function1<? super Integer, Unit>) 104), 36), new AConsumerS96S0100000_8(AFLambdaS360S0000000_8.get$arr$(304), 36));
                    Intrinsics.checkNotNull(disposableSubscribe);
                    C03WC.LIZIZ(disposableSubscribe, config.LIZIZ);
                    Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "also(...)");
                    return disposableSubscribe;
                }
                Disposable disposableSubscribe2 = C381700Er7.LIZIZ.LJIL(ApiTable.Follow).flatMap(new AFunctionS442S0100000_8(new ALambdaS892S0100000_8(config, 374), 12)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS96S0100000_8(new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.socialrelation.relation.follow.MutualCountObservable$observe$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                        Integer num2 = num;
                        Function1<Integer, Unit> function1 = observer2;
                        Intrinsics.checkNotNull(num2);
                        function1.invoke(num2);
                        return Unit.INSTANCE;
                    }
                }, 36), new AConsumerS96S0100000_8(AFLambdaS360S0000000_8.get$arr$(303), 36));
                Intrinsics.checkNotNull(disposableSubscribe2);
                C03WC.LIZIZ(disposableSubscribe2, config.LIZIZ);
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "also(...)");
                return disposableSubscribe2;
            }
        }, false).LIZ(new C382660Esf(lifecycleOwner, this.LIZ), observer);
    }
}
