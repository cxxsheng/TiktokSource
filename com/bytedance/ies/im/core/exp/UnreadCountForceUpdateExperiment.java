package com.bytedance.ies.im.core.exp;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("imsdk_unread_count_force_update")
/* loaded from: classes.dex */
public final class UnreadCountForceUpdateExperiment {

    @Group(isDefault = true, value = "false")
    public static final boolean DEFAULT = false;
    public static final UnreadCountForceUpdateExperiment INSTANCE = new UnreadCountForceUpdateExperiment();

    @Group("true")
    public static final boolean ENABLE_EXP = true;
    public static final Lazy isEnable$delegate = LazyKt__LazyJVMKt.lazy((AnonymousClass2) new Function0<Boolean>() { // from class: com.bytedance.ies.im.core.exp.UnreadCountForceUpdateExperiment.isEnable.2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "imsdk_unread_count_force_update", 31744, false));
        }
    });

    @JvmStatic
    public static /* synthetic */ void isEnable$annotations() {
    }

    public final boolean getDEFAULT() {
        return DEFAULT;
    }

    public final boolean getENABLE_EXP() {
        return ENABLE_EXP;
    }

    public static final boolean isEnable() {
        return ((Boolean) isEnable$delegate.getValue()).booleanValue();
    }
}
