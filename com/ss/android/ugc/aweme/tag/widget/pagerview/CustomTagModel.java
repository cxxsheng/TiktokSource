package com.ss.android.ugc.aweme.tag.widget.pagerview;

import X.C1381290lwK;
import X.C1396660mL7;
import X.C2268221DjV;
import X.C420420GTt;
import X.InterfaceC497690JWy;
import X.InterfaceC765020Tsv;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class CustomTagModel {
    public static HashMap<String, ArrayList<C1396660mL7>> LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;

    public static ArrayList LIZIZ() {
        ArrayList<C1396660mL7> arrayList;
        String strLIZ = LIZ();
        HashMap<String, ArrayList<C1396660mL7>> map = LIZ;
        if (map == null || (arrayList = map.get(strLIZ)) == null) {
            arrayList = new ArrayList<>();
            HashMap<String, ArrayList<C1396660mL7>> map2 = LIZ;
            if (map2 != null) {
                map2.put(strLIZ, arrayList);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZ() {
        boolean zIsLogin;
        T currentUserID;
        InterfaceC497690JWy accountService;
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        C420420GTt c420420GTt = new C420420GTt(zIsLogin);
        T t2 = 0;
        if (zIsLogin) {
            currentUserID = ((InterfaceC497690JWy) LIZJ.getValue()).getCurrentUserID();
        } else {
            currentUserID = 0;
        }
        c420420GTt.LIZIZ = currentUserID;
        if (!zIsLogin) {
            t2 = "VISITOR_USER";
        }
        c420420GTt.LIZJ = t2;
        Object objLIZ = c420420GTt.LIZ();
        Intrinsics.checkNotNull(objLIZ);
        return (String) objLIZ;
    }

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(559));
        LIZIZ = lazy;
        String string = C1381290lwK.LIZ.getString("key_custom_tag_history", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (string.length() == 0) {
            LIZ = new HashMap<>();
            ArrayList<C1396660mL7> arrayList = new ArrayList<>();
            HashMap<String, ArrayList<C1396660mL7>> map = LIZ;
            if (map != null) {
                map.put("VISITOR_USER", arrayList);
            }
        } else {
            LIZ = (HashMap) GsonProtectorUtils.fromJson((Gson) lazy.getValue(), string, new TypeToken<HashMap<String, ArrayList<C1396660mL7>>>() { // from class: X.0lwJ
            }.getType());
        }
        HashMap<String, ArrayList<C1396660mL7>> map2 = LIZ;
        if (map2 == null) {
            map2 = new HashMap<>();
        }
        LIZ = map2;
        new MutableLiveData();
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(558));
    }

    public static void LIZJ(ArrayList historyList) {
        Intrinsics.checkNotNullParameter(historyList, "historyList");
        String strLIZ = LIZ();
        HashMap<String, ArrayList<C1396660mL7>> map = LIZ;
        if (map != null) {
            map.put(strLIZ, historyList);
        }
        String json = GsonProtectorUtils.toJson((Gson) LIZIZ.getValue(), LIZ);
        Keva keva = C1381290lwK.LIZ;
        Intrinsics.checkNotNull(json);
        Intrinsics.checkNotNullParameter(json, "json");
        C1381290lwK.LIZ.storeString("key_custom_tag_history", json);
    }
}
