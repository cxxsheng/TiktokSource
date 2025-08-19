package com.ss.android.ugc.aweme.detail.listener;

import com.ss.android.ugc.aweme.detail.extensions.data.DetailDataEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public interface IDetailFeedListener {

    public static final class DefaultImpls {
        public static void onDataChange(IDetailFeedListener iDetailFeedListener, DetailDataEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
        }

        public static void onExit(IDetailFeedListener iDetailFeedListener) {
        }

        public static void onFeedScroll(IDetailFeedListener iDetailFeedListener, Aweme aweme) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
        }
    }

    void LJIIJ(Aweme aweme);

    void LJLIIL(Aweme aweme);

    void O1(DetailDataEvent detailDataEvent);

    void onExit();
}
