package com.ss.android.ugc.aweme.emoji.similaremoji;

import X.C0XNL;
import X.C1739000vFH;
import X.C1739040vFL;
import X.C1739530vG8;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.pop.PopHelper;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.shop.Author;
import com.ss.android.ugc.aweme.emoji.utils.EmojiColumnsHelper;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMEmojiMobOpt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes29.dex */
public final class SimilarEmojiContainer extends FrameLayout {
    public RecyclerView a;
    public PopHelper b;
    public EmojiDetailParams c;
    public boolean d;
    public int e;
    public int f;

    public final void LIZ() {
        this.e = -1;
        PopHelper popHelper = this.b;
        PopHelper popHelper2 = null;
        if (popHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("popHelper");
            popHelper = null;
        }
        if (popHelper.LJIILLIIL().isShowing()) {
            PopHelper popHelper3 = this.b;
            if (popHelper3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("popHelper");
            } else {
                popHelper2 = popHelper3;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(popHelper2.LJIILLIIL());
        }
    }

    public final void setSimilarEmojiCount(int i) {
        this.f = i;
    }

    public final void setLongClick(int i) {
        this.d = true;
        this.e = i;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.similaremoji.SimilarEmojiContainer", "com_ss_android_ugc_aweme_emoji_similaremoji_SimilarEmojiContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0017, code lost:
    
        if (r1 != 3) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00fa  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r20) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.emoji.similaremoji.SimilarEmojiContainer.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimilarEmojiContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = -1;
    }

    public final void LIZIZ(boolean z, View v, final SimilarEmojiStruct similarEmojiStruct, final int i, String enterMethod) {
        String str;
        long id;
        long resourcesId;
        String singleHeyCanId;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(similarEmojiStruct, "similarEmojiStruct");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (similarEmojiStruct.getSticker() == null) {
            return;
        }
        boolean z2 = false;
        int iLIZLLL = EmojiColumnsHelper.LIZLLL(0, 0);
        C1739040vFL c1739040vFL = new C1739040vFL();
        PopHelper popHelper = null;
        if (!ABIMEmojiMobOpt.LIZ()) {
            str = "similar";
        } else {
            EmojiDetailParams emojiDetailParams = this.c;
            if (emojiDetailParams == null) {
                Intrinsics.throwUninitializedPropertyAccessException("params");
                emojiDetailParams = null;
            }
            str = emojiDetailParams.LJIIL;
        }
        c1739040vFL.LIZ.LIZ = str;
        c1739040vFL.LIZ.LJJIFFI = "similar";
        EmojiDetailParams emojiDetailParams2 = this.c;
        if (emojiDetailParams2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            emojiDetailParams2 = null;
        }
        if (emojiDetailParams2.LIZLLL == 0) {
            z2 = true;
        }
        c1739040vFL.LIZ.LIZIZ = z2;
        Lazy lazy = EmojiBusinessMobHelper.LIZ;
        EmojiDetailParams emojiDetailParams3 = this.c;
        if (emojiDetailParams3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            emojiDetailParams3 = null;
        }
        c1739040vFL.LIZ(EmojiBusinessMobHelper.LJJIII(Integer.valueOf(emojiDetailParams3.LIZJ)));
        c1739040vFL.LIZ.LIZLLL = enterMethod;
        EmojiDetailParams emojiDetailParams4 = this.c;
        if (emojiDetailParams4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            emojiDetailParams4 = null;
        }
        c1739040vFL.LIZ.LJIIIIZZ = emojiDetailParams4.LJJIJIL;
        EmojiDetailParams emojiDetailParams5 = this.c;
        if (emojiDetailParams5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            emojiDetailParams5 = null;
        }
        c1739040vFL.LIZ.LJIIJ = emojiDetailParams5.LJIIJ;
        Emoji sticker = similarEmojiStruct.getSticker();
        if (sticker != null && (singleHeyCanId = sticker.getSingleHeyCanId()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(singleHeyCanId)) != null) {
            id = longOrNull.longValue();
        } else {
            Emoji sticker2 = similarEmojiStruct.getSticker();
            if (sticker2 != null) {
                id = sticker2.getId();
            } else {
                id = 0;
            }
        }
        c1739040vFL.LIZ.LJIILIIL = id;
        Emoji sticker3 = similarEmojiStruct.getSticker();
        if (sticker3 != null) {
            resourcesId = sticker3.getResourcesId();
        } else {
            resourcesId = -1;
        }
        C1739000vFH c1739000vFH = c1739040vFL.LIZ;
        c1739000vFH.LJIILJJIL = resourcesId;
        BaseEmoji baseEmoji = new BaseEmoji();
        baseEmoji.LIZLLL = similarEmojiStruct.getSticker();
        C1739530vG8 c1739530vG8 = new C1739530vG8(v, baseEmoji, c1739000vFH, -1);
        c1739530vG8.LJ = i % iLIZLLL;
        c1739530vG8.LJIIIIZZ = new Function2<BaseEmoji, Author, Unit>() { // from class: com.ss.android.ugc.aweme.emoji.similaremoji.SimilarEmojiContainer$showSimilarEmojiPreview$emojiPopParams$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(BaseEmoji baseEmoji2, Author author) {
                BaseEmoji baseEmoji3 = baseEmoji2;
                Author author2 = author;
                Intrinsics.checkNotNullParameter(baseEmoji3, "baseEmoji");
                EmojiDetailParams emojiDetailParams6 = this.this$0.c;
                EmojiDetailParams emojiDetailParams7 = null;
                if (emojiDetailParams6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("params");
                    emojiDetailParams6 = null;
                }
                Function5<? super BaseEmoji, ? super Author, ? super Long, ? super Integer, ? super String, Unit> function5 = emojiDetailParams6.LJJII;
                if (function5 != null) {
                    EmojiDetailParams emojiDetailParams8 = this.this$0.c;
                    if (emojiDetailParams8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("params");
                    } else {
                        emojiDetailParams7 = emojiDetailParams8;
                    }
                    function5.invoke(baseEmoji3, author2, Long.valueOf(emojiDetailParams7.LJFF), Integer.valueOf(i), similarEmojiStruct.getLogPb());
                }
                return Unit.INSTANCE;
            }
        };
        c1739530vG8.LJII = !z;
        c1739530vG8.LJIIIZ = similarEmojiStruct.getAuthor();
        c1739530vG8.LJIIJ = true;
        c1739530vG8.LJIIJJI = true;
        c1739530vG8.LJIILIIL = "long_press_similar_emoji";
        PopHelper popHelper2 = this.b;
        if (popHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("popHelper");
        } else {
            popHelper = popHelper2;
        }
        popHelper.LIZ(c1739530vG8);
    }
}
