package com.ss.android.ugc.aweme.im.share.api.abtest;

import X.C1675490taq;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("im_share_icon_flip_exp")
/* loaded from: classes28.dex */
public final class IMShareIconFlipExp {

    @Group(isDefault = true, value = "线上样式")
    public static final C1675490taq LIZ = new C1675490taq(false, null, 16, "icon", null, "分享", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hot", "homepage_follow", "others_homepage", "general_search", "search_result"}), false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(452));

    public static C1675490taq LIZ() {
        return (C1675490taq) LIZIZ.getValue();
    }
}
