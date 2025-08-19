package com.ss.android.ugc.aweme.profile.settings;

import X.C960260azF;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("other_profile_relation_description_text")
/* loaded from: classes17.dex */
public final class RelationReasonFakeRefreshSetting {

    @Group
    public static final C960260azF LIZ = new C960260azF(true, "Ta 是你的朋友");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(806));

    @JvmStatic
    public static final boolean LIZ() {
        C960260azF c960260azF = (C960260azF) LIZIZ.getValue();
        if (c960260azF != null && c960260azF.LIZ()) {
            return true;
        }
        return false;
    }
}
