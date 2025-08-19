package com.ss.android.ugc.aweme.feed.adapter;

import X.C938403et;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class FeedTypeConfig {
    public final int LIZ;
    public final Function1<TypeParams, Boolean> LIZIZ;
    public final Function1<C938403et, View> LIZJ;
    public final Function1<VideoViewHolderProducerParams, IFeedViewHolder> LIZLLL;
    public final String LJ;

    public final String LIZ() {
        if (Intrinsics.areEqual(getClass(), FeedTypeConfig.class) && this.LJ == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FeedTypeConfig_");
            sb.append(this.LIZ);
            return StringBuilderCache.release(sb);
        }
        String str = this.LJ;
        if (str == null) {
            String simpleName = getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            return simpleName;
        }
        return str;
    }

    public /* synthetic */ FeedTypeConfig(int i, Function1 function1, Function1 function12, Function1 function13) {
        this(i, function1, function12, function13, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FeedTypeConfig(int i, Function1<? super TypeParams, Boolean> typePredicate, Function1<? super C938403et, ? extends View> viewProducer, Function1<? super VideoViewHolderProducerParams, ? extends IFeedViewHolder> videoViewHolderProducer, String str) {
        Intrinsics.checkNotNullParameter(typePredicate, "typePredicate");
        Intrinsics.checkNotNullParameter(viewProducer, "viewProducer");
        Intrinsics.checkNotNullParameter(videoViewHolderProducer, "videoViewHolderProducer");
        this.LIZ = i;
        this.LIZIZ = typePredicate;
        this.LIZJ = viewProducer;
        this.LIZLLL = videoViewHolderProducer;
        this.LJ = str;
    }
}
