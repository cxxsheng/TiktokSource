package com.ss.avframework.livestreamv2;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.avframework.utils.AVLog;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class LiveStreamBpsFpsUpdater {
    public final WeakReference<LiveStreamBuilder> builderWeak;
    public final HashMap<String, int[]> bitrateRangeMap = new HashMap<>();
    public final HashMap<String, Float> bitrateRatioMap = new HashMap<>();
    public final HashMap<String, Integer> fpsMap = new HashMap<>();
    public final HashMap<String, Integer> fpsForEncodeMap = new HashMap<>();

    public synchronized int getFpsForEncode() {
        int i;
        String str = "";
        JSONObject jSONObject = new JSONObject();
        i = 0;
        int iIntValue = UserPublishActiveness.INVALID_VALUE;
        boolean z = false;
        for (String str2 : this.fpsForEncodeMap.keySet()) {
            if (!str2.equals("lastFpsForEncode")) {
                Integer num = this.fpsForEncodeMap.get(str2);
                if (num != null && num.intValue() < iIntValue) {
                    iIntValue = num.intValue();
                    z = true;
                    str = str2;
                }
                try {
                    jSONObject.put(str2, num);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.av.liv2.LiveStreamBpsFpsUpdater", "getFpsForEncode", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        if (z) {
            i = iIntValue;
        }
        try {
            jSONObject.put("selected", str);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.av.liv2.LiveStreamBpsFpsUpdater", "getFpsForEncode", "java/lang/Exception", ProfileManager.VERSION);
        }
        Integer num2 = this.fpsForEncodeMap.get("lastFpsForEncode");
        if (num2 == null || num2.intValue() != i) {
            AVLog.iow("getFpsForEncode", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            this.fpsForEncodeMap.put("lastFpsForEncode", Integer.valueOf(i));
        }
        return i;
    }

    public synchronized int getFpsForUpdate() {
        JSONObject jSONObjectOptJSONObject;
        String str = "";
        JSONObject jSONObject = new JSONObject();
        int iOptInt = UserPublishActiveness.INVALID_VALUE;
        boolean z = false;
        for (String str2 : this.fpsMap.keySet()) {
            Integer num = this.fpsMap.get(str2);
            if (num != null && num.intValue() < iOptInt) {
                iOptInt = num.intValue();
                str = str2;
                z = true;
            }
            try {
                jSONObject.put(str2, num);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.LiveStreamBpsFpsUpdater", "getFpsForUpdate", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        LiveStreamBuilder liveStreamBuilder = this.builderWeak.get();
        if (!z && liveStreamBuilder != null && liveStreamBuilder.getSdkParams() != null && (jSONObjectOptJSONObject = liveStreamBuilder.getSdkParams().optJSONObject("PushBase")) != null && jSONObjectOptJSONObject.has("fps")) {
            iOptInt = jSONObjectOptJSONObject.optInt("fps");
            if (iOptInt > 0) {
                str = "sdkParams";
                z = true;
            }
            try {
                jSONObject.put("sdkParams", iOptInt);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.av.liv2.LiveStreamBpsFpsUpdater", "getFpsForUpdate", "java/lang/Exception", ProfileManager.VERSION);
            }
            jSONObject.put("selected", str);
            if (!z) {
            }
            return -1;
        }
        try {
            jSONObject.put("selected", str);
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.av.liv2.LiveStreamBpsFpsUpdater", "getFpsForUpdate", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (!z && liveStreamBuilder.getPushBase().fps != iOptInt) {
            AVLog.iow("getFpsForUpdate", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            return iOptInt;
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x00f5 A[EXC_TOP_SPLITTER, PHI: r7 r9 r10 r11 r12
      0x00f5: PHI (r7v2 java.lang.String) = 
      (r7v1 java.lang.String)
      (r7v1 java.lang.String)
      (r7v1 java.lang.String)
      (r7v1 java.lang.String)
      (r7v1 java.lang.String)
      (r7v1 java.lang.String)
      (r7v9 java.lang.String)
      (r7v9 java.lang.String)
     binds: [B:30:0x0085, B:31:0x0087, B:36:0x009b, B:38:0x00a3, B:40:0x00ab, B:42:0x00b3, B:51:0x00ea, B:49:0x00d2] A[DONT_GENERATE, DONT_INLINE]
      0x00f5: PHI (r9v2 int) = (r9v1 int), (r9v1 int), (r9v1 int), (r9v1 int), (r9v1 int), (r9v1 int), (r9v3 int), (r9v3 int) binds: [B:30:0x0085, B:31:0x0087, B:36:0x009b, B:38:0x00a3, B:40:0x00ab, B:42:0x00b3, B:51:0x00ea, B:49:0x00d2] A[DONT_GENERATE, DONT_INLINE]
      0x00f5: PHI (r10v2 int) = (r10v1 int), (r10v1 int), (r10v1 int), (r10v1 int), (r10v1 int), (r10v1 int), (r10v3 int), (r10v3 int) binds: [B:30:0x0085, B:31:0x0087, B:36:0x009b, B:38:0x00a3, B:40:0x00ab, B:42:0x00b3, B:51:0x00ea, B:49:0x00d2] A[DONT_GENERATE, DONT_INLINE]
      0x00f5: PHI (r11v2 boolean) = 
      (r11v1 boolean)
      (r11v1 boolean)
      (r11v1 boolean)
      (r11v1 boolean)
      (r11v1 boolean)
      (r11v1 boolean)
      (r11v6 boolean)
      (r11v6 boolean)
     binds: [B:30:0x0085, B:31:0x0087, B:36:0x009b, B:38:0x00a3, B:40:0x00ab, B:42:0x00b3, B:51:0x00ea, B:49:0x00d2] A[DONT_GENERATE, DONT_INLINE]
      0x00f5: PHI (r12v2 int) = (r12v1 int), (r12v1 int), (r12v1 int), (r12v1 int), (r12v1 int), (r12v1 int), (r12v3 int), (r12v3 int) binds: [B:30:0x0085, B:31:0x0087, B:36:0x009b, B:38:0x00a3, B:40:0x00ab, B:42:0x00b3, B:51:0x00ea, B:49:0x00d2] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized int[] getBitrateRangeForUpdate() {
        /*
            Method dump skipped, instructions count: 481
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.LiveStreamBpsFpsUpdater.getBitrateRangeForUpdate():int[]");
    }

    public LiveStreamBpsFpsUpdater(LiveStreamBuilder liveStreamBuilder) {
        this.builderWeak = new WeakReference<>(liveStreamBuilder);
    }

    public synchronized void calculateBitrateRatio(float f, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Float f2 = this.bitrateRatioMap.get(str);
        if (f <= Float.MIN_NORMAL) {
            if (f2 != null) {
                this.bitrateRatioMap.remove(str);
            }
        } else if (f2 == null || Math.abs(f2.floatValue() - f) > 1.0E-7f) {
            this.bitrateRatioMap.put(str, Float.valueOf(f));
        }
    }

    public synchronized void calculateFpsForEncode(int i, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Integer num = this.fpsForEncodeMap.get(str);
        if (i <= 0) {
            if (num != null) {
                this.fpsForEncodeMap.remove(str);
            }
        } else if (num == null || num.intValue() != i) {
            this.fpsForEncodeMap.put(str, Integer.valueOf(i));
        }
    }

    public synchronized void calculateFrameRate(int i, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Integer num = this.fpsMap.get(str);
        if (i <= 0) {
            if (num != null) {
                this.fpsMap.remove(str);
            }
        } else if (num == null || num.intValue() != i) {
            this.fpsMap.put(str, Integer.valueOf(i));
        }
    }

    public synchronized void calculateBitrateRange(int i, int i2, int i3, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        int[] iArr = this.bitrateRangeMap.get(str);
        if (i > 0 && i2 > 0 && i3 > 0) {
            if (iArr == null || iArr.length < 3 || iArr[0] != i || iArr[1] != i2 || iArr[2] != i3) {
                this.bitrateRangeMap.put(str, new int[]{i, i2, i3});
            }
        } else if (iArr != null) {
            this.bitrateRangeMap.remove(str);
        }
    }
}
