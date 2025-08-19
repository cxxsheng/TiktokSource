package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.C03CD;
import X.C0VO9;
import X.C14AZ;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes36.dex */
public /* synthetic */ class FeedBottomMaskPresenter$applyVideoMaskChangeInternal$1 extends FunctionReferenceImpl implements Function5<VideoItemParams, Boolean, Boolean, Float, Boolean, Unit> {
    public FeedBottomMaskPresenter$applyVideoMaskChangeInternal$1(Object obj) {
        super(5, obj, C14AZ.class, "reportMaskType", "reportMaskType(Lcom/ss/android/ugc/aweme/feed/model/VideoItemParams;ZZFZ)V", 0);
    }

    public final void invoke(VideoItemParams videoItemParams, boolean z, boolean z2, float f, boolean z3) {
        Aweme aweme;
        this.receiver.getClass();
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        C0VO9.LIZ(new C03CD(z3, videoItemParams, aweme, z, z2, f));
    }

    @Override // kotlin.jvm.functions.Function5
    public /* bridge */ /* synthetic */ Unit invoke(VideoItemParams videoItemParams, Boolean bool, Boolean bool2, Float f, Boolean bool3) {
        invoke(videoItemParams, bool.booleanValue(), bool2.booleanValue(), f.floatValue(), bool3.booleanValue());
        return Unit.INSTANCE;
    }
}
