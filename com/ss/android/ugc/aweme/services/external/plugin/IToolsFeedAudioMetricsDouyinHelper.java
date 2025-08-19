package com.ss.android.ugc.aweme.services.external.plugin;

import com.ss.android.ugc.aweme.audio_metrics_api.AudioMetricsData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.nio.ByteBuffer;

/* loaded from: classes36.dex */
public interface IToolsFeedAudioMetricsDouyinHelper {
    void checkAudioClose();

    void checkAudioCloseAndReport(String str);

    void checkAudioOpen(int i, int i2, int i3, int i4, Aweme aweme, String str);

    void checkAudioProcess(String str, ByteBuffer[] byteBufferArr, int i, long j);

    boolean checkSwitchOpenOnce(Aweme aweme);

    void putData(AudioMetricsData audioMetricsData);
}
