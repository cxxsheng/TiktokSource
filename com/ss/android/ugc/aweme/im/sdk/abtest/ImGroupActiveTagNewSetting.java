package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.AnonymousClass0339;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@SettingsKey("im_active_tag_v2_config")
/* loaded from: classes12.dex */
public final class ImGroupActiveTagNewSetting {

    @Group(isDefault = true)
    public static final AnonymousClass0339 LIZ = new AnonymousClass0339(true, 30);
    public static final Lazy LIZIZ;
    public static final int LIZJ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(607));
        LIZIZ = lazy;
        lazy.getValue().getClass();
        LIZJ = ((AnonymousClass0339) lazy.getValue()).LIZIZ();
    }
}
