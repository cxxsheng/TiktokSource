package com.bytedance.lynx.service.trail;

import X.C1566820qlZ;
import X.InterfaceC1561600qd9;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.service.ILynxTrailService;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes26.dex */
public final class LynxTrailService implements ILynxTrailService {
    public static final LynxTrailService INSTANCE = new LynxTrailService();
    public static InterfaceC1561600qd9 abExperimentAdapter;

    @Override // com.lynx.tasm.service.ILynxTrailService, com.lynx.tasm.service.IServiceProvider
    public final /* synthetic */ Class getServiceClass() {
        return ILynxTrailService.CC.$default$getServiceClass(this);
    }

    @Override // com.lynx.tasm.service.ILynxTrailService
    public Map<String, Object> getAllValues() {
        HashMap mapLIZ = C1566820qlZ.LIZ(C1566820qlZ.LIZJ().LJFF());
        Intrinsics.checkNotNullExpressionValue(mapLIZ, "inst().settingsCopy");
        return mapLIZ;
    }

    @Override // com.lynx.tasm.service.ILynxTrailService
    public void initialize(Context context) {
        C1566820qlZ.LIZJ().LIZIZ(context);
    }

    public final void setABExperimentAdapter(InterfaceC1561600qd9 adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        abExperimentAdapter = adapter;
    }

    private final Object objectValueForTrailKeyFromSettings(String str) {
        C1566820qlZ c1566820qlZLIZJ = C1566820qlZ.LIZJ();
        if (c1566820qlZLIZJ.LIZIZ != null) {
            ((ReentrantReadWriteLock) c1566820qlZLIZJ.LIZJ).readLock().lock();
            Object obj = c1566820qlZLIZJ.LIZIZ.get("lynx_common");
            ((ReentrantReadWriteLock) c1566820qlZLIZJ.LIZJ).readLock().unlock();
            if (obj instanceof Map) {
                return ((Map) obj).get(str);
            }
            return null;
        }
        return null;
    }

    private final String stringValueForTrailKeyFromLibra(String str) {
        String strStringValueForTrailKey;
        InterfaceC1561600qd9 interfaceC1561600qd9 = abExperimentAdapter;
        if (interfaceC1561600qd9 != null) {
            strStringValueForTrailKey = interfaceC1561600qd9.stringValueForTrailKey(str);
        } else {
            strStringValueForTrailKey = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get ExperimentValue: ");
        sb.append(strStringValueForTrailKey);
        sb.append(", for key: ");
        sb.append(str);
        LLog.i("LynxTrailService", StringBuilderCache.release(sb));
        if (strStringValueForTrailKey == null || strStringValueForTrailKey.length() == 0) {
            return null;
        }
        return strStringValueForTrailKey;
    }

    @Override // com.lynx.tasm.service.ILynxTrailService
    public Object objectValueForTrailKey(String key) {
        Object orCreateKotlinClass;
        Intrinsics.checkNotNullParameter(key, "key");
        Object objStringValueForTrailKeyFromLibra = stringValueForTrailKeyFromLibra(key);
        if (objStringValueForTrailKeyFromLibra == null) {
            objStringValueForTrailKeyFromLibra = objectValueForTrailKeyFromSettings(key);
        }
        StringBuilder sb = new StringBuilder("get objectValue: ");
        sb.append(objStringValueForTrailKeyFromLibra);
        sb.append(", forTrailKey: ");
        sb.append(key);
        sb.append(", valueType: ");
        if (objStringValueForTrailKeyFromLibra != null) {
            orCreateKotlinClass = Reflection.getOrCreateKotlinClass(objStringValueForTrailKeyFromLibra.getClass());
        } else {
            orCreateKotlinClass = "null";
        }
        sb.append(orCreateKotlinClass);
        LLog.i("LynxTrailService", sb.toString());
        return objStringValueForTrailKeyFromLibra;
    }

    @Override // com.lynx.tasm.service.ILynxTrailService
    public String stringValueForTrailKey(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String strStringValueForTrailKeyFromLibra = stringValueForTrailKeyFromLibra(key);
        if (strStringValueForTrailKeyFromLibra == null) {
            strStringValueForTrailKeyFromLibra = stringValueForTrailKeyFromSettings(key);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get stringValue: ");
        sb.append(strStringValueForTrailKeyFromLibra);
        sb.append(", forTrailKey: ");
        sb.append(key);
        LLog.i("LynxTrailService", StringBuilderCache.release(sb));
        return strStringValueForTrailKeyFromLibra;
    }

    private final String stringValueForTrailKeyFromSettings(String str) {
        C1566820qlZ c1566820qlZLIZJ = C1566820qlZ.LIZJ();
        if (c1566820qlZLIZJ.LIZIZ != null) {
            ((ReentrantReadWriteLock) c1566820qlZLIZJ.LIZJ).readLock().lock();
            Object obj = c1566820qlZLIZJ.LIZIZ.get("lynx_common");
            ((ReentrantReadWriteLock) c1566820qlZLIZJ.LIZJ).readLock().unlock();
            if (obj instanceof Map) {
                Object obj2 = ((Map) obj).get(str);
                if (obj2 instanceof String) {
                    return (String) obj2;
                }
                if (!(obj2 instanceof Integer) && !(obj2 instanceof Boolean)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unknown value type: ");
                    sb.append(obj2);
                    LLog.e("LynxSettingsManager", StringBuilderCache.release(sb));
                    return null;
                }
                return obj2.toString();
            }
            return null;
        }
        return null;
    }

    public final void setSettingsWithTime(String jsonString, long j) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        C1566820qlZ.LIZJ().LJ(jsonString, j);
    }
}
