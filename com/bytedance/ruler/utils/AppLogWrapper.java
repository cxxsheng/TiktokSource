package com.bytedance.ruler.utils;

import X.C0HJB;
import X.C494701pW;
import X.C720902ku;
import X.C721202kx;
import X.C722602lB;
import X.InterfaceC721702l2;
import X.InterfaceC721802l3;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class AppLogWrapper {
    public InterfaceC721702l2 LIZ;
    public boolean LIZIZ;

    public final void LIZ(String str, final Function1<? super C720902ku, Unit> function1) {
        long asLong;
        C722602lB c722602lB;
        JsonObject jsonObject;
        JsonElement jsonElement;
        long j = 100000;
        try {
            c722602lB = C721202kx.LIZIZ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.rul3.RulerSDK", "getSampleRate", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (c722602lB != null && (jsonObject = c722602lB.LJIILIIL) != null && (jsonElement = jsonObject.get(str)) != null) {
            asLong = jsonElement.getAsLong();
        } else {
            asLong = 100000;
        }
        final boolean z = false;
        if (asLong != 0) {
            if (asLong != 1) {
                if (asLong >= 0) {
                    j = asLong;
                    if (j <= 1) {
                        return;
                    }
                }
                if (SystemClock.elapsedRealtime() % j != 0) {
                    return;
                }
            }
            Thread threadCurrentThread = ThreadMethodProxy.currentThread();
            Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
            if (threadCurrentThread.getId() == C0HJB.LJ) {
                z = true;
            }
            if (Intrinsics.areEqual(AsyncExecutorKt.LIZIZ.get(), Boolean.TRUE)) {
                AsyncExecutorKt.LIZ(new Function0<Unit>() { // from class: com.bytedance.ruler.utils.AppLogWrapper$log$$inlined$runInLogThread$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                        C720902ku c720902ku = new C720902ku();
                        function1.invoke(c720902ku);
                        AppLogWrapper appLogWrapper = this.this$0;
                        String str2 = c720902ku.LIZ;
                        JSONObject jSONObject = c720902ku.LIZIZ;
                        if (jSONObject != null) {
                            jSONObject.put("is_main_thread", z);
                        } else {
                            jSONObject = null;
                        }
                        appLogWrapper.LIZIZ(str2, jSONObject, c720902ku.LIZJ, c720902ku.LIZLLL);
                        return Unit.INSTANCE;
                    }
                });
            } else {
                C0HJB.LIZIZ(new Function0<Unit>() { // from class: com.bytedance.ruler.utils.AppLogWrapper$log$$inlined$runInLogThread$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                        C720902ku c720902ku = new C720902ku();
                        function1.invoke(c720902ku);
                        AppLogWrapper appLogWrapper = this.this$0;
                        String str2 = c720902ku.LIZ;
                        JSONObject jSONObject = c720902ku.LIZIZ;
                        if (jSONObject != null) {
                            jSONObject.put("is_main_thread", z);
                        } else {
                            jSONObject = null;
                        }
                        appLogWrapper.LIZIZ(str2, jSONObject, c720902ku.LIZJ, c720902ku.LIZLLL);
                        return Unit.INSTANCE;
                    }
                });
            }
        }
    }

    public final void LIZIZ(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        InterfaceC721802l3 interfaceC721802l3;
        InterfaceC721702l2 interfaceC721702l2;
        if (this.LIZIZ && (interfaceC721702l2 = this.LIZ) != null) {
            interfaceC721702l2.log(str, C494701pW.LIZ(C494701pW.LIZ(jSONObject, jSONObject2), jSONObject3));
        }
        C722602lB c722602lB = C721202kx.LIZIZ;
        if (c722602lB != null && (interfaceC721802l3 = c722602lB.LJIIIIZZ) != null) {
            interfaceC721802l3.monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
        }
    }
}
