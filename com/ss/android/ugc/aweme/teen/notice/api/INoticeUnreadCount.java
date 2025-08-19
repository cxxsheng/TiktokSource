package com.ss.android.ugc.aweme.teen.notice.api;

import Y.AObjectS83S0200000_28;
import androidx.lifecycle.LifecycleOwner;

/* loaded from: classes22.dex */
public interface INoticeUnreadCount {
    void LIZ(LifecycleOwner lifecycleOwner, AObjectS83S0200000_28 aObjectS83S0200000_28);

    void clear();

    void clearAllNoticeRedDot();

    int getCount();

    void pullNoticeCount();

    void setCount(int i);
}
