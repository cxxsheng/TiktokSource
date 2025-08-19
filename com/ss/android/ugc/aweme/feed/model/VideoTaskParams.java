package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes16.dex */
public class VideoTaskParams {
    public static int TYPE_BOTH_TASK_COMPLETED = 3;
    public static int TYPE_DEFAULT = 0;
    public static int TYPE_PLAY_TASK_COMPLETED = 1;
    public static int TYPE_PRELOAD_TASK_COMPLETED = 2;
    public Aweme aweme;
    public String currentPlayingSourceId;
    public int taskType;

    public VideoTaskParams() {
    }

    public final Aweme LIZ() {
        return this.aweme;
    }

    public final String LIZIZ() {
        return this.currentPlayingSourceId;
    }

    public final int LIZJ() {
        return this.taskType;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoTaskParams{currentPlayingSourceId='");
        sb.append(this.currentPlayingSourceId);
        sb.append('\'');
        sb.append(", taskType=");
        sb.append(this.taskType);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LIZLLL(Aweme aweme) {
        this.aweme = aweme;
    }

    public final void LJ(int i) {
        this.taskType = i;
    }

    public VideoTaskParams(String str) {
        this.currentPlayingSourceId = str;
    }
}
