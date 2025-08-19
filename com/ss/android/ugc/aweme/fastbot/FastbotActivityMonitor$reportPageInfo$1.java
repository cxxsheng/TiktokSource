package com.ss.android.ugc.aweme.fastbot;

import X.C564210Lxo;
import X.C857760Xe7;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.MediaType;
import okhttp3.RequestBody;

@DebugMetadata(c = "com.ss.android.ugc.aweme.fastbot.FastbotActivityMonitor$reportPageInfo$1", f = "FastbotActivityMonitor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes21.dex */
public final class FastbotActivityMonitor$reportPageInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public FastbotActivityMonitor$reportPageInfo$1(Continuation<? super FastbotActivityMonitor$reportPageInfo$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FastbotActivityMonitor$reportPageInfo$1(continuation);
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
            try {
                String json = C857760Xe7.LIZ.toJson(C564210Lxo.LIZ);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("case_id", C564210Lxo.LIZIZ);
                linkedHashMap.put("case_version", C564210Lxo.LIZJ);
                linkedHashMap.put("aid", Boxing.boxInt(1128));
                linkedHashMap.put("aos", "Android");
                linkedHashMap.put("source", "Fastbot");
                linkedHashMap.put("version_name", AppContextManager.INSTANCE.getVersionName());
                linkedHashMap.put("page_info", json);
                MediaType mediaType = MediaType.parse("application/json; charset=utf-8");
                String strLIZIZ = C857760Xe7.LIZIZ(linkedHashMap);
                Intrinsics.checkNotNull(strLIZIZ);
                SsResponse<Object> ssResponseExecute = ((Upload2CoCoApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://rig.bytedance.net").useOkHttp(true).retry(3).build().create(Upload2CoCoApi.class)).uploadPageInfo(RequestBody.create(mediaType, strLIZIZ)).execute();
                if (!ssResponseExecute.isSuccessful()) {
                    ssResponseExecute.message();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fas22.FastbotActivityMonitor$reportPageInfo$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
