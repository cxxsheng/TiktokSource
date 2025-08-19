package com.bytedance.ies.ugc.aweme.classroom.mob.monitor;

import com.bytedance.ies.ezlist.paging.EzPagingEvent;
import com.bytedance.ies.ezlist.paging.EzPagingLoadType;
import com.bytedance.ies.ugc.aweme.classroom.mob.monitor.ClassroomListViewModelMonitorHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import org.json.JSONException;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.mob.monitor.ClassroomListViewModelMonitorHelper$monitor$1", f = "ClassroomListViewModelMonitorHelper.kt", i = {}, l = {64}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ClassroomListViewModelMonitorHelper$monitor$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ ClassroomListViewModelMonitorHelper<Event> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassroomListViewModelMonitorHelper$monitor$1(ClassroomListViewModelMonitorHelper<Event> classroomListViewModelMonitorHelper, Continuation<? super ClassroomListViewModelMonitorHelper$monitor$1> continuation) {
        super(2, continuation);
        this.this$0 = classroomListViewModelMonitorHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ClassroomListViewModelMonitorHelper$monitor$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            final SharedFlow<S> sharedFlow = this.this$0.LIZ.a.LIZJ;
            Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(new Flow<EzPagingEvent<? extends Object>>() { // from class: com.bytedance.ies.ugc.aweme.classroom.mob.monitor.ClassroomListViewModelMonitorHelper$monitor$1$invokeSuspend$$inlined$mapNotNull$1
                @Override // kotlinx.coroutines.flow.Flow
                public final Object collect(FlowCollector<? super EzPagingEvent<? extends Object>> flowCollector, Continuation continuation) {
                    Object objCollect = sharedFlow.collect(new AnonymousClass2(flowCollector), continuation);
                    if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return objCollect;
                    }
                    return Unit.INSTANCE;
                }

                /* renamed from: com.bytedance.ies.ugc.aweme.classroom.mob.monitor.ClassroomListViewModelMonitorHelper$monitor$1$invokeSuspend$$inlined$mapNotNull$1$2, reason: invalid class name */
                public static final class AnonymousClass2<T> implements FlowCollector {
                    public final /* synthetic */ FlowCollector a;

                    @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.mob.monitor.ClassroomListViewModelMonitorHelper$monitor$1$invokeSuspend$$inlined$mapNotNull$1$2", f = "ClassroomListViewModelMonitorHelper.kt", i = {}, l = {221}, m = "emit", n = {}, s = {})
                    /* renamed from: com.bytedance.ies.ugc.aweme.classroom.mob.monitor.ClassroomListViewModelMonitorHelper$monitor$1$invokeSuspend$$inlined$mapNotNull$1$2$1, reason: invalid class name */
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

                    /* JADX WARN: Removed duplicated region for block: B:18:0x0039  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                        /*
                            r5 = this;
                            boolean r0 = r7 instanceof com.bytedance.ies.ugc.aweme.classroom.mob.monitor.ClassroomListViewModelMonitorHelper$monitor$1$invokeSuspend$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1
                            if (r0 == 0) goto L39
                            r4 = r7
                            com.bytedance.ies.ugc.aweme.classroom.mob.monitor.ClassroomListViewModelMonitorHelper$monitor$1$invokeSuspend$$inlined$mapNotNull$1$2$1 r4 = (com.bytedance.ies.ugc.aweme.classroom.mob.monitor.ClassroomListViewModelMonitorHelper$monitor$1$invokeSuspend$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1) r4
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
                            X.0EfI r6 = (X.C374370EfI) r6
                            com.bytedance.ies.ezlist.paging.EzPagingEvent<T> r0 = r6.b
                            if (r0 == 0) goto L22
                            r4.label = r2
                            java.lang.Object r0 = r1.emit(r0, r4)
                            if (r0 != r3) goto L22
                            return r3
                        L39:
                            com.bytedance.ies.ugc.aweme.classroom.mob.monitor.ClassroomListViewModelMonitorHelper$monitor$1$invokeSuspend$$inlined$mapNotNull$1$2$1 r4 = new com.bytedance.ies.ugc.aweme.classroom.mob.monitor.ClassroomListViewModelMonitorHelper$monitor$1$invokeSuspend$$inlined$mapNotNull$1$2$1
                            r4.<init>(r7)
                            goto L12
                        L3f:
                            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                            r1.<init>(r0)
                            throw r1
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.mob.monitor.ClassroomListViewModelMonitorHelper$monitor$1$invokeSuspend$$inlined$mapNotNull$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }
            });
            final ClassroomListViewModelMonitorHelper<Event> classroomListViewModelMonitorHelper = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0X34
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) throws JSONException {
                    EzPagingLoadType ezPagingLoadType;
                    EzPagingEvent ezPagingEvent = (EzPagingEvent) obj2;
                    if (ezPagingEvent instanceof C383970Eum) {
                        C383970Eum c383970Eum = (C383970Eum) ezPagingEvent;
                        C0X35 c0x35LIZ = classroomListViewModelMonitorHelper.LIZ(c383970Eum.LIZIZ, true);
                        if (c0x35LIZ.LJIIJJI == c383970Eum.LIZIZ) {
                            c0x35LIZ.LJIIJ = true;
                        }
                        c0x35LIZ.LIZLLL();
                    }
                    if (ezPagingEvent instanceof EzPagingEvent.Success) {
                        if (ezPagingEvent instanceof EzPagingEvent.Success.Refresh) {
                            if (((EzPagingEvent.Success.Refresh) ezPagingEvent).LIZJ.isEmpty()) {
                                ezPagingLoadType = EzPagingLoadType.REFRESH;
                            }
                        } else if (ezPagingEvent instanceof C0XEX) {
                            ezPagingLoadType = EzPagingLoadType.LOAD_MORE;
                        } else {
                            ezPagingLoadType = EzPagingLoadType.LOAD_LATEST;
                        }
                        if (ezPagingLoadType != null) {
                            ClassroomListViewModelMonitorHelper<Event> classroomListViewModelMonitorHelper2 = classroomListViewModelMonitorHelper;
                            classroomListViewModelMonitorHelper2.LIZ(ezPagingLoadType, false).LIZIZ();
                            classroomListViewModelMonitorHelper2.LIZLLL.remove(ezPagingLoadType);
                        }
                    }
                    if (ezPagingEvent instanceof C383960Eul) {
                        C383960Eul c383960Eul = (C383960Eul) ezPagingEvent;
                        classroomListViewModelMonitorHelper.LIZ(c383960Eul.LIZJ, false).LIZJ(c383960Eul.LIZIZ);
                        ClassroomListViewModelMonitorHelper<Event> classroomListViewModelMonitorHelper3 = classroomListViewModelMonitorHelper;
                        classroomListViewModelMonitorHelper3.LIZLLL.remove(c383960Eul.LIZJ);
                        classroomListViewModelMonitorHelper.LIZ(c383960Eul.LIZJ, true).LJIIJJI = c383960Eul.LIZJ;
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flowDistinctUntilChanged.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
