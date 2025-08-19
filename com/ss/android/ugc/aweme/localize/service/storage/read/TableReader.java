package com.ss.android.ugc.aweme.localize.service.storage.read;

import X.AbstractC377830Eks;
import X.C376900EjN;
import X.C376910EjO;
import X.C377170Ejo;
import X.C377370Ek8;
import X.C377440EkF;
import X.C377780Ekn;
import X.C377860Ekv;
import X.C377930El2;
import X.C377970El6;
import X.C378090ElI;
import X.C378150ElO;
import X.C378450Els;
import X.InterfaceC376690Ej2;
import X.InterfaceC377510EkM;
import X.InterfaceC377530EkO;
import X.InterfaceC377610EkW;
import X.InterfaceC378160ElP;
import X.InterfaceC378420Elp;
import com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager;
import com.ss.android.ugc.aweme.localize.core.storage.memory.MemoryCacheState;
import com.ss.android.ugc.aweme.localize.service.storage.LocalizeRunnable;
import com.ss.android.ugc.aweme.localize.storage.model.LocalizeException;
import com.ss.android.ugc.aweme.localize.storage.model.ReadStrategy;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.ALambdaS129S0400000_8;
import kotlin.jvm.internal.ALambdaS137S1200000_8;
import kotlin.jvm.internal.ALambdaS282S0300000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes54.dex */
public final class TableReader<V extends InterfaceC377530EkO> implements InterfaceC378160ElP<V> {
    public final Class<V> LIZ;

