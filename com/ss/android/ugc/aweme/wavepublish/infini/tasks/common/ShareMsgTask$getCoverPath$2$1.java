package com.ss.android.ugc.aweme.wavepublish.infini.tasks.common;

import X.C0R9P;
import X.C0TKB;
import X.C2268221DjV;
import X.C500380Jd3;
import X.C755800Te3;
import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.wavepublish.infini.tasks.common.ShareMsgTask$getCoverPath$2$1", f = "ShareMsgTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ShareMsgTask$getCoverPath$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Continuation<String> $cont;
    public final /* synthetic */ C755800Te3 $param;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ShareMsgTask$getCoverPath$2$1(C755800Te3 c755800Te3, Continuation<? super String> continuation, Continuation<? super ShareMsgTask$getCoverPath$2$1> continuation2) {
        super(2, continuation2);
        this.$param = c755800Te3;
        this.$cont = continuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShareMsgTask$getCoverPath$2$1(this.$param, this.$cont, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v0, types: [T, java.lang.String] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C755800Te3 c755800Te3 = this.$param;
            InfiniPackData infiniPackData = c755800Te3.LJ;
            CreationData creationData = c755800Te3.LIZ;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = "";
            if (FileUtils.LIZJ(infiniPackData.getCoverUrl())) {
                ?? coverUrl = infiniPackData.getCoverUrl();
                Intrinsics.checkNotNull(coverUrl);
                objectRef.element = coverUrl;
            } else {
                C0TKB c0tkbLJIIJJI = C2268221DjV.LIZ().LJIIJJI();
                String creationId = creationData.getEditContextModel().getCreationId();
                if (creationId == null) {
                    creationId = C500380Jd3.LIZ();
                }
                Bitmap bitmapLJJII = c0tkbLJIIJJI.LJJII(infiniPackData, creationId);
                if (bitmapLJJII != null && !bitmapLJJII.isRecycled()) {
                    try {
                        if (creationData.getEditContextModel().getCreationId() == null) {
                            C500380Jd3.LIZ();
                        }
                        ?? LIZ = C0R9P.LIZ();
                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream((String) LIZ));
                        Throwable th = null;
                        try {
                            bitmapLJJII.compress(Bitmap.CompressFormat.JPEG, 100, bufferedOutputStream);
                            bufferedOutputStream.flush();
                            CloseableKt.closeFinally(bufferedOutputStream, null);
                            objectRef.element = LIZ;
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } finally {
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.wa.inf.tas.com.ShareMsgTask$getCoverPath$2$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                }
            }
            Continuation<String> continuation = this.$cont;
            T t2 = objectRef.element;
            Result.m1866constructorimpl(t2);
            continuation.resumeWith(t2);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
