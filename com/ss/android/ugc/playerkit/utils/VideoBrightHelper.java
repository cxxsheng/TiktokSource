package com.ss.android.ugc.playerkit.utils;

import X.AnonymousClass0252;
import X.C13M2;
import X.C13M7;
import X.C13MF;
import X.C20059413Tx;
import X.InterfaceC470030IOo;
import Y.ARunnableS171S0200000_40;
import Y.AUListenerS172S0300000_36;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Application;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.bright.BootBrightCondition;
import com.ss.android.ugc.playerkit.model.bright.BrightPercentCalculateConfig;
import com.ss.android.ugc.playerkit.model.bright.BrightnessCondition;
import com.ss.android.ugc.playerkit.model.bright.EnvBrightCondition;
import com.ss.android.ugc.playerkit.model.bright.VideoConditions;
import com.ss.android.ugc.playerkit.utils.VideoBrightHelper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class VideoBrightHelper {
    public float LIZ;
    public float LIZIZ;
    public Map<String, List<Integer>> LIZJ;
    public BrightnessCondition LIZLLL;
    public List<EnvBrightCondition> LJ;
    public Map<String, List<VideoConditions>> LJFF;
    public List<String> LJI;
    public final Map<String, C13M2> LJII = new ConcurrentHashMap();
    public final Map<String, Integer> LJIIIIZZ = new HashMap();
    public final Map<String, Float> LJIIIZ = new HashMap();
    public long LJIIJ = 0;
    public int LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public Map<String, List<Long>> LJIILJJIL;
    public Map<String, Boolean> LJIILL;
    public final AnonymousClass0252 LJIILLIIL;
    public ValueAnimator LJIIZILJ;
    public boolean LJIJ;
    public final List<String> LJIJI;
    public String LJIJJ;
    public String LJIJJLI;
    public WeakReference<Activity> LJIL;
    public float LJJ;
    public float LJJI;
    public ARunnableS171S0200000_40 LJJIFFI;
    public boolean LJJII;
    public float LJJIII;
    public boolean LJJIIJ;
    public final InterfaceC470030IOo LJJIIJZLJL;

    public static VideoBrightHelper getInstance() {
        return C13M7.LIZ;
    }

    public static void LJIIIIZZ() {
        PlayerSettingCenter.INSTANCE.getPLAYER_ENABLE_BRIGHT_LOG();
    }

    public final int LJI() {
        WeakReference<Activity> weakReference = this.LJIL;
        if (weakReference != null && weakReference.get() != null) {
            float f = this.LJIL.get().getWindow().getAttributes().screenBrightness;
            if (f != -1.0f) {
                return (int) (f * this.LIZ);
            }
            return -1;
        }
        return -2;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0272  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public VideoBrightHelper() {
        /*
            Method dump skipped, instructions count: 857
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.playerkit.utils.VideoBrightHelper.<init>():void");
    }

    public final boolean LJII(String str) {
        if (TextUtils.isEmpty(str) || !((ConcurrentHashMap) this.LJII).containsKey(str)) {
            return false;
        }
        return true;
    }

    public final void LJFF(Activity activity) {
        Window window = activity.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (attributes.screenBrightness != -1.0f) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cancelAdjustBright activity hashcode = ");
            sb.append(activity.hashCode());
            StringBuilderCache.release(sb);
            LJIIIIZZ();
            LJIIL(window, attributes, -1.0f);
            this.LJJI = -1.0f;
        }
    }

    public static String LJIIIZ(List list) {
        String name;
        float fLIZJ = C13MF.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("envBright = ");
        sb.append(fLIZJ);
        StringBuilderCache.release(sb);
        LJIIIIZZ();
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    name = "";
                    break;
                }
                EnvBrightCondition envBrightCondition = (EnvBrightCondition) it.next();
                if (envBrightCondition != null && fLIZJ >= envBrightCondition.getStart() && fLIZJ < envBrightCondition.getEnd()) {
                    name = envBrightCondition.getName();
                    break;
                }
            }
            if (TextUtils.isEmpty(name)) {
                LJIIIIZZ();
                return "";
            }
            return name;
        }
        LJIIIIZZ();
        return "";
    }

    public final void LIZJ(Activity activity) {
        float fMax;
        float f;
        if (activity == null) {
            return;
        }
        int iLIZIZ = C13MF.LIZIZ();
        float f2 = iLIZIZ;
        float f3 = f2 / this.LIZ;
        float fLIZJ = C13MF.LIZJ();
        BrightPercentCalculateConfig bright_percent_calculate_config = PlayerSettingCenter.getBRIGHT_PERCENT_CALCULATE_CONFIG();
        String algorithmType = bright_percent_calculate_config.getAlgorithmType();
        int functionType = bright_percent_calculate_config.getFunctionType();
        Map<String, Float> functionParams = bright_percent_calculate_config.getFunctionParams();
        if (algorithmType != null && functionParams != null) {
            float relativeChangeMin = bright_percent_calculate_config.getRelativeChangeMin();
            float relativeChangeMax = bright_percent_calculate_config.getRelativeChangeMax();
            float absoluteMin = bright_percent_calculate_config.getAbsoluteMin();
            float absoluteMax = bright_percent_calculate_config.getAbsoluteMax();
            if (algorithmType.equals("additive")) {
                float fLJ = LJ(functionType, f3, fLIZJ, functionParams);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("calculateBrightPercent functionType = ");
                sb.append(functionType);
                sb.append(" adjustment = ");
                sb.append(fLJ);
                StringBuilderCache.release(sb);
                LJIIIIZZ();
                f = fLJ + f3;
            } else {
                if (algorithmType.equals("multiplicative")) {
                    float fLJ2 = LJ(functionType, f3, fLIZJ, functionParams);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("calculateBrightPercent functionType = ");
                    sb2.append(functionType);
                    sb2.append(" adjustment = ");
                    sb2.append(fLJ2);
                    StringBuilderCache.release(sb2);
                    LJIIIIZZ();
                    f = (fLJ2 + 1.0f) * f3;
                }
                fMax = -1.0f;
            }
            float fAbs = 0.0f;
            if (f3 > 0.0f) {
                fAbs = Math.abs(f - f3) / f3;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("calculateBrightPercent relativeChange = ");
            sb3.append(fAbs);
            StringBuilderCache.release(sb3);
            LJIIIIZZ();
            if (fAbs > Math.max(Math.abs(relativeChangeMin), Math.abs(relativeChangeMax))) {
                if (f > f3) {
                    f = f3 * (relativeChangeMax + 1.0f);
                } else {
                    f = f3 * (relativeChangeMin + 1.0f);
                }
            }
            fMax = Math.max(absoluteMin, Math.min(absoluteMax, f));
        } else {
            fMax = -1.0f;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("adjustBrightAtAdLandingPage newBrightPercent=");
        sb4.append(fMax);
        sb4.append(" currentScreenBright=");
        sb4.append(iLIZIZ);
        sb4.append(" envBright=");
        sb4.append(fLIZJ);
        sb4.append(" brightPercent=");
        sb4.append(f3);
        StringBuilderCache.release(sb4);
        LJIIIIZZ();
        if (f3 < 1.0f && PlayerSettingCenter.getBRIGHT_PERCENT_CALCULATE_CONFIG().getEnable() && fMax > 0.0f && fMax < 1.0f) {
            LJIILIIL((fMax * this.LIZ) / f2, activity);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL(android.app.Activity r11) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 461
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.playerkit.utils.VideoBrightHelper.LIZLLL(android.app.Activity):boolean");
    }

    public final void LJIILJJIL(int i, String str) {
        C13M2 c13m2;
        if (!LJII(str) || i <= 0 || (c13m2 = (C13M2) ((ConcurrentHashMap) this.LJII).get(str)) == null) {
            return;
        }
        c13m2.LJIILLIIL = i;
    }

    public final void LJIILL(int i, String str) {
        C13M2 c13m2;
        if (!LJII(str) || i <= 0 || (c13m2 = (C13M2) ((ConcurrentHashMap) this.LJII).get(str)) == null) {
            return;
        }
        c13m2.LJIIZILJ = i;
    }

    public final void LJIIJJI(Window window, Activity activity) {
        if (PlayerSettingCenter.isRecoverByBrightPercent()) {
            if (this.LJJ != -1.0f && window != null) {
                LJIILIIL(this.LJJIII, activity);
                return;
            }
            return;
        }
        if (window == null || this.LJJ == -1.0f) {
            return;
        }
        LJIIL(window, window.getAttributes(), this.LJJ);
    }

    public static float LJIIJ(Integer num, List list) {
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("obtainValueDiffResult getSysBright = ");
            sb.append(num);
            StringBuilderCache.release(sb);
            LJIIIIZZ();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                BootBrightCondition bootBrightCondition = (BootBrightCondition) it.next();
                if (bootBrightCondition != null && bootBrightCondition.getStart() <= num.intValue() && bootBrightCondition.getEnd() > num.intValue()) {
                    return bootBrightCondition.getValueDiff();
                }
            }
            return 0.0f;
        }
        LJIIIIZZ();
        return 0.0f;
    }

    public final void LIZ(String str, JSONObject jSONObject) throws JSONException {
        C13M2 c13m2;
        if (TextUtils.isEmpty(str) || !((ConcurrentHashMap) this.LJII).containsKey(str) || (c13m2 = (C13M2) ((ConcurrentHashMap) this.LJII).remove(str)) == null) {
            return;
        }
        try {
            jSONObject.put("max_screen_brightness", this.LIZ);
            jSONObject.put("video_meta", c13m2.LJFF);
            jSONObject.put("video_isHdr", c13m2.LJI);
            jSONObject.put("screen_brightness_start", c13m2.LIZLLL);
            jSONObject.put("envr_brightness_start", c13m2.LIZ);
            jSONObject.put("system_brightness_start", c13m2.LIZIZ);
            jSONObject.put("is_auto_brightness_start", c13m2.LIZJ);
            jSONObject.put("brightness_strategy_key", c13m2.LJ);
            jSONObject.put("algo_bright_result", c13m2.LJII);
            jSONObject.put("is_forbid_adjust", c13m2.LJIIIIZZ);
            jSONObject.put("is_forbid_adjust_forever", c13m2.LJIIIZ);
            jSONObject.put("user_adjusted_manually_type", c13m2.LJIIJ);
            jSONObject.put("user_adjusted_manually_count", c13m2.LJIIJJI);
            jSONObject.put("forbid_adjust_vv_count", c13m2.LJIIL);
            jSONObject.put("is_become_forbid", c13m2.LJIILIIL);
            jSONObject.put("forbid_adjust_forever_time_interval", c13m2.LJIILJJIL);
            jSONObject.put("is_become_forever_forbid", c13m2.LJIILL);
            jSONObject.put("video_bright_status", c13m2.LJIILLIIL);
            jSONObject.put("reason_for_brightness_strategy_key_empty", c13m2.LJIIZILJ);
            jSONObject.put("is_recover_system_adjust", c13m2.LJIJ);
            jSONObject.put("screen_brightness_end", LJI());
            jSONObject.put("envr_brightness_end", C13MF.LIZJ());
            jSONObject.put("system_brightness_end", C13MF.LIZIZ());
            jSONObject.put("is_auto_brightness_end", C13MF.LIZ());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.ut.vid44", "ai", "org/json/JSONException", ProfileManager.VERSION);
            PlayerLog.LIZ(e.getMessage());
        }
    }

    public final void LJIILIIL(float f, Activity activity) {
        if (f >= 0.0f && activity != null) {
            this.LJIL = new WeakReference<>(activity);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setBrightPercent percent = ");
            sb.append(f);
            sb.append("activity = ");
            sb.append(activity);
            StringBuilderCache.release(sb);
            LJIIIIZZ();
            int iLJI = LJI();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setBrightPercent getScreenBright = ");
            sb2.append(iLJI);
            StringBuilderCache.release(sb2);
            LJIIIIZZ();
            if (iLJI < 0 || this.LJJIII != 1.0d) {
                iLJI = C13MF.LIZIZ();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("setBrightPercent getSysBright = ");
                sb3.append(iLJI);
                StringBuilderCache.release(sb3);
                LJIIIIZZ();
            }
            PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
            int minSystemBrightValueForAdjust = playerSettingCenter.getMinSystemBrightValueForAdjust();
            if (iLJI <= playerSettingCenter.getMinSystemBrightValueForAdjust()) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(" screenBright no greater than ");
                sb4.append(minSystemBrightValueForAdjust);
                sb4.append(", do not adjust bright");
                StringBuilderCache.release(sb4);
                LJIIIIZZ();
                return;
            }
            int i = (int) (iLJI * f);
            int i2 = i - iLJI;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("setBrightPercent , screenBright = ");
            sb5.append(iLJI);
            sb5.append(", brightDiff = ");
            sb5.append(i2);
            sb5.append("adjust brightResult = ");
            sb5.append(i);
            StringBuilderCache.release(sb5);
            LJIIIIZZ();
            LIZIZ(activity, i2, "none", i);
            this.LJJIII = f;
        }
    }

    public void recoverSystemAdjust(Activity activity, boolean z) {
        boolean z2;
        String str;
        boolean z3;
        boolean z4;
        C13M2 c13m2;
        C13M2 c13m22;
        C13M2 c13m23;
        C13M2 c13m24;
        C13M2 c13m25;
        int i;
        if (activity == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recoverSystemAdjust, activity hashcode = ");
        sb.append(activity.hashCode());
        sb.append(",isFocus = ");
        sb.append(z);
        StringBuilderCache.release(sb);
        LJIIIIZZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("runnable: ");
        sb2.append(this.LJJIFFI);
        StringBuilderCache.release(sb2);
        LJIIIIZZ();
        if (!z) {
            if (this.LJJIFFI == null) {
                ARunnableS171S0200000_40 aRunnableS171S0200000_40 = new ARunnableS171S0200000_40(this, activity, 6);
                this.LJJIFFI = aRunnableS171S0200000_40;
                this.LJIILLIIL.postDelayed(aRunnableS171S0200000_40, 500L);
                return;
            }
            return;
        }
        ARunnableS171S0200000_40 aRunnableS171S0200000_402 = this.LJJIFFI;
        if (aRunnableS171S0200000_402 == null) {
            return;
        }
        QmiHandler.removeCallbacks2(this.LJIILLIIL, aRunnableS171S0200000_402);
        if (this.LJJII) {
            String string = activity.toString();
            LJIIIIZZ();
            if (((HashMap) this.LJIIIIZZ).containsKey(string)) {
                int iLIZIZ = C13MF.LIZIZ();
                int iIntValue = ((Integer) ((HashMap) this.LJIIIIZZ).get(string)).intValue();
                if (C13MF.LIZ() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                String strLJIIIZ = LJIIIZ(this.LJ);
                PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
                if (playerSettingCenter.isUseSystemAutoStatusForbidAdjust()) {
                    if (z2) {
                        str = "auto1";
                    } else {
                        str = "auto0";
                    }
                } else {
                    str = strLJIIIZ;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("recoverSystemAdjust, forbidAdjust forbidKey = ");
                sb3.append(str);
                StringBuilderCache.release(sb3);
                LJIIIIZZ();
                Map<String, Boolean> map = this.LJIILL;
                if (map != null && ((ConcurrentHashMap) map).get(str) != null && ((Boolean) ((ConcurrentHashMap) this.LJIILL).get(str)).booleanValue()) {
                    LJIIIIZZ();
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("windows focus change , before focused system bright = ");
                    sb4.append(iIntValue);
                    sb4.append(" , AutoAdjustState = ");
                    sb4.append(this.LJIJ);
                    sb4.append(" , envBrightLevel(onFrame) = ");
                    sb4.append(this.LJIJJ);
                    sb4.append(" , lightLux = ");
                    sb4.append(((HashMap) this.LJIIIZ).get(string));
                    sb4.append(" , now system bright = ");
                    sb4.append(iLIZIZ);
                    sb4.append(" , AutoAdjustState = ");
                    sb4.append(z2);
                    sb4.append(" , lightLux = ");
                    sb4.append(C13MF.LIZJ());
                    sb4.append(" , envBrightLevel = ");
                    sb4.append(strLJIIIZ);
                    sb4.append(" , forbidKey = ");
                    sb4.append(str);
                    StringBuilderCache.release(sb4);
                    LJIIIIZZ();
                    if (this.LJIJ && !z2) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (iLIZIZ != iIntValue && (TextUtils.isEmpty(strLJIIIZ) || (!TextUtils.isEmpty(strLJIIIZ) && strLJIIIZ.equals(this.LJIJJ)))) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (!z4 && !z3) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("do not determined as manual adjustment!!! beforeRecoverWindowValue = ");
                        sb5.append(this.LJJI);
                        StringBuilderCache.release(sb5);
                        LJIIIIZZ();
                        this.LJJ = this.LJJI;
                        this.LJJI = -1.0f;
                        Window window = activity.getWindow();
                        if (PlayerSettingCenter.getBOOT_BRIGHT_FOCUS_LOSE_FORBID()) {
                            WindowManager.LayoutParams attributes = window.getAttributes();
                            if (attributes.screenBrightness != -1.0f) {
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("adjustBrightAtBoot, timing = focus lose recover system adjust activity hashcode = ");
                                sb6.append(activity.hashCode());
                                StringBuilderCache.release(sb6);
                                LJIIIIZZ();
                                LJIIL(window, attributes, -1.0f);
                            }
                            this.LJJ = -1.0f;
                            LJIIIIZZ();
                        } else if (PlayerSettingCenter.getBOOT_BRIGHT_ADJUST_TIMING_FOCUS()) {
                            boolean zLIZLLL = LIZLLL(activity);
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("adjustBrightAtBoot, timing = focus, success = ");
                            sb7.append(zLIZLLL);
                            StringBuilderCache.release(sb7);
                            LJIIIIZZ();
                            if (!zLIZLLL) {
                                LJIIJJI(window, activity);
                            }
                        } else if (PlayerSettingCenter.getBOOT_BRIGHT_ADJUST_TIMING_WARM() && this.LJJIIJ) {
                            boolean zLIZLLL2 = LIZLLL(activity);
                            this.LJJIIJ = false;
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append("adjustBrightAtBoot, timing = warm-start, success = ");
                            sb8.append(zLIZLLL2);
                            StringBuilderCache.release(sb8);
                            LJIIIIZZ();
                            if (!zLIZLLL2) {
                                LJIIJJI(window, activity);
                            }
                        } else {
                            LJIIJJI(window, activity);
                        }
                    } else {
                        StringBuilder sb9 = StringBuilderCache.get();
                        sb9.append("determined as manual adjustment!!! , isAutoAdjustClose = ");
                        sb9.append(z3);
                        sb9.append(", adjustManually = ");
                        sb9.append(z4);
                        sb9.append(", envBrightLevel = ");
                        sb9.append(strLJIIIZ);
                        sb9.append(", forbidKey = ");
                        sb9.append(str);
                        StringBuilderCache.release(sb9);
                        LJIIIIZZ();
                        this.LJJI = -1.0f;
                        if (this.LJIILJJIL == null) {
                            LJIIIIZZ();
                        } else {
                            int i2 = this.LJIIJJI;
                            if ("auto1".equals(str)) {
                                i2 = this.LJIILIIL;
                            } else if ("auto0".equals(str)) {
                                i2 = this.LJIIL;
                            }
                            if (((HashMap) this.LJIILJJIL).containsKey(str)) {
                                List list = (List) ((HashMap) this.LJIILJJIL).get(str);
                                list.add(Long.valueOf(this.LJIIJ));
                                String str2 = this.LJIJJLI;
                                int size = list.size();
                                if (LJII(str2) && (c13m25 = (C13M2) ((ConcurrentHashMap) this.LJII).get(str2)) != null) {
                                    if (z4) {
                                        i = 2;
                                    } else if (z3) {
                                        i = 1;
                                    } else {
                                        i = -1;
                                    }
                                    c13m25.LJIIJ = i;
                                    c13m25.LJIIJJI = size;
                                }
                                StringBuilder sb10 = StringBuilderCache.get();
                                sb10.append("manual adjustment, add video view count = ");
                                sb10.append(this.LJIIJ);
                                sb10.append(" ,env = ");
                                sb10.append(strLJIIIZ);
                                sb10.append(" ,forbidKey = ");
                                sb10.append(str);
                                sb10.append(" ,adjust manually counter = ");
                                sb10.append(list.size());
                                sb10.append(" ,maxAdjustManuallyCount = ");
                                sb10.append(i2);
                                StringBuilderCache.release(sb10);
                                LJIIIIZZ();
                                if (list.size() >= i2) {
                                    Long l = (Long) list.get(i2 - 1);
                                    Long l2 = (Long) list.get(0);
                                    int allow_adjust_manually_vv_count = playerSettingCenter.getALLOW_ADJUST_MANUALLY_VV_COUNT();
                                    StringBuilder sb11 = StringBuilderCache.get();
                                    sb11.append("current env bright adjust,env = ");
                                    sb11.append(strLJIIIZ);
                                    sb11.append(", forbidKey = ");
                                    sb11.append(str);
                                    sb11.append(", firstVVCount = ");
                                    sb11.append(l2);
                                    sb11.append(", lastVVCount = ");
                                    sb11.append(l);
                                    sb11.append(", vv diff count = ");
                                    sb11.append(l.longValue() - l2.longValue());
                                    sb11.append(", vvCountThreshold = ");
                                    sb11.append(allow_adjust_manually_vv_count);
                                    StringBuilderCache.release(sb11);
                                    LJIIIIZZ();
                                    long jLongValue = l.longValue() - l2.longValue();
                                    String str3 = this.LJIJJLI;
                                    if (LJII(str3) && (c13m24 = (C13M2) ((ConcurrentHashMap) this.LJII).get(str3)) != null) {
                                        c13m24.LJIIL = (int) jLongValue;
                                    }
                                    if (jLongValue <= allow_adjust_manually_vv_count) {
                                        StringBuilder sb12 = StringBuilderCache.get();
                                        sb12.append("trigger forbid bright adjust, forbidKey = ");
                                        sb12.append(str);
                                        StringBuilderCache.release(sb12);
                                        LJIIIIZZ();
                                        ((ConcurrentHashMap) this.LJIILL).put(str, Boolean.TRUE);
                                        String str4 = this.LJIJJLI;
                                        if (LJII(str4) && (c13m23 = (C13M2) ((ConcurrentHashMap) this.LJII).get(str4)) != null) {
                                            c13m23.LJIILIIL = 1;
                                        }
                                        Application application = C20059413Tx.LIZ;
                                        if (application != null) {
                                            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(application, "video_bright_adjust", 0);
                                            StringBuilder sb13 = StringBuilderCache.get();
                                            sb13.append("bright_adjust_manually_time_");
                                            sb13.append(str);
                                            String strRelease = StringBuilderCache.release(sb13);
                                            long j = sharedPreferences.getLong(strRelease, -1L);
                                            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                                            if (j != -1) {
                                                int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - j) / 1000);
                                                int twice_adjust_time_interval_threshold = playerSettingCenter.getTWICE_ADJUST_TIME_INTERVAL_THRESHOLD();
                                                StringBuilder sb14 = StringBuilderCache.get();
                                                sb14.append("trigger forbid bright adjust forever unless strategy update ,envBrightLevel = ");
                                                sb14.append(strLJIIIZ);
                                                sb14.append(", forbidKey = ");
                                                sb14.append(str);
                                                sb14.append(", twice forbid time interval = ");
                                                sb14.append(iCurrentTimeMillis);
                                                sb14.append(" sec, timeIntervalThreshold = ");
                                                sb14.append(twice_adjust_time_interval_threshold);
                                                sb14.append(" hours");
                                                StringBuilderCache.release(sb14);
                                                LJIIIIZZ();
                                                String str5 = this.LJIJJLI;
                                                if (LJII(str5) && (c13m22 = (C13M2) ((ConcurrentHashMap) this.LJII).get(str5)) != null) {
                                                    c13m22.LJIILJJIL = iCurrentTimeMillis;
                                                }
                                                if (iCurrentTimeMillis <= twice_adjust_time_interval_threshold * 3600) {
                                                    String str6 = this.LJIJJLI;
                                                    if (LJII(str6) && (c13m2 = (C13M2) ((ConcurrentHashMap) this.LJII).get(str6)) != null) {
                                                        c13m2.LJIILL = 1;
                                                    }
                                                    StringBuilder sb15 = StringBuilderCache.get();
                                                    sb15.append("trigger forbid bright adjust forever unless strategy update ,forbidKey = ");
                                                    sb15.append(str);
                                                    StringBuilderCache.release(sb15);
                                                    LJIIIIZZ();
                                                    StringBuilder sb16 = StringBuilderCache.get();
                                                    sb16.append("bright_adjust_manually_forbid_");
                                                    sb16.append(str);
                                                    editorEdit.putBoolean(StringBuilderCache.release(sb16), true);
                                                }
                                            }
                                            editorEdit.putLong(strRelease, System.currentTimeMillis());
                                            editorEdit.apply();
                                        }
                                    } else {
                                        list.remove(0);
                                    }
                                }
                            }
                        }
                    }
                }
                ((HashMap) this.LJIIIIZZ).remove(string);
            } else {
                LJIIIIZZ();
            }
            this.LJJII = false;
        }
        this.LJJIFFI = null;
    }

    public final void LJIIL(Window window, WindowManager.LayoutParams layoutParams, float f) {
        C13M2 c13m2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set window brightness, bright = ");
        sb.append(f);
        StringBuilderCache.release(sb);
        LJIIIIZZ();
        if (window != null && layoutParams != null) {
            if (f == -1.0f) {
                String str = this.LJIJJLI;
                if (LJII(str) && (c13m2 = (C13M2) ((ConcurrentHashMap) this.LJII).get(str)) != null) {
                    c13m2.LJIJ = 1;
                }
            }
            this.LJJ = f;
            layoutParams.screenBrightness = f;
            window.setAttributes(layoutParams);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0031, code lost:
    
        if (r9 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        if (r5 != null) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        r2 = com.bytedance.memoryx.StringBuilderCache.get();
        r2.append("calculateAdjustment, a = ");
        r2.append(r4);
        r2.append(", b = ");
        r2.append(r0);
        r2.append(", c = ");
        r2.append(r5);
        r1 = com.bytedance.memoryx.StringBuilderCache.release(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005a, code lost:
    
        if (r10 != 3) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005c, code lost:
    
        r2 = com.bytedance.memoryx.StringBuilderCache.get();
        r2.append(r1);
        r2.append(", d = ");
        r2.append(r9);
        com.bytedance.memoryx.StringBuilderCache.release(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x006e, code lost:
    
        LJIIIIZZ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0073, code lost:
    
        if (r10 == 1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0078, code lost:
    
        if (r10 == 2) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007a, code lost:
    
        r2 = java.lang.Math.min(java.lang.Math.max(r11, 1.0E-10f), 1.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00b4, code lost:
    
        return (r4.floatValue() * ((float) java.lang.Math.pow(java.lang.Math.max(r12, 1.0E-10f), r0.floatValue()))) * java.lang.Math.min(java.lang.Math.max((-r5.floatValue()) * ((float) java.lang.Math.pow(r2, r9.floatValue())), -700.0f), 700.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00d6, code lost:
    
        return (r4.floatValue() * ((float) java.lang.Math.pow(r12, r0.floatValue()))) * ((float) java.lang.Math.pow(java.lang.Math.max(r11, 1.0E-10f), -r5.floatValue()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00f4, code lost:
    
        return (r4.floatValue() * ((float) java.lang.Math.pow(r12, r0.floatValue()))) * ((float) java.lang.Math.pow(1.0f - r11, r5.floatValue()));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static float LJ(int r10, float r11, float r12, java.util.Map r13) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.playerkit.utils.VideoBrightHelper.LJ(int, float, float, java.util.Map):float");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v5 */
    public final void LIZIZ(final Activity activity, int i, String str, int i2) {
        String str2;
        ?? BooleanValue;
        C13M2 c13m2;
        int i3 = i2;
        if (activity != null && i3 >= 0) {
            float f = i3;
            float f2 = this.LIZ;
            if (f > f2) {
                i3 = (int) f2;
            }
            PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
            if (playerSettingCenter.getNOT_ADJUST_BRIGHT()) {
                LJIIIIZZ();
                LJIILJJIL(7, this.LJIJJLI);
                return;
            }
            if (playerSettingCenter.getNOT_ADJUST_WHEN_SYS_AUTO_ADJUST() && C13MF.LIZ() == 1) {
                LJIIIIZZ();
                return;
            }
            if (this.LIZIZ > 1.0f && playerSettingCenter.isNotAdjustBrightAbove255()) {
                LJIIIIZZ();
                LJIILJJIL(8, this.LJIJJLI);
                return;
            }
            if (TextUtils.isEmpty(str)) {
                LJIIIIZZ();
                return;
            }
            if (playerSettingCenter.isUseSystemAutoStatusForbidAdjust()) {
                if (C13MF.LIZ() == 1) {
                    str2 = "auto1";
                } else {
                    str2 = "auto0";
                }
            } else {
                str2 = str;
            }
            Map<String, Boolean> map = this.LJIILL;
            int i4 = 0;
            if (map != null && ((ConcurrentHashMap) map).get(str2) != null) {
                BooleanValue = ((Boolean) ((ConcurrentHashMap) this.LJIILL).get(str2)).booleanValue();
            } else {
                BooleanValue = 0;
            }
            List<String> list = this.LJIJI;
            if (list != null && ((ArrayList) list).contains(str2)) {
                i4 = 1;
            }
            String str3 = this.LJIJJLI;
            if (LJII(str3) && (c13m2 = (C13M2) ((ConcurrentHashMap) this.LJII).get(str3)) != null) {
                c13m2.LJII = i3;
                c13m2.LJIIIIZZ = BooleanValue;
                c13m2.LJIIIZ = i4;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("adjustBright, envLevel = ");
            sb.append(str);
            sb.append(", forbidKey = ");
            sb.append(str2);
            sb.append(", isForbidAdjust = ");
            sb.append((boolean) BooleanValue);
            StringBuilderCache.release(sb);
            LJIIIIZZ();
            if (playerSettingCenter.getNOT_ADJUST_AFTER_MANUALLY() && BooleanValue != 0) {
                LJIILJJIL(9, this.LJIJJLI);
                LJIIIIZZ();
                return;
            }
            final Window window = activity.getWindow();
            final WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes.screenBrightness == -1.0f && i == 0 && !PlayerSettingCenter.getBOOT_BRIGHT_ADJUST_USE_ZERO_VALUE()) {
                LJIIIIZZ();
                LJIILJJIL(10, this.LJIJJLI);
                return;
            }
            int iLIZIZ = C13MF.LIZIZ();
            float f3 = attributes.screenBrightness;
            if (f3 != -1.0f) {
                iLIZIZ = (int) (f3 * this.LIZ);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("adjustBright,currentScreenBright = ");
            sb2.append(iLIZIZ);
            sb2.append(" brightResult = ");
            sb2.append(i3);
            StringBuilderCache.release(sb2);
            LJIIIIZZ();
            final int iAbs = (int) (Math.abs(iLIZIZ - i3) / this.LIZIZ);
            if (iAbs == 0 && !PlayerSettingCenter.getBOOT_BRIGHT_ADJUST_USE_ZERO_VALUE()) {
                LJIIIIZZ();
                LJIILJJIL(11, this.LJIJJLI);
                return;
            }
            float f4 = this.LIZ;
            final float fLJIIJ = i3 / f4;
            final float fLJIIJ2 = iLIZIZ / f4;
            int boot_bright_mapping_mode = PlayerSettingCenter.getBOOT_BRIGHT_MAPPING_MODE();
            if (boot_bright_mapping_mode == 1) {
                if (i3 > 0 && iLIZIZ > 0) {
                    fLJIIJ = (float) (Math.log1p(i3) / Math.log1p(this.LIZ));
                    fLJIIJ2 = (float) (Math.log1p(iLIZIZ) / Math.log1p(this.LIZ));
                }
            } else if (boot_bright_mapping_mode == 2) {
                double boot_bright_mapping_mode_gamma = PlayerSettingCenter.getBOOT_BRIGHT_MAPPING_MODE_GAMMA();
                fLJIIJ = (float) Math.pow(fLJIIJ, boot_bright_mapping_mode_gamma);
                fLJIIJ2 = (float) Math.pow(fLJIIJ2, boot_bright_mapping_mode_gamma);
            } else if (boot_bright_mapping_mode == 3) {
                List<BootBrightCondition> strategy = PlayerSettingCenter.getBOOT_BRIGHT_MAPPING_MODE_BUCKET().getStrategy();
                fLJIIJ = LJIIJ(Integer.valueOf(i3), strategy);
                fLJIIJ2 = LJIIJ(Integer.valueOf(iLIZIZ), strategy);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("adjustBright, mappingMode = ");
            sb3.append(boot_bright_mapping_mode);
            sb3.append(", start = ");
            sb3.append(fLJIIJ2);
            sb3.append(", end = ");
            sb3.append(fLJIIJ);
            StringBuilderCache.release(sb3);
            LJIIIIZZ();
            this.LJIILLIIL.post(new Runnable() { // from class: X.13M5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (activity == null) {
                        this.g.getClass();
                        VideoBrightHelper.LJIIIIZZ();
                        return;
                    }
                    if (Math.abs(fLJIIJ - fLJIIJ2) > 0.001d || PlayerSettingCenter.getBOOT_BRIGHT_ADJUST_USE_ZERO_VALUE()) {
                        VideoBrightHelper videoBrightHelper = this.g;
                        Window window2 = window;
                        WindowManager.LayoutParams layoutParams = attributes;
                        float f5 = fLJIIJ2;
                        float f6 = fLJIIJ;
                        int i5 = iAbs;
                        videoBrightHelper.getClass();
                        PlayerSettingCenter playerSettingCenter2 = PlayerSettingCenter.INSTANCE;
                        if (playerSettingCenter2.getENABLE_ADJUST_BRIGHT_ANIM()) {
                            if (videoBrightHelper.LJIIZILJ != null) {
                                VideoBrightHelper.LJIIIIZZ();
                                videoBrightHelper.LJIIZILJ.removeAllUpdateListeners();
                                videoBrightHelper.LJIIZILJ.cancel();
                                videoBrightHelper.LJIIZILJ = null;
                            }
                            int adjust_bright_anim_duration = playerSettingCenter2.getADJUST_BRIGHT_ANIM_DURATION() * i5;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("change window brightness with anim, do anim , diff = ");
                            sb4.append(i5);
                            sb4.append("duration = ");
                            sb4.append(adjust_bright_anim_duration);
                            StringBuilderCache.release(sb4);
                            VideoBrightHelper.LJIIIIZZ();
                            ValueAnimator duration = ValueAnimator.ofFloat(f5, f6).setDuration(adjust_bright_anim_duration);
                            duration.addUpdateListener(new AUListenerS172S0300000_36(window2, layoutParams, videoBrightHelper, 1));
                            videoBrightHelper.LJIILJJIL(12, videoBrightHelper.LJIJJLI);
                            videoBrightHelper.LJIIZILJ = duration;
                            duration.start();
                            return;
                        }
                        VideoBrightHelper.LJIIIIZZ();
                        videoBrightHelper.LJIIL(window2, layoutParams, f6);
                    }
                }
            });
            return;
        }
        LJIIIIZZ();
    }
}
