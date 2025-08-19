package com.ss.android.ugc.aweme.im.service.experiment;

import X.C1081390e8c;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@ABKey("im_share_panel_more_friend_btn_config")
/* loaded from: classes18.dex */
public final class ImSharePanelMoreBtnExp {

    @Group(isDefault = true, value = "对照组")
    public static final C1081390e8c LIZ = new C1081390e8c(Boolean.FALSE, Boolean.FALSE, "更多朋友");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(509));

    @JvmStatic
    public static final C1081390e8c LIZ() {
        C1081390e8c c1081390e8c = (C1081390e8c) LIZIZ.getValue();
        if (c1081390e8c == null) {
            return LIZ;
        }
        return c1081390e8c;
    }
}
