package com.ss.android.ugc.aweme.music.model;

import android.text.TextUtils;
import androidx.core.util.Pools;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class MobClick {
    public static final Pools.SynchronizedPool<MobClick> POOL = new Pools.SynchronizedPool<>(5);
    public String mCategory;
    public String mEventName;
    public JSONObject mExtJson;
    public String mExtValueStr;
    public long mExtValuelong;
    public String mLabelName;
    public String mValue;

    public String getCategory() {
        return this.mCategory;
    }

    public String getEventName() {
        return this.mEventName;
    }

    public JSONObject getExtJson() {
        return this.mExtJson;
    }

    public long getExtValueLong() {
        return this.mExtValuelong;
    }

    public String getExtValueStr() {
        return this.mExtValueStr;
    }

    public String getLabelName() {
        return this.mLabelName;
    }

    public static MobClick obtain() {
        MobClick mobClickAcquire = POOL.acquire();
        if (mobClickAcquire == null) {
            return new MobClick();
        }
        return mobClickAcquire;
    }

    public String getValue() {
        if (TextUtils.isEmpty(this.mValue)) {
            this.mValue = "0";
        }
        return this.mValue;
    }

    public void recycle() {
        clearState();
        POOL.release(this);
    }

    public void clearState() {
        this.mEventName = null;
        this.mLabelName = null;
        this.mValue = null;
        this.mExtValueStr = null;
        this.mExtValuelong = 0L;
        this.mCategory = null;
        this.mExtJson = null;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MobClick{eventName='");
        sb.append(this.mEventName);
        sb.append('\'');
        sb.append(", labelName='");
        sb.append(this.mLabelName);
        sb.append('\'');
        sb.append(", value='");
        sb.append(this.mValue);
        sb.append('\'');
        sb.append(", ext_value_str='");
        sb.append(this.mExtValueStr);
        sb.append('\'');
        sb.append(", ext_value_long=");
        sb.append(this.mExtValuelong);
        sb.append(", category='");
        sb.append(this.mCategory);
        sb.append('\'');
        sb.append(", ext_json=");
        sb.append(this.mExtJson);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public MobClick setCategory(String str) {
        this.mCategory = str;
        return this;
    }

    public MobClick setEventName(String str) {
        this.mEventName = str;
        return this;
    }

    public MobClick setExtValueLong(long j) {
        this.mExtValuelong = j;
        return this;
    }

    public MobClick setExtValueString(String str) {
        this.mExtValueStr = str;
        return this;
    }

    public MobClick setJsonObject(JSONObject jSONObject) {
        this.mExtJson = jSONObject;
        return this;
    }

    public MobClick setLabelName(String str) {
        this.mLabelName = str;
        return this;
    }

    public MobClick setValue(String str) {
        this.mValue = str;
        return this;
    }
}
