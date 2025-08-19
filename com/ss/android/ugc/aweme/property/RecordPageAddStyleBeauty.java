package com.ss.android.ugc.aweme.property;

import X.C700940RUr;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@ABKey("record_page_add_style_beauty")
/* loaded from: classes9.dex */
public final class RecordPageAddStyleBeauty {

    @Group(isDefault = true, value = "默认配置")
    public static final C700940RUr LIZ = new C700940RUr(false, "试试更多主题风格", 5000, true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(341));

    @JvmStatic
    public static final boolean LIZ() {
        return ((C700940RUr) LIZIZ.getValue()).LIZIZ();
    }
}
