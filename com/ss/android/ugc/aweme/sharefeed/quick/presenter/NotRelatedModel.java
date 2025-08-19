package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.C1081400e8d;
import X.C1085160eEh;
import X.C1085200eEl;
import X.C1363470lTa;
import X.C1HEQ;
import X.InterfaceC1081140e8D;
import android.os.Bundle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class NotRelatedModel extends ShareChannelModel {
    public final String u = "new_style";
    public final ChannelKey v = ChannelKey.notRelated;
    public final int w = 3;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.v;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ShareChannelItem> LJIILIIL() {
        return NotRelatedItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.w;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        C1085200eEl c1085200eEl = new C1085200eEl(0, "default");
        c1085200eEl.LIZJ = "不感兴趣";
        return c1085200eEl;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.InterfaceC1088310eJm
    public final C1HEQ LIZLLL() {
        return new C1HEQ("default", C1085160eEh.LIZ(), R.color.__res_0x7f0601ae, R.color.__res_0x7f0601ad);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final SheetAction LJIILL() {
        SharePackage sharePackageLJJ = LJJ();
        if (sharePackageLJJ != null) {
            return ShareActionImpl.LJJJLIIL().LJJJI(C1081400e8d.LIZ(this), getActivity(), sharePackageLJJ);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJIJJ() {
        return new C1HEQ("default", C1085160eEh.LIZIZ(), R.color.__res_0x7f0601ae, R.color.__res_0x7f0601ad);
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        int iLIZJ = C1085160eEh.LIZJ();
        int iLIZLLL = C1085160eEh.LIZLLL();
        if (C1363470lTa.LIZJ) {
            return new C1HEQ(this.u, R.drawable.__res_0x7f083359, R.drawable.__res_0x7f083359);
        }
        return new C1HEQ("default", iLIZLLL, iLIZJ);
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        Bundle extras;
        String string;
        SharePackage sharePackageLJJ = LJJ();
        String str = "";
        if (sharePackageLJJ != null && (extras = sharePackageLJJ.getExtras()) != null && (string = extras.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
            str = string;
        }
        return Intrinsics.areEqual(str, "recommend_page");
    }
}
