package com.bytedance.ug.sdk.luckydog.api.settings;

import X.C1155670g4Q;
import X.C1155680g4R;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.bytedance.ug.sdk.luckydog.api.window.PopupModel;
import com.google.gson.Gson;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class LuckyDogLocalStorage {
    public static final LuckyDogLocalStorage LIZ = new LuckyDogLocalStorage();

    @JvmStatic
    public static final long LIZ() {
        LuckyDogLocalSettings localSettings = LuckyDogSettingsManager.getLocalSettings();
        if (localSettings == null) {
            long jLIZ = SharePrefHelper.getInstance("activity_local.sp").LIZ(0L, "key_time_interval");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getTimeInterval interval = ");
            sb.append(jLIZ);
            LuckyDogLogger.i("LuckyDogLocalStorage", StringBuilderCache.release(sb));
            return jLIZ;
        }
        return localSettings.getTimeInterval();
    }

    @JvmStatic
    public static final long LIZIZ() {
        LuckyDogLocalSettings localSettings = LuckyDogSettingsManager.getLocalSettings();
        if (localSettings == null) {
            long jLIZ = SharePrefHelper.getInstance("activity_local.sp").LIZ(0L, "key_boot_time");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getTimeManagerOldBoot bootTime = ");
            sb.append(jLIZ);
            LuckyDogLogger.i("LuckyDogLocalStorage", StringBuilderCache.release(sb));
            return jLIZ;
        }
        return localSettings.getTimeManagerOldBoot();
    }

    @JvmStatic
    public static final boolean hasShownLottie(long j) {
        LinkedHashSet<Long> shownLottieIdSet;
        LuckyDogLocalSettings localSettings = LuckyDogSettingsManager.getLocalSettings();
        if (localSettings != null && (shownLottieIdSet = localSettings.getShownLottieIdSet()) != null && !shownLottieIdSet.isEmpty()) {
            return shownLottieIdSet.contains(Long.valueOf(j));
        }
        return false;
    }

    @JvmStatic
    public static final boolean hasShownPopup(long j) {
        LinkedHashSet<Long> shownPopupIdSet;
        LuckyDogLocalSettings localSettings = LuckyDogSettingsManager.getLocalSettings();
        if (localSettings != null && (shownPopupIdSet = localSettings.getShownPopupIdSet()) != null && !shownPopupIdSet.isEmpty()) {
            return shownPopupIdSet.contains(Long.valueOf(j));
        }
        return false;
    }

    @JvmStatic
    public static final void setShownLottieId(long j) {
        LinkedHashSet<Long> linkedHashSet;
        LuckyDogLocalSettings localSettings = LuckyDogSettingsManager.getLocalSettings();
        if (localSettings == null || (linkedHashSet = localSettings.getShownLottieIdSet()) == null) {
            linkedHashSet = new LinkedHashSet<>();
        }
        if (linkedHashSet.size() >= 20) {
            Iterator<Long> it = linkedHashSet.iterator();
            while (it.hasNext()) {
                if (linkedHashSet.remove(Long.valueOf(it.next().longValue()))) {
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        linkedHashSet.add(Long.valueOf(j));
        LuckyDogLocalSettings localSettings2 = LuckyDogSettingsManager.getLocalSettings();
        if (localSettings2 != null) {
            localSettings2.setShownLottieIdSet(linkedHashSet);
        }
    }

    @JvmStatic
    public static final void addPopup2Set(String str) {
        LinkedHashSet<String> linkedHashSet;
        try {
            long jOptLong = new JSONObject(str).optLong("popup_id");
            if (hasShownPopup(jOptLong)) {
                Gson gson = C1155680g4R.LIZ;
                Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("status", Boolean.FALSE));
                C1155670g4Q c1155670g4Q = new C1155670g4Q();
                c1155670g4Q.LIZIZ("popupId", String.valueOf(jOptLong));
                c1155670g4Q.LIZIZ(MiPushCommandMessage.KEY_REASON, "has_show");
                C1155680g4R.LIZJ("DialogALog", "addPopup2Set fail pop hasShow", mapMapOf, c1155670g4Q);
                return;
            }
            LuckyDogLocalSettings localSettings = LuckyDogSettingsManager.getLocalSettings();
            if (localSettings == null || (linkedHashSet = localSettings.getPopupSet()) == null) {
                linkedHashSet = new LinkedHashSet<>();
            }
            if (!linkedHashSet.isEmpty()) {
                Iterator<String> it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    PopupModel model = (PopupModel) new Gson().fromJson(it.next(), PopupModel.class);
                    Intrinsics.checkExpressionValueIsNotNull(model, "model");
                    if (model.getPopupId() == jOptLong) {
                        Gson gson2 = C1155680g4R.LIZ;
                        Map mapMapOf2 = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("status", Boolean.FALSE));
                        C1155670g4Q c1155670g4Q2 = new C1155670g4Q();
                        c1155670g4Q2.LIZIZ("popupId", String.valueOf(jOptLong));
                        c1155670g4Q2.LIZIZ(MiPushCommandMessage.KEY_REASON, "has_exit");
                        C1155680g4R.LIZJ("DialogALog", "addPopup2Set fail pop has exit", mapMapOf2, c1155670g4Q2);
                        if (model.getIsForce() == 1) {
                            linkedHashSet.remove(str);
                            Boolean bool = Boolean.TRUE;
                            Map mapMapOf3 = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("status", bool));
                            C1155670g4Q c1155670g4Q3 = new C1155670g4Q();
                            c1155670g4Q3.LIZIZ("popupId", String.valueOf(jOptLong));
                            C1155680g4R.LIZJ("DialogALog", "addPopup2Set force removePopupFromSet success", mapMapOf3, c1155670g4Q3);
                            linkedHashSet.add(str);
                            LuckyDogLocalSettings localSettings2 = LuckyDogSettingsManager.getLocalSettings();
                            if (localSettings2 != null) {
                                localSettings2.setPopupSet(linkedHashSet);
                            }
                            Map mapMapOf4 = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("status", bool));
                            C1155670g4Q c1155670g4Q4 = new C1155670g4Q();
                            c1155670g4Q4.LIZIZ("popupId", String.valueOf(jOptLong));
                            C1155680g4R.LIZJ("DialogALog", "addPopup2Set force addPopup2Set success", mapMapOf4, c1155670g4Q4);
                            return;
                        }
                        return;
                    }
                }
            }
            linkedHashSet.add(str);
            Gson gson3 = C1155680g4R.LIZ;
            Map mapMapOf5 = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("status", Boolean.TRUE));
            C1155670g4Q c1155670g4Q5 = new C1155670g4Q();
            c1155670g4Q5.LIZIZ("popupId", String.valueOf(jOptLong));
            C1155680g4R.LIZJ("DialogALog", "addPopup2Set success", mapMapOf5, c1155670g4Q5);
            LuckyDogLocalSettings localSettings3 = LuckyDogSettingsManager.getLocalSettings();
            if (localSettings3 != null) {
                localSettings3.setPopupSet(linkedHashSet);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.set1.LuckyDogLocalStorage", "addPopup2Set", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addPopup2Set meet throwable, ");
            sb.append(th);
            LuckyDogLogger.i("LuckyDogLocalStorage", StringBuilderCache.release(sb));
        }
    }
}
