package com.ss.android.ugc.aweme.privacy.publish;

import X.C118W;
import X.C19362310iI;
import X.C19903412nN;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@SettingsKey("publish_permission_type_downgrade")
/* loaded from: classes44.dex */
public final class PublishPermissionTypeDowngrade {

    @Group(isDefault = true, value = "默认为私密")
    public static final C19903412nN LIZ = new C19903412nN(1, 1);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS346S0000000_48.get$arr$(489));

    public static int LIZ() {
        Lazy lazy = LIZIZ;
        if (((C19903412nN) lazy.getValue()).LIZJ() != 163 && ((C19903412nN) lazy.getValue()).LIZJ() != 2) {
            return ((C19903412nN) lazy.getValue()).LIZJ();
        }
        if (!C19362310iI.LIZIZ.LJIIIIZZ() || !C118W.LIZIZ.LJFF()) {
            return 2;
        }
        return 163;
    }
}
