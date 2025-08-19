package com.ss.android.ugc.aweme.miniapp.bdp.service.video;

import com.ss.android.ugc.aweme.miniapp.bdp.service.video.VideoPublishState;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class VideoPublishTask implements Serializable {
    public VideoPublishState state;
    public final String taskId;
    public final VideoPublishStateChangeListener videoPublishStateChangeListener;

    public interface VideoPublishStateChangeListener extends Serializable {
        void onStateChanged(VideoPublishState videoPublishState, VideoPublishState videoPublishState2);
    }

    public final VideoPublishState getState() {
        return this.state;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final VideoPublishStateChangeListener getVideoPublishStateChangeListener() {
        return this.videoPublishStateChangeListener;
    }

    public final void setState(VideoPublishState value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.videoPublishStateChangeListener.onStateChanged(this.state, value);
        this.state = value;
    }

    public VideoPublishTask(String taskId, VideoPublishStateChangeListener videoPublishStateChangeListener) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(videoPublishStateChangeListener, "videoPublishStateChangeListener");
        this.taskId = taskId;
        this.videoPublishStateChangeListener = videoPublishStateChangeListener;
        this.state = VideoPublishState.Start.INSTANCE;
    }
}
