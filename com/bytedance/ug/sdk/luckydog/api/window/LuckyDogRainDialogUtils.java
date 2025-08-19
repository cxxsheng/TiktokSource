package com.bytedance.ug.sdk.luckydog.api.window;

import X.AnonymousClass1510;
import X.AnonymousClass1517;
import X.C151K;
import X.C151N;
import X.C151S;
import X.C151U;
import X.C204938150z;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ug.sdk.luckydog.api.ILuckyDogSDKApi;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.DependManager;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogSDKApiManager;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.utils.PollingSettingsDataUtils;
import com.bytedance.ug.sdk.luckydog.api.window.LuckyDialogConstants;
import com.bytedance.ug.sdk.luckydog.api.window.LuckyDogRainDialogUtils;
import com.bytedance.ug.sdk.luckydog.service.model.PollSettingsModel;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class LuckyDogRainDialogUtils {
    public static final LuckyDogRainDialogUtils INSTANCE = new LuckyDogRainDialogUtils();
    public static final ConcurrentHashMap<Long, PollSettingsModel.StageConfig> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<Long, PopupModel> LIZIZ = new ConcurrentHashMap<>();
    public static final CopyOnWriteArrayList<PollSettingsModel.StageConfig> LIZJ = new CopyOnWriteArrayList<>();
    public static final TransmitHandler LIZLLL;
    public static final ConcurrentHashMap<Long, Runnable> LJ;
    public static final CopyOnWriteArrayList<Long> LJFF;
    public static final ConcurrentHashMap<Long, PopupModel> LJI;
    public static final AtomicBoolean LJII;
    public static final AtomicInteger LJIIIIZZ;
    public static long LJIIIZ;
    public static final C151K LJIIJ;

    public final void clearData() {
        LuckyDogLogger.i("LuckyDogRainDialogUtils", "clearDynamicData 清空弹窗物料和时间数据");
        LIZIZ();
        LIZIZ.clear();
        LIZ.clear();
        LIZJ.clear();
        LJFF.clear();
    }

    public static void LIZIZ() {
        for (Map.Entry<Long, PopupModel> entry : LIZIZ.entrySet()) {
            LuckyDogRainDialogUtils luckyDogRainDialogUtils = INSTANCE;
            long jLongValue = entry.getKey().longValue();
            luckyDogRainDialogUtils.getClass();
            LIZJ(jLongValue);
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.151K] */
    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LuckyDogRainDialogUtils_<clinit>_sHandler");
        LIZLLL = transmitHandler;
        LJ = new ConcurrentHashMap<>();
        LJFF = new CopyOnWriteArrayList<>();
        LJI = new ConcurrentHashMap<>();
        LJII = new AtomicBoolean(false);
        LJIIIIZZ = new AtomicInteger(0);
        LJIIJ = new EmptyLifecycleCallback() { // from class: X.151K
            @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
            public final void onEnterBackground(Activity activity) {
                super.onEnterBackground(activity);
                LuckyDogRainDialogUtils.INSTANCE.getClass();
                LuckyDogRainDialogUtils.LIZIZ();
                LuckyDogRainDialogUtils.LJFF.clear();
                LuckyDogRainDialogUtils.LJII.set(false);
            }
        };
        LifecycleSDK.registerAppLifecycleCallback(LJIIJ);
    }

    public static boolean LJ() {
        long jLongValue;
        Long l;
        C151U c151u = C151N.LIZ;
        C151S c151sLIZIZ = C151N.LIZIZ(ILuckyDogCommonSettingsService.Channel.POLL);
        if (c151sLIZIZ != null && (l = (Long) c151sLIZIZ.LJIIIIZZ(Long.TYPE, "act_common.dynamic_settings_version")) != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        LJIIIZ = jLongValue;
        int iLIZJ = C151N.LIZJ(ILuckyDogCommonSettingsService.Channel.DYNAMIC);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isNeedle dynamicVersion =  ");
        sb.append(LJIIIZ);
        sb.append(" , localDynamicVersion = ");
        sb.append(iLIZJ);
        LuckyDogLogger.i("LuckyDogRainDialogUtils", StringBuilderCache.release(sb));
        if (LJIIIZ > iLIZJ) {
            return true;
        }
        return false;
    }

    public final synchronized void LJII() {
        boolean z;
        List<PollSettingsModel.StageConfig> listLIZJ;
        PollingSettingsDataUtils.INSTANCE.getClass();
        PollSettingsModel pollSettingsModelLIZIZ = PollingSettingsDataUtils.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePollingMap pollingSettingsData = null is ");
        if (pollSettingsModelLIZIZ == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        LuckyDogLogger.i("LuckyDogRainDialogUtils", StringBuilderCache.release(sb));
        if (pollSettingsModelLIZIZ != null) {
            if (pollSettingsModelLIZIZ.LIZJ() != null) {
                LIZJ.clear();
            }
            if (pollSettingsModelLIZIZ != null && (listLIZJ = pollSettingsModelLIZIZ.LIZJ()) != null) {
                Iterator<T> it = listLIZJ.iterator();
                while (it.hasNext()) {
                    LIZJ.add((PollSettingsModel.StageConfig) it.next());
                }
            }
        }
    }

    public final synchronized void LJFF() {
        int iOptInt;
        AtomicBoolean atomicBoolean = LJII;
        if (!atomicBoolean.get()) {
            LuckyDogLogger.i("LuckyDogRainDialogUtils", "needlePop 不需要由探针触发监听");
            return;
        }
        atomicBoolean.set(false);
        LuckyDogLogger.i("LuckyDogRainDialogUtils", "needlePop update popup");
        LIZ.clear();
        Iterator<PollSettingsModel.StageConfig> it = LIZJ.iterator();
        while (it.hasNext()) {
            PollSettingsModel.StageConfig next = it.next();
            String strLIZ = next.LIZ();
            int i = next.getmCid();
            for (Map.Entry<Long, PopupModel> entry : LIZIZ.entrySet()) {
                if (Intrinsics.areEqual(strLIZ, entry.getValue().getStageName()) && i == entry.getValue().getCid()) {
                    entry.getValue().LJI(next.getmStartTimePp() * 1000);
                    entry.getValue().LJFF(next.getmEndTimePp() * 1000);
                    PopupModel value = entry.getValue();
                    JSONObject jSONObject = next.getmExt();
                    if (jSONObject != null) {
                        iOptInt = jSONObject.optInt("force_popup");
                    } else {
                        iOptInt = 0;
                    }
                    value.LIZLLL(iOptInt);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("needlePop popupId = ");
                    sb.append(entry.getValue().getPopupId());
                    sb.append(" isForce = ");
                    sb.append(entry.getValue().getIsForce());
                    LuckyDogLogger.i("LuckyDogRainDialogUtils", StringBuilderCache.release(sb));
                    LuckyDogRainDialogUtils luckyDogRainDialogUtils = INSTANCE;
                    long jLongValue = entry.getKey().longValue();
                    luckyDogRainDialogUtils.getClass();
                    if (!LIZ(jLongValue, next)) {
                        LIZ.put(entry.getKey(), next);
                    }
                }
            }
        }
    }

    public final synchronized void LJIIIIZZ() {
        boolean z;
        long jLongValue;
        Long l;
        List<PopupModel> listLIZ;
        C151U c151u = C151N.LIZ;
        C151S c151sLIZIZ = C151N.LIZIZ(ILuckyDogCommonSettingsService.Channel.DYNAMIC);
        AnonymousClass1510 anonymousClass1510 = null;
        if (c151sLIZIZ != null) {
            anonymousClass1510 = (AnonymousClass1510) c151sLIZIZ.LJIIIIZZ(AnonymousClass1510.class, "data.common_info");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("rainPopupModel = null is ");
        if (anonymousClass1510 == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        LuckyDogLogger.i("LuckyDogRainDialogUtils", StringBuilderCache.release(sb));
        if (anonymousClass1510 != null) {
            if (anonymousClass1510.LIZ() != null) {
                LIZIZ.clear();
            }
            if (anonymousClass1510 != null && (listLIZ = anonymousClass1510.LIZ()) != null) {
                for (PopupModel popup : listLIZ) {
                    ConcurrentHashMap<Long, PopupModel> concurrentHashMap = LIZIZ;
                    Intrinsics.checkExpressionValueIsNotNull(popup, "popup");
                    concurrentHashMap.put(Long.valueOf(popup.getPopupId()), popup);
                }
            }
        }
        C151U c151u2 = C151N.LIZ;
        C151S c151sLIZIZ2 = C151N.LIZIZ(ILuckyDogCommonSettingsService.Channel.DYNAMIC);
        if (c151sLIZIZ2 != null && (l = (Long) c151sLIZIZ2.LJIIIIZZ(Long.TYPE, "data.settings_meta.dynamic_settings_meta.version")) != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = -1;
        }
        if (jLongValue == LJIIIZ) {
            LuckyDogLogger.i("LuckyDogRainDialogUtils", "updatePopupList 探针场景触发检查");
            LJFF();
        }
    }

    public static void LIZJ(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearPoLLingData 清除弹窗 ");
        sb.append(j);
        sb.append(" 相关定时器");
        LuckyDogLogger.i("LuckyDogRainDialogUtils", StringBuilderCache.release(sb));
        ConcurrentHashMap<Long, Runnable> concurrentHashMap = LJ;
        Runnable runnable = concurrentHashMap.get(Long.valueOf(j));
        if (runnable != null) {
            QmiHandler.removeCallbacks2(LIZLLL, runnable);
        }
        concurrentHashMap.remove(Long.valueOf(j));
    }

    public static void LJI(PopupModel popupModel) {
        boolean z;
        if (popupModel != null) {
            LuckyDogSDKApiManager luckyDogSDKApiManager = LuckyDogSDKApiManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(luckyDogSDKApiManager, "LuckyDogSDKApiManager.getInstance()");
            luckyDogSDKApiManager.getClass();
            boolean zLIZ = LuckyDogSDKApiManager.LIZ();
            long popupId = popupModel.getPopupId();
            if (zLIZ) {
                LuckyDogSDKApiManager.LJIIJ(popupId, LuckyDialogConstants.PopupType.POLLING_POP.getType(), "LuckyDogRainDialogUtils tryShowRainDialog show", "plugin ready and show", true);
                ILuckyDogSDKApi luckyDogSDKImpl = DependManager.getLuckyDogSDKImpl();
                if (luckyDogSDKImpl != null) {
                    luckyDogSDKImpl.showPopupDialog(popupModel);
                }
                LJFF.add(Long.valueOf(popupId));
                return;
            }
            String title = popupModel.getTitle();
            String popupKey = popupModel.getPopupKey();
            if (popupModel.getIsForce() == 1) {
                z = true;
            } else {
                z = false;
            }
            C204938150z.LJIIIZ(popupId, title, popupKey, "personal_settings", "plugin_not_ready", z);
            LuckyDogSDKApiManager.LJIIJ(popupId, LuckyDialogConstants.PopupType.POLLING_POP.getType(), "LuckyDogRainDialogUtils tryShowRainDialog show plugin not ready", "plugin_not_ready", false);
            ConcurrentHashMap<Long, PopupModel> concurrentHashMap = LJI;
            synchronized (concurrentHashMap) {
                concurrentHashMap.put(Long.valueOf(popupModel.getPopupId()), popupModel);
            }
            LuckyDogApiConfigManager.INSTANCE.getClass();
            AnonymousClass1517 anonymousClass1517 = LuckyDogApiConfigManager.LJIIJJI;
            if (anonymousClass1517 == null) {
                return;
            }
            anonymousClass1517.LIZ();
        }
    }

    public static String LIZLLL(int i, String str) {
        LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
        String secUid = luckyDogApiConfigManager.getSecUid();
        if (secUid == null) {
            secUid = luckyDogApiConfigManager.getUserId();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lucky_popup_");
        sb.append(str);
        sb.append("_status_");
        sb.append(secUid);
        sb.append('_');
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("key = ");
        sb2.append(strRelease);
        LuckyDogLogger.i("LuckyDogRainDialogUtils", StringBuilderCache.release(sb2));
        return strRelease;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(final long r25, com.bytedance.ug.sdk.luckydog.service.model.PollSettingsModel.StageConfig r27) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 999
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckydog.api.window.LuckyDogRainDialogUtils.LIZ(long, com.bytedance.ug.sdk.luckydog.service.model.PollSettingsModel$StageConfig):boolean");
    }
}
