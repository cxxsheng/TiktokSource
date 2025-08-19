package com.ss.bytertc.engine.data;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes13.dex */
public class EchoTestConfig {
    public int audioReportInterval;
    public boolean enableAudio;
    public boolean enableVideo;
    public String roomId;
    public String token;
    public String uid;
    public View view;

    public int getAudioReportInterval() {
        return this.audioReportInterval;
    }

    public boolean getEchoEnabledAudio() {
        return this.enableAudio;
    }

    public boolean getEchoEnabledVideo() {
        return this.enableVideo;
    }

    public View getEchoRenderView() {
        return this.view;
    }

    public String getEchoRoomId() {
        return this.roomId;
    }

    public String getEchoToken() {
        return this.token;
    }

    public String getEchoUid() {
        return this.uid;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EchoTestConfig{view='");
        sb.append(this.view);
        sb.append('\'');
        sb.append("uid='");
        sb.append(this.uid);
        sb.append('\'');
        sb.append(", roomId='");
        sb.append(this.roomId);
        sb.append('\'');
        sb.append(", token='");
        sb.append(this.token);
        sb.append('\'');
        sb.append(", enableAudio='");
        sb.append(this.enableAudio);
        sb.append('\'');
        sb.append(", enableVideo='");
        sb.append(this.enableVideo);
        sb.append('\'');
        sb.append(", audioReportInterval='");
        sb.append(this.audioReportInterval);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public EchoTestConfig(View view, String str, String str2, String str3, boolean z, boolean z2, int i) {
        this.view = view;
        this.uid = str;
        this.roomId = str2;
        this.token = str3;
        this.enableAudio = z;
        this.enableVideo = z2;
        this.audioReportInterval = i;
    }
}
