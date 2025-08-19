package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1066610dkm;
import X.AbstractC1088120eJT;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;

/* loaded from: classes18.dex */
public final class TalentAuthItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "TalentAuthItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new AbstractC1088120eJT() { // from class: X.0e7u
            public final ChannelKey d = ChannelKey.ad_auth;
            public final String e = "show_adauthorization_entrance";
            public final String f = "slide";

            @Override // X.AbstractC1066610dkm
            public final InterfaceC1081140e8D Y() {
                return this.d;
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final boolean U() {
                return C21629519e6.LJJJJLL(C1081400e8d.LIZIZ(Z()));
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final void b0() {
                Aweme awemeLIZIZ = C1081400e8d.LIZIZ(Z());
                String string = AbstractC1088120eJT.i0(Z()).getExtras().getString(ExtraKey.enterFrom.getValue(), "");
                String str = this.e;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", string);
                eventMapBuilderNewBuilder.appendParam("group_id", awemeLIZIZ.getAid());
                eventMapBuilderNewBuilder.appendParam("author_id", awemeLIZIZ.getAuthorUid());
                eventMapBuilderNewBuilder.appendParam("enter_method", this.f);
                TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sharefeed.quick.presenter.TalentAuthPresenter", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.TalentAuthPresenter", "onChannelShow", "()V", "0");
            }
        };
    }

    public TalentAuthItem(int i) {
        super(i);
    }
}
