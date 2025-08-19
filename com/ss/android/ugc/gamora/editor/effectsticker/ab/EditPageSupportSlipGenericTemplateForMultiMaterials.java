package com.ss.android.ugc.gamora.editor.effectsticker.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;

@ABKey("edit_page_slip_support_generic_template_for_multi_materials")
/* loaded from: classes11.dex */
public final class EditPageSupportSlipGenericTemplateForMultiMaterials {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(887));

    @JvmStatic
    public static final boolean LIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (((Boolean) LIZ.getValue()).booleanValue() && CreationReviewerExtKt.h(creationData)) {
            return true;
        }
        return false;
    }
}
