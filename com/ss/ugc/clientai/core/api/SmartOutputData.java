package com.ss.ugc.clientai.core.api;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class SmartOutputData {
    public String LIZ;
    public Map<String, Float> LIZIZ;
    public Float LIZJ;
    public Map<String, Object> LIZLLL;
    public int LJ;

    public SmartOutputData() {
        this((Object) null);
    }

    public final int getErrorCode() {
        return this.LJ;
    }

    public final String getLabel() {
        return this.LIZ;
    }

    public final Float getValue() {
        return this.LIZJ;
    }

    public final boolean success() {
        if (this.LJ == 0) {
            return true;
        }
        return false;
    }

    public final Float LIZ() {
        Map<String, Float> map;
        String str = this.LIZ;
        if (str == null || (map = this.LIZIZ) == null) {
            return null;
        }
        return map.get(str);
    }

    public final Map<String, Object> LIZJ() {
        Map<String, Object> map = this.LIZLLL;
        if (map != null) {
            return map;
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.LIZLLL = concurrentHashMap;
        return concurrentHashMap;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("{success:");
        sb2.append(success());
        sb2.append(", errorCode:");
        sb2.append(this.LJ);
        sb.append(StringBuilderCache.release(sb2));
        if (this.LIZ != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(", label:");
            sb3.append(this.LIZ);
            sb.append(StringBuilderCache.release(sb3));
        }
        if (this.LIZIZ != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(", scoreMap=");
            sb4.append(this.LIZIZ);
            sb.append(StringBuilderCache.release(sb4));
        }
        if (this.LIZJ != null) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(", value=");
            sb5.append(this.LIZJ);
            sb.append(StringBuilderCache.release(sb5));
        }
        if (this.LIZLLL != null) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(", extOutMap=");
            sb6.append(this.LIZLLL);
            sb.append(StringBuilderCache.release(sb6));
        }
        sb.append("}");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return string;
    }

    public /* synthetic */ SmartOutputData(Object obj) {
        this(-999);
    }

    public final Object getExtData(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, Object> map = this.LIZLLL;
        if (map != null) {
            return map.get(key);
        }
        return null;
    }

    public SmartOutputData(int i) {
        this.LJ = i;
    }

    public final SmartOutputData LJI(String taskName) {
        Object obj;
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Map<String, Object> map = this.LIZLLL;
        Object obj2 = null;
        if (map != null) {
            obj = map.get(taskName);
        } else {
            obj = null;
        }
        if (obj instanceof SmartOutputData) {
            obj2 = obj;
        }
        return (SmartOutputData) obj2;
    }

    public final ArrayList<SmartOutputData> LJ(String groupName) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Map<String, Object> map = this.LIZLLL;
        if (map == null) {
            return null;
        }
        Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
        ArrayList<SmartOutputData> arrayList = null;
        while (it.hasNext()) {
            Object value = it.next().getValue();
            if (!(value instanceof SmartOutputData)) {
                value = null;
            }
            SmartOutputData smartOutputData = (SmartOutputData) value;
            if (smartOutputData != null) {
                Object extData = smartOutputData.getExtData("group");
                if (!(extData instanceof String)) {
                    extData = null;
                }
                if (TextUtils.equals(groupName, (String) extData)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    arrayList.add(smartOutputData);
                }
            }
        }
        return arrayList;
    }

    public final void LIZIZ(JSONObject jSONObject) {
        if (jSONObject != null) {
            Object objOpt = jSONObject.opt("label");
            if (objOpt instanceof String) {
                this.LIZ = (String) objOpt;
            }
            Object objOpt2 = jSONObject.opt("score_map");
            if (objOpt2 instanceof JSONObject) {
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                JSONObject jSONObject2 = (JSONObject) objOpt2;
                Iterator<String> itKeys = jSONObject2.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "scoreMapTmp.keys()");
                while (itKeys.hasNext()) {
                    String key = itKeys.next();
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    concurrentHashMap.put(key, Float.valueOf((float) jSONObject2.optDouble(key, 0.0d)));
                }
                this.LIZIZ = concurrentHashMap;
            }
            Object objOpt3 = jSONObject.opt("value");
            if (objOpt3 instanceof Number) {
                this.LIZJ = Float.valueOf(((Number) objOpt3).floatValue());
            }
            Object objOpt4 = jSONObject.opt("result");
            if (objOpt4 instanceof Number) {
                this.LIZJ = Float.valueOf(((Number) objOpt4).floatValue());
            }
            Object objOpt5 = jSONObject.opt("binaryValue");
            if (objOpt5 instanceof Number) {
                this.LIZJ = Float.valueOf(((Number) objOpt5).floatValue());
            }
            Map<String, Object> mapLIZJ = LIZJ();
            Iterator<String> itKeys2 = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys2, "outputs.keys()");
            while (itKeys2.hasNext()) {
                String key2 = itKeys2.next();
                Intrinsics.checkNotNullExpressionValue(key2, "key");
                mapLIZJ.put(key2, jSONObject.opt(key2));
            }
            this.LJ = 0;
            return;
        }
        this.LJ = -5;
    }

    public final void LIZLLL(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj != null) {
            LIZJ().put(key, obj);
            return;
        }
        Map<String, Object> map = this.LIZLLL;
        if (map == null) {
            return;
        }
        map.remove(key);
    }

    public final SmartOutputData LJFF(String groupName, String target) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(target, "target");
        ArrayList<SmartOutputData> arrayListLJ = LJ(groupName);
        if (arrayListLJ != null) {
            Iterator<SmartOutputData> it = arrayListLJ.iterator();
            while (it.hasNext()) {
                SmartOutputData next = it.next();
                Object extData = next.getExtData("target");
                if (!(extData instanceof String)) {
                    extData = null;
                }
                if (TextUtils.equals(target, (String) extData)) {
                    return next;
                }
            }
        }
        return null;
    }
}
