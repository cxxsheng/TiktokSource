package com.bytedance.apm6.consumer.slardar.send.downgrade;

import android.content.Context;
import com.bytedance.apm6.consumer.slardar.send.downgrade.DowngradeInfo;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class DowngradeController {
    public DowngradeDataStorage mDataStorage;
    public volatile DowngradeInfo mInfo;

    public static class SINGLETON {
        public static final DowngradeController sInstance = new DowngradeController();
    }

    public static DowngradeController getInstance() {
        return SINGLETON.sInstance;
    }

    public void init(Context context) {
        DowngradeDataStorage downgradeDataStorage = new DowngradeDataStorage(context);
        this.mDataStorage = downgradeDataStorage;
        setDowngradeInfo(downgradeDataStorage.loadFromSp(), false);
    }

    public void setDowngradeInfo(DowngradeInfo downgradeInfo, boolean z) {
        DowngradeDataStorage downgradeDataStorage;
        if (downgradeInfo != null) {
            synchronized (this) {
                this.mInfo = downgradeInfo;
            }
            if (z && (downgradeDataStorage = this.mDataStorage) != null) {
                downgradeDataStorage.save(downgradeInfo);
            }
        }
    }

    public boolean uploadEnabled(JSONObject jSONObject, int i) {
        boolean z = true;
        if (this.mInfo == null || System.currentTimeMillis() > this.mInfo.expireTime) {
            return true;
        }
        String strValueOf = String.valueOf(i);
        String strOptString = jSONObject.optString("log_type");
        synchronized (this) {
            DowngradeInfo.LogType logType = DowngradeInfo.LogType.SERVICE_MONITOR;
            if (logType.logType.equals(strOptString)) {
                String strOptString2 = jSONObject.optString("service");
                DowngradeInfo.SubInfo subInfo = this.mInfo.mEventMap.get(logType);
                if (subInfo != null) {
                    JSONObject jSONObject2 = subInfo.aidMap.get(strValueOf);
                    if (jSONObject2 != null && jSONObject2.optInt(strOptString2, -1) != -1) {
                        if (jSONObject2.optInt(strOptString2, -1) != 1) {
                            z = false;
                        }
                        return z;
                    }
                    return subInfo.defaultRate;
                }
            } else {
                DowngradeInfo.SubInfo subInfo2 = this.mInfo.mEventMap.get(DowngradeInfo.LogType.OTHER_LOG_TYPE);
                if (subInfo2 != null) {
                    JSONObject jSONObject3 = subInfo2.aidMap.get(strValueOf);
                    if (jSONObject3 != null && jSONObject3.optInt(strOptString, -1) != -1) {
                        if (jSONObject3.optInt(strOptString, -1) != 1) {
                            z = false;
                        }
                        return z;
                    }
                    return subInfo2.defaultRate;
                }
            }
            return true;
        }
    }
}
