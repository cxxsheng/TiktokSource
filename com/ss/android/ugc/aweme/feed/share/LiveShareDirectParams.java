package com.ss.android.ugc.aweme.feed.share;

import X.C1617860s5t;
import X.C958570awW;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.business.depend.share.ShareSubScene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.share.qrcode.ShareDirectParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class LiveShareDirectParams extends ShareDirectParams {
    public static final LiveShareDirectParams INSTANCE = new LiveShareDirectParams();

    @Override // com.ss.android.ugc.aweme.share.qrcode.ShareDirectParams
    public final C958570awW LJIIIIZZ(SharePackage sharePackage) {
        LiveSharePackage liveSharePackage;
        ShareParams shareParams;
        if ((sharePackage instanceof LiveSharePackage) && (liveSharePackage = (LiveSharePackage) sharePackage) != null && (shareParams = liveSharePackage.a) != null) {
            if (shareParams.getShareSubScene() == ShareSubScene.LiveQuickRecord) {
                return new C958570awW("视频已保存，正在跳转...");
            }
            return super.LJIIIIZZ(sharePackage);
        }
        return super.LJIIIIZZ(sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.share.qrcode.ShareDirectParams
    public final void LJIIIZ(SharePackage sharePackage, String channelKey) {
        LiveSharePackage liveSharePackage;
        int i;
        String str;
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        if ((sharePackage instanceof LiveSharePackage) && (liveSharePackage = (LiveSharePackage) sharePackage) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("room_id", String.valueOf(liveSharePackage.a.getRoomId()));
            ShareSubScene shareSubScene = liveSharePackage.a.getShareSubScene();
            if (shareSubScene == null) {
                i = -1;
            } else {
                i = C1617860s5t.LIZ[shareSubScene.ordinal()];
            }
            String str2 = "";
            if (i != 1) {
                if (i != 2) {
                    str = "";
                } else {
                    str = UGCMonitor.TYPE_VIDEO;
                }
            } else {
                str = "pic";
            }
            eventMapBuilderNewBuilder.appendParam("share_type", str);
            eventMapBuilderNewBuilder.appendParam("platform", channelKey);
            String userIdStr = liveSharePackage.a.getUserIdStr();
            if (userIdStr != null) {
                str2 = userIdStr;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", str2);
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) liveSharePackage.a.getLogExtraParams());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("share_live", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.share.LiveShareDirectParams", "com.ss.android.ugc.aweme.feed.share.LiveShareDirectParams", "mobChannelClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;)V", "0");
        }
    }
}
