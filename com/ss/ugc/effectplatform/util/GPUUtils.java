package com.ss.ugc.effectplatform.util;

import X.C2318031Fhe;
import android.util.SparseArray;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.ttm.player.MediaPlayer;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes35.dex */
public final class GPUUtils {
    public static final HashMap<String, float[]> LIZ;
    public static final SparseArray<float[]> LIZIZ;
    public static final Pattern LIZJ;
    public static final Lazy LIZLLL;

    static {
        HashMap<String, float[]> map = new HashMap<>();
        LIZ = map;
        SparseArray<float[]> sparseArray = new SparseArray<>();
        LIZIZ = sparseArray;
        LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\d+$");
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(818));
        map.put("mali-g72", new float[]{850.0f, 850.0f, 27.2f});
        map.put("mali-g71", new float[]{850.0f, 850.0f, 27.2f});
        map.put("mali-t880", new float[]{850.0f, 850.0f, 13.6f});
        map.put("mali-t860", new float[]{650.0f, 650.0f, 10.4f});
        map.put("mali-t760", new float[]{650.0f, 650.0f, 10.4f});
        map.put("mali-g51", new float[]{650.0f, 650.0f, 3.9f});
        map.put("mali-t830", new float[]{650.0f, 650.0f, 2.6f});
        map.put("mali-t820", new float[]{650.0f, 650.0f, 2.6f});
        map.put("mali-t720", new float[]{650.0f, 650.0f, 5.2f});
        map.put("mali-t470", new float[]{250.0f, 650.0f, 0.65f});
        map.put("mali-t450", new float[]{270.0f, 650.0f, 5.2f});
        map.put("mali-t400", new float[]{210.0f, 500.0f, 2.0f});
        map.put("mali-400 mp", new float[]{210.0f, 500.0f, 2.0f});
        map.put("mali-450 mp", new float[]{210.0f, 500.0f, 2.6f});
        sparseArray.put(CameraPositionSearchWaitTime.DEFAULT, new float[]{200.0f, 245.0f, 8.0f});
        sparseArray.put(203, new float[]{245.0f, 294.0f, 16.0f});
        sparseArray.put(205, new float[]{225.0f, 245.0f, 16.0f});
        sparseArray.put(220, new float[]{266.0f, 266.0f, 32.0f});
        sparseArray.put(225, new float[]{400.0f, 400.0f, 32.0f});
        sparseArray.put(302, new float[]{400.0f, 400.0f, 24.0f});
        sparseArray.put(304, new float[]{400.0f, 400.0f, 24.0f});
        sparseArray.put(305, new float[]{400.0f, 450.0f, 24.0f});
        sparseArray.put(306, new float[]{400.0f, 400.0f, 24.0f});
        sparseArray.put(308, new float[]{500.0f, 500.0f, 24.0f});
        sparseArray.put(320, new float[]{450.0f, 450.0f, 96.0f});
        sparseArray.put(330, new float[]{578.0f, 578.0f, 128.0f});
        sparseArray.put(405, new float[]{550.0f, 550.0f, 48.0f});
        sparseArray.put(418, new float[]{600.0f, 600.0f, 128.0f});
        sparseArray.put(420, new float[]{600.0f, 600.0f, 128.0f});
        sparseArray.put(430, new float[]{500.0f, 650.0f, 192.0f});
        sparseArray.put(505, new float[]{450.0f, 450.0f, 48.0f});
        sparseArray.put(506, new float[]{650.0f, 650.0f, 96.0f});
        sparseArray.put(508, new float[]{850.0f, 850.0f, 96.0f});
        sparseArray.put(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR, new float[]{600.0f, 600.0f, 128.0f});
        sparseArray.put(512, new float[]{600.0f, 850.0f, 128.0f});
        sparseArray.put(530, new float[]{650.0f, 650.0f, 256.0f});
        sparseArray.put(540, new float[]{710.0f, 710.0f, 256.0f});
    }

    public static int LIZ(String str) {
        try {
            Matcher matcher = LIZJ.matcher(str);
            if (matcher.find()) {
                String serial = matcher.group(0);
                Intrinsics.checkNotNullExpressionValue(serial, "serial");
                if (serial.length() > 0) {
                    return Integer.parseInt(serial);
                }
                return -1;
            }
            return -1;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.eff1.uti.gpu", "gadrser4", "java/lang/Exception", ProfileManager.VERSION);
            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
            String strStringPlus = Intrinsics.stringPlus("getAdrenoSerial:", e.getMessage());
            c2318031Fhe.getClass();
            C2318031Fhe.LIZIZ("GPUUtils", strStringPlus, null);
            return -1;
        }
    }

    public static double LIZIZ(String renderer) {
        float[] fArr;
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        if (renderer.length() > 0) {
            String lowerCase = renderer.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
            if (StringsKt__StringsJVMKt.startsWith$default(lowerCase, "mali", false, 2, null)) {
                fArr = LIZ.get(renderer);
            } else {
                String lowerCase2 = renderer.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase()");
                if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) "adreno", false, 2, (Object) null)) {
                    fArr = LIZIZ.get(LIZ(renderer));
                } else {
                    return -1.0d;
                }
            }
            if (fArr != null) {
                return fArr[2];
            }
            return -1.0d;
        }
        return -1.0d;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZJ(java.lang.String r15, java.lang.String r16) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.effectplatform.util.GPUUtils.LIZJ(java.lang.String, java.lang.String):int");
    }
}
