package com.ss.android.cert.manager.constants;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes43.dex */
public class UrlConstant {
    public static String DEBUG_H5URL = null;
    public static String HOST = "i.snssdk.com";
    public static String SCHEME = "https://";
    public static String env;
    public static EnvType envType = EnvType.PRODUCT;
    public static String GECKO_HOST = "gecko.zijieapi.com";

    public enum EnvType {
        PRODUCT,
        PPE,
        BOE
    }

    public static String getAuthDecisionPath() {
        return "/ucenter_auth/get_auth_decision";
    }

    public static String getAuthInitPath() {
        return "/ucenter_auth/auth_sdk_init";
    }

    public static String getFaceCompareAuthenticationPath() {
        return "/user_info/authentication/v1/face_compare";
    }

    public static String getFaceComparePath() {
        return "/ucenter_auth/face_compare";
    }

    public static String getFaceCompareResultPath() {
        return "/ucenter_auth/auth_face_compare";
    }

    public static String getFaceCompareVerificationPath() {
        return "/user_info/verification/v1/face_compare";
    }

    public static String getFaceInitPath() {
        return "/ucenter_auth/face_init";
    }

    public static String getGreyStrategyPath() {
        return "/ucenter_auth/get_grayscale_strategy";
    }

    public static String getLiveDetectPath(boolean z, boolean z2) {
        return z ? "/ucenter_auth/live_detect" : z2 ? "/user_info/common/v1/video_live_detect" : "/user_info/common/v1/live_detect";
    }

    public static String getManualCheckPath(boolean z) {
        return z ? "/ucenter_auth/manual_check" : "/user_info/verification/v1/manual_check";
    }

    public static String getOcrPath() {
        return "/user_info/common/v1/ocr";
    }

    public static String getOcrPathManual() {
        return "/ucenter_auth/ocr";
    }

    public static String getOcrPathV2(boolean z) {
        return z ? "/ucenter_auth/ocr" : "/user_info/common/v2/ocr";
    }

    public static String getPreManualCheck() {
        return "/user_info/common/v1/pre_manual_check";
    }

    public static String getQueryPath() {
        return "/ucenter_auth/query";
    }

    public static String getReferenceImage() {
        return "/user_info/verification/v1/reference_image";
    }

    public static String getSaveCertVideoPath() {
        return "/ucenter_auth/save_cert_video";
    }

    public static String getSdkInitPath(boolean z) {
        return z ? "/ucenter_auth/sdk_init" : "/user_info/common/v1/sdk_init";
    }

    public static String getUploadErrorFaceLog(boolean z) {
        return z ? "/ucenter_auth/live_detect/upload" : "/user_info/common/v1/live_detect/upload";
    }

    public static String getUploadShootVideoPath() {
        return "/ucenter_auth/upload_shoot_video";
    }

    public static String getUploadVideoPath() {
        return "/user_info/common/v1/video_live_detect/validate";
    }

    public static String getUploadVideoToSensitivePath() {
        return "/user_info/resource/upload";
    }

    public static String getVideoShootConfigPath() {
        return "/ucenter_auth/get_video_shoot_config";
    }

    public static String getDebugH5url() {
        return DEBUG_H5URL;
    }

    public static String getEnv() {
        return env;
    }

    public static EnvType getEnvType() {
        return envType;
    }

    public static String getGeckoHost() {
        return GECKO_HOST;
    }

    public static String getHost() {
        return HOST;
    }

    public static String getSCHEME() {
        return SCHEME;
    }

    public static String getBaseUrl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(SCHEME);
        sb.append(HOST);
        return StringBuilderCache.release(sb);
    }

    /* renamed from: com.ss.android.cert.manager.constants.UrlConstant$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$android$cert$manager$constants$UrlConstant$EnvType;

        static {
            int[] iArr = new int[EnvType.values().length];
            $SwitchMap$com$ss$android$cert$manager$constants$UrlConstant$EnvType = iArr;
            try {
                iArr[EnvType.PPE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.cer.man.con51.UrlConstant$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$cert$manager$constants$UrlConstant$EnvType[EnvType.BOE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.cer.man.con51.UrlConstant$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$cert$manager$constants$UrlConstant$EnvType[EnvType.PRODUCT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.cer.man.con51.UrlConstant$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static void setDebugH5url(String str) {
        DEBUG_H5URL = str;
    }

    public static void setGeckoHost(String str) {
        GECKO_HOST = str;
    }

    public static void setHost(String str) {
        HOST = str;
    }

    public static void setScheme(String str) {
        SCHEME = str;
    }

    public static void setEnv(EnvType envType2, String str, String str2) {
        envType = envType2;
        HOST = str;
        int i = AnonymousClass1.$SwitchMap$com$ss$android$cert$manager$constants$UrlConstant$EnvType[envType2.ordinal()];
        if (i != 1 && i != 2) {
            if (i == 3) {
                env = null;
                return;
            }
            return;
        }
        env = str2;
    }
}
