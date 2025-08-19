package com.ss.android.ugc.aweme.closefriends.runtime.util;

import X.C0LBC;
import X.C1771850w6G;
import X.C387380F0r;
import X.InterfaceC371120Ea3;
import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* loaded from: classes2.dex */
public final class BitmapLoaderUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(155));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(156));

    public static int LIZIZ() {
        return ((Number) LIZIZ.getValue()).intValue();
    }

    public static Job LIZJ(Context context, List imagePathList, Function1 onLoadComplete) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imagePathList, "imagePathList");
        Intrinsics.checkNotNullParameter(onLoadComplete, "onLoadComplete");
        int iLIZIZ = LIZIZ();
        int iLIZIZ2 = LIZIZ();
        return BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new BitmapLoaderUtil$resizeBitmapList2$2(imagePathList, new ALambdaS892S0100000_8(onLoadComplete, (Function1<? super InterfaceC371120Ea3, C387380F0r>) 136), context, iLIZIZ, iLIZIZ2, null), 2, null);
    }

    public static Bitmap LIZ(int i, Context context, int i2, String str) {
        try {
            return C0LBC.LIZIZ(i, context, i2, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.clo.ru.uti.bit14", "dores9", "java/lang/Throwable", ProfileManager.VERSION);
            String message = th.getMessage();
            if (message == null) {
                message = "decodeBitmap exception";
            }
            C1771850w6G.LJII(message);
            return null;
        }
    }
}
