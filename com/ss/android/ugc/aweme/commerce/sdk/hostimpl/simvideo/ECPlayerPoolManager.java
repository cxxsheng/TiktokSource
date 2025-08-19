package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.simvideo;

import X.C01VX;
import X.C20180313qw;
import X.InterfaceC1662260tFV;
import com.bytedance.android.ec.sdk.helper.ECALogService;
import com.bytedance.android.shopping.api.video.IECVideoPlayerPoolManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class ECPlayerPoolManager implements IECVideoPlayerPoolManager {
    public static final ECPlayerPoolManager LIZ = new ECPlayerPoolManager();
    public static final ConcurrentHashMap<String, CopyOnWriteArrayList<C20180313qw>> LIZIZ = new ConcurrentHashMap<>();

    public static InterfaceC1662260tFV LIZIZ(String str) {
        ConcurrentHashMap<String, CopyOnWriteArrayList<C20180313qw>> concurrentHashMap = LIZIZ;
        CopyOnWriteArrayList<C20180313qw> copyOnWriteArrayList = concurrentHashMap.get(str);
        if (copyOnWriteArrayList == null) {
            ECALogService eCALogService = ECALogService.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("try findIdlePlayer, can't find queue, now create it: ");
            sb.append(str);
            eCALogService.logINFO("ECPlayerPoolManager", StringBuilderCache.release(sb));
            concurrentHashMap.put(str, new CopyOnWriteArrayList<>());
            return null;
        }
        if (copyOnWriteArrayList.size() == 0) {
            return null;
        }
        Iterator<C20180313qw> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            C20180313qw next = it.next();
            ECPlayerPoolManager eCPlayerPoolManager = LIZ;
            Intrinsics.checkNotNull(next);
            eCPlayerPoolManager.getClass();
            if (!next.LIZIZ && next.LIZ.getPlayState().getState() == 0) {
                next.LIZIZ = true;
                ECALogService eCALogService2 = ECALogService.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("findIdlePlayer, find idle player: ");
                sb2.append(str);
                sb2.append(", ");
                sb2.append(next.LIZ);
                eCALogService2.logINFO("ECPlayerPoolManager", StringBuilderCache.release(sb2));
                return next.LIZ;
            }
        }
        return null;
    }

    public static void LIZJ(String str) {
        CopyOnWriteArrayList<C20180313qw> copyOnWriteArrayList = LIZIZ.get(str);
        if (copyOnWriteArrayList == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<C20180313qw> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            C20180313qw next = it.next();
            C20180313qw c20180313qw = next;
            ECPlayerPoolManager eCPlayerPoolManager = LIZ;
            Intrinsics.checkNotNull(c20180313qw);
            eCPlayerPoolManager.getClass();
            if (c20180313qw.LIZ.LJII()) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C20180313qw c20180313qw2 = (C20180313qw) it2.next();
            c20180313qw2.LIZ.LJIIIZ(null);
            c20180313qw2.LIZ.release();
        }
        CollectionsKt__MutableCollectionsKt.removeAll((List) copyOnWriteArrayList, (Function1) AFLambdaS398S0000000_40.get$arr$(23));
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayerPoolManager
    public final void releaseSomeScene(String sceneName) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        CopyOnWriteArrayList<C20180313qw> copyOnWriteArrayList = LIZIZ.get(sceneName);
        if (copyOnWriteArrayList == null) {
            return;
        }
        Iterator<C20180313qw> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            C20180313qw next = it.next();
            InterfaceC1662260tFV interfaceC1662260tFV = next.LIZ;
            interfaceC1662260tFV.stop();
            if (ABManager.getInstance().getBooleanValue(true, "ec_player_listener_release_fix", 31744, false)) {
                interfaceC1662260tFV.LJIIIZ(null);
            }
            interfaceC1662260tFV.release();
            next.LIZIZ = false;
        }
        LIZIZ.remove(sceneName);
        ECALogService eCALogService = ECALogService.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("releaseSomeScene, ");
        sb.append(sceneName);
        eCALogService.logINFO("ECPlayerPoolManager", StringBuilderCache.release(sb));
    }

    public static InterfaceC1662260tFV LIZ(int i, String str) {
        CopyOnWriteArrayList<C20180313qw> copyOnWriteArrayList = LIZIZ.get(str);
        if (copyOnWriteArrayList == null) {
            return null;
        }
        if (copyOnWriteArrayList.size() >= i) {
            ECALogService eCALogService = ECALogService.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createNewPlayer, out of maxSize,  ");
            sb.append(i);
            sb.append(": ");
            sb.append(str);
            eCALogService.logINFO("ECPlayerPoolManager", StringBuilderCache.release(sb));
            return null;
        }
        InterfaceC1662260tFV interfaceC1662260tFVCreatePlayer = C01VX.LIZ().createPlayer();
        Intrinsics.checkNotNull(interfaceC1662260tFVCreatePlayer);
        copyOnWriteArrayList.add(0, new C20180313qw(interfaceC1662260tFVCreatePlayer));
        ECALogService eCALogService2 = ECALogService.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("createNewPlayer, player: ");
        sb2.append(interfaceC1662260tFVCreatePlayer);
        sb2.append(", success: ");
        sb2.append(str);
        eCALogService2.logINFO("ECPlayerPoolManager", StringBuilderCache.release(sb2));
        return interfaceC1662260tFVCreatePlayer;
    }
}
