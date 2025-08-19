package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.C1081400e8d;
import X.C1085200eEl;
import X.C1088140eJV;
import X.C1088300eJl;
import X.C1HEQ;
import X.InterfaceC1081140e8D;
import android.os.Bundle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class SearchDislikePresenter extends ShareChannelModel {
    public final int u = 3;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return ChannelKey.searchDislike;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ChannelItem> LJIILIIL() {
        return CreateDisLikeItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.u;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        return new C1085200eEl(R.string.__res_0x7f118083);
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        return new C1HEQ("default", R.drawable.__res_0x7f0830bc, R.drawable.__res_0x7f0830bb);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJIJJ() {
        return new C1HEQ("default", R.drawable.__res_0x7f08309f, R.color.__res_0x7f06028a, R.color.__res_0x7f060289);
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        Object obj;
        Bundle extras;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(C1081400e8d.LIZ(this));
        if (awemeRawAdLIZIZ == null || !Intrinsics.areEqual(awemeRawAdLIZIZ.getShowAdLabel(), Boolean.TRUE)) {
            return false;
        }
        SharePackage sharePackageLJJ = LJJ();
        if (sharePackageLJJ != null && (extras = sharePackageLJJ.getExtras()) != null) {
            obj = extras.get("enter_from");
        } else {
            obj = null;
        }
        if (!Intrinsics.areEqual(obj, "general_search")) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final SheetAction LJIILL() {
        Serializable serializable;
        Object orDefault;
        String string;
        Bundle extras;
        SharePackage sharePackageLJJ = LJJ();
        HashMap map = null;
        if (sharePackageLJJ != null && (extras = sharePackageLJJ.getExtras()) != null) {
            serializable = extras.getSerializable(MiPushMessage.KEY_EXTRA);
        } else {
            serializable = null;
        }
        if (serializable instanceof HashMap) {
            map = (HashMap) serializable;
        }
        String str = "draw_ad";
        if (map != null && (orDefault = map.getOrDefault("tag", "draw_ad")) != null && (string = orDefault.toString()) != null) {
            str = string;
        }
        return ShareActionImpl.LJJJLIIL().LJIJJLI(C1081400e8d.LIZ(this), str);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1088300eJl LJJIIJ() {
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(C1081400e8d.LIZ(this));
        if (awemeRawAdLIZIZ != null && Intrinsics.areEqual(awemeRawAdLIZIZ.getShowAdLabel(), Boolean.TRUE)) {
            return new C1088300eJl(C1088140eJV.LIZIZ.LIZLLL(1, 17000, null), "android_sort_ad_dislike_aweme");
        }
        return super.LJJIIJ();
    }
}
