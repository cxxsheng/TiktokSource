package com.ss.android.ugc.aweme.emoji.emoticonpanel.panel;

import X.C1844710xzm;
import X.C960920b0J;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.emojichoose.BgColorParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.views.SwipeControlledViewPager;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.PanelPager$observeEvent$1", f = "PanelPager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes29.dex */
public final class PanelPager$observeEvent$1 extends SuspendLambda implements Function2<C960920b0J, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ PanelPager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelPager$observeEvent$1(PanelPager panelPager, Continuation<? super PanelPager$observeEvent$1> continuation) {
        super(2, continuation);
        this.this$0 = panelPager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PanelPager$observeEvent$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C960920b0J c960920b0J, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c960920b0J, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int iIntValue;
        Drawable drawable;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            PanelPager panelPager = this.this$0;
            EmojiChooseParams emojiChooseParams = panelPager.LIZIZ.LIZIZ;
            if (emojiChooseParams.hasChatWallpaperSet) {
                panelPager.LIZLLL.setBackgroundColor(0);
            } else {
                SwipeControlledViewPager swipeControlledViewPager = panelPager.LIZLLL;
                Integer numBoxInt = null;
                if (emojiChooseParams.lightDarkMode && TiktokSkinHelper.isNightMode()) {
                    IIMInternalService.Companion.getClass();
                    if (C1844710xzm.LIZ().getExperimentService().LLIIII() && emojiChooseParams.canModifyDarkColor) {
                        drawable = new ColorDrawable(C1844710xzm.LIZ().getExperimentService().LLFZ());
                    } else {
                        BgColorParams bgColorParams = emojiChooseParams.customBgColor;
                        if (bgColorParams != null) {
                            numBoxInt = Boxing.boxInt(bgColorParams.getDark());
                        }
                        BgColorParams bgColorParams2 = emojiChooseParams.customBgColor;
                        if (bgColorParams2 != null && bgColorParams2.getNeedCustomDark() && numBoxInt != null) {
                            drawable = new ColorDrawable(numBoxInt.intValue());
                        } else {
                            drawable = ContextCompat.getDrawable(this.this$0.LIZLLL.getContext(), R.color.__res_0x7f060049);
                        }
                    }
                } else {
                    Context context = this.this$0.LIZLLL.getContext();
                    BgColorParams bgColorParams3 = emojiChooseParams.customBgColor;
                    if (bgColorParams3 != null) {
                        numBoxInt = Boxing.boxInt(bgColorParams3.getLight());
                    }
                    BgColorParams bgColorParams4 = emojiChooseParams.customBgColor;
                    if (bgColorParams4 != null && bgColorParams4.getNeedCustomLight() && numBoxInt != null) {
                        iIntValue = numBoxInt.intValue();
                    } else {
                        iIntValue = R.color.__res_0x7f060b87;
                    }
                    drawable = ContextCompat.getDrawable(context, iIntValue);
                }
                swipeControlledViewPager.setBackground(drawable);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
