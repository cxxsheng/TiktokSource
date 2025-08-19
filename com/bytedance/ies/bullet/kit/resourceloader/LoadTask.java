package com.bytedance.ies.bullet.kit.resourceloader;

import android.net.Uri;

/* loaded from: classes26.dex */
public final class LoadTask {
    public int progress;
    public OnTaskProgressUpdateListener updateListener;
    public Uri uri;

    public interface OnTaskProgressUpdateListener {
        void onUpdate(int i);
    }

    public final int getProgress() {
        return this.progress;
    }

    public final OnTaskProgressUpdateListener getUpdateListener() {
        return this.updateListener;
    }

    public final Uri getUri() {
        return this.uri;
    }

    public LoadTask() {
        this(null, 0, null);
    }

    public final void setProgress(int i) {
        this.progress = i;
    }

    public final void setUpdateListener(OnTaskProgressUpdateListener onTaskProgressUpdateListener) {
        this.updateListener = onTaskProgressUpdateListener;
    }

    public final void setUri(Uri uri) {
        this.uri = uri;
    }

    public LoadTask(Uri uri, int i, OnTaskProgressUpdateListener onTaskProgressUpdateListener) {
        this.uri = uri;
        this.progress = i;
        this.updateListener = onTaskProgressUpdateListener;
    }
}
