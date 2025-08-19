package com.bytedance.android.livesdk.log;

import X.C04O2;
import X.C1156604Xp;
import X.C1433210nI4;
import X.C2359301HGz;
import X.C468020IGv;
import X.C785710UlC;
import X.C936980aNh;
import X.InterfaceC2359281HGx;
import android.text.TextUtils;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostLog;
import com.bytedance.android.livesdk.api.LoggerDependHolder;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.CompleteLog;
import com.bytedance.android.livesdk.log.model.GlobalLog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.init.LiveInitAssistant;
import com.bytedance.android.logsdk.format.Spm;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes48.dex */
public class LoggerLifeManagerService implements ILoggerLifeManagerService {
    public static String roomOrientation = "0";
    public static boolean sUseMiddleLayerAction = true;
    public Set<String> noMappingEvents = new CopyOnWriteArraySet();
    public ILiveLoggerFilterConfig mConfig = new C2359301HGz();

    @Override // com.bytedance.android.livesdk.log.ILiveLoggerLifeCycle
    public void afterExecuteLogFilter() {
    }

    @Override // com.bytedance.android.livesdk.log.ILoggerLifeManagerService, com.bytedance.android.livesdk.log.ILiveLoggerFilterConfig
    public Map<Class<?>, ILiveLogFilter<?>> getFakeTempMap() {
        return this.mConfig.getFakeTempMap();
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLoggerFilterConfig
    public Map<Class<?>, ILiveLogFilter<?>> getMap() {
        return this.mConfig.getMap();
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLoggerFilterConfig
    public Map<Object, InterfaceC2359281HGx> getSendLogFilter() {
        return this.mConfig.getSendLogFilter();
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLoggerFilterConfig
    public void initConfig() {
        this.mConfig.initConfig();
    }

    public LoggerLifeManagerService() {
        LiveInitAssistant.INSTANCE.getClass();
        if (LiveInitAssistant.LJII.LIZIZ) {
            ILiveLoggerFilterConfig iLiveLoggerFilterConfig = this.mConfig;
            if (iLiveLoggerFilterConfig instanceof C2359301HGz) {
                ((ConcurrentHashMap) ((C2359301HGz) iLiveLoggerFilterConfig).b).putAll(C2359301HGz.LIZ());
            }
            try {
                ConcurrentHashMap<Class<? extends IService>, Object> concurrentHashMap = ServiceManager.LIZ;
                if (!concurrentHashMap.containsKey(ILoggerLifeManagerService.class)) {
                    concurrentHashMap.put(ILoggerLifeManagerService.class, this);
                }
            } catch (Exception unused) {
            }
        } else {
            initConfig();
            ServiceManager.registerService(ILoggerLifeManagerService.class, this);
        }
        this.noMappingEvents.add("livesdk_draw_room_bottom");
        this.noMappingEvents.add("livesdk_show_next_room");
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLoggerFilterConfig
    public InterfaceC2359281HGx removeSendLogFilter(Object obj) {
        return this.mConfig.removeSendLogFilter(obj);
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLoggerFilterConfig
    public <T> void unregister(Class<? extends T> cls) {
        this.mConfig.unregister(cls);
    }

    @Override // com.bytedance.android.livesdk.log.ILoggerLifeManagerService
    public boolean needDropEventBySampling(String str) {
        C04O2 c04o2LIZLLL = C936980aNh.LIZLLL();
        if (c04o2LIZLLL != null) {
            return c04o2LIZLLL.needDropEventBySampling(str);
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLoggerLifeCycle
    public void beforeExecuteLogFilter(Map<String, String> map) {
        Map<Class<?>, ILiveLogFilter<?>> map2 = this.mConfig.getMap();
        if (map2.containsKey(CompleteLog.class)) {
            map2.get(CompleteLog.class).filter(map);
        }
        if (map2.containsKey(GlobalLog.class)) {
            map2.get(GlobalLog.class).filter(map);
        }
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLoggerFilterConfig
    public boolean addSendLogFilter(Object obj, InterfaceC2359281HGx interfaceC2359281HGx) {
        return this.mConfig.addSendLogFilter(obj, interfaceC2359281HGx);
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLoggerFilterConfig
    public <T> void register(Class<? extends T> cls, ILiveLogFilter<? extends T> iLiveLogFilter) {
        this.mConfig.register(cls, iLiveLogFilter);
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLoggerLifeCycle
    public void afterSendAppLog(String str, Map<String, String> map) {
        if (LoggerDependHolder.getLoggerDepend() != null && !LoggerDependHolder.getLoggerDepend().isAlogOpt()) {
            logEvent(str, map);
        }
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLoggerLifeCycle
    public void onSendAppLog(String str, Map<String, String> map) {
        IHostLog iHostLog = (IHostLog) ServiceManager.getService(IHostLog.class);
        if (sUseMiddleLayerAction) {
            C04O2 c04o2LIZLLL = C936980aNh.LIZLLL();
            if (c04o2LIZLLL != null) {
                c04o2LIZLLL.logV3(str, map);
                return;
            }
            return;
        }
        if (iHostLog == null) {
            return;
        }
        iHostLog.logV3(str, map);
    }

    private void logEvent(String str, Map<String, String> map) {
        Spm spmObtain = Spm.obtain("a100.c100.d400");
        HashMap map2 = new HashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            map2.put(entry.getKey(), entry.getValue());
        }
        spmObtain.args(map2);
        spmObtain.businessId(str);
        spmObtain.apply("tea_event");
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLoggerLifeCycle
    public String onChangeEventName(boolean z, String str) {
        if (str.startsWith("noLivePrefix")) {
            return str.split("noLivePrefix")[1];
        }
        if (!z || str.startsWith("livesdk_")) {
            return str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livesdk_");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLoggerLifeCycle
    public void beforeSendAppLog(String str, Map<String, String> map) {
        String str2;
        boolean zEquals;
        Map<Object, InterfaceC2359281HGx> sendLogFilter = this.mConfig.getSendLogFilter();
        Map<Class<?>, ILiveLogFilter<?>> map2 = this.mConfig.getMap();
        if (!map.containsKey("_param_live_platform")) {
            map.put("_param_live_platform", "live");
        }
        map.put("sdk_version", String.valueOf(C468020IGv.LIZ));
        map.put("room_orientation", roomOrientation);
        Iterator<InterfaceC2359281HGx> it = sendLogFilter.values().iterator();
        while (it.hasNext()) {
            it.next().f9(str, map);
        }
        String str3 = "";
        if (str.equals("livesdk_live_show")) {
            if (!map.containsKey("event_page")) {
                str2 = "";
            } else {
                str2 = map.get("event_page");
            }
            if (map.containsKey("event_module")) {
                str3 = map.get("event_module");
            }
        } else {
            if (!map.containsKey("enter_from")) {
                str2 = "";
            } else {
                str2 = map.get("enter_from");
            }
            if (map.containsKey("source")) {
                str3 = map.get("source");
            }
        }
        if (map.containsKey("bypass_mapping")) {
            zEquals = TextUtils.equals("true", map.get("bypass_mapping"));
        } else {
            zEquals = false;
        }
        if (!this.noMappingEvents.contains(str) && !zEquals) {
            LogValueMapUtil.dataMapping(str2, str3, map);
        }
        if (C1433210nI4.LIZ.getValue().booleanValue() || C785710UlC.LIZ.getValue().booleanValue()) {
            String str4 = C1156604Xp.LIZ;
            C1156604Xp.LIZ(str, map, map2.get(Room.class));
        }
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLoggerLifeCycle
    public void onExecuteLogFilter(Map<String, String> map, Map<String, String> map2, Object... objArr) {
        Map<Class<?>, ILiveLogFilter<?>> map3 = this.mConfig.getMap();
        if (objArr != null) {
            for (Object obj : objArr) {
                if (obj != null) {
                    if (obj instanceof Class) {
                        if (map3.containsKey(obj)) {
                            map3.get(obj).filter(map2);
                        }
                    } else if (map3.containsKey(obj.getClass())) {
                        map3.get(obj.getClass()).filter(map2, obj);
                    }
                }
            }
        }
        if (map != null && map.size() > 0) {
            map2.putAll(map);
        }
    }
}
