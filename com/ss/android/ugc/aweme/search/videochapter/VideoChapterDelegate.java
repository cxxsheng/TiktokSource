package com.ss.android.ugc.aweme.search.videochapter;

import X.InterfaceC862900XmP;
import X.InterfaceC863310Xn4;
import com.ss.android.ugc.aweme.chapter.VideoChapterAutoOpenPanelExperiment;
import com.ss.android.ugc.aweme.chapter.VideoChapterDisableAllButtonExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ChapterInfo;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class VideoChapterDelegate implements InterfaceC862900XmP {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(560));

    @Override // X.InterfaceC862900XmP
    public final InterfaceC863310Xn4 LIZ() {
        return (InterfaceC863310Xn4) this.LIZ.getValue();
    }

    @Override // X.InterfaceC862900XmP
    public final boolean LIZIZ() {
        Lazy lazy = VideoChapterDisableAllButtonExperiment.LIZ;
        return ((Boolean) VideoChapterDisableAllButtonExperiment.LIZ.getValue()).booleanValue();
    }

    @Override // X.InterfaceC862900XmP
    public final boolean LIZJ() {
        Lazy lazy = VideoChapterAutoOpenPanelExperiment.LIZ;
        return ((Boolean) VideoChapterAutoOpenPanelExperiment.LIZ.getValue()).booleanValue();
    }

    @Override // X.InterfaceC862900XmP
    public final List<ChapterInfo> LIZLLL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return aweme.chapterList;
    }
}
