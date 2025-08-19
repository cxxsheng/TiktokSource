package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("search_vision_multi_qrcode_enable_optimization2")
/* loaded from: classes.dex */
public final class SearchMultiQRCodeOptExp {
    public static final SearchMultiQRCodeOptExp INSTANCE = new SearchMultiQRCodeOptExp();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AnonymousClass2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.search.abtest.experiment.SearchMultiQRCodeOptExp.isOpen.2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_vision_multi_qrcode_enable_optimization2", 31744, false));
        }
    });

    public final boolean isOpen() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