    @Override // X.InterfaceC378160ElP
    public final Flow LIZIZ() {
        MutableSharedFlow<C377170Ejo> mutableSharedFlow = DataChangeManager.LIZ;
        final String table = C376910EjO.LIZ(this.LIZ);
        new Object() { // from class: X.0EkV
        };
        Intrinsics.checkNotNullParameter(table, "table");
        final MutableSharedFlow<C377930El2> mutableSharedFlow2 = DataChangeManager.LIZIZ;
        final Flow<C377930El2> flow = new Flow<C377930El2>() { // from class: com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeDataChange$$inlined$filter$1
            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(FlowCollector<? super C377930El2> flowCollector, Continuation continuation) {
                Object objCollect = mutableSharedFlow2.collect(new AnonymousClass2(flowCollector, table), continuation);
                if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objCollect;
                }
                return Unit.INSTANCE;
            }

            /* renamed from: com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeDataChange$$inlined$filter$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;
                public final /* synthetic */ String b;

                @DebugMetadata(c = "com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeDataChange$$inlined$filter$1$2", f = "DataChangeManager.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeDataChange$$inlined$filter$1$2$1, reason: invalid class name */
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

                public AnonymousClass2(FlowCollector flowCollector, String str) {
                    this.a = flowCollector;
                    this.b = str;
                }

                /* JADX WARN: Removed duplicated region for block: B:20:0x0050  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
                    /*
                        r7 = this;
                        boolean r0 = r9 instanceof com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeDataChange$$inlined$filter$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L50
                        r6 = r9
                        com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeDataChange$$inlined$filter$1$2$1 r6 = (com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeDataChange$$inlined$filter$1.AnonymousClass2.AnonymousClass1) r6
                        int r2 = r6.label
                        r1 = -2147483648(0xffffffff80000000, float:-0.0)
                        r0 = r2 & r1
                        if (r0 == 0) goto L50
                        int r2 = r2 - r1
                        r6.label = r2
                    L12:
                        java.lang.Object r1 = r6.result
                        java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r0 = r6.label
                        r4 = 1
                        if (r0 == 0) goto L25
                        if (r0 != r4) goto L56
                        kotlin.ResultKt.throwOnFailure(r1)
                    L22:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L25:
                        kotlin.ResultKt.throwOnFailure(r1)
                        kotlinx.coroutines.flow.FlowCollector r3 = r7.a
                        r2 = r8
                        X.0El2 r2 = (X.C377930El2) r2
                        java.lang.String r1 = r2.LIZ
                        X.0Ejm r0 = com.ss.android.ugc.aweme.localize.dependecy.OutAbilityKt.LIZ()
                        java.lang.String r0 = r0.LIZ()
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto L22
                        java.lang.String r1 = r2.LIZIZ
                        java.lang.String r0 = r7.b
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto L22
                        r6.label = r4
                        java.lang.Object r0 = r3.emit(r8, r6)
                        if (r0 != r5) goto L22
                        return r5
                    L50:
                        com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeDataChange$$inlined$filter$1$2$1 r6 = new com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeDataChange$$inlined$filter$1$2$1
                        r6.<init>(r9)
                        goto L12
                    L56:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeDataChange$$inlined$filter$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
        };
        return new Flow<C377970El6>() { // from class: com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeDataChange$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(FlowCollector<? super C377970El6> flowCollector, Continuation continuation) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector), continuation);
                if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objCollect;
                }
                return Unit.INSTANCE;
            }

            /* renamed from: com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeDataChange$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;

                @DebugMetadata(c = "com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeDataChange$$inlined$map$1$2", f = "DataChangeManager.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeDataChange$$inlined$map$1$2$1, reason: invalid class name */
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

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                    /*
                        r6 = this;
                        boolean r0 = r8 instanceof com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeDataChange$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L3c
                        r5 = r8
                        com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeDataChange$$inlined$map$1$2$1 r5 = (com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeDataChange$$inlined$map$1.AnonymousClass2.AnonymousClass1) r5
                        int r2 = r5.label
                        r1 = -2147483648(0xffffffff80000000, float:-0.0)
                        r0 = r2 & r1
                        if (r0 == 0) goto L3c
                        int r2 = r2 - r1
                        r5.label = r2
                    L12:
                        java.lang.Object r1 = r5.result
                        java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r0 = r5.label
                        r3 = 1
                        if (r0 == 0) goto L25
                        if (r0 != r3) goto L42
                        kotlin.ResultKt.throwOnFailure(r1)
                    L22:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L25:
                        kotlin.ResultKt.throwOnFailure(r1)
                        kotlinx.coroutines.flow.FlowCollector r2 = r6.a
                        X.0El2 r7 = (X.C377930El2) r7
                        X.0El6 r1 = new X.0El6
                        java.lang.String r0 = r7.LIZ
                        r1.<init>(r0)
                        r5.label = r3
                        java.lang.Object r0 = r2.emit(r1, r5)
                        if (r0 != r4) goto L22
                        return r4
                    L3c:
                        com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeDataChange$$inlined$map$1$2$1 r5 = new com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeDataChange$$inlined$map$1$2$1
                        r5.<init>(r8)
                        goto L12
                    L42:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeDataChange$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
        };
    }

    public TableReader(Class<V> entityClass) {
        Intrinsics.checkNotNullParameter(entityClass, "entityClass");
        this.LIZ = entityClass;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeTableChangeDetail$$inlined$filter$1] */
    @Override // X.InterfaceC378160ElP
    public final Flow<C378450Els<V>> LIZJ(C378150ElO config) {
        Intrinsics.checkNotNullParameter(config, "config");
        MutableSharedFlow<C377170Ejo> mutableSharedFlow = DataChangeManager.LIZ;
        String table = C376910EjO.LIZ(this.LIZ);
        Intrinsics.checkNotNullParameter(table, "table");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) DataChangeManager.LIZJ;
        Object objMutableSharedFlow$default = concurrentHashMap.get(table);
        if (objMutableSharedFlow$default == null) {
            objMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
            concurrentHashMap.put(table, objMutableSharedFlow$default);
        }
        final MutableSharedFlow mutableSharedFlow2 = (MutableSharedFlow) objMutableSharedFlow$default;
        if (config.LIZ) {
            mutableSharedFlow2 = new Flow<C378450Els<?>>() { // from class: com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeTableChangeDetail$$inlined$filter$1
                @Override // kotlinx.coroutines.flow.Flow
                public final Object collect(FlowCollector<? super C378450Els<?>> flowCollector, Continuation continuation) {
                    Object objCollect = mutableSharedFlow2.collect(new AnonymousClass2(flowCollector), continuation);
                    if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return objCollect;
                    }
                    return Unit.INSTANCE;
                }

                /* renamed from: com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeTableChangeDetail$$inlined$filter$1$2, reason: invalid class name */
                public static final class AnonymousClass2<T> implements FlowCollector {
                    public final /* synthetic */ FlowCollector a;

                    @DebugMetadata(c = "com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeTableChangeDetail$$inlined$filter$1$2", f = "DataChangeManager.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                    /* renamed from: com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeTableChangeDetail$$inlined$filter$1$2$1, reason: invalid class name */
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
                            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeTableChangeDetail$$inlined$filter$1.AnonymousClass2.AnonymousClass1
                            if (r0 == 0) goto L46
                            r5 = r8
                            com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeTableChangeDetail$$inlined$filter$1$2$1 r5 = (com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeTableChangeDetail$$inlined$filter$1.AnonymousClass2.AnonymousClass1) r5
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
                            X.0Els r0 = (X.C378450Els) r0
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
                            com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeTableChangeDetail$$inlined$filter$1$2$1 r5 = new com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeTableChangeDetail$$inlined$filter$1$2$1
                            r5.<init>(r8)
                            goto L12
                        L4c:
                            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                            r1.<init>(r0)
                            throw r1
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager$observeTableChangeDetail$$inlined$filter$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }
            };
        }
        return (Flow<C378450Els<V>>) new Flow<C378450Els<V>>() { // from class: com.ss.android.ugc.aweme.localize.service.storage.read.TableReader$observeDataChangeDetail$$inlined$mapNotNull$1
            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(FlowCollector flowCollector, Continuation continuation) {
                Object objCollect = mutableSharedFlow2.collect(new AnonymousClass2(flowCollector), continuation);
                if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objCollect;
                }
                return Unit.INSTANCE;
            }

            /* renamed from: com.ss.android.ugc.aweme.localize.service.storage.read.TableReader$observeDataChangeDetail$$inlined$mapNotNull$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;

                @DebugMetadata(c = "com.ss.android.ugc.aweme.localize.service.storage.read.TableReader$observeDataChangeDetail$$inlined$mapNotNull$1$2", f = "TableReader.kt", i = {}, l = {221}, m = "emit", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.localize.service.storage.read.TableReader$observeDataChangeDetail$$inlined$mapNotNull$1$2$1, reason: invalid class name */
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

                /* JADX WARN: Removed duplicated region for block: B:19:0x0039  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.ss.android.ugc.aweme.localize.service.storage.read.TableReader$observeDataChangeDetail$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L39
                        r4 = r7
                        com.ss.android.ugc.aweme.localize.service.storage.read.TableReader$observeDataChangeDetail$$inlined$mapNotNull$1$2$1 r4 = (com.ss.android.ugc.aweme.localize.service.storage.read.TableReader$observeDataChangeDetail$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1) r4
                        int r2 = r4.label
                        r1 = -2147483648(0xffffffff80000000, float:-0.0)
                        r0 = r2 & r1
                        if (r0 == 0) goto L39
                        int r2 = r2 - r1
                        r4.label = r2
                    L12:
                        java.lang.Object r1 = r4.result
                        java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r0 = r4.label
                        r2 = 1
                        if (r0 == 0) goto L25
                        if (r0 != r2) goto L3f
                        kotlin.ResultKt.throwOnFailure(r1)
                    L22:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L25:
                        kotlin.ResultKt.throwOnFailure(r1)
                        kotlinx.coroutines.flow.FlowCollector r1 = r5.a
                        boolean r0 = r6 instanceof X.C378450Els
                        if (r0 == 0) goto L22
                        if (r6 == 0) goto L22
                        r4.label = r2
                        java.lang.Object r0 = r1.emit(r6, r4)
                        if (r0 != r3) goto L22
                        return r3
                    L39:
                        com.ss.android.ugc.aweme.localize.service.storage.read.TableReader$observeDataChangeDetail$$inlined$mapNotNull$1$2$1 r4 = new com.ss.android.ugc.aweme.localize.service.storage.read.TableReader$observeDataChangeDetail$$inlined$mapNotNull$1$2$1
                        r4.<init>(r7)
                        goto L12
                    L3f:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.localize.service.storage.read.TableReader$observeDataChangeDetail$$inlined$mapNotNull$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
        };
    }

    @Override // X.InterfaceC378160ElP
    public final C378090ElI<Integer> LJII(C377860Ekv readParam) {
        Intrinsics.checkNotNullParameter(readParam, "readParam");
        InterfaceC377510EkM interfaceC377510EkMLIZIZ = C376900EjN.LIZ(this.LIZ).LIZIZ();
        C378090ElI<Integer> c378090ElILJIIIIZZ = LJIIIIZZ(interfaceC377510EkMLIZIZ, readParam.LIZIZ);
        if (c378090ElILJIIIIZZ != null) {
            return c378090ElILJIIIIZZ;
        }
        return C377370Ek8.LIZIZ(Integer.valueOf(interfaceC377510EkMLIZIZ.count()));
    }

    @Override // X.InterfaceC378160ElP
    public final LocalizeRunnable LIZLLL(C377860Ekv readParam, String str) {
        Intrinsics.checkNotNullParameter(readParam, "readParam");
        return new LocalizeRunnable(new ALambdaS137S1200000_8((TableReader) this, (TableReader<InterfaceC377530EkO>) str, (String) readParam, (C377860Ekv) 6));
    }

    @Override // X.InterfaceC378160ElP
    public final LocalizeRunnable LJ(InterfaceC376690Ej2 interfaceC376690Ej2, C377860Ekv readParam) {
        Intrinsics.checkNotNullParameter(readParam, "readParam");
        return new LocalizeRunnable(new ALambdaS282S0300000_8(readParam, (C377860Ekv) this, (TableReader<InterfaceC377530EkO>) interfaceC376690Ej2, (InterfaceC376690Ej2) 44));
    }

    @Override // X.InterfaceC378160ElP
    public final InterfaceC377610EkW<C378090ElI<List<V>>> LJI(AbstractC377830Eks condition, C377860Ekv readParam) {
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(readParam, "readParam");
        return new LocalizePrimaryTableReadRunnable(new C377440EkF(this.LIZ, condition, readParam));
    }

    public static C378090ElI LJIIIIZZ(InterfaceC377510EkM interfaceC377510EkM, ReadStrategy readStrategy) {
        Integer numLIZJ = interfaceC377510EkM.LIZJ();
        if (numLIZJ != null) {
            return C377370Ek8.LIZ(new LocalizeException("memory error", numLIZJ.intValue()));
        }
        if (readStrategy != ReadStrategy.IgnoreSyncState && interfaceC377510EkM.getState() != MemoryCacheState.Ready) {
            return C377370Ek8.LIZ(new LocalizeException("memory not loaded", 4));
        }
        return null;
    }

    @Override // X.InterfaceC378160ElP
    public final C378090ElI LJFF(C377860Ekv readParam, String str) {
        Intrinsics.checkNotNullParameter(readParam, "readParam");
        InterfaceC377510EkM interfaceC377510EkMLIZIZ = C376900EjN.LIZ(this.LIZ).LIZIZ();
        C378090ElI c378090ElILJIIIIZZ = LJIIIIZZ(interfaceC377510EkMLIZIZ, readParam.LIZIZ);
        if (c378090ElILJIIIIZZ != null) {
            return c378090ElILJIIIIZZ;
        }
        return C377370Ek8.LIZIZ(interfaceC377510EkMLIZIZ.query(str));
    }

    @Override // X.InterfaceC378160ElP
    public final InterfaceC378420Elp<C378090ElI<List<C377780Ekn>>> LIZ(List<String> columns, AbstractC377830Eks condition, C377860Ekv readParam) {
        Intrinsics.checkNotNullParameter(columns, "columns");
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(readParam, "readParam");
        return new LocalizeRunnable(new ALambdaS129S0400000_8((TableReader) this, (List) columns, (List<String>) condition, (AbstractC377830Eks) readParam, (C377860Ekv) 5));
    }
}
