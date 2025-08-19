package com.ss.android.ugc.aweme.innerpush.api.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("inner_push_im_abort_opt")
/* loaded from: classes.dex */
public final class InnerPushIMAbortOpt {

    @Group(isDefault = true, value = "对照组")
    public static final int DEFAULT = 0;
    public static final InnerPushIMAbortOpt INSTANCE = new InnerPushIMAbortOpt();
    public static final Lazy expValue$delegate = LazyKt__LazyJVMKt.lazy((InnerPushIMAbortOpt$expValue$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushIMAbortOpt$expValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "inner_push_im_abort_opt", 31744, 0));
        }
    });

    private final int getExpValue() {
        return ((Number) expValue$delegate.getValue()).intValue();
    }

    @JvmStatic
    public static final boolean isOpen() {
        if (INSTANCE.getExpValue() != 0) {
            return true;
        }
        return false;
    }
}
