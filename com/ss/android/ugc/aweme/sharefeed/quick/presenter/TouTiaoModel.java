package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.C1081400e8d;
import X.C1085200eEl;
import X.C1085760eFf;
import X.C1390260mAn;
import X.C1HEQ;
import X.C21629519e6;
import X.InterfaceC1081140e8D;
import X.InterfaceC1094210eTI;
import android.os.Bundle;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.share.ShareChannelImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ext.ToutiaoChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

/* loaded from: classes18.dex */
public final class TouTiaoModel extends ShareChannelModel {
    public final ChannelKey u = ChannelKey.toutiao;
    public final int v = 1;

    static {
        ChannelKey channelKey = ChannelKey.f66default;
    }

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ShareChannelItem> LJIILIIL() {
        return TouTiaoItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.InterfaceC1088310eJm
    public final C1HEQ LIZLLL() {
        return new C1HEQ("default", R.drawable.__res_0x7f0859a9, R.drawable.__res_0x7f0859a9);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        return new C1085200eEl("今日头条", "default");
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        return new C1HEQ("default", R.drawable.__res_0x7f08337a, R.drawable.__res_0x7f08337a);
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
        SharePackage sharePackageLJJ2 = LJJ();
        if (sharePackageLJJ2 != null) {
            return ShareChannelImpl.LJI().LIZJ(getActivity(), C1081400e8d.LIZ(this), sharePackageLJJ2, str);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [T, java.lang.Boolean] */
    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        Aweme awemeLIZ = C1081400e8d.LIZ(this);
        if (!new ToutiaoChannel().isInstalled(AppContextManager.INSTANCE.getApplicationContext()) || C21629519e6.LJJIJ(awemeLIZ)) {
            return false;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        if (((Boolean) callScope.getCallResult().value).booleanValue() || C1390260mAn.LJII(C1390260mAn.LJI(awemeLIZ), 32)) {
            return false;
        }
        if (awemeLIZ.isAwemeFromXiGua()) {
            return C1085760eFf.LIZ();
        }
        return true;
    }
}
