package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1082920eB5;
import X.C1081400e8d;
import X.C1085200eEl;
import X.C1HEQ;
import X.C244300qE;
import X.C963860b53;
import X.InterfaceC1081140e8D;
import android.os.Bundle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.JxContentManagerOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.share.ShareActionService;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ChannelUiKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;

/* loaded from: classes18.dex */
public final class LinkModel extends ShareChannelModel {
    public final ChannelKey u = ChannelKey.copyLink;
    public final int v = 3;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ShareChannelItem> LJIILIIL() {
        return LinkItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.InterfaceC1088310eJm
    public final C1HEQ LIZLLL() {
        if (LJJIIZ()) {
            return new C1HEQ("default", R.drawable.__res_0x7f0827f6, R.color.__res_0x7f0601ae, R.color.__res_0x7f0601ad);
        }
        return new C1HEQ("default", R.drawable.__res_0x7f082d67, R.color.__res_0x7f0601ae, R.color.__res_0x7f0601ad);
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        int iLJI;
        AbstractC1082920eB5 abstractC1082920eB5 = this.p;
        if (abstractC1082920eB5 != null) {
            iLJI = abstractC1082920eB5.LJI();
        } else {
            iLJI = -1;
        }
        Aweme awemeLIZ = C1081400e8d.LIZ(this);
        return ShareActionImpl.LJJJLIIL().LJJJJZ(iLJI, this.k, awemeLIZ);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJIJJ() {
        if (LJJIIZ()) {
            return new C1HEQ("default", R.drawable.__res_0x7f0827f6, R.color.__res_0x7f06028a, R.color.__res_0x7f060289);
        }
        return new C1HEQ("default", R.drawable.__res_0x7f082d69, R.color.__res_0x7f06028a, R.color.__res_0x7f060289);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJJI() {
        if (LJJIIZ()) {
            return new C1HEQ("default", R.drawable.__res_0x7f0827f5, R.drawable.__res_0x7f0827f5);
        }
        return new C1HEQ("default", R.drawable.__res_0x7f0830ab, R.drawable.__res_0x7f0830ab);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJJII() {
        return new C1HEQ("default", R.drawable.__res_0x7f082ebd, R.color.__res_0x7f0601ae, R.color.__res_0x7f0601ad);
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        if (LJJIIZ()) {
            return new C1HEQ("default", R.drawable.__res_0x7f0830e6, R.drawable.__res_0x7f0830e5);
        }
        return new C1HEQ("default", R.drawable.__res_0x7f08592c, R.drawable.__res_0x7f08592b);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        if (LJJIIJZLJL()) {
            return new C1085200eEl(R.string.__res_0x7f114f81, "default");
        }
        if (LJJIIZ()) {
            String str = C244300qE.LIZ;
            if (str == null || str.length() == 0) {
                str = "分享至";
            }
            return new C1085200eEl(str, "default");
        }
        return new C1085200eEl(R.string.__res_0x7f11804e, "default");
    }

    public final boolean LJJIIJZLJL() {
        SharePackage sharePackageLIZIZ;
        Bundle extras;
        AbstractC1082920eB5 abstractC1082920eB5 = this.p;
        if (abstractC1082920eB5 != null && (sharePackageLIZIZ = abstractC1082920eB5.LIZIZ()) != null && (extras = sharePackageLIZIZ.getExtras()) != null && extras.getBoolean("is_jingxuan_content_management")) {
            C963860b53 c963860b53 = JxContentManagerOpt.LIZ;
            if (JxContentManagerOpt.LIZJ) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean LJJIIZ() {
        AbstractC1082920eB5 abstractC1082920eB5 = this.p;
        if (abstractC1082920eB5 != null && abstractC1082920eB5.LJI() == 1 && this.o != ChannelUiKey.LANDSCAPE_UI_TYPE.getKey() && this.o != ChannelUiKey.LANDSCAPE_UI_TYPE_V2.getKey() && !MusicCardExtKt.LIZIZ(C1081400e8d.LIZIZ(this))) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final SheetAction LJIILL() {
        int iLJI = -1;
        if (!LJJIIZ() && !LJJIIJZLJL()) {
            SharePackage sharePackageLJJ = LJJ();
            if (sharePackageLJJ == null) {
                return null;
            }
            if (C1081400e8d.LIZIZ(this).getAwemeType() == 68) {
                sharePackageLJJ.getExtras().putInt("schema_type", 37);
            }
            AbstractC1082920eB5 abstractC1082920eB5 = this.p;
            if (abstractC1082920eB5 != null) {
                iLJI = abstractC1082920eB5.LJI();
            }
            if (MusicCardExtKt.LIZIZ(C1081400e8d.LIZIZ(this))) {
                iLJI = 57;
            }
            return ShareActionImpl.LJJJLIIL().LJI(iLJI, sharePackageLJJ);
        }
        SharePackage sharePackageLJJ2 = LJJ();
        if (sharePackageLJJ2 == null) {
            return null;
        }
        if (C1081400e8d.LIZIZ(this).getAwemeType() == 68) {
            sharePackageLJJ2.getExtras().putInt("schema_type", 37);
        }
        ShareActionService shareActionServiceLJJJLIIL = ShareActionImpl.LJJJLIIL();
        AbstractC1082920eB5 abstractC1082920eB52 = this.p;
        if (abstractC1082920eB52 != null) {
            iLJI = abstractC1082920eB52.LJI();
        }
        return shareActionServiceLJJJLIIL.LJJJJJL(iLJI, sharePackageLJJ2);
    }
}
