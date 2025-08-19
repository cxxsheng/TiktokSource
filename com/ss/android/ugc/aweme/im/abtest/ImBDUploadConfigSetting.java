package com.ss.android.ugc.aweme.im.abtest;

import X.C21442518p2;
import X.C21442618p3;
import X.C21442718p4;
import X.C21443018p7;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@SettingsKey("im_next_generation_upload_config")
/* loaded from: classes40.dex */
public final class ImBDUploadConfigSetting {

    @Group(isDefault = true)
    public static final C21443018p7 LIZ = new C21443018p7(new C21442618p3("i.snssdk.com", 2, 10, 1, 2, 5, 1, 0), new C21442518p2("vas-lf-x.douyin.com", 2, 1, 40, 524288, 2, 30, 6, 40, 10000, 1, 1, 0, true), new C21442718p4("vas-lf-x.douyin.com", 2, 1, 40, 1048576, 524288, 2, 30, 6, 40, 10000, 1, 1, 0));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS342S0000000_44.get$arr$(661));

    public static C21443018p7 LIZ() {
        return (C21443018p7) LIZIZ.getValue();
    }
}
