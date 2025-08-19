package com.ss.android.ugc.aweme.account.loginguide.utils;

import X.C0VW5;
import X.C0VW7;
import X.C0VW8;
import X.C0VWE;
import X.C803120VVr;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.account.loginguide.utils.AfterLogoutResetUtils$resetAfterLogin$1", f = "AfterLogoutResetUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class AfterLogoutResetUtils$resetAfterLogin$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public AfterLogoutResetUtils$resetAfterLogin$1(Continuation<? super AfterLogoutResetUtils$resetAfterLogin$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AfterLogoutResetUtils$resetAfterLogin$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Iterator<String> itKeys;
        JSONObject jSONObjectOptJSONObject;
        Iterator<String> itKeys2;
        boolean zOptBoolean;
        C0VW7 c0vw7LIZ;
        Boolean boolLIZLLL;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            new C803120VVr().LIZ(AFLambdaS317S0000000_19.get$arr$(311));
            String strLIZIZ = C0VW5.LIZIZ();
            if (strLIZIZ != null) {
                try {
                    JSONObject jSONObject = new JSONObject(strLIZIZ);
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    AccountLog.LIZJ("AccountLoginGuidePlatformization-AfterLogoutResetUtils", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("login_methods");
                    if (jSONObjectOptJSONObject2 != null && (itKeys = jSONObjectOptJSONObject2.keys()) != null) {
                        while (itKeys.hasNext()) {
                            String loginMethod = itKeys.next();
                            AccountLog.LIZJ("AccountLoginGuidePlatformization", "reset after logout,loginMethod is " + loginMethod);
                            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(loginMethod);
                            if (jSONObjectOptJSONObject3 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("scenes")) != null && (itKeys2 = jSONObjectOptJSONObject.keys()) != null) {
                                while (itKeys2.hasNext()) {
                                    String scene = itKeys2.next();
                                    AccountLog.LIZJ("AccountLoginGuidePlatformization", "reset after logout,loginMethod is " + loginMethod);
                                    Intrinsics.checkNotNull(loginMethod);
                                    Intrinsics.checkNotNull(scene);
                                    Intrinsics.checkNotNullParameter(loginMethod, "loginMethod");
                                    Intrinsics.checkNotNullParameter(scene, "scene");
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(loginMethod);
                                    sb.append('_');
                                    sb.append(scene);
                                    String strRelease = StringBuilderCache.release(sb);
                                    HashMap<String, C0VW8> map = C0VW5.LIZIZ;
                                    if (map.containsKey(strRelease)) {
                                        C0VW8 c0vw8 = map.get(strRelease);
                                        if (c0vw8 != null && (c0vw7LIZ = c0vw8.LIZ()) != null && (boolLIZLLL = c0vw7LIZ.LIZLLL()) != null) {
                                            zOptBoolean = boolLIZLLL.booleanValue();
                                        }
                                    } else {
                                        zOptBoolean = C0VW5.LIZ(loginMethod, scene).optBoolean("is_logout_reset_frequency", false);
                                    }
                                    if (zOptBoolean) {
                                        AccountLog.LIZJ("AccountLoginGuidePlatformization", "reset after logout,loginMethod is " + loginMethod + ",scene is " + scene);
                                        C0VWE c0vweLIZ = LoginGuideKevaModelManager.LIZ(loginMethod, scene);
                                        c0vweLIZ.LJIIJ(0);
                                        c0vweLIZ.LJIILIIL(c0vweLIZ.LJI() + 1);
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.log28.ut.AfterLogoutResetUtils$resetAfterLogin$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                    AccountLog.LIZLLL("AccountLoginGuidePlatformization-AfterLogoutResetUtils", th);
                    return Unit.INSTANCE;
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
