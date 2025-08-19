package com.ss.android.ugc.aweme.commerce.sdk.mall.popupwindow;

import X.C01IH;
import X.C01II;
import X.C01ZA;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class MallTeachPopupWindowManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MallTeachPopupWindowManager$config$2) new Function0<C01IH>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.popupwindow.MallTeachPopupWindowManager$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C01IH invoke() {
            C01ZA.LIZ.getClass();
            return C01II.LIZ;
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((MallTeachPopupWindowManager$keva$2) new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.popupwindow.MallTeachPopupWindowManager$keva$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Keva invoke() {
            return Keva.getRepo("mall_teach_window_repo");
        }
    });
}
