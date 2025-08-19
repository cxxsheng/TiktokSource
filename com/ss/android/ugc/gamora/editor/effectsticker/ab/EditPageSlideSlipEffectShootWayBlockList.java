package com.ss.android.ugc.gamora.editor.effectsticker.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@ABKey("edit_page_support_slide_effect_block_by_shoot_way")
/* loaded from: classes9.dex */
public final class EditPageSlideSlipEffectShootWayBlockList {

    @Group(isDefault = true, value = "不屏蔽")
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.emptyList();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(822));

    @JvmStatic
    public static final boolean LIZ(String str) {
        List list;
        if (str == null) {
            return false;
        }
        Lazy lazy = LIZIZ;
        List list2 = (List) lazy.getValue();
        if (list2 == null || list2.isEmpty() || (list = (List) lazy.getValue()) == null || !list.contains(str)) {
            return false;
        }
        return true;
    }
}
