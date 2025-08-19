package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.experiment;

import X.C21629519e6;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

@ABKey("left_hand_expend_hot_zone")
/* loaded from: classes13.dex */
public final class LeftHandEnlargeAb {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(600));
    public static final boolean LIZIZ;

    public static int LIZJ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    static {
        boolean z;
        if (LIZJ() != 0) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
    }

    @JvmStatic
    public static final boolean LIZIZ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (LIZIZ && ((List) LeftHandEnlargeIcon.LIZIZ.getValue()).contains(type)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZ(VideoItemParams videoItemParams) {
        String eventType;
        Aweme aweme;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        if (!Intrinsics.areEqual(eventType, "homepage_hot") || C21629519e6.LJJJIL(videoItemParams.getAweme()) || (((aweme = videoItemParams.getAweme()) != null && aweme.isStory()) || videoItemParams.LJJJLL() || videoItemParams.LJJJLIIL() || PhotosService.LIZIZ.LJJJ().isSlides(videoItemParams.getAweme()))) {
            return false;
        }
        return true;
    }
}
