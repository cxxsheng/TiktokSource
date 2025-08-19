package com.bytedance.unitm.core;

import android.content.Context;
import android.os.Looper;
import android.util.Pair;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unitm.util.TLog;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes36.dex */
public abstract class BaseThermalStatusGenerator {
    public Context mContext;
    public IListener mListener;
    public Looper mLooper;
    public float mTemp = -99.0f;
    public int mStatus = -1;
    public List<Pair<Float, Float>> thermalThresholdList = new ArrayList();

    public interface IListener {
        void onStatusGenerate(int i, float f);
    }

    public boolean addStatusListener() {
        return false;
    }

    public boolean isEnable() {
        return true;
    }

    public void removeStatusListener() {
    }

    public void setDebugTemp(float f) {
    }

    public float getCurrentTemp() {
        return this.mTemp;
    }

    public int getCurrentThermalStatus() {
        return this.mStatus;
    }

    public synchronized void reset() {
        this.mListener = null;
        removeStatusListener();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reset sync this:");
        sb.append(this);
        TLog.d(StringBuilderCache.release(sb));
    }

    public void setThermalThresholdList(List<Pair<Float, Float>> list) {
        this.thermalThresholdList = list;
    }

    public synchronized boolean setListener(IListener iListener) {
        this.mListener = iListener;
        return addStatusListener();
    }

    public BaseThermalStatusGenerator(Context context, Looper looper) {
        this.mContext = context;
        this.mLooper = looper == null ? context.getMainLooper() : looper;
    }

    public int getThermalStatusFromTemp(float f, boolean z) {
        Object obj;
        int size = this.thermalThresholdList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Pair<Float, Float> pair = this.thermalThresholdList.get(i2);
            if (pair != null) {
                if (z) {
                    obj = pair.first;
                } else {
                    obj = pair.second;
                }
                if (f < ((Float) obj).floatValue()) {
                    break;
                }
                if (!z && i2 == this.mStatus) {
                    return i2;
                }
                i = i2;
            }
        }
        return i;
    }
}
