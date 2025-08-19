package com.ss.android.ugc.aweme.im.group.impl.service.sub;

import X.C393520FOh;
import X.C548020LUn;
import X.C555210LjI;
import X.C556910Lm2;
import X.C556920Lm3;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.group.impl.business.collect.api.ICollectMedialApi;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import java.util.concurrent.CancellationException;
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
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.service.sub.CollectServiceImpl$sendCollectFileRequest$2", f = "CollectServiceImpl.kt", i = {0}, l = {248}, m = "invokeSuspend", n = {"t"}, s = {"J$0"})
/* loaded from: classes6.dex */
public final class CollectServiceImpl$sendCollectFileRequest$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C548020LUn>, Object> {
    public final /* synthetic */ Message $message;
    public long J$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectServiceImpl$sendCollectFileRequest$2(Message message, Continuation<? super CollectServiceImpl$sendCollectFileRequest$2> continuation) {
        super(2, continuation);
        this.$message = message;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CollectServiceImpl$sendCollectFileRequest$2(this.$message, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C548020LUn> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int statusCode;
        Object objCreateFailure;
        C393520FOh c393520FOh;
        int i;
        boolean z;
        Object objCollectMedia = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        Integer numBoxInt = null;
        boolean z2 = false;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    long j = this.J$0;
                    ResultKt.throwOnFailure(objCollectMedia);
                    i2 = j;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(objCollectMedia);
                C556910Lm2 c556910Lm2 = new C556910Lm2(null, this.$message.getConversationShortId(), new C556920Lm3(this.$message.getCreatedAt(), this.$message.getSender(), this.$message.getMsgId()), 2);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ICollectMedialApi.LIZ.getClass();
                ICollectMedialApi value = ICollectMedialApi.Companion.LIZIZ.getValue();
                this.J$0 = jElapsedRealtime;
                this.label = 1;
                objCollectMedia = value.collectMedia(c556910Lm2, this);
                i2 = jElapsedRealtime;
                if (objCollectMedia == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            c393520FOh = (C548020LUn) objCollectMedia;
            i = i2;
        } catch (CancellationException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.se.sub.CollectServiceImpl$sendCollectFileRequest$2", "invokeSuspend", "java/util/concurrent/CancellationException", ProfileManager.VERSION);
            IMLog2.LIZLLL(IMModuleTag.SHARED_ALBUM, " catch CancellationException", e);
            throw e;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.gr.im.se.sub.CollectServiceImpl$sendCollectFileRequest$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            if (th instanceof NetworkNotAvailabeException) {
                statusCode = -998;
            } else {
                statusCode = ObjectExtKt.getStatusCode(-999, th);
            }
            try {
                Object objNewInstance = C548020LUn.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                C393520FOh c393520FOh2 = (C393520FOh) objNewInstance;
                c393520FOh2.LIZJ = th;
                c393520FOh2.LIZJ(statusCode);
                objCreateFailure = (C393520FOh) objNewInstance;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.gr.im.se.sub.CollectServiceImpl$sendCollectFileRequest$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            c393520FOh = (C393520FOh) objCreateFailure;
            i = i2;
        }
        if (c393520FOh != null && c393520FOh.LIZLLL()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C555210LjI.LIZ(SystemClock.elapsedRealtime() - i, "add", "", "file", true);
        }
        if (c393520FOh != null && c393520FOh.LIZLLL()) {
            z2 = true;
        }
        if (!z2) {
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - i;
            if (c393520FOh != null) {
                numBoxInt = Boxing.boxInt(c393520FOh.LIZ());
            }
            C555210LjI.LIZ(jElapsedRealtime2, "add", String.valueOf(numBoxInt), "file", false);
        }
        return c393520FOh;
    }
}
