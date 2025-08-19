package com.bytedance.geckox;

import O.O;
import X.AbstractC1560010qaa;
import X.C1559720qa7;
import X.C1560200qat;
import X.C1560430qbG;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.model.CheckRequestParamModel;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.bytedance.iesgurd.core.EventSubType;
import com.bytedance.iesgurd.core.ReqType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes26.dex */
public final class GeckoClient {
    public GeckoConfig mConfig;

    public void checkUpdateMulti() {
    }

    public void release() {
    }

    public GeckoConfig getConfig() {
        return this.mConfig;
    }

    public GeckoClient(GeckoConfig geckoConfig) {
        this.mConfig = geckoConfig;
    }

    public void addCustomParams(Map<String, Map<String, OptionCheckUpdateParams.CustomValue>> map) {
        GeckoGlobalManager.inst().addCustomValueParams(map);
    }

    private boolean checkTargetChannelAndGroup(Map<String, CheckRequestParamModel> map) {
        if (map == null) {
            return false;
        }
        return GeckoGlobalManager.inst().getAccessKeyDirs().keySet().containsAll(map.keySet());
    }

    public void checkUpdateMulti(String str) {
        checkUpdateMulti(str, null, null, null);
    }

    private boolean checkTargetChannel(Map<String, List<CheckRequestBodyModel.TargetChannel>> map) {
        if (map != null && !map.isEmpty()) {
            List<String> accessKeys = this.mConfig.getAccessKeys();
            for (Map.Entry<String, List<CheckRequestBodyModel.TargetChannel>> entry : map.entrySet()) {
                Iterator<String> it = accessKeys.iterator();
                boolean z = false;
                while (it.hasNext()) {
                    if (TextUtils.equals(it.next(), entry.getKey())) {
                        z = true;
                    }
                }
                if (!z) {
                    return false;
                }
            }
        }
        return true;
    }

    public static GeckoClient create(GeckoConfig geckoConfig) {
        if (geckoConfig != null) {
            List<String> accessKeys = geckoConfig.getAccessKeys();
            if (accessKeys != null && !accessKeys.isEmpty()) {
                try {
                    Iterator<String> it = geckoConfig.getAccessKeys().iterator();
                    while (it.hasNext()) {
                        GeckoGlobalManager.inst().registerAccessKey2Dir(it.next(), geckoConfig.getResRootDir().getAbsolutePath());
                    }
                } catch (IllegalArgumentException e) {
                    CatcherTrace.reportThrowable(e, "c.b.gec5.GeckoClient", "c", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                    GeckoLogger.LIZ(O.C("gecko client register root dir failed:", e.getMessage()));
                }
                GeckoClient geckoClient = new GeckoClient(geckoConfig);
                GeckoClientManager.INSTANCE.registerGeckoClient(geckoConfig.getAccessKey(), geckoClient);
                return geckoClient;
            }
            throw new IllegalArgumentException("access key empty");
        }
        throw new IllegalArgumentException("config == null");
    }

    public void checkUpdateMulti(Map<String, List<CheckRequestBodyModel.TargetChannel>> map) {
        checkUpdateMulti(null, null, map, null);
    }

    public void checkUpdateMulti(String str, Map<String, List<CheckRequestBodyModel.TargetChannel>> map) {
        checkUpdateMulti(str, null, map, null);
    }

    public void checkUpdateTarget(List<String> list, GeckoUpdateListener geckoUpdateListener) {
        checkUpdateTarget(list, null, geckoUpdateListener);
    }

    public void checkUpdateMulti(String str, GeckoUpdateListener geckoUpdateListener) {
        checkUpdateMulti(str, null, null, geckoUpdateListener);
    }

    public void checkUpdateMulti(Map<String, List<CheckRequestBodyModel.TargetChannel>> map, GeckoUpdateListener geckoUpdateListener) {
        checkUpdateMulti(null, null, map, geckoUpdateListener);
    }

    public void checkUpdateMulti(Map<String, CheckRequestParamModel> map, OptionCheckUpdateParams optionCheckUpdateParams) {
        String tag;
        AtomicBoolean atomicBoolean = C1560200qat.LIZ;
        AbstractC1560010qaa abstractC1560010qaa = null;
        if (!C1560200qat.LIZJ.get()) {
            if (optionCheckUpdateParams != null && optionCheckUpdateParams.getListener() != null) {
                optionCheckUpdateParams.getListener().onCheckServerVersionFail(null, new IllegalStateException("do not call deprecated checkUpdateMulti before GeckoGlobalManager.init"));
            }
            GeckoLogger.LJFF("do not call deprecated checkUpdateMulti before GeckoGlobalManager.init");
            if (optionCheckUpdateParams != null) {
                tag = optionCheckUpdateParams.getTag();
            } else {
                tag = "";
            }
            new C1560430qbG(EventSubType.CHECK_UPDATE_BEFORE_INIT, this.mConfig.getAccessKeys().toString(), map.toString(), "", tag, 2L).LIZIZ();
            return;
        }
        if (!GeckoGlobalManager.inst().isGeckoEnable()) {
            if (optionCheckUpdateParams != null && optionCheckUpdateParams.getListener() != null) {
                optionCheckUpdateParams.getListener().onCheckServerVersionFail(null, new IllegalStateException("gecko is disabled"));
                return;
            }
            return;
        }
        if (checkTargetChannelAndGroup(map)) {
            if (optionCheckUpdateParams == null) {
                optionCheckUpdateParams = new OptionCheckUpdateParams();
            }
            if (this.mConfig.getCacheConfig() != null) {
                abstractC1560010qaa = this.mConfig.getCacheConfig().LIZIZ;
                abstractC1560010qaa.LIZIZ(this.mConfig.getCacheConfig(), this.mConfig.getResRootDir(), this.mConfig.getAccessKeys());
            }
            try {
                try {
                    C1559720qa7.LIZJ(map, optionCheckUpdateParams, ReqType.NORMAL);
                    if (optionCheckUpdateParams.getListener() != null) {
                        optionCheckUpdateParams.getListener().onUpdateFinish();
                    }
                    if (abstractC1560010qaa == null) {
                        return;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.gec5.GeckoClient", "checkUpdateMulti", "java/lang/Exception", ProfileManager.VERSION);
                    GeckoLogger.LJII("Gecko update failed:", e);
                    if (optionCheckUpdateParams.getListener() != null) {
                        optionCheckUpdateParams.getListener().onUpdateFinish();
                    }
                    if (abstractC1560010qaa == null) {
                        return;
                    }
                }
                abstractC1560010qaa.LIZ();
                return;
            } catch (Throwable th) {
                if (optionCheckUpdateParams.getListener() != null) {
                    optionCheckUpdateParams.getListener().onUpdateFinish();
                }
                if (abstractC1560010qaa != null) {
                    abstractC1560010qaa.LIZ();
                }
                throw th;
            }
        }
        throw new IllegalArgumentException("requestParams is null or target keys are not in deployments keys");
    }

    public void registerCheckUpdate(Map<String, CheckRequestParamModel> map, OptionCheckUpdateParams optionCheckUpdateParams, Map<String, String> map2) {
        checkUpdateMulti(map, optionCheckUpdateParams);
    }

    public void checkUpdateTarget(List<String> list, Map<String, Object> map, GeckoUpdateListener geckoUpdateListener) {
        HashMap map2 = new HashMap();
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new CheckRequestBodyModel.TargetChannel(it.next()));
        }
        map2.put(this.mConfig.getAccessKey(), arrayList);
        OptionCheckUpdateParams optionCheckUpdateParams = new OptionCheckUpdateParams();
        optionCheckUpdateParams.setEnableThrottle(false);
        optionCheckUpdateParams.setListener(geckoUpdateListener);
        if (map != null) {
            HashMap map3 = new HashMap();
            map3.put(this.mConfig.getAccessKey(), map);
            optionCheckUpdateParams.setCustomParam(map3);
        }
        checkUpdateMulti("", map2, optionCheckUpdateParams);
    }

