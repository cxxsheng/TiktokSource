package com.bytedance.ilasdk.internal;

import X.C1775490wC8;
import X.C1776000wCx;
import android.os.SystemClock;
import com.bytedance.ilasdk.jni.ILASDKError;
import com.bytedance.ilasdk.jni.LogSeverity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.model.LocalModelInfo;
import java.io.File;
import java.util.Iterator;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS43S0200100_35;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.bytedance.ilasdk.internal.ModelFetcher$fetchModels$1", f = "ModelFetcher.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes30.dex */
public final class ModelFetcher$fetchModels$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<Exception, Unit> $failed;
    public final /* synthetic */ String[] $modelNames;
    public final /* synthetic */ long $start;
    public final /* synthetic */ Function0<Unit> $success;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ModelFetcher$fetchModels$1(String[] strArr, long j, Function0<Unit> function0, Function1<? super Exception, Unit> function1, Continuation<? super ModelFetcher$fetchModels$1> continuation) {
        super(2, continuation);
        this.$modelNames = strArr;
        this.$start = j;
        this.$success = function0;
        this.$failed = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ModelFetcher$fetchModels$1(this.$modelNames, this.$start, this.$success, this.$failed, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ALambdaS43S0200100_35 aLambdaS43S0200100_35 = new ALambdaS43S0200100_35(this.$start, (long) this.$modelNames, (String[]) this.$success, (Function0<Unit>) 0);
            String[] strArr = this.$modelNames;
            if (DownloadableModelSupport.isInitialized()) {
                Iterator it = MapsKt__MapsKt.toMutableMap(ModelFetcher.LIZJ(strArr)).entrySet().iterator();
                boolean z = true;
                while (it.hasNext()) {
                    String path = ((LocalModelInfo) ((Map.Entry) it.next()).getValue()).getUri().getPath();
                    if (path == null) {
                        path = "";
                    }
                    if (!new File(path).exists()) {
                        it.remove();
                        z = false;
                    }
                }
                ILASDKImpl.LIZIZ.getClass();
                C1775490wC8 c1775490wC8 = ILASDKImpl.LJIIJJI;
                if (c1775490wC8 != null) {
                    c1775490wC8.print(LogSeverity.kLogInfo.swigValue(), "ILA-[Fetcher]", Intrinsics.stringPlus("Enter Local Model Cache, validate = ", Boolean.valueOf(z)));
                }
                if (z) {
                    aLambdaS43S0200100_35.invoke(Boxing.boxBoolean(true));
                }
                return Unit.INSTANCE;
            }
            ILASDKImpl.LIZIZ.getClass();
            C1775490wC8 c1775490wC82 = ILASDKImpl.LJIIJJI;
            if (c1775490wC82 != null) {
                c1775490wC82.print(LogSeverity.kLogWarn.swigValue(), "ILA-[Fetcher]", "DownloadableModelSupport not inited!");
            }
            final long j = this.$start;
            final Function1<Exception, Unit> function1 = this.$failed;
            ModelFetcher.LIZIZ(aLambdaS43S0200100_35, new Function1<Exception, Unit>() { // from class: com.bytedance.ilasdk.internal.ModelFetcher$fetchModels$1$f$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Exception exc) throws JSONException {
                    String message;
                    Exception exc2 = exc;
                    long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
                    ILASDKImpl iLASDKImpl = ILASDKImpl.LIZIZ;
                    JSONObject jSONObjectPut = new JSONObject().put("code", ILASDKError.kILAModelDownloadFailure.swigValue()).put("cost", jElapsedRealtime);
                    iLASDKImpl.getClass();
                    C1776000wCx c1776000wCx = ILASDKImpl.LJIILIIL;
                    if (c1776000wCx != null) {
                        c1776000wCx.onEventV3("ila_download_model", jSONObjectPut);
                    }
                    C1775490wC8 c1775490wC83 = ILASDKImpl.LJIIJJI;
                    if (c1775490wC83 != null) {
                        int iSwigValue = LogSeverity.kLogError.swigValue();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("fetchModels onFailed, cost = ");
                        sb.append(jElapsedRealtime);
                        sb.append(", errMsg = ");
                        if (exc2 == null) {
                            message = null;
                        } else {
                            message = exc2.getMessage();
                        }
                        sb.append((Object) message);
                        c1775490wC83.print(iSwigValue, "ILA-[Fetcher]", StringBuilderCache.release(sb));
                    }
                    Function1<Exception, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(exc2);
                    }
                    return Unit.INSTANCE;
                }
            }, this.$modelNames);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
