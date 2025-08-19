package com.bytedance.ies.motion;

import android.content.Context;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.motion.MotionMobHelper$mobSensorMonitor$1", f = "MotionMobHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class MotionMobHelper$mobSensorMonitor$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List $allSensor;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ long $currentTime;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MotionMobHelper$mobSensorMonitor$1(Context context, List list, long j, Continuation continuation) {
        super(2, continuation);
        this.$context = context;
        this.$allSensor = list;
        this.$currentTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        return new MotionMobHelper$mobSensorMonitor$1(this.$context, this.$allSensor, this.$currentTime, completion);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0058  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r9.label
            if (r0 != 0) goto Lfd
            kotlin.ResultKt.throwOnFailure(r10)
            android.content.Context r1 = r9.$context
            java.lang.String r0 = "motionkit_kv"
            r7 = 0
            android.content.SharedPreferences r5 = com.ss.android.ugc.aweme.keva.KevaSpAopHook.getSharedPreferences(r1, r0, r7)
            if (r5 == 0) goto Lfa
            r0 = 0
            java.lang.String r3 = "mob_sensor_time"
            long r0 = r5.getLong(r3, r0)
            boolean r0 = android.text.format.DateUtils.isToday(r0)
            if (r0 != 0) goto Lf7
            r8 = 1
            X.C0IJ3.LIZ = r8
            java.util.List r1 = r9.$allSensor
            r4 = 10
            if (r1 == 0) goto L58
            java.util.ArrayList r2 = new java.util.ArrayList
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r4)
            r2.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L39:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L51
            java.lang.Object r0 = r1.next()
            android.hardware.Sensor r0 = (android.hardware.Sensor) r0
            int r0 = r0.getType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.add(r0)
            goto L39
        L51:
            java.util.Set r6 = kotlin.collections.CollectionsKt.toSet(r2)
            if (r6 == 0) goto L58
            goto L5c
        L58:
            java.util.Set r6 = kotlin.collections.SetsKt__SetsKt.emptySet()
        L5c:
            r0 = 6
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)
            java.lang.String r0 = "accelerometer"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r2[r7] = r0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            java.lang.String r0 = "linear_acceleration"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r2[r8] = r0
            r0 = 9
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "gravity"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r7 = 2
            r2[r7] = r0
            r4 = 3
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            java.lang.String r0 = "orientation"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r2[r4] = r0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r7)
            java.lang.String r0 = "magnetic_field"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 4
            r2[r0] = r1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "gyroscope"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 5
            r2[r0] = r1
            java.util.Map r0 = kotlin.collections.MapsKt.mutableMapOf(r2)
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r2 = r0.iterator()
        Lbf:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Ldf
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getValue()
            java.lang.Object r0 = r0.getKey()
            boolean r0 = r6.contains(r0)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r4.put(r1, r0)
            goto Lbf
        Ldf:
            X.1HQu r0 = X.C2361851HQu.LIZLLL
            r0.getClass()
            X.1HQq r1 = X.C2361851HQu.LIZIZ
            java.lang.String r0 = "motion_sensor_monitor_v2"
            r1.LIZIZ(r0, r4)
            android.content.SharedPreferences$Editor r2 = r5.edit()
            long r0 = r9.$currentTime
            r2.putLong(r3, r0)
            r2.apply()
        Lf7:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lfa:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lfd:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.motion.MotionMobHelper$mobSensorMonitor$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
