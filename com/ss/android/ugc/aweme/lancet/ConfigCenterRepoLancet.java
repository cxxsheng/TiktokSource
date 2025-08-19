package com.ss.android.ugc.aweme.lancet;

import X.C02F2;
import X.C1259150ilK;
import com.bytedance.keva.Keva;
import com.bytedance.keva.KevaPrivateImpl;
import com.bytedance.keva.ext.KevaMultiProcessCache;
import com.google.gson.internal.bind.ProxyJsonReader;
import com.google.gson.stream.JsonReader;
import com.ss.android.ugc.aweme.experiment.KevaEraseOptExperiment;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes.dex */
public class ConfigCenterRepoLancet {
    public static ThreadLocal<AbObjectInfo> sInfo = new ThreadLocal<AbObjectInfo>() { // from class: com.ss.android.ugc.aweme.lancet.ConfigCenterRepoLancet.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.lang.ThreadLocal
        public AbObjectInfo initialValue() {
            return new AbObjectInfo();
        }
    };

    public static class AbObjectInfo {
        public String key;
        public Class type;
    }

    public void erase2(String str) {
        C1259150ilK.LIZ(str, true);
        Origin.callVoid();
    }

    public void promoteNameToValue(JsonReader jsonReader) {
        if (jsonReader instanceof ProxyJsonReader) {
            ProxyJsonReader.promoteNameToValue((ProxyJsonReader) jsonReader);
        } else {
            Origin.callVoid();
        }
    }

    public final void setLenient(boolean z) {
        Object obj = This.get();
        if (obj instanceof ProxyJsonReader) {
            ProxyJsonReader.setLenient((ProxyJsonReader) obj, z);
        } else {
            Origin.callVoid();
        }
    }

    public void erase(String str) {
        Object obj = This.get();
        if (((Number) KevaEraseOptExperiment.LIZ.getValue()).intValue() > 0 && (((obj instanceof KevaPrivateImpl) || (obj instanceof KevaMultiProcessCache)) && !((Keva) obj).contains(str))) {
            return;
        }
        Origin.callVoid();
    }

    public void storeStringValue(String str, String str2) {
        C1259150ilK.LIZ(str, false);
        Origin.callVoid();
    }

    public Object getValue(String str, Class cls) {
        C1259150ilK.LJI(cls, str);
        Object objLJ = C1259150ilK.LJ(str, cls);
        if (objLJ != null) {
            return objLJ;
        }
        return Origin.call();
    }

    public <T> T fromJson(String str, Class<T> cls) {
        AbObjectInfo abObjectInfo;
        String str2;
        Class<T> cls2;
        T t2;
        if (C1259150ilK.LIZIZ && This.get() == C02F2.INSTANCE.getGson() && (str2 = (abObjectInfo = sInfo.get()).key) != null && (cls2 = abObjectInfo.type) != null && cls2 == cls && (t2 = (T) C1259150ilK.LJ(str2, cls2)) != null) {
            return t2;
        }
        return (T) Origin.callThrowOne();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Object getValue(String str, Class cls, boolean z) {
        C1259150ilK.LJI(cls, str);
        if (!C1259150ilK.LIZJ && C1259150ilK.LIZIZ) {
            AbObjectInfo abObjectInfo = sInfo.get();
            try {
                abObjectInfo.key = str;
                abObjectInfo.type = cls;
                return Origin.call();
            } finally {
                abObjectInfo.key = null;
                abObjectInfo.type = null;
            }
        }
        return Origin.call();
    }
}
