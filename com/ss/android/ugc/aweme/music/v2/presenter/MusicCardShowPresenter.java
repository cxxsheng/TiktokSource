package com.ss.android.ugc.aweme.music.v2.presenter;

import X.C1336900kmj;
import X.C1BGL;
import X.C539701wm;
import X.InterfaceC2206261BGj;
import android.view.View;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.music.model.MusicDetail;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MusicCardShowPresenter implements InterfaceC2206261BGj {
    public final View LIZ;
    public final MusicDetailFragmentData LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public MusicDetail LJ;
    public C1BGL LJFF;

    @Override // X.InterfaceC2206261BGj
    public final void LIZ(boolean z) {
        if (!z) {
            return;
        }
        MusicDetail musicDetail = this.LJ;
        if (musicDetail != null && ((C539701wm) this.LIZLLL.getValue()).Yk1(musicDetail, "group_card_showed")) {
            return;
        }
        MusicDetail musicDetail2 = this.LJ;
        MusicDetailFragmentData pageData = this.LIZIZ;
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("music_detail_maininfo_show", C1336900kmj.LIZ(musicDetail2, pageData), "com.ss.android.ugc.aweme.music.utils.MusicDetailHeaderUtils", "com.ss.android.ugc.aweme.music.utils.MusicDetailHeaderUtils", "mobMusicDetailMainInfoShow", "(Lcom/ss/android/ugc/aweme/music/model/MusicDetail;Lcom/ss/android/ugc/aweme/music/pagedata/MusicDetailFragmentData;)V", "0");
    }

    public MusicCardShowPresenter(View rootView, MusicDetailFragmentData pageData, ViewModelProvider viewModelProvider) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        this.LIZ = rootView;
        this.LIZIZ = pageData;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(viewModelProvider, 449));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(viewModelProvider, 450));
    }
}
