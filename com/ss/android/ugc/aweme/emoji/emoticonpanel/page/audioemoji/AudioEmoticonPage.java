package com.ss.android.ugc.aweme.emoji.emoticonpanel.page.audioemoji;

import X.AbstractC1740950vIQ;
import X.C0MDJ;
import X.C1739790vGY;
import X.C1741720vJf;
import X.InterfaceC1734890v8e;
import X.InterfaceC1740400vHX;
import X.InterfaceC1742070vKE;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.audioemoji.AudioEmojiPageVM;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.view.BigEmoticonHolder;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.clonex.CloneXPageAdapter;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelVM;
import com.ss.android.ugc.aweme.emoji.utils.EmojiKevaHelper;
import com.ss.android.ugc.aweme.emoji.view.AudioEmojiPlayView;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS610S0200000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes29.dex */
public final class AudioEmoticonPage extends AbsEmoticonPage<AudioEmojiPageVM> {
    public final Lazy LJJ;

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final int LJIIL() {
        return R.layout.__res_0x7f0d0f88;
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final int LJIIZILJ() {
        return 17;
    }

    @Override // X.InterfaceC1741420vJB
    public final int getSortType() {
        return 7;
    }

    @Override // X.InterfaceC1741420vJB
    public final C1741720vJf LJI() {
        return (C1741720vJf) this.LJJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final void LJJII() {
        super.LJJII();
        AudioEmojiPageVM audioEmojiPageVM = (AudioEmojiPageVM) this.LIZIZ;
        audioEmojiPageVM.getClass();
        InterfaceC1734890v8e interfaceC1734890v8eLJIIZILJ = audioEmojiPageVM.LJIIZILJ();
        if (interfaceC1734890v8eLJIIZILJ != null) {
            interfaceC1734890v8eLJIIZILJ.LIZJ("unselect");
        }
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final InterfaceC1740400vHX LJIIIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1739790vGY(context, this.LIZJ, (AudioEmojiPageVM) this.LIZIZ) { // from class: X.0vGH
            @Override // X.C1739790vGY
            public final int LLLLZLLIL() {
                return (int) UIUtils.dip2Px(this.x, 80.0f);
            }

            @Override // X.C1739790vGY, X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
                AudioEmojiPageVM audioEmojiPageVM;
                InterfaceC1734890v8e interfaceC1734890v8eLJIIZILJ;
                Intrinsics.checkNotNullParameter(holder, "holder");
                super.onViewAttachedToWindow(holder);
                if (holder instanceof C1734880v8d) {
                    C1734880v8d c1734880v8d = (C1734880v8d) holder;
                    AbstractC1739910vGk abstractC1739910vGk = c1734880v8d.b;
                    if ((abstractC1739910vGk instanceof AudioEmojiPageVM) && (audioEmojiPageVM = (AudioEmojiPageVM) abstractC1739910vGk) != null && (interfaceC1734890v8eLJIIZILJ = audioEmojiPageVM.LJIIZILJ()) != null) {
                        interfaceC1734890v8eLJIIZILJ.LIZIZ(c1734880v8d.q);
                    }
                }
            }

            @Override // X.C1739790vGY, X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
                AudioEmojiPageVM audioEmojiPageVM;
                InterfaceC1734890v8e interfaceC1734890v8eLJIIZILJ;
                Intrinsics.checkNotNullParameter(holder, "holder");
                super.onViewDetachedFromWindow(holder);
                if (holder instanceof C1734880v8d) {
                    C1734880v8d c1734880v8d = (C1734880v8d) holder;
                    AbstractC1739910vGk abstractC1739910vGk = c1734880v8d.b;
                    if ((abstractC1739910vGk instanceof AudioEmojiPageVM) && (audioEmojiPageVM = (AudioEmojiPageVM) abstractC1739910vGk) != null && (interfaceC1734890v8eLJIIZILJ = audioEmojiPageVM.LJIIZILJ()) != null) {
                        interfaceC1734890v8eLJIIZILJ.LIZLLL(c1734880v8d.q);
                    }
                    AudioEmojiPlayView audioEmojiPlayView = c1734880v8d.o;
                    if (audioEmojiPlayView != null) {
                        audioEmojiPlayView.LIZLLL("emoticonholder detach");
                    }
                }
            }

            @Override // X.C1739790vGY
            public final RecyclerView.ViewHolder LLLZLL(int i, ViewGroup viewGroup) throws Throwable {
                if (i == 10) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.x), R.layout.__res_0x7f0d0f72, viewGroup, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C1734880v8d(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.y, this.z);
                }
                return super.LLLZLL(i, viewGroup);
            }

