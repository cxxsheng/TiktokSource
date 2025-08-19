package com.ss.android.ugc.aweme.xtab;

import X.C1B2O;
import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment;
import com.ss.android.ugc.aweme.live.ILiveXTabService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.settings.LiveFeedMultiTabDreamOptConfig;
import com.ss.android.ugc.aweme.xtab.newtab.fragment.LiveTabFeedChannelFragment;

/* loaded from: classes16.dex */
public final class LiveXTabServiceImpl implements ILiveXTabService {
    public static volatile LiveXTabServiceImpl LIZ;

    public static LiveXTabServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (LiveXTabServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LiveXTabServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public final C1B2O LIZIZ() {
        if (!LiveOuterService.LLLLLLIL().isLiveAvailable()) {
            return null;
        }
        if (LiveFeedMultiTabDreamOptConfig.LIZ()) {
            return new LiveTabFeedChannelFragment();
        }
        FullScreenFeedFragment fullScreenFeedFragment = new FullScreenFeedFragment();
        fullScreenFeedFragment.setArguments(new Bundle());
        Bundle arguments = fullScreenFeedFragment.getArguments();
        if (arguments == null) {
            return fullScreenFeedFragment;
        }
        arguments.putString("FullFeedExtensionsFactoryKey", "homepage_tablive");
        return fullScreenFeedFragment;
    }
}
