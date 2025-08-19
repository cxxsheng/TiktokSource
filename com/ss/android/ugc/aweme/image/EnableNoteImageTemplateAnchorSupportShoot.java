package com.ss.android.ugc.aweme.image;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@ABKey("note_image_template_anchor_support_shoot")
/* loaded from: classes9.dex */
public final class EnableNoteImageTemplateAnchorSupportShoot {
    public static final EnableNoteImageTemplateAnchorSupportShoot INSTANCE = new EnableNoteImageTemplateAnchorSupportShoot();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(230));

    public final boolean isEnable() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
