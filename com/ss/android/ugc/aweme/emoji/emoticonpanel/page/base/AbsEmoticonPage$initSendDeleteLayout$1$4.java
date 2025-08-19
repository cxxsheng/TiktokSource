package com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base;

import X.C1740240vHH;
import X.C960920b0J;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage$initSendDeleteLayout$1$4", f = "AbsEmoticonPage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes29.dex */
public final class AbsEmoticonPage$initSendDeleteLayout$1$4 extends SuspendLambda implements Function2<C960920b0J, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1740240vHH $this_run;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsEmoticonPage$initSendDeleteLayout$1$4(C1740240vHH c1740240vHH, Continuation<? super AbsEmoticonPage$initSendDeleteLayout$1$4> continuation) {
        super(2, continuation);
        this.$this_run = c1740240vHH;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AbsEmoticonPage$initSendDeleteLayout$1$4 absEmoticonPage$initSendDeleteLayout$1$4 = new AbsEmoticonPage$initSendDeleteLayout$1$4(this.$this_run, continuation);
        absEmoticonPage$initSendDeleteLayout$1$4.L$0 = obj;
        return absEmoticonPage$initSendDeleteLayout$1$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C960920b0J c960920b0J, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c960920b0J, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        ConstraintLayout.LayoutParams layoutParams;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C960920b0J c960920b0J = (C960920b0J) this.L$0;
            C1740240vHH c1740240vHH = this.$this_run;
            if (c960920b0J.LIZ) {
                c1740240vHH.LIZ.setBackgroundColor(0);
                View view = c1740240vHH.LJII;
                if (view != null) {
                    view.setVisibility(c1740240vHH.LJ.getVisibility());
                }
                View view2 = c1740240vHH.LJIIIIZZ;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                View view3 = c1740240vHH.LIZLLL;
                ViewGroup.LayoutParams layoutParams2 = null;
                if (view3 != null) {
                    layoutParams2 = view3.getLayoutParams();
                }
                if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
                    layoutParams.bottomToBottom = R.id.xrz;
                }
                View view4 = c1740240vHH.LIZLLL;
                if (view4 != null) {
                    view4.setVisibility(0);
                }
            } else {
                EmojiChooseParams emojiChooseParams = c1740240vHH.LIZIZ;
                Integer num = emojiChooseParams.customSendDeleteBGRes;
                if (num != null) {
                    ViewGroup viewGroup = c1740240vHH.LIZ;
                    Intrinsics.checkNotNull(num);
                    viewGroup.setBackgroundResource(num.intValue());
                } else {
                    ViewGroup viewGroup2 = c1740240vHH.LIZ;
                    if (emojiChooseParams.lightDarkMode && TiktokSkinHelper.isNightMode()) {
                        i = R.drawable.__res_0x7f081bf8;
                    } else {
                        i = R.drawable.__res_0x7f081bfa;
                    }
                    viewGroup2.setBackgroundResource(i);
                }
                View view5 = c1740240vHH.LJII;
                if (view5 != null) {
                    view5.setVisibility(8);
                }
                View view6 = c1740240vHH.LJIIIIZZ;
                if (view6 != null) {
                    view6.setVisibility(8);
                }
                View view7 = c1740240vHH.LIZLLL;
                view7.setVisibility(0);
                view7.setImportantForAccessibility(2);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
