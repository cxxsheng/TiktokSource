package com.ss.android.ugc.aweme.publish;

import X.InterfaceC744940T3x;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;

@ABKey("enable_publish_dynamic_image_album_review_as_slides")
/* loaded from: classes11.dex */
public final class ImageSupportDynamicFrameCheckSwitch {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(304));

    public static boolean LIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (((Boolean) LIZ.getValue()).booleanValue()) {
            if ((CreationReviewerExtKt.LLLJIL(creationData) || CreationReviewerExtKt.k0(creationData)) && !CreationReviewerExtKt.Z(creationData)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZIZ(InterfaceC744940T3x dataProvider) {
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        if (((Boolean) LIZ.getValue()).booleanValue()) {
            if ((dataProvider.in() || dataProvider.Ln()) && !dataProvider.LJIILLIIL()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
