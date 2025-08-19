package com.ss.android.ugc.aweme.push;

import X.C784080UiZ;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

@ABKey("back_strategy_handler_list_config")
/* loaded from: classes13.dex */
public final class BackStrategyHandlerListAB {

    @Group("默认的黑名单策略")
    public static final C784080UiZ LIZ = new C784080UiZ();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(844));

    public static boolean LIZ(Uri uri) {
        String queryParameter;
        if (uri != null && (queryParameter = uri.getQueryParameter("gd_label")) != null) {
            try {
                Iterator<String> it = ((C784080UiZ) LIZIZ.getValue()).LIZ().iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    String next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    if (StringsKt__StringsKt.contains$default((CharSequence) queryParameter, (CharSequence) next, false, 2, (Object) null)) {
                        return true;
                    }
                }
                return false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pus.BackStrategyHandlerListAB", "ismat", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }
}
