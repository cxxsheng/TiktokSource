package com.ss.android.ugc.aweme.share.qrcode;

import X.AbstractC1069140dor;
import X.C1086610eH2;
import X.InterfaceC1081140e8D;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.share.DecorateQrChannel;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class QrAdapterChannelModel extends AbstractC1069140dor {
    public final DecorateQrChannel j;

    @Override // X.AbstractC1069140dor
    public final Class<? extends ChannelItem> LJIILIIL() {
        return QrAdapterChannelItem.class;
    }

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return new C1086610eH2(this.j.key());
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        if (!this.j.isInstalled(AppContextManager.INSTANCE.getApplicationContext())) {
            return false;
        }
        return true;
    }

    public QrAdapterChannelModel(DecorateQrChannel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.j = channel;
    }
}
