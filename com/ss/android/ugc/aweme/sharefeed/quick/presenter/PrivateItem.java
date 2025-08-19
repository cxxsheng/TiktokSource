package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1066610dkm;
import X.AbstractC1088120eJT;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commerce.AwemeCommerceStruct;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.utils.AwemeStatusUtils;
import com.ss.android.ugc.aweme.profile.model.CommerceUserInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import com.ss.ugc.aweme.XiGuaBaseInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class PrivateItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PrivateItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new AbstractC1088120eJT() { // from class: X.0eIu
            public final ChannelKey d = ChannelKey.privateSetting;

            @Override // X.AbstractC1066610dkm
            public final InterfaceC1081140e8D Y() {
                return this.d;
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final boolean W() {
                IAccountUserService iAccountUserServiceUserService;
                User curUser;
                CommerceUserInfo commerceUserInfo;
                AwemeCommerceStruct commerceVideoAuthInfo;
                Aweme awemeLIZIZ = C1081400e8d.LIZIZ(Z());
                if (C21629519e6.LJJJJLL(awemeLIZIZ) && (iAccountUserServiceUserService = AccountProxyService.userService()) != null && (curUser = iAccountUserServiceUserService.getCurUser()) != null && (commerceUserInfo = curUser.getCommerceUserInfo()) != null && commerceUserInfo.isAdPartner() && (commerceVideoAuthInfo = awemeLIZIZ.getCommerceVideoAuthInfo()) != null && commerceVideoAuthInfo.getAuthStatus() == 2) {
                    return true;
                }
                return this instanceof C1088760eKV;
            }

            public final boolean m0() {
                Aweme awemeLIZIZ = C1081400e8d.LIZIZ(Z());
                if (awemeLIZIZ.isMixAweme() && awemeLIZIZ.getMixInfo() != null) {
                    MixStruct mixInfo = awemeLIZIZ.getMixInfo();
                    Intrinsics.checkNotNull(mixInfo);
                    if (mixInfo.mixType != 2) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final boolean U() {
                XiGuaBaseInfo xiGuaBaseInfo;
                Aweme awemeLIZIZ = C1081400e8d.LIZIZ(Z());
                AwemeStatusUtils.INSTANCE.getClass();
                if (AwemeStatusUtils.LIZ(awemeLIZIZ)) {
                    return false;
                }
                if (AccountProxyService.userService().getCurUser().canChangedXGPermission() && awemeLIZIZ.isVideoHorizontal() && !AccountProxyService.userService().getCurUser().isDxVisibleSetPermission() && (xiGuaBaseInfo = awemeLIZIZ.xiguaBaseInfo) != null && xiGuaBaseInfo.starAltarType == 1) {
                    return false;
                }
                if (!m0() && !awemeLIZIZ.isSeriesAweme()) {
                    return true;
                }
                if ((!m0() || !C1086670eH8.LIZ) && !awemeLIZIZ.isSeriesAweme() && !C1693080u3D.LJIILLIIL(awemeLIZIZ)) {
                    return false;
                }
                return true;
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final void b0() {
                Aweme awemeLIZIZ = C1081400e8d.LIZIZ(Z());
                String string = AbstractC1088120eJT.i0(Z()).getExtras().getString(ExtraKey.enterFrom.getValue(), "");
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("group_id", awemeLIZIZ.getAid());
                eventMapBuilderNewBuilder.appendParam("enter_from", string);
                eventMapBuilderNewBuilder.appendParam("type", "inside_button");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("show_privacy_setting", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sharefeed.quick.presenter.PrivatePresenter", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.PrivatePresenter", "onChannelShow", "()V", "0");
                super.b0();
            }
        };
    }

    public PrivateItem(int i) {
        super(i);
    }
}
