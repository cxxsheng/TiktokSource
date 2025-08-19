package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.C1081400e8d;
import X.C1085200eEl;
import X.C1HEQ;
import X.InterfaceC1081140e8D;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.downgradeimpl.GoldLikeInteractionDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.share.ShareDependServiceImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;

/* loaded from: classes24.dex */
public final class GoldLikeModel extends ShareChannelModel {
    public final int u = 3;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return ChannelKey.goldLike;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ChannelItem> LJIILIIL() {
        return GoldLikeShareItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        IGoldLikeInteraction iGoldLikeInteractionLIZ = GoldLikeInteractionDowngradeImpl.LIZ();
        if (iGoldLikeInteractionLIZ != null && iGoldLikeInteractionLIZ.shouldShowGoldLikeInPanel(C1081400e8d.LIZ(this))) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final SheetAction LJIILL() {
        ShareDependService shareDependServiceLJJLIIIJ = ShareDependServiceImpl.LJJLIIIJ();
        if (shareDependServiceLJJLIIIJ != null) {
            return shareDependServiceLJJLIIIJ.LJJ(C1081400e8d.LIZ(this));
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.InterfaceC1088310eJm
    public final C1HEQ LIZLLL() {
        if (GoldLikeInteractionDowngradeImpl.LIZ().getCoinsLikeGiftType(C1081400e8d.LIZ(this)) == IGoldLikeInteraction.GoldLikeGiftType.GOLD_LIKE_DEFAULT) {
            return new C1HEQ("default", R.drawable.__res_0x7f08335e, R.color.__res_0x7f0601ae, R.color.__res_0x7f0601ad);
        }
        return new C1HEQ("default", R.drawable.__res_0x7f083360, R.color.__res_0x7f0601ae, R.color.__res_0x7f0601ad);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJIJJ() {
        if (GoldLikeInteractionDowngradeImpl.LIZ().getCoinsLikeGiftType(C1081400e8d.LIZ(this)) == IGoldLikeInteraction.GoldLikeGiftType.GOLD_LIKE_DEFAULT) {
            return new C1HEQ("default", R.drawable.__res_0x7f08335f, R.color.__res_0x7f06028a, R.color.__res_0x7f060289);
        }
        return new C1HEQ("default", R.drawable.__res_0x7f083361, R.color.__res_0x7f06028a, R.color.__res_0x7f060289);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        int i;
        IGoldLikeInteraction.GoldLikeGiftType coinsLikeGiftType = GoldLikeInteractionDowngradeImpl.LIZ().getCoinsLikeGiftType(C1081400e8d.LIZ(this));
        if (coinsLikeGiftType == IGoldLikeInteraction.GoldLikeGiftType.GOLD_LIKE_LOOK) {
            i = R.string.__res_0x7f1180de;
        } else if (coinsLikeGiftType == IGoldLikeInteraction.GoldLikeGiftType.GOLD_LIKE_FLOWER) {
            i = R.string.__res_0x7f1180dd;
        } else {
            i = R.string.__res_0x7f1180dc;
        }
        return new C1085200eEl(i, "default");
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        if (GoldLikeInteractionDowngradeImpl.LIZ().getCoinsLikeGiftType(C1081400e8d.LIZ(this)) == IGoldLikeInteraction.GoldLikeGiftType.GOLD_LIKE_DEFAULT) {
            return new C1HEQ("default", R.drawable.__res_0x7f083363, R.drawable.__res_0x7f083362);
        }
        return new C1HEQ("default", R.drawable.__res_0x7f0830c0, R.drawable.__res_0x7f0830bf);
    }
}
