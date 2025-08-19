package com.ss.android.ugc.aweme.teen.creation.api;

import com.ss.android.ugc.aweme.teen.host.ui.IPublishResult;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes14.dex */
public final class PublishResultImpl implements IPublishResult {
    public static volatile PublishResultImpl LIZIZ;

    public static PublishResultImpl LIZ() {
        if (LIZIZ == null) {
            synchronized (PublishResultImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new PublishResultImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onTeenCreationPublishSuccess(TeenCreationPublishSuccessEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getInAppPushActivity() != null) {
            PublishResultManager.INSTANCE.showSuccessInAppPush(event);
        }
    }
}