            @Override // X.C1739790vGY
            public final void LLLZL(int i, RecyclerView.ViewHolder viewHolder) {
                Collection collection = this.mItems;
                if (collection != null && !collection.isEmpty() && viewHolder != null) {
                    if (viewHolder instanceof C1734880v8d) {
                        BigEmoticonHolder bigEmoticonHolder = (BigEmoticonHolder) viewHolder;
                        Object obj = this.mItems.get(i);
                        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                        bigEmoticonHolder.h2((BaseEmoji) obj, this instanceof CloneXPageAdapter, this.z);
                        bigEmoticonHolder.i2(new ALambdaS507S0200000_34(this, viewHolder, 2), new ALambdaS507S0200000_34(this, viewHolder, 3), new ALambdaS610S0200000_34(this, viewHolder, 0));
                        return;
                    }
                    super.LLLZL(i, viewHolder);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, params, pageVM);
                Intrinsics.checkNotNullParameter(context, "ctx");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(pageVM, "pageVM");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage, X.InterfaceC1741420vJB
    public final void LJFF(boolean z, ImageView redDot) {
        boolean zLJIILLIIL;
        Intrinsics.checkNotNullParameter(redDot, "redDot");
        if (z) {
            ViewExtensionKt.LJFF(redDot);
            AudioEmojiPageVM audioEmojiPageVM = (AudioEmojiPageVM) this.LIZIZ;
            Boolean bool = audioEmojiPageVM.LJIILIIL;
            Boolean bool2 = Boolean.FALSE;
            if (!Intrinsics.areEqual(bool, bool2)) {
                EmojiKevaHelper.LIZIZ().storeBoolean("audio_emoji_selected", true);
                audioEmojiPageVM.LJIILIIL = bool2;
                return;
            }
            return;
        }
        AudioEmojiPageVM audioEmojiPageVM2 = (AudioEmojiPageVM) this.LIZIZ;
        Boolean bool3 = audioEmojiPageVM2.LJIILIIL;
        if (bool3 != null) {
            zLJIILLIIL = bool3.booleanValue();
        } else {
            zLJIILLIIL = audioEmojiPageVM2.LJIILLIIL();
        }
        if (zLJIILLIIL) {
            ViewExtensionKt.LJI(redDot);
        } else {
            ViewExtensionKt.LJFF(redDot);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioEmoticonPage(EmoticonPanelVM panelVM, AbstractC1740950vIQ abstractC1740950vIQ) {
        super(panelVM, new AudioEmojiPageVM(panelVM, abstractC1740950vIQ));
        Intrinsics.checkNotNullParameter(panelVM, "panelVM");
        AudioEmojiPageVM audioEmojiPageVM = (AudioEmojiPageVM) this.LIZIZ;
        CoroutineScope pageScope = this.LIZLLL;
        audioEmojiPageVM.getClass();
        Intrinsics.checkNotNullParameter(pageScope, "pageScope");
        AbstractC1740950vIQ abstractC1740950vIQ2 = audioEmojiPageVM.LIZIZ;
        if (abstractC1740950vIQ2 != null) {
            abstractC1740950vIQ2.LIZJ((InterfaceC1742070vKE) audioEmojiPageVM.LJIIL.getValue());
        }
        BuildersKt__Builders_commonKt.launch$default(this.LIZLLL, C0MDJ.LIZ, null, new AudioEmoticonPage$observePanelVisible$1(this, null), 2, null);
        this.LJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(18));
    }
}
