package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("shopping_post_text_opt")
/* loaded from: classes.dex */
public final class ShoppingPostTextOpt {

    @Group("关闭")
    public static final boolean CLOSE = false;

    @Group(isDefault = true, value = "打开")
    public static final boolean OPEN = true;
    public static final ShoppingPostTextOpt INSTANCE = new ShoppingPostTextOpt();
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy((ShoppingPostTextOpt$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.setting.ShoppingPostTextOpt$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "shopping_post_text_opt", 31744, true));
        }
    });

    @JvmStatic
    public static /* synthetic */ void getEnable$annotations() {
    }

    public static final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }
}
