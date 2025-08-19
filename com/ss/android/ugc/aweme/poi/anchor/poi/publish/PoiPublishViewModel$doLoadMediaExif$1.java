package com.ss.android.ugc.aweme.poi.anchor.poi.publish;

import X.C16XT;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishViewModel$doLoadMediaExif$1", f = "PoiPublishViewModel.kt", i = {}, l = {368}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class PoiPublishViewModel$doLoadMediaExif$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function0<Unit> $callback;
    public final /* synthetic */ List<String> $filePaths;
    public final /* synthetic */ ExtensionMisc $misc;
    public int label;
    public final /* synthetic */ C16XT this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiPublishViewModel$doLoadMediaExif$1(C16XT c16xt, List<String> list, ExtensionMisc extensionMisc, Function0<Unit> function0, Continuation<? super PoiPublishViewModel$doLoadMediaExif$1> continuation) {
        super(2, continuation);
        this.this$0 = c16xt;
        this.$filePaths = list;
        this.$misc = extensionMisc;
        this.$callback = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PoiPublishViewModel$doLoadMediaExif$1(this.this$0, this.$filePaths, this.$misc, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                C16XT c16xt = this.this$0;
                List<String> list = this.$filePaths;
                ExtensionMisc extensionMisc = this.$misc;
                this.label = 1;
                c16xt.getClass();
                obj = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new PoiPublishViewModel$getMediaLocation$2(list, extensionMisc, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            String str = (String) obj;
            String str2 = this.this$0.k;
            if (str2 != null && str2.length() != 0) {
                z = false;
            }
            if (z) {
                this.this$0.k = str;
            }
            Function0<Unit> function0 = this.$callback;
            if (function0 != null) {
                function0.invoke();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getExif mediaCandidateLog ");
            sb.append(str);
            ALog.e("PoiPublishExtension", StringBuilderCache.release(sb));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.p.pu.PoiPublishViewModel$doLoadMediaExif$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("PoiPublishExtension", "getExif failed", e);
        }
        return Unit.INSTANCE;
    }
}
