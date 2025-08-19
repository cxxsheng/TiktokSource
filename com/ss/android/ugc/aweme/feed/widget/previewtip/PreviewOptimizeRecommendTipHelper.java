package com.ss.android.ugc.aweme.feed.widget.previewtip;

import X.C1FNU;
import X.InterfaceC916060Zpx;
import android.content.Context;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

/* loaded from: classes16.dex */
public final class PreviewOptimizeRecommendTipHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(888));

    public static String LIZ(Context context) {
        String string;
        C1FNU config;
        String strLIZJ;
        InterfaceC916060Zpx interfaceC916060Zpx = (InterfaceC916060Zpx) LIZ.getValue();
        if (interfaceC916060Zpx == null || (config = interfaceC916060Zpx.getConfig()) == null || (strLIZJ = config.LIZJ()) == null || strLIZJ.length() == 0) {
            if (context == null || (string = context.getString(R.string.__res_0x7f1151fb)) == null) {
                return "不喜欢直播内容？长按直播间可优化推荐";
            }
            return string;
        }
        return strLIZJ;
    }
}
