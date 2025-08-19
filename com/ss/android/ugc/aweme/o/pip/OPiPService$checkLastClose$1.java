package com.ss.android.ugc.aweme.o.pip;

import X.C1669080tQV;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.o.pip.utils.OPiPKevaUtil;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;

@DebugMetadata(c = "com.ss.android.ugc.aweme.o.pip.OPiPService$checkLastClose$1", f = "OPiPService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class OPiPService$checkLastClose$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public OPiPService$checkLastClose$1(Continuation<? super OPiPService$checkLastClose$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OPiPService$checkLastClose$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Map mapEmptyMap;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (OPiPKevaUtil.LIZ().contains("win_close")) {
                OPiPKevaUtil.LIZ().erase("win_close");
                String string = OPiPKevaUtil.LIZ().getString("win_close_extra", null);
                if (string == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                } else {
                    try {
                        Object objFromJson = GsonUtil.fromJson(string, new TypeToken<Map<String, ? extends String>>() { // from class: X.01oG
                        }.getType());
                        Intrinsics.checkNotNull(objFromJson);
                        mapEmptyMap = (Map) objFromJson;
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.pip.ut.opi1", "glasex", "org/json/JSONException", ProfileManager.VERSION);
                        mapEmptyMap = MapsKt__MapsKt.emptyMap();
                    }
                }
                C1669080tQV.LIZJ("switch_to_background", "kill", mapEmptyMap);
                C1669080tQV.LIZLLL(Boxing.boxLong(OPiPKevaUtil.LIZ().getLong("showing_duration", 0L)), "switch_to_background");
                OPiPKevaUtil.LIZ().storeLong("showing_duration", 0L);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
