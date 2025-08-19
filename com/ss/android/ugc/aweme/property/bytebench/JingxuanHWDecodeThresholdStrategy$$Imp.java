package com.ss.android.ugc.aweme.property.bytebench;

import X.C1787390wVK;
import X.InterfaceC1778310wGg;
import X.InterfaceC194900iG;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class JingxuanHWDecodeThresholdStrategy$$Imp implements JingxuanHWDecodeThresholdStrategy {
    public InterfaceC1778310wGg mStrategyImp;
    public Gson mGson = new Gson();
    public int mRepoName = 0;
    public final ConcurrentHashMap<String, Object> mStickyStrategy = new ConcurrentHashMap<>();
    public InterfaceC194900iG mDefaultCreate = new InterfaceC194900iG() { // from class: X.01g8
    };

    @Override // com.ss.android.ugc.aweme.property.bytebench.JingxuanHWDecodeThresholdStrategy
    public void updateValue() {
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.JingxuanHWDecodeThresholdStrategy
    public String getByteVC1HWDecodeThreshold() {
        String strLIZLLL;
        Object obj = this.mStickyStrategy.get("bytebench_bytevc1_hwdecode_threshold_jx");
        if (obj != null) {
            return (String) obj;
        }
        try {
            synchronized (this) {
                if (this.mStickyStrategy.contains("bytebench_bytevc1_hwdecode_threshold_jx")) {
                    strLIZLLL = (String) this.mStickyStrategy.get("bytebench_bytevc1_hwdecode_threshold_jx");
                } else {
                    strLIZLLL = C1787390wVK.LIZIZ.LIZLLL(this.mRepoName, "bytebench_bytevc1_hwdecode_threshold_jx");
                    if (strLIZLLL == null) {
                        strLIZLLL = "";
                    }
                    this.mStickyStrategy.put("bytebench_bytevc1_hwdecode_threshold_jx", strLIZLLL);
                }
            }
            return strLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.jin3", "gbytvc1hwdecthr1", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.JingxuanHWDecodeThresholdStrategy
    public String getH264HWDecodeThreshold() {
        String strLIZLLL;
        Object obj = this.mStickyStrategy.get("bytebench_bytevc0_hwdecode_threshold_jx");
        if (obj != null) {
            return (String) obj;
        }
        try {
            synchronized (this) {
                if (this.mStickyStrategy.contains("bytebench_bytevc0_hwdecode_threshold_jx")) {
                    strLIZLLL = (String) this.mStickyStrategy.get("bytebench_bytevc0_hwdecode_threshold_jx");
                } else {
                    strLIZLLL = C1787390wVK.LIZIZ.LIZLLL(this.mRepoName, "bytebench_bytevc0_hwdecode_threshold_jx");
                    if (strLIZLLL == null) {
                        strLIZLLL = "";
                    }
                    this.mStickyStrategy.put("bytebench_bytevc0_hwdecode_threshold_jx", strLIZLLL);
                }
            }
            return strLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.jin3", "gh2hwdecthr1", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.JingxuanHWDecodeThresholdStrategy, X.InterfaceC1787470wVS
    public void setByteBenchStrategy(InterfaceC1778310wGg interfaceC1778310wGg) {
        this.mRepoName = interfaceC1778310wGg.LIZIZ();
        this.mStrategyImp = interfaceC1778310wGg;
    }
}
