package com.bytedance.aweme.smart_client_api.experiment;

import X.C01L5;
import X.C01L6;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SmartClientExperiment {
    public static Boolean isOpenSC;
    public static Boolean isOpenSCSettingsJSONOpt;
    public static Boolean isPluginForceInstall;
    public static Boolean mIsOpenRecommendFeedLoadMoreAI;
    public static Boolean mParamsAlreadyDropGidsSwitch;
    public static Integer mParamsDropGidsLimitCount;
    public static Boolean mParamsWillDropGidsSwitch;
    public static Integer mRecommendAlreadyConsumeInfoCount;
    public static Integer mRecommendPointDelayTime;
    public static Boolean mSmartClientDeleteIndexSetting;
    public static Boolean mSmartClientLogSetting;
    public static Integer mSmartClientRecommendCount;
    public static final SmartClientExperiment INSTANCE = new SmartClientExperiment();
    public static final String logTag = "SmartClientExperiment";

    @JvmStatic
    public static final boolean enableReportInitializationInfo() {
        ABManager aBManager = ABManager.getInstance();
        C01L5 c01l5 = C01L6.LIZ;
        C01L5 c01l52 = (C01L5) aBManager.getValueSafely(true, "smart_client_initialization_config", 31744, C01L5.class, c01l5);
        if (c01l52 != null) {
            return c01l52.LIZIZ();
        }
        return c01l5.LIZIZ();
    }

    @JvmStatic
    public static final int getDelayTime() {
        ABManager aBManager = ABManager.getInstance();
        C01L5 c01l5 = C01L6.LIZ;
        C01L5 c01l52 = (C01L5) aBManager.getValueSafely(true, "smart_client_initialization_config", 31744, C01L5.class, c01l5);
        if (c01l52 != null) {
            return c01l52.LIZ();
        }
        return c01l5.LIZ();
    }

    @JvmStatic
    public static final int getTaskPriority() {
        ABManager aBManager = ABManager.getInstance();
        C01L5 c01l5 = C01L6.LIZ;
        C01L5 c01l52 = (C01L5) aBManager.getValueSafely(true, "smart_client_initialization_config", 31744, C01L5.class, c01l5);
        if (c01l52 != null) {
            return c01l52.LIZJ();
        }
        return c01l5.LIZJ();
    }

    @JvmStatic
    public static final int getRecommendAlreadyConsumeInfoCount() {
        if (mRecommendAlreadyConsumeInfoCount == null) {
            try {
                mRecommendAlreadyConsumeInfoCount = Integer.valueOf(ABManager.getInstance().getIntValue(true, "smart_client_recommend_already_consume_count", 31744, 20));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.aw.sma1.ex.sma2", "grec2alrcon15icou", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                mRecommendAlreadyConsumeInfoCount = null;
                return 6;
            }
        }
        Integer num = mRecommendAlreadyConsumeInfoCount;
        Intrinsics.checkNotNull(num, "null cannot be cast to non-null type kotlin.Int");
        return num.intValue();
    }

    @JvmStatic
    public static final int getRecommendRefreshCount() {
        if (mSmartClientRecommendCount == null) {
            try {
                mSmartClientRecommendCount = Integer.valueOf(ABManager.getInstance().getIntValue(true, "smart_client_recommend_response_count", 31744, 12));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.aw.sma1.ex.sma2", "grec2refcou", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                mSmartClientRecommendCount = null;
                return 6;
            }
        }
        Integer num = mSmartClientRecommendCount;
        Intrinsics.checkNotNull(num, "null cannot be cast to non-null type kotlin.Int");
        return num.intValue();
    }

    @JvmStatic
    public static final boolean isOpenDeleteIndexSetting() {
        if (mSmartClientDeleteIndexSetting == null) {
            try {
                mSmartClientDeleteIndexSetting = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("smart_client_recommend_delete_index", false));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.aw.sma1.ex.sma2", "isopdelindset", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                mSmartClientDeleteIndexSetting = null;
                return false;
            }
        }
        Boolean bool = mSmartClientDeleteIndexSetting;
        Intrinsics.checkNotNull(bool, "null cannot be cast to non-null type kotlin.Boolean");
        return bool.booleanValue();
    }

    @JvmStatic
    public static final boolean isOpenLogSetting() {
        if (mSmartClientLogSetting == null) {
            try {
                boolean z = true;
                if (ABManager.getInstance().getIntValue(true, "smart_client_log", 31744, 0) != 1) {
                    z = false;
                }
                mSmartClientLogSetting = Boolean.valueOf(z);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.aw.sma1.ex.sma2", "isoplset", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                mSmartClientLogSetting = null;
                return false;
            }
        }
        Boolean bool = mSmartClientLogSetting;
        Intrinsics.checkNotNull(bool, "null cannot be cast to non-null type kotlin.Boolean");
        return bool.booleanValue();
    }

    @JvmStatic
    public static final boolean isOpenRecommendFeedLoadMoreAI() {
        if (mIsOpenRecommendFeedLoadMoreAI == null) {
            try {
                boolean z = true;
                if (ABManager.getInstance().getIntValue(true, "is_open_recommend_feed_ai", 31744, 0) != 1) {
                    z = false;
                }
                mIsOpenRecommendFeedLoadMoreAI = Boolean.valueOf(z);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.aw.sma1.ex.sma2", "isoprec2felomorai", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                mIsOpenRecommendFeedLoadMoreAI = null;
                return false;
            }
        }
        Boolean bool = mIsOpenRecommendFeedLoadMoreAI;
        Intrinsics.checkNotNull(bool, "null cannot be cast to non-null type kotlin.Boolean");
        return bool.booleanValue();
    }

    @JvmStatic
    public static final boolean isPluginForceInstall() {
        if (isPluginForceInstall == null) {
            try {
                boolean z = true;
                if (ABManager.getInstance().getIntValue(true, "is_open_smart_client_force_install", 31744, 1) != 1) {
                    z = false;
                }
                isPluginForceInstall = Boolean.valueOf(z);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.aw.sma1.ex.sma2", "isplufor2ins2", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                isPluginForceInstall = null;
                return false;
            }
        }
        Boolean bool = isPluginForceInstall;
        Intrinsics.checkNotNull(bool, "null cannot be cast to non-null type kotlin.Boolean");
        return bool.booleanValue();
    }

    public final boolean getParamsAlreadyDropGidsSwitch() {
        if (mParamsAlreadyDropGidsSwitch == null) {
            try {
                boolean z = true;
                if (ABManager.getInstance().getIntValue(true, "smart_client_params_already_drop_gids_switch", 31744, 1) != 1) {
                    z = false;
                }
                mParamsAlreadyDropGidsSwitch = Boolean.valueOf(z);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.aw.sma1.ex.sma2", "gpalrdrogid1sw", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                mParamsAlreadyDropGidsSwitch = null;
                return false;
            }
        }
        Boolean bool = mParamsAlreadyDropGidsSwitch;
        Intrinsics.checkNotNull(bool, "null cannot be cast to non-null type kotlin.Boolean");
        return bool.booleanValue();
    }

    public final int getParamsDropGidsLimitCount() {
        if (mParamsDropGidsLimitCount == null) {
            try {
                mParamsDropGidsLimitCount = Integer.valueOf(ABManager.getInstance().getIntValue(true, "smart_client_params_drop_gids_count", 31744, 100));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.aw.sma1.ex.sma2", "gpdrogid1limcou", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                mParamsDropGidsLimitCount = null;
                return 100;
            }
        }
        Integer num = mParamsDropGidsLimitCount;
        Intrinsics.checkNotNull(num, "null cannot be cast to non-null type kotlin.Int");
        return num.intValue();
    }

    public final boolean getParamsWillDropGidsSwitch() {
        if (mParamsWillDropGidsSwitch == null) {
            try {
                boolean z = true;
                if (ABManager.getInstance().getIntValue(true, "smart_client_params_will_drop_gids_switch", 31744, 1) != 1) {
                    z = false;
                }
                mParamsWillDropGidsSwitch = Boolean.valueOf(z);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.aw.sma1.ex.sma2", "gpwildrogid1sw", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                mParamsWillDropGidsSwitch = null;
                return false;
            }
        }
        Boolean bool = mParamsWillDropGidsSwitch;
        Intrinsics.checkNotNull(bool, "null cannot be cast to non-null type kotlin.Boolean");
        return bool.booleanValue();
    }

    public final int getRecommendDecisionPointDelayTime() {
        if (mRecommendPointDelayTime == null) {
            try {
                mRecommendPointDelayTime = Integer.valueOf(ABManager.getInstance().getIntValue(true, "smart_client_decision_point_delay_time", 31744, 300));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.aw.sma1.ex.sma2", "grec2dec11poi1del1ti", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                mRecommendPointDelayTime = null;
                return 300;
            }
        }
        Integer num = mRecommendPointDelayTime;
        Intrinsics.checkNotNull(num, "null cannot be cast to non-null type kotlin.Int");
        return num.intValue();
    }

    public final boolean isOpenSmartClientSettingsJSONOpt() {
        if (isOpenSCSettingsJSONOpt == null) {
            try {
                boolean z = true;
                if (ABManager.getInstance().getIntValue(true, "smart_client_settings_json_opt", 31744, 0) != 1) {
                    z = false;
                }
                isOpenSCSettingsJSONOpt = Boolean.valueOf(z);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.aw.sma1.ex.sma2", "isopsmacliset1jsonopt", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                isOpenSCSettingsJSONOpt = null;
                return false;
            }
        }
        Boolean bool = isOpenSCSettingsJSONOpt;
        Intrinsics.checkNotNull(bool, "null cannot be cast to non-null type kotlin.Boolean");
        return bool.booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean isOpenSmartClient() {
        /*
            java.lang.Boolean r0 = com.bytedance.aweme.smart_client_api.experiment.SmartClientExperiment.isOpenSC
            if (r0 != 0) goto L3a
            r5 = 0
            com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService r0 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.teenModeService()     // Catch: java.lang.Exception -> L27
            boolean r0 = r0.isTeenModeON()     // Catch: java.lang.Exception -> L27
            if (r0 != 0) goto L25
            com.bytedance.ies.abmock.ABManager r3 = com.bytedance.ies.abmock.ABManager.getInstance()     // Catch: java.lang.Exception -> L27
            java.lang.String r2 = "is_open_smart_client"
            r0 = 31744(0x7c00, float:4.4483E-41)
            r1 = 1
            int r0 = r3.getIntValue(r1, r2, r0, r5)     // Catch: java.lang.Exception -> L27
            if (r0 != r1) goto L25
        L1e:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)     // Catch: java.lang.Exception -> L27
            com.bytedance.aweme.smart_client_api.experiment.SmartClientExperiment.isOpenSC = r0     // Catch: java.lang.Exception -> L27
            goto L3a
        L25:
            r1 = 0
            goto L1e
        L27:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.aw.sma1.ex.sma2"
            java.lang.String r0 = "isopsmacli"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            r0 = 0
            com.bytedance.aweme.smart_client_api.experiment.SmartClientExperiment.isOpenSC = r0
            return r5
        L3a:
            java.lang.Boolean r1 = com.bytedance.aweme.smart_client_api.experiment.SmartClientExperiment.isOpenSC
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            boolean r0 = r1.booleanValue()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.aweme.smart_client_api.experiment.SmartClientExperiment.isOpenSmartClient():boolean");
    }
}
