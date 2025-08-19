package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.C1085200eEl;
import X.C1085280eEt;
import X.C1HEQ;
import X.InterfaceC1081140e8D;
import android.os.Bundle;
import com.ss.android.ugc.aweme.longervideo.service.LongerVideoProxyService;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ChannelUiKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;

/* loaded from: classes18.dex */
public final class LandscapeAutoRotateModel extends ShareChannelModel {
    public final ChannelKey u = ChannelKey.autoRotate;
    public final int v = 3;
    public int w = ChannelUiKey.LANDSCAPE_UI_TYPE.getKey();

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.AbstractC1069140dor
    public final int LJIIIIZZ() {
        return this.w;
    }

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ShareChannelItem> LJIILIIL() {
        return LandscapeAutoRotateItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.v;
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        return new C1HEQ(0, 0);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final SheetAction LJIILL() {
        return ShareActionImpl.LJJJLIIL().LJJIJL();
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        return new C1085200eEl("自动旋转", "default");
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        Bundle extras;
        SharePackage sharePackageLJJ = LJJ();
        if ((sharePackageLJJ != null && (extras = sharePackageLJJ.getExtras()) != null && extras.getBoolean("use_new_style_landscape_share_panel")) || !C1085280eEt.LIZJ(LJJ())) {
            return false;
        }
        return LongerVideoProxyService.landscapeService().LJFF().LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.AbstractC1069140dor, X.InterfaceC1064730dhk
    public final void LJ(int i) {
        this.w = i;
    }
}
