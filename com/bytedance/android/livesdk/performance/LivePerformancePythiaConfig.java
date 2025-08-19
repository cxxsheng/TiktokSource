package com.bytedance.android.livesdk.performance;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes49.dex */
public class LivePerformancePythiaConfig {

    @SerializedName("enable")
    public boolean mEnable;

    @SerializedName("lintEnable")
    public boolean mLintEnable;

    @SerializedName("score_level_four")
    public float mScoreLevelFour;

    @SerializedName("score_level_one")
    public float mScoreLevelOne;

    @SerializedName("score_level_three")
    public float mScoreLevelThree;

    @SerializedName("score_level_two")
    public float mScoreLevelTwo;

    @SerializedName("judge_duration")
    public long mJudgeDuration = 30000;

    @SerializedName("recover_duration")
    public long mRecoverDuration = 60000;
}
