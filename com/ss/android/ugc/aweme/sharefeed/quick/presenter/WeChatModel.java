package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1082920eB5;
import X.C1081400e8d;
import X.C1085200eEl;
import X.C1295080jhH;
import X.C1390260mAn;
import X.C1HEQ;
import X.InterfaceC1081140e8D;
import X.InterfaceC1094210eTI;
import android.os.Bundle;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.model.ShareSettings;
import com.ss.android.ugc.aweme.share.AllSceneShareChannelImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;

/* loaded from: classes18.dex */
public final class WeChatModel extends ShareChannelModel {
    public final ChannelKey u = ChannelKey.weixin;
    public final int v = 1;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ShareChannelItem> LJIILIIL() {
        return WeChatItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.InterfaceC1088310eJm
    public final C1HEQ LIZLLL() {
        return new C1HEQ(R.drawable.__res_0x7f0859b2, (Integer) null);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        return new C1085200eEl("微信好友", "default");
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        return new C1HEQ("default", R.drawable.__res_0x7f083273, R.drawable.__res_0x7f083273);
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        if (!new WechatChannel().isInstalled(AppContextManager.INSTANCE.getApplicationContext())) {
            return false;
        }
        AbstractC1082920eB5 abstractC1082920eB5 = this.p;
        if (abstractC1082920eB5 != null && abstractC1082920eB5.LJI() == 1 && C1390260mAn.LJII(C1390260mAn.LJI(C1081400e8d.LIZ(this)), 32)) {
            return false;
        }
        return true;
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
            ShareSettings shareSettings = C1295080jhH.LIZJ().c;
            if (shareSettings != null && shareSettings.LJJLJ()) {
                return AllSceneShareChannelImpl.LJIILLIIL().LIZIZ(new WechatChannel(), abstractC1082920eB5, str);
            }
            return AllSceneShareChannelImpl.LJIILLIIL().LJ(abstractC1082920eB5, str);
        }
        return null;
    }
}
