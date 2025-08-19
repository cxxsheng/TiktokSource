package com.ss.android.mannor.component;

import X.C0G91;
import X.C0G94;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.mannor.component.MannorLokiComponent$createResourceLoadDepend$1$getTemplateFromUrl$1$template$newTemplate$1", f = "MannorLokiComponent.kt", i = {}, l = {302}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class MannorLokiComponent$createResourceLoadDepend$1$getTemplateFromUrl$1$template$newTemplate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public final /* synthetic */ C0G91 $ugenResHandler;
    public final /* synthetic */ String $url;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MannorLokiComponent$createResourceLoadDepend$1$getTemplateFromUrl$1$template$newTemplate$1(C0G91 c0g91, String str, Continuation<? super MannorLokiComponent$createResourceLoadDepend$1$getTemplateFromUrl$1$template$newTemplate$1> continuation) {
        super(2, continuation);
        this.$ugenResHandler = c0g91;
        this.$url = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MannorLokiComponent$createResourceLoadDepend$1$getTemplateFromUrl$1$template$newTemplate$1(this.$ugenResHandler, this.$url, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        JSONObject jSONObject;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C0G91 c0g91 = this.$ugenResHandler;
            C0G94 c0g94 = C0G94.LIZ;
            String str = this.$url;
            this.label = 1;
            obj = c0g91.LIZ(c0g94, str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (obj == null) {
            return null;
        }
        try {
            jSONObject = new JSONObject(new Gson().toJson(obj));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.man1.com3.ugen.MannorUgenDelegateKt", "tjsonob", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }
}
