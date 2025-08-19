package com.ss.android.ugc.aweme.juggle.log;

import X.C997103oM;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.ab.JuggleInterruptionAb;
import com.ss.android.ugc.aweme.juggle.ab.JuggleInterruptionConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes14.dex */
public final class ModalEventMonitor implements CoroutineScope {
    public static final ModalEventMonitor a = new ModalEventMonitor();
    public static final CoroutineDispatcher b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault();

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return b;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor$record$1", f = "ModalEventMonitor.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_12}, m = "invokeSuspend", n = {"map"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor$record$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $name;
        public final /* synthetic */ RuntimeException $stacks;
        public final /* synthetic */ long $time;
        public final /* synthetic */ int $type;
        public Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(RuntimeException runtimeException, int i, long j, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$stacks = runtimeException;
            this.$type = i;
            this.$time = j;
            this.$name = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$stacks, this.$type, this.$time, this.$name, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r7v3, types: [java.util.Map] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LinkedHashMap linkedHashMap;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ?? r7 = (Map) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    linkedHashMap = r7;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                RuntimeException runtimeException = this.$stacks;
                if (runtimeException != null) {
                    Ensure.ensureNotReachHereWithLogType("ModalEvent", runtimeException, String.valueOf(this.$type));
                }
                linkedHashMap2.put("modal_type", String.valueOf(this.$type));
                linkedHashMap2.put("modal_time", String.valueOf(this.$time));
                linkedHashMap2.put("modal_start_interval", String.valueOf(this.$time - C997103oM.LIZ.LJIIL));
                linkedHashMap2.put("modal_call_name", this.$name);
                linkedHashMap2.put("interruption_type", ProfileManager.VERSION);
                OperateMonitor operateMonitor = OperateMonitor.LIZ;
                long j = this.$time;
                this.L$0 = linkedHashMap2;
                this.label = 1;
                obj = operateMonitor.LIZ(j, this);
                linkedHashMap = linkedHashMap2;
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            Map map = (Map) obj;
            if (map != null) {
                linkedHashMap.putAll(map);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_consume_interruption", linkedHashMap, "com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor", "com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor$record$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
            return Unit.INSTANCE;
        }
    }

    @JvmStatic
    public static final void record(int i, String name) {
        RuntimeException runtimeException;
        Intrinsics.checkNotNullParameter(name, "name");
        if (!JuggleInterruptionAb.LIZ()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (((JuggleInterruptionConfig) JuggleInterruptionAb.LIZIZ.getValue()).getModalPrintStack()) {
            runtimeException = new RuntimeException("ModalEvent");
        } else {
            runtimeException = null;
        }
        BuildersKt__Builders_commonKt.launch$default(a, null, null, new AnonymousClass1(runtimeException, i, jCurrentTimeMillis, name, null), 3, null);
    }
}
