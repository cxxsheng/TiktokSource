package com.bytedance.ttnet.diagnosis;

import com.bytedance.common.utility.Logger;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* loaded from: classes49.dex */
public class TTGameDiagnosisService {
    public static final String TAG = "TTGameDiagnosisService";
    public static volatile TTGameDiagnosisService sInstance = null;
    public IDiagnosisCallback mDiagnosisCallback = new IDiagnosisCallback() { // from class: X.1Hqs
        @Override // com.bytedance.ttnet.diagnosis.IDiagnosisCallback
        public final void onDiagnosisComplete(String str) {
            Logger.debug();
        }
    };
    public volatile boolean mIsMonitoring;
    public IDiagnosisRequest mRequest;

    public boolean isMonitoring() {
        return this.mIsMonitoring;
    }

    public void monitorEnd() {
        monitorEnd(null);
    }

    public static TTGameDiagnosisService inst() {
        if (sInstance == null) {
            synchronized (TTGameDiagnosisService.class) {
                if (sInstance == null) {
                    sInstance = new TTGameDiagnosisService();
                }
            }
        }
        return sInstance;
    }

    public void doDiagnosisDuringGaming(String str) {
        synchronized (this) {
            if (!this.mIsMonitoring) {
                return;
            }
            this.mRequest.doExtraCommand("diagnosis", str);
        }
    }

    public void monitorEnd(String str) {
        synchronized (this) {
            if (!this.mIsMonitoring) {
                return;
            }
            if (str != null) {
                this.mRequest.doExtraCommand("extra_info", str);
            }
            this.mRequest.doExtraCommand("finish", "");
            this.mIsMonitoring = false;
        }
    }

    public void monitorBegin(String str, String str2) {
        synchronized (this) {
            if (this.mIsMonitoring) {
                return;
            }
            IDiagnosisRequest iDiagnosisRequestCreateRequest = TTNetDiagnosisService.createRequest(4, str, 0, UserPublishActiveness.INVALID_VALUE);
            this.mRequest = iDiagnosisRequestCreateRequest;
            iDiagnosisRequestCreateRequest.start(this.mDiagnosisCallback);
            this.mRequest.doExtraCommand("extra_info", str2);
            this.mIsMonitoring = true;
        }
    }
}
