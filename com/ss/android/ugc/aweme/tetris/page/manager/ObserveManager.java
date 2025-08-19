package com.ss.android.ugc.aweme.tetris.page.manager;

import X.C1016980cSj;
import X.C1016990cSk;
import X.C1AK8;
import X.C1AKA;
import X.C2209401BSl;
import X.C2209441BSp;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.ImTabChangeOptExp;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class ObserveManager {
    public static final /* synthetic */ int LIZJ = 0;
    public final Map<String, C1AK8<C1016980cSj>> LIZ = new LinkedHashMap();
    public final Map<String, C1AK8<C1016990cSk>> LIZIZ = new LinkedHashMap();

    public final void LIZIZ(LifecycleOwner lifecycleOwner, Observer<C1016980cSj> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.LIZ;
        Object c2209441BSp = linkedHashMap.get("_key_global_livedata");
        if (c2209441BSp == null) {
            c2209441BSp = new C2209441BSp();
            linkedHashMap.put("_key_global_livedata", c2209441BSp);
        }
        LiveData liveData = (LiveData) c2209441BSp;
        if (lifecycleOwner == null) {
            liveData.observeForever(observer);
        } else {
            liveData.observe(lifecycleOwner, observer);
        }
    }

    public final void LJ(String str, Observer<C1016980cSj> observer) {
        String str2;
        Intrinsics.checkNotNullParameter(observer, "observer");
        Map<String, C1AK8<C1016980cSj>> map = this.LIZ;
        if (str == null) {
            str2 = "_key_global_livedata";
        } else {
            str2 = str;
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object c2209441BSp = linkedHashMap.get(str2);
        if (c2209441BSp == null) {
            c2209441BSp = new C2209441BSp();
            linkedHashMap.put(str2, c2209441BSp);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeNodeSwitchObserver, parentNode: ");
        sb.append(str);
        sb.append(" observer:");
        sb.append(observer);
        C1AKA.LIZ("Tetris-ObserveManager", StringBuilderCache.release(sb));
        ((LiveData) c2209441BSp).removeObserver(observer);
    }

    public final void LIZJ(LifecycleOwner lifecycleOwner, Observer observer, String parentNode) {
        Intrinsics.checkNotNullParameter(parentNode, "parentNode");
        Intrinsics.checkNotNullParameter(observer, "observer");
        LIZLLL(lifecycleOwner, observer, parentNode, true);
    }

    public final void LIZLLL(LifecycleOwner lifecycleOwner, Observer observer, String parentNode, boolean z) {
        Intrinsics.checkNotNullParameter(parentNode, "parentNode");
        Intrinsics.checkNotNullParameter(observer, "observer");
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.LIZ;
        Object c2209441BSp = linkedHashMap.get(parentNode);
        if (c2209441BSp == null) {
            c2209441BSp = new C2209441BSp();
            linkedHashMap.put(parentNode, c2209441BSp);
        }
        C1AK8 c1ak8 = (C1AK8) c2209441BSp;
        if (lifecycleOwner == null) {
            c1ak8.observeForever(observer, z);
        } else {
            c1ak8.observe(lifecycleOwner, observer, z);
        }
    }

    public final void LIZ(C2209401BSl c2209401BSl, C2209401BSl c2209401BSl2, C2209401BSl to, Bundle bundle) {
        String strLIZJ;
        String strLIZJ2;
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(to, "to");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyNodeSwitch this:");
        sb.append(this);
        sb.append(", parentNode: ");
        String str4 = null;
        if (c2209401BSl != null) {
            strLIZJ = c2209401BSl.LIZJ();
        } else {
            strLIZJ = null;
        }
        sb.append(strLIZJ);
        sb.append(", fromNode: ");
        if (c2209401BSl2 != null) {
            strLIZJ2 = c2209401BSl2.LIZJ();
        } else {
            strLIZJ2 = null;
        }
        sb.append(strLIZJ2);
        sb.append(", toNode: ");
        sb.append(to.LIZJ());
        sb.append(", args: ");
        sb.append(bundle);
        C1AKA.LIZ("Tetris-ObserveManager", StringBuilderCache.release(sb));
        if (c2209401BSl2 != null) {
            str4 = c2209401BSl2.LIZ;
        }
        C1016980cSj c1016980cSj = new C1016980cSj(str4, to.LIZ, bundle);
        boolean z = true;
        if (((Number) ImTabChangeOptExp.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        String str5 = "";
        if (z) {
            if (Intrinsics.areEqual(to.LIZ, "NOTIFICATION")) {
                Object obj = ((LinkedHashMap) this.LIZ).get("_key_global_livedata");
                ObjectExtKt.doIfNull(obj, new ALambdaS877S0100000_46(c1016980cSj, 986));
                LiveData liveData = (LiveData) obj;
                if (liveData != null) {
                    liveData.postValue(c1016980cSj);
                }
                Map<String, C1AK8<C1016980cSj>> map = this.LIZ;
                if (c2209401BSl != null && (str3 = c2209401BSl.LIZ) != null) {
                    str5 = str3;
                }
                Object obj2 = ((LinkedHashMap) map).get(str5);
                ObjectExtKt.doIfNull(obj2, new ALambdaS571S0200000_46(c2209401BSl, c1016980cSj, 95));
                LiveData liveData2 = (LiveData) obj2;
                if (liveData2 != null) {
                    liveData2.postValue(c1016980cSj);
                    return;
                }
                return;
            }
            Object obj3 = ((LinkedHashMap) this.LIZ).get("_key_global_livedata");
            ObjectExtKt.doIfNull(obj3, new ALambdaS877S0100000_46(c1016980cSj, 987));
            LiveData liveData3 = (LiveData) obj3;
            if (liveData3 != null) {
                liveData3.setValue(c1016980cSj);
            }
            Map<String, C1AK8<C1016980cSj>> map2 = this.LIZ;
            if (c2209401BSl != null && (str2 = c2209401BSl.LIZ) != null) {
                str5 = str2;
            }
            Object obj4 = ((LinkedHashMap) map2).get(str5);
            ObjectExtKt.doIfNull(obj4, new ALambdaS571S0200000_46(c2209401BSl, c1016980cSj, 96));
            LiveData liveData4 = (LiveData) obj4;
            if (liveData4 == null) {
                return;
            }
            liveData4.setValue(c1016980cSj);
            return;
        }
        Object obj5 = ((LinkedHashMap) this.LIZ).get("_key_global_livedata");
        ObjectExtKt.doIfNull(obj5, new ALambdaS877S0100000_46(c1016980cSj, 988));
        LiveData liveData5 = (LiveData) obj5;
        if (liveData5 != null) {
            liveData5.setValue(c1016980cSj);
        }
        Map<String, C1AK8<C1016980cSj>> map3 = this.LIZ;
        if (c2209401BSl != null && (str = c2209401BSl.LIZ) != null) {
            str5 = str;
        }
        Object obj6 = ((LinkedHashMap) map3).get(str5);
        ObjectExtKt.doIfNull(obj6, new ALambdaS571S0200000_46(c2209401BSl, c1016980cSj, 97));
        LiveData liveData6 = (LiveData) obj6;
        if (liveData6 == null) {
            return;
        }
        liveData6.setValue(c1016980cSj);
    }
}
