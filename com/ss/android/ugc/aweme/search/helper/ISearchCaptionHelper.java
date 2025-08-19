package com.ss.android.ugc.aweme.search.helper;

import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes20.dex */
public interface ISearchCaptionHelper {
    long getAutoDismissTime();

    boolean isAllowShowNewCaption(Aweme aweme);

    void mobBubbleHide(Aweme aweme, String str, String str2);

    void mobBubbleShow(Aweme aweme, String str);

    void onCaptionClickClose();

    void saveStateAfterAnimaForAwemeCaption();
}
