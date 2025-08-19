package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@ABKey("support_unify_aigc_edit_loading_effect_black_list")
/* loaded from: classes2.dex */
public final class SupportUnifyAIGCEditLoadingEffectBlackList {
    public static final SupportUnifyAIGCEditLoadingEffectBlackList INSTANCE = new SupportUnifyAIGCEditLoadingEffectBlackList();

    @Group("关闭")
    public static final List<String> DEFAULT = CollectionsKt__CollectionsKt.emptyList();
    public static final Lazy list$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(550));

    public final List<String> getDEFAULT() {
        return DEFAULT;
    }

    public final List<String> getList() {
        return (List) list$delegate.getValue();
    }
}
