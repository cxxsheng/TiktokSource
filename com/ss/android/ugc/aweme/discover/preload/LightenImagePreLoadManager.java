package com.ss.android.ugc.aweme.discover.preload;

import X.InterfaceC882820YdR;
import androidx.fragment.app.Fragment;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.discover.model.SearchAwemeFeed;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import kotlin.jvm.internal.ALambdaS103S1000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class LightenImagePreLoadManager implements InterfaceC882820YdR<LightenImageRequestBuilder, SearchAwemeFeed> {
    public final String LIZ;

    public LightenImagePreLoadManager(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = "preload_scene_video_search";
    }

    public final void LIZ(String str) {
        if (!SearchTool.LJIIJJI()) {
            return;
        }
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS103S1000000_4(str, 2));
    }
}
