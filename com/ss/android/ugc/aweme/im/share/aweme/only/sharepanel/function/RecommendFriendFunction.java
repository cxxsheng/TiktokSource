package com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.function;

import X.AbstractC1089880eMJ;
import X.C1088100eJR;
import X.C2253531D2e;
import X.C2253641D2p;
import android.os.Bundle;
import com.bd.im.model.share.ShareFunctionKey;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.recommend.IRenameManager;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;

/* loaded from: classes18.dex */
public final class RecommendFriendFunction extends AbstractC1089880eMJ {
    public final Integer LJII = Integer.valueOf(R.color.__res_0x7f0610d8);
    public final Integer LJIIIIZZ = Integer.valueOf(R.drawable.im_share_function_green_bg);
    public final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 632));
    public final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 630));
    public final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 633));
    public final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 631));
    public final Lazy LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 629));

    @Override // X.AbstractC1089880eMJ
    public final Integer LIZLLL() {
        return this.LJIIIIZZ;
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJ() {
        return this.LJII;
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJII() {
        return ShareFunctionKey.RECOMMEND_FRIEND.getFunctionKey();
    }

    public final boolean LJIILJJIL() {
        return ((Boolean) this.LJIIIZ.getValue()).booleanValue();
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJFF() {
        int i;
        if (LJIILJJIL()) {
            i = R.drawable.__res_0x7f082f4a;
        } else {
            i = R.drawable.__res_0x7f082f45;
        }
        return Integer.valueOf(i);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        if (LJIILJJIL()) {
            return C2253641D2p.LIZIZ.LJJIJIIJI().LIZJ();
        }
        return C2253641D2p.LIZIZ.LJJIJIIJI().LIZ(IRenameManager.RecommendEntranceScene.SHARE_PANEL);
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJIIJ() {
        if (LJIILJJIL()) {
            return Integer.valueOf(R.drawable.__res_0x7f082f4a);
        }
        return Integer.valueOf(R.drawable.__res_0x7f082f45);
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZ() {
        Aweme awemeLIZ;
        SharePackage sharePackage;
        Bundle extras;
        String string;
        C1088100eJR c1088100eJR = this.LIZ;
        String str = "";
        if (c1088100eJR != null && (sharePackage = c1088100eJR.LIZ) != null && (extras = sharePackage.getExtras()) != null && (string = extras.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
            str = string;
        }
        C2253641D2p c2253641D2p = C2253641D2p.LIZIZ;
        if (c2253641D2p.LJJLJLI()) {
            C1088100eJR c1088100eJR2 = this.LIZ;
            if (c1088100eJR2 != null) {
                awemeLIZ = c1088100eJR2.LIZ();
            } else {
                awemeLIZ = null;
            }
            if (c2253641D2p.LJJLIIIJJI(awemeLIZ, str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LJIIJJI() {
        C2253641D2p.LIZIZ.LJJJJLI(this.LIZ.LIZIZ, (Aweme) this.LJIILIIL.getValue(), (String) this.LJIIJ.getValue(), (String) this.LJIIJJI.getValue(), (Map) this.LJIIL.getValue(), LJIILJJIL());
        return true;
    }

    @Override // X.AbstractC1089880eMJ
    public final void LJIILIIL() {
        C2253641D2p c2253641D2p = C2253641D2p.LIZIZ;
        C2253531D2e c2253531D2eLJJIJIL = c2253641D2p.LJJIJIL((Aweme) this.LJIILIIL.getValue(), (String) this.LJIIJ.getValue(), (String) this.LJIIJJI.getValue(), (Map) this.LJIIL.getValue());
        if (LJIILJJIL()) {
            c2253641D2p.LJJIJIIJIL(c2253531D2eLJJIJIL);
        } else if (AccountProxyService.userService().isLogin()) {
            c2253641D2p.LJIIJ(c2253531D2eLJJIJIL);
        } else {
            c2253641D2p.LJJJJIZL(c2253531D2eLJJIJIL);
        }
    }
}
