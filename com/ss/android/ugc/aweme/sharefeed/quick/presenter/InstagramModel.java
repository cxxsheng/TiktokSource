package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1082920eB5;
import X.C1081400e8d;
import X.C1082940eB7;
import X.C1085200eEl;
import X.C1085280eEt;
import X.C1088580eKD;
import X.C1088590eKE;
import X.C1HEQ;
import X.C20722815wF;
import X.InterfaceC1081140e8D;
import X.InterfaceC1082590eAY;
import X.InterfaceC1094210eTI;
import android.os.Bundle;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.model.ActionStatus;
import com.ss.android.ugc.aweme.share.AllSceneShareChannelImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ext.InstagramChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;

/* loaded from: classes18.dex */
public final class InstagramModel extends ShareChannelModel {
    public final ChannelKey u = ChannelKey.instagram;
    public final int v = 1;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ShareChannelItem> LJIILIIL() {
        return InstagramItem.class;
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
        return new C1085200eEl("instagram", "default");
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        return new C1HEQ("default", R.drawable.__res_0x7f083429, R.drawable.__res_0x7f083429);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final InterfaceC1094210eTI LJIILLIIL() {
        Bundle extras;
        String string;
        SharePackage sharePackageLJJ = LJJ();
        String str = "";
        if (sharePackageLJJ != null && (extras = sharePackageLJJ.getExtras()) != null && (string = extras.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
            str = string;
        }
        AbstractC1082920eB5 abstractC1082920eB5 = this.p;
        if (abstractC1082920eB5 != null) {
            Aweme awemeLJIIIIZZ = ((C1082940eB7) abstractC1082920eB5).LJIIIIZZ();
            SharePackage sharePackageLJJ2 = LJJ();
            if (sharePackageLJJ2 != null) {
                return AllSceneShareChannelImpl.LJIILLIIL().LJI(getActivity(), new InstagramChannel(), sharePackageLJJ2, awemeLJIIIIZZ, str);
            }
            return null;
        }
        return null;
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        AbstractC1082920eB5 abstractC1082920eB5;
        boolean z;
        if (!new InstagramChannel().isInstalled(AppContextManager.INSTANCE.getApplicationContext())) {
            return false;
        }
        Aweme awemeLIZ = C1081400e8d.LIZ(this);
        if (awemeLIZ.getAwemeType() == 68) {
            return false;
        }
        InterfaceC1082590eAY interfaceC1082590eAY = this.k;
        if (!C1085280eEt.LIZ(DownloadModel.w, interfaceC1082590eAY) || (abstractC1082920eB5 = this.p) == null || abstractC1082920eB5.LJI() != 1) {
            return false;
        }
        C20722815wF c20722815wF = C20722815wF.LIZIZ;
        C1088580eKD c1088580eKD = new C1088580eKD(awemeLIZ);
        if (interfaceC1082590eAY == SceneType.longVideo) {
            z = true;
        } else {
            z = false;
        }
        c1088580eKD.LIZJ = z;
        if (c20722815wF.LJII(new C1088590eKE(c1088580eKD)).LIZ == ActionStatus.HIDDEN) {
            return false;
        }
        return true;
    }
}
