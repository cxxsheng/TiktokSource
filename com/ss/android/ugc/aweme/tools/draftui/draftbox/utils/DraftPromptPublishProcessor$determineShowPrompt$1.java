package com.ss.android.ugc.aweme.tools.draftui.draftbox.utils;

import X.C2317371Fga;
import X.C426070GgU;
import X.InterfaceC2285111EPq;
import android.app.Activity;
import android.view.View;
import androidx.core.content.res.ResourcesCompat;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.popupNotice.NoticeExtra;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBizProxy;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.draftbox.utils.DraftPromptPublishProcessor$determineShowPrompt$1", f = "DraftPromptPublishProcessor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class DraftPromptPublishProcessor$determineShowPrompt$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ int $deviceFreeSpace;
    public final /* synthetic */ float $draftSpace;
    public final /* synthetic */ String $draftSpaceStr;
    public int label;
    public final /* synthetic */ C426070GgU this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftPromptPublishProcessor$determineShowPrompt$1(C426070GgU c426070GgU, Activity activity, float f, int i, String str, Continuation<? super DraftPromptPublishProcessor$determineShowPrompt$1> continuation) {
        super(2, continuation);
        this.this$0 = c426070GgU;
        this.$activity = activity;
        this.$draftSpace = f;
        this.$deviceFreeSpace = i;
        this.$draftSpaceStr = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DraftPromptPublishProcessor$determineShowPrompt$1(this.this$0, this.$activity, this.$draftSpace, this.$deviceFreeSpace, this.$draftSpaceStr, continuation);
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
            DuxPopupNotice duxPopupNotice = this.this$0.LIZIZ;
            if (duxPopupNotice != null) {
                duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
            }
            C426070GgU c426070GgU = this.this$0;
            DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
            Activity activity = this.$activity;
            NoticeExtra creative_draft_release_space = NoticeBizProxy.INSTANCE.getCREATIVE_DRAFT_RELEASE_SPACE();
            Activity activity2 = this.$activity;
            int i = this.$deviceFreeSpace;
            String str = this.$draftSpaceStr;
            C426070GgU c426070GgU2 = this.this$0;
            DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(activity, creative_draft_release_space);
            String string = activity2.getString(R.string.__res_0x7f11267e);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str2 = String.format(string, Arrays.copyOf(new Object[]{Boxing.boxInt(i), str}, 2));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            builder.setLeftTitle(str2);
            builder.setRightIcon(ResourcesCompat.getDrawable(activity2.getResources(), R.drawable.__res_0x7f0832d6, null));
            View view = new View(activity2);
            view.setVisibility(8);
            builder.setLeftView(view);
            builder.setEnableAutoDismiss(false);
            builder.setCallback(new InterfaceC2285111EPq() { // from class: X.0ezg
                @Override // X.InterfaceC2285111EPq
                public final void LIZJ(DuxPopupNotice obj2) {
                    Intrinsics.checkNotNullParameter(obj2, "obj");
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZLLL(DuxPopupNotice obj2) {
                    Intrinsics.checkNotNullParameter(obj2, "obj");
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZ(DuxPopupNotice obj2) {
                    Intrinsics.checkNotNullParameter(obj2, "obj");
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZIZ(DuxPopupNotice obj2) {
                    Intrinsics.checkNotNullParameter(obj2, "obj");
                }
            });
            builder.setRightAction(new ALambdaS893S0100000_9(c426070GgU2, 753));
            c426070GgU.LIZIZ = builder.build();
            DuxPopupNotice duxPopupNotice2 = this.this$0.LIZIZ;
            if (duxPopupNotice2 != null) {
                duxPopupNotice2.show();
            }
            Lazy lazy = DraftMobUtils.LIZ;
            float f = 1000;
            DraftMobUtils.LJIJI(C426070GgU.LJFF.size(), this.this$0.LIZLLL, MathKt__MathJVMKt.roundToInt((this.$draftSpace / r2.size()) * f) / 1000.0f, MathKt__MathJVMKt.roundToInt(this.$draftSpace * f) / 1000.0f, MathKt__MathJVMKt.roundToInt((DeviceInfo.LJIIZILJ(C2317371Fga.LIZ) / 1.07374182E9f) * f) / 1000.0f, 0);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
