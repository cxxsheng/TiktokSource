package com.ss.android.ugc.aweme.search.mob;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;

/* loaded from: classes15.dex */
public interface ISearchResultSessionFinishMobEvent {
    void logSearchSessionFinish(SearchResultParam searchResultParam, Integer num, Fragment fragment);

    public static final class DefaultImpls {
        public static /* synthetic */ void logSearchSessionFinish$default(ISearchResultSessionFinishMobEvent iSearchResultSessionFinishMobEvent, SearchResultParam searchResultParam, Integer num, Fragment fragment, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    fragment = null;
                }
                iSearchResultSessionFinishMobEvent.logSearchSessionFinish(searchResultParam, num, fragment);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logSearchSessionFinish");
        }
    }
}
