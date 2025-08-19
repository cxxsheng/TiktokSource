package com.bytedance.user.engagement.sys.suggestion.oppo.card.util;

import X.C0I0H;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes3.dex */
public final class FileProviderHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static File LIZ(Context context, String str) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("seedling");
        sb.append((Object) File.separator);
        sb.append(str);
        File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir, StringBuilderCache.release(sb));
        if (!file.exists() && !file.mkdirs()) {
            return null;
        }
        return file;
    }

    public static void LIZIZ(String url, String featureName, C0I0H callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new FileProviderHelper$getImageUri$1(url, callback, featureName, null), 2, null);
    }
}
