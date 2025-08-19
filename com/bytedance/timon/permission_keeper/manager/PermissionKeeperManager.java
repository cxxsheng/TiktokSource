package com.bytedance.timon.permission_keeper.manager;

import X.C06R4;
import X.C0WGI;
import X.C1244540iNl;
import X.C832920Wf9;
import X.C832930WfA;
import X.C832980WfF;
import X.InterfaceC832960WfD;
import X.InterfaceC832970WfE;
import android.app.Dialog;
import android.content.Context;
import com.bytedance.timon.permission_keeper.dialog.PermissionKeeperRequestDialog;
import com.bytedance.timon.permission_keeper.scene_store.SceneStore;
import com.bytedance.timon.permission_keeper.timon_system.PermissionStatusSystem;
import com.bytedance.timon_monitor_api.IMonitorDynamicBusiness;
import com.bytedance.timon_monitor_dynamic.MonitorDynamicBusiness;
import com.bytedance.timon_monitor_impl.MonitorBusinessServiceImpl;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS90S0110000_20;
import kotlin.jvm.internal.ALambdaS9S0120000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PermissionKeeperManager {
    public static boolean LIZ = true;
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;
    public static final Set<InterfaceC832960WfD> LJFF;
    public static final ArrayList<InterfaceC832970WfE> LJI;
    public static int LJII;
    public static Function0<String> LJIIIIZZ;
    public static Function0<String> LJIIIZ;
    public static C832930WfA LJIIJ;
    public static Map<String, String> LJIIJJI;
    public static Map<String, String> LJIIL;
    public static final Function5<? super Context, ? super String, ? super String[], ? super String, ? super C06R4, ? extends Dialog> LJIILIIL;
    public static final ArrayList<Function2<String[], Integer, Unit>> LJIILJJIL;

    static {
        Set<InterfaceC832960WfD> setSynchronizedSet = Collections.synchronizedSet(new LinkedHashSet());
        Intrinsics.checkExpressionValueIsNotNull(setSynchronizedSet, "Collections.synchronizedSet(mutableSetOf())");
        LJFF = setSynchronizedSet;
        LJI = new ArrayList<>();
        LJIIIIZZ = AFLambdaS318S0000000_20.get$arr$(146);
        LJIIIZ = AFLambdaS318S0000000_20.get$arr$(145);
        LJIIJJI = MapsKt__MapsKt.emptyMap();
        LJIIL = MapsKt__MapsKt.emptyMap();
        LJIILIIL = (PermissionKeeperManager$sceneDialogGenerator$1) new Function5<Context, String, String[], String, C06R4, PermissionKeeperRequestDialog>() { // from class: com.bytedance.timon.permission_keeper.manager.PermissionKeeperManager$sceneDialogGenerator$1
            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ PermissionKeeperRequestDialog invoke(Context context, String str, String[] strArr, String str2, C06R4 c06r4) {
                return new PermissionKeeperRequestDialog(context, str, strArr, str2, c06r4);
            }
        };
        LJIILJJIL = new ArrayList<>();
    }

    public static void LIZJ(int i, String[] strArr) {
        ArrayList<Function2<String[], Integer, Unit>> arrayList = LJIILJJIL;
        synchronized (arrayList) {
            Iterator<Function2<String[], Integer, Unit>> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().invoke(strArr, Integer.valueOf(i));
            }
        }
    }

    public static void LIZIZ(int i, String[] strArr, int[] iArr) {
        Iterator<InterfaceC832960WfD> it = LJFF.iterator();
        while (it.hasNext()) {
            InterfaceC832960WfD next = it.next();
            if (next.LIZ(i)) {
                it.remove();
                next.LIZJ(strArr, iArr);
            }
        }
    }

    public static void LIZ(Context context, boolean z, boolean z2) {
        IMonitorDynamicBusiness iMonitorDynamicBusinessLIZ;
        LIZLLL = true;
        LJ = z;
        MonitorBusinessServiceImpl.LIZ().LJJJ(new ALambdaS9S0120000_20(z, z2, context, 3));
        if (C1244540iNl.LIZ) {
            if (C832980WfF.LIZ) {
                MonitorBusinessServiceImpl.LIZ().LJJJI(new PermissionStatusSystem(z), false);
            } else if (z) {
                MonitorBusinessServiceImpl.LIZ().LJJJI(new PermissionStatusSystem(true), false);
            }
        }
        C832930WfA c832930WfA = LJIIJ;
        if (c832930WfA != null && c832930WfA.LJII() && (iMonitorDynamicBusinessLIZ = MonitorDynamicBusiness.LIZ()) != null) {
            iMonitorDynamicBusinessLIZ.LJFF(new ALambdaS90S0110000_20(z, context, 1));
        }
    }

    public static void LIZLLL(int i, String str, String str2, String str3) {
        ArrayList<InterfaceC832970WfE> arrayList = LJI;
        synchronized (arrayList) {
            Iterator<InterfaceC832970WfE> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().LIZ(str, str2, str3);
            }
        }
    }

    public static void LJ(String str, String str2, boolean z, boolean z2) {
        int i;
        C832930WfA c832930WfA;
        List<C832920Wf9> listLJIIIZ;
        Object next;
        List<String> listListOf = CollectionsKt__CollectionsJVMKt.listOf(str2);
        if (z2) {
            Iterator<T> it = C0WGI.LJ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((List) next).contains(str2)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            listListOf = (List) next;
            if (listListOf == null) {
                listListOf = CollectionsKt__CollectionsJVMKt.listOf(str2);
            }
        }
        for (String str3 : listListOf) {
            SceneStore sceneStore = SceneStore.LIZIZ;
            if (z) {
                i = 0;
            } else {
                i = -1;
            }
            sceneStore.LIZJ(i, str, str3);
            if (z && (c832930WfA = LJIIJ) != null && (listLJIIIZ = c832930WfA.LJIIIZ()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listLJIIIZ) {
                    if (Intrinsics.areEqual(((C832920Wf9) obj).LJ(), str)) {
                        arrayList.add(obj);
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    SceneStore.LIZIZ.LIZJ(0, ((C832920Wf9) it2.next()).LIZIZ(), str3);
                }
            }
        }
    }
}
