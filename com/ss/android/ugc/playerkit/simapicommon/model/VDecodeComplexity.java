package com.ss.android.ugc.playerkit.simapicommon.model;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class VDecodeComplexity implements Serializable {
    public int predDecodeComplexity = -1;
    public int recDecodeComplexity = -1;
    public int resolutionComplexity = -1;

    public int getPredDecodeComplexity() {
        return this.predDecodeComplexity;
    }

    public int getRecDecodeComplexity() {
        return this.recDecodeComplexity;
    }

    public int getResolutionComplexity() {
        return this.resolutionComplexity;
    }

    public boolean valid() {
        if (this.recDecodeComplexity == -1 && this.resolutionComplexity == -1) {
            return false;
        }
        return true;
    }

    public String compressedString() {
        if (valid()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.predDecodeComplexity);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(this.recDecodeComplexity);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(this.resolutionComplexity);
            return StringBuilderCache.release(sb);
        }
        return null;
    }

    public static VDecodeComplexity fromJson(String str) {
        VDecodeComplexity vDecodeComplexity = new VDecodeComplexity();
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                vDecodeComplexity.predDecodeComplexity = jSONObject.optInt("pred", -1);
                vDecodeComplexity.recDecodeComplexity = jSONObject.optInt("rec", -1);
                vDecodeComplexity.resolutionComplexity = jSONObject.optInt("resolution", -1);
                return vDecodeComplexity;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.pla3.sim5.mo.vd", "fj", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return vDecodeComplexity;
    }
}
