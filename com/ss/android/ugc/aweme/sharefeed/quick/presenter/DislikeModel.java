package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1082920eB5;
import X.C1081400e8d;
import X.C1082910eB4;
import X.C1085160eEh;
import X.C1085170eEi;
import X.C1085200eEl;
import X.C1085280eEt;
import X.C1088140eJV;
import X.C1088300eJl;
import X.C1363470lTa;
import X.C1HEQ;
import X.InterfaceC1081140e8D;
import X.InterfaceC1082590eAY;
import android.os.Bundle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.share.ShareExtService;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class DislikeModel extends ShareChannelModel {
    public static final List<? extends InterfaceC1082590eAY> x = CollectionsKt__CollectionsKt.listOf((Object[]) new SceneType[]{SceneType.forward, SceneType.landscape, SceneType.others, SceneType.xiGua, SceneType.miniLuna});
    public final String u = "new_style";
    public final ChannelKey v = ChannelKey.dislike;
    public final int w = 3;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.v;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ShareChannelItem> LJIILIIL() {
        return DislikeItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.w;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.InterfaceC1088310eJm
    public final C1HEQ LIZLLL() {
        return new C1HEQ("default", C1085160eEh.LIZ(), R.color.__res_0x7f0601ae, R.color.__res_0x7f0601ad);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJIJJ() {
        return new C1HEQ("default", C1085160eEh.LIZIZ(), R.color.__res_0x7f0601ae, R.color.__res_0x7f0601ad);
    }

    public final Aweme LJJIIJZLJL() {
        AbstractC1082920eB5 abstractC1082920eB5 = this.p;
        if ((abstractC1082920eB5 instanceof C1082910eB4) && abstractC1082920eB5 != null) {
            Intrinsics.checkNotNull(abstractC1082920eB5, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.LunaCommonModel");
            return ((C1082910eB4) abstractC1082920eB5).LJIIIIZZ();
        }
        return C1081400e8d.LIZIZ(this);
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

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final SheetAction LJIILL() {
        Bundle extras;
        String string;
        SharePackage sharePackageLJJ = LJJ();
        String str = "";
        if (sharePackageLJJ != null && (extras = sharePackageLJJ.getExtras()) != null && (string = extras.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
            str = string;
        }
        SharePackage sharePackageLJJ2 = LJJ();
        if (sharePackageLJJ2 != null) {
            return ShareActionImpl.LJJJLIIL().LJIILIIL(0, 0, LJJIIJZLJL(), sharePackageLJJ2, str, "click_share_button", "");
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        C1081400e8d.LIZLLL(this).getExtras().getString(ExtraKey.enterFrom.getValue(), "");
        C1085170eEi c1085170eEi = C1085160eEh.LIZ;
        return new C1085200eEl(C1085160eEh.LIZ.LIZIZ(), "default");
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1088300eJl LJJIIJ() {
        if (LJJIIJZLJL().isAd()) {
            return new C1088300eJl(C1088140eJV.LIZIZ.LIZLLL(0, 14000, null), "android_sort_dislike_ad_aweme");
        }
        return super.LJJIIJ();
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        ShareExtService shareExtServiceExtService;
        Bundle extras;
        String string;
        Bundle extras2;
        String string2;
        SharePackage sharePackageLJJ = LJJ();
        InterfaceC1082590eAY interfaceC1082590eAY = this.k;
        Aweme awemeLJJIIJZLJL = LJJIIJZLJL();
        if (!C1085280eEt.LIZ(x, interfaceC1082590eAY)) {
            return false;
        }
        String str = "";
        if (sharePackageLJJ != null && (extras2 = sharePackageLJJ.getExtras()) != null && (string2 = extras2.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
            str = string2;
        }
        if (Intrinsics.areEqual(str, "close_friends_moment")) {
            return false;
        }
        if (interfaceC1082590eAY == SceneType.landscape) {
            String str2 = "type_common";
            if (sharePackageLJJ != null && (extras = sharePackageLJJ.getExtras()) != null && (string = extras.getString("share_panel_type", "type_common")) != null) {
                str2 = string;
            }
            if (!Intrinsics.areEqual(str, "landscape_mode") && !Intrinsics.areEqual(str2, "type_landscape")) {
                return false;
            }
            return true;
        }
        if ((interfaceC1082590eAY == SceneType.forward && !awemeLJJIIJZLJL.isReversionForwardAweme()) || (shareExtServiceExtService = ShareProxyService.extService()) == null || !shareExtServiceExtService.LJFF(awemeLJJIIJZLJL, str, "click_share_button") || Intrinsics.areEqual(str, "general_search")) {
            return false;
        }
        return true;
    }
}
