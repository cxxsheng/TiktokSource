package com.ss.android.ugc.aweme.detail.arch;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class TestDetailBackExtensionImpl implements DetailBackExtension {
    public static volatile TestDetailBackExtensionImpl LIZIZ;

    public static TestDetailBackExtensionImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (TestDetailBackExtensionImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new TestDetailBackExtensionImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.detail.arch.DetailBackExtension
    public final void LIZ(FragmentActivity activity, FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.ss.android.ugc.aweme.detail.arch.DetailBackExtension
    public final String getId() {
        return "TestDetailBackExtensionImpl";
    }
}
