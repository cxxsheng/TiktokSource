package com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.videopublishcover;

import X.InterfaceC428020Gjd;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.ReeditData;
import kotlin.jvm.internal.ALambdaS69S1000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class SlidesCoverComponent$initSlidesCoverWhenReedit$1 implements InterfaceC428020Gjd {
    public final /* synthetic */ SlidesCoverComponent LIZ;

    public SlidesCoverComponent$initSlidesCoverWhenReedit$1(SlidesCoverComponent slidesCoverComponent) {
        this.LIZ = slidesCoverComponent;
    }

    @Override // X.InterfaceC428020Gjd
    public final void LIZ(int i, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (i == 0) {
            ReeditData reeditData = this.LIZ.getReeditData();
            if (reeditData == null || reeditData.b == null) {
                this.LIZ.setState(new ALambdaS69S1000000_18(path, 10));
            }
        }
    }
}
