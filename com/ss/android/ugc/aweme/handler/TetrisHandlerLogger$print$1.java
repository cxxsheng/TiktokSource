package com.ss.android.ugc.aweme.handler;

import X.C1020290cY4;
import Y.AComparatorS76S0000000_23;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.ConcurrentModificationException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.handler.TetrisHandlerLogger$print$1", f = "TetrisHandlerLogger.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class TetrisHandlerLogger$print$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $eventName;
    public final /* synthetic */ Map<String, C1020290cY4> $originData;
    public int label;
    public final /* synthetic */ TetrisHandlerLogger this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TetrisHandlerLogger$print$1(String str, TetrisHandlerLogger tetrisHandlerLogger, Map<String, C1020290cY4> map, Continuation<? super TetrisHandlerLogger$print$1> continuation) {
        super(2, continuation);
        this.$eventName = str;
        this.this$0 = tetrisHandlerLogger;
        this.$originData = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TetrisHandlerLogger$print$1(this.$eventName, this.this$0, this.$originData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("placeHolder", 1);
                StringBuffer stringBuffer = new StringBuffer("[" + this.$eventName + "]Handler cost for " + this.this$0.LIZ + '\n');
                List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(this.$originData.entrySet(), new AComparatorS76S0000000_23(1));
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10)), 16));
                for (Object obj2 : listSortedWith) {
                    linkedHashMap.put(((Map.Entry) obj2).getKey(), ((Map.Entry) obj2).getValue());
                }
                TetrisHandlerLogger tetrisHandlerLogger = this.this$0;
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    try {
                        String str = (String) entry.getKey();
                        tetrisHandlerLogger.getClass();
                        String strLIZIZ = TetrisHandlerLogger.LIZIZ(str);
                        C1020290cY4 c1020290cY4 = (C1020290cY4) entry.getValue();
                        long j = (c1020290cY4.LIZIZ - c1020290cY4.LIZ) - c1020290cY4.LIZJ;
                        stringBuffer.append(strLIZIZ + " -> " + j + '\n');
                        jSONObject2.put(strLIZIZ, j);
                    } catch (IllegalArgumentException e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ha.TetrisHandlerLogger$print$1", "invokeSuspend", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                        CrashlyticsWrapper.logException(e);
                        return Unit.INSTANCE;
                    } catch (ConcurrentModificationException e2) {
                        e = e2;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ha.TetrisHandlerLogger$print$1", "invokeSuspend", "java/util/ConcurrentModificationException", ProfileManager.VERSION);
                        CrashlyticsWrapper.logException(e);
                        return Unit.INSTANCE;
                    }
                }
                jSONObject.put("metric", jSONObject2);
                MonitorUtils.monitorDuration(this.$eventName, jSONObject3, jSONObject);
            } catch (IllegalArgumentException e3) {
                e = e3;
            } catch (ConcurrentModificationException e4) {
                e = e4;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
