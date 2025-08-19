package com.bytedance.bdlocation.trace;

import com.bytedance.bdlocation.BDLocation;
import com.bytedance.bdlocation.LocationUtil;
import com.bytedance.bdlocation.callback.LocateCallback;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.exception.BDLocationException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class LocationTrace implements LocateCallback {
    public boolean isCache;
    public TraceCallback mCallback;
    public BDLocationException mError;
    public long mFirstCallbackTimeMs;
    public long mGeocodeDuration;
    public BDLocation mLocation;
    public long mStartTimeMs;
    public long mStopTimeMs;
    public final String mTag;
    public List<Throwable> mThrowables = Collections.synchronizedList(new ArrayList(3));

    public long getStartTimeMs() {
        return this.mStartTimeMs;
    }

    public String getTag() {
        return this.mTag;
    }

    public void clearCauses() {
        this.mThrowables.clear();
    }

    public void endTrace() throws JSONException {
        endTrace(false);
    }

    public long getTraceTimeMs() {
        return this.mStopTimeMs - this.mStartTimeMs;
    }

    private void reset() {
        this.isCache = false;
        this.mStopTimeMs = 0L;
        this.mFirstCallbackTimeMs = 0L;
        this.mLocation = null;
        this.mError = null;
        this.mGeocodeDuration = 0L;
    }

    public BDLocationException getAllCauses() {
        if (!this.mThrowables.isEmpty()) {
            return new BDLocationException(new ArrayList(this.mThrowables));
        }
        return this.mError;
    }

    public void startTrace() {
        TraceCallback traceCallback = this.mCallback;
        if (traceCallback != null) {
            traceCallback.onStart(this);
        }
        this.mStartTimeMs = System.currentTimeMillis();
        BDLocationConfig.isDebug();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocationTrace{mTag='");
        sb.append(this.mTag);
        sb.append('\'');
        sb.append(", mStartTimeMs=");
        sb.append(this.mStartTimeMs);
        sb.append(", isCache=");
        sb.append(this.isCache);
        sb.append(", mStopTimeMs=");
        sb.append(this.mStopTimeMs);
        sb.append(", mLocation=");
        sb.append(this.mLocation);
        sb.append(", mError=");
        sb.append(this.mError);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setTraceCallback(TraceCallback traceCallback) {
        this.mCallback = traceCallback;
    }

    @Override // com.bytedance.bdlocation.callback.LocateCallback
    public void onLocateStart(String str) {
        TraceCallback traceCallback = this.mCallback;
        if (traceCallback != null) {
            traceCallback.onLocateStart(str);
        }
    }

    @Override // com.bytedance.bdlocation.callback.LocateCallback
    public void onLocateStop(String str) {
        TraceCallback traceCallback = this.mCallback;
        if (traceCallback != null) {
            traceCallback.onLocateStop(str);
        }
    }

    public void addGeocodeDuration(long j) {
        if (this.mGeocodeDuration == 0) {
            this.mGeocodeDuration = j;
        }
    }

    public void reduce(BDLocationException bDLocationException) throws JSONException {
        addTraceInfo(bDLocationException);
        endTrace(true);
        reset();
    }

    public LocationTrace(String str) {
        this.mTag = str;
    }

    public void addTraceInfo(BDLocationException bDLocationException) {
        TraceCallback traceCallback = this.mCallback;
        if (traceCallback != null) {
            traceCallback.onError(bDLocationException);
        }
        this.mError = bDLocationException;
        try {
            if (this.mThrowables.size() < 16) {
                this.mThrowables.add(bDLocationException);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.tra2.LocationTrace", "addTraceInfo", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (this.mFirstCallbackTimeMs == 0) {
            this.mFirstCallbackTimeMs = System.currentTimeMillis();
        }
    }

    public void addTraceInfo(BDLocation bDLocation) {
        TraceCallback traceCallback = this.mCallback;
        if (traceCallback != null) {
            traceCallback.onLocationChanged(new BDLocation(bDLocation));
        }
        this.mLocation = bDLocation;
        this.isCache = bDLocation.isCache();
        if (this.mFirstCallbackTimeMs == 0) {
            this.mFirstCallbackTimeMs = System.currentTimeMillis();
        }
    }

    private void endTrace(boolean z) throws JSONException {
        int i;
        TraceCallback traceCallback = this.mCallback;
        if (traceCallback != null && !z) {
            traceCallback.onStop();
        }
        this.mStopTimeMs = System.currentTimeMillis();
        BDLocation bDLocation = this.mLocation;
        BDLocationException bDLocationException = this.mError;
        BDLocationConfig.isDebug();
        if (this.mFirstCallbackTimeMs == 0) {
            this.mFirstCallbackTimeMs = System.currentTimeMillis();
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("biz_module", this.mTag);
            if (LocationUtil.isBackground()) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("background", i);
            if (bDLocation != null) {
                jSONObject.put("total_duration", this.mFirstCallbackTimeMs - this.mStartTimeMs);
                jSONObject.put("reverse_gis_cost", this.mGeocodeDuration);
                jSONObject.put("reduce", z);
                jSONObject.put("status", 1);
                return;
            }
            if (bDLocationException != null) {
                jSONObject.put("total_duration", this.mFirstCallbackTimeMs - this.mStartTimeMs);
                jSONObject.put("status", 0);
                jSONObject.put("reduce", z);
                jSONObject2.put("locate_fail_code", bDLocationException.getCode());
                jSONObject2.put("locate_fail_reason", bDLocationException.getMessage());
                for (Map.Entry<String, String> entry : bDLocationException.getExtra().entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.tra2.LocationTrace", "endTrace", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.bdlocation.callback.LocateCallback
    public void onLocateChange(String str, BDLocation bDLocation) {
        TraceCallback traceCallback = this.mCallback;
        if (traceCallback != null) {
            traceCallback.onLocateChange(str, bDLocation);
        }
    }

    @Override // com.bytedance.bdlocation.callback.LocateCallback
    public void onLocateError(String str, BDLocationException bDLocationException) {
        TraceCallback traceCallback = this.mCallback;
        if (traceCallback != null) {
            traceCallback.onLocateError(str, bDLocationException);
        }
    }
}
