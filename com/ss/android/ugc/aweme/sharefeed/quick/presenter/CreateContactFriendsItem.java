package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1066610dkm;
import X.AbstractC1088120eJT;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;

/* loaded from: classes18.dex */
public final class CreateContactFriendsItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CreateContactFriendsItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new AbstractC1088120eJT() { // from class: X.0eEX
            @Override // X.AbstractC1066610dkm
            public final InterfaceC1081140e8D Y() {
                return Z().LJIIJ();
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final void b0() {
                RelationService.INSTANCE.sharePanelEntryService().LJ("add_contact_friends");
            }
        };
    }

    public CreateContactFriendsItem(int i) {
        super(i);
    }
}
