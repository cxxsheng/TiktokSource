package com.ss.android.ugc.aweme.tools.infini.quicksave;

import X.C679730Qee;
import X.InterfaceC741680SwN;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.port.internal.InfiniSaveLocalType;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.ugc.aweme.creative.SaveLocalModel;
import java.util.List;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.quicksave.InfiniQuickSaveComponent$saveToLocalUseTask$4", f = "InfiniQuickSaveComponent.kt", i = {}, l = {1074}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class InfiniQuickSaveComponent$saveToLocalUseTask$4 extends SuspendLambda implements Function3<FlowCollector<? super Boolean>, Throwable, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $bizTag;
    public final /* synthetic */ C679730Qee $saveLocalParams;
    public final /* synthetic */ long $startEditActivityTime;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ InfiniQuickSaveComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniQuickSaveComponent$saveToLocalUseTask$4(C679730Qee c679730Qee, InfiniQuickSaveComponent infiniQuickSaveComponent, String str, long j, Continuation<? super InfiniQuickSaveComponent$saveToLocalUseTask$4> continuation) {
        super(3, continuation);
        this.$saveLocalParams = c679730Qee;
        this.this$0 = infiniQuickSaveComponent;
        this.$bizTag = str;
        this.$startEditActivityTime = j;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super Boolean> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        InfiniQuickSaveComponent$saveToLocalUseTask$4 infiniQuickSaveComponent$saveToLocalUseTask$4 = new InfiniQuickSaveComponent$saveToLocalUseTask$4(this.$saveLocalParams, this.this$0, this.$bizTag, this.$startEditActivityTime, continuation);
        infiniQuickSaveComponent$saveToLocalUseTask$4.L$0 = th;
        return infiniQuickSaveComponent$saveToLocalUseTask$4.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.quicksave.InfiniQuickSaveComponent$saveToLocalUseTask$4", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            InfiniQuickSaveComponent infiniQuickSaveComponent = this.this$0;
            String str = this.$bizTag;
            Intrinsics.checkNotNull(str);
            infiniQuickSaveComponent.z0(this.$startEditActivityTime, str);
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
            SaveLocalModel saveLocalModel = this.$saveLocalParams.LIZIZ.getSaveLocalModel();
            Intrinsics.checkNotNull(saveLocalModel);
            if (th2 != null) {
                z = true;
            } else {
                z = false;
            }
            saveLocalModel.setSaveDraftPreCheckFail(z);
            if (th2 != null && StringsKt__StringsJVMKt.equals$default(th2.getMessage(), "prepare", false, 2, null)) {
                InfiniQuickSaveComponent infiniQuickSaveComponent2 = this.this$0;
                String str2 = this.$bizTag;
                Intrinsics.checkNotNull(str2);
                infiniQuickSaveComponent2.z0(this.$startEditActivityTime, str2);
                return Unit.INSTANCE;
            }
            InfiniQuickSaveComponent infiniQuickSaveComponent3 = this.this$0;
            String str3 = this.$bizTag;
            Intrinsics.checkNotNull(str3);
            C679730Qee c679730Qee = this.$saveLocalParams;
            CreationData creationData = c679730Qee.LIZIZ;
            List<InterfaceC741680SwN> list = c679730Qee.LIZJ;
            InfiniSaveLocalType infiniSaveLocalType = c679730Qee.LIZLLL;
            boolean z2 = c679730Qee.LJI;
            this.label = 1;
            if (infiniQuickSaveComponent3.t0(str3, creationData, list, infiniSaveLocalType, z2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
