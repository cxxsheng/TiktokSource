package com.minigame.merge.miniapphost.ubasicbase.stark.common.gamemanager;

import X.AbstractC481060Imz;
import X.C01ZG;
import X.C472290IXg;
import X.C472300IXh;
import X.C472370IXo;
import X.C473210IaK;
import X.C473450Iai;
import X.C473470Iak;
import X.C480950Imo;
import X.C480960Imp;
import X.C481050Imy;
import android.app.Application;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.ipc.StarkIPCProvider;
import com.tt.miniapphost.process.ProcessConstant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class StarkGameManager {
    public static final StarkGameManager LIZ = new StarkGameManager();
    public static final C480950Imo LIZIZ = C480950Imo.LIZ;
    public static boolean LIZJ;

    public static void LIZJ() {
        try {
            BdpPool.execute(new ALambdaS842S0100000_11(C473470Iak.LIZ(), 473));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.com.gam65.sta69", "cle1olpat", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static int LJI() {
        Object objLIZ = C472370IXo.LIZ("game_expiration_delay", 14);
        Intrinsics.checkNotNullExpressionValue(objLIZ, "get(\n                   …ATION_DELAY\n            )");
        return ((Number) objLIZ).intValue();
    }

    public static int LJII() {
        Object objLIZ = C472370IXo.LIZ("game_shirnk_hours", 18);
        Intrinsics.checkNotNullExpressionValue(objLIZ, "get(\n                UCD…EFAULT_GAME_SHRINK_HOURS)");
        return ((Number) objLIZ).intValue();
    }

    public static int LJIIIIZZ() {
        Object objLIZ = C472370IXo.LIZ("max_game_count", 5);
        Intrinsics.checkNotNullExpressionValue(objLIZ, "get(\n                UCD…, DEFAULT_MAX_GAME_COUNT)");
        return ((Number) objLIZ).intValue();
    }

    public static boolean LIZIZ() {
        if (LIZJ) {
            ArrayList arrayList = new ArrayList();
            String[] GameIdentity = ProcessConstant.GameIdentity;
            Intrinsics.checkNotNullExpressionValue(GameIdentity, "GameIdentity");
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, GameIdentity);
            Application hostApplication = HostAppInfoUtil.getHostApplication();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(hostApplication.getPackageName());
                sb.append(str);
                if (ProcessUtil.checkProcessExist(hostApplication, StringBuilderCache.release(sb))) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static boolean LIZ(GameInfo gameInfo) {
        Boolean boolCheckAppProcessExist = StarkIPCProvider.getServerProxy().checkAppProcessExist(gameInfo.getAppid());
        if (boolCheckAppProcessExist == null) {
            BdpLogger.e("StarkClean", "IPC returns null");
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkGameIsRunning ");
        sb.append(gameInfo);
        sb.append(" isrunning:");
        sb.append(boolCheckAppProcessExist);
        BdpLogger.d("StarkClean", StringBuilderCache.release(sb));
        return boolCheckAppProcessExist.booleanValue();
    }

    public static void LJ(GameInfo gameInfo) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Start deletePkg ");
        sb.append(gameInfo);
        BdpLogger.i("StarkClean", StringBuilderCache.release(sb));
        C480960Imp.LIZ(gameInfo).LIZIZ(GeckoXAdapter.INVALID_BUCKET_ID);
        C473450Iai.LIZ.LIZIZ(gameInfo.getAppid());
        LIZIZ.getClass();
        C480950Imo.LIZ().remove(gameInfo);
        C480950Imo.LIZLLL = true;
        C480950Imo.LIZIZ();
    }

    public static C472300IXh LJFF(String appId) {
        Object next;
        Intrinsics.checkNotNullParameter(appId, "appId");
        LIZIZ.getClass();
        Iterator it = C480950Imo.LIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((GameInfo) next).getAppid(), appId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        GameInfo gameInfo = (GameInfo) next;
        if (gameInfo != null) {
            C472300IXh c472300IXh = C472290IXg.LIZ;
            return C472290IXg.LIZ(gameInfo.getEngine());
        }
        return new C472300IXh();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x00ad, code lost:
    
        r7 = (com.minigame.merge.miniapphost.ubasicbase.stark.common.gamemanager.GameInfo) X.C480950Imo.LIZ().get(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00b7, code lost:
    
        if (r7 == null) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00b9, code lost:
    
        r10 = r7.getAccessTime();
        r9 = r1 + 1;
        com.minigame.merge.miniapphost.ubasicbase.stark.common.gamemanager.StarkGameManager.LIZIZ.getClass();
        r6 = X.C480950Imo.LIZ().size();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00cc, code lost:
    
        if (r9 >= r6) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00ce, code lost:
    
        com.minigame.merge.miniapphost.ubasicbase.stark.common.gamemanager.StarkGameManager.LIZIZ.getClass();
        r3 = (com.minigame.merge.miniapphost.ubasicbase.stark.common.gamemanager.GameInfo) X.C480950Imo.LIZ().get(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00e1, code lost:
    
        if (LIZ(r3) != false) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00e9, code lost:
    
        if (r3.getAccessTime() >= r10) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00eb, code lost:
    
        r10 = r3.getAccessTime();
        r7 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00f0, code lost:
    
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00f6, code lost:
    
        LIZLLL(com.minigame.merge.miniapphost.ubasicbase.stark.common.gamemanager.StarkGameManager.LIZ, r7);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(long r17) {
        /*
            Method dump skipped, instructions count: 909
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapphost.ubasicbase.stark.common.gamemanager.StarkGameManager.LJIIJ(long):void");
    }

    public static void LIZLLL(StarkGameManager starkGameManager, GameInfo gameInfo) {
        starkGameManager.getClass();
        if (LIZ(gameInfo)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Skip deleteGame ");
            sb.append(gameInfo);
            sb.append(" since game is running");
            BdpLogger.w("StarkClean", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Start deleteGame ");
        sb2.append(gameInfo);
        BdpLogger.i("StarkClean", StringBuilderCache.release(sb2));
        C480960Imp.LIZ(gameInfo).LJII();
        C473450Iai.LIZ.LIZIZ(gameInfo.getAppid());
        LIZIZ.getClass();
        C480950Imo.LIZ().remove(gameInfo);
        C480950Imo.LIZLLL = true;
        C480950Imo.LIZIZ();
    }

    public static void LJIIIZ(int i, String appid, String versionType, String version) {
        Intrinsics.checkNotNullParameter(appid, "appid");
        Intrinsics.checkNotNullParameter(versionType, "versionType");
        Intrinsics.checkNotNullParameter(version, "version");
        String minVersion = (String) C472370IXo.LIZ("game_clean_min_v", "3.13.0");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("min:");
        sb.append(minVersion);
        sb.append(", current:");
        sb.append("6.12.0");
        BdpLogger.d("StarkClean", StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(minVersion, "minVersion");
        if (!C01ZG.LIZ(minVersion)) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        LIZIZ.getClass();
        Iterator it = C480950Imo.LIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                GameInfo gameInfo = (GameInfo) it.next();
                if (Intrinsics.areEqual(gameInfo.getAppid(), appid) && Intrinsics.areEqual(gameInfo.getVersionType(), versionType)) {
                    gameInfo.setAccessTime(jCurrentTimeMillis);
                    gameInfo.setVersion(version);
                    gameInfo.setEngine(i);
                    break;
                }
            } else {
                GameInfo gameInfo2 = new GameInfo();
                gameInfo2.setEngine(i);
                gameInfo2.setAppid(appid);
                gameInfo2.setVersionType(versionType);
                gameInfo2.setVersion(version);
                gameInfo2.setAccessTime(jCurrentTimeMillis);
                LIZIZ.getClass();
                if (C480950Imo.LJFF.contains(gameInfo2.getAppid())) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(gameInfo2.getAppid());
                    sb2.append(" is in blacklist, skip addGameInfo");
                    BdpLogger.i("StarkClean-Info", StringBuilderCache.release(sb2));
                } else {
                    List<String> list = C480950Imo.LJ;
                    if ((!list.isEmpty()) && !list.contains(gameInfo2.getAppid())) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(gameInfo2.getAppid());
                        sb3.append(" is not in whitelist, skip addGameInfo");
                        BdpLogger.i("StarkClean-Info", StringBuilderCache.release(sb3));
                    } else {
                        C480950Imo.LIZ().add(gameInfo2);
                        C480950Imo.LIZLLL = true;
                    }
                }
            }
        }
        LIZIZ.getClass();
        C480950Imo.LIZJ.setLastAccessTime(jCurrentTimeMillis);
        if (!C473210IaK.LIZ.getBoolean("finish_path_compat", false)) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            for (GameInfo gameInfo3 : C480950Imo.LIZ()) {
                LIZ.getClass();
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                C472300IXh c472300IXh = C472290IXg.LIZ;
                C472300IXh c472300IXhLIZ = C472290IXg.LIZ(gameInfo3.getEngine());
                Map<String, AbstractC481060Imz> map = C481050Imy.LIZ;
                C481050Imy.LJIIIZ(c472300IXhLIZ.LIZJ, gameInfo3.getAppid(), gameInfo3.getVersion(), gameInfo3.getVersionType()).LJIILIIL(gameInfo3.getAppid(), gameInfo3.getVersionType(), gameInfo3.getVersion());
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(gameInfo3);
                sb4.append(" , path compat cost time = ");
                sb4.append(System.currentTimeMillis() - jCurrentTimeMillis3);
                BdpLogger.d("StarkClean", StringBuilderCache.release(sb4));
            }
            C473210IaK.LIZ.edit().putBoolean("finish_path_compat", true).apply();
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(" finishPathCompat,cost time = ");
            sb5.append(System.currentTimeMillis() - jCurrentTimeMillis2);
            BdpLogger.i("StarkClean", StringBuilderCache.release(sb5));
        }
        BdpPool.execute(new Function0<Unit>() { // from class: com.minigame.merge.miniapphost.ubasicbase.stark.common.gamemanager.StarkGameManager$onGameStarted$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                StarkGameManager.LIZ.LJIIJ(jCurrentTimeMillis);
                StarkGameManager.LIZIZ.getClass();
                C480950Imo.LIZIZ();
                return Unit.INSTANCE;
            }
        });
    }
}
