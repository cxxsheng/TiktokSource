package com.ss.android.ugc.aweme.base.ui.bridge;

import X.C335001Bp;
import android.util.Log;
import android.view.MotionEvent;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.experiment.FlingEndEventFilterExperiment;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.setting.MainPageScrollEnableLoggerSetting;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class ScrollableViewPagerBridgeServiceImpl implements IScrollableViewPagerBridgeService {
    public static volatile ScrollableViewPagerBridgeServiceImpl LIZ;

    public static ScrollableViewPagerBridgeServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (ScrollableViewPagerBridgeServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ScrollableViewPagerBridgeServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IScrollableViewPagerBridgeService
    public final boolean LIZ() {
        return C335001Bp.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IScrollableViewPagerBridgeService
    public final boolean LIZIZ() {
        return ((Boolean) FlingEndEventFilterExperiment.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IScrollableViewPagerBridgeService
    public final void logD(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (MainPageScrollEnableLoggerSetting.enabled) {
            CrashlyticsWrapper.log(3, "MainPageScrollEnableLogger", Log.getStackTraceString(new Throwable(msg)));
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.IScrollableViewPagerBridgeService
    public final void dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 0) {
            FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIJJ(true);
            PhotosService.LIZIZ.LJJLIIIJILLIZJL("touch_event", true);
        } else {
            if (ev.getAction() != 1) {
                return;
            }
            FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIJJ(false);
            PhotosService.LIZIZ.LJJLIIIJILLIZJL("touch_event", false);
        }
    }
}
