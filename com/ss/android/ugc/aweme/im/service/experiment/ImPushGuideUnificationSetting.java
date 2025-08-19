package com.ss.android.ugc.aweme.im.service.experiment;

import X.C15HP;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;

@ABKey("im_push_guide_unification_setting")
/* loaded from: classes38.dex */
public final class ImPushGuideUnificationSetting {

    @Group(isDefault = true, value = "对照组")
    public static final C15HP LIZ = new C15HP(true, 1, 1, 1, "https://p3.douyinpic.com/aweme-client-static-resource/after_reply_notice_icon_new@3x.png~tplv-obj.image");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(175));

    public static C15HP LIZ() {
        return (C15HP) LIZIZ.getValue();
    }
}
