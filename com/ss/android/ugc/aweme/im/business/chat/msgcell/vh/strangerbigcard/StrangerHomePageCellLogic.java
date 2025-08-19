package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.strangerbigcard;

import X.C1704980uMP;
import X.C1722330uoO;
import X.C570970MKu;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class StrangerHomePageCellLogic extends AbsCellLogic<StrangerHomePageState, StrangerHomePageCellUI> {
    public final Function0<Unit> clickListener;
    public final C1704980uMP<C570970MKu> param;

    public final C1704980uMP<C570970MKu> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C570970MKu getSplitData() {
        return (C570970MKu) this.param.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        Drawable drawableMutate;
        Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f080c1b);
        if (drawable != null) {
            drawableMutate = drawable.mutate();
        } else {
            drawableMutate = null;
        }
        if (C1722330uoO.LIZ(Boolean.valueOf(getSessionInfo().getFromHalfScreen()), getSessionInfo().getConversationId()) && (drawableMutate instanceof GradientDrawable)) {
            ((GradientDrawable) drawableMutate).setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060eb0));
        }
        setState(new ALambdaS475S0200000_2(this, drawableMutate, 33));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StrangerHomePageCellLogic(C1704980uMP<? extends C570970MKu> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.clickListener = new ALambdaS844S0100000_13(this, 427);
    }
}
