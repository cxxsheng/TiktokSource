package com.ss.android.ugc.aweme.interaction.bottombutton;

import X.C362401Md;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

@ABKey("social_bottom_button_reverse_config")
/* loaded from: classes.dex */
public final class SocialBottomActionReverseSetting {

    @Group(isDefault = true, value = "默认")
    public static final C362401Md LIZ = new C362401Md(CollectionsKt__CollectionsKt.emptyList());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((SocialBottomActionReverseSetting$value$2) new Function0<C362401Md>() { // from class: com.ss.android.ugc.aweme.interaction.bottombutton.SocialBottomActionReverseSetting$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C362401Md invoke() {
            ABManager aBManager = ABManager.getInstance();
            C362401Md c362401Md = SocialBottomActionReverseSetting.LIZ;
            C362401Md c362401Md2 = (C362401Md) aBManager.getValueSafely(true, "social_bottom_button_reverse_config", 31744, C362401Md.class, c362401Md);
            if (c362401Md2 != null) {
                return c362401Md2;
            }
            return c362401Md;
        }
    });
}
