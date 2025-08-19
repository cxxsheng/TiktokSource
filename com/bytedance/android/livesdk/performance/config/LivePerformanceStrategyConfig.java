package com.bytedance.android.livesdk.performance.config;

import X.C2378001HwB;
import X.C2378021HwD;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes49.dex */
public class LivePerformanceStrategyConfig {

    @SerializedName("lintEnable")
    public boolean mLintEnable;

    @SerializedName("enable")
    public boolean mEnable = true;

    @SerializedName("performance_degrade_list")
    public List<C2378001HwB> mPerformanceDegradeList = new ArrayList();

    @SerializedName("performance_enhance_list")
    public List<C2378001HwB> mPerformanceEnhanceList = new ArrayList();

    @SerializedName("power_degrade_list")
    public List<C2378021HwD> mPowerDegradeList = new ArrayList();

    @SerializedName("power_enhance_list")
    public List<C2378021HwD> mPowerEnhanceList = new ArrayList();

    @SerializedName("recover_duration")
    public long mRecoverDuration = 240000;

    public boolean getEnable() {
        return this.mEnable;
    }

    public boolean getLintEnable() {
        return this.mLintEnable;
    }

    public List<C2378001HwB> getPerformanceDegradeList() {
        return this.mPerformanceDegradeList;
    }

    public List<C2378001HwB> getPerformanceEnhanceList() {
        return this.mPerformanceEnhanceList;
    }

    public List<C2378021HwD> getPowerDegradeList() {
        return this.mPowerDegradeList;
    }

    public List<C2378021HwD> getPowerEnhanceList() {
        return this.mPowerEnhanceList;
    }

    public long getRecoverDuration() {
        return this.mRecoverDuration;
    }

    public LivePerformanceStrategyConfig() {
        this.mPerformanceDegradeList.add(new C2378001HwB(30000L, 1, 1, 40.0d, 0.4d));
        this.mPerformanceDegradeList.add(new C2378001HwB(30000L, 1, 2, 42.0d, 0.44d));
        this.mPerformanceDegradeList.add(new C2378001HwB(30000L, 1, 3, 43.0d, 0.53d));
        this.mPerformanceDegradeList.add(new C2378001HwB(30000L, 1, 4, 44.0d, 0.68d));
        this.mPowerDegradeList.add(new C2378021HwD(0, 11, false, 20));
        this.mPowerEnhanceList.add(new C2378021HwD(1, 16, true, 90));
    }

    public void setEnable(boolean z) {
        this.mEnable = z;
    }

    public void setLintEnable(boolean z) {
        this.mLintEnable = z;
    }

    public void setPerformanceDegradeList(List<C2378001HwB> list) {
        this.mPerformanceDegradeList = list;
    }

    public void setPerformanceEnhanceList(List<C2378001HwB> list) {
        this.mPerformanceEnhanceList = list;
    }

    public void setPowerDegradeList(List<C2378021HwD> list) {
        this.mPowerDegradeList = list;
    }

    public void setPowerEnhanceList(List<C2378021HwD> list) {
        this.mPowerEnhanceList = list;
    }

    public void setRecoverDuration(long j) {
        this.mRecoverDuration = j;
    }
}
