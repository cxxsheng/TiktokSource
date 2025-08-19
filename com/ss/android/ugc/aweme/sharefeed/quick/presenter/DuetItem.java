package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1066610dkm;
import X.AbstractC1088120eJT;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharefeed.quick.presenter.DuetModel;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class DuetItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DuetItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new AbstractC1088120eJT() { // from class: X.0eK0
            public final ChannelKey d = ChannelKey.duet;

            @Override // X.AbstractC1066610dkm
            public final InterfaceC1081140e8D Y() {
                return this.d;
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final boolean U() {
                IExternalService.Companion companion = IExternalService.Companion;
                if (!IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().isFixVideoDuetEntrance() && !IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().isHtsStrengthenShootSameEntrance()) {
                    return true;
                }
                AbstractC1069140dor abstractC1069140dorZ = Z();
                Intrinsics.checkNotNull(abstractC1069140dorZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sharefeed.quick.presenter.DuetModel");
                return ((DuetModel) abstractC1069140dorZ).LJJIIJZLJL();
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final boolean X() {
                IExternalService.Companion companion = IExternalService.Companion;
                if ((IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().isFixVideoDuetEntrance() || IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().isHtsStrengthenShootSameEntrance()) && !U()) {
                    DmtToast.makeNeutralToast(getQContext().activity(), "该作品不支持合拍").show();
                    return false;
                }
                return super.X();
            }
        };
    }

    public DuetItem(int i) {
        super(i);
    }
}
