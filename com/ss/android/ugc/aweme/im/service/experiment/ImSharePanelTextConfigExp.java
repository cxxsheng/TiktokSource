package com.ss.android.ugc.aweme.im.service.experiment;

import X.C1HOC;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.Intrinsics;

@ABKey("im_share_panel_text_config")
/* loaded from: classes48.dex */
public final class ImSharePanelTextConfigExp {

    @Group(isDefault = true, value = "线上")
    public static final C1HOC LIZ = new C1HOC(Boolean.FALSE, "分享给", "分享评论给", "分享截图给", "分享此刻的想法", "我的关注", "私信", "互关的人");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(185));

    @JvmStatic
    public static final C1HOC LIZ() {
        C1HOC c1hoc = (C1HOC) LIZIZ.getValue();
        if (c1hoc == null) {
            return LIZ;
        }
        return c1hoc;
    }

    @JvmStatic
    public static final String LIZIZ(String originText, String str) {
        Intrinsics.checkNotNullParameter(originText, "originText");
        if (Intrinsics.areEqual(LIZ().LIZJ(), Boolean.TRUE) && str != null) {
            return str;
        }
        return originText;
    }
}
