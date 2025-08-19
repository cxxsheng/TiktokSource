package com.minigame.merge.miniapp.base.file.transfer;

import X.C483450Iqq;
import android.content.Context;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.base.path.PathUtil;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingDeque;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class WebGLUserDirTransferManager {
    public static boolean LIZIZ;
    public static final WebGLUserDirTransferManager LIZ = new WebGLUserDirTransferManager();
    public static final ConcurrentHashMap<String, C483450Iqq> LIZJ = new ConcurrentHashMap<>();
    public static final LinkedBlockingDeque<C483450Iqq> LIZLLL = new LinkedBlockingDeque<>();
    public static final ConcurrentHashMap<String, Boolean> LJ = new ConcurrentHashMap<>();

    public static boolean LIZJ(String str) {
        if (str == null) {
            return false;
        }
        ConcurrentHashMap<String, C483450Iqq> concurrentHashMap = LIZJ;
        if (!(!concurrentHashMap.isEmpty())) {
            return true;
        }
        C483450Iqq c483450Iqq = concurrentHashMap.get(str);
        if (c483450Iqq == null || c483450Iqq.LIZJ.get() != 2) {
            return false;
        }
        return true;
    }

    public static void LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!ProcessUtil.isMainProcess(context)) {
            BdpLogger.e("WebGLUserDirTransferManager", "not main process, not startTransfer and return");
        } else if (LIZIZ) {
            BdpLogger.i("WebGLUserDirTransferManager", "preload transfer has started, return");
        } else {
            LIZIZ = true;
            BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS842S0100000_11(context, 363));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(java.lang.String r7) {
        /*
            java.lang.String r0 = "appId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Boolean> r4 = com.minigame.merge.miniapp.base.file.transfer.WebGLUserDirTransferManager.LJ
            boolean r0 = r4.containsKey(r7)
            if (r0 == 0) goto L1c
            java.lang.Object r0 = r4.get(r7)
            if (r0 != 0) goto L15
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
        L15:
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
        L1c:
            r6 = 1
            r5 = 0
            java.lang.String r0 = "bdp_stark_user_transfer_config"
            org.json.JSONObject r3 = X.C472780IZd.LIZLLL(r0)
            if (r3 == 0) goto L81
            java.lang.String r0 = "enable"
            boolean r2 = r3.optBoolean(r0, r5)
            java.lang.String r0 = "allow_list"
            org.json.JSONArray r1 = r3.optJSONArray(r0)
            java.lang.String r0 = "block_list"
            org.json.JSONArray r0 = r3.optJSONArray(r0)
            if (r2 == 0) goto L72
            if (r0 == 0) goto L7f
            java.util.List r0 = com.bytedance.ies.bullet.service.base.IPreLoadServiceKt.toStringList(r0)
            if (r0 == 0) goto L7f
            boolean r0 = r0.contains(r7)
            if (r0 != 0) goto L7f
            r3 = 1
        L49:
            java.lang.Object[] r2 = new java.lang.Object[r6]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "enableTransferFromSettings appId:"
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = ", enable:"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2[r5] = r0
            java.lang.String r0 = "WebGLUserDirTransferManager"
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r0, r2)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            r4.put(r7, r0)
            return r3
        L72:
            if (r1 == 0) goto L7f
            java.util.List r0 = com.bytedance.ies.bullet.service.base.IPreLoadServiceKt.toStringList(r1)
            if (r0 == 0) goto L7f
            boolean r3 = r0.contains(r7)
            goto L49
        L7f:
            r3 = 0
            goto L49
        L81:
            com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
            java.lang.Class<com.byted.mgl.merge.service.api.platform.IGetAbConfigService> r0 = com.byted.mgl.merge.service.api.platform.IGetAbConfigService.class
            com.bytedance.bdp.bdpbase.service.IBdpService r0 = r1.getService(r0)
            com.byted.mgl.merge.service.api.platform.IGetAbConfigService r0 = (com.byted.mgl.merge.service.api.platform.IGetAbConfigService) r0
            boolean r3 = r0.enableWebGLUserTransfer(r7)
            goto L49
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.base.file.transfer.WebGLUserDirTransferManager.LIZIZ(java.lang.String):boolean");
    }

    public static Chain LIZ(Context context, String appId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO();
        return chainCreate.map(new ALambdaS230S1100000_11(appId, context, 69));
    }

    public static boolean LIZLLL(Context context, String appId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        boolean zExists = PathUtil.getWebGLUserForAppId(context, appId).exists();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("needToTransfer of appId ");
        sb.append(appId);
        sb.append(" =  webGLUserDirExist=");
        sb.append(zExists);
        BdpLogger.i("WebGLUserDirTransferManager", StringBuilderCache.release(sb));
        return zExists;
    }
}
