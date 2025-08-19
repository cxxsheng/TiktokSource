package com.ss.android.ugc.aweme.hotspot.share.longimage.channel;

import X.C0CZB;
import X.C1085200eEl;
import X.C1HEQ;
import X.InterfaceC1081140e8D;
import X.InterfaceC20708915u0;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LongImageChannelModel extends ShareChannelModel {
    public final InterfaceC20708915u0 u;
    public final ChannelKey v;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.v;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ChannelItem> LJIILIIL() {
        return LongImageChannelItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        return new C1085200eEl(R.string.__res_0x7f1172bc, "default");
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        return new C1HEQ("default", R.drawable.__res_0x7f08250f, R.drawable.__res_0x7f08250f);
    }

    public LongImageChannelModel(InterfaceC20708915u0 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.u = params;
        this.d = new C0CZB("", new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "", 0);
        this.v = ChannelKey.qrCode;
    }
}
