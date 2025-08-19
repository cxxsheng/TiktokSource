package com.ss.android.ugc.aweme.refactor.douyin.share;

import X.C0CZB;
import X.C1085200eEl;
import X.C1HEQ;
import X.InterfaceC1081140e8D;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.refactor.douyin.share.link.LinkShareChannelItem;
import com.ss.android.ugc.aweme.share.ShareLinkParams;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class LinkShareChannelModel extends ShareChannelModel {
    public final ShareLinkParams u;
    public final ChannelKey v;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.v;
    }

    @Override // X.AbstractC1069140dor
    public Class<? extends ChannelItem> LJIILIIL() {
        return LinkShareChannelItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        return new C1085200eEl(R.string.__res_0x7f11804e, "default");
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJJI() {
        return new C1HEQ("default", R.drawable.__res_0x7f0830ab, R.drawable.__res_0x7f0830ab);
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        return new C1HEQ("default", R.drawable.__res_0x7f08592c, R.drawable.__res_0x7f08592b);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJIJJ() {
        return new C1HEQ("default", R.drawable.__res_0x7f082d69, R.color.__res_0x7f06028a, R.color.__res_0x7f060289);
    }

    public LinkShareChannelModel(ShareLinkParams param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.u = param;
        this.d = new C0CZB("", new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "", 0);
        this.v = ChannelKey.copyLink;
    }
}
