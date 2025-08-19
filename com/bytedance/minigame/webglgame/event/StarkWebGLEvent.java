package com.bytedance.minigame.webglgame.event;

import X.C473420Iaf;
import X.C473750IbC;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngineVersion;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class StarkWebGLEvent {
    public static final StarkWebGLEvent INSTANCE = new StarkWebGLEvent();
    public static long startForegroundTimeMs;

    public final void reportEnterEvent() {
        startForegroundTimeMs = System.currentTimeMillis();
    }

    public final void reportLaunchEvent() {
        C473420Iaf c473420IafLIZ = C473420Iaf.LJIIIZ.LIZ();
        if (c473420IafLIZ != null) {
            c473420IafLIZ.LJFF("load_success");
        }
    }

    public final void reportLoadCancelEvent(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        C473420Iaf c473420IafLIZ = C473420Iaf.LJIIIZ.LIZ();
        if (c473420IafLIZ != null) {
            c473420IafLIZ.LJFF("cancel");
            C473750IbC.LJFF(appContext, "cancel", c473420IafLIZ.LIZIZ, c473420IafLIZ.LIZ(), c473420IafLIZ.LIZIZ(), c473420IafLIZ.LIZLLL(), "User Cancel", c473420IafLIZ.LJIIIIZZ, c473420IafLIZ.LJ());
        }
    }

    public final void reportLoadSuccessEvent(BdpAppContext appContext, String loadType) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        reportLoadResult(appContext, true, null, loadType);
    }

    public final void reportLoadFailedEvent(BdpAppContext appContext, String loadType, String errMsg) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        reportLoadResult(appContext, false, errMsg, loadType);
    }

    public final void reportDownloadStartEvent(MiniAppFileDao miniAppFileDao, String requestType, GameEngineVersion gameEngineVersion) {
        SchemaInfo schemaInfo;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(gameEngineVersion, "gameEngineVersion");
        C473420Iaf c473420IafLIZ = C473420Iaf.LJIIIZ.LIZ();
        if (c473420IafLIZ != null) {
            c473420IafLIZ.LJFF("pkg_download_start");
            MiniAppMetaInfo miniAppMetaInfo = null;
            if (miniAppFileDao != null) {
                schemaInfo = miniAppFileDao.schema;
                miniAppMetaInfo = miniAppFileDao.metaInfo;
            } else {
                schemaInfo = null;
            }
            C473750IbC.LIZLLL(schemaInfo, miniAppMetaInfo, requestType, "part", "0", gameEngineVersion.getEngineCode());
        }
    }

    public final void reportLoadResult(BdpAppContext appContext, boolean z, String str, String loadType) {
        String str2;
        String str3;
        String str4 = str;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        C473420Iaf c473420IafLIZ = C473420Iaf.LJIIIZ.LIZ();
        if (c473420IafLIZ != null) {
            if (z) {
                str2 = "success";
                str3 = "load_success";
            } else {
                str2 = "fail";
                str3 = "load_fail";
            }
            c473420IafLIZ.LJFF(str3);
            boolean z2 = c473420IafLIZ.LIZIZ;
            long jLIZ = c473420IafLIZ.LIZ();
            long jLIZIZ = c473420IafLIZ.LIZIZ();
            long jLIZLLL = c473420IafLIZ.LIZLLL();
            if (str4 == null) {
                str4 = str2;
            }
            C473750IbC.LJFF(appContext, str2, z2, jLIZ, jLIZIZ, jLIZLLL, str4, c473420IafLIZ.LJIIIIZZ, c473420IafLIZ.LJ());
        }
    }

    public final void reportDownloadResultEvent(SchemaInfo schemaInfo, MiniAppMetaInfo miniAppMetaInfo, boolean z, String url, String str, String requestType, GameEngineVersion gameEngineVersion) {
        String str2;
        String str3;
        String str4 = str;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(gameEngineVersion, "gameEngineVersion");
        C473420Iaf c473420IafLIZ = C473420Iaf.LJIIIZ.LIZ();
        if (c473420IafLIZ != null) {
            if (z) {
                str2 = "success";
            } else {
                str2 = "fail";
            }
            if (z) {
                str3 = "pkg_download_success";
            } else {
                str3 = "pkg_download_fail";
            }
            c473420IafLIZ.LJFF(str3);
            long jLIZJ = c473420IafLIZ.LIZJ();
            if (str4 == null) {
                str4 = str2;
            }
            C473750IbC.LIZJ(schemaInfo, miniAppMetaInfo, requestType, str2, url, jLIZJ, str4, gameEngineVersion.getEngineCode());
        }
    }
}