    private boolean needRequest(String str, Map<String, List<CheckRequestBodyModel.TargetChannel>> map, OptionCheckUpdateParams optionCheckUpdateParams) {
        if (optionCheckUpdateParams.isRequestWhenHasLocalVersion() || map == null || map.isEmpty()) {
            return true;
        }
        if (!TextUtils.isEmpty(str) && !"default".equals(str)) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, List<CheckRequestBodyModel.TargetChannel>> entry : map.entrySet()) {
            String key = entry.getKey();
            for (CheckRequestBodyModel.TargetChannel targetChannel : entry.getValue()) {
                Long lInnerGetLatestChannelVersion = ResLoadUtils.innerGetLatestChannelVersion(this.mConfig.getResRootDir(), key, targetChannel.channelName);
                if (lInnerGetLatestChannelVersion == null) {
                    return true;
                }
                arrayList.add(new UpdatePackage(key, targetChannel.channelName, lInnerGetLatestChannelVersion.longValue()));
            }
        }
        if (optionCheckUpdateParams.getListener() != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                UpdatePackage updatePackage = (UpdatePackage) it.next();
                GeckoUpdateListener listener = optionCheckUpdateParams.getListener();
                if (listener != null) {
                    listener.onUpdateSuccess(updatePackage, updatePackage.getVersion());
                    listener.onUpdateSuccess(updatePackage.getChannel(), updatePackage.getVersion());
                }
            }
            return false;
        }
        return false;
    }

    public void checkUpdateMulti(String str, GeckoUpdateListener geckoUpdateListener, Map<String, List<CheckRequestBodyModel.TargetChannel>> map) {
        checkUpdateMulti(str, null, map, geckoUpdateListener);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0172 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0173  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void checkUpdateMulti(java.lang.String r12, java.util.Map<java.lang.String, java.util.List<com.bytedance.geckox.model.CheckRequestBodyModel.TargetChannel>> r13, com.bytedance.geckox.OptionCheckUpdateParams r14) {
        /*
            Method dump skipped, instructions count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.geckox.GeckoClient.checkUpdateMulti(java.lang.String, java.util.Map, com.bytedance.geckox.OptionCheckUpdateParams):void");
    }

    public void checkUpdateMulti(String str, Map<String, Map<String, Object>> map, Map<String, List<CheckRequestBodyModel.TargetChannel>> map2, GeckoUpdateListener geckoUpdateListener) {
        OptionCheckUpdateParams optionCheckUpdateParams = new OptionCheckUpdateParams();
        optionCheckUpdateParams.setListener(geckoUpdateListener);
        if (map != null) {
            optionCheckUpdateParams.setCustomParam(map);
        }
        checkUpdateMulti(str, map2, optionCheckUpdateParams);
    }
}
