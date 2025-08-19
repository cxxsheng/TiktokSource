package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1066610dkm;
import X.AbstractC1088120eJT;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharefeed.quick.presenter.ShootSameModel;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ShootSameItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ShootSameItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new AbstractC1088120eJT() { // from class: X.0eJ2
            public final ChannelKey d = ChannelKey.shootSame;

            static {
                ChannelKey channelKey = ChannelKey.f66default;
            }

            @Override // X.AbstractC1066610dkm
            public final InterfaceC1081140e8D Y() {
                return this.d;
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final boolean X() {
                if (!U()) {
                    DmtToast.makeNeutralToast(getQContext().activity(), R.string.__res_0x7f1181ac).show();
                    return false;
                }
                return super.X();
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final boolean U() {
                AbstractC1069140dor abstractC1069140dorZ = Z();
                Intrinsics.checkNotNull(abstractC1069140dorZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sharefeed.quick.presenter.ShootSameModel");
                ShootSameModel shootSameModel = (ShootSameModel) abstractC1069140dorZ;
                if (!shootSameModel.LJJIIZ() && !shootSameModel.LJJIIZI()) {
                    ShareDependService.LIZ.getClass();
                    if (!C1081320e8V.LIZ().LJIIZILJ(shootSameModel.getActivity(), C1081400e8d.LIZ(shootSameModel))) {
                        return false;
                    }
                    return true;
                }
                return true;
            }
        };
    }

    public ShootSameItem(int i) {
        super(i);
    }
}
