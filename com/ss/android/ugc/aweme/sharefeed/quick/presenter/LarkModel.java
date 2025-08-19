package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.C01Z8;
import X.C1081400e8d;
import X.C1085200eEl;
import X.C1085760eFf;
import X.C1390260mAn;
import X.C1HEQ;
import X.InterfaceC1081140e8D;
import X.InterfaceC1094210eTI;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.share.ShareChannelImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ext.LarkChannel;

/* loaded from: classes18.dex */
public final class LarkModel extends ShareChannelModel {
    public final ChannelKey u = ChannelKey.lark;
    public final int v = 1;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ShareChannelItem> LJIILIIL() {
        return LarkItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.InterfaceC1088310eJm
    public final C1HEQ LIZLLL() {
        return new C1HEQ("default", R.drawable.__res_0x7f0859a7, R.drawable.__res_0x7f0859a7);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final InterfaceC1094210eTI LJIILLIIL() {
        return ShareChannelImpl.LJI().LJ(C1081400e8d.LIZ(this));
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        return new C1085200eEl("飞书", "default");
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        return new C1HEQ("default", R.drawable.__res_0x7f0830e2, R.drawable.__res_0x7f0830e2);
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        if (!new LarkChannel().isInstalled(AppContextManager.INSTANCE.getApplicationContext()) || C1390260mAn.LJII(C1390260mAn.LJI(C1081400e8d.LIZ(this)), 32) || !C01Z8.LIZIZ.LIZ.getEnablePlatformShareLark()) {
            return false;
        }
        if (C1081400e8d.LIZ(this).isAwemeFromXiGua()) {
            return C1085760eFf.LIZ();
        }
        return true;
    }
}
