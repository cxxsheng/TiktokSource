package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1066610dkm;
import X.AbstractC1088120eJT;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class FlsEntranceItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FlsEntranceItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new AbstractC1088120eJT() { // from class: X.0eII
            public final ChannelKey d = ChannelKey.playRemote;

            @Override // X.AbstractC1066610dkm
            public final InterfaceC1081140e8D Y() {
                return this.d;
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final void b0() {
                String str;
                super.b0();
                String curUserId = AccountService.LIZLLL().userService().getCurUserId();
                String strLIZ = C1087400eIJ.LIZ(AbstractC1088120eJT.i0(Z()));
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", strLIZ);
                eventMapBuilderNewBuilder.appendParam("function_type", "co_play_watch");
                eventMapBuilderNewBuilder.appendParam("anchor_id", curUserId);
                if (Intrinsics.areEqual(AbstractC1088120eJT.i0(Z()).getExtras().getString("enter_method", ""), "long_press")) {
                    str = "trans_layer";
                } else {
                    str = "share_panel";
                }
                eventMapBuilderNewBuilder.appendParam("event_page", str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_co_play_icon_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sharefeed.quick.presenter.FlsEntrancePresenter", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.FlsEntrancePresenter", "onChannelShow", "()V", "0");
            }
        };
    }

    public FlsEntranceItem(int i) {
        super(i);
    }
}
