package com.ss.android.ugc.aweme.emoji.emoticonpanel.page.audioemoji;

import X.AbstractC1739910vGk;
import X.AbstractC1740950vIQ;
import X.C1739340vFp;
import X.C1739530vG8;
import X.C1740410vHY;
import X.C1740430vHa;
import X.C1742000vK7;
import X.C1747310vSg;
import X.InterfaceC1734890v8e;
import X.InterfaceC1740010vGu;
import android.view.View;
import com.ss.android.ugc.aweme.emoji.audioemoji.AudioEmojiRepository;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelVM;
import com.ss.android.ugc.aweme.emoji.experiment.IMAudioEmojiSetting;
import com.ss.android.ugc.aweme.emoji.utils.EmojiKevaHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class AudioEmojiPageVM extends AbstractC1739910vGk {
    public final Lazy LJIIL;
    public Boolean LJIILIIL;

    @Override // com.ss.android.ugc.aweme.emoji.base.IEmojiType
    public final int LIZIZ() {
        return 24;
    }

    @Override // X.AbstractC1739910vGk
    public final void LJIILJJIL(String str, C1740410vHY c1740410vHY) {
    }

    public final InterfaceC1734890v8e LJIIZILJ() {
        InterfaceC1740010vGu interfaceC1740010vGu;
        IBaseEmojiView iBaseEmojiView = this.LIZ.LIZJ;
        if (!(iBaseEmojiView instanceof InterfaceC1740010vGu) || (interfaceC1740010vGu = (InterfaceC1740010vGu) iBaseEmojiView) == null) {
            return null;
        }
        return interfaceC1740010vGu.LIZIZ();
    }

    public final boolean LJIILLIIL() {
        boolean z = false;
        if (!EmojiKevaHelper.LIZIZ().getBoolean("audio_emoji_selected", false)) {
            int i = EmojiKevaHelper.LIZIZ().getInt("audio_emoji_expose_count", 0);
            Lazy lazy = AudioEmojiRepository.LIZ;
            if (i < ((C1747310vSg) IMAudioEmojiSetting.LIZIZ.getValue()).LIZIZ()) {
                z = true;
            }
        }
        this.LJIILIIL = Boolean.valueOf(z);
        return z;
    }

    @Override // X.AbstractC1739910vGk
    public final void LJI(BaseEmoji emojiItem) {
        Intrinsics.checkNotNullParameter(emojiItem, "emojiItem");
        emojiItem.LJIIIIZZ = "click_audio_emoji_panel";
    }

    @Override // X.AbstractC1739910vGk
    public final void LJIILL(String str) {
        AbstractC1740950vIQ abstractC1740950vIQ = this.LIZIZ;
        if (abstractC1740950vIQ != null) {
            abstractC1740950vIQ.LJI(C1742000vK7.LIZ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioEmojiPageVM(EmoticonPanelVM panelVM, AbstractC1740950vIQ abstractC1740950vIQ) {
        super(panelVM, abstractC1740950vIQ);
        Intrinsics.checkNotNullParameter(panelVM, "panelVM");
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS559S0200000_34(abstractC1740950vIQ, this, 2));
    }

    @Override // X.AbstractC1739910vGk
    public final boolean LJIIJ(View v, int i, BaseEmoji emoji) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        if (emoji.LIZ()) {
            int i2 = this.LIZLLL;
            C1739530vG8 c1739530vG8LIZ = C1739340vFp.LIZ(this.LIZ.LIZIZ, v, emoji, 24);
            c1739530vG8LIZ.LJFF = i2;
            c1739530vG8LIZ.LJ = i % i2;
            this.LIZ.LJII.tryEmit(new C1740430vHa(c1739530vG8LIZ));
            return super.LJIIJ(v, i, emoji);
        }
        return false;
    }
}
