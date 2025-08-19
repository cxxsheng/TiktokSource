package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.InterfaceC1728110uxi;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.ExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes6.dex */
public final class MediaMessageStateServiceLogical extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ReadOnlyProperty c;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MediaMessageStateServiceLogical.class, "listLogicApi", "getListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        BuildersKt__Builders_commonKt.launch$default(ExtensionsKt.LIZJ(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new AnonymousClass1(null), 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaMessageStateServiceLogical(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.MediaMessageStateServiceLogical$onCreate$1", f = "MediaMessageStateServiceLogical.kt", i = {}, l = {48}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.MediaMessageStateServiceLogical$onCreate$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MediaMessageStateServiceLogical.this.new AnonymousClass1(continuation);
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
                MediaMessageStateServiceLogical mediaMessageStateServiceLogical = MediaMessageStateServiceLogical.this;
                final Flow flowDebounce = FlowKt.debounce(ExtensionsKt.LIZ(((ListLogicApi) mediaMessageStateServiceLogical.c.getValue(mediaMessageStateServiceLogical, MediaMessageStateServiceLogical.d[0])).getListUpdateLiveEvent()), 2000L);
                Flow<List<? extends Message>> flow = new Flow<List<? extends Message>>() { // from class: com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.MediaMessageStateServiceLogical$onCreate$1$invokeSuspend$$inlined$map$1
                    @Override // kotlinx.coroutines.flow.Flow
                    public final Object collect(FlowCollector<? super List<? extends Message>> flowCollector, Continuation continuation) {
                        Object objCollect = flowDebounce.collect(new AnonymousClass2(flowCollector), continuation);
                        if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objCollect;
                        }
                        return Unit.INSTANCE;
                    }

                    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.MediaMessageStateServiceLogical$onCreate$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                    /* loaded from: classes29.dex */
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector a;

                        @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.MediaMessageStateServiceLogical$onCreate$1$invokeSuspend$$inlined$map$1$2", f = "MediaMessageStateServiceLogical.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                        /* renamed from: com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.MediaMessageStateServiceLogical$onCreate$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                        /* loaded from: classes6.dex */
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

                        /* JADX WARN: Removed duplicated region for block: B:41:0x00b9  */
                        /* JADX WARN: Removed duplicated region for block: B:51:0x00ac A[SYNTHETIC] */
                        /* JADX WARN: Removed duplicated region for block: B:60:0x0037 A[SYNTHETIC] */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(java.lang.Object r12, kotlin.coroutines.Continuation r13) {
                            /*
                                r11 = this;
                                boolean r0 = r13 instanceof com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.MediaMessageStateServiceLogical$onCreate$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1
                                if (r0 == 0) goto Lb9
                                r5 = r13
                                com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.MediaMessageStateServiceLogical$onCreate$1$invokeSuspend$$inlined$map$1$2$1 r5 = (com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.MediaMessageStateServiceLogical$onCreate$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1) r5
                                int r2 = r5.label
                                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                                r0 = r2 & r1
                                if (r0 == 0) goto Lb9
                                int r2 = r2 - r1
                                r5.label = r2
                            L12:
                                java.lang.Object r1 = r5.result
                                java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                int r0 = r5.label
                                r6 = 1
                                if (r0 == 0) goto L25
                                if (r0 != r6) goto Lc0
                                kotlin.ResultKt.throwOnFailure(r1)
                            L22:
                                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                return r0
                            L25:
                                kotlin.ResultKt.throwOnFailure(r1)
                                kotlinx.coroutines.flow.FlowCollector r3 = r11.a
                                X.0ueH r12 = (X.C1716060ueH) r12
                                java.util.List<com.bytedance.im.core.model.Message> r0 = r12.LIZ
                                java.util.ArrayList r7 = new java.util.ArrayList
                                r7.<init>()
                                java.util.Iterator r10 = r0.iterator()
                            L37:
                                boolean r0 = r10.hasNext()
                                if (r0 == 0) goto Lb0
                                java.lang.Object r2 = r10.next()
                                r9 = r2
                                com.bytedance.im.core.model.Message r9 = (com.bytedance.im.core.model.Message) r9
                                int r0 = r9.getMsgStatus()
                                if (r0 == 0) goto L4d
                                if (r0 == r6) goto L4d
                                goto L37
                            L4d:
                                int r1 = r9.getMsgType()
                                r0 = 27
                                if (r1 == r0) goto L73
                                r0 = 30
                                if (r1 != r0) goto L37
                                com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.VideoMsgSender r1 = com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.VideoMsgSender.LJFF
                                r1.getClass()
                                X.0vO4 r0 = X.C1744450vO4.LJFF
                                boolean r0 = r0.LJIIIIZZ(r9)
                                if (r0 != 0) goto L37
                                java.util.HashMap<java.lang.String, X.0vOm> r1 = r1.LIZJ
                                java.lang.String r0 = X.C1744820vOf.LJIJJ(r9)
                                boolean r0 = r1.containsKey(r0)
                                if (r0 == 0) goto L94
                                goto L37
                            L73:
                                X.0vNw r8 = X.C1744370vNw.LJII()
                                r8.getClass()
                                boolean r0 = X.C1729600v07.LJJJIL(r9)
                                if (r0 == 0) goto L94
                                X.0vO4 r0 = X.C1744450vO4.LJFF
                                boolean r0 = r0.LJIIIIZZ(r9)
                                if (r0 != 0) goto L37
                                java.lang.String r1 = X.C1744820vOf.LJIJJ(r9)
                                java.util.HashMap<java.lang.String, X.0vOm> r0 = r8.LIZJ
                                boolean r0 = r0.containsKey(r1)
                                if (r0 != 0) goto L37
                            L94:
                                java.util.Map r1 = r9.getLocalExt()
                                java.lang.String r0 = "l:send_process_id"
                                java.lang.Object r1 = r1.get(r0)
                                int r0 = android.os.Process.myPid()
                                java.lang.String r0 = java.lang.String.valueOf(r0)
                                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                                if (r0 != 0) goto L37
                                r7.add(r2)
                                goto L37
                            Lb0:
                                r5.label = r6
                                java.lang.Object r0 = r3.emit(r7, r5)
                                if (r0 != r4) goto L22
                                return r4
                            Lb9:
                                com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.MediaMessageStateServiceLogical$onCreate$1$invokeSuspend$$inlined$map$1$2$1 r5 = new com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.MediaMessageStateServiceLogical$onCreate$1$invokeSuspend$$inlined$map$1$2$1
                                r5.<init>(r13)
                                goto L12
                            Lc0:
                                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                r1.<init>(r0)
                                throw r1
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.MediaMessageStateServiceLogical$onCreate$1$invokeSuspend$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }
                };
                FlowCollector<? super List<? extends Message>> flowCollector = new FlowCollector() { // from class: X.0Kf1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        for (Message message : (List) obj2) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("message: ");
                            sb.append(message.getUuid());
                            sb.append(' ');
                            sb.append(message.getMsgType());
                            sb.append(" has no send task, set it to failed status");
                            IMLog.e("MediaMessageStateService", StringBuilderCache.release(sb));
                            message.setMsgStatus(3);
                            UpdateMessageParam.LJIIIIZZ.getClass();
                            C1736770vBg.LJJIFFI(message, UpdateMessageParam.LJIIIZ);
                            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                            c1849320y7D.LJIL(message.getMsgType(), "real_message_type");
                            C1866710yZG.LJFF("media_message_status_error", c1849320y7D.builder());
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }
}
