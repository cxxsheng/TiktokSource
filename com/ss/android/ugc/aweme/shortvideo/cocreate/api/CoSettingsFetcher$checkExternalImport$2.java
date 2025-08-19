package com.ss.android.ugc.aweme.shortvideo.cocreate.api;

import X.C414930G8q;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.cocreate.api.CoSettingsFetcher$checkExternalImport$2", f = "ICoSettingsFetcher.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class CoSettingsFetcher$checkExternalImport$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GetCoInfoResponse>, Object> {
    public final /* synthetic */ String $roomId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoSettingsFetcher$checkExternalImport$2(String str, Continuation<? super CoSettingsFetcher$checkExternalImport$2> continuation) {
        super(2, continuation);
        this.$roomId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CoSettingsFetcher$checkExternalImport$2(this.$roomId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GetCoInfoResponse> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            String str = this.$roomId;
            try {
                ICoSettingsApi.LIZ.getClass();
                String API_URL_PREFIX_SI = C414930G8q.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX_SI, "API_URL_PREFIX_SI");
                objectRef.element = ((ICoSettingsApi) CreativeNetworkFactory.LIZ(API_URL_PREFIX_SI, ICoSettingsApi.class, 1314, null)).verifyImportInfo(1, str).execute().body();
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.coc.api.CoSettingsFetcher$checkExternalImport$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            return objectRef.element;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
