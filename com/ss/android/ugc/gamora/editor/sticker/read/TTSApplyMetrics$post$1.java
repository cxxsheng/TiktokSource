package com.ss.android.ugc.gamora.editor.sticker.read;

import X.C1234610i7k;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class TTSApplyMetrics$post$1 extends Lambda implements Function1<JSONObject, Unit> {
    public final /* synthetic */ C1234610i7k this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TTSApplyMetrics$post$1(C1234610i7k c1234610i7k) {
        super(1);
        this.this$0 = c1234610i7k;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
        JSONObject creativeMobEvent = jSONObject;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        try {
            JSONObject jSONObject2 = this.this$0.LIZ;
            JSONArray jSONArrayNames = jSONObject2.names();
            if (jSONArrayNames != null) {
                int length = jSONArrayNames.length();
                for (int i = 0; i < length; i++) {
                    Object obj = jSONArrayNames.get(i);
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                    String str = (String) obj;
                    Object obj2 = jSONObject2.get(str);
                    Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                    creativeMobEvent.put(str, obj2);
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.st.rea4.TTSApplyMetrics$post$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }
}
