package com.bytedance.android.livesdk.livecommerce.utils;

import com.GlobalProxyLancet;
import java.io.File;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.BuildersKt;

/* loaded from: classes53.dex */
public final class FileUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static Object LIZ(String str, Continuation continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new FileUtils$base64ToByteArray$2(str, 0, null), continuation);
    }

    public static Object LIZIZ(File file, Continuation continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new FileUtils$encodeFileToBase64$2(file, null), continuation);
    }
}
