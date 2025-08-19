package com.ss.android.ugc.tools.utils;

import X.C527300KfN;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.ss.android.ugc.aweme.bitmap.ToolsBitmapServiceApi;
import kotlin.Pair;

/* loaded from: classes5.dex */
public final class ToolsLogServiceImpl implements ToolsBitmapServiceApi {
    public static volatile ToolsLogServiceImpl LIZ;

    public static ToolsLogServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (ToolsLogServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ToolsLogServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.bitmap.ToolsBitmapServiceApi
    public final boolean LIZ(String str) {
        return FileAdapterUtils.LJIJJLI(str);
    }

    @Override // com.ss.android.ugc.aweme.bitmap.ToolsBitmapServiceApi
    public final Pair<Integer, Integer> LIZJ(String str) {
        return C527300KfN.LIZJ(str);
    }

    @Override // com.ss.android.ugc.aweme.bitmap.ToolsBitmapServiceApi
    public final Bitmap LIZIZ(String str, BitmapFactory.Options options) {
        return FileAdapterUtils.LIZLLL(str, options);
    }
}
