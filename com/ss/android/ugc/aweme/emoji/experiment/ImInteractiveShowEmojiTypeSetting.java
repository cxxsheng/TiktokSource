package com.ss.android.ugc.aweme.emoji.experiment;

import X.C319700CYj;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.LinkedHashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;

@SettingsKey("im_support_interactive_emoji_type_config")
/* loaded from: classes53.dex */
public final class ImInteractiveShowEmojiTypeSetting {

    @Group(isDefault = true, value = "默认无")
    public static final C319700CYj LIZ = LIZ();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(739));

    public static C319700CYj LIZ() {
        C319700CYj c319700CYj = new C319700CYj(null);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(0);
        linkedHashSet.add(1);
        linkedHashSet.add(2);
        linkedHashSet.add(4);
        linkedHashSet.add(5);
        c319700CYj.LIZIZ(linkedHashSet);
        return c319700CYj;
    }
}
