package com.ss.android.ugc.aweme.emoji.emoticonpanel.page.gif;

import X.AbstractC1740950vIQ;
import X.C1739500vG5;
import X.C1739790vGY;
import X.C1739850vGe;
import X.C1739920vGl;
import X.C1739970vGq;
import X.C1740220vHF;
import X.C1740240vHH;
import X.C1740710vI2;
import X.C1741110vIg;
import X.C1741720vJf;
import X.C1745020vOz;
import X.InterfaceC1740400vHX;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.view.BigEmoticonHolder;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelVM;
import com.ss.android.ugc.aweme.emoji.experiment.HeyCanEmojiSetting;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GifEmotionPage extends AbsEmoticonPage<C1740220vHF> {
    public Boolean LJJ;
    public final Lazy LJJI;
    public final int LJJIFFI;

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final int LJIIL() {
        return R.layout.__res_0x7f0d0f88;
    }

    @Override // X.InterfaceC1741420vJB
    public final int getSortType() {
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final int LJIIZILJ() {
        return this.LJJIFFI;
    }

    @Override // X.InterfaceC1741420vJB
    public final C1741720vJf LJI() {
        return (C1741720vJf) this.LJJI.getValue();
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final void LJIL() {
        InterfaceC1740400vHX interfaceC1740400vHX;
        C1739850vGe c1739850vGeLJJIJ = LJJIJ(this.LIZ.LJIJJ);
        Intrinsics.checkNotNullParameter(c1739850vGeLJJIJ, "<set-?>");
        this.LJIIIZ = c1739850vGeLJJIJ;
        C1740240vHH c1740240vHH = this.LJFF;
        if (c1740240vHH != null) {
            C1739850vGe pageViewParams = LJIILL();
            Intrinsics.checkNotNullParameter(pageViewParams, "pageViewParams");
            c1740240vHH.LIZJ = pageViewParams;
            c1740240vHH.LIZIZ();
        }
        RecyclerView recyclerView = this.LJI;
        if (recyclerView != null && (interfaceC1740400vHX = this.LJII) != null) {
            interfaceC1740400vHX.LLILZ(recyclerView, ((C1740220vHF) this.LIZIZ).LJIILIIL, true, LJIILL());
        }
    }

    public final void LJJIJIIJI() {
        if (this.LIZJ.isCommentScene()) {
            T t2 = this.LIZIZ;
            if (t2.LJ) {
                for (BaseEmoji baseEmoji : t2.LJFF.getValue().LIZIZ) {
                    Emoji detailEmoji = baseEmoji.getDetailEmoji();
                    if (detailEmoji != null && (detailEmoji.getStaticUrl() != null || detailEmoji.getAnimateUrl() != null)) {
                        this.LIZ.LIZJ.onBigEmojiShow(4, baseEmoji, baseEmoji.LJIIJ, -1);
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final void LJJIFFI() {
        C1741110vIg c1741110vIg;
        C1741110vIg c1741110vIg2;
        super.LJJIFFI();
        LJJIJIIJI();
        if (this.LIZ.LJIILJJIL.getValue().booleanValue()) {
            AbstractC1740950vIQ abstractC1740950vIQ = this.LIZIZ.LIZIZ;
            if (abstractC1740950vIQ instanceof C1741110vIg) {
                c1741110vIg = (C1741110vIg) abstractC1740950vIQ;
            } else {
                c1741110vIg = null;
            }
            if (c1741110vIg != null && (!c1741110vIg.LJ.isEmpty()) && C1739920vGl.LIZ().LIZ.getBoolean("hint_weshine_search", true)) {
                if (((C1739500vG5) HeyCanEmojiSetting.LIZIZ.getValue()).LIZJ()) {
                    C1745020vOz.LIZLLL(C1740710vI2.LIZJ(), R.string.__res_0x7f112ae0);
                }
                C1739920vGl.LIZ().LIZ.edit().putBoolean("hint_weshine_search", false).commit();
            } else {
                AbstractC1740950vIQ abstractC1740950vIQ2 = this.LIZIZ.LIZIZ;
                if ((abstractC1740950vIQ2 instanceof C1741110vIg) && (c1741110vIg2 = (C1741110vIg) abstractC1740950vIQ2) != null && (!c1741110vIg2.LJ.isEmpty())) {
                    return;
                }
                C1745020vOz.LIZIZ(C1740710vI2.LIZJ(), R.string.__res_0x7f112ade, 0, 12);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final InterfaceC1740400vHX LJIIIZ(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        final EmojiChooseParams emojiChooseParams = this.LIZJ;
        final C1740220vHF c1740220vHF = (C1740220vHF) this.LIZIZ;
        return new C1739790vGY(context, emojiChooseParams, c1740220vHF) { // from class: X.0vGS
            @Override // X.C1739790vGY
            public final int LLLLZLLIL() {
                EmojiChooseParams emojiChooseParams2 = this.y;
                if (!emojiChooseParams2.isCommentChoosePanel && emojiChooseParams2.getCallerType() != 0) {
                    return super.LLLLZLLIL();
                }
                return (int) UIUtils.dip2Px(this.x, 80.0f);
            }

            @Override // X.C1739790vGY
            public final C2259681DPv LLLZ(boolean z) {
                if (z) {
                    return new C2259681DPv(0, C1739790vGY.D, (int) UIUtils.dip2Px(this.x, 12.0f), 2, (int) UIUtils.dip2Px(this.x, 20.0f), (int) UIUtils.dip2Px(this.x, 12.0f), 0, 0, false, 448);
                }
                return null;
            }

            @Override // X.C1739790vGY
            public final int LLLLZLLLI(int i, int i2) {
                int itemViewType = getItemViewType(i);
                if (itemViewType != 1 && itemViewType != 3 && itemViewType != 6 && itemViewType != 7) {
                    return 1;
                }
                return i2;
            }

            @Override // X.C1739790vGY
            public final void LLLZI(BigEmoticonHolder holder, BaseEmoji baseEmoji) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(baseEmoji, "baseEmoji");
                int i = baseEmoji.LIZ;
                int callerType = this.y.getCallerType();
                holder.getClass();
                if (BigEmoticonHolder.u2(i, callerType)) {
                    AbstractC1739910vGk abstractC1739910vGk = this.z;
                    Intrinsics.checkNotNull(abstractC1739910vGk, "null cannot be cast to non-null type com.ss.android.ugc.aweme.emoji.emoticonpanel.page.gif.GifPageVM");
                    abstractC1739910vGk.LIZ.LIZJ.searchGif();
                    return;
                }
                super.LLLZI(holder, baseEmoji);
            }

            @Override // X.C1739790vGY
            public final void LLLZL(int i, RecyclerView.ViewHolder viewHolder) {
                int i2;
                Collection collection = this.mItems;
                if (collection != null && !collection.isEmpty() && viewHolder != null) {
                    if (viewHolder instanceof C1739670vGM) {
                        C1739670vGM c1739670vGM = (C1739670vGM) viewHolder;
                        c1739670vGM.reset();
                        int itemViewType = getItemViewType(i);
                        if (itemViewType != 1) {
                            if (itemViewType != 3) {
                                if (itemViewType == 7) {
                                    i2 = R.string.__res_0x7f112ada;
                                } else {
                                    return;
                                }
                            } else {
                                i2 = R.string.__res_0x7f112ab6;
                            }
                        } else {
                            i2 = R.string.__res_0x7f112ae6;
                        }
                        String string = this.x.getString(i2);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        c1739670vGM.h2(string);
                        return;
                    }
                    super.LLLZL(i, viewHolder);
                }
            }

            @Override // X.C1739790vGY
            public final RecyclerView.ViewHolder LLLZLL(int i, ViewGroup viewGroup) throws Throwable {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                if (i != 1 && i != 3) {
                    if (i != 7) {
                        return super.LLLZLL(i, viewGroup);
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.x), R.layout.__res_0x7f0d0f7e, viewGroup, false);
                    Context context2 = this.x;
                    EmojiChooseParams emojiChooseParams2 = this.y;
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    return new C1739670vGM(context2, emojiChooseParams2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                }
                if (viewGroup != null) {
                    AbstractC1739910vGk abstractC1739910vGk = this.z;
                    abstractC1739910vGk.getClass();
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = abstractC1739910vGk.LIZ.LJJI.LIZJ(viewGroup, R.layout.__res_0x7f0d0f7d, "emoticon_panel_title_item");
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.x), R.layout.__res_0x7f0d0f7c, viewGroup, false);
                }
                Context context3 = this.x;
                EmojiChooseParams emojiChooseParams3 = this.y;
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C1739670vGM(context3, emojiChooseParams3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, emojiChooseParams, c1740220vHF);
                Intrinsics.checkNotNullParameter(context, "ctx");
                Intrinsics.checkNotNullParameter(emojiChooseParams, "params");
                Intrinsics.checkNotNullParameter(c1740220vHF, "pageVM");
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GifEmotionPage(EmoticonPanelVM panelVM, AbstractC1740950vIQ abstractC1740950vIQ) {
        super(panelVM, new C1740220vHF(panelVM, abstractC1740950vIQ));
        Intrinsics.checkNotNullParameter(panelVM, "panelVM");
        this.LJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 18));
        this.LJJIFFI = 20;
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final void LJJIII(String source, C1739970vGq uiState) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        LJIJ(true, true);
        InterfaceC1740400vHX interfaceC1740400vHX = this.LJII;
        if (interfaceC1740400vHX != null) {
            interfaceC1740400vHX.LLIIJI(uiState.LIZIZ, true);
            boolean z = ((C1740220vHF) this.LIZIZ).LJIILIIL;
            RecyclerView recyclerView = this.LJI;
            Intrinsics.checkNotNull(recyclerView);
            interfaceC1740400vHX.LLILZ(recyclerView, z, true ^ Intrinsics.areEqual(this.LJJ, Boolean.valueOf(z)), LJIILL());
            this.LJJ = Boolean.valueOf(z);
        }
    }
}
