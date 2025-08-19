package com.ss.android.ugc.aweme.o.c2feed.core.presenter;

import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.diff.C2FeedPayloads;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import java.util.Map;

/* loaded from: classes42.dex */
public interface IC2Card {
    boolean isMeetCondition(C2Model c2Model);

    int layoutId();

    void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder);

    void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder, C2FeedPayloads c2FeedPayloads);

    Map<String, String> onCardPerfMobExtraProvide(C2Model c2Model);
}
