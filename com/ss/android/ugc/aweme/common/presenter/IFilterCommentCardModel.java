package com.ss.android.ugc.aweme.common.presenter;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;

/* loaded from: classes6.dex */
public interface IFilterCommentCardModel {
    boolean needRemove(List<Aweme> list);

    List<Aweme> removeCommentCardDuplicateAwemes(List<Aweme> list, Aweme aweme);
}
