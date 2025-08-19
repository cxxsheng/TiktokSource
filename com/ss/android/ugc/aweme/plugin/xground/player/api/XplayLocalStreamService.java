package com.ss.android.ugc.aweme.plugin.xground.player.api;

/* loaded from: classes51.dex */
public interface XplayLocalStreamService {
    int publishVideoStream();

    int pushExternalVideoFrame(XPlayVideoFrame xPlayVideoFrame);

    int setExternalVideoEncodeConfig(XPlayVideoEncodeConfig xPlayVideoEncodeConfig);

    int unPublishVideoStream();
}
