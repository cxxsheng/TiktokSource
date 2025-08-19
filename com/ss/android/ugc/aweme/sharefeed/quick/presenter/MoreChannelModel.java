package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.C1085200eEl;
import X.C1HEQ;
import X.InterfaceC1081140e8D;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;

/* loaded from: classes18.dex */
public final class MoreChannelModel extends ShareChannelModel {
    public final ChannelKey u = ChannelKey.moreChannel;
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 717));

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ShareChannelItem> LJIILIIL() {
        return MoreChannelItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        return new C1085200eEl("更多分享", "default");
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJJI() {
        return new C1HEQ("default", R.drawable.__res_0x7f0859b0, R.drawable.__res_0x7f0859b0);
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        return new C1HEQ("default", R.drawable.__res_0x7f0830c6, R.drawable.__res_0x7f0830c6);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.InterfaceC1088310eJm
    public final C1HEQ LIZLLL() {
        return new C1HEQ("default", R.drawable.__res_0x7f082c41, R.color.__res_0x7f06028a, R.color.__res_0x7f060289);
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        if (getActivity() == null || ((List) this.v.getValue()).isEmpty()) {
            return false;
        }
        return true;
    }
}
