package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.C1081320e8V;
import X.C1081400e8d;
import X.C1085200eEl;
import X.C1085280eEt;
import X.C1088140eJV;
import X.C1088300eJl;
import X.C1HEQ;
import X.InterfaceC1081140e8D;
import X.InterfaceC1082590eAY;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* loaded from: classes18.dex */
public final class TopModel extends ShareChannelModel {
    public static final List<? extends InterfaceC1082590eAY> w = CollectionsKt__CollectionsJVMKt.listOf(SceneType.others);
    public final ChannelKey u = ChannelKey.enterpriseTop;
    public final int v = 3;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ShareChannelItem> LJIILIIL() {
        return TopItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final SheetAction LJIILL() {
        return ShareActionImpl.LJJJLIIL().LJJIIJ(C1081400e8d.LIZ(this));
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        if (!C1081400e8d.LIZIZ(this).isTop()) {
            return new C1085200eEl(R.string.__res_0x7f118cee, "default");
        }
        return new C1085200eEl(R.string.__res_0x7f116344, "un_pin");
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        if (!C1081400e8d.LIZIZ(this).isTop()) {
            return new C1HEQ("default", R.drawable.__res_0x7f083379, R.drawable.__res_0x7f083379);
        }
        return new C1HEQ("un_pin", R.drawable.__res_0x7f08337b, R.drawable.__res_0x7f08337b);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.InterfaceC1088310eJm
    public final C1HEQ LIZLLL() {
        if (!C1081400e8d.LIZIZ(this).isTop()) {
            return new C1HEQ("default", R.drawable.__res_0x7f082aff, R.color.__res_0x7f0601ae, R.color.__res_0x7f0601ad);
        }
        return new C1HEQ("un_pin", R.drawable.__res_0x7f082b04, R.color.__res_0x7f0601ae, R.color.__res_0x7f0601ad);
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        InterfaceC1082590eAY interfaceC1082590eAY = this.k;
        Aweme awemeLIZ = C1081400e8d.LIZ(this);
        if (!C1085280eEt.LIZ(w, interfaceC1082590eAY)) {
            return false;
        }
        ShareDependService.LIZ.getClass();
        if (C1081320e8V.LIZ().LJ(awemeLIZ) == 0 || awemeLIZ.isLiveReplay()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJIJJ() {
        if (!C1081400e8d.LIZIZ(this).isTop()) {
            return new C1HEQ("default", R.drawable.__res_0x7f082afc, R.color.__res_0x7f06028a, R.color.__res_0x7f060289);
        }
        return new C1HEQ("un_pin", R.drawable.__res_0x7f082b00, R.color.__res_0x7f06028a, R.color.__res_0x7f060289);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJJII() {
        if (!C1081400e8d.LIZIZ(this).isTop()) {
            return new C1HEQ("default", R.drawable.__res_0x7f082afe, R.color.__res_0x7f0601ae, R.color.__res_0x7f0601ad);
        }
        return new C1HEQ("un_pin", R.drawable.__res_0x7f082b03, R.color.__res_0x7f0601ae, R.color.__res_0x7f0601ad);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1088300eJl LJJIIJ() {
        ShareDependService.LIZ.getClass();
        if (C1081320e8V.LIZ().LJ(C1081400e8d.LIZ(this)) == 1) {
            return new C1088300eJl(C1088140eJV.LIZIZ.LIZLLL(0, 13000, null), "android_sort_stick_top_commerce");
        }
        return super.LJJIIJ();
    }
}
