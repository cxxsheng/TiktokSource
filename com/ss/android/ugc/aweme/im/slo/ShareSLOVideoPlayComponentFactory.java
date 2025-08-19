package com.ss.android.ugc.aweme.im.slo;

import X.C0M1P;
import com.ss.android.ugc.aweme.detail.extensions.DetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory;
import com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.im.share.abtest.ImChatShareVideoPlaySuccessMonitorSetting;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ShareSLOVideoPlayComponentFactory implements IDetailComponentFactory {
    public static volatile ShareSLOVideoPlayComponentFactory LIZ;

    public static ShareSLOVideoPlayComponentFactory LIZLLL() {
        if (LIZ == null) {
            synchronized (ShareSLOVideoPlayComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new ShareSLOVideoPlayComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory
    public final String getId() {
        return "ShareSLOVideoPlayComponent";
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory
    public final List<String> LIZIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf("all");
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory
    public final IDetailFeedComponent LIZJ(DetailFeedContext detailFeedContext) {
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        return new C0M1P(detailFeedContext);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        HashMap<String, String> map;
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (Intrinsics.areEqual(feedParam.getEventType(), "chat") && ((Boolean) ImChatShareVideoPlaySuccessMonitorSetting.LIZ.getValue()).booleanValue() && Intrinsics.areEqual(feedParam.getEnterMethodValue(), "click") && (map = feedParam.extra) != null && map.get("im_card_enter_video_token") != null) {
            return true;
        }
        return false;
    }
}
