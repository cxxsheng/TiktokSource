package com.ss.android.ugc.aweme.challenge.recommend;

import X.C18QV;
import X.C18QW;
import X.C2201991Azy;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class LocalHashTagProvider {
    public final String LIZ = "local_hash_tag_provider";
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(126));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(286));

    public final LinkedHashMap<String, List<C18QW>> LIZIZ() {
        return (LinkedHashMap) this.LIZJ.getValue();
    }

    public final void LIZJ() {
        try {
            Object objFromJson = ((Gson) this.LIZIZ.getValue()).fromJson(C2201991Azy.LJ().LIZJ(this.LIZ, ((Gson) this.LIZIZ.getValue()).toJson(MapsKt__MapsKt.emptyMap())), new TypeToken<LinkedHashMap<String, List<C18QW>>>() { // from class: X.18QX
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            Map map = (Map) objFromJson;
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry entry : map.entrySet()) {
                LIZIZ().put(entry.getKey(), entry.getValue());
                arrayList.add(Unit.INSTANCE);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.rec2.loc70", "reafsp", "java/lang/Exception", ProfileManager.VERSION);
            C2201991Azy.LJ().LJIIIIZZ(this.LIZ, GsonProtectorUtils.toJson((Gson) this.LIZIZ.getValue(), MapsKt__MapsKt.emptyMap()));
        }
    }

    public final List<C18QW> LIZ(C18QV params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String strLIZ = params.LIZ();
        if (LIZIZ().isEmpty()) {
            LIZJ();
        }
        List<C18QW> listEmptyList = LIZIZ().get(strLIZ);
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (params.LIZIZ() == null) {
            return listEmptyList;
        }
        ArrayList arrayList = new ArrayList();
        for (C18QW c18qw : listEmptyList) {
            if (Intrinsics.areEqual(params.LIZIZ(), Boolean.valueOf(c18qw.LIZIZ()))) {
                arrayList.add(c18qw);
            }
        }
        return arrayList;
    }

    public final void LIZLLL(String str, List<C18QW> list) {
        LIZIZ().put(str, list);
        C2201991Azy.LJ().LJIIIIZZ(this.LIZ, GsonProtectorUtils.toJson((Gson) this.LIZIZ.getValue(), LIZIZ()));
    }

    public final void LJ(C18QV params, C18QW data) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(data, "data");
        Boolean boolLIZIZ = params.LIZIZ();
        if (boolLIZIZ != null) {
            zBooleanValue = boolLIZIZ.booleanValue();
        } else {
            zBooleanValue = true;
        }
        data.LIZJ(zBooleanValue);
        String strLIZ = params.LIZ();
        if (strLIZ == null) {
            strLIZ = "";
        }
        List<C18QW> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) LIZ(new C18QV(params.LIZ(), null)));
        if (LIZIZ().keySet().contains(strLIZ)) {
            LIZIZ().remove(strLIZ);
        }
        Iterator<C18QW> it = mutableList.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(it.next().LIZ(), data.LIZ())) {
                it.remove();
            }
        }
        mutableList.add(0, data);
        LIZIZ().put(strLIZ, mutableList);
        LIZLLL(strLIZ, mutableList);
    }
}
