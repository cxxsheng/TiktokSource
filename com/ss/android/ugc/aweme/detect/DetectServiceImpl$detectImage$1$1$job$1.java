package com.ss.android.ugc.aweme.detect;

import X.C1G59;
import X.C549030LYk;
import X.C558760Lp1;
import X.InterfaceC549040LYl;
import com.GlobalProxyLancet;
import com.bytedance.byted_bach_sdk.BachAlgorithmSystem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.port.in.common.DetectError;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONArray;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.detect.DetectServiceImpl$detectImage$1$1$job$1", f = "DetectServiceImpl.kt", i = {}, l = {198, 198, 203, 205}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class DetectServiceImpl$detectImage$1$1$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC549040LYl $callback;
    public final /* synthetic */ C549030LYk $detectConfig;
    public int label;
    public final /* synthetic */ DetectServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetectServiceImpl$detectImage$1$1$job$1(DetectServiceImpl detectServiceImpl, C549030LYk c549030LYk, InterfaceC549040LYl interfaceC549040LYl, Continuation<? super DetectServiceImpl$detectImage$1$1$job$1> continuation) {
        super(2, continuation);
        this.this$0 = detectServiceImpl;
        this.$detectConfig = c549030LYk;
        this.$callback = interfaceC549040LYl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DetectServiceImpl$detectImage$1$1$job$1(this.this$0, this.$detectConfig, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        String str;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Object obj2 = null;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            ResultKt.throwOnFailure(obj);
                            return Unit.INSTANCE;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            DetectServiceImpl detectServiceImpl = this.this$0;
            C549030LYk c549030LYk = this.$detectConfig;
            this.label = 1;
            detectServiceImpl.getClass();
            obj = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new DetectServiceImpl$loadAlgorithmConfig$2(c549030LYk, detectServiceImpl, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String str2 = (String) obj;
        if (str2 == null) {
            DetectServiceImpl detectServiceImpl2 = this.this$0;
            InterfaceC549040LYl interfaceC549040LYl = this.$callback;
            DetectError detectError = DetectError.ALGORITHM_JSON_CONFIG_EMPTY;
            this.label = 2;
            if (detectServiceImpl2.LJ(interfaceC549040LYl, detectError, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
        C558760Lp1 c558760Lp1 = C558760Lp1.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("detectImage algJsonConfig ");
        sb.append(str2);
        sb.append(", algorithmJsonFile: ");
        sb.append(this.$detectConfig.LJ);
        C1G59.LJIILJJIL(c558760Lp1, "DetectServiceImpl", StringBuilderCache.release(sb));
        BachAlgorithmSystem bachAlgorithmSystem = this.this$0.LIZIZ;
        if (bachAlgorithmSystem != null) {
            String str3 = this.$detectConfig.LJII;
            if (str3 == null) {
                str3 = "";
            }
            bachAlgorithmSystem.initGraphWithRootPath(str2, str3);
        }
        DetectServiceImpl detectServiceImpl3 = this.this$0;
        C549030LYk c549030LYk2 = this.$detectConfig;
        detectServiceImpl3.getClass();
        if (c549030LYk2.LIZ.getType() == DetectType.STANDARD_DETECT) {
            str = "script_output_client";
        } else {
            try {
                JSONObject jSONObjectOptJSONObject2 = new JSONObject(str2).optJSONObject(MiPushMessage.KEY_EXTRA);
                if (jSONObjectOptJSONObject2 != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("output")) != null && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null) {
                    objCreateFailure = jSONObjectOptJSONObject.optString("name");
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.detect.DetectServiceImpl", "loadOutputNode", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj2 = objCreateFailure;
            }
            str = (String) obj2;
        }
        if (str == null) {
            DetectServiceImpl detectServiceImpl4 = this.this$0;
            InterfaceC549040LYl interfaceC549040LYl2 = this.$callback;
            DetectError detectError2 = DetectError.OUTPUT_NODE_EMPTY;
            this.label = 3;
            if (detectServiceImpl4.LJ(interfaceC549040LYl2, detectError2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
        DetectServiceImpl detectServiceImpl5 = this.this$0;
        C549030LYk c549030LYk3 = this.$detectConfig;
        InterfaceC549040LYl interfaceC549040LYl3 = this.$callback;
        this.label = 4;
        detectServiceImpl5.getClass();
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new DetectServiceImpl$processImages$2(c549030LYk3, detectServiceImpl5, str, interfaceC549040LYl3, null), this);
        if (objCoroutineScope != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objCoroutineScope = Unit.INSTANCE;
        }
        if (objCoroutineScope == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
