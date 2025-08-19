package com.bytedance.minigame.webglgame.launch;

import X.C19819012Zl;
import android.content.Context;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.launch.ui.MiniGameLaunchViewService;
import com.minigame.merge.miniapp.jsbridge.TMGRuntime;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS12S3200000_11;
import kotlin.jvm.internal.ALambdaS19S3100000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.ALambdaS998S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class UnityGameWebGLPrePackageLoadLauncher extends UnityGameWebGLLauncher {
    public static final Companion Companion = new Companion();
    public final Context context;
    public final TMGRuntime jsRuntime;
    public final MiniAppFileDao miniAppFileDao;

    @JvmStatic
    public static final Chain<Unit> preloadPackage(Context context, MiniAppFileDao miniAppFileDao, TMGRuntime tMGRuntime) {
        return Companion.preloadPackage(context, miniAppFileDao, tMGRuntime);
    }

    public static final class Companion {
        public final Long getFileSize(File file) {
            Intrinsics.checkNotNullParameter(file, "file");
            try {
                if (file.exists() && file.isFile()) {
                    return Long.valueOf(file.length());
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.web4.lau.UnityGameWebGLPrePackageLoadLauncher$Companion", "gfisi", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get file size failed: ");
                sb.append(e.getMessage());
                BdpLogger.e("UnityGameWebGLPrePackageLoadLauncher", StringBuilderCache.release(sb));
                return null;
            }
        }

        public final JSONObject readFileSafe(File file, String relativePath) throws JSONException {
            byte[] bArrLJI;
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(relativePath, "relativePath");
            if (!file.exists() || !file.isFile() || (bArrLJI = C19819012Zl.LJI(file.getAbsolutePath())) == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, relativePath);
            jSONObject.put("buffer", bArrLJI);
            jSONObject.put("size", bArrLJI.length);
            return jSONObject;
        }

        @JvmStatic
        public final Chain<Unit> preloadPackage(Context context, MiniAppFileDao miniAppFileDao, TMGRuntime tMGRuntime) {
            Chain<Unit> launchChain;
            Intrinsics.checkNotNullParameter(context, "context");
            if (miniAppFileDao == null || tMGRuntime == null || (launchChain = new UnityGameWebGLPrePackageLoadLauncher(context, miniAppFileDao, tMGRuntime).getLaunchChain()) == null) {
                return Chain.Companion.simple(null);
            }
            return launchChain;
        }
    }

    @Override // com.bytedance.minigame.webglgame.launch.UnityGameWebGLLauncher
    public Chain<ErrorCodeEvent> launchWebGL(MiniGameLaunchViewService miniGameLaunchViewService, Map<String, Object> result) {
        String appId;
        Intrinsics.checkNotNullParameter(result, "result");
        SchemaInfo schemaInfo = this.miniAppFileDao.schema;
        if (schemaInfo == null || (appId = schemaInfo.getAppId()) == null) {
            appId = "";
        }
        if (Intrinsics.areEqual(appId, "")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preload unity webgl failed, appId invalid: ");
            sb.append(appId);
            BdpLogger.e("UnityGameWebGLPrePackageLoadLauncher", StringBuilderCache.release(sb));
            return Chain.Companion.simple(null);
        }
        String strName = this.miniAppFileDao.metaInfo.getVersionType().name();
        String str = this.miniAppFileDao.metaInfo.version;
        BdpLogger.i("UnityGameWebGLPrePackageLoadLauncher", "preload unity webgl bundle content start");
        ArrayList arrayList = new ArrayList();
        Chain<ErrorCodeEvent> chainLaunchWebGL = super.launchWebGL(miniGameLaunchViewService, result);
        chainLaunchWebGL.runOnAsync();
        chainLaunchWebGL.lock(this.jsRuntime);
        chainLaunchWebGL.trace("preloadUnityWebglBundle");
        Chain<ErrorCodeEvent> chainCertain = chainLaunchWebGL.join(new ALambdaS948S0100000_11(this, 319)).join(new ALambdaS948S0100000_11(this, 320)).nullJoin(new ALambdaS19S3100000_11(this, appId, strName, str, 2)).nullJoin(new ALambdaS587S0200000_11(this, (UnityGameWebGLPrePackageLoadLauncher) arrayList, (ArrayList<String>) 148)).nullJoin(new ALambdaS12S3200000_11(arrayList, (ArrayList<String>) appId, strName, str, (String) this, (UnityGameWebGLPrePackageLoadLauncher) 2)).certain(new ALambdaS998S0100000_11(this, 19));
        chainCertain.unlock(this.jsRuntime);
        return chainCertain;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnityGameWebGLPrePackageLoadLauncher(Context context, MiniAppFileDao miniAppFileDao, TMGRuntime jsRuntime) {
        super(context, miniAppFileDao, true);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(miniAppFileDao, "miniAppFileDao");
        Intrinsics.checkNotNullParameter(jsRuntime, "jsRuntime");
        this.context = context;
        this.miniAppFileDao = miniAppFileDao;
        this.jsRuntime = jsRuntime;
    }
}
