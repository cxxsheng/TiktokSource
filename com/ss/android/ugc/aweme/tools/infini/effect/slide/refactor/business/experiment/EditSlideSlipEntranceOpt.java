package com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.experiment;

import X.C772200UAt;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("tools_edit_slide_slip_bottom_entrance_config")
/* loaded from: classes11.dex */
public final class EditSlideSlipEntranceOpt {

    @Group(isDefault = true, value = "线上")
    public static final C772200UAt LIZ = new C772200UAt(false, 0, "");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(609));

    @JvmStatic
    public static final String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tools_edit_slide_slip_bottom_entrance_config_");
        sb.append(((C772200UAt) LIZIZ.getValue()).LIZIZ());
        return StringBuilderCache.release(sb);
    }
}
