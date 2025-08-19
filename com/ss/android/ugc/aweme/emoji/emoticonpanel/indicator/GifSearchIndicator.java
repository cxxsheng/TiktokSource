package com.ss.android.ugc.aweme.emoji.emoticonpanel.indicator;

import X.C1741720vJf;
import X.InterfaceC1741420vJB;
import android.widget.ImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.experiment.ABIMEmojiOrderSetting;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GifSearchIndicator implements InterfaceC1741420vJB {
    public final IBaseEmojiView LIZ;
    public final Lazy LIZIZ;

    @Override // X.InterfaceC1741420vJB
    public final int LJII() {
        return 2;
    }

    @Override // X.InterfaceC1741420vJB
    public final C1741720vJf LJI() {
        return (C1741720vJf) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC1741420vJB
    public final int LJ(int i) {
        Integer num;
        if (i != 0 || (num = (Integer) ABIMEmojiOrderSetting.LIZIZ().get(2)) == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // X.InterfaceC1741420vJB
    public final void LIZ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onIndicatorClick,selected=");
        sb.append(z);
        IMLog.LIZIZ("GifSearchIndicator", StringBuilderCache.release(sb));
        EmojiBusinessMobHelper.LJIJI("search_tab");
        this.LIZ.searchGifWithWord(this.LIZ.getTextFromEditText(), 4, "from_search_tab");
    }

    @Override // X.InterfaceC1741420vJB
    public final void LJFF(boolean z, ImageView redDot) {
        Intrinsics.checkNotNullParameter(redDot, "redDot");
        ViewExtensionKt.LJFF(redDot);
    }

    public GifSearchIndicator(EmojiChooseParams params, IBaseEmojiView inputApi) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(inputApi, "inputApi");
        this.LIZ = inputApi;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(params, 12));
    }
}
