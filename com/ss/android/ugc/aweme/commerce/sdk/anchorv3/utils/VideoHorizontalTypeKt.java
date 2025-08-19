package com.ss.android.ugc.aweme.commerce.sdk.anchorv3.utils;

import com.ss.android.ugc.aweme.feed.api.GlobalApiKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.ugc.aweme.FakeHorizontalStruct;
import kotlin.jvm.internal.ALambdaS945S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes20.dex */
public final class VideoHorizontalTypeKt {
    public static final int LIZ(Aweme aweme) {
        double d;
        double d2;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        FakeHorizontalStruct fakeHorizontalStruct = aweme.fakeHorizontalInfo;
        if (fakeHorizontalStruct != null) {
            d = fakeHorizontalStruct.top;
            d2 = fakeHorizontalStruct.bottom;
        } else {
            d = 0.0d;
            d2 = 1.0d;
        }
        Ref.FloatRef floatRef = new Ref.FloatRef();
        Video video = aweme.getVideo();
        Integer numValueOf2 = null;
        if (video != null) {
            numValueOf = Integer.valueOf(video.getWidth());
        } else {
            numValueOf = null;
        }
        Video video2 = aweme.getVideo();
        if (video2 != null) {
            numValueOf2 = Integer.valueOf(video2.getHeight());
        }
        GlobalApiKt.ifNotNull(numValueOf, numValueOf2, new ALambdaS945S0100000_8(floatRef, 36));
        if (floatRef.element > 1.0f) {
            return 1;
        }
        if (d2 - d == 1.0d) {
            return 0;
        }
        return 2;
    }
}
