package com.ss.android.ugc.aweme.social.edit;

import X.C0RY3;
import android.app.Activity;
import android.content.Intent;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.edit.EditComposerImportParser$parseImport$2$1", f = "EditComposerImportParser.kt", i = {0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {72, 77, 88}, m = "invokeSuspend", n = {"mediaModelList", "startGoCutActivityTime", "musicList", "videoSegment", "fps", "startGoCutActivityTime", "start$iv", "musicList", "videoSegment", "fps", "success", "compressor", "segment", "outputPath", "startGoCutActivityTime", "calculateFpsCostTime"}, s = {"L$0", "J$0", "L$0", "L$1", "L$2", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$7", "L$8", "J$0", "J$1"})
/* loaded from: classes9.dex */
public final class EditComposerImportParser$parseImport$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ Continuation<Unit> $continuation;
    public final /* synthetic */ Intent $intent;
    public long J$0;
    public long J$1;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public Object L$8;
    public Object L$9;
    public int label;
    public final /* synthetic */ C0RY3 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EditComposerImportParser$parseImport$2$1(C0RY3 c0ry3, Activity activity, Intent intent, Continuation<? super Unit> continuation, Continuation<? super EditComposerImportParser$parseImport$2$1> continuation2) {
        super(2, continuation2);
        this.this$0 = c0ry3;
        this.$activity = activity;
        this.$intent = intent;
        this.$continuation = continuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditComposerImportParser$parseImport$2$1(this.this$0, this.$activity, this.$intent, this.$continuation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:17|163|18|165|19|(1:21)(1:26)|(2:172|170)(3:169|30|(1:32)(5:33|8|(0)|173|(1:15)))) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00d5, code lost:
    
        r16 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00d8, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r16, "c.s.a.u.aw.so.edi.edi15", "canfas1imp1", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        X.C1G59.LJIILIIL(X.C433190Gry.LIZIZ, r16.getMessage());
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x035a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0154 -> B:8:0x0050). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r31) {
        /*
            Method dump skipped, instructions count: 1238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.edit.EditComposerImportParser$parseImport$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
