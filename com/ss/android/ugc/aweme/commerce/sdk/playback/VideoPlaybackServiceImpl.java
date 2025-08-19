package com.ss.android.ugc.aweme.commerce.sdk.playback;

import X.C1027110cj4;
import X.C144K;
import android.content.Context;
import com.bytedance.android.shopping.api.playback.IAuthorInfoView;
import com.bytedance.android.shopping.api.playback.IECPlaybackVideoView;
import com.bytedance.android.shopping.api.playback.IVideoPlaybackService;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.commerce.sdk.playback.widget.PlaybackAuthorInfoLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class VideoPlaybackServiceImpl implements IVideoPlaybackService {
    public static final VideoPlaybackServiceImpl INSTANCE = new VideoPlaybackServiceImpl();

    @Override // com.bytedance.android.shopping.api.playback.IVideoPlaybackService
    public IAuthorInfoView getAuthorInfoView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new PlaybackAuthorInfoLayout(context);
    }

    @Override // com.bytedance.android.shopping.api.playback.IVideoPlaybackService
    public IECPlaybackVideoView getPlaybackAwemeVideoView(boolean z, String str, String str2) {
        return new C144K(z, str, str2);
    }

    @Override // com.bytedance.android.shopping.api.playback.IVideoPlaybackService
    public void showAnchorV3Page(Context context, Serializable aweme, String str, String str2, boolean z, String enterFrom, String enterMethod, String str3, String str4, boolean z2) {
        Aweme aweme2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if ((aweme instanceof Aweme) && (aweme2 = (Aweme) aweme) != null) {
            SimplePromotion simplePromotion = new SimplePromotion();
            simplePromotion.setProductId(str);
            simplePromotion.setPromotionId(str2);
            C1027110cj4.LIZIZ(context, aweme2, simplePromotion, false, enterFrom, enterMethod, String.valueOf(str3), String.valueOf(str4), 0L, "", false, false, null, 0L, 0L, null, null, null, null, false, Boolean.FALSE, null);
        }
    }
}
