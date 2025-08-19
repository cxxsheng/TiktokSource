package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.C1081400e8d;
import X.C1085200eEl;
import X.C1085280eEt;
import X.C1088140eJV;
import X.C1088300eJl;
import X.C1HEQ;
import X.C21629519e6;
import X.InterfaceC1081140e8D;
import X.InterfaceC1082590eAY;
import android.os.Bundle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ReportModel extends ShareChannelModel {
    public static final List<? extends InterfaceC1082590eAY> w = CollectionsKt__CollectionsKt.listOf((Object[]) new SceneType[]{SceneType.landscape, SceneType.friendVisible, SceneType.forward, SceneType.longVideo, SceneType.privacyAwemeOrAuthor, SceneType.xiGua, SceneType.isprivate, SceneType.knowledge, SceneType.others});
    public final ChannelKey u = ChannelKey.report;
    public final int v = 3;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ShareChannelItem> LJIILIIL() {
        return ReportItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        return new C1085200eEl(R.string.__res_0x7f117601, "default");
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        return new C1HEQ("default", R.drawable.__res_0x7f083371, R.drawable.__res_0x7f083370);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.InterfaceC1088310eJm
    public final C1HEQ LIZLLL() {
        return new C1HEQ("default", R.drawable.__res_0x7f083014, R.color.__res_0x7f0601ae, R.color.__res_0x7f0601ad);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJIJJ() {
        return new C1HEQ("default", R.drawable.__res_0x7f083011, R.color.__res_0x7f06028a, R.color.__res_0x7f060289);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final SheetAction LJIILL() {
        Bundle extras;
        SharePackage sharePackageLJJ = LJJ();
        boolean z = false;
        if (sharePackageLJJ != null && (extras = sharePackageLJJ.getExtras()) != null) {
            z = extras.getBoolean(ExtraKey.privateType.getValue(), false);
        }
        SharePackage sharePackageLJJ2 = LJJ();
        if (sharePackageLJJ2 != null) {
            return ShareActionImpl.LJJJLIIL().LJIIZILJ(C1081400e8d.LIZJ(this), C1081400e8d.LIZ(this), sharePackageLJJ2, z);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1088300eJl LJJIIJ() {
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(C1081400e8d.LIZ(this));
        if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.isHardAd()) {
            return new C1088300eJl(C1088140eJV.LIZIZ.LIZLLL(0, 13500, null), "android_sort_report_ad_aweme");
        }
        return super.LJJIIJ();
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        Bundle extras;
        String string;
        Bundle extras2;
        String string2;
        InterfaceC1082590eAY interfaceC1082590eAY = this.k;
        Aweme awemeLIZ = C1081400e8d.LIZ(this);
        SharePackage sharePackageLJJ = LJJ();
        if (!C1085280eEt.LIZ(w, interfaceC1082590eAY) || interfaceC1082590eAY == SceneType.isprivate || C21629519e6.LJJJJLL(awemeLIZ)) {
            return false;
        }
        if (interfaceC1082590eAY == SceneType.landscape) {
            String str = "type_common";
            if (sharePackageLJJ != null && (extras2 = sharePackageLJJ.getExtras()) != null && (string2 = extras2.getString("share_panel_type", "type_common")) != null) {
                str = string2;
            }
            String str2 = "";
            if (sharePackageLJJ != null && (extras = sharePackageLJJ.getExtras()) != null && (string = extras.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
                str2 = string;
            }
            if (!Intrinsics.areEqual(str2, "landscape_mode") && !Intrinsics.areEqual(str, "type_landscape")) {
                return false;
            }
            return true;
        }
        if (interfaceC1082590eAY == SceneType.forward && awemeLIZ.isReversionForwardAweme()) {
            return false;
        }
        return true;
    }
}
