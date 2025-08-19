package com.ss.android.ugc.aweme.tools.infini.generictemplate.config;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("tools_edit_one_click_film_support_follow_template")
/* loaded from: classes11.dex */
public final class EditOneClickFilmSupportFollowTemplate {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(616));

    @JvmStatic
    public static final boolean LIZ() {
        if (((Boolean) LIZ.getValue()).booleanValue() && ((Boolean) MixMaterialEditOneClickFilm.LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }
}
