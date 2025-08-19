package com.ss.android.ugc.aweme.tools.draftui.draftbox.utils;

import X.C426070GgU;
import X.InterfaceC2285111EPq;
import android.app.Activity;
import android.view.View;
import androidx.core.content.res.ResourcesCompat;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.popupNotice.NoticeExtra;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBizProxy;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.draftbox.utils.DraftPromptPublishProcessor$showReleasePrompt$1", f = "DraftPromptPublishProcessor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class DraftPromptPublishProcessor$showReleasePrompt$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ List<BriefAwemeDraft> $drafts;
    public int label;
    public final /* synthetic */ C426070GgU this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DraftPromptPublishProcessor$showReleasePrompt$1(C426070GgU c426070GgU, List<? extends BriefAwemeDraft> list, Activity activity, Continuation<? super DraftPromptPublishProcessor$showReleasePrompt$1> continuation) {
        super(2, continuation);
        this.this$0 = c426070GgU;
        this.$drafts = list;
        this.$activity = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DraftPromptPublishProcessor$showReleasePrompt$1(this.this$0, this.$drafts, this.$activity, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String string;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            DuxPopupNotice duxPopupNotice = this.this$0.LIZIZ;
            if (duxPopupNotice != null) {
                duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
            }
            Iterator<T> it = this.$drafts.iterator();
            long jLIZJ = 0;
            while (it.hasNext()) {
                jLIZJ += ((BriefAwemeDraft) it.next()).LIZJ();
            }
            C426070GgU c426070GgU = this.this$0;
            DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
            Activity activity = this.$activity;
            NoticeExtra creative_draft_release_space = NoticeBizProxy.INSTANCE.getCREATIVE_DRAFT_RELEASE_SPACE();
            Activity activity2 = this.$activity;
            C426070GgU c426070GgU2 = this.this$0;
            DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(activity, creative_draft_release_space);
            String string2 = activity2.getString(R.string.__res_0x7f11267f);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            Object[] objArr = new Object[1];
            double d = jLIZJ;
            if (d < 1048576.0d) {
                string = activity2.getString(R.string.__res_0x7f117f1d, Double.valueOf(d / 1024.0d));
                Intrinsics.checkNotNull(string);
            } else {
                string = activity2.getString(R.string.__res_0x7f117f1e, Double.valueOf(d / 1048576.0d));
                Intrinsics.checkNotNull(string);
            }
            objArr[0] = string;
            String str = String.format(string2, Arrays.copyOf(objArr, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            builder.setLeftTitle(str);
            builder.setRightIcon(ResourcesCompat.getDrawable(activity2.getResources(), R.drawable.__res_0x7f0832d6, null));
            View view = new View(activity2);
            view.setVisibility(8);
            builder.setLeftView(view);
            builder.setEnableAutoDismiss(false);
            builder.setCallback(new InterfaceC2285111EPq() { // from class: X.0ezf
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
            builder.setRightAction(new ALambdaS893S0100000_9(c426070GgU2, 755));
            c426070GgU.LIZIZ = builder.build();
            DuxPopupNotice duxPopupNotice2 = this.this$0.LIZIZ;
            if (duxPopupNotice2 != null) {
                duxPopupNotice2.show();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
