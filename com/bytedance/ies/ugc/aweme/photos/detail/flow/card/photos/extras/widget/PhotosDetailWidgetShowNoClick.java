package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.widget;

import X.C14P3;
import X.C1D5N;
import X.C1D69;
import X.C1D6T;
import com.bytedance.ies.beat.api.BeatId;
import com.bytedance.ies.beat.core.AbsBeat;
import com.bytedance.ies.beat.core.RuleFactoryKt;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;

@BeatId("photos_detail_widget_bar_show_times")
/* loaded from: classes44.dex */
public final class PhotosDetailWidgetShowNoClick extends AbsBeat {
    public static final PhotosDetailWidgetShowNoClick LJ;
    public static final Lazy LJFF;

    public PhotosDetailWidgetShowNoClick() {
        super(C1D6T.LIZ(true));
    }

    @Override // com.bytedance.ies.beat.core.AbsBeat
    public final C1D69 LIZ() {
        return (C1D69) LJFF.getValue();
    }

    static {
        PhotosDetailWidgetShowNoClick photosDetailWidgetShowNoClick = new PhotosDetailWidgetShowNoClick();
        LJ = photosDetailWidgetShowNoClick;
        LJFF = RuleFactoryKt.LIZ(photosDetailWidgetShowNoClick, "photos_detail_widget_bar_show_times", new C1D5N(C14P3.LIZ().LIZJ()), AFLambdaS407S0000000_48.get$arr$(4));
    }
}
