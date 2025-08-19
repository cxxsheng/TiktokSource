package com.ss.android.ugc.aweme.refactor.douyin.live.share.channel;

import X.AbstractC1082920eB5;
import X.C0CZB;
import X.C1085200eEl;
import X.C1HEQ;
import X.InterfaceC1081140e8D;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LiveSaveQrCodeModel extends ShareChannelModel {
    public final ChannelKey u;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ChannelItem> LJIILIIL() {
        return Item.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        return new C1085200eEl(R.string.__res_0x7f11813f, "default");
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        return new C1HEQ("default", R.drawable.__res_0x7f0859af, R.drawable.__res_0x7f0859ae);
    }

    public LiveSaveQrCodeModel(AbstractC1082920eB5 commonModel) {
        Intrinsics.checkNotNullParameter(commonModel, "commonModel");
        this.u = ChannelKey.qrCode;
        this.d = new C0CZB("", new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "", 0);
        this.p = commonModel;
    }
}
