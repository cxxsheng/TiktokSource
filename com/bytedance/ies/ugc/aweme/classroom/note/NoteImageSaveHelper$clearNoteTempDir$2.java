package com.bytedance.ies.ugc.aweme.classroom.note;

import X.C373420Edl;
import X.C844080Wx9;
import X.C844250WxQ;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.note.NoteImageSaveHelper$clearNoteTempDir$2", f = "NoteImageSaveHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class NoteImageSaveHelper$clearNoteTempDir$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public NoteImageSaveHelper$clearNoteTempDir$2(Continuation<? super NoteImageSaveHelper$clearNoteTempDir$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NoteImageSaveHelper$clearNoteTempDir$2(continuation);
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
                if (C373420Edl.LIZ == 0) {
                    File file = C844250WxQ.LIZ;
                    if (file.exists() && file.isDirectory()) {
                        File[] fileArrListFiles = file.listFiles();
                        if (C373420Edl.LIZ != 0) {
                            return Unit.INSTANCE;
                        }
                        if (fileArrListFiles != null) {
                            for (File file2 : fileArrListFiles) {
                                if (file2.exists() && file2.isFile()) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                                }
                            }
                        }
                    } else {
                        return Unit.INSTANCE;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.note.NoteImageSaveHelper$clearNoteTempDir$2", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                C844080Wx9.LIZIZ("NoteImageSave", "note clearNoteTempDir fail, e=" + e);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
