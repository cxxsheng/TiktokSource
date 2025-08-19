package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.C0G0D;
import X.C1081400e8d;
import X.C1085200eEl;
import X.C1085280eEt;
import X.C1086210eGO;
import X.C1088300eJl;
import X.C1HEQ;
import X.C21629519e6;
import X.C818910Vxe;
import X.InterfaceC1081140e8D;
import X.InterfaceC1082590eAY;
import android.os.Bundle;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.commerce.service.models.BaseDetailPromotion;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class DouShopModel extends ShareChannelModel {
    public static final List<? extends InterfaceC1082590eAY> w = CollectionsKt__CollectionsKt.listOf((Object[]) new SceneType[]{SceneType.privacyAwemeOrAuthor, SceneType.others});
    public final ChannelKey u = ChannelKey.douShop;
    public final int v = 3;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ShareChannelItem> LJIILIIL() {
        return DouShopItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        return new C1085200eEl(R.string.__res_0x7f1125b5, "default");
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1088300eJl LJJIIJ() {
        return C1086210eGO.LIZ().LIZ(C1081400e8d.LIZ(this), this.u);
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        return new C1HEQ("default", R.drawable.__res_0x7f085927, R.drawable.__res_0x7f085927);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.InterfaceC1088310eJm
    public final C1HEQ LIZLLL() {
        return new C1HEQ("default", R.drawable.__res_0x7f08301b, R.color.__res_0x7f0601ae, R.color.__res_0x7f0601ad);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJIJJ() {
        return new C1HEQ("default", R.drawable.__res_0x7f08301a, R.color.__res_0x7f06028a, R.color.__res_0x7f060289);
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
        return ShareActionImpl.LJJJLIIL().LJ(C1081400e8d.LIZ(this), getActivity(), LJJIIJZLJL(str), str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v40, types: [T, java.lang.Boolean] */
    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        Aweme awemeLIZ = C1081400e8d.LIZ(this);
        if (!C1085280eEt.LIZ(w, this.k)) {
            return false;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        if (((Boolean) callScope.getCallResult().value).booleanValue() || awemeLIZ.isLiveReplay() || PhotosService.LIZIZ.LJJJ().isSlides(awemeLIZ)) {
            return false;
        }
        if (awemeLIZ.getAwemeType() == 108 && awemeLIZ.getVideoControl() != null) {
            VideoControl videoControl = awemeLIZ.getVideoControl();
            Intrinsics.checkNotNull(videoControl);
            if (!C0G0D.LIZLLL(videoControl.allowDouplus)) {
                return false;
            }
        }
        if ((!AccountProxyService.userService().isLogin() || !ComplianceServiceProvider.teenModeService().isTeenModeON()) && awemeLIZ.getPromotion() != null && awemeLIZ.getStatus() != null && C818910Vxe.LIZ.LJ().getCache().booleanValue()) {
            AwemeStatus status = awemeLIZ.getStatus();
            Intrinsics.checkNotNull(status);
            if (status.isWithGoods() && awemeLIZ.getPromotion() != null) {
                SimplePromotion promotion = awemeLIZ.getPromotion();
                Intrinsics.checkNotNull(promotion);
                long promotionSource = promotion.getPromotionSource();
                if (promotionSource == BaseDetailPromotion.SourceType.GAME.getType() || promotionSource == BaseDetailPromotion.SourceType.EASY_GO.getType() || promotionSource == BaseDetailPromotion.SourceType.EASY_GO_SELECTED.getType() || promotionSource == BaseDetailPromotion.SourceType.XIAO_DIAN.getType()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean LJJIIZ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (Intrinsics.areEqual("personal_homepage", enterFrom)) {
            if (C1081400e8d.LIZ(this).getIsFromDouPlusGuideAnimate() || C1081400e8d.LIZ(this).getIsFromDouPlusBubbleGuide()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean LJJIIJZLJL(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (LJJIIZ(enterFrom)) {
            return true;
        }
        if ((Intrinsics.areEqual(enterFrom, "homepage_follow") || Intrinsics.areEqual(enterFrom, "homepage_familiar") || Intrinsics.areEqual(enterFrom, "homepage_fresh") || Intrinsics.areEqual(enterFrom, "message")) && C21629519e6.LJJJJLL(C1081400e8d.LIZ(this)) && C1081400e8d.LIZ(this).getIsFromDouPlusGuideAnimate()) {
            return true;
        }
        return false;
    }
}
