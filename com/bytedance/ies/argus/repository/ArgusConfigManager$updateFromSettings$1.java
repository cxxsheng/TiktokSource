package com.bytedance.ies.argus.repository;

import X.C1524150pek;
import X.C1524410pfA;
import X.C1524950pg2;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.argus.util.ArgusGsonUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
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

@DebugMetadata(c = "com.bytedance.ies.argus.repository.ArgusConfigManager$updateFromSettings$1", f = "ArgusConfigManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes26.dex */
public final class ArgusConfigManager$updateFromSettings$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $data;
    public int label;
    public final /* synthetic */ ArgusConfigManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArgusConfigManager$updateFromSettings$1(String str, ArgusConfigManager argusConfigManager, Continuation<? super ArgusConfigManager$updateFromSettings$1> continuation) {
        super(2, continuation);
        this.$data = str;
        this.this$0 = argusConfigManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ArgusConfigManager$updateFromSettings$1(this.$data, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        JSONObject jSONObject;
        String version;
        C1524410pfA c1524410pfA;
        String str;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                jSONObject = new JSONObject(this.$data);
                version = jSONObject.optString("version", "0");
                c1524410pfA = this.this$0.LJIIIIZZ;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.ar.rep.ArgusConfigManager$updateFromSettings$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateSettings error: ");
                sb.append(e);
                C1524950pg2.LIZIZ(null, StringBuilderCache.release(sb), null, 12);
            }
            if (c1524410pfA != null) {
                str = c1524410pfA.LIZIZ;
                if (str != null && Intrinsics.areEqual(str, version)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("no need update settings, version=");
                    sb2.append(version);
                    sb2.append(" is equal");
                    C1524950pg2.LIZJ(null, StringBuilderCache.release(sb2));
                }
                return Unit.INSTANCE;
            }
            str = null;
            ConfigFrom configFrom = ConfigFrom.SETTING;
            Intrinsics.checkNotNullExpressionValue(version, "version");
            C1524410pfA c1524410pfA2 = new C1524410pfA(configFrom, version, null, null, null, 24);
            this.this$0.LJIIIIZZ = c1524410pfA2;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("start update settings: ");
            sb3.append(str);
            sb3.append(" -> ");
            sb3.append(version);
            C1524950pg2.LIZJ(null, StringBuilderCache.release(sb3));
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("recovery_config");
            this.this$0.LIZLLL(jSONObjectOptJSONObject);
            ArgusConfigManager argusConfigManager = this.this$0;
            if (argusConfigManager.LIZ) {
                C1524950pg2.LIZJ(null, "force close all");
            } else if (jSONObjectOptJSONObject != null) {
                argusConfigManager.LJFF.LIZIZ(jSONObjectOptJSONObject, c1524410pfA2);
            }
            Lazy lazy = ArgusGsonUtils.LIZ;
            this.this$0.LJIIIZ = (C1524150pek) ArgusGsonUtils.LIZIZ(C1524150pek.class, jSONObject.optJSONObject("common"));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
