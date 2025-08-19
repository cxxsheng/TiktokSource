package com.ss.android.ugc.aweme.im.group.impl.business.album.util;

import X.C393520FOh;
import X.C548020LUn;
import X.C555210LjI;
import X.C556850Llw;
import X.C556910Lm2;
import X.C556920Lm3;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.group.impl.business.album.api.ISharedAlbumApi;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumDataController$addMediaRequest$2", f = "SharedAlbumDataController.kt", i = {0}, l = {67}, m = "invokeSuspend", n = {"t"}, s = {"J$0"})
/* loaded from: classes6.dex */
public final class SharedAlbumDataController$addMediaRequest$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C548020LUn>, Object> {
    public final /* synthetic */ Message $message;
    public long J$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedAlbumDataController$addMediaRequest$2(Message message, Continuation<? super SharedAlbumDataController$addMediaRequest$2> continuation) {
        super(2, continuation);
        this.$message = message;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SharedAlbumDataController$addMediaRequest$2(this.$message, continuation);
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
        Integer numBoxInt;
        Integer numBoxInt2;
        Object objAddMedia = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        Throwable th = null;
        boolean z2 = true;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    long j = this.J$0;
                    ResultKt.throwOnFailure(objAddMedia);
                    i2 = j;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(objAddMedia);
                C556910Lm2 c556910Lm2 = new C556910Lm2(null, this.$message.getConversationShortId(), new C556920Lm3(this.$message.getCreatedAt(), this.$message.getSender(), this.$message.getMsgId()), 2);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ISharedAlbumApi.LIZ.getClass();
                ISharedAlbumApi value = ISharedAlbumApi.Companion.LIZIZ.getValue();
                this.J$0 = jElapsedRealtime;
                this.label = 1;
                objAddMedia = value.addMedia(c556910Lm2, this);
                i2 = jElapsedRealtime;
                if (objAddMedia == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            c393520FOh = (C548020LUn) objAddMedia;
            i = i2;
        } catch (CancellationException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.al.uti.SharedAlbumDataController$addMediaRequest$2", "invokeSuspend", "java/util/concurrent/CancellationException", ProfileManager.VERSION);
            IMLog2.LIZLLL(IMModuleTag.SHARED_ALBUM, " catch CancellationException", e);
            throw e;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.gr.im.bu.al.uti.SharedAlbumDataController$addMediaRequest$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            if (th2 instanceof NetworkNotAvailabeException) {
                statusCode = -998;
            } else {
                statusCode = ObjectExtKt.getStatusCode(-999, th2);
            }
            try {
                Object objNewInstance = C548020LUn.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                C393520FOh c393520FOh2 = (C393520FOh) objNewInstance;
                c393520FOh2.LIZJ = th2;
                c393520FOh2.LIZJ(statusCode);
                objCreateFailure = (C393520FOh) objNewInstance;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.i.gr.im.bu.al.uti.SharedAlbumDataController$addMediaRequest$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th3);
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
            C555210LjI.LIZIZ(SystemClock.elapsedRealtime() - i, "add", "", true);
        }
        Message message = this.$message;
        if (c393520FOh == null || !c393520FOh.LIZLLL()) {
            z2 = false;
        }
        if (!z2) {
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - i;
            if (c393520FOh != null) {
                numBoxInt = Boxing.boxInt(c393520FOh.LIZ());
            } else {
                numBoxInt = null;
            }
            C555210LjI.LIZIZ(jElapsedRealtime2, "add", String.valueOf(numBoxInt), false);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addMediaRequest msgId: ");
            sb.append(message.getMsgId());
            sb.append(" error code: ");
            if (c393520FOh != null) {
                numBoxInt2 = Boxing.boxInt(c393520FOh.LIZ());
            } else {
                numBoxInt2 = null;
            }
            sb.append(numBoxInt2);
            String strRelease = StringBuilderCache.release(sb);
            if (c393520FOh != null) {
                th = c393520FOh.LIZJ;
            }
            C556850Llw.LIZ(strRelease, th);
        }
        return c393520FOh;
    }
}
