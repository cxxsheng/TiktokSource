package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1082920eB5;
import X.C1081400e8d;
import X.C1085200eEl;
import X.C1HEQ;
import X.InterfaceC1081140e8D;
import X.InterfaceC1094210eTI;
import android.os.Bundle;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.share.AllSceneShareChannelImpl;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ext.InstagramDirectChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;

/* loaded from: classes18.dex */
public final class InstagramDirectModel extends ShareChannelModel {
    public final ChannelKey u = ChannelKey.instagram_direct;
    public final int v = 1;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ShareChannelItem> LJIILIIL() {
        return InstagramDirectItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.InterfaceC1088310eJm
    public final C1HEQ LIZLLL() {
        return new C1HEQ(R.drawable.__res_0x7f083429, (Integer) null);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        return new C1085200eEl("direct", "default");
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        return new C1HEQ("default", R.drawable.__res_0x7f083429, R.drawable.__res_0x7f083429);
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        int iLJI;
        if (!new InstagramDirectChannel().isInstalled(AppContextManager.INSTANCE.getApplicationContext())) {
            return false;
        }
        AbstractC1082920eB5 abstractC1082920eB5 = this.p;
        if (abstractC1082920eB5 != null) {
            iLJI = abstractC1082920eB5.LJI();
        } else {
            iLJI = -1;
        }
        Aweme awemeLIZ = C1081400e8d.LIZ(this);
        return ShareActionImpl.LJJJLIIL().LJJJJZ(iLJI, this.k, awemeLIZ);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final InterfaceC1094210eTI LJIILLIIL() {
        SharePackage sharePackageLJJ;
        Bundle extras;
        String string;
        SharePackage sharePackageLJJ2 = LJJ();
        String str = "";
        if (sharePackageLJJ2 != null && (extras = sharePackageLJJ2.getExtras()) != null && (string = extras.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
            str = string;
        }
        AbstractC1082920eB5 abstractC1082920eB5 = this.p;
        if (abstractC1082920eB5 != null && (sharePackageLJJ = LJJ()) != null) {
            return AllSceneShareChannelImpl.LJIILLIIL().LJIIJ(new InstagramDirectChannel(), abstractC1082920eB5.LJI(), sharePackageLJJ, str);
        }
        return null;
    }
}
