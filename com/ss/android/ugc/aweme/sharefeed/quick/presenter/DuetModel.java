package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.C1081400e8d;
import X.C1085200eEl;
import X.C1085280eEt;
import X.C1088580eKD;
import X.C1088590eKE;
import X.C1HEQ;
import X.C20722815wF;
import X.C21629519e6;
import X.C399560Fep;
import X.InterfaceC1081140e8D;
import X.InterfaceC1082590eAY;
import android.os.Bundle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.DuetMobEventConfig;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes18.dex */
public final class DuetModel extends ShareChannelModel {
    public static final List<? extends InterfaceC1082590eAY> w = CollectionsKt__CollectionsKt.listOf((Object[]) new SceneType[]{SceneType.isprivate, SceneType.forward, SceneType.friendVisible, SceneType.privacyAwemeOrAuthor, SceneType.others});
    public final ChannelKey u = ChannelKey.duet;
    public final int v = 3;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ShareChannelItem> LJIILIIL() {
        return DuetItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        return new C1085200eEl(R.string.__res_0x7f1126b6, "default");
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJJI() {
        return new C1HEQ("default", R.drawable.__res_0x7f0859a4, R.drawable.__res_0x7f0859a4);
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        return new C1HEQ("default", R.drawable.__res_0x7f082769, R.drawable.__res_0x7f082769);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.InterfaceC1088310eJm
    public final C1HEQ LIZLLL() {
        return new C1HEQ("default", R.drawable.__res_0x7f082c6f, R.color.__res_0x7f0601ae, R.color.__res_0x7f0601ad);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJIJJ() {
        return new C1HEQ("default", R.drawable.__res_0x7f082c6c, R.color.__res_0x7f06028a, R.color.__res_0x7f060289);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final SheetAction LJIILL() {
        Bundle extras;
        String string;
        SharePackage sharePackageLJJ = LJJ();
        String str = "";
        if (sharePackageLJJ != null && (extras = sharePackageLJJ.getExtras()) != null && (string = extras.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
            str = string;
        }
        return ShareActionImpl.LJJJLIIL().LJJJJL(C399560Fep.LIZ(C1081400e8d.LIZ(this)), str);
    }

    public final boolean LJJIIJZLJL() {
        boolean z = false;
        if (!C1085280eEt.LIZ(w, this.k) || C21629519e6.LJIILIIL(C1081400e8d.LIZ(this))) {
            return false;
        }
        Aweme awemeLIZ = C399560Fep.LIZ(C1081400e8d.LIZ(this));
        C20722815wF c20722815wF = C20722815wF.LIZIZ;
        C1088580eKD c1088580eKD = new C1088580eKD(awemeLIZ);
        if (this.k == SceneType.longVideo) {
            z = true;
        }
        c1088580eKD.LIZJ = z;
        return c20722815wF.LJI(new C1088590eKE(c1088580eKD));
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        String string;
        Bundle extras;
        String string2;
        Bundle extras2;
        IExternalService.Companion companion = IExternalService.Companion;
        if (IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().isFixVideoDuetEntrance() || IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().isHtsStrengthenShootSameEntrance()) {
            return true;
        }
        boolean zLJJIIJZLJL = LJJIIJZLJL();
        if (zLJJIIJZLJL) {
            SharePackage sharePackageLJJ = LJJ();
            String str = "";
            if (sharePackageLJJ == null || (extras2 = sharePackageLJJ.getExtras()) == null || (string = extras2.getString("enter_from", "")) == null) {
                string = "";
            }
            SharePackage sharePackageLJJ2 = LJJ();
            if (sharePackageLJJ2 != null && (extras = sharePackageLJJ2.getExtras()) != null && (string2 = extras.getString("enter_method", "")) != null) {
                str = string2;
            }
            String aid = C1081400e8d.LIZ(this).duetOriginItemId;
            if (aid == null) {
                aid = C1081400e8d.LIZ(this).getAid();
            }
            IExternalService.Companion.getOrDefault$default(companion, null, 1, null).duetAndDuetSingService().mobEvent(new DuetMobEventConfig("duet_entrance_show", aid, C1081400e8d.LIZ(this).getAid(), 0, str, string, null, null, null, null, "duet", null, Integer.valueOf(C21629519e6.LIZJ(C1081400e8d.LIZ(this)))));
        }
        return zLJJIIJZLJL;
    }
}
