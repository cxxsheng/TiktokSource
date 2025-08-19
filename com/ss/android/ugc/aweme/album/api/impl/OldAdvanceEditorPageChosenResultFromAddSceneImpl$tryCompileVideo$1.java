package com.ss.android.ugc.aweme.album.api.impl;

import X.C0RJ9;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.api.impl.OldAdvanceEditorPageChosenResultFromAddSceneImpl$tryCompileVideo$1", f = "OldAdvanceEditorPageChosenResultFromAddSceneImpl.kt", i = {0, 0, 0, 1, 1, 1, 1, 1}, l = {143, 150}, m = "invokeSuspend", n = {"videoSegments", "fps", "start$iv", "fps", "outputPath", "calculateFpsCostTime", "index$iv", "index"}, s = {"L$0", "L$1", "J$0", "L$0", "L$4", "J$0", "I$0", "I$1"})
/* loaded from: classes9.dex */
public final class OldAdvanceEditorPageChosenResultFromAddSceneImpl$tryCompileVideo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<MediaModel> $videosInfo;
    public int I$0;
    public int I$1;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public final /* synthetic */ C0RJ9 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public OldAdvanceEditorPageChosenResultFromAddSceneImpl$tryCompileVideo$1(List<? extends MediaModel> list, C0RJ9 c0rj9, Continuation<? super OldAdvanceEditorPageChosenResultFromAddSceneImpl$tryCompileVideo$1> continuation) {
        super(2, continuation);
        this.$videosInfo = list;
        this.this$0 = c0rj9;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OldAdvanceEditorPageChosenResultFromAddSceneImpl$tryCompileVideo$1(this.$videosInfo, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:12|(1:14)|15|52|16|(1:18)(1:21)|(3:25|(1:27)|(1:29)(5:30|7|(0)(0)|10|(8:38|(1:40)|41|(1:43)|44|(1:46)(1:49)|47|48)(0)))|31|10|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0096, code lost:
    
        r14 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0097, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r14, "c.s.a.u.aw.al.api.im.old10", "canfas1imp1", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        X.C1G59.LJI(X.C433190Gry.LIZIZ, r14.getMessage());
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0041  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x012e -> B:7:0x0030). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0132 -> B:10:0x004a). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r28) {
        /*
            Method dump skipped, instructions count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.api.impl.OldAdvanceEditorPageChosenResultFromAddSceneImpl$tryCompileVideo$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
