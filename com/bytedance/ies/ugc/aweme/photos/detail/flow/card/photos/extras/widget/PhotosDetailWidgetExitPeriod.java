package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.widget;

import X.C1D5M;
import X.C1D69;
import X.C1D6T;
import com.bytedance.ies.beat.api.BeatId;
import com.bytedance.ies.beat.core.AbsBeat;
import com.bytedance.ies.beat.core.RuleFactoryKt;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;

@BeatId("photos_detail_widget_bar_exit_period")
/* loaded from: classes44.dex */
public final class PhotosDetailWidgetExitPeriod extends AbsBeat {
    public static final PhotosDetailWidgetExitPeriod LJ;
    public static final Lazy LJFF;

    public PhotosDetailWidgetExitPeriod() {
        super(C1D6T.LIZ(true));
    }

    @Override // com.bytedance.ies.beat.core.AbsBeat
    public final C1D69 LIZ() {
        return (C1D69) LJFF.getValue();
    }

    static {
        PhotosDetailWidgetExitPeriod photosDetailWidgetExitPeriod = new PhotosDetailWidgetExitPeriod();
        LJ = photosDetailWidgetExitPeriod;
        LJFF = RuleFactoryKt.LIZ(photosDetailWidgetExitPeriod, "photos_detail_widget_bar_exit_period", new C1D5M(), AFLambdaS407S0000000_48.get$arr$(3));
    }
}
