package com.bytedance.android.livesdk.livecommerce.room.controller.business;

import X.C0CSF;
import X.C0D2L;
import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.core.apt.IECAPTService;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.livesdk.livecommerce.event.ECEventUtilsV2;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@DebugMetadata(c = "com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController$reportAdParams$1", f = "EntryController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class EntryController$reportAdParams$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Map<String, String> $reportParams;
    public final /* synthetic */ ECRoomState $roomState;
    public int label;
    public final /* synthetic */ EntryController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EntryController$reportAdParams$1(EntryController entryController, Map<String, String> map, ECRoomState eCRoomState, Continuation<? super EntryController$reportAdParams$1> continuation) {
        super(2, continuation);
        this.this$0 = entryController;
        this.$reportParams = map;
        this.$roomState = eCRoomState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EntryController$reportAdParams$1(this.this$0, this.$reportParams, this.$roomState, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        JSONObject jSONObjectLJFF;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            EntryController entryController = this.this$0;
            Map<String, String> map = this.$reportParams;
            ECRoomState eCRoomState = this.$roomState;
            try {
                objCreateFailure = null;
                if (entryController.LJIL()) {
                    LiveRoomParams liveRoomParamsLJJJIL = entryController.LJJIIJ().LJJII().LJJJIL();
                    if (liveRoomParamsLJJJIL != null) {
                        jSONObjectLJFF = liveRoomParamsLJJJIL.getEntranceInfo();
                    } else {
                        jSONObjectLJFF = null;
                    }
                } else {
                    ECEventUtilsV2.LIZ.getClass();
                    jSONObjectLJFF = ECEventUtilsV2.LJFF("", null, null);
                }
                IECAPTService iECAPTService = (IECAPTService) ECSdk.INSTANCE.getService(IECAPTService.class);
                if (iECAPTService != null) {
                    final C0D2L c0d2l = new C0D2L(map.get("log_extra"), null, jSONObjectLJFF, map.get("creative_id"), eCRoomState.getRoomId(), 482);
                    iECAPTService.record(new C0CSF(c0d2l) { // from class: X.0CSG
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super("_parse", c0d2l);
                            Intrinsics.checkNotNullParameter(c0d2l, "param");
                        }
                    });
                    objCreateFailure = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.liv.r.con2.bu.EntryController$reportAdParams$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
