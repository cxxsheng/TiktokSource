package com.ss.android.ugc.aweme.search.utils;

import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public interface ISearchFeelGoodEntranceViewCompanion {

    public static final class DefaultImpls {
        public static void hideEntrance(ISearchFeelGoodEntranceViewCompanion iSearchFeelGoodEntranceViewCompanion, FrameLayout frameLayout, Integer num) {
            Intrinsics.checkNotNullParameter(frameLayout, "frameLayout");
        }

        public static void showEntrance(ISearchFeelGoodEntranceViewCompanion iSearchFeelGoodEntranceViewCompanion, FrameLayout frameLayout, Integer num) {
            Intrinsics.checkNotNullParameter(frameLayout, "frameLayout");
        }
    }

    void hideEntrance(FrameLayout frameLayout, Integer num);

    void showEntrance(FrameLayout frameLayout, Integer num);

    void showFeelGood(LifecycleOwner lifecycleOwner, FrameLayout frameLayout, FeelGoodEntranceParams feelGoodEntranceParams, Integer num);
}
