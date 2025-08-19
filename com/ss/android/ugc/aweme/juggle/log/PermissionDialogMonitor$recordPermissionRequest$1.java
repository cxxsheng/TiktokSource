package com.ss.android.ugc.aweme.juggle.log;

import X.C997103oM;
import android.app.Activity;
import androidx.core.content.ContextCompat;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.ab.JuggleInterruptionAb;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.juggle.log.PermissionDialogMonitor$recordPermissionRequest$1", f = "PermissionDialogMonitor.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_2}, m = "invokeSuspend", n = {"map"}, s = {"L$0"})
/* loaded from: classes14.dex */
public final class PermissionDialogMonitor$recordPermissionRequest$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String[] $permissions;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PermissionDialogMonitor$recordPermissionRequest$1(String[] strArr, Continuation<? super PermissionDialogMonitor$recordPermissionRequest$1> continuation) {
        super(2, continuation);
        this.$permissions = strArr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PermissionDialogMonitor$recordPermissionRequest$1(this.$permissions, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.Map] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LinkedHashMap linkedHashMap;
        Object objLIZ = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ?? r4 = (Map) this.L$0;
                ResultKt.throwOnFailure(objLIZ);
                linkedHashMap = r4;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objLIZ);
            if (!JuggleInterruptionAb.LIZ()) {
                return Unit.INSTANCE;
            }
            if (this.$permissions.length == 0) {
                return Unit.INSTANCE;
            }
            Activity topActivity = ActivityStack.getTopActivity();
            if (topActivity == null) {
                return Unit.INSTANCE;
            }
            PermissionDialogMonitor permissionDialogMonitor = PermissionDialogMonitor.a;
            if (ContextCompat.checkSelfPermission(topActivity, this.$permissions[0]) == 0) {
                return Unit.INSTANCE;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strValueOf = String.valueOf(jCurrentTimeMillis - C997103oM.LIZ.LJIIL);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("modal_time", String.valueOf(jCurrentTimeMillis));
            linkedHashMap2.put("modal_start_interval", strValueOf);
            linkedHashMap2.put("permission", ArraysKt___ArraysKt.joinToString$default(this.$permissions, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
            OperateMonitor operateMonitor = OperateMonitor.LIZ;
            this.L$0 = linkedHashMap2;
            this.label = 1;
            objLIZ = operateMonitor.LIZ(jCurrentTimeMillis, this);
            linkedHashMap = linkedHashMap2;
            if (objLIZ == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Map map = (Map) objLIZ;
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        linkedHashMap.put("interruption_type", "4");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_consume_interruption", linkedHashMap, "com.ss.android.ugc.aweme.juggle.log.PermissionDialogMonitor", "com.ss.android.ugc.aweme.juggle.log.PermissionDialogMonitor$recordPermissionRequest$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
        return Unit.INSTANCE;
    }
}
