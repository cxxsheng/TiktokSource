package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1066610dkm;
import X.AbstractC1088120eJT;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;

/* loaded from: classes19.dex */
public final class AddDesktopComponentItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "AddDesktopComponentItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new AbstractC1088120eJT() { // from class: X.0fCu
            @Override // X.AbstractC1066610dkm
            public final InterfaceC1081140e8D Y() {
                return ChannelKey.addDesktopComponent;
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final void b0() {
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
                DesktopRequestData desktopRequestData = new DesktopRequestData("ug_aweme_desktop", "share_panel", "none_guide", "passAll", "0", StringBuilderCache.release(sb), null);
                desktopAppManager.getClass();
                DesktopAppManager.LIZ(desktopRequestData, null, true, null, null);
            }
        };
    }

    public AddDesktopComponentItem(int i) {
        super(i);
    }
}
