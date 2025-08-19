package com.ss.android.ugc.aweme.property.bytebench;

import X.C1787390wVK;
import X.InterfaceC1778310wGg;
import X.InterfaceC194900iG;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes47.dex */
public class ByteBenchStrategyHWFastImportConfiguration$$Imp implements ByteBenchStrategyHWFastImportConfiguration {
    public InterfaceC1778310wGg mStrategyImp;
    public Gson mGson = new Gson();
    public int mRepoName = 0;
    public final ConcurrentHashMap<String, Object> mStickyStrategy = new ConcurrentHashMap<>();
    public InterfaceC194900iG mDefaultCreate = new InterfaceC194900iG() { // from class: X.1G2y
    };

    @Override // com.ss.android.ugc.aweme.property.bytebench.ByteBenchStrategyHWFastImportConfiguration
    public void updateValue() {
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.ByteBenchStrategyHWFastImportConfiguration
    public String get1080PHighFpsByteVC1FastImportConfig() {
        String strLIZLLL;
        Object obj = this.mStickyStrategy.get("bytebench_bytevc1_1080p_highfps_fastimport");
        if (obj != null) {
            return (String) obj;
        }
        try {
            synchronized (this) {
                if (this.mStickyStrategy.contains("bytebench_bytevc1_1080p_highfps_fastimport")) {
                    strLIZLLL = (String) this.mStickyStrategy.get("bytebench_bytevc1_1080p_highfps_fastimport");
                } else {
                    strLIZLLL = C1787390wVK.LIZIZ.LIZLLL(this.mRepoName, "bytebench_bytevc1_1080p_highfps_fastimport");
                    if (strLIZLLL == null) {
                        strLIZLLL = "";
                    }
                    this.mStickyStrategy.put("bytebench_bytevc1_1080p_highfps_fastimport", strLIZLLL);
                }
            }
            return strLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.byt4", "get7phigfpbytvc1fas1imp1con", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.ByteBenchStrategyHWFastImportConfiguration
    public String get1080PHighFpsH264FastImportConfig() {
        String strLIZLLL;
        Object obj = this.mStickyStrategy.get("bytebench_bytevc0_1080p_highfps_fastimport");
        if (obj != null) {
            return (String) obj;
        }
        try {
            synchronized (this) {
                if (this.mStickyStrategy.contains("bytebench_bytevc0_1080p_highfps_fastimport")) {
                    strLIZLLL = (String) this.mStickyStrategy.get("bytebench_bytevc0_1080p_highfps_fastimport");
                } else {
                    strLIZLLL = C1787390wVK.LIZIZ.LIZLLL(this.mRepoName, "bytebench_bytevc0_1080p_highfps_fastimport");
                    if (strLIZLLL == null) {
                        strLIZLLL = "";
                    }
                    this.mStickyStrategy.put("bytebench_bytevc0_1080p_highfps_fastimport", strLIZLLL);
                }
            }
            return strLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.byt4", "get7phigfph2fas1imp1con", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.ByteBenchStrategyHWFastImportConfiguration
    public String get1080PLowFpsByteVC1FastImportConfig() {
        String strLIZLLL;
        Object obj = this.mStickyStrategy.get("bytebench_bytevc1_1080p_lowfps_fastimport");
        if (obj != null) {
            return (String) obj;
        }
        try {
            synchronized (this) {
                if (this.mStickyStrategy.contains("bytebench_bytevc1_1080p_lowfps_fastimport")) {
                    strLIZLLL = (String) this.mStickyStrategy.get("bytebench_bytevc1_1080p_lowfps_fastimport");
                } else {
                    strLIZLLL = C1787390wVK.LIZIZ.LIZLLL(this.mRepoName, "bytebench_bytevc1_1080p_lowfps_fastimport");
                    if (strLIZLLL == null) {
                        strLIZLLL = "";
                    }
                    this.mStickyStrategy.put("bytebench_bytevc1_1080p_lowfps_fastimport", strLIZLLL);
                }
            }
            return strLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.byt4", "get7plowfpbytvc1fas1imp1con", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.ByteBenchStrategyHWFastImportConfiguration
    public String get1080PLowFpsH264FastImportConfig() {
        String strLIZLLL;
        Object obj = this.mStickyStrategy.get("bytebench_bytevc0_1080p_lowfps_fastimport");
        if (obj != null) {
            return (String) obj;
        }
        try {
            synchronized (this) {
                if (this.mStickyStrategy.contains("bytebench_bytevc0_1080p_lowfps_fastimport")) {
                    strLIZLLL = (String) this.mStickyStrategy.get("bytebench_bytevc0_1080p_lowfps_fastimport");
                } else {
                    strLIZLLL = C1787390wVK.LIZIZ.LIZLLL(this.mRepoName, "bytebench_bytevc0_1080p_lowfps_fastimport");
                    if (strLIZLLL == null) {
                        strLIZLLL = "";
                    }
                    this.mStickyStrategy.put("bytebench_bytevc0_1080p_lowfps_fastimport", strLIZLLL);
                }
            }
            return strLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.byt4", "get7plowfph2fas1imp1con", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.ByteBenchStrategyHWFastImportConfiguration
    public String get4KHighFpsByteVC1FastImportConfig() {
        String strLIZLLL;
        Object obj = this.mStickyStrategy.get("bytebench_bytevc1_4k_highfps_fastimport");
        if (obj != null) {
            return (String) obj;
        }
        try {
            synchronized (this) {
                if (this.mStickyStrategy.contains("bytebench_bytevc1_4k_highfps_fastimport")) {
                    strLIZLLL = (String) this.mStickyStrategy.get("bytebench_bytevc1_4k_highfps_fastimport");
                } else {
                    strLIZLLL = C1787390wVK.LIZIZ.LIZLLL(this.mRepoName, "bytebench_bytevc1_4k_highfps_fastimport");
                    if (strLIZLLL == null) {
                        strLIZLLL = "";
                    }
                    this.mStickyStrategy.put("bytebench_bytevc1_4k_highfps_fastimport", strLIZLLL);
                }
            }
            return strLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.byt4", "get6khigfpbytvc1fas1imp1con", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.ByteBenchStrategyHWFastImportConfiguration
    public String get4KHighFpsH264FastImportConfig() {
        String strLIZLLL;
        Object obj = this.mStickyStrategy.get("bytebench_bytevc0_4k_highfps_fastimport");
        if (obj != null) {
            return (String) obj;
        }
        try {
            synchronized (this) {
                if (this.mStickyStrategy.contains("bytebench_bytevc0_4k_highfps_fastimport")) {
                    strLIZLLL = (String) this.mStickyStrategy.get("bytebench_bytevc0_4k_highfps_fastimport");
                } else {
                    strLIZLLL = C1787390wVK.LIZIZ.LIZLLL(this.mRepoName, "bytebench_bytevc0_4k_highfps_fastimport");
                    if (strLIZLLL == null) {
                        strLIZLLL = "";
                    }
                    this.mStickyStrategy.put("bytebench_bytevc0_4k_highfps_fastimport", strLIZLLL);
                }
            }
            return strLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.byt4", "get6khigfph2fas1imp1con", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.ByteBenchStrategyHWFastImportConfiguration
    public String get4KLowFpsByteVC1FastImportConfig() {
        String strLIZLLL;
        Object obj = this.mStickyStrategy.get("bytebench_bytevc1_4k_lowfps_fastimport");
        if (obj != null) {
            return (String) obj;
        }
        try {
            synchronized (this) {
                if (this.mStickyStrategy.contains("bytebench_bytevc1_4k_lowfps_fastimport")) {
                    strLIZLLL = (String) this.mStickyStrategy.get("bytebench_bytevc1_4k_lowfps_fastimport");
                } else {
                    strLIZLLL = C1787390wVK.LIZIZ.LIZLLL(this.mRepoName, "bytebench_bytevc1_4k_lowfps_fastimport");
                    if (strLIZLLL == null) {
                        strLIZLLL = "";
                    }
                    this.mStickyStrategy.put("bytebench_bytevc1_4k_lowfps_fastimport", strLIZLLL);
                }
            }
            return strLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.byt4", "get6klowfpbytvc1fas1imp1con", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.ByteBenchStrategyHWFastImportConfiguration
    public String get4KLowFpsH264FastImportConfig() {
        String strLIZLLL;
        Object obj = this.mStickyStrategy.get("bytebench_bytevc0_4k_lowfps_fastimport");
        if (obj != null) {
            return (String) obj;
        }
        try {
            synchronized (this) {
                if (this.mStickyStrategy.contains("bytebench_bytevc0_4k_lowfps_fastimport")) {
                    strLIZLLL = (String) this.mStickyStrategy.get("bytebench_bytevc0_4k_lowfps_fastimport");
                } else {
                    strLIZLLL = C1787390wVK.LIZIZ.LIZLLL(this.mRepoName, "bytebench_bytevc0_4k_lowfps_fastimport");
                    if (strLIZLLL == null) {
                        strLIZLLL = "";
                    }
                    this.mStickyStrategy.put("bytebench_bytevc0_4k_lowfps_fastimport", strLIZLLL);
                }
            }
            return strLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.byt4", "get6klowfph2fas1imp1con", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.ByteBenchStrategyHWFastImportConfiguration
    public String get4KMidFpsByteVC1FastImportConfig() {
        String strLIZLLL;
        Object obj = this.mStickyStrategy.get("bytebench_bytevc1_4k_midfps_fastimport");
        if (obj != null) {
            return (String) obj;
        }
        try {
            synchronized (this) {
                if (this.mStickyStrategy.contains("bytebench_bytevc1_4k_midfps_fastimport")) {
                    strLIZLLL = (String) this.mStickyStrategy.get("bytebench_bytevc1_4k_midfps_fastimport");
                } else {
                    strLIZLLL = C1787390wVK.LIZIZ.LIZLLL(this.mRepoName, "bytebench_bytevc1_4k_midfps_fastimport");
                    if (strLIZLLL == null) {
                        strLIZLLL = "";
                    }
                    this.mStickyStrategy.put("bytebench_bytevc1_4k_midfps_fastimport", strLIZLLL);
                }
            }
            return strLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.byt4", "get6kmid1fpbytvc1fas1imp1con", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.ByteBenchStrategyHWFastImportConfiguration
    public String get4KMidFpsH264FastImportConfig() {
        String strLIZLLL;
        Object obj = this.mStickyStrategy.get("bytebench_bytevc0_4k_midfps_fastimport");
        if (obj != null) {
            return (String) obj;
        }
        try {
            synchronized (this) {
                if (this.mStickyStrategy.contains("bytebench_bytevc0_4k_midfps_fastimport")) {
                    strLIZLLL = (String) this.mStickyStrategy.get("bytebench_bytevc0_4k_midfps_fastimport");
                } else {
                    strLIZLLL = C1787390wVK.LIZIZ.LIZLLL(this.mRepoName, "bytebench_bytevc0_4k_midfps_fastimport");
                    if (strLIZLLL == null) {
                        strLIZLLL = "";
                    }
                    this.mStickyStrategy.put("bytebench_bytevc0_4k_midfps_fastimport", strLIZLLL);
                }
            }
            return strLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.byt4", "get6kmid1fph2fas1imp1con", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.ByteBenchStrategyHWFastImportConfiguration
    public String get720PHighFpsByteVC1FastImportConfig() {
        String strLIZLLL;
        Object obj = this.mStickyStrategy.get("bytebench_bytevc1_720p_highfps_fastimport");
        if (obj != null) {
            return (String) obj;
        }
        try {
            synchronized (this) {
                if (this.mStickyStrategy.contains("bytebench_bytevc1_720p_highfps_fastimport")) {
                    strLIZLLL = (String) this.mStickyStrategy.get("bytebench_bytevc1_720p_highfps_fastimport");
                } else {
                    strLIZLLL = C1787390wVK.LIZIZ.LIZLLL(this.mRepoName, "bytebench_bytevc1_720p_highfps_fastimport");
                    if (strLIZLLL == null) {
                        strLIZLLL = "";
                    }
                    this.mStickyStrategy.put("bytebench_bytevc1_720p_highfps_fastimport", strLIZLLL);
                }
            }
            return strLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.byt4", "get18phigfpbytvc1fas1imp1con", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.ByteBenchStrategyHWFastImportConfiguration
    public String get720PHighFpsH264FastImportConfig() {
        String strLIZLLL;
        Object obj = this.mStickyStrategy.get("bytebench_bytevc0_720p_highfps_fastimport");
        if (obj != null) {
            return (String) obj;
        }
        try {
            synchronized (this) {
                if (this.mStickyStrategy.contains("bytebench_bytevc0_720p_highfps_fastimport")) {
                    strLIZLLL = (String) this.mStickyStrategy.get("bytebench_bytevc0_720p_highfps_fastimport");
                } else {
                    strLIZLLL = C1787390wVK.LIZIZ.LIZLLL(this.mRepoName, "bytebench_bytevc0_720p_highfps_fastimport");
                    if (strLIZLLL == null) {
                        strLIZLLL = "";
                    }
                    this.mStickyStrategy.put("bytebench_bytevc0_720p_highfps_fastimport", strLIZLLL);
                }
            }
            return strLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.byt4", "get18phigfph2fas1imp1con", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.ByteBenchStrategyHWFastImportConfiguration
    public String getByteVC1HWDecodeThreshold() {
        String strLIZLLL;
        Object obj = this.mStickyStrategy.get("bytebench_bytevc1_hwdecode_threshold");
        if (obj != null) {
            return (String) obj;
        }
        try {
            synchronized (this) {
                if (this.mStickyStrategy.contains("bytebench_bytevc1_hwdecode_threshold")) {
                    strLIZLLL = (String) this.mStickyStrategy.get("bytebench_bytevc1_hwdecode_threshold");
                } else {
                    strLIZLLL = C1787390wVK.LIZIZ.LIZLLL(this.mRepoName, "bytebench_bytevc1_hwdecode_threshold");
                    if (strLIZLLL == null) {
                        strLIZLLL = "";
                    }
                    this.mStickyStrategy.put("bytebench_bytevc1_hwdecode_threshold", strLIZLLL);
                }
            }
            return strLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.byt4", "gbytvc1hwdecthr1", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.ByteBenchStrategyHWFastImportConfiguration
    public String getH264HWDecodeThreshold() {
        String strLIZLLL;
        Object obj = this.mStickyStrategy.get("bytebench_bytevc0_hwdecode_threshold");
        if (obj != null) {
            return (String) obj;
        }
        try {
            synchronized (this) {
                if (this.mStickyStrategy.contains("bytebench_bytevc0_hwdecode_threshold")) {
                    strLIZLLL = (String) this.mStickyStrategy.get("bytebench_bytevc0_hwdecode_threshold");
                } else {
                    strLIZLLL = C1787390wVK.LIZIZ.LIZLLL(this.mRepoName, "bytebench_bytevc0_hwdecode_threshold");
                    if (strLIZLLL == null) {
                        strLIZLLL = "";
                    }
                    this.mStickyStrategy.put("bytebench_bytevc0_hwdecode_threshold", strLIZLLL);
                }
            }
            return strLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.byt4", "gh2hwdecthr1", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.ByteBenchStrategyHWFastImportConfiguration, X.InterfaceC1787470wVS
    public void setByteBenchStrategy(InterfaceC1778310wGg interfaceC1778310wGg) {
        this.mRepoName = interfaceC1778310wGg.LIZIZ();
        this.mStrategyImp = interfaceC1778310wGg;
    }
}
