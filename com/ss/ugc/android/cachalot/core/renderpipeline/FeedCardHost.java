package com.ss.ugc.android.cachalot.core.renderpipeline;

import android.view.View;
import com.ss.ugc.android.cachalot.core.CachalotContext;

/* loaded from: classes15.dex */
public interface FeedCardHost {

    public static final class DefaultImpls {
        public static View getView(FeedCardHost feedCardHost) {
            return null;
        }

        public static boolean isRefresh(FeedCardHost feedCardHost) {
            return false;
        }
    }

    int getAdapterPosition();

    int getColumnWidth();

    CachalotContext getContext();

    View getView();

    boolean isRefresh();
}
