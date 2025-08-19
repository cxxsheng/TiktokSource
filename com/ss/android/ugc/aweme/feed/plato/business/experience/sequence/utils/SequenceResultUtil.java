package com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.utils;

import X.C03TP;
import X.C1020003s3;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.SequenceTabMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class SequenceResultUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(445));

    public static JSONObject LIZ(C03TP c03tp, Set set) throws JSONException {
        String str;
        Map<String, Object> mapLIZJ = c03tp.LIZJ();
        JSONObject jSONObject = new JSONObject();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            Function1 function1 = (Function1) ((Map) LIZ.getValue()).get(str2);
            if (function1 != null) {
                Object objInvoke = function1.invoke(c03tp);
                if (objInvoke != null && (!(objInvoke instanceof String) || ((CharSequence) objInvoke).length() > 0)) {
                    jSONObject.put(str2, objInvoke);
                }
            } else if (mapLIZJ.keySet().contains(str2)) {
                Object obj = mapLIZJ.get(str2);
                if (C1020003s3.LIZ(str2, "biz") && (str = (String) ((Map) SequenceTabMap.LIZIZ.getValue()).get(obj)) != null) {
                    obj = str;
                } else if (obj == null) {
                }
                if (!(obj instanceof String) || ((CharSequence) obj).length() > 0) {
                    jSONObject.put(str2, obj);
                }
            }
        }
        return jSONObject;
    }

    public static JSONArray LIZIZ(List info, Set set) {
        boolean z;
        Intrinsics.checkNotNullParameter(info, "info");
        if (!info.isEmpty()) {
            if (set != null && !set.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                try {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = info.iterator();
                    while (it.hasNext()) {
                        C03TP c03tp = (C03TP) it.next();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put(c03tp.LJ(), LIZ(c03tp, set));
                        arrayList.add(linkedHashMap);
                    }
                    return new JSONArray((Collection) arrayList);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.exp2.seq.ut.seq3", "gfeaseq", "java/lang/Throwable", ProfileManager.VERSION);
                    return null;
                }
            }
            return null;
        }
        return null;
    }
}
