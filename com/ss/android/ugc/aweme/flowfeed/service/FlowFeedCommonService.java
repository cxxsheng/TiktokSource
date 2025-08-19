package com.ss.android.ugc.aweme.flowfeed.service;

import X.AbstractC1665450tKe;
import X.InterfaceC876020YIb;
import android.app.Activity;
import android.content.Context;
import android.widget.TextView;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes15.dex */
public interface FlowFeedCommonService {
    void checkEmoji(TextView textView);

    void initStarBillBoardRank(TextView textView, int i, int i2, String str, InterfaceC876020YIb interfaceC876020YIb);

    AbstractC1665450tKe newInstanceInteractStickerWidget();

    void setFeedStatus(Context context, Aweme aweme);

    void setVideoId(String str);

    void showReportDialog(Aweme aweme, Activity activity, String str);
}
