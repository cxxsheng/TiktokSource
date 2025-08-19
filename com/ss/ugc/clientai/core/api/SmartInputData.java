package com.ss.ugc.clientai.core.api;

import X.C19956012vr;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public class SmartInputData {
    public static final C19956012vr LJIIIZ = new Object() { // from class: X.12vr
    };
    public String LIZ;
    public String LIZIZ;
    public boolean LIZJ;
    public Map<String, Object> LIZLLL;
    public Map<String, Object> LJ;
    public float[] LJFF;
    public byte[] LJI;
    public Object LJII;
    public final int LJIIIIZZ;

    public SmartInputData() {
        this(0, 1, null);
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final Map<String, Object> LIZJ() {
        return this.LJ;
    }

    public final Map<String, Object> LIZLLL() {
        Map<String, Object> map = this.LIZLLL;
        if (map != null) {
            return map;
        }
        HashMap map2 = new HashMap(this.LJIIIIZZ);
        this.LIZLLL = map2;
        return map2;
    }

    public final Map<String, Object> importantMap() {
        Map<String, Object> map = this.LJ;
        if (map != null) {
            return map;
        }
        HashMap map2 = new HashMap();
        this.LJ = map2;
        return map2;
    }

    public final String toString() {
        int size;
        Integer numValueOf;
        Integer numValueOf2;
        StringBuilder sb = new StringBuilder("{");
        if (this.LIZ != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("runKey:");
            sb2.append(this.LIZ);
            sb.append(StringBuilderCache.release(sb2));
        }
        if (this.LIZIZ != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(", enterType:");
            sb3.append(this.LIZIZ);
            sb3.append('}');
            sb.append(StringBuilderCache.release(sb3));
        }
        String simpleName = null;
        if (this.LJFF != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(", inputFloatArray.size:");
            float[] fArr = this.LJFF;
            if (fArr != null) {
                numValueOf2 = Integer.valueOf(fArr.length);
            } else {
                numValueOf2 = null;
            }
            sb4.append(numValueOf2);
            sb.append(StringBuilderCache.release(sb4));
        }
        if (this.LJI != null) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(", inputByteArray.size:");
            byte[] bArr = this.LJI;
            if (bArr != null) {
                numValueOf = Integer.valueOf(bArr.length);
            } else {
                numValueOf = null;
            }
            sb5.append(numValueOf);
            sb.append(StringBuilderCache.release(sb5));
        }
        if (this.LJII != null) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(", inputExtObj:");
            Object obj = this.LJII;
            if (obj != null) {
                simpleName = obj.getClass().getSimpleName();
            }
            sb6.append(simpleName);
            sb.append(StringBuilderCache.release(sb6));
        }
        int size2 = 0;
        if (this.LJ != null) {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(", importantExtFeaturesMap:");
            Map<String, Object> map = this.LJ;
            if (map != null) {
                size = ((HashMap) map).size();
            } else {
                size = 0;
            }
            sb7.append(size);
            sb7.append('-');
            sb7.append(this.LJ);
            sb.append(StringBuilderCache.release(sb7));
        }
        if (this.LIZLLL != null) {
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(", inputFeaturesMap:");
            Map<String, Object> map2 = this.LIZLLL;
            if (map2 != null) {
                size2 = map2.size();
            }
            sb8.append(size2);
            sb8.append('-');
            sb8.append(this.LIZLLL);
            sb.append(StringBuilderCache.release(sb8));
        }
        sb.append("}");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return string;
    }

    public final Object LIZ(String key) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, Object> map = this.LJ;
        if (map != null && (obj2 = ((HashMap) map).get(key)) != null) {
            return obj2;
        }
        Map<String, Object> map2 = this.LIZLLL;
        if (map2 != null && (obj = map2.get(key)) != null) {
            return obj;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJ(SmartInputData smartInputData) {
        String str;
        byte[] bArr;
        float[] fArr;
        String str2;
        Object obj;
        Object value;
        Object value2;
        if (smartInputData != null) {
            Map<String, Object> map = smartInputData.LJ;
            if (map != null) {
                HashMap map2 = (HashMap) map;
                if (!map2.isEmpty()) {
                    Map<String, Object> mapImportantMap = importantMap();
                    for (Map.Entry entry : map2.entrySet()) {
                        if (mapImportantMap.get(entry.getKey()) == null && (value2 = entry.getValue()) != null) {
                            mapImportantMap.put(entry.getKey(), value2);
                        }
                    }
                }
            }
            Map<String, Object> map3 = smartInputData.LIZLLL;
            if (map3 != null && (!map3.isEmpty())) {
                Map<String, Object> mapLIZLLL = LIZLLL();
                for (Map.Entry<String, Object> entry2 : map3.entrySet()) {
                    if (mapLIZLLL.get(entry2.getKey()) == null && (value = entry2.getValue()) != null) {
                        mapLIZLLL.put(entry2.getKey(), value);
                    }
                }
            }
            if (this.LJII == null && (obj = smartInputData.LJII) != null) {
                this.LJII = obj;
            }
            if (this.LIZIZ == null && (str2 = smartInputData.LIZIZ) != null) {
                this.LIZIZ = str2;
            }
            if (this.LJFF == null && (fArr = smartInputData.LJFF) != null) {
                this.LJFF = fArr;
            }
            if (this.LJI == null && (bArr = smartInputData.LJI) != null) {
                this.LJI = bArr;
            }
            if (this.LIZ == null && (str = smartInputData.LIZ) != null) {
                this.LIZ = str;
            }
        }
    }

    public final void putFeature(String key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj == null) {
            Map<String, Object> map = this.LJ;
            if (map != null) {
                ((HashMap) map).remove(key);
            }
            Map<String, Object> map2 = this.LIZLLL;
            if (map2 != null) {
                map2.remove(key);
                return;
            }
            return;
        }
        Map<String, Object> map3 = this.LJ;
        if (map3 != null) {
            ((HashMap) map3).put(key, obj);
            return;
        }
        Map<String, Object> map4 = this.LIZLLL;
        if (map4 != null) {
            map4.put(key, obj);
        } else {
            importantMap().put(key, obj);
        }
    }

    public SmartInputData(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this.LJIIIIZZ = (i2 & 1) != 0 ? 128 : i;
    }
}
