package com.bytedance.squirtle.security.deeplink.impl.config;

import X.C1241170iIK;
import X.C1242220iK1;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import kotlin.Pair;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes21.dex */
public final class StrategyPrefetchV2 {
    public static boolean LIZ;
    public static C1241170iIK LIZIZ;
    public static final StrategyPrefetchV2 LIZJ = new StrategyPrefetchV2();

    public static Pair LIZIZ(Context context) {
        BufferedReader bufferedReader;
        JsonObject asJsonObject;
        try {
            InputStream inputStreamOpen = context.getAssets().open("roma_schema_config_v2.json");
            Intrinsics.checkExpressionValueIsNotNull(inputStreamOpen, "context.assets.open(ROMA_FILE)");
            Reader inputStreamReader = new InputStreamReader(inputStreamOpen, Charsets.UTF_8);
            if (inputStreamReader instanceof BufferedReader) {
                bufferedReader = (BufferedReader) inputStreamReader;
            } else {
                bufferedReader = new BufferedReader(inputStreamReader, 8192);
            }
            try {
                String text = TextStreamsKt.readText(bufferedReader);
                CloseableKt.closeFinally(bufferedReader, null);
                JsonElement jsonElementLIZLLL = C1242220iK1.LIZLLL(text);
                if (jsonElementLIZLLL != null) {
                    asJsonObject = jsonElementLIZLLL.getAsJsonObject();
                    if (asJsonObject == null) {
                    }
                    JsonElement jsonElement = asJsonObject.get("conf_version");
                    Intrinsics.checkExpressionValueIsNotNull(jsonElement, "originConf.get(LOCAL_FILE_KEY_CONFIG_VERSION)");
                    return new Pair(Long.valueOf(jsonElement.getAsLong()), C1242220iK1.LJ(asJsonObject.get("roma_schema_config_v2")));
                }
                asJsonObject = null;
                Intrinsics.throwNpe();
                JsonElement jsonElement2 = asJsonObject.get("conf_version");
                Intrinsics.checkExpressionValueIsNotNull(jsonElement2, "originConf.get(LOCAL_FILE_KEY_CONFIG_VERSION)");
                return new Pair(Long.valueOf(jsonElement2.getAsLong()), C1242220iK1.LJ(asJsonObject.get("roma_schema_config_v2")));
            } finally {
                th = th;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.dee.im.con1.StrategyPrefetchV2", "getSourceFromLocal", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static String LIZJ(File file) {
        BufferedReader bufferedReader;
        file.exists();
        try {
            Reader inputStreamReader = new InputStreamReader(new FileInputStream(file.getAbsolutePath()), Charsets.UTF_8);
            if (inputStreamReader instanceof BufferedReader) {
                bufferedReader = (BufferedReader) inputStreamReader;
            } else {
                bufferedReader = new BufferedReader(inputStreamReader, 8192);
            }
            try {
                String text = TextStreamsKt.readText(bufferedReader);
                CloseableKt.closeFinally(bufferedReader, null);
                return text;
            } finally {
                th = th;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.dee.im.con1.StrategyPrefetchV2", "getSourceFromPath", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ed  */
    /* JADX WARN: Type inference failed for: r0v19, types: [T, X.0iIK] */
    /* JADX WARN: Type inference failed for: r0v33, types: [T, X.0iIK] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(android.content.Context r20, java.lang.String r21, final java.lang.Long r22) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.squirtle.security.deeplink.impl.config.StrategyPrefetchV2.LIZLLL(android.content.Context, java.lang.String, java.lang.Long):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0177 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[LOOP:0: B:34:0x0087->B:120:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1241170iIK LIZ(long r21, X.C1241160iIJ r23, java.lang.String r24, boolean r25, boolean r26) {
        /*
            Method dump skipped, instructions count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.squirtle.security.deeplink.impl.config.StrategyPrefetchV2.LIZ(long, X.0iIJ, java.lang.String, boolean, boolean):X.0iIK");
    }
}
