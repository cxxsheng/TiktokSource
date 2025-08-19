package com.ss.android.ugc.aweme.discover.model;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;

/* loaded from: classes15.dex */
public interface IAwemeList {
    List<Aweme> getIAwemeList();

    int getIHasMore();

    void setIHasMore(int i);

    void updateData(IAwemeList iAwemeList);
}
