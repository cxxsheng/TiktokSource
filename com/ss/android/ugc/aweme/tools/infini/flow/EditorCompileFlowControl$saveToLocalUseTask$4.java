package com.ss.android.ugc.aweme.tools.infini.flow;

import X.C679720Qed;
import X.C679730Qee;
import bytekn.foundation.logger.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.ugc.aweme.creative.SaveLocalModel;
import java.io.Serializable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.flow.EditorCompileFlowControl$saveToLocalUseTask$4", f = "EditorCompileFlowControl.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class EditorCompileFlowControl$saveToLocalUseTask$4 extends SuspendLambda implements Function3<FlowCollector<? super Boolean>, Throwable, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Serializable $actionParams;
    public final /* synthetic */ String $bizTag;
    public final /* synthetic */ IFlowResultCallback $callback;
    public final /* synthetic */ C679730Qee $saveLocalParams;
    public final /* synthetic */ boolean $useDraftDirFilePath;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C679720Qed this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditorCompileFlowControl$saveToLocalUseTask$4(C679730Qee c679730Qee, IFlowResultCallback iFlowResultCallback, C679720Qed c679720Qed, String str, boolean z, Serializable serializable, Continuation<? super EditorCompileFlowControl$saveToLocalUseTask$4> continuation) {
        super(3, continuation);
        this.$saveLocalParams = c679730Qee;
        this.$callback = iFlowResultCallback;
        this.this$0 = c679720Qed;
        this.$bizTag = str;
        this.$useDraftDirFilePath = z;
        this.$actionParams = serializable;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super Boolean> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        EditorCompileFlowControl$saveToLocalUseTask$4 editorCompileFlowControl$saveToLocalUseTask$4 = new EditorCompileFlowControl$saveToLocalUseTask$4(this.$saveLocalParams, this.$callback, this.this$0, this.$bizTag, this.$useDraftDirFilePath, this.$actionParams, continuation);
        editorCompileFlowControl$saveToLocalUseTask$4.L$0 = th;
        return editorCompileFlowControl$saveToLocalUseTask$4.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.flo.EditorCompileFlowControl$saveToLocalUseTask$4", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            IFlowResultCallback iFlowResultCallback = this.$callback;
            String shootWay = this.$saveLocalParams.LIZIZ.getEditReportModel().getShootWay();
            this.this$0.getClass();
            FlowPage flowPage = FlowPage.EDITOR;
            this.this$0.getClass();
            IFlowResultCallback.DefaultImpls.onResult$default(iFlowResultCallback, shootWay, flowPage, "EditorCompileFlowControl", false, -1, null, null, 64, null);
        }
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            Throwable th2 = (Throwable) this.L$0;
            Log.INSTANCE.d("ch.kb", "onCompletion start");
            SaveLocalModel saveLocalModel = this.$saveLocalParams.LIZIZ.getSaveLocalModel();
            Intrinsics.checkNotNull(saveLocalModel);
            if (th2 != null) {
                z = true;
            } else {
                z = false;
            }
            saveLocalModel.setSaveDraftPreCheckFail(z);
            if (th2 != null && StringsKt__StringsJVMKt.equals$default(th2.getMessage(), "prepare", false, 2, null)) {
                IFlowResultCallback iFlowResultCallback2 = this.$callback;
                String shootWay2 = this.$saveLocalParams.LIZIZ.getEditReportModel().getShootWay();
                this.this$0.getClass();
                FlowPage flowPage2 = FlowPage.EDITOR;
                this.this$0.getClass();
                IFlowResultCallback.DefaultImpls.onResult$default(iFlowResultCallback2, shootWay2, flowPage2, "EditorCompileFlowControl", false, -1, null, null, 64, null);
                return Unit.INSTANCE;
            }
            C679720Qed c679720Qed = this.this$0;
            Intrinsics.checkNotNull(this.$bizTag);
            CreationData creationData = this.$saveLocalParams.LIZIZ;
            boolean z2 = this.$useDraftDirFilePath;
            Serializable serializable = this.$actionParams;
            IFlowResultCallback iFlowResultCallback3 = this.$callback;
            this.label = 1;
            if (c679720Qed.LIZ(creationData, z2, serializable, iFlowResultCallback3, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
