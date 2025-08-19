package com.ss.android.ugc.aweme.aicreation.utils;

import X.C0GE0;
import X.C1898770zOy;
import X.C1FEY;
import X.C1G59;
import X.C2268221DjV;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes2.dex */
public final class AILivePhotoWatermarkUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(67));
    public static final String LIZIZ;
    public static final String LIZJ;

    public static void LIZIZ() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AILivePhotoWatermarkUtils$preloadWatermarkImage$1(null), 3, null);
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1FEY.LJIIIIZZ);
        sb.append("ai_live_photo_image_cache/");
        String strRelease = StringBuilderCache.release(sb);
        LIZIZ = strRelease;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append("ai_live_photo_watermark.png");
        LIZJ = StringBuilderCache.release(sb2);
    }

    public static Bitmap LIZ() {
        File fileLIZ = C1898770zOy.LIZ(LIZJ, false);
        if (fileLIZ.exists()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(fileLIZ.getPath());
        }
        C1G59.LJIILJJIL(C0GE0.LIZIZ, "AILivePhotoWatermark", "no preloaded ai livephoto watermark, use build-in watermark");
        Resources resources = C2268221DjV.LIZIZ().getApplicationContext().getResources();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = false;
        return BitmapFactory.decodeResource(resources, R.drawable.__res_0x7f080380, options);
    }
}
