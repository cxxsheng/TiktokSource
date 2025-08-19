package com.bytedance.android.livesdkapi.paramtransfer.produce;

import android.os.Bundle;
import com.bytedance.android.livesdkapi.depend.model.live.MetricTrackerData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.paramtransfer.utils.RoomParamTransferUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class BaseRoomParamsProducer {
    public final Object LIZ;
    public JSONObject LIZIZ = RoomParamTransferUtils.INSTANCE.createJSONObject("{\"click\":{},\"common\":{},\"first_show\":{}}", "", null);
    public final LinkedList<MetricTrackerData> LIZJ = new LinkedList<>();
    public final HashSet<Object> LIZLLL = new HashSet<>();
    public Bundle LJ;

    public String LIZJ() {
        return "";
    }

    public Room LIZLLL() {
        return null;
    }

    public void LJ() {
    }

    public void LJFF() {
    }

    public void LJI() {
    }

    public void LJII() {
    }

    public void LJIIIIZZ() {
    }

    public void LJIIIZ() {
    }

    public void LJIIJ() {
    }

    public void LJIIJJI() {
    }

    public void LJIIL() {
    }

    public BaseRoomParamsProducer(Object obj) {
        this.LIZ = obj;
    }

    public final boolean LIZIZ(String str) {
        Enum r2;
        HashSet<Object> hashSet = this.LIZLLL;
        if (hashSet == null) {
            return false;
        }
        Iterator<Object> it = hashSet.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String strName = null;
            if ((next instanceof Enum) && (r2 = (Enum) next) != null) {
                strName = r2.name();
            }
            if (StringsKt__StringsJVMKt.equals(str, strName, true)) {
                return true;
            }
        }
        return false;
    }

    public final void LIZ(String parent, String key, String value) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        JSONObject jSONObject = this.LIZIZ;
        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject(parent)) != null) {
            jSONObjectOptJSONObject.put(key, value);
        }
    }
}
