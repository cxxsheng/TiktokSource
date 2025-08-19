package com.ss.android.ugc.aweme.property.bytebench;

import X.C1787390wVK;
import X.InterfaceC1778310wGg;
import X.InterfaceC194900iG;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class ByteBenchStrategyRecordVideoSizeConfiguration$$Imp implements ByteBenchStrategyRecordVideoSizeConfiguration {
    public InterfaceC1778310wGg mStrategyImp;
    public Gson mGson = new Gson();
    public int mRepoName = 0;
    public final ConcurrentHashMap<String, Object> mStickyStrategy = new ConcurrentHashMap<>();
    public InterfaceC194900iG mDefaultCreate = new InterfaceC194900iG() { // from class: X.01g9
    };

    @Override // com.ss.android.ugc.aweme.property.bytebench.ByteBenchStrategyRecordVideoSizeConfiguration
    public void updateValue() {
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.ByteBenchStrategyRecordVideoSizeConfiguration
    public String getStaticRecordOutputSize() {
        try {
            String strLJIIJJI = this.mStrategyImp.LJIIJJI("d_record_output_size", "");
            if (strLJIIJJI != null) {
                if (strLJIIJJI.length() > 0) {
                    return strLJIIJJI;
                }
            }
            return "";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.byt6", "gsta3recoutsi", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.ByteBenchStrategyRecordVideoSizeConfiguration
    public String getStaticRecordPreviewSize() {
        try {
            String strLJIIJJI = this.mStrategyImp.LJIIJJI("d_record_preview_size", "");
            if (strLJIIJJI != null) {
                if (strLJIIJJI.length() > 0) {
                    return strLJIIJJI;
                }
            }
            return "";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.byt6", "gsta3recpre4si", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.ByteBenchStrategyRecordVideoSizeConfiguration
    public String jingxuanGetStaticRecordOutputSize() {
        try {
            String strLJIIJJI = this.mStrategyImp.LJIIJJI("d_record_output_size_jx", "");
            if (strLJIIJJI != null) {
                if (strLJIIJJI.length() > 0) {
                    return strLJIIJJI;
                }
            }
            return "";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.byt6", "jigsta3recoutsi", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.ByteBenchStrategyRecordVideoSizeConfiguration
    public String jingxuanGetStaticRecordPreviewSize() {
        try {
            String strLJIIJJI = this.mStrategyImp.LJIIJJI("d_record_preview_size_jx", "");
            if (strLJIIJJI != null) {
                if (strLJIIJJI.length() > 0) {
                    return strLJIIJJI;
                }
            }
            return "";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.byt6", "jigsta3recpre4si", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.ByteBenchStrategyRecordVideoSizeConfiguration
    public String getRecordOutputSize() {
        String strLIZLLL;
        Object obj = this.mStickyStrategy.get("d_record_output_size");
        if (obj != null) {
            return (String) obj;
        }
        try {
            synchronized (this) {
                if (this.mStickyStrategy.contains("d_record_output_size")) {
                    strLIZLLL = (String) this.mStickyStrategy.get("d_record_output_size");
                } else {
                    strLIZLLL = C1787390wVK.LIZIZ.LIZLLL(this.mRepoName, "d_record_output_size");
                    if (strLIZLLL == null) {
                        strLIZLLL = "";
                    }
                    this.mStickyStrategy.put("d_record_output_size", strLIZLLL);
                }
            }
            return strLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.byt6", "grecoutsi", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.ByteBenchStrategyRecordVideoSizeConfiguration
    public String getRecordPreviewSize() {
        String strLIZLLL;
        Object obj = this.mStickyStrategy.get("d_record_preview_size");
        if (obj != null) {
            return (String) obj;
        }
        try {
            synchronized (this) {
                if (this.mStickyStrategy.contains("d_record_preview_size")) {
                    strLIZLLL = (String) this.mStickyStrategy.get("d_record_preview_size");
                } else {
                    strLIZLLL = C1787390wVK.LIZIZ.LIZLLL(this.mRepoName, "d_record_preview_size");
                    if (strLIZLLL == null) {
                        strLIZLLL = "";
                    }
                    this.mStickyStrategy.put("d_record_preview_size", strLIZLLL);
                }
            }
            return strLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.byt6", "grecpre4si", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.ByteBenchStrategyRecordVideoSizeConfiguration
    public String jingxuanGetRecordOutputSize() {
        String strLIZLLL;
        Object obj = this.mStickyStrategy.get("d_record_output_size_jx");
        if (obj != null) {
            return (String) obj;
        }
        try {
            synchronized (this) {
                if (this.mStickyStrategy.contains("d_record_output_size_jx")) {
                    strLIZLLL = (String) this.mStickyStrategy.get("d_record_output_size_jx");
                } else {
                    strLIZLLL = C1787390wVK.LIZIZ.LIZLLL(this.mRepoName, "d_record_output_size_jx");
                    if (strLIZLLL == null) {
                        strLIZLLL = "";
                    }
                    this.mStickyStrategy.put("d_record_output_size_jx", strLIZLLL);
                }
            }
            return strLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.byt6", "jigrecoutsi", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.ByteBenchStrategyRecordVideoSizeConfiguration
    public String jingxuanGetRecordPreviewSize() {
        String strLIZLLL;
        Object obj = this.mStickyStrategy.get("d_record_preview_size_jx");
        if (obj != null) {
            return (String) obj;
        }
        try {
            synchronized (this) {
                if (this.mStickyStrategy.contains("d_record_preview_size_jx")) {
                    strLIZLLL = (String) this.mStickyStrategy.get("d_record_preview_size_jx");
                } else {
                    strLIZLLL = C1787390wVK.LIZIZ.LIZLLL(this.mRepoName, "d_record_preview_size_jx");
                    if (strLIZLLL == null) {
                        strLIZLLL = "";
                    }
                    this.mStickyStrategy.put("d_record_preview_size_jx", strLIZLLL);
                }
            }
            return strLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.byt6", "jigrecpre4si", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.ByteBenchStrategyRecordVideoSizeConfiguration, X.InterfaceC1787470wVS
    public void setByteBenchStrategy(InterfaceC1778310wGg interfaceC1778310wGg) {
        this.mRepoName = interfaceC1778310wGg.LIZIZ();
        this.mStrategyImp = interfaceC1778310wGg;
    }
}
