package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1066610dkm;
import X.AbstractC1088120eJT;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;

/* loaded from: classes18.dex */
public final class CreateMixItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CreateMixItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new AbstractC1088120eJT() { // from class: X.0eHY
            @Override // X.AbstractC1066610dkm
            public final InterfaceC1081140e8D Y() {
                return Z().LJIIJ();
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final boolean U() {
                Aweme awemeLIZIZ = C1081400e8d.LIZIZ(Z());
                if (C1086670eH8.LIZ) {
                    PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                    if (!privacyPermissionService.LJFF(awemeLIZIZ) && !privacyPermissionService.LJJJJLI(awemeLIZIZ)) {
                        return false;
                    }
                }
                MixStruct mixInfo = awemeLIZIZ.getMixInfo();
                if (mixInfo != null && C1694890u68.LIZJ(mixInfo)) {
                    return false;
                }
                return true;
            }
        };
    }

    public CreateMixItem(int i) {
        super(i);
    }
}
