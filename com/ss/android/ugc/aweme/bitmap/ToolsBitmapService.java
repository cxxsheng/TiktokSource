package com.ss.android.ugc.aweme.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;

/* loaded from: classes10.dex */
public final class ToolsBitmapService implements ToolsBitmapServiceApi {
    public static final ToolsBitmapService LIZ = new ToolsBitmapService();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(14));

    @Override // com.ss.android.ugc.aweme.bitmap.ToolsBitmapServiceApi
    public final boolean LIZ(String str) {
        ToolsBitmapServiceApi toolsBitmapServiceApi = (ToolsBitmapServiceApi) LIZIZ.getValue();
        if (toolsBitmapServiceApi != null) {
            return toolsBitmapServiceApi.LIZ(str);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.bitmap.ToolsBitmapServiceApi
    public final Pair<Integer, Integer> LIZJ(String str) {
        Pair<Integer, Integer> pairLIZJ;
        ToolsBitmapServiceApi toolsBitmapServiceApi = (ToolsBitmapServiceApi) LIZIZ.getValue();
        if (toolsBitmapServiceApi == null || (pairLIZJ = toolsBitmapServiceApi.LIZJ(str)) == null) {
            return new Pair<>(0, 0);
        }
        return pairLIZJ;
    }

    @Override // com.ss.android.ugc.aweme.bitmap.ToolsBitmapServiceApi
    public final Bitmap LIZIZ(String str, BitmapFactory.Options options) {
        ToolsBitmapServiceApi toolsBitmapServiceApi = (ToolsBitmapServiceApi) LIZIZ.getValue();
        if (toolsBitmapServiceApi != null) {
            return toolsBitmapServiceApi.LIZIZ(str, options);
        }
        return null;
    }
}
