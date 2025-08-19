package com.tt.miniapp.base.file.localcache;

import android.content.Context;
import com.bytedance.bdp.app.miniapp.cloudsync.MiniAppCloudSync;
import com.bytedance.bdp.app.miniapp.launchcache.MiniAppPkgCleaner;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.MediaPlayer;
import com.tt.miniapp.util.ProcessUtils;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniAppCloudClear {
    public static final MiniAppCloudClear INSTANCE = new MiniAppCloudClear();
    public static final String VERSION = "version";

    @JvmStatic
    public static final void cloudCleanAppAndObserver(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        cloudCleanAppTask(context).start();
        MiniAppCloudSync.LIZ(new ALambdaS842S0100000_11(context, 506), false);
    }

    @JvmStatic
    public static final Chain<Unit> cloudCleanAppTask(Context context) {
        if (!ProcessUtils.isMainProcess(context)) {
            BdpLogger.i("MiniAppCloudClear", "cloudCleanAppTask must in main process!");
            return Chain.Companion.simple(Unit.INSTANCE);
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnCPU();
        Chain<N> map = chainCreate.map(new ALambdaS948S0100000_11(context, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(185);
        return map.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.base.file.localcache.MiniAppCloudClear$cloudCleanAppTask$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Throwable param, Flow flow) {
                Function2 function2 = aFLambdaS424S0000000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow, param);
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0015, code lost:
    
        if (r2 != false) goto L5;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean cleanWhenColdBootApp(android.content.Context r3, java.lang.String r4) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "appId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r0 = 0
            boolean r2 = com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileManager.LIZJ(r3, r4, r0)
            boolean r1 = com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileManager.LIZIZ(r3, r4)
            if (r1 != 0) goto L2e
            if (r2 == 0) goto L2d
        L17:
            r0 = 0
            com.bytedance.bdp.app.miniapp.launchcache.MiniAppPkgCleaner.LIZ(r3, r4, r0)
        L1b:
            if (r1 == 0) goto L2d
            com.tt.miniapp.base.file.localcache.AppLocalCache r0 = new com.tt.miniapp.base.file.localcache.AppLocalCache
            r0.<init>(r3, r4)
            com.tt.miniapp.base.file.localcache.AppLocalCache$LocalCacheCleanTask r0 = r0.getLocalCacheCleanTask()
            r0.execute()
            r0 = 1
            com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileManager.LJIILLIIL(r3, r4, r0)
        L2d:
            return r2
        L2e:
            if (r2 == 0) goto L1b
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.base.file.localcache.MiniAppCloudClear.cleanWhenColdBootApp(android.content.Context, java.lang.String):boolean");
    }

    @JvmStatic
    public static final void cleanMiniAppData(Context context, String str, boolean z, boolean z2, boolean z3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cleanMiniAppData appId:");
        sb.append(str);
        sb.append(" cleanMeta:");
        sb.append(z);
        sb.append(" cleanData:");
        sb.append(z2);
        sb.append(" async:");
        sb.append(z3);
        BdpLogger.i("MiniAppCloudClear", StringBuilderCache.release(sb));
        if (z) {
            MiniAppPkgCleaner.LIZ(context, str, z3);
        }
        if (z2) {
            if (z3) {
                MiniAppFileManager.LJIILLIIL(context, str, false);
            } else {
                new AppLocalCache(context, str).getLocalCacheCleanTask().execute();
            }
        }
    }
}
