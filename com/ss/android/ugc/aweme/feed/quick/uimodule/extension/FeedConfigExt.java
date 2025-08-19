package com.ss.android.ugc.aweme.feed.quick.uimodule.extension;

import X.C8234033l;
import X.C938403et;
import android.view.View;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.TypeParams;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import kotlin.jvm.functions.Function1;

/* loaded from: classes12.dex */
public interface FeedConfigExt extends IFeedExt {
    public static final C8234033l e1 = C8234033l.LIZ;

    Function1<C938403et, View> LJI();

    boolean LJII(TypeParams typeParams, Aweme aweme);

    void LJIL(FeedRootModuleConfig feedRootModuleConfig);

    IFeedViewHolder createViewHolder(VideoViewHolderProducerParams videoViewHolderProducerParams);

    int getFeedType();
}
