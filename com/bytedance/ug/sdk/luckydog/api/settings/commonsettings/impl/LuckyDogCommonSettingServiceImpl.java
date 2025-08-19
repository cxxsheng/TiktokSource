package com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.impl;

import X.AnonymousClass1523;
import X.C151L;
import X.C151M;
import X.C151N;
import X.C151P;
import X.C151S;
import X.C151T;
import X.C151U;
import X.C151V;
import X.C151W;
import X.InterfaceC463101kQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.ab.ABScheme;
import com.bytedance.ug.sdk.luckydog.api.ab.ABSchemeType;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.settings.IUpdateSettingFinishDataListener;
import com.bytedance.ug.sdk.luckydog.api.settings.IUpdateSettingFinishListener;
import com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.api.ILuckyDogSettingsService;
import com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.utils.PollingSettingsDataUtils;
import com.bytedance.ug.sdk.luckydog.service.model.PollSettingsModel;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitScheduledThreadPoolExecutor;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

@ABScheme(isDefault = true, schemeType = ABSchemeType.DOG)
/* loaded from: classes37.dex */
public final class LuckyDogCommonSettingServiceImpl implements ILuckyDogSettingsService {
    public static final C151P Companion = new Object() { // from class: X.151P
    };

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService
    public void init() {
        C151N.LJII.LJ();
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.api.ILuckyDogSettingsService
    public PollSettingsModel getPollingSettingsData() {
        PollingSettingsDataUtils.INSTANCE.getClass();
        return PollingSettingsDataUtils.LIZIZ();
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.api.ILuckyDogSettingsService
    public boolean allStageIsForbidden() {
        C151L c151lLIZIZ;
        PollingSettingsDataUtils.INSTANCE.getClass();
        PollSettingsModel pollSettingsModelLIZIZ = PollingSettingsDataUtils.LIZIZ();
        if (pollSettingsModelLIZIZ == null || (c151lLIZIZ = pollSettingsModelLIZIZ.LIZIZ()) == null || c151lLIZIZ.LIZ() != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService
    public void release() {
        Iterator<AnonymousClass1523> it = C151N.LIZLLL.iterator();
        while (it.hasNext()) {
            AnonymousClass1523 next = it.next();
            C151U c151u = C151N.LIZ;
            if (c151u != null) {
                next.removeObserver(c151u);
            }
            C151N.LIZ = null;
            C151T c151t = C151N.LIZIZ;
            if (c151t != null) {
                next.removeObserver(c151t);
            }
            C151N.LIZIZ = null;
            C151V c151v = C151N.LIZJ;
            if (c151v != null) {
                next.removeObserver(c151v);
            }
            C151N.LIZJ = null;
        }
        C151N.LIZLLL.clear();
        try {
            TransmitScheduledThreadPoolExecutor transmitScheduledThreadPoolExecutor = C151W.LIZ;
            if (transmitScheduledThreadPoolExecutor != null) {
                transmitScheduledThreadPoolExecutor.shutdown();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.set1.commonsettings.ut.ThreadPoolUtils", "rel", "java/lang/Exception", ProfileManager.VERSION);
            LuckyDogLogger.e("ThreadPoolUtils", "exception when shut down thread pool: " + e);
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService
    public boolean firstSettingHasRequestBack(ILuckyDogCommonSettingsService.Channel channel) {
        C151U c151u = C151N.LIZ;
        C151S c151sLIZIZ = C151N.LIZIZ(channel);
        if (c151sLIZIZ != null) {
            return c151sLIZIZ.LJII;
        }
        return false;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.api.ILuckyDogSettingsService
    public boolean unRegisterPollingSettingFinishDataHandlerWithKey(IUpdateSettingFinishDataListener iUpdateSettingFinishDataListener) {
        C151U c151u = C151N.LIZ;
        C151S c151sLIZIZ = C151N.LIZIZ(ILuckyDogCommonSettingsService.Channel.POLL);
        if (c151sLIZIZ != null) {
            if (c151sLIZIZ.LJ.remove(iUpdateSettingFinishDataListener) || c151sLIZIZ.LJFF.remove(iUpdateSettingFinishDataListener)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService
    public ArrayList<PollSettingsModel.StageConfig> getCurrentPollingSettingsDataByStageName(String str) {
        PollingSettingsDataUtils pollingSettingsDataUtils = PollingSettingsDataUtils.INSTANCE;
        pollingSettingsDataUtils.getClass();
        if (str != null) {
            String userId = LuckyDogApiConfigManager.INSTANCE.getUserId();
            if (PollingSettingsDataUtils.LIZ.get(userId) != null && PollingSettingsDataUtils.LIZIZ.size() <= 0) {
                pollingSettingsDataUtils.LJI(userId);
            }
            return PollingSettingsDataUtils.LIZIZ.get(str);
        }
        return null;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService
    public PollSettingsModel.StageConfig getCurrentPollingSettingsDataByStageNameAndCid(String str, int i) {
        return PollingSettingsDataUtils.INSTANCE.getPollingSettingsDataByNameAndCid(str, i);
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService
    public Object getSettingsByKey(ILuckyDogCommonSettingsService.Channel channel, String str) {
        C151U c151u = C151N.LIZ;
        C151S c151sLIZIZ = C151N.LIZIZ(channel);
        if (c151sLIZIZ != null) {
            return c151sLIZIZ.LJIIIZ(str);
        }
        return null;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService
    public void updateSettingIfNeededFromScene(ILuckyDogCommonSettingsService.Channel channel, String str) {
        C151U c151u = C151N.LIZ;
        C151S c151sLIZIZ = C151N.LIZIZ(channel);
        if (c151sLIZIZ != null) {
            c151sLIZIZ.onChange(str);
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService
    public boolean registerPollingSettingFinishDataHandler(boolean z, IUpdateSettingFinishDataListener iUpdateSettingFinishDataListener) {
        C151U c151u = C151N.LIZ;
        C151S c151sLIZIZ = C151N.LIZIZ(ILuckyDogCommonSettingsService.Channel.POLL);
        if (c151sLIZIZ != null) {
            if (z) {
                return c151sLIZIZ.LJ.add(iUpdateSettingFinishDataListener);
            }
            return c151sLIZIZ.LJFF.add(iUpdateSettingFinishDataListener);
        }
        return false;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService
    public boolean registerUpdateSettingFinishHandler(ILuckyDogCommonSettingsService.Channel channel, IUpdateSettingFinishListener iUpdateSettingFinishListener) {
        C151U c151u = C151N.LIZ;
        C151S c151sLIZIZ = C151N.LIZIZ(channel);
        if (c151sLIZIZ != null) {
            return c151sLIZIZ.LIZLLL.add(iUpdateSettingFinishListener);
        }
        return false;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService
    public boolean unRegisterUpdateSettingFinishHandlerWithKey(ILuckyDogCommonSettingsService.Channel channel, IUpdateSettingFinishListener iUpdateSettingFinishListener) {
        C151U c151u = C151N.LIZ;
        C151S c151sLIZIZ = C151N.LIZIZ(channel);
        if (c151sLIZIZ != null) {
            return c151sLIZIZ.LIZLLL.remove(iUpdateSettingFinishListener);
        }
        return false;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService
    public <T> T getSettingsByKey(ILuckyDogCommonSettingsService.Channel channel, String str, Class<T> cls) {
        C151U c151u = C151N.LIZ;
        C151S c151sLIZIZ = C151N.LIZIZ(channel);
        if (c151sLIZIZ != null) {
            return (T) c151sLIZIZ.LJIIIIZZ(cls, str);
        }
        return null;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService
    public <T> T getSettingsByKey(ILuckyDogCommonSettingsService.Channel channel, String str, Type type) {
        C151U c151u = C151N.LIZ;
        C151S c151sLIZIZ = C151N.LIZIZ(channel);
        if (c151sLIZIZ != null) {
            try {
                return (T) c151sLIZIZ.LJIILLIIL.fromJson(String.valueOf(c151sLIZIZ.LJIIJ(str)), type);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.set1.commonsettings.api.LuckyDogBaseSettings", "getSettingsByKey", "java/lang/Exception", ProfileManager.VERSION);
                LuckyDogLogger.e(c151sLIZIZ.LJIIJJI(), "exception when deserialize " + e);
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService
    public void getSettingsByKey(ILuckyDogCommonSettingsService.Channel channel, List<String> list, InterfaceC463101kQ interfaceC463101kQ) {
        C151U c151u = C151N.LIZ;
        if (interfaceC463101kQ != null) {
            C151S c151sLIZIZ = C151N.LIZIZ(channel);
            if (c151sLIZIZ == null || (C151N.LIZJ(channel) <= 0 && !c151sLIZIZ.LJIIIIZZ)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getSettingWithCallback(), wait settings, channel = ");
                sb.append(channel);
                LuckyDogLogger.i("LuckyDogCommonSettingsManager", StringBuilderCache.release(sb));
                C151N.LJI.add(new C151M(channel, list, interfaceC463101kQ));
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (String str : list) {
                linkedHashMap.put(str, c151sLIZIZ.LJIIIZ(str));
            }
            interfaceC463101kQ.LIZ(linkedHashMap);
            LuckyDogLogger.i("LuckyDogCommonSettingsManager", "getSettingWithCallback(), callback settings, channel = " + channel);
        }
    }
}
