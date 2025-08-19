package com.ss.android.ugc.aweme.image;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

@ABKey("create_image_album_note_use_template_anchor")
/* loaded from: classes22.dex */
public final class ImageAlbumUseTemplateAnchor {
    public static final Lazy LIZ;

    public static final boolean getEnable() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    static {
        new ImageAlbumUseTemplateAnchor();
        LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(363));
    }
}
