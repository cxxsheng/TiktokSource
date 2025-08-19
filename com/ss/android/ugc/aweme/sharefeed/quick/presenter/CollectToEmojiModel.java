package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.C1081400e8d;
import X.C1085200eEl;
import X.C1HEQ;
import X.InterfaceC1081140e8D;
import android.os.Bundle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CollectToEmojiModel extends ShareChannelModel {
    public final ChannelKey u = ChannelKey.collectToEmoji;
    public final int v = 3;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ShareChannelItem> LJIILIIL() {
        return CollectToEmojiItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        return new C1085200eEl(R.string.__res_0x7f111a18, "collect_to_emoji");
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.InterfaceC1088310eJm
    public final C1HEQ LIZLLL() {
        return new C1HEQ("default", R.drawable.__res_0x7f082c4a, R.color.__res_0x7f0601ae, R.color.__res_0x7f0601ad);
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
        if (iIMServiceCreateIIMServicebyMonsterPlugin == null) {
            return false;
        }
        return iIMServiceCreateIIMServicebyMonsterPlugin.getEmojiService().LJIIJ(C1081400e8d.LIZ(this));
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJIJJ() {
        return new C1HEQ("default", R.drawable.__res_0x7f082c65, R.color.__res_0x7f06028a, R.color.__res_0x7f060289);
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        EmojiServiceProxy.get().LJII();
        return new C1HEQ("default", R.drawable.__res_0x7f081bf2, R.drawable.__res_0x7f081bf2);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final SheetAction LJIILL() {
        String string;
        String str;
        Bundle extras;
        Bundle extras2;
        String string2;
        SharePackage sharePackageLJJ = LJJ();
        String str2 = "";
        if (sharePackageLJJ != null && (extras2 = sharePackageLJJ.getExtras()) != null && (string2 = extras2.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
            str2 = string2;
        }
        SharePackage sharePackageLJJ2 = LJJ();
        if (sharePackageLJJ2 != null && (extras = sharePackageLJJ2.getExtras()) != null) {
            string = extras.getString("panel_type", "share_panel");
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(string, "share_panel")) {
            str = "single_click";
        } else {
            str = "long_press";
        }
        return ShareActionImpl.LJJJLIIL().LJJIJIL(C1081400e8d.LIZ(this), str2, str);
    }
}
