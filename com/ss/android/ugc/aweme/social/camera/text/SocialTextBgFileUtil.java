package com.ss.android.ugc.aweme.social.camera.text;

import X.C1120920fAN;
import X.C1G59;
import X.C2252381Cz3;
import X.C2268221DjV;
import X.C2293861Ejl;
import X.C756860Tfl;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.util.Iterator;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.ranges.IntRange;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes2.dex */
public final class SocialTextBgFileUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        String strLIZIZ = C2252381Cz3.LIZIZ.LIZJ().LIZIZ();
        if (strLIZIZ == null) {
            return false;
        }
        boolean zLIZJ = FileUtils.LIZJ(strLIZIZ);
        C756860Tfl c756860Tfl = C756860Tfl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SocialTextBgUtil, fileExist = ");
        sb.append(zLIZJ);
        C1G59.LJIILIIL(c756860Tfl, StringBuilderCache.release(sb));
        return zLIZJ;
    }

    public static boolean LIZIZ(Context context) {
        int iIntValue = ((Number) SocialTextSaveTransparentFileCountSetting.LIZ.getValue()).intValue();
        Iterator it = SequencesKt___SequencesKt.onEach(CollectionsKt___CollectionsKt.asSequence(new IntRange(1, iIntValue)), AFLambdaS362S0000000_9.get$arr$(386)).iterator();
        while (it.hasNext()) {
            ((Number) it.next()).intValue();
            if (context != null) {
                C2252381Cz3 c2252381Cz3 = C2252381Cz3.LIZIZ;
                String strLIZIZ = c2252381Cz3.LIZJ().LIZIZ();
                if (strLIZIZ != null) {
                    C1G59.LJIILIIL(C756860Tfl.LIZIZ, "SocialTextBgUtil, saveTransparentFile remove previous file");
                    FileUtils.LJIJI(strLIZIZ);
                    c2252381Cz3.LIZJ().LJII("");
                }
                Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f085c0f);
                if (drawable == null) {
                    C1G59.LJIILIIL(C756860Tfl.LIZIZ, "SocialTextBgUtil, saveTransparentFile fail as ContextCompat.getDrawable return null");
                } else {
                    AhaUtil.Companion.getClass();
                    Bitmap bitmapLIZ = C1120920fAN.LIZ(drawable);
                    if (bitmapLIZ == null) {
                        C1G59.LJIILIIL(C756860Tfl.LIZIZ, "SocialTextBgUtil, saveTransparentFile fail as drawableToBitmap");
                    } else {
                        String strLJ = C2268221DjV.LIZ().LIZ().getFileProvider().LJ("social_text");
                        FileUtils.ensureDirExists(new File(strLJ));
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strLJ);
                        sb.append("bg_transparent.png");
                        String strRelease = StringBuilderCache.release(sb);
                        C756860Tfl c756860Tfl = C756860Tfl.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("SocialTextBgUtil, getFilePath = ");
                        sb2.append(strRelease);
                        C1G59.LJIILIIL(c756860Tfl, StringBuilderCache.release(sb2));
                        boolean zLJIILIIL = C2293861Ejl.LJIILIIL(bitmapLIZ, strRelease, Bitmap.CompressFormat.PNG, 100);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("SocialTextBgUtil, saveTransparentFile writeBitmapToFile result = ");
                        sb3.append(zLJIILIIL);
                        C1G59.LJIILIIL(c756860Tfl, StringBuilderCache.release(sb3));
                        if (zLJIILIIL) {
                            c2252381Cz3.LIZJ().LJII(strRelease);
                            C1G59.LJIILIIL(C756860Tfl.LIZIZ, "SocialTextBgUtil, Task succeeded.");
                            return true;
                        }
                    }
                }
            }
        }
        C756860Tfl c756860Tfl2 = C756860Tfl.LIZIZ;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("SocialTextBgUtil, Task failed after ");
        sb4.append(iIntValue);
        sb4.append(" attempts.");
        C1G59.LJIILIIL(c756860Tfl2, StringBuilderCache.release(sb4));
        return false;
    }
}
