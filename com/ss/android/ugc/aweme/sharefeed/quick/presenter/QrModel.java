package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1082920eB5;
import X.C1081400e8d;
import X.C1085200eEl;
import X.C1HEQ;
import X.InterfaceC1081140e8D;
import android.os.Bundle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.share.qrcode.service.UgPublishShareServiceImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;

/* loaded from: classes18.dex */
public final class QrModel extends ShareChannelModel {
    public final ChannelKey u = ChannelKey.qrCode;
    public final int v = 3;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ShareChannelItem> LJIILIIL() {
        return QrItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJJI() {
        return new C1HEQ("default", R.drawable.__res_0x7f0830d0, R.drawable.__res_0x7f0830d0);
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        return new C1HEQ("default", R.drawable.__res_0x7f08592f, R.drawable.__res_0x7f08592f);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.InterfaceC1088310eJm
    public final C1HEQ LIZLLL() {
        return new C1HEQ("default", R.drawable.__res_0x7f082d37, R.color.__res_0x7f0601ae, R.color.__res_0x7f0601ad);
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        int iLJI;
        AbstractC1082920eB5 abstractC1082920eB5 = this.p;
        if (abstractC1082920eB5 != null) {
            iLJI = abstractC1082920eB5.LJI();
        } else {
            iLJI = -1;
        }
        return ShareActionImpl.LJJJLIIL().LJJIJIIJIL(iLJI, this.k, C1081400e8d.LIZ(this));
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJIJJ() {
        return new C1HEQ("default", R.drawable.__res_0x7f082d34, R.color.__res_0x7f06028a, R.color.__res_0x7f060289);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        UgPublishShareServiceImpl.LJFF().LIZ();
        return new C1085200eEl(R.string.__res_0x7f1172bc, "default");
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final SheetAction LJIILL() {
        Bundle extras;
        String string;
        SharePackage sharePackageLJJ = LJJ();
        String str = "";
        if (sharePackageLJJ != null && (extras = sharePackageLJJ.getExtras()) != null && (string = extras.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
            str = string;
        }
        AbstractC1082920eB5 abstractC1082920eB5 = this.p;
        if (abstractC1082920eB5 != null) {
            return ShareActionImpl.LJJJLIIL().LJJIZ(abstractC1082920eB5, str);
        }
        return null;
    }
}
