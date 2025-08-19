package com.ss.android.ugc.aweme.feed.service;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;

/* loaded from: classes.dex */
public interface IRecommendFeedQualityService {
    List<Aweme> sortList(List<? extends Aweme> list);
}
