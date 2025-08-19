package com.ss.android.ugc.aweme.feed.multi_device_resume.utils;

import X.C1679480thH;
import X.C305500BrV;
import X.C407590Frm;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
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
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeNewManager$recordResumeTask$1", f = "MultiDeviceResumeNewManager.kt", i = {}, l = {153}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes28.dex */
public final class MultiDeviceResumeNewManager$recordResumeTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ int $enterFrom;
    public final /* synthetic */ String $pointData;
    public final /* synthetic */ long $progress;
    public final /* synthetic */ Ref.LongRef $recordTime;
    public final /* synthetic */ int $recordType;
    public final /* synthetic */ Integer $toClient;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiDeviceResumeNewManager$recordResumeTask$1(Aweme aweme, long j, int i, int i2, String str, Ref.LongRef longRef, Integer num, Continuation<? super MultiDeviceResumeNewManager$recordResumeTask$1> continuation) {
        super(2, continuation);
        this.$aweme = aweme;
        this.$progress = j;
        this.$recordType = i;
        this.$enterFrom = i2;
        this.$pointData = str;
        this.$recordTime = longRef;
        this.$toClient = num;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MultiDeviceResumeNewManager$recordResumeTask$1 multiDeviceResumeNewManager$recordResumeTask$1 = new MultiDeviceResumeNewManager$recordResumeTask$1(this.$aweme, this.$progress, this.$recordType, this.$enterFrom, this.$pointData, this.$recordTime, this.$toClient, continuation);
        multiDeviceResumeNewManager$recordResumeTask$1.L$0 = obj;
        return multiDeviceResumeNewManager$recordResumeTask$1;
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
                Aweme aweme = this.$aweme;
                long j = this.$progress;
                int i2 = this.$recordType;
                int i3 = this.$enterFrom;
                String str = this.$pointData;
                MultiDeviceResumeHttpClient multiDeviceResumeHttpClient = MultiDeviceResumeHttpClient.LIZ;
                Integer numBoxInt = Boxing.boxInt(0);
                this.label = 1;
                multiDeviceResumeHttpClient.getClass();
                obj = MultiDeviceResumeHttpClient.LIZIZ(aweme, j, i2, i3, numBoxInt, str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            objCreateFailure = (C407590Frm) obj;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mul7.ut.MultiDeviceResumeNewManager$recordResumeTask$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Ref.LongRef longRef = this.$recordTime;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1679480thH.LIZIZ(longRef.element, null, MultiDeviceResumeNewManager.LIZLLL);
            if (thM1869exceptionOrNullimpl instanceof CronetIOException) {
                statusCode = ((CronetIOException) thM1869exceptionOrNullimpl).getStatusCode();
            } else {
                statusCode = -1;
            }
            C1679480thH.LJIIJJI(statusCode, UGCMonitor.TYPE_VIDEO, thM1869exceptionOrNullimpl.getMessage());
            ThreadExtensionKt.postOnUiThread(AFLambdaS331S0000000_33.get$arr$(308));
        }
        Aweme aweme2 = this.$aweme;
        long j2 = this.$progress;
        Integer num = this.$toClient;
        int i4 = this.$recordType;
        int i5 = this.$enterFrom;
        Ref.LongRef longRef2 = this.$recordTime;
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            C407590Frm c407590Frm = (C407590Frm) objCreateFailure;
            C1679480thH.LJIIJJI(0, UGCMonitor.TYPE_VIDEO, "success");
            WeakReference<Aweme> weakReference = MultiDeviceResumeNewManager.LIZ;
            List listLIZ = MultiDeviceResumeNewManager.LIZ(c407590Frm);
            C1679480thH.LJI(aweme2.getAid(), aweme2.getAwemeType(), j2, num, i4, i5, c407590Frm.LIZLLL(), c407590Frm.LJ());
            ThreadExtensionKt.postOnUiThread(new ALambdaS558S0200000_33(listLIZ, (List<C305500BrV>) longRef2, (Ref.LongRef) 28));
        }
        return Unit.INSTANCE;
    }
}
