package com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self;

import X.AbstractC1739910vGk;
import X.AbstractC1740950vIQ;
import X.C1739340vFp;
import X.C1739530vG8;
import X.C1739790vGY;
import X.C1740430vHa;
import X.C1740710vI2;
import X.C1741460vJF;
import X.C1741980vK5;
import X.C1742000vK7;
import X.C1844710xzm;
import X.InterfaceC1742070vKE;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfPageVM;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelVM;
import com.ss.android.ugc.aweme.emoji.experiment.SelfEmojiAddRecommendModuleExp;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SelfPageVM extends AbstractC1739910vGk {
    public final EmoticonPanelVM LJIIL;
    public final boolean LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;

    @Override // com.ss.android.ugc.aweme.emoji.base.IEmojiType
    public final int LIZIZ() {
        return 3;
    }

    @Override // X.AbstractC1739910vGk
    public final void LJIIIZ() {
        super.LJIIIZ();
    }

    public final BaseEmoji LJIILLIIL() {
        BaseEmoji baseEmoji = new BaseEmoji();
        Emoji emoji = new Emoji();
        emoji.setStickerType(2);
        baseEmoji.LIZLLL = emoji;
        if (this.LIZJ.lightDarkMode && TiktokSkinHelper.isNightMode()) {
            baseEmoji.LIZ = R.drawable.__res_0x7f081c01;
        } else {
            baseEmoji.LIZ = R.drawable.__res_0x7f081c00;
        }
        baseEmoji.LIZJ = C1740710vI2.LIZJ().getString(R.string.__res_0x7f112aae);
        return baseEmoji;
    }

    public final BaseEmoji LJIIZILJ() {
        BaseEmoji baseEmoji = new BaseEmoji();
        baseEmoji.LJIIJ = 12;
        Emoji emoji = new Emoji();
        IIMInternalService.Companion.getClass();
        String strLJIIZILJ = C1844710xzm.LIZ().getEmojiService().LJIIZILJ((String) this.LJIIZILJ.getValue());
        if (strLJIIZILJ != null) {
            UrlModel urlModel = new UrlModel();
            urlModel.setUri(strLJIIZILJ);
            urlModel.setUrlList(CollectionsKt__CollectionsKt.mutableListOf(strLJIIZILJ));
            emoji.setStaticUrl(urlModel);
        }
        baseEmoji.LIZLLL = emoji;
        baseEmoji.LIZJ = C1740710vI2.LIZJ().getString(R.string.__res_0x7f112aa7);
        IMLog.i("Mango_Danmu", "createDanmuEntranceEmoji");
        return baseEmoji;
    }

    @Override // X.AbstractC1739910vGk
    public final void LJI(BaseEmoji emojiItem) {
        Intrinsics.checkNotNullParameter(emojiItem, "emojiItem");
        emojiItem.LJIIIIZZ = "click_favorite_emoji_panel";
    }

    @Override // X.AbstractC1739910vGk
    public final void LJIILL(String str) {
        if (Intrinsics.areEqual(str, "handleSwitchPanel") && SelfEmojiAddRecommendModuleExp.LIZ()) {
            AbstractC1740950vIQ abstractC1740950vIQ = this.LIZIZ;
            if ((abstractC1740950vIQ instanceof C1741460vJF) && abstractC1740950vIQ != null) {
                abstractC1740950vIQ.LJI(C1741980vK5.LIZ);
                return;
            }
            return;
        }
        AbstractC1740950vIQ abstractC1740950vIQ2 = this.LIZIZ;
        if (!(abstractC1740950vIQ2 instanceof C1741460vJF) || abstractC1740950vIQ2 == null) {
            return;
        }
        abstractC1740950vIQ2.LJI(C1742000vK7.LIZ);
    }

    @Override // X.AbstractC1739910vGk
    public final BaseEmoji LJII(int i, C1739790vGY c1739790vGY) {
        if (i == 0 && !this.LIZJ.isLandscape) {
            return null;
        }
        return super.LJII(i, c1739790vGY);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelfPageVM(EmoticonPanelVM panelModel, AbstractC1740950vIQ abstractC1740950vIQ) {
        super(panelModel, abstractC1740950vIQ);
        Intrinsics.checkNotNullParameter(panelModel, "panelModel");
        this.LJIIL = panelModel;
        this.LJIILIIL = !panelModel.LIZIZ.isLandscape;
        this.LJIILL = true;
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 21));
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(19));
        if (abstractC1740950vIQ != null) {
            abstractC1740950vIQ.LIZJ(new InterfaceC1742070vKE() { // from class: X.0vHE
                @Override // X.InterfaceC1742070vKE
                public final void LIZ(C1740410vHY updateCase) {
                    Intrinsics.checkNotNullParameter(updateCase, "updateCase");
                    SelfPageVM selfPageVM = this.LIZ;
                    String string = updateCase.LIZ.toString();
                    CollectionsKt__CollectionsKt.emptyList();
                    selfPageVM.LJIILJJIL(string, updateCase);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x025f  */
    /* JADX WARN: Type inference failed for: r2v13, types: [T, java.util.ArrayList] */
    @Override // X.AbstractC1739910vGk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(java.lang.String r16, X.C1740410vHY r17) {
        /*
            Method dump skipped, instructions count: 878
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfPageVM.LJIILJJIL(java.lang.String, X.0vHY):void");
    }

    public static void LJIJ(SelfPageVM selfPageVM, String str, boolean z) {
        if (!z) {
            selfPageVM.getClass();
        } else {
            selfPageVM.LJIILJJIL(str, null);
        }
    }

    @Override // X.AbstractC1739910vGk
    public final boolean LJIIJ(View v, int i, BaseEmoji emoji) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        if (!emoji.LIZ()) {
            return false;
        }
        C1739530vG8 c1739530vG8LIZ = C1739340vFp.LIZ(this.LIZJ, v, emoji, 3);
        int i2 = this.LIZLLL;
        c1739530vG8LIZ.LJ = i % i2;
        c1739530vG8LIZ.LJFF = i2;
        Emoji detailEmoji = emoji.getDetailEmoji();
        if (detailEmoji != null && detailEmoji.getStickerType() == 2) {
            this.LIZ.LJII.tryEmit(new C1740430vHa(c1739530vG8LIZ));
        }
        return super.LJIIJ(v, i, emoji);
    }
}
