package com.ss.android.ugc.aweme.feed.multi_device_resume.utils;

import X.C1679480thH;
import X.C1679510thK;
import X.C305500BrV;
import X.C407590Frm;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.multi_device_resume.network.MultiDeviceResumeHttpClient;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeNewManager$recordLiveResumeTask$1", f = "MultiDeviceResumeNewManager.kt", i = {}, l = {262}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes28.dex */
public final class MultiDeviceResumeNewManager$recordLiveResumeTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.LongRef $recordTime;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiDeviceResumeNewManager$recordLiveResumeTask$1(Ref.LongRef longRef, Continuation<? super MultiDeviceResumeNewManager$recordLiveResumeTask$1> continuation) {
        super(2, continuation);
        this.$recordTime = longRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MultiDeviceResumeNewManager$recordLiveResumeTask$1 multiDeviceResumeNewManager$recordLiveResumeTask$1 = new MultiDeviceResumeNewManager$recordLiveResumeTask$1(this.$recordTime, continuation);
        multiDeviceResumeNewManager$recordLiveResumeTask$1.L$0 = obj;
        return multiDeviceResumeNewManager$recordLiveResumeTask$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        Object objCreateFailure;
        int statusCode;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                MultiDeviceResumeHttpClient multiDeviceResumeHttpClient = MultiDeviceResumeHttpClient.LIZ;
                String strValueOf = String.valueOf(C1679510thK.LIZ);
                String str = C1679510thK.LIZLLL;
                String str2 = C1679510thK.LIZIZ;
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = C1679510thK.LIZJ;
                this.label = 1;
                multiDeviceResumeHttpClient.getClass();
                obj = MultiDeviceResumeHttpClient.LIZ(strValueOf, str, str2, str3, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            objCreateFailure = (C407590Frm) obj;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mul7.ut.MultiDeviceResumeNewManager$recordLiveResumeTask$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Ref.LongRef longRef = this.$recordTime;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            if (thM1869exceptionOrNullimpl instanceof CronetIOException) {
                statusCode = ((CronetIOException) thM1869exceptionOrNullimpl).getStatusCode();
            } else {
                statusCode = -1;
            }
            C1679480thH.LJIIJJI(statusCode, "live", thM1869exceptionOrNullimpl.getMessage());
            JSONObject jSONObject = MultiDeviceResumeNewManager.LIZLLL;
            C1679480thH.LIZIZ(longRef.element, null, jSONObject);
            C1679480thH.LJII(longRef.element, null, jSONObject);
            ThreadExtensionKt.postOnUiThread(AFLambdaS331S0000000_33.get$arr$(307));
        }
        Ref.LongRef longRef2 = this.$recordTime;
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            C1679480thH.LJIIJJI(0, "live", "success");
            WeakReference<Aweme> weakReference = MultiDeviceResumeNewManager.LIZ;
            ThreadExtensionKt.postOnUiThread(new ALambdaS558S0200000_33(MultiDeviceResumeNewManager.LIZ((C407590Frm) objCreateFailure), (List<C305500BrV>) longRef2, (Ref.LongRef) 27));
        }
        return Unit.INSTANCE;
    }
}
