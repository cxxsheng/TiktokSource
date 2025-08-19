package com.ss.android.ugc.aweme.ab;

import android.text.TextUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("ab_launch_snapshot_update_group_settings")
/* loaded from: classes.dex */
public final class ABLSExpIsUpdateGroupSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ABLSExpIsUpdateGroupSettings$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.ab.ABLSExpIsUpdateGroupSettings$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "ab_launch_snapshot_update_group_settings", 31744, false);
            if (!booleanValue) {
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                if (TextUtils.equals("local_test", appContextManager.getChannel()) || TextUtils.equals("qtp", appContextManager.getChannel())) {
                    return Boolean.TRUE;
                }
            }
            return Boolean.valueOf(booleanValue);
        }
    });

    public static final boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
