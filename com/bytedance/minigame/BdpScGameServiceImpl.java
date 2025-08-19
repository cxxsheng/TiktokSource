package com.bytedance.minigame;

import X.AbstractC481130In6;
import X.C0JFO;
import X.C472290IXg;
import X.C472300IXh;
import X.C473210IaK;
import X.C473450Iai;
import X.C473470Iak;
import X.C473770IbE;
import X.C480950Imo;
import X.C480960Imp;
import X.C480980Imr;
import X.C481050Imy;
import X.C491680J9v;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.module.AppBaseModule;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadEntity;
import com.bytedance.bdp.bdpbase.core.preload.ExtraParams;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.apt.module.MiniGameUnityBasic;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.sc.IBdpScGameService;
import com.bytedance.minigame.preload.UnityGamePreloadManager;
import com.bytedance.minigame.webglgame.StarkWebGLFontMgr;
import com.bytedance.minigame.webglgame.launch.UnityGameWebGLPrePackageLoadLauncher;
import com.bytedance.minigame.webglgame.loader.StarkJsLoader;
import com.bytedance.minigame.webglgame.storage.StarkWebGLPaths;
import com.minigame.merge.miniapp.base.file.transfer.WebGLUserDirTransferManager;
import com.minigame.merge.miniapp.jsbridge.TMGRuntime;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.bdp.IBdpWebGLService;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngine;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngineVersion;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.gamemanager.GameInfo;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.gamemanager.StarkGameManager;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.GroupModule;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.PayModule;
import com.tt.miniapp.jsbridge.JsRuntime;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class BdpScGameServiceImpl implements IBdpScGameService {
    public static final Companion Companion = new Companion();
    public final String sTAG = "BdpScGameServiceImpl";
    public final HashMap<String, Integer> alreadyLoadedGameCountMap = new HashMap<>();
    public final AtomicLong tempBlockUnityWebglPreloadFenceTs = new AtomicLong(0);

    public static final class Companion {
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public boolean canPreloadUnityPackage() {
        return true;
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public int delaySidebarPreloadMs() {
        return 0;
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public boolean enablePreloadBlock() {
        return false;
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public boolean enablePreloadFenceDelay() {
        return false;
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public boolean isPreloadUnityJsWrapper() {
        return true;
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public boolean isPreloadUnityWebglBundle() {
        return false;
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public int predefineUnityJscCountLimit() {
        return 2;
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public int preloadFenceDelayMs() {
        return 0;
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public int preloadUnityNewProcessDelayTime() {
        return 0;
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public boolean useBrotliPreDecompress() {
        return false;
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public boolean useEngineFirstFrameCallback() {
        return false;
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public boolean useKryptonInUnityGame() {
        return false;
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public boolean useScMerge() {
        return false;
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public List<String> getAllWebGLAppIds() {
        return StarkWebGLPaths.INSTANCE.getAllWebGLAppIds();
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public String getUnityNativeUserDir() {
        return C481050Imy.LJIIJJI();
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public long whenCanUnityWebglPreload() {
        return this.tempBlockUnityWebglPreloadFenceTs.get();
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public List<AppBaseModule> getScModule() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MiniGameUnityBasic());
        return arrayList;
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public void tempBlockUnityWebglPreload() {
        this.tempBlockUnityWebglPreloadFenceTs.set(System.currentTimeMillis() + preloadFenceDelayMs());
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public long getUnityGameUserDirSize() {
        long fileSize = IOUtils.getFileSize(new File(C481050Imy.LJIIJJI()));
        String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C473470Iak.LIZ()).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getApplicationContext().filesDir.absolutePath");
        return fileSize + getSizeInRootDir(C480980Imr.LIZIZ(absolutePath, "StarkContainer/WebGL"), "user", null);
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public void preDownloadFont() {
        BdpLogger.d(this.sTAG, "preDownloadFont");
        Application context = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        StarkWebGLFontMgr starkWebGLFontMgr = StarkWebGLFontMgr.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        starkWebGLFontMgr.loadFont(context, new StarkWebGLFontMgr.LoadFontListener() { // from class: com.bytedance.minigame.BdpScGameServiceImpl.preDownloadFont.1
            @Override // com.bytedance.minigame.webglgame.StarkWebGLFontMgr.LoadFontListener
            public void onFailed(String errMsg) {
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                String str = BdpScGameServiceImpl.this.sTAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preDownloadFont failed, errMsg-->");
                sb.append(errMsg);
                BdpLogger.e(str, StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.minigame.webglgame.StarkWebGLFontMgr.LoadFontListener
            public void onSuccess(StarkWebGLFontMgr.FontData font, boolean z) {
                Intrinsics.checkNotNullParameter(font, "font");
                String str = BdpScGameServiceImpl.this.sTAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preDownloadFont font success, fileUrl -->");
                sb.append(font.getFontUrl());
                sb.append("fileName -->");
                sb.append(font.getFontName());
                sb.append(",fileMd5 -->");
                sb.append(font.getFontMd5());
                sb.append(",useCache -->");
                sb.append(z);
                BdpLogger.i(str, StringBuilderCache.release(sb));
            }
        });
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public List<String> getAllUnityNativeAppIds() {
        File[] fileArrListFiles;
        Context contextLIZ = C473470Iak.LIZ();
        Intrinsics.checkNotNullExpressionValue(contextLIZ, "getApplicationContext()");
        String strLJI = C480980Imr.LJI(contextLIZ);
        final Regex regex = new Regex("tt[a-z0-9]+");
        final File file = new File(C480980Imr.LIZIZ(strLJI, "Unity"));
        if (file.exists() && (fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: X.0Iml
            @Override // java.io.FilenameFilter
            public final boolean accept(File file2, String name) {
                Regex regex2 = regex;
                Intrinsics.checkNotNullExpressionValue(name, "name");
                if (regex2.matchEntire(name) == null) {
                    return false;
                }
                String absolutePath = file.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "dir.absolutePath");
                File file3 = new File(C480980Imr.LIZIZ(absolutePath, name, "current"));
                if (!file3.exists() || C491680J9v.LJFF(file3) <= 0) {
                    String absolutePath2 = file.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath2, "dir.absolutePath");
                    File file4 = new File(C480980Imr.LIZIZ(absolutePath2, name, "latest"));
                    if (!file4.exists() || C491680J9v.LJFF(file4) <= 0) {
                        String absolutePath3 = file.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath3, "dir.absolutePath");
                        File file5 = new File(C480980Imr.LIZIZ(absolutePath3, name, "preview"));
                        if (!file5.exists() || C491680J9v.LJFF(file5) <= 0) {
                            return false;
                        }
                    }
                }
                return true;
            }
        })) != null) {
            ArrayList arrayList = new ArrayList(fileArrListFiles.length);
            for (File file2 : fileArrListFiles) {
                arrayList.add(file2.getName());
            }
            List<String> list = CollectionsKt___CollectionsKt.toList(arrayList);
            if (list != null) {
                return list;
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public long getUnityGameTempDirSize() {
        Context contextLIZ = C473470Iak.LIZ();
        Intrinsics.checkNotNullExpressionValue(contextLIZ, "getApplicationContext()");
        String strLIZIZ = C480980Imr.LIZIZ(C480980Imr.LJ(contextLIZ), "StarkContainer");
        long sizeInRootDir = getSizeInRootDir(C480980Imr.LIZIZ(strLIZIZ, "InstantGame"), null, "UnityShaderCache");
        long sizeInRootDir2 = getSizeInRootDir(C480980Imr.LIZIZ(strLIZIZ, "Unity"), null, "UnityShaderCache");
        String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C473470Iak.LIZ()).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getApplicationContext().filesDir.absolutePath");
        return sizeInRootDir + sizeInRootDir2 + getSizeInRootDir(C480980Imr.LIZIZ(absolutePath, "StarkContainer/WebGL"), "temp", null);
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public void callBuyGiftCallback(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        PayModule payModule = C0JFO.LJIIJ;
        if (payModule != null) {
            payModule.callBuyGiftCallback(params);
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public boolean checkUnityGameAlreadyLoaded(String appid) {
        boolean zContainsKey;
        Intrinsics.checkNotNullParameter(appid, "appid");
        synchronized (this.alreadyLoadedGameCountMap) {
            zContainsKey = this.alreadyLoadedGameCountMap.containsKey(appid);
        }
        return zContainsKey;
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public boolean isNewUser(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        WebGLUserDirTransferManager.LIZ.getClass();
        if (WebGLUserDirTransferManager.LIZIZ(appId) && WebGLUserDirTransferManager.LIZJ(appId)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public boolean isUnityGame(String appId) {
        IAppInfo appInfo;
        Intrinsics.checkNotNullParameter(appId, "appId");
        BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(appId);
        if (appContextByAppId != null && (appInfo = appContextByAppId.getAppInfo()) != null) {
            return appInfo.isSCGame();
        }
        return false;
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public int getEngineCode(MetaInfo metaInfo) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        String strOptString = metaInfo.getOriginData().optString("version_state_json");
        C472300IXh c472300IXh = C472290IXg.LIZ;
        if (strOptString != null && strOptString.length() != 0) {
            jSONObject = new JSONObject(strOptString);
        } else {
            jSONObject = null;
        }
        return C472290IXg.LIZLLL(jSONObject).LIZ;
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public String getUnityWebGLUserDir(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C473470Iak.LIZ()).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getApplicationContext().filesDir.absolutePath");
        return C480980Imr.LIZIZ(absolutePath, "StarkContainer/WebGL", "user");
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public boolean isNativeGame(MetaInfo metaInfo) {
        if (metaInfo != null) {
            int i = metaInfo.mixType;
            if (i > 0) {
                if (i == 4 || i == 3) {
                    return true;
                }
                return false;
            }
            int i2 = C472290IXg.LIZJ(metaInfo).LIZ;
            if (i2 != GameEngineVersion.UnityWebGL_Unity2019_4_4_LTS.getEngineCode() && i2 != GameEngineVersion.GodotWebGL_3_x.getEngineCode()) {
                return true;
            }
            return false;
        }
        BdpLogger.i("BdpScGameServiceImpl", "isNativeGame, call invalid, metaInfo is null");
        return false;
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public void notifyUnityGameAlreadyLoaded(final String appid) {
        Intrinsics.checkNotNullParameter(appid, "appid");
        synchronized (this.alreadyLoadedGameCountMap) {
            HashMap<String, Integer> map = this.alreadyLoadedGameCountMap;
            Integer num = map.get(appid);
            if (num == null) {
                num = 0;
            }
            map.put(appid, Integer.valueOf(num.intValue() + 1));
        }
        BdpPool.postLogic(preloadFenceDelayMs(), new Function0<Unit>() { // from class: com.bytedance.minigame.BdpScGameServiceImpl.notifyUnityGameAlreadyLoaded.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                BdpScGameServiceImpl bdpScGameServiceImpl = BdpScGameServiceImpl.this;
                HashMap<String, Integer> map2 = bdpScGameServiceImpl.alreadyLoadedGameCountMap;
                String str = appid;
                synchronized (map2) {
                    Integer num2 = bdpScGameServiceImpl.alreadyLoadedGameCountMap.get(str);
                    if (num2 == null) {
                        num2 = 0;
                    }
                    Intrinsics.checkNotNullExpressionValue(num2, "alreadyLoadedGameCountMap[appid] ?: 0");
                    int iIntValue = num2.intValue() - 1;
                    if (iIntValue < 0) {
                        bdpScGameServiceImpl.alreadyLoadedGameCountMap.remove(str);
                    } else {
                        bdpScGameServiceImpl.alreadyLoadedGameCountMap.put(str, Integer.valueOf(iIntValue));
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public long getUnityGamePkgSize(String appId) {
        Object next;
        Intrinsics.checkNotNullParameter(appId, "appId");
        StarkGameManager.LIZ.getClass();
        C472300IXh c472300IXhLJFF = StarkGameManager.LJFF(appId);
        StarkGameManager.LIZIZ.getClass();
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
        long jLJIIL = 0;
        if (gameInfo == null) {
            return 0L;
        }
        AbstractC481130In6 abstractC481130In6LIZ = C480960Imp.LIZ(gameInfo);
        GameEngine gameEngine = c472300IXhLJFF.LIZIZ;
        if (gameEngine != GameEngine.UnityWebGL && gameEngine != GameEngine.GodotWebGL) {
            long jLJIILIIL = AbstractC481130In6.LJIILIIL(abstractC481130In6LIZ.LJIIZILJ());
            File file = abstractC481130In6LIZ.LJIIIIZZ;
            if (file != null) {
                jLJIIL = AbstractC481130In6.LJIIL(file);
            }
            return jLJIILIIL + jLJIIL + AbstractC481130In6.LJIILIIL(abstractC481130In6LIZ.LJIJ());
        }
        return AbstractC481130In6.LJIILIIL(abstractC481130In6LIZ.LJIJ());
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public void afreshCleanFailedUnityNative(String appId) {
        Object next;
        Intrinsics.checkNotNullParameter(appId, "appId");
        StarkGameManager.LIZ.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("afreshCleanFailedUnityNative start ");
        sb.append(appId);
        BdpLogger.i("StarkClean", StringBuilderCache.release(sb));
        Context context = C473470Iak.LIZ();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        if (!C491680J9v.LJI(C480980Imr.LJI(context)) && !C491680J9v.LJI(C480980Imr.LJFF(context))) {
            BdpLogger.i("StarkClean", "afreshCleanFailedUnityNative skipped if StarkContainer isn't exist");
            return;
        }
        StarkGameManager.LIZIZ.getClass();
        Iterator it = C480950Imo.LIZ().iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (!Intrinsics.areEqual(((GameInfo) next).getAppid(), appId));
        GameInfo gameInfo = (GameInfo) next;
        if (gameInfo != null) {
            StarkGameManager.LIZ.getClass();
            StarkGameManager.LJ(gameInfo);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("afreshCleanFailedUnityNative startCleanUnityNativeGamePkg appId: ");
            sb2.append(appId);
            BdpLogger.i("StarkClean", StringBuilderCache.release(sb2));
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        Context contextLIZ = C473470Iak.LIZ();
        Intrinsics.checkNotNullExpressionValue(contextLIZ, "getApplicationContext()");
        String strLIZIZ = C480980Imr.LIZIZ(C480980Imr.LJI(contextLIZ), "Unity", appId);
        C473770IbE.LIZ(GeckoXAdapter.INVALID_BUCKET_ID, C480980Imr.LIZIZ(strLIZIZ, "current"));
        C473770IbE.LIZ(GeckoXAdapter.INVALID_BUCKET_ID, C480980Imr.LIZIZ(strLIZIZ, "preview"));
        C473770IbE.LIZ(GeckoXAdapter.INVALID_BUCKET_ID, C480980Imr.LIZIZ(strLIZIZ, "latest"));
        C473450Iai.LIZ.LIZIZ(appId);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("afreshCleanFailedUnityNative End deletePkg appId:");
        sb3.append(appId);
        BdpLogger.i("StarkClean", StringBuilderCache.release(sb3));
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public void afreshCleanFailedWebGL(String appId) {
        Object next;
        Intrinsics.checkNotNullParameter(appId, "appId");
        StarkGameManager.LIZ.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("afreshCleanFailedWebGL start ");
        sb.append(appId);
        BdpLogger.i("StarkClean", StringBuilderCache.release(sb));
        Context context = C473470Iak.LIZ();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        if (!C491680J9v.LJI(C480980Imr.LJI(context)) && !C491680J9v.LJI(C480980Imr.LJFF(context))) {
            BdpLogger.i("StarkClean", "afreshCleanFailedWebGL skipped if StarkContainer isn't exist");
            return;
        }
        StarkGameManager.LIZIZ.getClass();
        Iterator it = C480950Imo.LIZ().iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (!Intrinsics.areEqual(((GameInfo) next).getAppid(), appId));
        GameInfo gameInfo = (GameInfo) next;
        if (gameInfo != null) {
            StarkGameManager.LIZ.getClass();
            StarkGameManager.LJ(gameInfo);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("afreshCleanFailedWebGL startCleanUnityGamePkg appId: ");
            sb2.append(appId);
            BdpLogger.i("StarkClean", StringBuilderCache.release(sb2));
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("afreshCleanFailedWebGL Start deletePkg appId:");
        sb3.append(appId);
        BdpLogger.i("StarkClean", StringBuilderCache.release(sb3));
        C473770IbE.LIZ(GeckoXAdapter.INVALID_BUCKET_ID, C480980Imr.LIZIZ(((IBdpWebGLService) BdpManager.getInst().getService(IBdpWebGLService.class)).getFilesDir(appId, "current"), "package"));
        C473450Iai.LIZ.LIZIZ(appId);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("afreshCleanFailedWebGL End deletePkg appId:");
        sb4.append(appId);
        BdpLogger.i("StarkClean", StringBuilderCache.release(sb4));
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public void clearUnusedCommonPkgWithinNDays(int i) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        String string = C473210IaK.LIZ.getString("lib_use_record", null);
        if (string != null) {
            jSONObject = new JSONObject(string);
        } else {
            jSONObject = new JSONObject();
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - ((((i * 24) * 60) * 60) * 1000);
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "useRecord.keys()");
        while (itKeys.hasNext()) {
            String md5 = itKeys.next();
            if (jSONObject.optLong(md5, 0L) < jCurrentTimeMillis) {
                C491680J9v.LJ(C480980Imr.LIZIZ(C481050Imy.LJIIJ(), md5));
                SharedPreferences sharedPreferences = C473210IaK.LIZ;
                Intrinsics.checkNotNullExpressionValue(md5, "md5");
                SharedPreferences sharedPreferences2 = C473210IaK.LIZ;
                String string2 = sharedPreferences2.getString("lib_use_record", null);
                if (string2 != null) {
                    jSONObject2 = new JSONObject(string2);
                } else {
                    jSONObject2 = new JSONObject();
                }
                jSONObject2.remove(md5);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("delete use record: md5=");
                sb.append(md5);
                sb.append(", record=");
                sb.append(jSONObject2);
                BdpLogger.d("StarkPreference", StringBuilderCache.release(sb));
                sharedPreferences2.edit().putString("lib_use_record", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)).apply();
            }
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public void clearUnusedPkgWithinNDays(String appId) {
        Object next;
        Intrinsics.checkNotNullParameter(appId, "appId");
        StarkGameManager.LIZ.getClass();
        StarkGameManager.LIZJ = ProcessUtil.isMainProcess(HostAppInfoUtil.getHostApplication());
        Context context = C473470Iak.LIZ();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        if (!C491680J9v.LJI(C480980Imr.LJI(context)) && !C491680J9v.LJI(C480980Imr.LJFF(context))) {
            BdpLogger.i("StarkClean", "startCleanRoutine skipped if StarkContainer isn't exist");
            return;
        }
        StarkGameManager.LIZIZ.getClass();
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
        if (gameInfo == null) {
            return;
        }
        StarkGameManager.LIZ.getClass();
        StarkGameManager.LJ(gameInfo);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startCleanUnityGamePkg appId: ");
        sb.append(appId);
        BdpLogger.i("StarkClean", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006d  */
    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long getLatestPkgUpdateTime(java.lang.String r14) {
        /*
            r13 = this;
            java.lang.String r0 = "appId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.io.File r3 = new java.io.File
            java.lang.String r5 = "current"
            java.lang.String r4 = X.C472260IXd.LIZIZ(r14, r5)
            java.lang.String r0 = "version"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.minigame.merge.miniapphost.ubasicbase.stark.common.gamemanager.StarkGameManager r0 = com.minigame.merge.miniapphost.ubasicbase.stark.common.gamemanager.StarkGameManager.LIZ
            r0.getClass()
            X.0IXh r2 = com.minigame.merge.miniapphost.ubasicbase.stark.common.gamemanager.StarkGameManager.LJFF(r14)
            com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngine r1 = r2.LIZIZ
            com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngine r0 = com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngine.UnityWebGL
            if (r1 == r0) goto L73
            com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngine r0 = com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngine.GodotWebGL
            if (r1 == r0) goto L73
            java.util.Map<java.lang.String, X.0Imz> r0 = X.C481050Imy.LIZ
            com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngineVersion r0 = r2.LIZJ
            java.lang.String r0 = X.C481050Imy.LJIILIIL(r0, r14, r4, r5)
        L2e:
            r3.<init>(r0)
            boolean r0 = r3.exists()
            r11 = -1
            if (r0 == 0) goto La1
            java.io.File[] r10 = r3.listFiles()
            if (r10 == 0) goto La1
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            int r8 = r10.length
            r7 = 0
            r6 = 0
        L47:
            if (r6 >= r8) goto L84
            r5 = r10[r6]
            java.lang.String r1 = r5.getName()
            java.lang.String r4 = "it.name"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
            java.lang.String r0 = ".zip"
            r3 = 2
            r2 = 0
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r1, r0, r7, r3, r2)
            if (r0 != 0) goto L6d
            java.lang.String r1 = r5.getName()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
            java.lang.String r0 = ".wasm"
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r1, r0, r7, r3, r2)
            if (r0 == 0) goto L70
        L6d:
            r9.add(r5)
        L70:
            int r6 = r6 + 1
            goto L47
        L73:
            com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
            java.lang.Class<com.minigame.merge.miniapphost.ubasicbase.stark.common.bdp.IBdpWebGLService> r0 = com.minigame.merge.miniapphost.ubasicbase.stark.common.bdp.IBdpWebGLService.class
            com.bytedance.bdp.bdpbase.service.IBdpService r0 = r1.getService(r0)
            com.minigame.merge.miniapphost.ubasicbase.stark.common.bdp.IBdpWebGLService r0 = (com.minigame.merge.miniapphost.ubasicbase.stark.common.bdp.IBdpWebGLService) r0
            java.lang.String r0 = r0.getPackageDir(r14, r5, r4)
            goto L2e
        L84:
            java.util.Iterator r4 = r9.iterator()
        L88:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto La1
            java.lang.Object r3 = r4.next()
            java.io.File r3 = (java.io.File) r3
            long r1 = r3.lastModified()
            int r0 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r0 <= 0) goto L88
            long r11 = r3.lastModified()
            goto L88
        La1:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.BdpScGameServiceImpl.getLatestPkgUpdateTime(java.lang.String):long");
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public Object createStarkJsLoader(Context context, Object jsRuntime) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jsRuntime, "jsRuntime");
        return new StarkJsLoader(context, (JsRuntime) jsRuntime);
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public void deleteLowVerPkg(String appId, String latestVersion) {
        Object next;
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(latestVersion, "latestVersion");
        StarkGameManager.LIZ.getClass();
        StarkGameManager.LIZJ = ProcessUtil.isMainProcess(HostAppInfoUtil.getHostApplication());
        Context context = C473470Iak.LIZ();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        if (!C491680J9v.LJI(C480980Imr.LJI(context)) && !C491680J9v.LJI(C480980Imr.LJFF(context))) {
            BdpLogger.i("StarkClean", "startCleanRoutine skipped if StarkContainer isn't exist");
            return;
        }
        StarkGameManager.LIZIZ.getClass();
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
        if (gameInfo == null) {
            return;
        }
        StarkGameManager.LIZ.getClass();
        if (StarkGameManager.LIZ(gameInfo)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Skip deletePkg ");
            sb.append(gameInfo);
            sb.append(" since game is running");
            BdpLogger.w("StarkClean", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Start deletePkg ");
        sb2.append(gameInfo);
        BdpLogger.i("StarkClean", StringBuilderCache.release(sb2));
        C480960Imp.LIZ(gameInfo).LIZIZ(latestVersion);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("startCleanLowVerUnityGamePkg appId: ");
        sb3.append(appId);
        BdpLogger.i("StarkClean", StringBuilderCache.release(sb3));
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public void cacheNativeEvent(BdpAppContext appContext, String eventName, JSONObject param) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(param, "param");
        C0JFO.LJI(appContext).addCacheEvent(eventName, param);
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public void callbackUnionGroup(String funcName, String type, JSONObject callbackData) {
        Intrinsics.checkNotNullParameter(funcName, "funcName");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(callbackData, "callbackData");
        GroupModule groupModule = C0JFO.LJIJJLI;
        if (groupModule != null) {
            groupModule.unionGroupCallback(funcName, type, callbackData);
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public String getPackageDir(String appId, String versionType, String version) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(versionType, "versionType");
        Intrinsics.checkNotNullParameter(version, "version");
        StarkWebGLPaths starkWebGLPaths = StarkWebGLPaths.INSTANCE;
        if (starkWebGLPaths.getDataRootDir(appId).length() == 0) {
            Context contextLIZ = C473470Iak.LIZ();
            Intrinsics.checkNotNullExpressionValue(contextLIZ, "getApplicationContext()");
            starkWebGLPaths.init(contextLIZ, appId, versionType, version, null, false);
        }
        return ((IBdpWebGLService) BdpManager.getInst().getService(IBdpWebGLService.class)).getPackageDir(appId, versionType, version);
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public void preload(List<? extends BdpAppPreloadEntity> list, ExtraParams extraParams, Object obj) {
        Integer numValueOf;
        String str = this.sTAG;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload start ");
        PreloadTask.PreloadStateListener preloadStateListener = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i(str, objArr);
        if (obj instanceof PreloadTask.PreloadStateListener) {
            preloadStateListener = (PreloadTask.PreloadStateListener) obj;
        }
        UnityGamePreloadManager.startPreloadUnityGame(list, extraParams, preloadStateListener);
    }

    @Override // com.bytedance.minigame.merge.appbase.sc.IBdpScGameService
    public Chain<Unit> preloadWebglBundle(Context context, Object miniAppFileDao, Object jsRuntime) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(miniAppFileDao, "miniAppFileDao");
        Intrinsics.checkNotNullParameter(jsRuntime, "jsRuntime");
        BdpLogger.i(this.sTAG, "preload package to jsc start");
        return UnityGameWebGLPrePackageLoadLauncher.Companion.preloadPackage(context, (MiniAppFileDao) miniAppFileDao, (TMGRuntime) jsRuntime);
    }

    private final long getSizeInRootDir(String str, String str2, String str3) {
        File[] fileArrListFiles = new File(str).listFiles();
        long fileSize = 0;
        if (fileArrListFiles != null) {
            ArrayList arrayList = new ArrayList();
            for (File file : fileArrListFiles) {
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "it.name");
                if (StringsKt__StringsJVMKt.startsWith$default(name, "tt", false, 2, null)) {
                    arrayList.add(file);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                File[] fileArrListFiles2 = ((File) it.next()).listFiles();
                if (fileArrListFiles2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (File file2 : fileArrListFiles2) {
                        if (Intrinsics.areEqual(file2.getName(), "current") || Intrinsics.areEqual(file2.getName(), "latest") || Intrinsics.areEqual(file2.getName(), "local") || Intrinsics.areEqual(file2.getName(), "audit") || Intrinsics.areEqual(file2.getName(), "preview")) {
                            arrayList2.add(file2);
                        }
                    }
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        File[] fileArrListFiles3 = ((File) it2.next()).listFiles();
                        if (fileArrListFiles3 != null) {
                            ArrayList arrayList3 = new ArrayList();
                            for (File file3 : fileArrListFiles3) {
                                if (str2 == null || str2.length() == 0 || Intrinsics.areEqual(file3.getName(), str2)) {
                                    arrayList3.add(file3);
                                }
                            }
                            Iterator it3 = arrayList3.iterator();
                            while (it3.hasNext()) {
                                File file4 = (File) it3.next();
                                if (!Intrinsics.areEqual(file4.getName(), str3)) {
                                    fileSize += IOUtils.getFileSize(file4);
                                }
                            }
                        }
                    }
                }
            }
        }
        return fileSize;
    }
}
