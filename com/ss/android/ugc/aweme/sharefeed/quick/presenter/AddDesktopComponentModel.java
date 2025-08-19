package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.C1081400e8d;
import X.C1085200eEl;
import X.C1HEQ;
import X.C21629519e6;
import X.InterfaceC1081140e8D;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.api.experiment.UgSharePanelAwemeWidgetExp;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;

/* loaded from: classes19.dex */
public final class AddDesktopComponentModel extends ShareChannelModel {
    public final ChannelKey u = ChannelKey.addDesktopComponent;
    public final int v = 3;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ShareChannelItem> LJIILIIL() {
        return AddDesktopComponentItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final SheetAction LJIILL() {
        return ShareActionImpl.LJJJLIIL().LIZ(C1081400e8d.LIZ(this));
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        return new C1085200eEl(R.string.__res_0x7f117ff5, ChannelKey.addDesktopComponent.getValue());
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        return new C1HEQ(R.drawable.__res_0x7f085926, R.drawable.__res_0x7f085925);
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        if (C21629519e6.LJJJJLL(C1081400e8d.LIZ(this)) || !((Boolean) UgSharePanelAwemeWidgetExp.LIZ.getValue()).booleanValue()) {
            return false;
        }
        DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Default_");
        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
        if (strTryGetDeviceId == null) {
            strTryGetDeviceId = "empty";
        }
        sb.append(strTryGetDeviceId);
        sb.append('_');
        sb.append(System.currentTimeMillis());
        return DesktopAppManager.LIZIZ(desktopAppManager, new DesktopRequestData("ug_aweme_desktop", "share_panel", "none_guide", "passAll", "0", StringBuilderCache.release(sb), null));
    }
}
