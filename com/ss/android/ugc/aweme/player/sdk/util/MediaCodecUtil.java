package com.ss.android.ugc.aweme.player.sdk.util;

import X.C20058413Tn;
import X.C20059413Tx;
import X.C20062713Ve;
import X.C20062813Vf;
import X.C20063013Vh;
import X.InterfaceC20062913Vg;
import android.hardware.display.DisplayManager;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import android.os.Build;
import android.text.TextUtils;
import android.view.Display;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.aweme.player.sdk.util.MediaCodecUtil;
import java.util.Locale;

/* loaded from: classes36.dex */
public class MediaCodecUtil {
    public static Boolean LIZ;
    public static C20058413Tn LIZIZ;
    public static C20058413Tn LIZJ;
    public static String LIZLLL;
    public static String LJ = null;

    public static String LIZIZ() {
        String str = LJ;
        if (str != null) {
            return str;
        }
        Display display = ((DisplayManager) C20059413Tx.LIZ.getSystemService("display")).getDisplay(0);
        if (display != null && Build.VERSION.SDK_INT >= 24) {
            int[] supportedHdrTypes = display.getHdrCapabilities().getSupportedHdrTypes();
            for (int i : supportedHdrTypes) {
                if (i == 1) {
                    MediaFormat mediaFormat = new MediaFormat();
                    mediaFormat.setString("mime", "video/dolby-vision");
                    String strFindDecoderForFormat = new MediaCodecList(0).findDecoderForFormat(mediaFormat);
                    LJ = strFindDecoderForFormat;
                    return strFindDecoderForFormat;
                }
            }
        }
        return null;
    }

    public static boolean isSoftwareOnly(String str) {
        String lowerCase = str.toLowerCase(Locale.US);
        if (!lowerCase.startsWith("omx.google.") && !lowerCase.startsWith("omx.ffmpeg.")) {
            if ((!lowerCase.startsWith("omx.sec.") || !lowerCase.contains(".sw.")) && !"omx.qcom.video.decoder.hevcswvdec".equals(lowerCase) && !lowerCase.startsWith("c2.android.") && !lowerCase.startsWith("c2.google.")) {
                if (!lowerCase.startsWith("omx.") && !lowerCase.startsWith("c2.")) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    public static C20058413Tn LIZ(String str) {
        C20058413Tn c20058413Tn = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.toLowerCase().equals("video/avc") || str.toLowerCase().equals("video/hevc")) {
            try {
                MediaCodecInfo mediaCodecInfoLIZ = C20063013Vh.LIZ(new C20062813Vf(), new InterfaceC20062913Vg() { // from class: X.13Vi
                    @Override // X.InterfaceC20062913Vg
                    public final boolean LIZ(MediaCodecInfo mediaCodecInfo) {
                        if (!MediaCodecUtil.isSoftwareOnly(mediaCodecInfo.getName())) {
                            return true;
                        }
                        return false;
                    }
                }, new C20062713Ve(str));
                if (mediaCodecInfoLIZ != null) {
                    C20058413Tn c20058413Tn2 = new C20058413Tn();
                    try {
                        MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoLIZ.getCapabilitiesForType(str);
                        c20058413Tn2.LIZJ = ((Integer) capabilitiesForType.getVideoCapabilities().getSupportedHeights().getUpper()).intValue();
                        c20058413Tn2.LIZIZ = ((Integer) capabilitiesForType.getVideoCapabilities().getSupportedWidths().getUpper()).intValue();
                        c20058413Tn2.LIZ = mediaCodecInfoLIZ.getName().toLowerCase(Locale.US);
                        return c20058413Tn2;
                    } catch (Exception e) {
                        e = e;
                        c20058413Tn = c20058413Tn2;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.sd.uti.med26", "col1hwcod1cap6", "java/lang/Exception", ProfileManager.VERSION);
                        PlayerLog.LJ("PlayerLog", "heightUpperLimitForByteVc1", e);
                        return c20058413Tn;
                    }
                }
            } catch (Exception e2) {
                e = e2;
            }
        }
        return null;
    }
}
