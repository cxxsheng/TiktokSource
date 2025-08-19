package com.ss.android.ugc.aweme.arsc;

import X.C21734519v2;
import X.C21735219v9;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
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
import org.json.JSONException;

@DebugMetadata(c = "com.ss.android.ugc.aweme.arsc.ArscCompressValidateTask$run$1$2", f = "ArscCompressValidateTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes41.dex */
public final class ArscCompressValidateTask$run$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public int label;
    public final /* synthetic */ ArscCompressValidateTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArscCompressValidateTask$run$1$2(ArscCompressValidateTask arscCompressValidateTask, Context context, Continuation<? super ArscCompressValidateTask$run$1$2> continuation) {
        super(2, continuation);
        this.this$0 = arscCompressValidateTask;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ArscCompressValidateTask$run$1$2(this.this$0, this.$context, continuation);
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
            ArscCompressValidateTask arscCompressValidateTask = this.this$0;
            Context context = this.$context;
            arscCompressValidateTask.getClass();
            Lazy lazy = ArscCompressComposeExperiment.LIZIZ;
            if (((C21735219v9) lazy.getValue()).LIZIZ) {
                String str = "default";
                try {
                    if (((C21735219v9) lazy.getValue()).LIZLLL && !((C21735219v9) lazy.getValue()).LIZ) {
                        str = "v1";
                    } else if (((C21735219v9) lazy.getValue()).LJ && !((C21735219v9) lazy.getValue()).LIZ) {
                        str = "v2";
                    } else if (((C21735219v9) lazy.getValue()).LIZJ && ((C21735219v9) lazy.getValue()).LIZ) {
                        str = "v3";
                    }
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    applicationContext.getString(2131822205);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ars.ars1", "verappcon5res8", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ArscCompressValidateTask.verifyAppContextResources modified error context(group: ");
                    sb.append(str);
                    sb.append("): ");
                    String strRelease = StringBuilderCache.release(sb);
                    Context applicationContext2 = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                    arscCompressValidateTask.LIZJ(applicationContext2, strRelease);
                    C21734519v2.LIZJ("ArscCompressValidateTask.verifyAppContextResources", str, th);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
