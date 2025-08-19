package com.ss.android.ugc.aweme.search.videonotes;

import X.C501060Je9;
import X.C871440Y0l;
import X.C871480Y0p;
import X.InterfaceC871450Y0m;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.model.search.VideoNotes;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS958S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchVideoNotesDelegate implements InterfaceC871450Y0m {
    public final QContext LIZ;

    @Override // X.InterfaceC871450Y0m
    public final void LIZ(SearchCardParams searchCardParams) {
    }

    @Override // X.InterfaceC871450Y0m
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC871450Y0m
    public final C501060Je9 LIZLLL() {
        return new C501060Je9(new ALambdaS958S0100000_21(this, 50));
    }

    public SearchVideoNotesDelegate(QContext qContext) {
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        this.LIZ = qContext;
    }

    @Override // X.InterfaceC871450Y0m
    public final String LIZJ(SearchCardParams searchCardParams) {
        Aweme aweme;
        SearchExtraStruct searchExtraStruct;
        VideoNotes videoNotes;
        if (searchCardParams != null && (aweme = searchCardParams.f8617m) != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && (videoNotes = searchExtraStruct.getVideoNotes()) != null) {
            return videoNotes.getIcon();
        }
        return null;
    }

    @Override // X.InterfaceC871450Y0m
    public final C871480Y0p LJ(SearchCardParams searchCardParams, Function0<? extends IPlayerManager> playerProvider) {
        String title;
        Aweme aweme;
        SearchExtraStruct searchExtraStruct;
        VideoNotes videoNotes;
        Intrinsics.checkNotNullParameter(playerProvider, "playerProvider");
        if (searchCardParams == null || (aweme = searchCardParams.f8617m) == null || (searchExtraStruct = aweme.getSearchExtraStruct()) == null || (videoNotes = searchExtraStruct.getVideoNotes()) == null || (title = videoNotes.getTitle()) == null) {
            title = "提炼";
        }
        return new C871480Y0p(R.color.TextPrimary, title, null);
    }

    @Override // X.InterfaceC871450Y0m
    public final C871440Y0l LJFF(SearchCardParams searchCardParams, Function0<? extends IPlayerManager> playerProvider) {
        String desc;
        Aweme aweme;
        SearchExtraStruct searchExtraStruct;
        VideoNotes videoNotes;
        Intrinsics.checkNotNullParameter(playerProvider, "playerProvider");
        if (searchCardParams == null || (aweme = searchCardParams.f8617m) == null || (searchExtraStruct = aweme.getSearchExtraStruct()) == null || (videoNotes = searchExtraStruct.getVideoNotes()) == null || (desc = videoNotes.getDesc()) == null) {
            desc = "";
        }
        return new C871440Y0l(desc, null, false);
    }
}
