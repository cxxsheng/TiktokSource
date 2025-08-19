package com.bytedance.ies.im.core.api.exp;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("im_sdk_init_context_op")
/* loaded from: classes.dex */
public final class ImSdkInitContextOpInternal {

    @Group(isDefault = true)
    public static final boolean DEFAULT = false;
    public static final ImSdkInitContextOpInternal INSTANCE = new ImSdkInitContextOpInternal();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy((ImSdkInitContextOpInternal$value$2) new Function0<Boolean>() { // from class: com.bytedance.ies.im.core.api.exp.ImSdkInitContextOpInternal$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_sdk_init_context_op", 31744, false));
        }
    });

    public final boolean getDEFAULT() {
        return DEFAULT;
    }

    public final boolean enable() {
        return getValue();
    }

    private final boolean getValue() {
        return ((Boolean) value$delegate.getValue()).booleanValue();
    }
}
