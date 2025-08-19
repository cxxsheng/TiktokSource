package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1066610dkm;
import X.AbstractC1088120eJT;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.ies.hunter.popup.HunterPopup;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.dislike.ab.DislikePopupSettings;
import com.ss.android.ugc.aweme.dislike.ab.FeedDislikeInterestDialogAb;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class DislikeItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DislikeItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new AbstractC1088120eJT() { // from class: X.0eDX
            public final ChannelKey d = ChannelKey.dislike;

            @Override // X.AbstractC1066610dkm
            public final InterfaceC1081140e8D Y() {
                return this.d;
            }

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onUnBind() {
                EventBusWrapper.unregister(this);
                super.onUnBind();
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final boolean X() {
                ShareChannelModel shareChannelModel;
                SharePackage sharePackageLJJ;
                Bundle extras;
                String string;
                Aweme awemeLIZIZ;
                AbstractC1069140dor abstractC1069140dorZ = Z();
                if (abstractC1069140dorZ instanceof ShareChannelModel) {
                    shareChannelModel = (ShareChannelModel) abstractC1069140dorZ;
                } else {
                    shareChannelModel = null;
                }
                if (shareChannelModel != null && (sharePackageLJJ = shareChannelModel.LJJ()) != null && (extras = sharePackageLJJ.getExtras()) != null && (string = extras.getString(ExtraKey.enterFrom.getValue(), "")) != null && string.equals("homepage_hot") && !ComplianceBusinessServiceImpl.LIZ().isPersonalRecommendOn() && !TeenModeBusinessServiceImpl.LIZLLL().isTeenModeOn() && AccountProxyService.userService().isLogin() && ((Boolean) FeedDislikeInterestDialogAb.LIZ.getValue()).booleanValue()) {
                    HunterPopup.Companion companion = HunterPopup.Companion;
                    Context context = getQContext().context();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((String) DislikePopupSettings.LIZ.getValue());
                    sb.append("&enter_method=click_share_button");
                    Uri uri = Uri.parse(StringBuilderCache.release(sb));
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                    companion.showPopup(context, uri, null, null);
                    AbstractC1082920eB5 abstractC1082920eB5F0 = AbstractC1088120eJT.f0(Z());
                    if ((abstractC1082920eB5F0 instanceof C1082910eB4) && abstractC1082920eB5F0 != null) {
                        AbstractC1082920eB5 abstractC1082920eB5F02 = AbstractC1088120eJT.f0(Z());
                        Intrinsics.checkNotNull(abstractC1082920eB5F02, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.LunaCommonModel");
                        awemeLIZIZ = ((C1082910eB4) abstractC1082920eB5F02).LJIIIIZZ();
                    } else {
                        awemeLIZIZ = C1081400e8d.LIZIZ(Z());
                    }
                    String string2 = AbstractC1088120eJT.i0(Z()).getExtras().getString(ExtraKey.enterFrom.getValue(), "");
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    C19P2.LIZ(awemeLIZIZ, string2, "click_share_button");
                    return true;
                }
                return super.X();
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                super.onBind(qModel);
                EventBusWrapper.register(this);
            }
        };
    }

    public DislikeItem(int i) {
        super(i);
    }
}
