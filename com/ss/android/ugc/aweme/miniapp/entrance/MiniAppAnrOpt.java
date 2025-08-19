package com.ss.android.ugc.aweme.miniapp.entrance;

import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginExperiment;
import com.ss.android.ugc.aweme.miniapp_api.services.InitType;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.plugin.v2.service.PluginExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS411S0000000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class MiniAppAnrOpt {
    public static final MiniAppAnrOpt INSTANCE = new MiniAppAnrOpt();
    public static final List<BlockMiniGamePreloadEntity> LIZ = new ArrayList();
    public static volatile boolean LIZIZ;

    public static void LIZ() {
        ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).executeCPU(new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.entrance.MiniAppAnrOpt$anrRestore$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MiniAppAnrOpt.INSTANCE.getClass();
                MiniAppAnrOpt.LIZIZ = false;
                CollectionsKt__MutableCollectionsKt.removeAll((List) MiniAppAnrOpt.LIZ, (Function1) AFLambdaS411S0000000_51.get$arr$(97));
                MiniAppAnrOpt.LJI();
            }
        });
    }

    public static void LJI() {
        if (LIZIZ) {
            return;
        }
        IPluginExperiment.LIZ.getClass();
        PluginExperiment.LJIIJJI().LJIIJ();
        PluginExperiment.LJIIJJI().LJI();
        MiniAppServiceProxy.inst().getService().reportMicroGameLocalCache();
    }

    public static boolean LIZLLL(String str) {
        SchemaInfo schemaInfo;
        if (str == null || str.length() <= 0 || !LIZIZ || (schemaInfo = SchemaInfo.Companion.parse(str)) == null || !schemaInfo.isGame()) {
            return false;
        }
        ((ArrayList) LIZ).add(new BlockMiniGamePreloadEntity(null, null, 2, null, null, str, null));
        return true;
    }

    public static boolean LJ(ArrayList arrayList) {
        if (arrayList != null && (!arrayList.isEmpty()) && LIZIZ) {
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                SchemaInfo schemaInfo = SchemaInfo.Companion.parse((String) it.next());
                if (schemaInfo == null || !schemaInfo.isGame()) {
                    return false;
                }
                ((ArrayList) LIZ).add(new BlockMiniGamePreloadEntity(null, null, 2, null, null, null, arrayList));
                return true;
            }
        }
        return false;
    }

    public static boolean LIZIZ(InitType type, String from) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(from, "from");
        if (type != InitType.MINI_GAME || !LIZIZ) {
            return false;
        }
        Iterator it = ((ArrayList) LIZ).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((BlockMiniGamePreloadEntity) next).LIZ, from)) {
                if (next != null) {
                    return true;
                }
            }
        }
        ((ArrayList) LIZ).add(new BlockMiniGamePreloadEntity(from, null, 2, null, null, null, null));
        return true;
    }

    public static boolean LJFF(int i, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if ((i != 2 && i != 7) || !LIZIZ) {
            return false;
        }
        Iterator it = ((ArrayList) LIZ).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((BlockMiniGamePreloadEntity) next).LIZIZ, from)) {
                if (next != null) {
                    return true;
                }
            }
        }
        ((ArrayList) LIZ).add(new BlockMiniGamePreloadEntity(null, from, i, null, null, null, null));
        return true;
    }

    public static boolean LIZJ(int i, String str, Map map) {
        if ((i != 2 && i != 7) || !LIZIZ) {
            return false;
        }
        ((ArrayList) LIZ).add(new BlockMiniGamePreloadEntity(null, null, i, str, map, null, null));
        return true;
    }

    public static final class BlockMiniGamePreloadEntity {
        public final String LIZ;
        public final String LIZIZ;
        public final int LIZJ;
        public final String LIZLLL;
        public final Map<String, String> LJ;
        public final String LJFF;
        public final ArrayList<String> LJI;

        public BlockMiniGamePreloadEntity(String str, String str2, int i, String str3, Map<String, String> map, String str4, ArrayList<String> arrayList) {
            this.LIZ = str;
            this.LIZIZ = str2;
            this.LIZJ = i;
            this.LIZLLL = str3;
            this.LJ = map;
            this.LJFF = str4;
            this.LJI = arrayList;
        }
    }
}
