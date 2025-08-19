package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import X.InterfaceC1241404mf;
import android.app.Activity;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.PopupToast;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene$showTemplateSelectLoading$1$loadingCoroutine$1", f = "NewInfiniSubtitleScene.kt", i = {0}, l = {657}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class NewInfiniSubtitleScene$showTemplateSelectLoading$1$loadingCoroutine$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $isFromChooseAudio;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ NewInfiniSubtitleScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewInfiniSubtitleScene$showTemplateSelectLoading$1$loadingCoroutine$1(NewInfiniSubtitleScene newInfiniSubtitleScene, boolean z, Continuation<? super NewInfiniSubtitleScene$showTemplateSelectLoading$1$loadingCoroutine$1> continuation) {
        super(2, continuation);
        this.this$0 = newInfiniSubtitleScene;
        this.$isFromChooseAudio = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NewInfiniSubtitleScene$showTemplateSelectLoading$1$loadingCoroutine$1 newInfiniSubtitleScene$showTemplateSelectLoading$1$loadingCoroutine$1 = new NewInfiniSubtitleScene$showTemplateSelectLoading$1$loadingCoroutine$1(this.this$0, this.$isFromChooseAudio, continuation);
        newInfiniSubtitleScene$showTemplateSelectLoading$1$loadingCoroutine$1.L$0 = obj;
        return newInfiniSubtitleScene$showTemplateSelectLoading$1$loadingCoroutine$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        String str;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            this.L$0 = coroutineScope;
            this.label = 1;
            if (DelayKt.delay(800L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (CoroutineScopeKt.isActive(coroutineScope)) {
            NewInfiniSubtitleScene newInfiniSubtitleScene = this.this$0;
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Activity activityRequireActivity = newInfiniSubtitleScene.requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            final NewInfiniSubtitleScene newInfiniSubtitleScene2 = this.this$0;
            InterfaceC1241404mf interfaceC1241404mf = new InterfaceC1241404mf() { // from class: X.0FTe
                @Override // X.InterfaceC1241404mf
                public final void LIZ(PopupToast toast) {
                    Intrinsics.checkNotNullParameter(toast, "toast");
                    NewInfiniSubtitleScene newInfiniSubtitleScene3 = newInfiniSubtitleScene2;
                    newInfiniSubtitleScene3.x2 = true;
                    newInfiniSubtitleScene3.LLJJL();
                }
            };
            if (this.$isFromChooseAudio) {
                str = "字幕模板下载中";
            } else {
                str = "字幕模板生成中";
            }
            newInfiniSubtitleScene.C = DuxToastV2.LJ(duxToastV2, activityRequireActivity, interfaceC1241404mf, true, true, str, 16);
        }
        return Unit.INSTANCE;
    }
}
