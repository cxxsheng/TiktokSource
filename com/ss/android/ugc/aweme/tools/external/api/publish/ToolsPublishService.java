package com.ss.android.ugc.aweme.tools.external.api.publish;

import androidx.fragment.app.FragmentActivity;

/* loaded from: classes42.dex */
public interface ToolsPublishService {
    void hidePublishView(FragmentActivity fragmentActivity);

    boolean needHidePublishViewOnFamiliarTab(FragmentActivity fragmentActivity);

    void tryShowPublishView(FragmentActivity fragmentActivity);

    void tryShowPublishViewIfNeed(FragmentActivity fragmentActivity);
}
