package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@ABKey("support_unify_aigc_edit_loading_notice_btn_to_title")
/* loaded from: classes2.dex */
public final class SupportUnifyAIGCEditLoadingNoticeBtnToTitle {

    @Group("关闭")
    public static final boolean DEFAULT = false;

    @Group(isDefault = true, value = "开启")
    public static final boolean ENABLE = true;
    public static final SupportUnifyAIGCEditLoadingNoticeBtnToTitle INSTANCE = new SupportUnifyAIGCEditLoadingNoticeBtnToTitle();
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(551));

    public final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }
}
