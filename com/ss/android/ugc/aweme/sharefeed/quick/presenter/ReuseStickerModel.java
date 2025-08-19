package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.C1081400e8d;
import X.C1085200eEl;
import X.C1085280eEt;
import X.C1HEQ;
import X.C21629519e6;
import X.C399590Fes;
import X.InterfaceC1081140e8D;
import X.InterfaceC1082590eAY;
import android.os.Bundle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import com.ss.ugc.aweme.PublishPlusAlienation;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes18.dex */
public final class ReuseStickerModel extends ShareChannelModel {
    public static final List<? extends InterfaceC1082590eAY> w = CollectionsKt__CollectionsKt.listOf((Object[]) new SceneType[]{SceneType.forward, SceneType.isprivate, SceneType.others, SceneType.privacyAwemeOrAuthor});
    public final ChannelKey u = ChannelKey.reuseSticker;
    public final int v = 3;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ShareChannelItem> LJIILIIL() {
        return ReuseStickerItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        return new C1085200eEl(R.string.__res_0x7f117693, "default");
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        return new C1HEQ("default", R.drawable.__res_0x7f083374, R.drawable.__res_0x7f083374);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.InterfaceC1088310eJm
    public final C1HEQ LIZLLL() {
        return new C1HEQ("default", R.drawable.__res_0x7f082d85, R.color.__res_0x7f0601ae, R.color.__res_0x7f0601ad);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJIJJ() {
        return new C1HEQ("default", R.drawable.__res_0x7f082d82, R.color.__res_0x7f06028a, R.color.__res_0x7f060289);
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
        return ShareActionImpl.LJJJLIIL().LJJIL(C399590Fes.LIZ(C1081400e8d.LIZ(this)), str);
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        InterfaceC1082590eAY interfaceC1082590eAY = this.k;
        Aweme awemeLIZ = C1081400e8d.LIZ(this);
        if (!C1085280eEt.LIZ(w, interfaceC1082590eAY)) {
            return false;
        }
        Aweme awemeLIZ2 = C399590Fes.LIZ(awemeLIZ);
        if (!awemeLIZ2.hasStickerID()) {
            return false;
        }
        if (interfaceC1082590eAY == SceneType.isprivate) {
            if (!awemeLIZ.hasStickerID() || !C21629519e6.LJJJJLL(awemeLIZ)) {
                return false;
            }
            return true;
        }
        if (interfaceC1082590eAY == SceneType.forward && !awemeLIZ.isReversionForwardAweme()) {
            return false;
        }
        PublishPlusAlienation publishPlusAlienation = awemeLIZ2.publishPlusAlienation;
        if (publishPlusAlienation != null && publishPlusAlienation.alienationType == 2) {
            return false;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("prop_id", awemeLIZ2.getStickerIDs());
        eventMapBuilderNewBuilder.appendParam("action_type", "show");
        eventMapBuilderNewBuilder.appendParam("group_id", awemeLIZ2.getAid());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("prop_reuse_icon", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sharefeed.quick.presenter.ReuseStickerModel", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.ReuseStickerModel", "canShow", "()Z", "0");
        return true;
    }
}
