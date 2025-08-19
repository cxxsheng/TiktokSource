package com.ss.android.ugc.aweme.property.bytebench;

import X.C1787390wVK;
import X.InterfaceC1778310wGg;
import X.InterfaceC194900iG;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;

/* loaded from: classes.dex */
public class VideoQualityStrategy$$Imp implements VideoQualityStrategy {
    public InterfaceC1778310wGg mStrategyImp;
    public Gson mGson = new Gson();
    public int mRepoName = 0;
    public InterfaceC194900iG mDefaultCreate = new InterfaceC194900iG() { // from class: X.00hU
    };

    @Override // com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy
    public void updateValue() {
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy
    public String avtools1080pMvPhotoVeSynthesisSettings() {
        try {
            String strLIZLLL = C1787390wVK.LIZIZ.LIZLLL(this.mRepoName, "avtools_1080p_mv_photo_ve_synthesis_settings");
            if (strLIZLLL == null) {
                return "";
            }
            return strLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.vid1", "avtmvphvesyn1set1", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy
    public boolean enable1080pPhotoMv() {
        try {
            return C1787390wVK.LIZIZ.LIZ(this.mRepoName, "enable_1080p_photo_mv", false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.vid1", "ena3phmv", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy
    public boolean enableDefaultOpenHdVideo() {
        try {
            return C1787390wVK.LIZIZ.LIZ(this.mRepoName, "enable_default_open_hd_video_switch", false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.vid1", "enadefophdvi", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy
    public boolean enableHdRecordResolution() {
        try {
            return C1787390wVK.LIZIZ.LIZ(this.mRepoName, "avtools_enable_hd_record_resolution", false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.vid1", "enahdrecres10", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy
    public boolean enableHighQualityVideo() {
        try {
            return C1787390wVK.LIZIZ.LIZ(this.mRepoName, "enable_high_quality_video", false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.vid1", "enahigquavi", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy
    public int getVideoSizeIndex() {
        try {
            return C1787390wVK.LIZIZ.LIZJ(this.mRepoName, "video_size_index", 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.vid1", "gvisiind", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy
    public int highQualityBitrateOfRecodeThreshold() {
        try {
            return C1787390wVK.LIZIZ.LIZJ(this.mRepoName, "high_quality_bitrate_of_recode_threshold", 10000000);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.vid1", "higquabit1ofrec6thr1", "java/lang/Exception", ProfileManager.VERSION);
            return 10000000;
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy
    public int highQualityCompileVideoSizeIndex() {
        try {
            return C1787390wVK.LIZIZ.LIZJ(this.mRepoName, "high_quality_compile_video_size_index", -1);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.vid1", "higquacom4visiind", "java/lang/Exception", ProfileManager.VERSION);
            return -1;
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy
    public String highQualityVeSynthesisSettings() {
        try {
            String strLIZLLL = C1787390wVK.LIZIZ.LIZLLL(this.mRepoName, "high_quality_ve_synthesis_settings");
            if (strLIZLLL == null) {
                return "";
            }
            return strLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.vid1", "higquavesyn1set1", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy
    public String importCompileExternalSettings() {
        try {
            String strLIZLLL = C1787390wVK.LIZIZ.LIZLLL(this.mRepoName, "import_compile_external_settings");
            if (strLIZLLL == null) {
                return "";
            }
            return strLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.vid1", "imp1com4ext2set1", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy
    public boolean importHigherBenchmarkEnable() {
        try {
            return C1787390wVK.LIZIZ.LIZ(this.mRepoName, "fast_import_1080p_higher_benchmark_enable", false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.vid1", "imp1hig2ben2ena", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy
    public boolean importLowerBenchmarkEnable() {
        try {
            return C1787390wVK.LIZIZ.LIZ(this.mRepoName, "fast_import_1080p_lower_benchmark_enable", false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.vid1", "imp1low1ben2ena", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy
    public String jingxuanAvtools1080pMvPhotoVeSynthesisSettings() {
        try {
            String strLIZLLL = C1787390wVK.LIZIZ.LIZLLL(this.mRepoName, "avtools_1080p_mv_photo_ve_synthesis_settings_jx");
            if (strLIZLLL == null) {
                return "";
            }
            return strLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.vid1", "jiavtmvphvesyn1set1", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy
    public boolean jingxuanEnable1080pPhotoMv() {
        try {
            return C1787390wVK.LIZIZ.LIZ(this.mRepoName, "enable_1080p_photo_mv_jx", false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.vid1", "jiena3phmv", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy
    public boolean jingxuanEnableDefaultOpenHdVideo() {
        try {
            return C1787390wVK.LIZIZ.LIZ(this.mRepoName, "enable_default_open_hd_video_switch_jx", false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.vid1", "jienadefophdvi", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy
    public boolean jingxuanEnableDefaultOpenHdVideoV2() {
        try {
            return C1787390wVK.LIZIZ.LIZ(this.mRepoName, "enable_default_open_hd_video_switch_jx_v2", true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.vid1", "jienadefophdviv2", "java/lang/Exception", ProfileManager.VERSION);
            return true;
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy
    public boolean jingxuanEnableHdRecordResolution() {
        try {
            return C1787390wVK.LIZIZ.LIZ(this.mRepoName, "avtools_enable_hd_record_resolution_jx", false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.vid1", "jienahdrecres10", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy
    public boolean jingxuanEnableHighQualityVideo() {
        try {
            return C1787390wVK.LIZIZ.LIZ(this.mRepoName, "enable_high_quality_video_jx", false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.vid1", "jienahigquavi", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy
    public int jingxuanGetVideoSizeIndex() {
        try {
            return C1787390wVK.LIZIZ.LIZJ(this.mRepoName, "video_size_index_jx", 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.vid1", "jigvisiind", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy
    public int jingxuanHighQualityBitrateOfRecodeThreshold() {
        try {
            return C1787390wVK.LIZIZ.LIZJ(this.mRepoName, "high_quality_bitrate_of_recode_threshold_jx", 10000000);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.vid1", "jihigquabit1ofrec6thr1", "java/lang/Exception", ProfileManager.VERSION);
            return 10000000;
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy
    public int jingxuanHighQualityCompileVideoSizeIndex() {
        try {
            return C1787390wVK.LIZIZ.LIZJ(this.mRepoName, "high_quality_compile_video_size_index_jx", -1);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.vid1", "jihigquacom4visiind", "java/lang/Exception", ProfileManager.VERSION);
            return -1;
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy
    public int jingxuanHighQualityCompileVideoSizeIndexV2() {
        try {
            return C1787390wVK.LIZIZ.LIZJ(this.mRepoName, "high_quality_compile_video_size_index_jx_v2", -1);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.vid1", "jihigquacom4visiindv2", "java/lang/Exception", ProfileManager.VERSION);
            return -1;
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy
    public String jingxuanHighQualityVeSynthesisSettings() {
        try {
            String strLIZLLL = C1787390wVK.LIZIZ.LIZLLL(this.mRepoName, "high_quality_ve_synthesis_settings_jx");
            if (strLIZLLL == null) {
                return "";
            }
            return strLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.vid1", "jihigquavesyn1set1", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy
    public String jingxuanImportCompileExternalSettings() {
        try {
            String strLIZLLL = C1787390wVK.LIZIZ.LIZLLL(this.mRepoName, "import_compile_external_settings_jx");
            if (strLIZLLL == null) {
                return "";
            }
            return strLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.vid1", "jiimp1com4ext2set1", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy
    public int jingxuanUploadVideoSizeIndex() {
        try {
            return C1787390wVK.LIZIZ.LIZJ(this.mRepoName, "upload_video_size_index_jx", 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.vid1", "jiupvisiind", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy
    public float jingxuanVideoBitrate() {
        try {
            return C1787390wVK.LIZIZ.LIZIZ(this.mRepoName, "video_bitrate_jx");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.vid1", "jivibit1", "java/lang/Exception", ProfileManager.VERSION);
            return 1.0f;
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy
    public int jingxuanVideoBitrateCategoryIndex() {
        try {
            return C1787390wVK.LIZIZ.LIZJ(this.mRepoName, "video_bitrate_category_index_jx", 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.vid1", "jivibit1catind", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy
    public String jingxuanVideoQualityCompileParam() {
        try {
            String strLIZLLL = C1787390wVK.LIZIZ.LIZLLL(this.mRepoName, "DYNAMIC_COMPILE_PARAM_AND_STRATEGY_ANDROID_JX");
            if (strLIZLLL == null) {
                return "";
            }
            return strLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.vid1", "jiviquacom4par", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy
    public String livePhotoImageVESynthesisSettings() {
        try {
            String strLIZLLL = C1787390wVK.LIZIZ.LIZLLL(this.mRepoName, "d_live_img_export_size_android");
            if (strLIZLLL == null) {
                return "";
            }
            return strLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.vid1", "livePhotoImageVESynthesisSettings", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy
    public int uploadVideoSizeIndex() {
        try {
            return C1787390wVK.LIZIZ.LIZJ(this.mRepoName, "upload_video_size_index", 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.vid1", "upvisiind", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy
    public float videoBitrate() {
        try {
            return C1787390wVK.LIZIZ.LIZIZ(this.mRepoName, "video_bitrate");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.vid1", "vibit1", "java/lang/Exception", ProfileManager.VERSION);
            return 1.0f;
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy
    public int videoBitrateCategoryIndex() {
        try {
            return C1787390wVK.LIZIZ.LIZJ(this.mRepoName, "video_bitrate_category_index", 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.vid1", "vibit1catind", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy
    public String videoQualityCompileParam() {
        try {
            String strLIZLLL = C1787390wVK.LIZIZ.LIZLLL(this.mRepoName, "DYNAMIC_COMPILE_PARAM_AND_STRATEGY_ANDROID");
            if (strLIZLLL == null) {
                return "";
            }
            return strLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.vid1", "viquacom4par", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy, X.InterfaceC1787470wVS
    public void setByteBenchStrategy(InterfaceC1778310wGg interfaceC1778310wGg) {
        this.mRepoName = interfaceC1778310wGg.LIZIZ();
        this.mStrategyImp = interfaceC1778310wGg;
    }
}
