package com.ss.android.ugc.playerkit.simapicommon.model;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Serializable;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class SimVideoFrameOffset implements Serializable {
    public int frame;
    public int offset;
    public int time;

    public int getFrame() {
        return this.frame;
    }

    public int getOffset() {
        return this.offset;
    }

    public int getTime() {
        return this.time;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimVideoFrameOffset{frame=");
        sb.append(this.frame);
        sb.append(", time=");
        sb.append(this.time);
        sb.append(", offset=");
        sb.append(this.offset);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setFrame(int i) {
        this.frame = i;
    }

    public void setOffset(int i) {
        this.offset = i;
    }

    public void setTime(int i) {
        this.time = i;
    }

    public static SimVideoFrameOffset[] fromJSON(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            SimVideoFrameOffset[] simVideoFrameOffsetArr = new SimVideoFrameOffset[length];
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                simVideoFrameOffsetArr[i] = new SimVideoFrameOffset(jSONObject.optInt("frame", 0), jSONObject.optInt("time", 0), jSONObject.optInt("offset", 0));
            }
            return simVideoFrameOffsetArr;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pla3.sim5.mo.sim69", "fjson", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public SimVideoFrameOffset(int i, int i2, int i3) {
        this.frame = i;
        this.time = i2;
        this.offset = i3;
    }
}
