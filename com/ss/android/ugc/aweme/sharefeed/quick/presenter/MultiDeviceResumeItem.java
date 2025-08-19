package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1066610dkm;
import X.AbstractC1088120eJT;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.feed.model.RoomStruct;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class MultiDeviceResumeItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "MultiDeviceResumeItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new AbstractC1088120eJT() { // from class: X.0e7p
            public final ChannelKey d = ChannelKey.multiDeviceResume;

            @Override // X.AbstractC1066610dkm
            public final InterfaceC1081140e8D Y() {
                return this.d;
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final void b0() {
                String str;
                int iIntValue;
                String strValueOf;
                String videoId;
                Long lValueOf;
                String string = AbstractC1088120eJT.i0(Z()).getExtras().getString(ExtraKey.enterFrom.getValue(), "");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if (C1081400e8d.LIZIZ(Z()).isLive()) {
                    str = "live";
                } else {
                    str = UGCMonitor.TYPE_VIDEO;
                }
                String string2 = AbstractC1088120eJT.i0(Z()).getExtras().getString("previous_page", "");
                Integer num = C1081400e8d.LIZIZ(Z()).duration;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                String strValueOf2 = String.valueOf(iIntValue);
                String strValueOf3 = String.valueOf(C1081400e8d.LIZIZ(Z()).getAwemeType());
                if (C1081400e8d.LIZIZ(Z()).isLive()) {
                    RoomStruct room = C1081400e8d.LIZIZ(Z()).getRoom();
                    if (room != null) {
                        lValueOf = Long.valueOf(room.roomId);
                    } else {
                        lValueOf = null;
                    }
                    strValueOf = String.valueOf(lValueOf);
                } else {
                    strValueOf = null;
                }
                Video video = C1081400e8d.LIZIZ(Z()).getVideo();
                if (video != null) {
                    videoId = video.getVideoId();
                } else {
                    videoId = null;
                }
                C1679480thH.LJIILL(string, "share_pannel", str, string2, strValueOf2, strValueOf3, strValueOf, videoId, 1, 1, null, false);
            }
        };
    }

    public MultiDeviceResumeItem(int i) {
        super(i);
    }
}
