package com.bytedance.minigame.webglgame.localtest;

import X.C1267430iyg;
import X.C472330IXk;
import X.C480980Imr;
import X.C491680J9v;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.bdp.unitycontainer.utils.ZipUtils;
import com.bytedance.minigame.stark.container.utils.JsonConverter;
import com.bytedance.minigame.webglgame.storage.StarkWebGLPaths;
import com.google.gson.JsonObject;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class StarkWebGLLocalTest {
    public static final StarkWebGLLocalTest INSTANCE = new StarkWebGLLocalTest();

    private final String localTestFilePath() {
        return C480980Imr.LIZIZ(StarkWebGLPaths.INSTANCE.getLocalTestDir(), "main.zip");
    }

    public final boolean prepareForLocalTest() {
        String strLocalTestFilePath = localTestFilePath();
        if (C1267430iyg.LIZ(strLocalTestFilePath)) {
            StarkWebGLPaths starkWebGLPaths = StarkWebGLPaths.INSTANCE;
            String strLIZIZ = C480980Imr.LIZIZ(starkWebGLPaths.getLocalTestDir(), "main");
            if (unzipFile(strLocalTestFilePath, strLIZIZ)) {
                String strLIZIZ2 = C480980Imr.LIZIZ(strLIZIZ, "scwebgl.json");
                if (!C1267430iyg.LIZ(strLIZIZ2)) {
                    BdpLogger.e("StarkWebGLLocalTest", "invalid package file, scwebgl.json not exist");
                    return false;
                }
                String content = C491680J9v.LJIIIIZZ(strLIZIZ2);
                String strLIZIZ3 = C480980Imr.LIZIZ(strLIZIZ, "scwebgl-bundles.js");
                Intrinsics.checkNotNullExpressionValue(content, "content");
                if (generateStarkWebGLBundleInfos(content, strLIZIZ3)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("set webgl package dir: ");
                    sb.append(strLIZIZ);
                    BdpLogger.d("StarkWebGLLocalTest", StringBuilderCache.release(sb));
                    BdpLogger.i("StarkWebGLLocalTest", "running webgl in local test mode.");
                    starkWebGLPaths.setLocalTestPackageDir(strLIZIZ);
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean checkIsLocalTest(MiniAppFileDao miniAppFileDao) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("local test: ");
        sb.append(C472330IXk.LIZLLL(miniAppFileDao));
        sb.append(", local test path: ");
        sb.append(localTestFilePath());
        sb.append(", exist: ");
        sb.append(C1267430iyg.LIZ(localTestFilePath()));
        BdpLogger.d("StarkWebGLLocalTest", StringBuilderCache.release(sb));
        if (C472330IXk.LIZLLL(miniAppFileDao) && C1267430iyg.LIZ(localTestFilePath())) {
            return true;
        }
        return false;
    }

    private final boolean unzipFile(String str, String str2) throws IOException {
        C491680J9v.LIZLLL(new File(str2));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unzip ");
        sb.append(str);
        sb.append(" to ");
        sb.append(str2);
        sb.append("...");
        BdpLogger.i("StarkWebGLLocalTest", StringBuilderCache.release(sb));
        C491680J9v.LIZIZ(str2);
        boolean zUnzipV2 = ZipUtils.unzipV2(new File(str), new File(str2));
        if (zUnzipV2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("unzip ");
            sb2.append(str);
            sb2.append(" succeed");
            BdpLogger.d("StarkWebGLLocalTest", StringBuilderCache.release(sb2));
            return zUnzipV2;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("unzip ");
        sb3.append(str);
        sb3.append(" failed");
        BdpLogger.e("StarkWebGLLocalTest", StringBuilderCache.release(sb3));
        return zUnzipV2;
    }

    private final boolean generateStarkWebGLBundleInfos(String str, String str2) throws Throwable {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("webgl config info: ");
        sb.append(str);
        BdpLogger.d("StarkWebGLLocalTest", StringBuilderCache.release(sb));
        JsonObject jsonObject = (JsonObject) JsonConverter.fromJson(str, JsonObject.class);
        if (jsonObject != null && jsonObject.isJsonObject()) {
            if (jsonObject.has("data") && jsonObject.has("code") && jsonObject.has("framework")) {
                jsonObject.addProperty("streamingAssetsUrl", C480980Imr.LIZIZ("scfile://pkg", "StreamingAssets"));
                jsonObject.addProperty("isLocalTest", Boolean.TRUE);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("const starkWebGLBundleInfos = ");
                sb2.append(jsonObject);
                sb2.append(";\nObject.assign(globalThis, { starkWebGLBundleInfos });");
                String strRelease = StringBuilderCache.release(sb2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("write ");
                sb3.append(strRelease);
                sb3.append(" to ");
                sb3.append(str2);
                sb3.append("...");
                BdpLogger.i("StarkWebGLLocalTest", StringBuilderCache.release(sb3));
                boolean zLJIIIZ = C491680J9v.LJIIIZ(str2, strRelease);
                if (!zLJIIIZ) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("write to ");
                    sb4.append(str2);
                    sb4.append(" failed");
                    BdpLogger.e("StarkWebGLLocalTest", StringBuilderCache.release(sb4));
                }
                return zLJIIIZ;
            }
            BdpLogger.e("StarkWebGLLocalTest", "invalid json content");
            return false;
        }
        BdpLogger.e("StarkWebGLLocalTest", "invalid json");
        return false;
    }
}
