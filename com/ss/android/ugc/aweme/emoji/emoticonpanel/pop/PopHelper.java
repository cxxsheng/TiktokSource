package com.ss.android.ugc.aweme.emoji.emoticonpanel.pop;

import X.C1739000vFH;
import X.C1739530vG8;
import X.C1740050vGy;
import X.InterfaceC1739310vFm;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS21S0400000_34;
import Y.ACListenerS37S0200000_24;
import Y.ACListenerS3S0300100_34;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.aiemoji.AIEmojiModel;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.utils.TouchAnimationUtils;
import com.ss.android.ugc.aweme.views.RoundShadowLayout;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class PopHelper implements InterfaceC1739310vFm {
    public static final /* synthetic */ int LJIJ = 0;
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
    public final Lazy LJIIZILJ;

    public final ImageView LJI() {
        Object value = this.LJIIL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    public final DmtTextView LJII() {
        Object value = this.LJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    public final DmtTextView LJIIIIZZ() {
        Object value = this.LJIIIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    public final DmtTextView LJIIIZ() {
        Object value = this.LJIIJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    public final DmtTextView LJIIJ() {
        Object value = this.LJII.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    public final DmtTextView LJIIJJI() {
        Object value = this.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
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

    public final C1740050vGy LJIILLIIL() {
        return (C1740050vGy) this.LJIIZILJ.getValue();
    }

    public final int LJIILIIL() {
        float fDip2Px;
        int iDip2Px = (int) UIUtils.dip2Px(this.LIZ, 170.0f);
        if (LJIIJJI().getVisibility() == 0) {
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

    public final void LJ(BaseEmoji baseEmoji) {
        LJIIL().setVisibility(0);
        LJII().setVisibility(0);
        LJII().setText(this.LIZ.getString(R.string.__res_0x7f112aff));
        TouchAnimationUtils.alphaAnimation(LJII());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJII(), new ACListenerS18S0200000_4(this, baseEmoji, 120));
    }

    public final void LIZIZ(BaseEmoji baseEmoji) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        String displayName;
        Emoji detailEmoji = baseEmoji.getDetailEmoji();
        String displayName2 = null;
        if (detailEmoji != null && (displayName = detailEmoji.getDisplayName()) != null && displayName.length() != 0) {
            AIEmojiModel aIEmojiModel = AIEmojiModel.LIZ;
            if (!AIEmojiModel.LJ(baseEmoji.getDetailEmoji())) {
                LJIIJJI().setVisibility(0);
                DmtTextView dmtTextViewLJIIJJI = LJIIJJI();
                Emoji detailEmoji2 = baseEmoji.getDetailEmoji();
                if (detailEmoji2 != null) {
                    displayName2 = detailEmoji2.getDisplayName();
                }
                dmtTextViewLJIIJJI.setText(displayName2);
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

    public PopHelper(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 61));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 59));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 58));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 60));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 56));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 51));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 57));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 54));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 53));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 55));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 52));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 50));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 62));
        this.LJIILJJIL = -1L;
        this.LJIILLIIL = (int) UIUtils.dip2Px(context, 174.0f);
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 63));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int[] LJFF(X.C1739530vG8 r11) {
        /*
            Method dump skipped, instructions count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.emoji.emoticonpanel.pop.PopHelper.LJFF(X.0vG8):int[]");
    }

    public final void LIZLLL(C1739530vG8 c1739530vG8) {
        int i = c1739530vG8.LIZLLL;
        if (i == 25) {
            LJIIL().setVisibility(8);
            return;
        }
        if (i == 4) {
            LJII().setText(this.LIZ.getString(R.string.__res_0x7f112ac6));
            DmtTextView dmtTextViewLJII = LJII();
            BaseEmoji baseEmoji = c1739530vG8.LIZIZ;
            C1739000vFH c1739000vFH = c1739530vG8.LIZJ;
            LJIIL().setVisibility(0);
            dmtTextViewLJII.setVisibility(0);
            TouchAnimationUtils.alphaAnimation(dmtTextViewLJII);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewLJII, new ACListenerS21S0400000_34(baseEmoji, c1739000vFH, this, c1739530vG8, 1));
            return;
        }
        if (i == 3) {
            LJ(c1739530vG8.LIZIZ);
            return;
        }
        if (i == 10) {
            Emoji detailEmoji = c1739530vG8.LIZIZ.getDetailEmoji();
            if (detailEmoji != null && detailEmoji.getStickerType() == 18) {
                LJ(c1739530vG8.LIZIZ);
                return;
            }
            Emoji detailEmoji2 = c1739530vG8.LIZIZ.getDetailEmoji();
            if (detailEmoji2 == null) {
                return;
            }
            LIZJ(detailEmoji2.getResourcesId(), LJII(), c1739530vG8.LIZJ, c1739530vG8.LJI);
            return;
        }
        if (c1739530vG8.LJIIL) {
            Object value = this.LJIIIIZZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((View) value).setVisibility(0);
            LJIIIIZZ().setText(this.LIZ.getString(R.string.__res_0x7f112b16));
            DmtTextView dmtTextViewLJIIIIZZ = LJIIIIZZ();
            BaseEmoji baseEmoji2 = c1739530vG8.LIZIZ;
            C1739000vFH c1739000vFH2 = c1739530vG8.LIZJ;
            LJIIL().setVisibility(0);
            dmtTextViewLJIIIIZZ.setVisibility(0);
            TouchAnimationUtils.alphaAnimation(dmtTextViewLJIIIIZZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewLJIIIIZZ, new ACListenerS21S0400000_34(baseEmoji2, c1739000vFH2, this, c1739530vG8, 1));
            Emoji detailEmoji3 = c1739530vG8.LIZIZ.getDetailEmoji();
            if (detailEmoji3 == null) {
                return;
            }
            LIZJ(detailEmoji3.getResourcesId(), LJIIIZ(), c1739530vG8.LIZJ, c1739530vG8.LJI);
            return;
        }
        if (!c1739530vG8.LJIIJJI) {
            return;
        }
        if (c1739530vG8.LJII) {
            Object value2 = this.LJIIIIZZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ((View) value2).setVisibility(0);
            LJIIIIZZ().setText(this.LIZ.getString(R.string.__res_0x7f112b16));
            DmtTextView dmtTextViewLJIIIIZZ2 = LJIIIIZZ();
            BaseEmoji baseEmoji3 = c1739530vG8.LIZIZ;
            C1739000vFH c1739000vFH3 = c1739530vG8.LIZJ;
            LJIIL().setVisibility(0);
            dmtTextViewLJIIIIZZ2.setVisibility(0);
            TouchAnimationUtils.alphaAnimation(dmtTextViewLJIIIIZZ2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewLJIIIIZZ2, new ACListenerS21S0400000_34(baseEmoji3, c1739000vFH3, this, c1739530vG8, 1));
            LJIIIZ().setText(this.LIZ.getString(R.string.__res_0x7f112b0e));
            DmtTextView dmtTextViewLJIIIZ = LJIIIZ();
            dmtTextViewLJIIIZ.setVisibility(0);
            dmtTextViewLJIIIZ.setText(this.LIZ.getString(R.string.__res_0x7f112b0e));
            TouchAnimationUtils.alphaAnimation(dmtTextViewLJIIIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewLJIIIZ, new ACListenerS37S0200000_24(this, c1739530vG8, 32));
            return;
        }
        LJII().setVisibility(0);
        LJII().setText(this.LIZ.getString(R.string.__res_0x7f112ac6));
        DmtTextView dmtTextViewLJII2 = LJII();
        BaseEmoji baseEmoji4 = c1739530vG8.LIZIZ;
        C1739000vFH c1739000vFH4 = c1739530vG8.LIZJ;
        LJIIL().setVisibility(0);
        dmtTextViewLJII2.setVisibility(0);
        TouchAnimationUtils.alphaAnimation(dmtTextViewLJII2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewLJII2, new ACListenerS21S0400000_34(baseEmoji4, c1739000vFH4, this, c1739530vG8, 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02e5  */
    @Override // X.InterfaceC1739310vFm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C1739530vG8 r15) {
        /*
            Method dump skipped, instructions count: 882
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.emoji.emoticonpanel.pop.PopHelper.LIZ(X.0vG8):void");
    }

    public final void LIZJ(long j, DmtTextView dmtTextView, C1739000vFH c1739000vFH, EmojiChooseParams emojiChooseParams) {
        LJIIL().setVisibility(0);
        dmtTextView.setVisibility(0);
        dmtTextView.setText(this.LIZ.getString(R.string.__res_0x7f112b1d));
        TouchAnimationUtils.alphaAnimation(dmtTextView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS3S0300100_34(this, j, emojiChooseParams, c1739000vFH, 1));
    }
}
