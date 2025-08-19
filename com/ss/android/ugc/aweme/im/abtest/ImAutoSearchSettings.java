package com.ss.android.ugc.aweme.im.abtest;

import X.C368330EPk;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;

@SettingsKey("im_auto_search_settings")
/* loaded from: classes54.dex */
public final class ImAutoSearchSettings {

    @Group(isDefault = true, value = "默认长度限制为20")
    public static final C368330EPk LIZ = new C368330EPk(20);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(194));

    public static int LIZ() {
        return ((C368330EPk) LIZIZ.getValue()).LIZ();
    }
}
