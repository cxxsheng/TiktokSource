package com.ss.android.ugc.aweme.simkit.api;

import X.C13NR;
import X.C13O7;
import X.C13O8;
import X.C13OA;
import X.C20041013Mv;
import X.InterfaceC20040613Mr;
import X.InterfaceC20041313My;
import X.InterfaceC20042113Ng;
import com.ss.android.ugc.aweme.simkit.model.bitrateselect.RateSettingsResponse;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook;
import java.util.List;

/* loaded from: classes36.dex */
public interface ICommonConfig {
    boolean enableSurfaceView(String str);

    C13O7 getAutoBitrateSetStrategy();

    int getBitrateBusinessType();

    double getBitrateSwitchThreshold();

    C13O8 getCommonParamsProcessor();

    int getDefaultCDNTimeoutTime();

    RateSettingsResponse getDefaultRateSettingsResponse();

    InterfaceC20041313My getForceSuperResolutionListener();

    int getLastNetworkSpeed();

    int getPreloaderType();

    RateSettingsResponse getRateSettingsResponse();

    C13NR getSharpenStrategy();

    double getSpeedInBitPerSec();

    float getSrTimeParam();

    InterfaceC20040613Mr getSuperResolutionStrategy();

    C20041013Mv getSuperResolutionStrategyConfigV2();

    InterfaceC20042113Ng getVideoUrlHookHook();

    List<VideoUrlHook> getVideoUrlHooks();

    List<VideoUrlHook> getVideoUrlHooks(SimVideoUrlModel simVideoUrlModel, C13OA c13oa);

    Boolean isFirstColdBoot();

    boolean isUseLastNetworkSpeed();

    boolean onPreGetProperBitrate(SimVideoUrlModel simVideoUrlModel);

    void setInitialSpeed(double d);

    /* renamed from: com.ss.android.ugc.aweme.simkit.api.ICommonConfig$-CC, reason: invalid class name */
    /* loaded from: classes50.dex */
    public final /* synthetic */ class CC {
        public static boolean $default$enableSurfaceView(ICommonConfig iCommonConfig, String str) {
            return false;
        }

        public static C13O7 $default$getAutoBitrateSetStrategy(ICommonConfig iCommonConfig) {
            return null;
        }

        public static int $default$getBitrateBusinessType(ICommonConfig iCommonConfig) {
            return 0;
        }

        public static double $default$getBitrateSwitchThreshold(ICommonConfig iCommonConfig) {
            return 0.75d;
        }

        public static C13O8 $default$getCommonParamsProcessor(ICommonConfig iCommonConfig) {
            return null;
        }

        public static int $default$getDefaultCDNTimeoutTime(ICommonConfig iCommonConfig) {
            return 2400000;
        }

        public static RateSettingsResponse $default$getDefaultRateSettingsResponse(ICommonConfig iCommonConfig) {
            return null;
        }

        public static int $default$getLastNetworkSpeed(ICommonConfig iCommonConfig) {
            return 0;
        }

        public static int $default$getPreloaderType(ICommonConfig iCommonConfig) {
            return 1;
        }

        public static RateSettingsResponse $default$getRateSettingsResponse(ICommonConfig iCommonConfig) {
            return null;
        }

        public static double $default$getSpeedInBitPerSec(ICommonConfig iCommonConfig) {
            return 0.0d;
        }

        public static float $default$getSrTimeParam(ICommonConfig iCommonConfig) {
            return 1.0f;
        }

        public static C20041013Mv $default$getSuperResolutionStrategyConfigV2(ICommonConfig iCommonConfig) {
            return null;
        }

        public static List $default$getVideoUrlHooks(ICommonConfig iCommonConfig) {
            return null;
        }

        public static boolean $default$isUseLastNetworkSpeed(ICommonConfig iCommonConfig) {
            return true;
        }

        public static boolean $default$onPreGetProperBitrate(ICommonConfig iCommonConfig, SimVideoUrlModel simVideoUrlModel) {
            return false;
        }

        public static void $default$setInitialSpeed(ICommonConfig iCommonConfig, double d) {
        }

        public static InterfaceC20041313My $default$getForceSuperResolutionListener(final ICommonConfig iCommonConfig) {
            return new InterfaceC20041313My() { // from class: X.1Iyr
                @Override // X.InterfaceC20041313My
                public final /* synthetic */ boolean LIZ(String str) {
                    return false;
                }

                @Override // X.InterfaceC20041313My
                public final /* synthetic */ boolean LIZIZ(SimVideoUrlModel simVideoUrlModel) {
                    return false;
                }
            };
        }

        public static C13NR $default$getSharpenStrategy(final ICommonConfig iCommonConfig) {
            return new C13NR() { // from class: X.1Iyp
                @Override // X.C13NR
                public final /* synthetic */ int LIZ(String str, boolean z, long j, int i, String str2, float f, int i2, int i3, int i4) {
                    return 0;
                }
            };
        }

        public static InterfaceC20040613Mr $default$getSuperResolutionStrategy(final ICommonConfig iCommonConfig) {
            return new InterfaceC20040613Mr() { // from class: X.13Mu
                @Override // X.InterfaceC20040613Mr
                public final /* synthetic */ C13O1 LIZ(SimVideoUrlModel simVideoUrlModel, List list, C13OM c13om, int i, boolean z, InterfaceC20040213Mn interfaceC20040213Mn) {
                    return null;
                }

                @Override // X.InterfaceC20040613Mr
                public final /* synthetic */ void LIZIZ(SimVideoUrlModel simVideoUrlModel, C13O1 c13o1, boolean z) {
                }

                @Override // X.InterfaceC20040613Mr
                public final /* synthetic */ boolean LIZLLL() {
                    return false;
                }

                @Override // X.InterfaceC20040613Mr
                public final /* synthetic */ void releaseTextureRender() {
                }

                @Override // X.InterfaceC20040613Mr
                public final C20041113Mw LIZJ(String str, SimVideoUrlModel simVideoUrlModel, boolean z, long j, int i, String str2, float f, int i2, int i3, int i4, int i5) {
                    return new C20041113Mw();
                }
            };
        }

        public static InterfaceC20042113Ng $default$getVideoUrlHookHook(final ICommonConfig iCommonConfig) {
            return new InterfaceC20042113Ng() { // from class: X.1Iyq
                @Override // X.InterfaceC20042113Ng
                public final String LIZ(SimVideoUrlModel simVideoUrlModel) {
                    return null;
                }
            };
        }
    }
}
