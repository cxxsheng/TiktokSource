package com.ss.android.ugc.aweme.emoji.emoticonpanel.pop;

import X.C1739000vFH;
import X.C1739530vG8;
import X.C1740660vHx;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS21S0400000_34;
import Y.ACListenerS37S0200000_24;
import Y.ACListenerS3S0300100_34;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.aiemoji.AIEmojiModel;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.utils.EmojiColumnsHelper;
import com.ss.android.ugc.aweme.emoji.utils.TouchAnimationUtils;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.views.RoundShadowLayout;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes29.dex */
public final class BigEmojiPopHelper {
    public final Context LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public long LJIILJJIL;
    public boolean LJIILL;
    public final int LJIILLIIL;
    public int LJIIZILJ;
    public final Lazy LJIJ;

    public final ImageView LJFF() {
        Object value = this.LJIIL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    public final DmtTextView LJI() {
        Object value = this.LJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    public final DmtTextView LJII() {
        Object value = this.LJIIIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    public final DmtTextView LJIIIIZZ() {
        Object value = this.LJIIJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    public final DmtTextView LJIIIZ() {
        Object value = this.LJII.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    public final DmtTextView LJIIJ() {
        Object value = this.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    public final C1740660vHx LJIIJJI() {
        return (C1740660vHx) this.LJIJ.getValue();
    }

    public final View LJIIL() {
        Object value = this.LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final View LJIILJJIL() {
        Object value = this.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final RoundShadowLayout LJIILL() {
        Object value = this.LJIILIIL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RoundShadowLayout) value;
    }

    public final int LJIILIIL() {
        float fDip2Px;
        int iDip2Px = (int) UIUtils.dip2Px(this.LIZ, 170.0f);
        if (LJIIJ().getVisibility() == 0) {
            fDip2Px = UIUtils.dip2Px(this.LIZ, 34.0f);
        } else {
            fDip2Px = UIUtils.dip2Px(this.LIZ, 12.0f);
        }
        int i = iDip2Px + ((int) fDip2Px);
        if (LJIIL().getVisibility() == 0) {
            return i + ((int) UIUtils.dip2Px(this.LIZ, 40.0f));
        }
        return i;
    }

    public final void LIZLLL(BaseEmoji baseEmoji) {
        LJIIL().setVisibility(0);
        LJI().setVisibility(0);
        LJI().setText(this.LIZ.getString(R.string.__res_0x7f112aff));
        TouchAnimationUtils.alphaAnimation(LJI());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJI(), new ACListenerS18S0200000_4(this, baseEmoji, 119));
    }

    public final void LIZ(BaseEmoji baseEmoji) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        String displayName;
        Emoji detailEmoji = baseEmoji.getDetailEmoji();
        String displayName2 = null;
        if (detailEmoji != null && (displayName = detailEmoji.getDisplayName()) != null && displayName.length() != 0) {
            AIEmojiModel aIEmojiModel = AIEmojiModel.LIZ;
            if (!AIEmojiModel.LJ(baseEmoji.getDetailEmoji())) {
                LJIIJ().setVisibility(0);
                DmtTextView dmtTextViewLJIIJ = LJIIJ();
                Emoji detailEmoji2 = baseEmoji.getDetailEmoji();
                if (detailEmoji2 != null) {
                    displayName2 = detailEmoji2.getDisplayName();
                }
                dmtTextViewLJIIJ.setText(displayName2);
                return;
            }
        }
        Object value = this.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ViewGroup.LayoutParams layoutParams = ((View) value).getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) == null) {
            return;
        }
        marginLayoutParams.bottomMargin = (int) UIUtils.dip2Px(this.LIZ, 12.0f);
    }

    public BigEmojiPopHelper(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 48));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 45));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 44));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 47));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 42));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 37));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 43));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 40));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 39));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 41));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 38));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 36));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 49));
        this.LJIILJJIL = -1L;
        this.LJIILLIIL = (int) UIUtils.dip2Px(context, 174.0f);
        this.LJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 46));
    }

    public final int LJ(C1739530vG8 c1739530vG8) {
        int iLIZLLL = c1739530vG8.LJFF;
        if (iLIZLLL == 0) {
            if (c1739530vG8.LIZLLL == 8) {
                iLIZLLL = EmojiColumnsHelper.LJ(0, 0);
            } else {
                iLIZLLL = EmojiColumnsHelper.LIZLLL(0, 0);
            }
        }
        int iDip2Px = (int) UIUtils.dip2Px(this.LIZ, 20.0f);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("columns = ");
        sb.append(iLIZLLL);
        IMLog.LIZIZ("BigEmojiPopHelper", StringBuilderCache.release(sb));
        int i = c1739530vG8.LJ;
        if (i == 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("params.position = ");
            sb2.append(c1739530vG8.LJ);
            IMLog.LIZIZ("BigEmojiPopHelper", StringBuilderCache.release(sb2));
            return (c1739530vG8.LIZ.getWidth() - iDip2Px) / 2;
        }
        if (i == iLIZLLL - 1) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("params.position = ");
            sb3.append(c1739530vG8.LJ);
            IMLog.LIZIZ("BigEmojiPopHelper", StringBuilderCache.release(sb3));
            return (this.LJIILLIIL - iDip2Px) - ((c1739530vG8.LIZ.getWidth() - iDip2Px) / 2);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("params.position = ");
        sb4.append(c1739530vG8.LJ);
        IMLog.LIZIZ("BigEmojiPopHelper", StringBuilderCache.release(sb4));
        return (this.LJIILLIIL - iDip2Px) / 2;
    }

    public final void LIZJ(C1739530vG8 c1739530vG8) {
        LJIIL().setVisibility(8);
        int i = c1739530vG8.LIZLLL;
        if (i == 4) {
            LJI().setText(this.LIZ.getString(R.string.__res_0x7f112ac6));
            DmtTextView dmtTextViewLJI = LJI();
            BaseEmoji baseEmoji = c1739530vG8.LIZIZ;
            C1739000vFH c1739000vFH = c1739530vG8.LIZJ;
            LJIIL().setVisibility(0);
            dmtTextViewLJI.setVisibility(0);
            TouchAnimationUtils.alphaAnimation(dmtTextViewLJI);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewLJI, new ACListenerS21S0400000_34(baseEmoji, c1739000vFH, this, c1739530vG8, 0));
            return;
        }
        if (i == 3) {
            LIZLLL(c1739530vG8.LIZIZ);
            return;
        }
        if (i == 10) {
            Emoji detailEmoji = c1739530vG8.LIZIZ.getDetailEmoji();
            if (detailEmoji != null && detailEmoji.getStickerType() == 23) {
                return;
            }
            Emoji detailEmoji2 = c1739530vG8.LIZIZ.getDetailEmoji();
            if (detailEmoji2 != null && detailEmoji2.getStickerType() == 18) {
                LIZLLL(c1739530vG8.LIZIZ);
                return;
            }
            Emoji detailEmoji3 = c1739530vG8.LIZIZ.getDetailEmoji();
            if (detailEmoji3 == null) {
                return;
            }
            LIZIZ(detailEmoji3.getResourcesId(), LJI(), c1739530vG8.LIZJ, c1739530vG8.LJI);
            return;
        }
        if (c1739530vG8.LJIIL) {
            Object value = this.LJIIIIZZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((View) value).setVisibility(0);
            LJII().setText(this.LIZ.getString(R.string.__res_0x7f112b16));
            DmtTextView dmtTextViewLJII = LJII();
            BaseEmoji baseEmoji2 = c1739530vG8.LIZIZ;
            C1739000vFH c1739000vFH2 = c1739530vG8.LIZJ;
            LJIIL().setVisibility(0);
            dmtTextViewLJII.setVisibility(0);
            TouchAnimationUtils.alphaAnimation(dmtTextViewLJII);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewLJII, new ACListenerS21S0400000_34(baseEmoji2, c1739000vFH2, this, c1739530vG8, 0));
            Emoji detailEmoji4 = c1739530vG8.LIZIZ.getDetailEmoji();
            if (detailEmoji4 == null) {
                return;
            }
            LIZIZ(detailEmoji4.getResourcesId(), LJIIIIZZ(), c1739530vG8.LIZJ, c1739530vG8.LJI);
            return;
        }
        if (!c1739530vG8.LJIIJJI) {
            return;
        }
        if (c1739530vG8.LJII) {
            Object value2 = this.LJIIIIZZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ((View) value2).setVisibility(0);
            LJII().setText(this.LIZ.getString(R.string.__res_0x7f112b16));
            DmtTextView dmtTextViewLJII2 = LJII();
            BaseEmoji baseEmoji3 = c1739530vG8.LIZIZ;
            C1739000vFH c1739000vFH3 = c1739530vG8.LIZJ;
            LJIIL().setVisibility(0);
            dmtTextViewLJII2.setVisibility(0);
            TouchAnimationUtils.alphaAnimation(dmtTextViewLJII2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewLJII2, new ACListenerS21S0400000_34(baseEmoji3, c1739000vFH3, this, c1739530vG8, 0));
            LJIIIIZZ().setText(this.LIZ.getString(R.string.__res_0x7f112b0e));
            DmtTextView dmtTextViewLJIIIIZZ = LJIIIIZZ();
            dmtTextViewLJIIIIZZ.setVisibility(0);
            dmtTextViewLJIIIIZZ.setText(this.LIZ.getString(R.string.__res_0x7f112b0e));
            TouchAnimationUtils.alphaAnimation(dmtTextViewLJIIIIZZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewLJIIIIZZ, new ACListenerS37S0200000_24(this, c1739530vG8, 31));
            return;
        }
        LJI().setVisibility(0);
        LJI().setText(this.LIZ.getString(R.string.__res_0x7f112ac6));
        DmtTextView dmtTextViewLJI2 = LJI();
        BaseEmoji baseEmoji4 = c1739530vG8.LIZIZ;
        C1739000vFH c1739000vFH4 = c1739530vG8.LIZJ;
        LJIIL().setVisibility(0);
        dmtTextViewLJI2.setVisibility(0);
        TouchAnimationUtils.alphaAnimation(dmtTextViewLJI2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewLJI2, new ACListenerS21S0400000_34(baseEmoji4, c1739000vFH4, this, c1739530vG8, 0));
    }

    public final void LJIILLIIL(int i, int i2) {
        ImageView imageViewLJFF = LJFF();
        ViewGroup.LayoutParams layoutParams = imageViewLJFF.getLayoutParams();
        layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageViewLJFF, layoutParams);
    }

    public final void LIZIZ(long j, DmtTextView dmtTextView, C1739000vFH c1739000vFH, EmojiChooseParams emojiChooseParams) {
        LJIIL().setVisibility(0);
        dmtTextView.setVisibility(0);
        dmtTextView.setText(this.LIZ.getString(R.string.__res_0x7f112b1d));
        TouchAnimationUtils.alphaAnimation(dmtTextView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS3S0300100_34(this, j, emojiChooseParams, c1739000vFH, 0));
    }
}
