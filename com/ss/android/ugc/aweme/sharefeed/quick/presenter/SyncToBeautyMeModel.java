package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1082920eB5;
import X.C1081400e8d;
import X.C1085200eEl;
import X.C1HEQ;
import X.InterfaceC1081140e8D;
import X.InterfaceC1094210eTI;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.services.video.ISyncToBeautyMeService;
import com.ss.android.ugc.aweme.share.AllSceneShareChannelImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;

/* loaded from: classes18.dex */
public final class SyncToBeautyMeModel extends ShareChannelModel {
    public final ChannelKey u = ChannelKey.sync_to_ulike;
    public final int v = 1;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ChannelItem> LJIILIIL() {
        return SyncToBeautyMeItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final InterfaceC1094210eTI LJIILLIIL() {
        AbstractC1082920eB5 abstractC1082920eB5 = this.p;
        if (abstractC1082920eB5 != null) {
            return AllSceneShareChannelImpl.LJIILLIIL().LJIILIIL(abstractC1082920eB5);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        return new C1085200eEl(R.string.__res_0x7f118054, "default");
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        return new C1HEQ("default", R.drawable.__res_0x7f0830ca, R.drawable.__res_0x7f0830ca);
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        IAVPublishService iAVPublishServicePublishService;
        ISyncToBeautyMeService iSyncToBeautyMeServiceCreationSyncService;
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull == null || (iAVPublishServicePublishService = orNull.publishService()) == null || (iSyncToBeautyMeServiceCreationSyncService = iAVPublishServicePublishService.creationSyncService()) == null || !iSyncToBeautyMeServiceCreationSyncService.canSyncToBeautyMe(C1081400e8d.LIZ(this))) {
            return false;
        }
        return true;
    }
}
