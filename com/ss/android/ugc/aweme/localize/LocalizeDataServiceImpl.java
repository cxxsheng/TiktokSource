package com.ss.android.ugc.aweme.localize;

import X.C377170Ejo;
import X.C377280Ejz;
import X.C377380Ek9;
import X.C377690Eke;
import X.C377700Ekf;
import X.C377790Eko;
import X.C377860Ekv;
import X.C378090ElI;
import X.InterfaceC377530EkO;
import X.InterfaceC377850Eku;
import X.InterfaceC377920El1;
import X.InterfaceC378160ElP;
import X.InterfaceC378580Em5;
import com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager;
import com.ss.android.ugc.aweme.localize.dependecy.OutAbilityKt;
import com.ss.android.ugc.aweme.localize.service.storage.LocalizeRunnable;
import com.ss.android.ugc.aweme.localize.service.storage.read.TableReader;
import com.ss.android.ugc.aweme.localize.service.storage.read.query.NetDataQueryTask;
import com.ss.android.ugc.aweme.localize.spi.ILocalizeDataService;
import com.ss.android.ugc.aweme.localize.storage.model.LocalizeException;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes54.dex */
public final class LocalizeDataServiceImpl implements ILocalizeDataService {
    public static volatile LocalizeDataServiceImpl LIZIZ;
    public C377690Eke LIZ;

