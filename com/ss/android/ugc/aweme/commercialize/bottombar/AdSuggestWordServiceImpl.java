package com.ss.android.ugc.aweme.commercialize.bottombar;

import bolts.Task;
import com.ss.android.ugc.aweme.discover.api.SearchApi;
import com.ss.android.ugc.aweme.discover.api.SuggestWordsApi;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;

/* loaded from: classes20.dex */
public final class AdSuggestWordServiceImpl implements IAdSuggestWordService {
    public static volatile AdSuggestWordServiceImpl LIZIZ;
    public final SuggestWordsApi LIZ = (SuggestWordsApi) SearchApi.LJFF().create(SuggestWordsApi.class);

    public static AdSuggestWordServiceImpl LIZ() {
        if (LIZIZ == null) {
            synchronized (AdSuggestWordServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AdSuggestWordServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.bottombar.IAdSuggestWordService
    public final Task<SuggestWordResponse> getAdSuggestWords(String str, String str2, String str3) {
        return this.LIZ.getAdSuggestWords(str, str2, str3, "aweme_feed", "aweme_feed", "aweme_feed");
    }
}
