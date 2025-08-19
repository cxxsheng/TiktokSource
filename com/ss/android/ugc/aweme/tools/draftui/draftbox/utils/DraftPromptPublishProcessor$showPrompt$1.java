package com.ss.android.ugc.aweme.tools.draftui.draftbox.utils;

import X.C2317371Fga;
import X.C426070GgU;
import X.InterfaceC2285111EPq;
import android.app.Activity;
import android.view.View;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.popupNotice.NoticeExtra;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBizProxy;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.utils.DraftBoxPromptShowConfig;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS158S1100000_33;
import kotlin.jvm.internal.ALambdaS28S0102000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.draftbox.utils.DraftPromptPublishProcessor$showPrompt$1", f = "DraftPromptPublishProcessor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class DraftPromptPublishProcessor$showPrompt$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ float $curDraftSize;
    public final /* synthetic */ int $size;
    public final /* synthetic */ int $style;
    public final /* synthetic */ String $title;
    public int label;
    public final /* synthetic */ C426070GgU this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftPromptPublishProcessor$showPrompt$1(C426070GgU c426070GgU, Activity activity, int i, float f, int i2, String str, Continuation<? super DraftPromptPublishProcessor$showPrompt$1> continuation) {
        super(2, continuation);
        this.this$0 = c426070GgU;
        this.$activity = activity;
        this.$size = i;
        this.$curDraftSize = f;
        this.$style = i2;
        this.$title = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DraftPromptPublishProcessor$showPrompt$1(this.this$0, this.$activity, this.$size, this.$curDraftSize, this.$style, this.$title, continuation);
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
            String str = this.$title;
            final C426070GgU c426070GgU2 = this.this$0;
            int i = this.$size;
            int i2 = this.$style;
            DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(activity, creative_draft_release_space);
            builder.setYOffset(UtilityKotlinExtentionsKt.getDpInt(0));
            builder.setLeftTextAttrs(new ALambdaS158S1100000_33(str, activity2, 9));
            builder.setLimitLargeFontScale(true);
            builder.setRightIconAttrs(AFLambdaS358S0000000_6.get$arr$(297));
            View view = new View(activity2);
            view.setVisibility(8);
            builder.setLeftView(view);
            builder.setEnableAutoDismiss(false);
            builder.setCallback(new InterfaceC2285111EPq() { // from class: X.0GgW
                @Override // X.InterfaceC2285111EPq
                public final void LIZ(DuxPopupNotice obj2) {
                    Intrinsics.checkNotNullParameter(obj2, "obj");
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZIZ(DuxPopupNotice obj2) {
                    Intrinsics.checkNotNullParameter(obj2, "obj");
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZLLL(DuxPopupNotice obj2) {
                    Intrinsics.checkNotNullParameter(obj2, "obj");
                    c426070GgU2.LIZJ = false;
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZJ(DuxPopupNotice obj2) {
                    Intrinsics.checkNotNullParameter(obj2, "obj");
                    if (!c426070GgU2.LIZJ) {
                        int iLIZLLL = ((C426100GgX) DraftBoxPromptShowConfig.LIZIZ.getValue()).LIZLLL();
                        Keva keva = C426110GgY.LIZIZ;
                        int i3 = keva.getInt(C426080GgV.LIZ(), 0) + 1;
                        if (i3 >= iLIZLLL) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(C426080GgV.LIZIZ());
                            sb.append("_no_click_hide_time");
                            keva.storeLong(StringBuilderCache.release(sb), System.currentTimeMillis());
                            keva.storeInt(C426080GgV.LIZ(), 0);
                            return;
                        }
                        keva.storeInt(C426080GgV.LIZ(), i3);
                    }
                }
            });
            builder.setRightAction(new ALambdaS28S0102000_9(c426070GgU2, i, i2, 3));
            builder.setLeftAction(new ALambdaS893S0100000_9(c426070GgU2, 754));
            c426070GgU.LIZIZ = builder.build();
            DuxPopupNotice duxPopupNotice2 = this.this$0.LIZIZ;
            if (duxPopupNotice2 != null) {
                duxPopupNotice2.show();
            }
            Lazy lazy = DraftMobUtils.LIZ;
            float f = 1000;
            DraftMobUtils.LJIJI(this.$size, this.this$0.LIZLLL, MathKt__MathJVMKt.roundToInt((this.$curDraftSize / r5) * f) / 1000.0f, MathKt__MathJVMKt.roundToInt(this.$curDraftSize * f) / 1000.0f, MathKt__MathJVMKt.roundToInt((DeviceInfo.LJIIZILJ(C2317371Fga.LIZ) / 1.07374182E9f) * f) / 1000.0f, this.$style);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
