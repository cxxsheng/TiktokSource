package com.bytedance.locallife.tempo2.view.css;

import X.C0HG4;
import X.InterfaceC838550WoE;
import android.content.Context;
import android.graphics.Typeface;
import android.util.Base64;
import android.util.Pair;
import androidx.collection.RenamedLruCache;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.tempo2.log.LogMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes14.dex */
public final class FontManager {
    public static final FontManager LIZ = new FontManager();
    public static final RenamedLruCache<String, Typeface> LIZIZ = new RenamedLruCache<>(10);

    public static Typeface LIZIZ(String str, File file, LogMonitor logMonitor) {
        try {
            Typeface typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile = GlobalProxyLancet.com_bytedance_sysoptimizer_TypeFaceLancet_createFromFile(file);
            if (typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile == null) {
                typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile = Typeface.defaultFromStyle(0);
            }
            Intrinsics.checkNotNullExpressionValue(typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile, "{\n            Typeface.c…ypeface.NORMAL)\n        }");
            return typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.v.css.FontManager", "safeCreateTypefaceFromFile", "java/lang/Throwable", ProfileManager.VERSION);
            if (logMonitor != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("字体资源[");
                sb.append(str);
                sb.append("]IO读取失败");
                logMonitor.logLoadWarn(-511, StringBuilderCache.release(sb), new Pair<>("name", str));
            }
            Typeface typefaceDefaultFromStyle = Typeface.defaultFromStyle(0);
            Intrinsics.checkNotNullExpressionValue(typefaceDefaultFromStyle, "{\n            lohMonitor…ypeface.NORMAL)\n        }");
            return typefaceDefaultFromStyle;
        }
    }

    public static void LIZ(Context context, String uri, LogMonitor logMonitor, InterfaceC838550WoE listener) {
        Object objCreateFailure;
        Object objCreateFailure2;
        Typeface typefaceLIZIZ;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Typeface typeface = LIZIZ.get(uri);
        if (typeface != null) {
            listener.LIZ(typeface);
            return;
        }
        if (context == null) {
            listener.fail();
            return;
        }
        try {
            File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "tempo_font_base_dir");
            if (!file.exists()) {
                file.mkdirs();
            }
            String strLIZ = C0HG4.LIZ(uri);
            if (strLIZ == null) {
                byte[] bytes = uri.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                strLIZ = Base64.encodeToString(bytes, 0);
            }
            objCreateFailure = new File(file, strLIZ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.v.css.FontManager", "loadTypeface", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            String message = thM1869exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "null";
            }
            if (logMonitor != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("字体文件创建失败：");
                sb.append(message);
                logMonitor.logLoadWarn(-511, StringBuilderCache.release(sb), new Pair<>("name", uri), new Pair<>(MiPushCommandMessage.KEY_REASON, message));
            }
            objCreateFailure = null;
        }
        File file2 = (File) objCreateFailure;
        if (file2 == null) {
            listener.fail();
            return;
        }
        try {
            objCreateFailure2 = Boolean.valueOf(file2.exists());
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.lo.tempo2.v.css.FontManager", "isExistSafely", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure2) != null) {
            objCreateFailure2 = Boolean.FALSE;
        }
        if (((Boolean) objCreateFailure2).booleanValue()) {
            synchronized (LIZ) {
                typefaceLIZIZ = LIZIZ(uri, file2, logMonitor);
            }
            LIZIZ.put(uri, typefaceLIZIZ);
            listener.LIZ(typefaceLIZIZ);
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new FontManager$loadTypeface$1(uri, logMonitor, listener, file2, null), 2, null);
    }
}
