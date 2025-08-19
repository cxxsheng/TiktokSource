package com.ss.android.ugc.aweme.commercialize;

import X.C13H5;
import X.C890590Ypy;
import X.C890600Ypz;
import com.ss.android.ugc.aweme.rank.api.IRankDepend;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchRankServiceDefaultImpl implements ISearchRankService {
    @Override // com.ss.android.ugc.aweme.commercialize.ISearchRankService
    public C13H5<C890590Ypy> getSearchAsyncFetchAdDepend() {
        return new C13H5<C890590Ypy>() { // from class: X.0Yq0
            @Override // X.C13H5
            public final boolean LIZ(int i) {
                return false;
            }

            @Override // X.C13H5
            public final void LIZIZ(String satiParamForPitaya, Function0 onNoDiff, Function1 onSuccess, Function1 onFail) {
                Intrinsics.checkNotNullParameter(satiParamForPitaya, "satiParamForPitaya");
                Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
                Intrinsics.checkNotNullParameter(onNoDiff, "onNoDiff");
                Intrinsics.checkNotNullParameter(onFail, "onFail");
            }

            @Override // X.C13H5
            public final List<C890590Ypy> LIZJ(long j, boolean z) {
                return null;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.ISearchRankService
    public IRankDepend<C890590Ypy, double[]> getSearchMixInFeedRankDepend() {
        return new C890600Ypz();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.ISearchRankService
    public IRankDepend<C890590Ypy, double[]> getSearchMixOutFeedRankDepend() {
        return new C890600Ypz();
    }
}
