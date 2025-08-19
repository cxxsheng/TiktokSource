package com.ss.avframework.livestreamv2;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.utils.AVLog;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class LiveStreamAutoRepushManager {
    public final String TAG = "LiveStreamPushFpsDetector";
    public int mDetectIntervalMs;
    public int mEachDetectThresholdInvalidCnt;
    public int mFpsMinDiff;
    public double mFpsMinRatio;
    public String mFpsTriggerPeriods;
    public int[] mFpsTriggerPeriodsArray;
    public int mSingleThreshold;
    public int mSkipDetectTime;
    public int mTriggerPeriodsIndex;

    public int getDetectIntervalMs() {
        return this.mDetectIntervalMs;
    }

    public boolean getResult() {
        if (this.mEachDetectThresholdInvalidCnt >= this.mSingleThreshold) {
            return true;
        }
        return false;
    }

    public void ignoreDetect() {
        int i = this.mTriggerPeriodsIndex + 1;
        int[] iArr = this.mFpsTriggerPeriodsArray;
        int length = i % iArr.length;
        this.mTriggerPeriodsIndex = length;
        this.mSkipDetectTime = iArr[length];
        this.mEachDetectThresholdInvalidCnt = 0;
    }

    public LiveStreamAutoRepushManager(JSONObject jSONObject) {
        this.mDetectIntervalMs = 5000;
        this.mSingleThreshold = 3;
        this.mFpsMinDiff = 2;
        this.mFpsMinRatio = 0.6000000238418579d;
        this.mFpsTriggerPeriods = "0|2|4|8";
        if (jSONObject != null) {
            try {
                if (!jSONObject.isNull("detectIntervalMs")) {
                    this.mDetectIntervalMs = JSONObjectProtectorUtils.getInt(jSONObject, "detectIntervalMs");
                }
                if (!jSONObject.isNull("singleThreshold")) {
                    this.mSingleThreshold = JSONObjectProtectorUtils.getInt(jSONObject, "singleThreshold");
                }
                if (!jSONObject.isNull("minDiff")) {
                    this.mFpsMinDiff = JSONObjectProtectorUtils.getInt(jSONObject, "minDiff");
                }
                if (!jSONObject.isNull("minRatio")) {
                    this.mFpsMinRatio = JSONObjectProtectorUtils.getDouble(jSONObject, "minRatio");
                }
                if (!jSONObject.isNull("triggerPeriods")) {
                    this.mFpsTriggerPeriods = JSONObjectProtectorUtils.getString(jSONObject, "triggerPeriods");
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.LiveStreamAutoRepushManager", "<i", "org/json/JSONException", ProfileManager.VERSION);
                AVLog.ioe("LiveStreamPushFpsDetector", "create LiveStreamPushFpsDetector error. e:" + e);
                return;
            }
        }
        String[] strArrSplit = this.mFpsTriggerPeriods.split("\\|");
        this.mFpsTriggerPeriodsArray = new int[strArrSplit.length];
        for (int i = 0; i < strArrSplit.length; i++) {
            this.mFpsTriggerPeriodsArray[i] = Integer.decode(strArrSplit[i]).intValue();
        }
    }

    public void detect(double d, double d2) {
        int i = this.mSkipDetectTime;
        if (i > 0) {
            this.mSkipDetectTime = i - 1;
            return;
        }
        if (d > 0.0d && d2 < d && d - d2 > this.mFpsMinDiff && d2 < d * this.mFpsMinRatio) {
            this.mEachDetectThresholdInvalidCnt++;
        } else {
            this.mEachDetectThresholdInvalidCnt = 0;
        }
    }
}
