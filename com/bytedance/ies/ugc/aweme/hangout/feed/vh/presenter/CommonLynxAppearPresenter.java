package com.bytedance.ies.ugc.aweme.hangout.feed.vh.presenter;

import X.C105Y;
import X.C1AIX;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.ugc.aweme.hangout.utils.HangoutUtilsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.HangoutCard;
import com.ss.ugc.aweme.HangoutCardStruct;
import com.ss.ugc.aweme.ImageRelatedCardStruct;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class CommonLynxAppearPresenter extends CellAppearStatePresenter {
    public final HunterContainerView n;

    @Override // com.bytedance.ies.ugc.aweme.hangout.feed.vh.presenter.CellAppearStatePresenter
    public final String LJI() {
        HangoutCard card;
        ImageRelatedCardStruct imageRelatedCardStruct;
        Aweme aweme = this.i;
        if (aweme == null) {
            return null;
        }
        int awemeType = aweme.getAwemeType();
        if (awemeType != 126) {
            if (awemeType != 150 || (imageRelatedCardStruct = aweme.imageRelatedCard) == null) {
                return null;
            }
            Lazy lazy = HangoutUtilsKt.LIZ;
            return String.valueOf(imageRelatedCardStruct.hashCode());
        }
        HangoutCardStruct hangoutCardStruct = aweme.hangoutCardStruct;
        if (hangoutCardStruct == null || (card = hangoutCardStruct.getCard()) == null) {
            return null;
        }
        return card.getKey();
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.feed.vh.presenter.CellAppearStatePresenter
    public final void LJII(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.n.LJIIZILJ("hangoutLynxCardAppearStateDidChange", new JSONObject().put("type", 0));
        C105Y.LIZIZ(this, new ALambdaS871S0100000_40(aweme, 41));
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.feed.vh.presenter.CellAppearStatePresenter
    public final void LJIIIIZZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.n.LJIIZILJ("hangoutLynxCardAppearStateDidChange", new JSONObject().put("type", 1));
        C105Y.LIZIZ(this, new ALambdaS871S0100000_40(aweme, 42));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonLynxAppearPresenter(View itemView, C1AIX vhContext) {
        super(itemView, vhContext);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.c3d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.n = (HunterContainerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
