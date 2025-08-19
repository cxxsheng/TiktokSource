package com.ss.android.ugc.aweme.search.mob;

/* loaded from: classes15.dex */
public final class SearchEnterUGCTopicPageEvent extends BaseSearchMobEvent<SearchEnterUGCTopicPageEvent> {
    public static final /* synthetic */ int LJJIFFI = 0;

    /* JADX WARN: Illegal instructions before constructor call */
    public SearchEnterUGCTopicPageEvent(boolean z) {
        String str;
        if (z) {
            str = "enter_ugc_hashtag_page";
        } else {
            str = "enter_hashtag_page";
        }
        super(str);
    }
}
