package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share.channel;

import X.C0CZB;
import X.C1085200eEl;
import X.C1HEQ;
import X.InterfaceC1081140e8D;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share.AiShareInfoPresenter;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ChannelUiKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class SearchAiShareIMChannelModel extends ShareChannelModel {
    public final int A;
    public final Function0<String> u;
    public final AiShareInfoPresenter v;
    public final Map<String, String> w;
    public int x;
    public final Lazy y;
    public final ChannelKey z;

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.AbstractC1069140dor
    public final int LJIIIIZZ() {
        return this.x;
    }

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.z;
    }

    @Override // X.AbstractC1069140dor
    public final Class<SearchAiShareIMChannelItem> LJIILIIL() {
        return SearchAiShareIMChannelItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.A;
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        ShareChannelModel shareChannelModelLJJIIJZLJL = LJJIIJZLJL();
        if (shareChannelModelLJJIIJZLJL != null) {
            return shareChannelModelLJJIIJZLJL.LJI();
        }
        return false;
    }

    public final ShareChannelModel LJJIIJZLJL() {
        return (ShareChannelModel) this.y.getValue();
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.InterfaceC1088310eJm
    public final C1HEQ LIZLLL() {
        C1HEQ c1heqLIZLLL;
        ShareChannelModel shareChannelModelLJJIIJZLJL = LJJIIJZLJL();
        if (shareChannelModelLJJIIJZLJL == null || (c1heqLIZLLL = shareChannelModelLJJIIJZLJL.LIZLLL()) == null) {
            return new C1HEQ("", -1, -1);
        }
        return c1heqLIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJIJ() {
        C1HEQ c1heqLJIJ;
        ShareChannelModel shareChannelModelLJJIIJZLJL = LJJIIJZLJL();
        if (shareChannelModelLJJIIJZLJL == null || (c1heqLJIJ = shareChannelModelLJJIIJZLJL.LJIJ()) == null) {
            return new C1HEQ("", -1, -1);
        }
        return c1heqLJIJ;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJIJJ() {
        C1HEQ c1heqLJIJJ;
        ShareChannelModel shareChannelModelLJJIIJZLJL = LJJIIJZLJL();
        if (shareChannelModelLJJIIJZLJL == null || (c1heqLJIJJ = shareChannelModelLJJIIJZLJL.LJIJJ()) == null) {
            return new C1HEQ("", -1, -1);
        }
        return c1heqLJIJJ;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        C1085200eEl c1085200eElLJIJJLI;
        ShareChannelModel shareChannelModelLJJIIJZLJL = LJJIIJZLJL();
        if (shareChannelModelLJJIIJZLJL == null || (c1085200eElLJIJJLI = shareChannelModelLJJIIJZLJL.LJIJJLI()) == null) {
            return new C1085200eEl(-1, "");
        }
        return c1085200eElLJIJJLI;
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        C1HEQ icon;
        ShareChannelModel shareChannelModelLJJIIJZLJL = LJJIIJZLJL();
        if (shareChannelModelLJJIIJZLJL == null || (icon = shareChannelModelLJJIIJZLJL.getIcon()) == null) {
            return new C1HEQ("", -1, -1);
        }
        return icon;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.AbstractC1069140dor, X.InterfaceC1064730dhk
    public final void LJ(int i) {
        this.x = i;
    }

    public SearchAiShareIMChannelModel(Function0<String> getSelectedResult, AiShareInfoPresenter shareInfoPresenter, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(getSelectedResult, "getSelectedResult");
        Intrinsics.checkNotNullParameter(shareInfoPresenter, "shareInfoPresenter");
        this.u = getSelectedResult;
        this.v = shareInfoPresenter;
        this.w = map;
        this.x = ChannelUiKey.COMMON_HOR_TYPE_V2.getKey();
        this.d = new C0CZB("", new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "", 0);
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 692));
        this.z = ChannelKey.chat_merge;
        this.A = 1;
    }
}
