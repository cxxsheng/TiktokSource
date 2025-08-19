package com.bytedance.bdp.app.miniapp.se.video.anchor;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Serializable;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class VideoPoiAnchorInfo implements Serializable {
    public final String poiInfoStr;
    public final int poiType;
    public final String spuId;

    public final int getPoiType() {
        return this.poiType;
    }

    public final String getSpuId() {
        return this.spuId;
    }

    public final String getPoiId() {
        JSONObject jSONObjectLIZ = LIZ();
        if (jSONObjectLIZ != null) {
            return jSONObjectLIZ.optString("poi_id");
        }
        return null;
    }

    public final String getPoiName() {
        JSONObject jSONObjectLIZ = LIZ();
        if (jSONObjectLIZ != null) {
            return jSONObjectLIZ.optString("poi_name");
        }
        return null;
    }

    public final boolean hasPoiInfo() {
        if (LIZ() != null) {
            return true;
        }
        return false;
    }

    public final boolean isPoiInfoValid() {
        if (LIZ() == null) {
            return false;
        }
        String poiName = getPoiName();
        if (TextUtils.isEmpty(getPoiId()) || TextUtils.isEmpty(poiName)) {
            return false;
        }
        return true;
    }

    public final JSONObject LIZ() {
        Object objCreateFailure;
        try {
            objCreateFailure = new JSONObject(this.poiInfoStr);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.se.vi.an.vid169", "gpoii", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (JSONObject) objCreateFailure;
    }

    public VideoPoiAnchorInfo(String str, int i, String str2) {
        this.spuId = str;
        this.poiType = i;
        this.poiInfoStr = str2;
    }
}