    public static LocalizeDataServiceImpl LJ() {
        if (LIZIZ == null) {
            synchronized (LocalizeDataServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new LocalizeDataServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.localize.spi.ILocalizeDataService
    public final InterfaceC377850Eku eventService() {
        return new InterfaceC377850Eku() { // from class: X.0Ekl
            @Override // X.InterfaceC377850Eku
            public final Flow<C377170Ejo> LIZ(C377980El7 config) {
                Intrinsics.checkNotNullParameter(config, "config");
                MutableSharedFlow<C377170Ejo> mutableSharedFlow = DataChangeManager.LIZ;
                if (config.LIZ) {
                    final MutableSharedFlow<C377170Ejo> mutableSharedFlow2 = DataChangeManager.LIZ;
                    return new Flow<C377170Ejo>() { // from class: com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeBatchSync$$inlined$filter$1
                        @Override // kotlinx.coroutines.flow.Flow
                        public final Object collect(FlowCollector<? super C377170Ejo> flowCollector, Continuation continuation) {
                            Object objCollect = mutableSharedFlow2.collect(new AnonymousClass2(flowCollector), continuation);
                            if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                return objCollect;
                            }
                            return Unit.INSTANCE;
                        }

                        /* renamed from: com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeBatchSync$$inlined$filter$1$2, reason: invalid class name */
                        public static final class AnonymousClass2<T> implements FlowCollector {
                            public final /* synthetic */ FlowCollector a;

                            @DebugMetadata(c = "com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeBatchSync$$inlined$filter$1$2", f = "DataChangeManager.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                            /* renamed from: com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeBatchSync$$inlined$filter$1$2$1, reason: invalid class name */
                            public static final class AnonymousClass1 extends ContinuationImpl {
                                public Object L$0;
                                public Object L$1;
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

                            /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                                /*
                                    r6 = this;
                                    boolean r0 = r8 instanceof com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeBatchSync$$inlined$filter$1.AnonymousClass2.AnonymousClass1
                                    if (r0 == 0) goto L46
                                    r5 = r8
                                    com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeBatchSync$$inlined$filter$1$2$1 r5 = (com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeBatchSync$$inlined$filter$1.AnonymousClass2.AnonymousClass1) r5
                                    int r2 = r5.label
                                    r1 = -2147483648(0xffffffff80000000, float:-0.0)
                                    r0 = r2 & r1
                                    if (r0 == 0) goto L46
                                    int r2 = r2 - r1
                                    r5.label = r2
                                L12:
                                    java.lang.Object r1 = r5.result
                                    java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                    int r0 = r5.label
                                    r3 = 1
                                    if (r0 == 0) goto L25
                                    if (r0 != r3) goto L4c
                                    kotlin.ResultKt.throwOnFailure(r1)
                                L22:
                                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                    return r0
                                L25:
                                    kotlin.ResultKt.throwOnFailure(r1)
                                    kotlinx.coroutines.flow.FlowCollector r2 = r6.a
                                    r0 = r7
                                    X.0Ejo r0 = (X.C377170Ejo) r0
                                    java.lang.String r1 = r0.LIZ
                                    X.0Ejm r0 = com.ss.android.ugc.aweme.localize.dependecy.OutAbilityKt.LIZ()
                                    java.lang.String r0 = r0.LIZ()
                                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                                    if (r0 == 0) goto L22
                                    r5.label = r3
                                    java.lang.Object r0 = r2.emit(r7, r5)
                                    if (r0 != r4) goto L22
                                    return r4
                                L46:
                                    com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeBatchSync$$inlined$filter$1$2$1 r5 = new com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeBatchSync$$inlined$filter$1$2$1
                                    r5.<init>(r8)
                                    goto L12
                                L4c:
                                    java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                    r1.<init>(r0)
                                    throw r1
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeBatchSync$$inlined$filter$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                            }
                        }
                    };
                }
                return DataChangeManager.LIZ;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.localize.spi.ILocalizeDataService
    public final <V extends InterfaceC377530EkO> InterfaceC378580Em5<V> LIZ(Class<V> tableEntity) {
        Intrinsics.checkNotNullParameter(tableEntity, "tableEntity");
        return new C377700Ekf(tableEntity);
    }

    @Override // com.ss.android.ugc.aweme.localize.spi.ILocalizeDataService
    public final <V extends InterfaceC377530EkO> InterfaceC378160ElP<V> LIZIZ(Class<V> tableEntity) {
        InterfaceC378160ElP<V> interfaceC378160ElP;
        Intrinsics.checkNotNullParameter(tableEntity, "tableEntity");
        LinkedHashMap linkedHashMap = (LinkedHashMap) C377790Eko.LIZ;
        Object tableReader = linkedHashMap.get(tableEntity);
        if (tableReader == null) {
            tableReader = new TableReader(tableEntity);
            linkedHashMap.put(tableEntity, tableReader);
        }
        if (!(tableReader instanceof InterfaceC378160ElP) || (interfaceC378160ElP = (InterfaceC378160ElP) tableReader) == null) {
            return (InterfaceC378160ElP<V>) new InterfaceC378160ElP<V>() { // from class: X.0Ekg
                @Override // X.InterfaceC378160ElP
                public final Flow LIZIZ() {
                    return SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
                }

                @Override // X.InterfaceC378160ElP
                public final Flow<C378450Els<V>> LIZJ(C378150ElO config) {
                    Intrinsics.checkNotNullParameter(config, "config");
                    return SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
                }

                @Override // X.InterfaceC378160ElP
                public final C378090ElI<Integer> LJII(C377860Ekv readParam) {
                    Intrinsics.checkNotNullParameter(readParam, "readParam");
                    return C377370Ek8.LIZ(new LocalizeException("empty impl", -1));
                }

                @Override // X.InterfaceC378160ElP
                public final LocalizeRunnable LIZLLL(C377860Ekv readParam, String str) {
                    Intrinsics.checkNotNullParameter(readParam, "readParam");
                    return new LocalizeRunnable(AFLambdaS304S0000000_8.get$arr$(283));
                }

                @Override // X.InterfaceC378160ElP
                public final LocalizeRunnable LJ(InterfaceC376690Ej2 interfaceC376690Ej2, C377860Ekv readParam) {
                    Intrinsics.checkNotNullParameter(readParam, "readParam");
                    return new LocalizeRunnable(AFLambdaS304S0000000_8.get$arr$(284));
                }

                @Override // X.InterfaceC378160ElP
                public final C378090ElI LJFF(C377860Ekv readParam, String str) {
                    Intrinsics.checkNotNullParameter(readParam, "readParam");
                    return C377370Ek8.LIZ(new LocalizeException("empty impl", -1));
                }

                @Override // X.InterfaceC378160ElP
                public final InterfaceC377610EkW<C378090ElI<List<V>>> LJI(AbstractC377830Eks condition, C377860Ekv readParam) {
                    Intrinsics.checkNotNullParameter(condition, "condition");
                    Intrinsics.checkNotNullParameter(readParam, "readParam");
                    return new C377730Eki(C377370Ek8.LIZ(new LocalizeException("empty impl", -1)));
                }

                @Override // X.InterfaceC378160ElP
                public final InterfaceC378420Elp<C378090ElI<List<C377780Ekn>>> LIZ(List<String> columns, AbstractC377830Eks condition, C377860Ekv readParam) {
                    Intrinsics.checkNotNullParameter(columns, "columns");
                    Intrinsics.checkNotNullParameter(condition, "condition");
                    Intrinsics.checkNotNullParameter(readParam, "readParam");
                    return new C377730Eki(C377370Ek8.LIZ(new LocalizeException("empty impl", -1)));
                }
            };
        }
        return interfaceC378160ElP;
    }

    @Override // com.ss.android.ugc.aweme.localize.spi.ILocalizeDataService
    public final InterfaceC377920El1 LIZJ(String ownerUid) {
        Intrinsics.checkNotNullParameter(ownerUid, "ownerUid");
        C377690Eke c377690Eke = this.LIZ;
        if (c377690Eke != null && Intrinsics.areEqual(c377690Eke.LIZ, ownerUid)) {
            return c377690Eke;
        }
        C377690Eke c377690Eke2 = new C377690Eke(OutAbilityKt.LIZ().LIZ());
        this.LIZ = c377690Eke2;
        return c377690Eke2;
    }

    @Override // com.ss.android.ugc.aweme.localize.spi.ILocalizeDataService
    public final <V> Object LIZLLL(C377280Ejz<V> c377280Ejz, C377860Ekv c377860Ekv, Continuation<? super C378090ElI<C377380Ek9<V>>> continuation) {
        return NetDataQueryTask.LIZ(c377280Ejz, c377860Ekv, continuation);
    }
}
