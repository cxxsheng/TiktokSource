package com.ss.android.ugc.aweme.usercenter.internal.sync;

import X.C376460Eif;
import X.C378670EmE;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.usercenter.internal.model.SyncRequestType;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.internal.model.api.SyncPlanResponse;
import com.ss.android.ugc.aweme.usercenter.internal.net.UserCenterNetRepo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.usercenter.internal.sync.UCDataSyncTask$sync$1", f = "UCDataSyncTask.kt", i = {}, l = {40, MotionEventCompat.AXIS_GENERIC_14}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class UCDataSyncTask$sync$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ UCDataSyncTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UCDataSyncTask$sync$1(UCDataSyncTask uCDataSyncTask, Continuation<? super UCDataSyncTask$sync$1> continuation) {
        super(2, continuation);
        this.this$0 = uCDataSyncTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UCDataSyncTask$sync$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        boolean z;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.use.in.sy.UCDataSyncTask$sync$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            UCTable.Companion.getClass();
            List listLIZ = C376460Eif.LIZ();
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) listLIZ).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((UCTable) next).getConfig().LIZJ == SyncRequestType.Single) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    arrayList.add(next);
                }
            }
            if (!arrayList.isEmpty()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    UCTable uCTable = (UCTable) it2.next();
                    linkedHashMap.put(uCTable.getIdlTableName(), C378670EmE.LJ(uCTable));
                }
                UserCenterNetRepo userCenterNetRepo = UserCenterNetRepo.LIZ;
                this.label = 1;
                obj = UserCenterNetRepo.LIZJ(linkedHashMap, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                throw new IllegalStateException("all table disable");
            }
        }
        objCreateFailure = (SyncPlanResponse) obj;
        Result.m1866constructorimpl(objCreateFailure);
        UCDataSyncTask uCDataSyncTask = this.this$0;
        this.label = 2;
        if (uCDataSyncTask.LIZ(objCreateFailure, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
