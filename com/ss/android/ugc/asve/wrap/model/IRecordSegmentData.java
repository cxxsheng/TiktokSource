package com.ss.android.ugc.asve.wrap.model;

import com.ss.android.vesdk.ROTATE_DEGREE;

/* loaded from: classes10.dex */
public interface IRecordSegmentData {
    long getAudioLength();

    String getAudioPath();

    float getAudioSpeed();

    ROTATE_DEGREE getRotate();

    long getTrimIn();

    long getTrimOut();

    long getVideoLength();

    String getVideoPath();

    float getVideoSpeed();

    void setTrimOut(long j);
}
