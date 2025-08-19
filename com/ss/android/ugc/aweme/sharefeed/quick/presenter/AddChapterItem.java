package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1066610dkm;
import X.AbstractC1088120eJT;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;

/* loaded from: classes18.dex */
public final class AddChapterItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "AddChapterItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new AbstractC1088120eJT() { // from class: X.0eK9
            public final ChannelKey d = ChannelKey.addChapter;

            @Override // X.AbstractC1066610dkm
            public final InterfaceC1081140e8D Y() {
                return this.d;
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final boolean U() {
                return !C19UF.LJI(C1081400e8d.LIZIZ(Z()));
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final void b0() {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
                eventMapBuilderNewBuilder.appendParam("group_id", C1081400e8d.LIZIZ(Z()).getAid());
                eventMapBuilderNewBuilder.appendParam("available_function", C19UF.LIZJ(C1081400e8d.LIZIZ(Z())));
                eventMapBuilderNewBuilder.appendParam("chapter_status", C19UF.LIZLLL(C1081400e8d.LIZIZ(Z())));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("chapter_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sharefeed.quick.presenter.AddChapterPresenter", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.AddChapterPresenter", "onChannelShow", "()V", "0");
            }
        };
    }

    public AddChapterItem(int i) {
        super(i);
    }
}
