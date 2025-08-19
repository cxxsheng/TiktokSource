package com.bytedance.ies.ugc.classroom_host_impl.platform;

import com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer;
import com.bytedance.classroom.hostapi.platform.IHostPlayer;
import com.bytedance.ies.ugc.classroom_host_impl.video.EPSimVideoPlayer;

/* loaded from: classes36.dex */
public final class ClassroomHostPlayer implements IHostPlayer {
    @Override // com.bytedance.classroom.hostapi.platform.base.IBaseHostPlayer
    public IVideoPlayer createVideoPlayer() {
        return new EPSimVideoPlayer();
    }
}
