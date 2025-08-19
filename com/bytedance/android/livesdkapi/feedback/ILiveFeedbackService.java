package com.bytedance.android.livesdkapi.feedback;

import X.InterfaceC910080ZgJ;
import X.InterfaceC915200ZoZ;
import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.feedback.FeedbackCard;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.livesdk.feedback.LiveFeedbackService")
/* loaded from: classes16.dex */
public interface ILiveFeedbackService extends IService {
    void clearPreviewRoomShowCache(Long l);

    void clearRoomFeedbackInfo(Long l);

    InterfaceC915200ZoZ createFeedbackView(Context context, InterfaceC910080ZgJ interfaceC910080ZgJ, int i);

    boolean enableFeedbackCardPay();

    FeedbackCard getCacheInnerFeedbackCard();

    long getFeedbackShowTime();

    String getRecentRoomIds();

    boolean hitPreviewRoomShowCache(Long l, Long l2);

    boolean isFeedbackCardCanShowInPreview();

    void resetFeedbackCardCanShowInPreview();

    boolean roomEnableFeedbackView(Long l);

    void saveRecentRoomId(long j);

    void setCacheInnerFeedbackCard(FeedbackCard feedbackCard);

    void updateFeedbackShowTime(long j);
}
