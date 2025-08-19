package com.ss.android.ugc.aweme.share;

import X.C0CZB;
import X.C1085200eEl;
import X.C1086610eH2;
import X.C1HEQ;
import X.InterfaceC1081140e8D;
import X.InterfaceC1094210eTI;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.ShareCommandParams;
import com.ss.android.ugc.aweme.share.qrcode.ShareDirectParams;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class OutsideShareChannelModel extends ShareChannelModel {
    public final InterfaceC1094210eTI u;
    public ShareCommandParams v;
    public ShareDirectParams w;
    public int x;
    public boolean y;

    @Override // X.AbstractC1069140dor
    public final Class<? extends ChannelItem> LJIILIIL() {
        return OutsideShareChannelItem.class;
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        return this.u.isInstalled(AppContextManager.INSTANCE.getApplicationContext());
    }

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return new C1086610eH2(this.u.key());
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        return new C1085200eEl(this.u.label(), "default");
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        int iLJIIJ = this.u.LJIIJ();
        return new C1HEQ(iLJIIJ, iLJIIJ);
    }

    public final void LJJIIJZLJL(ShareCommandParams shareCommandParams) {
        if (shareCommandParams == null) {
            return;
        }
        this.v = shareCommandParams;
        this.x = 2;
    }

    public OutsideShareChannelModel(InterfaceC1094210eTI showChannel) {
        Intrinsics.checkNotNullParameter(showChannel, "showChannel");
        this.u = showChannel;
        this.d = new C0CZB("", new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "", 0);
        this.y = true;
    }
}
