package com.ss.android.ugc.aweme.feed.pick;

import X.C788760Uq7;
import X.C792500Uw9;
import android.view.View;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.common.LegacyParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedRootModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class DefaultRootModulePicker implements IRootModulePicker {
    public static volatile DefaultRootModulePicker LIZ;

    public static DefaultRootModulePicker LJ() {
        if (LIZ == null) {
            synchronized (DefaultRootModulePicker.class) {
                if (LIZ == null) {
                    LIZ = new DefaultRootModulePicker();
                }
            }
        }
        return LIZ;
    }

    public static IRootModulePicker LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRootModulePicker.class, false);
        if (serviceFromMap != null) {
            return (IRootModulePicker) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.ss.android.ugc.aweme.feed.pick.IRootModulePicker
    public final Class<? extends FeedRootModule> LIZJ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return FeedRootModule.class;
    }

    @Override // com.ss.android.ugc.aweme.feed.pick.IRootModulePicker
    public final C792500Uw9 LIZIZ(C788760Uq7 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C792500Uw9(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.pick.IRootModulePicker
    public final FeedRootModule LIZ(View view, int i, FeedRootModuleConfig feedRootModuleConfig, LegacyParams legacyParams, View rootView, BaseFeedPageParams baseFeedPageParams, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(feedRootModuleConfig, "feedRootModuleConfig");
        Intrinsics.checkNotNullParameter(legacyParams, "legacyParams");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(baseFeedPageParams, "baseFeedPageParams");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return new FeedRootModule(view, i, feedRootModuleConfig, legacyParams, rootView, baseFeedPageParams, videoItemParams);
    }
}
