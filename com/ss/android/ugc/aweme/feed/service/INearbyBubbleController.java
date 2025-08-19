package com.ss.android.ugc.aweme.feed.service;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.compat.nullable.Observer;

/* loaded from: classes.dex */
public interface INearbyBubbleController {
    void doInit(FragmentActivity fragmentActivity, Observer<String> observer);

    void recordNotify();
}
