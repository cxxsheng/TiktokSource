package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1066610dkm;
import X.AbstractC1088120eJT;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.replay.setting.ReplaySdkExp;
import com.ss.android.ugc.aweme.replay.setting.ReplayUploadExp;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;

/* loaded from: classes18.dex */
public final class FeedBackItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBackItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new AbstractC1088120eJT() { // from class: X.0eJz
            public final ChannelKey d = ChannelKey.videoFeedback;

            @Override // X.AbstractC1066610dkm
            public final InterfaceC1081140e8D Y() {
                return this.d;
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final boolean X() {
                if ((ReplayUploadExp.LIZ() & 512) != 0 && ReplaySdkExp.LIZ()) {
                    C851880XNf c851880XNf = C851880XNf.LIZJ;
                    C0KUN c0kun = C0KUN.LIZ;
                    C851880XNf.LIZJ(c851880XNf, new C0XNY(c0kun, false, null, 0L, null, 28));
                    C851880XNf.LIZLLL(new C0XNV(c0kun, null, null, 0L, 14), null);
                }
                return super.X();
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final void b0() {
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                eventMapBuilder.appendParam("video_id", C1081400e8d.LIZIZ(Z()).getAid());
                eventMapBuilder.appendParam("user_id", AccountProxyService.userService().getCurUserId());
                eventMapBuilder.appendParam("device_id", DeviceRegisterManager.getDeviceId());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("show_video_feedback_button", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.sharefeed.quick.presenter.FeedBackPresenter", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.FeedBackPresenter", "onChannelShow", "()V", "0");
            }
        };
    }

    public FeedBackItem(int i) {
        super(i);
    }
}
