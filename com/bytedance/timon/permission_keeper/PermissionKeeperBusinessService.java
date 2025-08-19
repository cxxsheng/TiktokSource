package com.bytedance.timon.permission_keeper;

import X.C0WGI;
import X.C0WGJ;
import X.C824490WFw;
import X.C832920Wf9;
import X.C832930WfA;
import X.C852000XNr;
import X.InterfaceC832970WfE;
import android.app.Application;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.permission_keeper.manager.PermissionKeeperManager;
import com.bytedance.timon.permission_keeper.scene_store.SceneStore;
import com.bytedance.timon.permission_keeper.utils.PermissionKeeperUtil;
import com.bytedance.timonbase.TMEnv;
import com.ss.android.ugc.MonsterSingleTon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PermissionKeeperBusinessService implements IPermissionKeeperBusinessService {
    public static volatile PermissionKeeperBusinessService LIZ;

    public static PermissionKeeperBusinessService LJIIJJI() {
        if (LIZ == null) {
            synchronized (PermissionKeeperBusinessService.class) {
                if (LIZ == null) {
                    LIZ = new PermissionKeeperBusinessService();
                }
            }
        }
        return LIZ;
    }

    public static IPermissionKeeperBusinessService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPermissionKeeperBusinessService.class, false);
        if (serviceFromMap != null) {
            return (IPermissionKeeperBusinessService) serviceFromMap;
        }
        return LJIIJJI();
    }

    @Override // com.bytedance.timon.permission_keeper.IPermissionKeeperBusinessService
    public final boolean isEnable() {
        C832930WfA c832930WfA;
        boolean z = PermissionKeeperManager.LIZ;
        C832930WfA c832930WfA2 = PermissionKeeperManager.LJIIJ;
        if (c832930WfA2 != null && c832930WfA2.LIZJ() && (c832930WfA = PermissionKeeperManager.LJIIJ) != null && c832930WfA.LJIIIIZZ()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.timon.permission_keeper.IPermissionKeeperBusinessService
    public final Intent LIZIZ() {
        try {
            if (!PermissionKeeperManager.LJ) {
                return null;
            }
            Intent intent = new Intent(TMEnv.LJ, (Class<?>) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.setting.ui.TimonScenePermissionManageActivity"));
            intent.putExtra("scene_id", LJI(null));
            intent.putExtra("permission_type", "android.permission.ACCESS_FINE_LOCATION");
            return intent;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.tim.permission_keeper.PermissionKeeperBusinessService", "getScenePermissionPageIntent", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.bytedance.timon.permission_keeper.IPermissionKeeperBusinessService
    public final List<C824490WFw> LJIILL() {
        List<C832920Wf9> listLJIIIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C832930WfA c832930WfA = PermissionKeeperManager.LJIIJ;
        if (c832930WfA != null && (listLJIIIZ = c832930WfA.LJIIIZ()) != null) {
            for (C832920Wf9 c832920Wf9 : listLJIIIZ) {
                for (String str : c832920Wf9.LIZ().keySet()) {
                    int iLIZ = SceneStore.LIZIZ.LIZ(c832920Wf9.LIZIZ(), str);
                    if (LJJIIJZLJL(str) != iLIZ) {
                        iLIZ = -1;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(c832920Wf9.LIZIZ());
                    sb.append(str);
                    linkedHashMap.put(StringBuilderCache.release(sb), new C824490WFw(c832920Wf9.LIZIZ(), c832920Wf9.LJFF(), str, iLIZ));
                }
            }
        }
        return CollectionsKt___CollectionsKt.toList(linkedHashMap.values());
    }

    @Override // com.bytedance.timon.permission_keeper.IPermissionKeeperBusinessService
    public final List<C824490WFw> LJIIZILJ() {
        List<C832920Wf9> listLJIIIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean z = PermissionKeeperManager.LIZ;
        C832930WfA c832930WfA = PermissionKeeperManager.LJIIJ;
        if (c832930WfA != null && (listLJIIIZ = c832930WfA.LJIIIZ()) != null) {
            for (C832920Wf9 c832920Wf9 : listLJIIIZ) {
                for (String str : c832920Wf9.LIZ().keySet()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(c832920Wf9.LIZIZ());
                    sb.append(str);
                    linkedHashMap.put(StringBuilderCache.release(sb), new C824490WFw(c832920Wf9.LIZIZ(), c832920Wf9.LJFF(), str, SceneStore.LIZIZ.LIZ(c832920Wf9.LIZIZ(), str)));
                }
            }
        }
        return CollectionsKt___CollectionsKt.toList(linkedHashMap.values());
    }

    @Override // com.bytedance.timon.permission_keeper.IPermissionKeeperBusinessService
    public final void LJIIIZ(Function0<String> function0) {
        PermissionKeeperManager.LJIIIZ = function0;
    }

    @Override // com.bytedance.timon.permission_keeper.IPermissionKeeperBusinessService
    public final void LJJIJIIJI(Function0<String> function0) {
        PermissionKeeperManager.LJIIIIZZ = function0;
    }

    @Override // com.bytedance.timon.permission_keeper.IPermissionKeeperBusinessService
    public final String LJI(String str) {
        return PermissionKeeperUtil.LIZ(str);
    }

    @Override // com.bytedance.timon.permission_keeper.IPermissionKeeperBusinessService
    public final void LJIJJ(C852000XNr c852000XNr) {
        ArrayList<InterfaceC832970WfE> arrayList = PermissionKeeperManager.LJI;
        synchronized (arrayList) {
            arrayList.add(c852000XNr);
        }
    }

    @Override // com.bytedance.timon.permission_keeper.IPermissionKeeperBusinessService
    public final int LJIIIIZZ(String str) {
        boolean z;
        boolean z2 = true;
        if (SceneStore.LIZIZ.LIZ(str, "android.permission.ACCESS_FINE_LOCATION") == 0) {
            z = true;
        } else {
            z = false;
        }
        if (LJJIIJZLJL("android.permission.ACCESS_FINE_LOCATION") != 0) {
            z2 = false;
        }
        if (z && z2) {
            return 0;
        }
        return -1;
    }

    @Override // com.bytedance.timon.permission_keeper.IPermissionKeeperBusinessService
    public final int LJJIIJZLJL(String str) {
        boolean z = TMEnv.LIZ;
        if (TMEnv.LJ == null) {
            return -1;
        }
        String str2 = C0WGJ.LIZ;
        Application application = TMEnv.LJ;
        if (application == null) {
            Intrinsics.throwNpe();
        }
        return application.checkSelfPermission(str);
    }

    @Override // com.bytedance.timon.permission_keeper.IPermissionKeeperBusinessService
    public final void LJJIJ(String str) {
        Object next;
        Iterator<T> it = C0WGI.LJ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((List) next).contains("android.permission.ACCESS_FINE_LOCATION")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        List listListOf = (List) next;
        if (listListOf == null) {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf("android.permission.ACCESS_FINE_LOCATION");
        }
        Iterator it2 = listListOf.iterator();
        while (it2.hasNext()) {
            SceneStore.LIZIZ.LIZJ(0, str, (String) it2.next());
        }
    }

    @Override // com.bytedance.timon.permission_keeper.IPermissionKeeperBusinessService
    public final int LJJIZ(String str, String str2) {
        return SceneStore.LIZIZ.LIZ(str, str2);
    }
}
