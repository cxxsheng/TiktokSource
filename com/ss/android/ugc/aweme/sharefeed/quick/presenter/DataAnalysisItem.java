package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1066610dkm;
import X.AbstractC1088120eJT;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareExperimentImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;

/* loaded from: classes18.dex */
public final class DataAnalysisItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DataAnalysisItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new AbstractC1088120eJT() { // from class: X.0eFw
            public final ChannelKey d = ChannelKey.dataAnalysis;

            @Override // X.AbstractC1066610dkm
            public final InterfaceC1081140e8D Y() {
                return this.d;
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final boolean U() {
                return ShareExperimentImpl.LJIILIIL().LJFF(C1081400e8d.LIZIZ(Z()));
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final void b0() {
                super.b0();
                Aweme awemeLIZIZ = C1081400e8d.LIZIZ(Z());
                String str = "";
                String string = AbstractC1088120eJT.i0(Z()).getExtras().getString(ExtraKey.enterFrom.getValue(), "");
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                String aid = awemeLIZIZ.getAid();
                if (aid != null) {
                    str = aid;
                }
                eventMapBuilderNewBuilder.appendParam("group_id", str);
                eventMapBuilderNewBuilder.appendParam("enter_from", string);
                eventMapBuilderNewBuilder.appendParam("is_daily", awemeLIZIZ.isStory() ? 1 : 0);
                eventMapBuilderNewBuilder.appendParam("type", "inside_button");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("show_data_analysis", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sharefeed.quick.presenter.DataAnalysisPresenter", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.DataAnalysisPresenter", "onChannelShow", "()V", "0");
            }
        };
    }

    public DataAnalysisItem(int i) {
        super(i);
    }
}
