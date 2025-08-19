package com.lynx.animax.util;

import X.C1139520feN;
import X.C1783390wOs;
import X.C1783420wOv;
import X.InterfaceC1783360wOp;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.animax.UIAnimaX;
import com.lynx.animax.setting.AnimaXSettingValue;
import com.lynx.animax.util.AnimaXLog;
import com.lynx.tasm.INativeLibraryLoader;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.service.ILynxTrailService;
import com.lynx.tasm.service.LynxServiceCenter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes30.dex */
public class LynxAnimaX {
    public static volatile LynxAnimaX sInstance;
    public C1139520feN mScope = new C1139520feN("LynxAnimaX");

    public C1139520feN getScope() {
        return this.mScope;
    }

    public void init() {
        init(null);
    }

    public LynxAnimaX() {
        createGlobalServices();
    }

    public boolean hasInitialized() {
        AnimaX animaXLIZJ = AnimaX.LIZJ();
        if (animaXLIZJ.LIZ && animaXLIZJ.LIZLLL) {
            return true;
        }
        return false;
    }

    public static LynxAnimaX inst() {
        if (sInstance == null) {
            synchronized (LynxAnimaX.class) {
                if (sInstance == null) {
                    sInstance = new LynxAnimaX();
                }
            }
        }
        return sInstance;
    }

    private void createGlobalServices() {
        if (C1783420wOv.LIZIZ == null) {
            synchronized (C1783420wOv.class) {
                if (C1783420wOv.LIZIZ == null) {
                    C1783420wOv.LIZIZ = new C1783420wOv();
                }
            }
        }
        C1783420wOv c1783420wOv = C1783420wOv.LIZIZ;
        C1139520feN c1139520feN = this.mScope;
        InterfaceC1783360wOp interfaceC1783360wOp = new InterfaceC1783360wOp() { // from class: X.0wOl
            public static AnimaXSettingValue LJFF(Collection collection) {
                String name;
                if (collection.isEmpty()) {
                    List listEmptyList = Collections.emptyList();
                    if (listEmptyList == null) {
                        listEmptyList = Collections.emptyList();
                    }
                    return new AnimaXSettingValue(listEmptyList);
                }
                ArrayList arrayList = new ArrayList(collection.size());
                for (Object obj : collection) {
                    if (obj instanceof String) {
                        arrayList.add(obj);
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Collection contains non-string element: ");
                        if (obj != null) {
                            name = obj.getClass().getName();
                        } else {
                            name = "null";
                        }
                        sb.append(name);
                        AnimaXLog.LIZJ("LynxAnimaXSettingService", StringBuilderCache.release(sb));
                        List listEmptyList2 = Collections.emptyList();
                        if (listEmptyList2 == null) {
                            listEmptyList2 = Collections.emptyList();
                        }
                        return new AnimaXSettingValue(listEmptyList2);
                    }
                }
                return new AnimaXSettingValue(arrayList);
            }

            @Override // X.InterfaceC1783360wOp
            public final AnimaXSettingValue LIZ(String str) {
                Object objObjectValueForTrailKey;
                ILynxTrailService iLynxTrailService = (ILynxTrailService) LynxServiceCenter.inst().getService(ILynxTrailService.class);
                if (iLynxTrailService == null) {
                    AnimaXLog.LIZJ("LynxAnimaXSettingService", "Trail service not available");
                    return new AnimaXSettingValue("");
                }
                try {
                    objObjectValueForTrailKey = iLynxTrailService.objectValueForTrailKey(str);
                } catch (Throwable th) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Failed to get value for key: ");
                    sb.append(str);
                    sb.append(", message: ");
                    sb.append(th.getMessage());
                    AnimaXLog.LIZ("LynxAnimaXSettingService", StringBuilderCache.release(sb));
                }
                if (objObjectValueForTrailKey == null) {
                    return new AnimaXSettingValue("");
                }
                if (objObjectValueForTrailKey instanceof String) {
                    return new AnimaXSettingValue((String) objObjectValueForTrailKey);
                }
                if (objObjectValueForTrailKey instanceof Collection) {
                    return LJFF((Collection) objObjectValueForTrailKey);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Unsupported value type: ");
                sb2.append(objObjectValueForTrailKey.getClass().getName());
                AnimaXLog.LIZJ("LynxAnimaXSettingService", StringBuilderCache.release(sb2));
                return new AnimaXSettingValue("");
            }
        };
        Map concurrentHashMap = (Map) ((ConcurrentHashMap) c1783420wOv.LIZ).get(c1139520feN);
        if (concurrentHashMap == null) {
            concurrentHashMap = new ConcurrentHashMap();
            ((ConcurrentHashMap) c1783420wOv.LIZ).put(c1139520feN, concurrentHashMap);
        }
        if (concurrentHashMap.containsKey(InterfaceC1783360wOp.class)) {
            AnimaXLog.LIZ("AnimaXServiceCenter", String.format("Failed to register service: %s is already registered in scope %s", InterfaceC1783360wOp.class.getSimpleName(), c1139520feN));
        } else {
            concurrentHashMap.put(InterfaceC1783360wOp.class, interfaceC1783360wOp);
        }
    }

    public void init(INativeLibraryLoader iNativeLibraryLoader) {
        C1783390wOs c1783390wOs;
        AnimaX animaXLIZJ = AnimaX.LIZJ();
        if (iNativeLibraryLoader == null) {
            c1783390wOs = null;
        } else {
            c1783390wOs = new C1783390wOs(iNativeLibraryLoader);
        }
        animaXLIZJ.LIZIZ(c1783390wOs);
    }

    public LynxUI createUI(LynxContext lynxContext) {
        try {
            return new UIAnimaX(lynxContext);
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("animax ui init error");
            sb.append(th.toString());
            AnimaXLog.LIZ("LynxAnimaX", StringBuilderCache.release(sb));
            return null;
        }
    }
}
