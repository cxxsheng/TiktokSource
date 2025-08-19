package com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.ability.latch;

import X.AbstractC1537740q0f;
import X.C1537710q0c;
import X.C1537720q0d;
import X.C1537750q0g;
import X.C1537760q0h;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.annie.resource.ResourceLoaderHelper;
import com.bytedance.android.latch.LatchOptions;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.net.URI;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes26.dex */
public final class AnnieXLatchScriptContentLoader implements LatchOptions.ScriptContentLoader {
    @Override // com.bytedance.android.latch.LatchOptions.ScriptContentLoader
    public final void LIZ(Context context, AbstractC1537740q0f input, Function2<? super String, ? super LatchOptions.ScriptContentLoader.Source, Unit> callback) throws Throwable {
        String strRelease;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(callback, "callback");
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("com.bytedance.android.live.livehybrid.middleware.lite.impl.annieXLatch.AnnieXLatchScriptContentLoader load ");
        sb.append(input.LIZ);
        String strRelease2 = StringBuilderCache.release(sb);
        String strLIZ = null;
        hybridLogger.getClass();
        HybridLogger.LIZIZ("AnnieXLatchService", strRelease2, null, null);
        C1537710q0c c1537710q0cLIZ = C1537720q0d.LIZ(input.LIZ);
        if (input instanceof C1537750q0g) {
            String str = input.LIZ;
            Uri uri = Uri.parse(str);
            String path = uri.getPath();
            if (path != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("com.bytedance.android.live.livehybrid.middleware.lite.impl.annieXLatch.AnnieXLatchScriptContentLoader loadInitScript...pageUrl: ");
                sb2.append(str);
                sb2.append(", pagePath: ");
                sb2.append(path);
                HybridLogger.LIZIZ("AnnieXLatchService", StringBuilderCache.release(sb2), null, null);
                if (StringsKt__StringsJVMKt.endsWith$default(path, "template.js", false, 2, null)) {
                    Intrinsics.checkNotNull(uri);
                    if (c1537710q0cLIZ != null) {
                        strLIZ = c1537710q0cLIZ.LIZ();
                    }
                    Uri.Builder builderBuildUpon = uri.buildUpon();
                    if (strLIZ != null && strLIZ.length() != 0) {
                        strRelease = new URI(path).resolve(strLIZ).toString();
                    } else {
                        String str2 = ResourceLoaderHelper.LIZIZ(str, path).LIZJ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        String strSubstring = path.substring(0, path.length() - str2.length());
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        sb3.append(strSubstring);
                        sb3.append("latch.init.js");
                        strRelease = StringBuilderCache.release(sb3);
                    }
                    String string = builderBuildUpon.path(strRelease).build().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    LIZIZ(input.LIZ, string, callback, c1537710q0cLIZ);
                    return;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("Unsupported page url: ");
                sb4.append(str);
                String strRelease3 = StringBuilderCache.release(sb4);
                strRelease3.toString();
                throw new IllegalStateException(strRelease3);
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("No path in url: ");
            sb5.append(str);
            String strRelease4 = StringBuilderCache.release(sb5);
            strRelease4.toString();
            throw new IllegalStateException(strRelease4);
        }
        if (input instanceof C1537760q0h) {
            Uri uri2 = Uri.parse(input.LIZ);
            String path2 = uri2.getPath();
            if (path2 != null) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("com.bytedance.android.live.livehybrid.middleware.lite.impl.annieXLatch.AnnieXLatchScriptContentLoader loadPrefetchScript...pageUrl: ");
                sb6.append(input.LIZ);
                sb6.append(", pagePath: ");
                sb6.append(path2);
                HybridLogger.LIZIZ("AnnieXLatchService", StringBuilderCache.release(sb6), null, null);
                if (StringsKt__StringsJVMKt.endsWith$default(path2, "template.js", false, 2, null)) {
                    Uri.Builder builderBuildUpon2 = uri2.buildUpon();
                    StringBuilder sb7 = StringBuilderCache.get();
                    String strSubstring2 = path2.substring(0, path2.length() - 11);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    sb7.append(strSubstring2);
                    sb7.append("prefetch.js");
                    String string2 = builderBuildUpon2.path(StringBuilderCache.release(sb7)).build().toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    LIZIZ(input.LIZ, string2, callback, c1537710q0cLIZ);
                    return;
                }
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("Unsupported page url: ");
                sb8.append(input.LIZ);
                String strRelease5 = StringBuilderCache.release(sb8);
                strRelease5.toString();
                throw new IllegalStateException(strRelease5);
            }
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("No path in url: ");
            sb9.append(input.LIZ);
            String strRelease6 = StringBuilderCache.release(sb9);
            strRelease6.toString();
            throw new IllegalStateException(strRelease6);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.String r14, java.lang.String r15, kotlin.jvm.functions.Function2<? super java.lang.String, ? super com.bytedance.android.latch.LatchOptions.ScriptContentLoader.Source, kotlin.Unit> r16, X.C1537710q0c r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.ability.latch.AnnieXLatchScriptContentLoader.LIZIZ(java.lang.String, java.lang.String, kotlin.jvm.functions.Function2, X.0q0c):void");
    }
}
