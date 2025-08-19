package com.ss.android.ugc.aweme.feed.recommend.sharefeed;

import X.C1081400e8d;
import X.C1085200eEl;
import X.C1090380eN7;
import X.C1HEQ;
import X.C2253641D2p;
import X.InterfaceC1081140e8D;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.recommend.IRenameManager;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareExperimentImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;

/* loaded from: classes18.dex */
public final class FamiliarRecommendModel extends ShareChannelModel {
    public static final /* synthetic */ int y = 0;
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 546));
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 545));
    public final ChannelKey w = ChannelKey.familiar_recommend;
    public final int x = 1;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.w;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ShareChannelItem> LJIILIIL() {
        return FamiliarRecommendItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.x;
    }

    public final boolean LJJIIJZLJL() {
        return ((Boolean) this.u.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.InterfaceC1088310eJm
    public final C1HEQ LIZLLL() {
        int i;
        if (LJJIIJZLJL()) {
            i = R.drawable.__res_0x7f081404;
        } else {
            i = R.drawable.__res_0x7f081403;
        }
        return new C1HEQ("default", i, R.color.__res_0x7f06028a, R.color.__res_0x7f060289);
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        return C1090380eN7.LIZ(C1081400e8d.LIZ(this), (String) this.v.getValue());
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJIJJ() {
        int i;
        if (LJJIIJZLJL()) {
            i = R.drawable.__res_0x7f081431;
        } else {
            i = R.drawable.__res_0x7f082f45;
        }
        return new C1HEQ("default", i, R.color.__res_0x7f06028a, R.color.__res_0x7f060289);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        String strLIZ;
        if (LJJIIJZLJL()) {
            strLIZ = C2253641D2p.LIZIZ.LJJIJIIJI().LIZJ();
        } else {
            strLIZ = C2253641D2p.LIZIZ.LJJIJIIJI().LIZ(IRenameManager.RecommendEntranceScene.SHARE_PANEL);
        }
        return new C1085200eEl(strLIZ, "default");
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        int i;
        if (ShareExperimentImpl.LJIILIIL().LJIIIZ()) {
            if (LJJIIJZLJL()) {
                i = R.drawable.__res_0x7f081404;
            } else {
                i = R.drawable.__res_0x7f081403;
            }
        } else if (LJJIIJZLJL()) {
            i = R.drawable.__res_0x7f081405;
        } else {
            i = R.drawable.__res_0x7f081406;
        }
        return new C1HEQ("default", i, i);
    }
}
