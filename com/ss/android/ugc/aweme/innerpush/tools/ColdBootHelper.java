package com.ss.android.ugc.aweme.innerpush.tools;

import com.ss.android.ugc.aweme.innerpush.api.model.event.ColdBootEvent;
import kotlin.jvm.JvmStatic;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes44.dex */
public final class ColdBootHelper {
    public static volatile boolean firstFrameFinished;
    public static final ColdBootHelper INSTANCE = new ColdBootHelper();
    public static volatile long firstFrameFinishedTime = Long.MAX_VALUE;

    @JvmStatic
    public static /* synthetic */ void getFirstFrameFinished$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getFirstFrameFinishedTime$annotations() {
    }

    public static final boolean getFirstFrameFinished() {
        return firstFrameFinished;
    }

    public static final long getFirstFrameFinishedTime() {
        return firstFrameFinishedTime;
    }

    @JvmStatic
    public static final void onFirstFrameFinished() {
        if (firstFrameFinished) {
            return;
        }
        firstFrameFinished = true;
        firstFrameFinishedTime = System.currentTimeMillis();
        EventBus.getDefault().post(new ColdBootEvent());
    }
}
