package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1066610dkm;
import X.AbstractC1088120eJT;
import android.os.Bundle;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharefeed.quick.presenter.LinkModel;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LinkItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LinkItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new AbstractC1088120eJT() { // from class: X.0eE5
            public final ChannelKey d = ChannelKey.copyLink;

            @Override // X.AbstractC1066610dkm
            public final InterfaceC1081140e8D Y() {
                return this.d;
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final boolean X() {
                return super.X();
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final boolean U() {
                int iLJI = AbstractC1088120eJT.f0(Z()).LJI();
                boolean z = AbstractC1088120eJT.i0(Z()).getExtras().getBoolean(ExtraKey.privateType.getValue(), false);
                return ShareActionImpl.LJJJLIIL().LIZLLL(iLJI, C1081400e8d.LIZIZ(Z()), z);
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final void b0() {
                String uid;
                if (AbstractC1088120eJT.f0(Z()).LJI() != 1 || AbstractC1088120eJT.i0(Z()).getExtras().getBoolean(ExtraKey.privateType.getValue(), false)) {
                    return;
                }
                String str = "";
                String string = AbstractC1088120eJT.i0(Z()).getExtras().getString(ExtraKey.enterFrom.getValue(), "");
                if (Z() instanceof LinkModel) {
                    AbstractC1069140dor abstractC1069140dorZ = Z();
                    Intrinsics.checkNotNull(abstractC1069140dorZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sharefeed.quick.presenter.LinkModel");
                    if (((LinkModel) abstractC1069140dorZ).LJJIIZ()) {
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", string);
                        eventMapBuilderNewBuilder.appendParam("button_name", "share_to");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("off_site_share_button_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sharefeed.quick.presenter.LinkPresenter", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.LinkPresenter", "onChannelShow", "()V", "0");
                        return;
                    }
                }
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("enter_from", string);
                eventMapBuilderNewBuilder2.appendParam("group_id", C1081400e8d.LIZIZ(Z()).getAid());
                User author = C1081400e8d.LIZIZ(Z()).getAuthor();
                if (author != null && (uid = author.getUid()) != null) {
                    str = uid;
                }
                eventMapBuilderNewBuilder2.appendParam("author_id", str);
                eventMapBuilderNewBuilder2.appendParam("enter_method", "click_share_button");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("show_ad_copy_link_entrance", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.sharefeed.quick.presenter.LinkPresenter", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.LinkPresenter", "onChannelShow", "()V", "0");
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                super.onBind(qModel);
            }

            @Override // X.AbstractC1088120eJT
            public final void e0(ShareChannelModel channelModel) {
                SharePackage sharePackageLJJ;
                Bundle extras;
                Intrinsics.checkNotNullParameter(channelModel, "channelModel");
                if (Z() instanceof LinkModel) {
                    AbstractC1069140dor abstractC1069140dorZ = Z();
                    Intrinsics.checkNotNull(abstractC1069140dorZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sharefeed.quick.presenter.LinkModel");
                    if (((LinkModel) abstractC1069140dorZ).LJJIIZ() && (sharePackageLJJ = channelModel.LJJ()) != null && (extras = sharePackageLJJ.getExtras()) != null) {
                        extras.putString("specific_platform", "share_to");
                    }
                }
            }
        };
    }

    public LinkItem(int i) {
        super(i);
    }
}
