package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1066610dkm;
import X.AbstractC1088120eJT;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharefeed.quick.presenter.LocalPromotionModel;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LocalPromotionItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LocalPromotionItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new AbstractC1088120eJT() { // from class: X.0eJB
            public final ChannelKey d = ChannelKey.localPromotion;

            @Override // X.AbstractC1066610dkm
            public final InterfaceC1081140e8D Y() {
                return this.d;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r10v1 */
            /* JADX WARN: Type inference failed for: r10v4 */
            /* JADX WARN: Type inference failed for: r10v5 */
            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final void b0() {
                ShareChannelModel shareChannelModel;
                int i;
                int i2;
                boolean z;
                int i3;
                String str;
                String str2;
                ShareChannelModel shareChannelModel2;
                User curUser;
                ShareChannelModel shareChannelModel3;
                InterfaceC1088000eJH interfaceC1088000eJH;
                if (Z() instanceof LocalPromotionModel) {
                    AbstractC1069140dor abstractC1069140dorZ = Z();
                    Intrinsics.checkNotNull(abstractC1069140dorZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sharefeed.quick.presenter.LocalPromotionModel");
                    if (((LocalPromotionModel) abstractC1069140dorZ).LJJIIJZLJL() && (interfaceC1088000eJH = this.c) != null) {
                        interfaceC1088000eJH.LIZLLL();
                    }
                }
                AbstractC1088120eJT.i0(Z()).getExtras().putInt("share_position", Z().LJIIJJI());
                Bundle extras = AbstractC1088120eJT.i0(Z()).getExtras();
                AbstractC1069140dor abstractC1069140dorZ2 = Z();
                if (abstractC1069140dorZ2 instanceof ShareChannelModel) {
                    shareChannelModel = (ShareChannelModel) abstractC1069140dorZ2;
                } else {
                    shareChannelModel = null;
                }
                int i4 = 0;
                if (shareChannelModel != null) {
                    i = shareChannelModel.f12342m;
                } else {
                    i = 0;
                }
                extras.putInt("original_position", i);
                int iLJIIJJI = Z().LJIIJJI();
                AbstractC1069140dor abstractC1069140dorZ3 = Z();
                if ((abstractC1069140dorZ3 instanceof ShareChannelModel) && (shareChannelModel3 = (ShareChannelModel) abstractC1069140dorZ3) != null) {
                    i2 = shareChannelModel3.f12342m;
                } else {
                    i2 = 0;
                }
                if (iLJIIJJI != i2) {
                    z = true;
                } else {
                    z = false;
                }
                AbstractC1088120eJT.i0(Z()).getExtras().putBoolean("is_move", z);
                String string = AbstractC1088120eJT.i0(Z()).getExtras().getString(ExtraKey.enterFrom.getValue(), "");
                ?? LIZIZ = C1087910eJ8.LIZIZ(C1081400e8d.LIZIZ(Z()));
                if (C1087910eJ8.LIZJ(C1081400e8d.LIZIZ(Z()))) {
                    LIZIZ = 2;
                }
                int i5 = LIZIZ;
                if (C1087910eJ8.LIZ(C1081400e8d.LIZIZ(Z()))) {
                    i5 = 3;
                }
                if (AccountProxyService.userService().isLogin() && (curUser = AccountProxyService.userService().getCurUser()) != null && curUser.localAdsUserTag) {
                    i3 = 1;
                } else {
                    i3 = 2;
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("local_ads_referer", string);
                eventMapBuilderNewBuilder.appendParam("local_ads_exposure_position", 1);
                eventMapBuilderNewBuilder.appendParam("local_ads_entrance_level", 2);
                eventMapBuilderNewBuilder.appendParam("local_ads_entrance_type", 1);
                eventMapBuilderNewBuilder.appendParam("local_ads_order_type", 2);
                eventMapBuilderNewBuilder.appendParam("local_ads_anchor_type", i5);
                eventMapBuilderNewBuilder.appendParam("local_identity", i3);
                eventMapBuilderNewBuilder.appendParam("basic_information", C1081400e8d.LIZIZ(Z()).getAuthorUid() + '_' + C1081400e8d.LIZIZ(Z()).getAid());
                eventMapBuilderNewBuilder.appendParam("share_position", Z().LJIIJJI());
                AbstractC1069140dor abstractC1069140dorZ4 = Z();
                if ((abstractC1069140dorZ4 instanceof ShareChannelModel) && (shareChannelModel2 = (ShareChannelModel) abstractC1069140dorZ4) != null) {
                    i4 = shareChannelModel2.f12342m;
                }
                eventMapBuilderNewBuilder.appendParam("original_position", i4);
                eventMapBuilderNewBuilder.appendParam("is_move", Boolean.valueOf(z));
                eventMapBuilderNewBuilder.appendParam("entrance_type", "benditui-video-share");
                if (C21629519e6.LJJJJLL(C1081400e8d.LIZIZ(Z()))) {
                    str = "true";
                } else {
                    str = "false";
                }
                eventMapBuilderNewBuilder.appendParam("is_own", str);
                if (Z() instanceof LocalPromotionModel) {
                    AbstractC1069140dor abstractC1069140dorZ5 = Z();
                    Intrinsics.checkNotNull(abstractC1069140dorZ5, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sharefeed.quick.presenter.LocalPromotionModel");
                    if (((LocalPromotionModel) abstractC1069140dorZ5).LJJIIJZLJL()) {
                        str2 = ProfileManager.VERSION;
                    } else {
                        str2 = "0";
                    }
                    eventMapBuilderNewBuilder.appendParam("is_breathing", str2);
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("local_ads_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sharefeed.quick.presenter.LocalPromotionPersenter", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.LocalPromotionPersenter", "onChannelShow", "()V", "0");
            }
        };
    }

    public LocalPromotionItem(int i) {
        super(i);
    }
}
