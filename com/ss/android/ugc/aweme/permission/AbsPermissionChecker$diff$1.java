package com.ss.android.ugc.aweme.permission;

import X.C00E1;
import X.C1972707hK;
import X.C20690415r1;
import X.C20722715wE;
import X.C821320W3r;
import X.C821330W3s;
import X.C882420Ycn;
import X.InterfaceC1349550l78;
import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.PrivacyMonitor;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.permission.AbsPermissionChecker$diff$1", f = "AbsPermissionChecker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes38.dex */
public final class AbsPermissionChecker$diff$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: Incorrect field signature: TT; */
    public final /* synthetic */ C20690415r1 $checkParams;
    public int label;
    public final /* synthetic */ AbsPermissionChecker<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Incorrect types in method signature: (Lcom/ss/android/ugc/aweme/permission/AbsPermissionChecker<TT;>;TT;Lkotlin/coroutines/Continuation<-Lcom/ss/android/ugc/aweme/permission/AbsPermissionChecker$diff$1;>;)V */
    public AbsPermissionChecker$diff$1(AbsPermissionChecker absPermissionChecker, C20690415r1 c20690415r1, Continuation continuation) {
        super(2, continuation);
        this.this$0 = absPermissionChecker;
        this.$checkParams = c20690415r1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AbsPermissionChecker$diff$1(this.this$0, this.$checkParams, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object next;
        Object next2;
        String aid;
        String canonicalName;
        String requestId;
        String aid2;
        String requestId2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            List list = (List) this.this$0.LIZIZ.getValue();
            C20690415r1 c20690415r1 = this.$checkParams;
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((C20722715wE) next).LIZJ.invoke(c20690415r1).booleanValue()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            List list2 = (List) this.this$0.LIZ.getValue();
            C20690415r1 c20690415r12 = this.$checkParams;
            Iterator it2 = list2.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (((C20722715wE) next2).LIZJ.invoke(c20690415r12).booleanValue()) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            C20722715wE c20722715wE = (C20722715wE) next2;
            if (c20722715wE == null) {
                if (next != null) {
                    String monitorType = this.this$0.LJIIJJI().getMonitorType();
                    C20690415r1 c20690415r13 = this.$checkParams;
                    AbsPermissionChecker<T> absPermissionChecker = this.this$0;
                    C821320W3r c821320W3r = new C821320W3r("afd_consumer_permission_diff", 1, monitorType);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("aid: ");
                    Aweme aweme = c20690415r13.LIZ;
                    if (aweme != null) {
                        aid2 = aweme.getAid();
                    } else {
                        aid2 = null;
                    }
                    sb.append(aid2);
                    sb.append(' ');
                    c821320W3r.LJFF = StringBuilderCache.release(sb);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put(MiPushCommandMessage.KEY_REASON, absPermissionChecker.LJIIJJI().getPermissionSnapshot(c20690415r13.LIZ));
                    C882420Ycn c882420Ycn = C1972707hK.LIZ;
                    Aweme aweme2 = c20690415r13.LIZ;
                    if (aweme2 != null) {
                        requestId2 = aweme2.getRequestId();
                    } else {
                        requestId2 = null;
                    }
                    linkedHashMap.put("logid", c882420Ycn.LIZIZ(requestId2));
                    linkedHashMap.put("empty", String.valueOf(!absPermissionChecker.LJII(c20690415r13)));
                    c821320W3r.LJI = linkedHashMap;
                    PrivacyMonitor.LIZ(new C821330W3s(c821320W3r));
                    InterfaceC1349550l78 interfaceC1349550l78 = this.this$0;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("server与端上校验有diff server: ");
                    sb2.append(this.this$0.LJIIJJI().getPermissionSnapshot(this.$checkParams.LIZ));
                    String strRelease = StringBuilderCache.release(sb2);
                    interfaceC1349550l78.getClass();
                    if (C00E1.LIZ) {
                        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new AbsPermissionChecker$showToast$1(strRelease, null), 2, null);
                    }
                }
            } else if (next == null) {
                String monitorType2 = this.this$0.LJIIJJI().getMonitorType();
                C20690415r1 c20690415r14 = this.$checkParams;
                AbsPermissionChecker<T> absPermissionChecker2 = this.this$0;
                C821320W3r c821320W3r2 = new C821320W3r("afd_consumer_permission_diff", 2, monitorType2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("aid: ");
                Aweme aweme3 = c20690415r14.LIZ;
                if (aweme3 != null) {
                    aid = aweme3.getAid();
                } else {
                    aid = null;
                }
                sb3.append(aid);
                sb3.append(" activity ");
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity != null) {
                    canonicalName = currentActivity.getClass().getCanonicalName();
                } else {
                    canonicalName = null;
                }
                sb3.append(canonicalName);
                c821320W3r2.LJFF = StringBuilderCache.release(sb3);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("conflict_reason", c20722715wE.LIZ);
                C882420Ycn c882420Ycn2 = C1972707hK.LIZ;
                Aweme aweme4 = c20690415r14.LIZ;
                if (aweme4 != null) {
                    requestId = aweme4.getRequestId();
                } else {
                    requestId = null;
                }
                linkedHashMap2.put("logid", c882420Ycn2.LIZIZ(requestId));
                linkedHashMap2.put("empty", String.valueOf(!absPermissionChecker2.LJII(c20690415r14)));
                c821320W3r2.LJI = linkedHashMap2;
                PrivacyMonitor.LIZ(new C821330W3s(c821320W3r2));
                InterfaceC1349550l78 interfaceC1349550l782 = this.this$0;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("server与端上校验有diff local: ");
                sb4.append(c20722715wE.LIZ);
                String strRelease2 = StringBuilderCache.release(sb4);
                interfaceC1349550l782.getClass();
                if (C00E1.LIZ) {
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new AbsPermissionChecker$showToast$1(strRelease2, null), 2, null);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
