package com.bytedance.android.xr.fusion;

import X.AbstractC1814050xCK;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.xr.business.ab.XrCallLayoutOpt;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

@DebugMetadata(c = "com.bytedance.android.xr.fusion.AvCallPanelContainer$updateOutputDeviceIcon$1", f = "AvCallPanelContainer.kt", i = {0}, l = {2196}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class AvCallPanelContainer$updateOutputDeviceIcon$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ViewGroup $rootView;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AvCallPanelContainer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AvCallPanelContainer$updateOutputDeviceIcon$1(AvCallPanelContainer avCallPanelContainer, ViewGroup viewGroup, Continuation<? super AvCallPanelContainer$updateOutputDeviceIcon$1> continuation) {
        super(2, continuation);
        this.this$0 = avCallPanelContainer;
        this.$rootView = viewGroup;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AvCallPanelContainer$updateOutputDeviceIcon$1 avCallPanelContainer$updateOutputDeviceIcon$1 = new AvCallPanelContainer$updateOutputDeviceIcon$1(this.this$0, this.$rootView, continuation);
        avCallPanelContainer$updateOutputDeviceIcon$1.L$0 = obj;
        return avCallPanelContainer$updateOutputDeviceIcon$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.android.xr.fusion.AvCallPanelContainer$updateOutputDeviceIcon$1$1", f = "AvCallPanelContainer.kt", i = {}, l = {2198}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.xr.fusion.AvCallPanelContainer$updateOutputDeviceIcon$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ StateFlow<AbstractC1814050xCK> $currentDevices;
        public int label;
        public final /* synthetic */ AvCallPanelContainer this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(StateFlow<? extends AbstractC1814050xCK> stateFlow, AvCallPanelContainer avCallPanelContainer, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$currentDevices = stateFlow;
            this.this$0 = avCallPanelContainer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$currentDevices, this.this$0, continuation);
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
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                StateFlow<AbstractC1814050xCK> stateFlow = this.$currentDevices;
                final AvCallPanelContainer avCallPanelContainer = this.this$0;
                FlowCollector<? super AbstractC1814050xCK> flowCollector = new FlowCollector() { // from class: X.0xBB
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        int i2;
                        KeyEvent.Callback callback;
                        AbstractC1814050xCK abstractC1814050xCK = (AbstractC1814050xCK) obj2;
                        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("current output device change: ");
                        sb.append(abstractC1814050xCK);
                        C837080Wlr c837080Wlr = null;
                        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallPanelContainer", StringBuilderCache.release(sb), 1);
                        if (XrCallLayoutOpt.LIZ()) {
                            C782530Ug4 c782530Ug4 = avCallPanelContainer.LJJIIJ;
                            if (c782530Ug4 != null) {
                                callback = (View) ((LinkedHashMap) c782530Ug4.LIZLLL).get(10);
                            } else {
                                callback = null;
                            }
                            if (callback instanceof C837080Wlr) {
                                c837080Wlr = (C837080Wlr) callback;
                            }
                        } else {
                            Object obj3 = ((LinkedHashMap) avCallPanelContainer.LJJIFFI).get(Boxing.boxInt(10));
                            if (obj3 instanceof C837080Wlr) {
                                c837080Wlr = (C837080Wlr) obj3;
                            }
                        }
                        if (abstractC1814050xCK instanceof C1814100xCP) {
                            i2 = R.drawable.__res_0x7f087523;
                        } else if (abstractC1814050xCK instanceof C1814070xCM) {
                            i2 = R.drawable.__res_0x7f08752a;
                        } else if (abstractC1814050xCK instanceof C1814060xCL) {
                            i2 = R.drawable.__res_0x7f087530;
                        } else if (abstractC1814050xCK instanceof C1814080xCN) {
                            i2 = R.drawable.__res_0x7f087531;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (c837080Wlr != null) {
                            c837080Wlr.setIcon(i2);
                            c837080Wlr.setText(abstractC1814050xCK.LIZ);
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (stateFlow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    @DebugMetadata(c = "com.bytedance.android.xr.fusion.AvCallPanelContainer$updateOutputDeviceIcon$1$2", f = "AvCallPanelContainer.kt", i = {}, l = {2220}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.xr.fusion.AvCallPanelContainer$updateOutputDeviceIcon$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ StateFlow<AbstractC1814050xCK> $currentDevices;
        public final /* synthetic */ ViewGroup $rootView;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(StateFlow<? extends AbstractC1814050xCK> stateFlow, ViewGroup viewGroup, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$currentDevices = stateFlow;
            this.$rootView = viewGroup;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$currentDevices, this.$rootView, continuation);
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
                Flow flowDebounce = FlowKt.debounce(FlowKt.distinctUntilChanged(FlowKt.drop(this.$currentDevices, 1)), 500L);
                final ViewGroup viewGroup = this.$rootView;
                FlowCollector flowCollector = new FlowCollector() { // from class: X.05ed
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        String str;
                        if (obj2 instanceof C1814100xCP) {
                            str = "声音已切换至蓝牙";
                        } else if (obj2 instanceof C1814070xCM) {
                            str = "声音已切换至听筒";
                        } else if (obj2 instanceof C1814060xCL) {
                            str = "声音已切换至扬声器";
                        } else if (obj2 instanceof C1814080xCN) {
                            str = "声音已切换至有线耳机";
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                        Context context = viewGroup.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        DuxToastV2.makeShowSystemToast$default(duxToastV2, context, str, null, null, 0, false, null, false, 252, null);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flowDebounce.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            Flow flowTransformLatest = FlowKt.transformLatest(FlowKt.callbackFlow(new AvCallPanelContainer$updateOutputDeviceIcon$1$currentDevices$1(null)), new AvCallPanelContainer$updateOutputDeviceIcon$1$invokeSuspend$$inlined$flatMapLatest$1(null));
            this.L$0 = coroutineScope;
            this.label = 1;
            obj = FlowKt.stateIn(flowTransformLatest, coroutineScope, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        StateFlow stateFlow = (StateFlow) obj;
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass1(stateFlow, this.this$0, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass2(stateFlow, this.$rootView, null), 3, null);
        return Unit.INSTANCE;
    }
}
