package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.C1081400e8d;
import X.C1085200eEl;
import X.C1085280eEt;
import X.C1HEQ;
import X.InterfaceC1081140e8D;
import X.InterfaceC1082590eAY;
import android.os.Bundle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dislike.FeedDislikeHelperKt;
import com.ss.android.ugc.aweme.downgradeimpl.GoldLikeInteractionDowngradeImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.share.ShareActionService;
import com.ss.android.ugc.aweme.share.ShareExtService;
import com.ss.android.ugc.aweme.share.ShareFlavorServiceImpl;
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
public final class CollectModel extends ShareChannelModel {
    public static final List<? extends InterfaceC1082590eAY> w = CollectionsKt__CollectionsKt.listOf((Object[]) new SceneType[]{SceneType.landscape, SceneType.friendVisible, SceneType.forward, SceneType.longVideo, SceneType.privacyAwemeOrAuthor, SceneType.xiGua, SceneType.isprivate, SceneType.knowledge, SceneType.others});
    public final ChannelKey u = ChannelKey.collect;
    public final int v = 3;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ShareChannelItem> LJIILIIL() {
        return CollectItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.InterfaceC1088310eJm
    public final C1HEQ LIZLLL() {
        if (C1081400e8d.LIZIZ(this).isCollected()) {
            return new C1HEQ("sub_cancel", R.drawable.__res_0x7f082f10, R.color.Secondary, R.color.Secondary);
        }
        return new C1HEQ("default", R.drawable.__res_0x7f082f17, R.color.__res_0x7f0601ae, R.color.__res_0x7f0601ad);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJIJJ() {
        if (C1081400e8d.LIZIZ(this).isCollected()) {
            return new C1HEQ("sub_cancel", R.drawable.__res_0x7f082f10, R.color.Secondary, R.color.Secondary);
        }
        return new C1HEQ("default", R.drawable.__res_0x7f082f12, R.color.__res_0x7f06028a, R.color.__res_0x7f060289);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        if (C1081400e8d.LIZIZ(this).isCollected()) {
            ShareFlavorServiceImpl.LJ().LIZJ();
            return new C1085200eEl(R.string.__res_0x7f110fa0, "sub_cancel");
        }
        ShareFlavorServiceImpl.LJ().LIZIZ();
        return new C1085200eEl(R.string.__res_0x7f118616, "default");
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        if (C1081400e8d.LIZIZ(this).isCollected()) {
            return new C1HEQ("sub_cancel", R.drawable.__res_0x7f0859d2, R.drawable.__res_0x7f0859d1);
        }
        return new C1HEQ("default", R.drawable.__res_0x7f0859d8, R.drawable.__res_0x7f0859d7);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final SheetAction LJIILL() {
        Aweme forwardItem;
        Bundle extras;
        Bundle extras2;
        String string;
        SharePackage sharePackageLJJ = LJJ();
        String str = "";
        if (sharePackageLJJ != null && (extras2 = sharePackageLJJ.getExtras()) != null && (string = extras2.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
            str = string;
        }
        SharePackage sharePackageLJJ2 = LJJ();
        int i = 0;
        if (sharePackageLJJ2 != null && (extras = sharePackageLJJ2.getExtras()) != null) {
            i = extras.getInt(ExtraKey.isLandscapeFirst.getValue(), 0);
        }
        SharePackage sharePackageLJJ3 = LJJ();
        if (sharePackageLJJ3 != null) {
            ShareActionService shareActionServiceLJJJLIIL = ShareActionImpl.LJJJLIIL();
            Aweme awemeLIZ = C1081400e8d.LIZ(this);
            if (awemeLIZ.isForwardAweme() && awemeLIZ.isReversionForwardAweme() && awemeLIZ.getForwardItem() != null) {
                Aweme forwardItem2 = awemeLIZ.getForwardItem();
                Intrinsics.checkNotNull(forwardItem2);
                if (!forwardItem2.isDelete() && (forwardItem = awemeLIZ.getForwardItem()) != null) {
                    forwardItem.setInnerForwardAweme(true);
                    forwardItem.setRepostUserId(awemeLIZ.getAuthorUid());
                    forwardItem.setRepostGroupId(awemeLIZ.getAid());
                    awemeLIZ = forwardItem;
                }
            }
            return shareActionServiceLJJJLIIL.LJIJI(i, awemeLIZ, sharePackageLJJ3, str);
        }
        return null;
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        ShareExtService shareExtServiceExtService;
        String string;
        Bundle extras;
        Bundle extras2;
        String string2;
        Bundle extras3;
        String string3;
        Aweme awemeLIZ = C1081400e8d.LIZ(this);
        SharePackage sharePackageLJJ = LJJ();
        InterfaceC1082590eAY interfaceC1082590eAY = this.k;
        if (!C1085280eEt.LIZ(w, interfaceC1082590eAY)) {
            return false;
        }
        String str = "";
        if (sharePackageLJJ != null && (extras3 = sharePackageLJJ.getExtras()) != null && (string3 = extras3.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
            str = string3;
        }
        IGoldLikeInteraction iGoldLikeInteractionLIZ = GoldLikeInteractionDowngradeImpl.LIZ();
        if (ShareProxyService.shareService().isRemoveShareAndNewLongPressPanelFavoriteBtn() && !FeedDislikeHelperKt.LIZJ(awemeLIZ, str) && (iGoldLikeInteractionLIZ == null || !iGoldLikeInteractionLIZ.shouldHideCollectFeedButton(awemeLIZ))) {
            return false;
        }
        if (interfaceC1082590eAY == SceneType.isprivate) {
            return true;
        }
        if (interfaceC1082590eAY == SceneType.landscape) {
            String str2 = "type_common";
            if (sharePackageLJJ != null && (extras2 = sharePackageLJJ.getExtras()) != null && (string2 = extras2.getString("share_panel_type", "type_common")) != null) {
                str2 = string2;
            }
            if (Intrinsics.areEqual(str, "landscape_mode") || Intrinsics.areEqual(str2, "type_landscape")) {
                if (sharePackageLJJ != null && (extras = sharePackageLJJ.getExtras()) != null) {
                    string = extras.getString(ExtraKey.videoSource.getValue(), "douyin");
                } else {
                    string = null;
                }
                if (Intrinsics.areEqual(string, "douyin")) {
                    return true;
                }
            }
            return false;
        }
        if ((interfaceC1082590eAY == SceneType.forward && !awemeLIZ.isReversionForwardAweme()) || (shareExtServiceExtService = ShareProxyService.extService()) == null || !shareExtServiceExtService.LJJIIJ(awemeLIZ)) {
            return false;
        }
        return true;
    }
}
