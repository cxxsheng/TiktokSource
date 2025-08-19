package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.presenter;

import X.C1HGI;
import X.C953903hO;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeSimplePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.ugc.aweme.DanmakuControlStruct;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class DanmakuCountScrollingPresenter extends LandscapeSimplePresenter {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuCountScrollingPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeSimplePresenter
    public final void LLJZ(LandscapeFeedItem model) {
        long j;
        long diggCount;
        Aweme aweme;
        AwemeStatistics statistics;
        DanmakuControlStruct danmakuControlStruct;
        Intrinsics.checkNotNullParameter(model, "model");
        getQuery().find(R.id.p7__res_0x7f0a6b70).gone();
        Aweme aweme2 = model.getAweme();
        if (aweme2 != null && (danmakuControlStruct = aweme2.danmakuControl) != null) {
            j = danmakuControlStruct.danmakuCnt;
        } else {
            j = 0;
        }
        if (j > 0) {
            Query queryFind = getQuery().find(R.id.p56);
            queryFind.text(C1HGI.LIZIZ(j));
            queryFind.visible();
            getQuery().find(R.id.p55).visible();
        } else {
            getQuery().find(R.id.p56).gone();
            getQuery().find(R.id.p55).gone();
        }
        Aweme aweme3 = model.getAweme();
        if (aweme3 != null && (statistics = aweme3.getStatistics()) != null) {
            diggCount = statistics.getDiggCount();
        } else {
            diggCount = 0;
        }
        if (diggCount <= 0 || ((aweme = model.getAweme()) != null && aweme.isCopyRightLongVideo())) {
            getQuery().find(R.id.p59).gone();
            getQuery().find(R.id.p58).gone();
        } else {
            Query queryFind2 = getQuery().find(R.id.p59);
            queryFind2.text(C1HGI.LIZIZ(diggCount));
            queryFind2.visible();
            getQuery().find(R.id.p58).visible();
        }
        LLJLLL().v1.observe(getQContext().lifecycleOwner(), new C953903hO(new ALambdaS888S0100000_4(this, 368)));
        LLJLLL().L.observe(getQContext().lifecycleOwner(), new C953903hO(new ALambdaS888S0100000_4(this, 369)));
        LLJLLL().M.observe(getQContext().lifecycleOwner(), new C953903hO(new ALambdaS888S0100000_4(this, 370)));
        LLJLLL().i.observe(getQContext().lifecycleOwner(), new C953903hO(new ALambdaS888S0100000_4(this, 371)));
        LLJL().B.observe(getQContext().lifecycleOwner(), new C953903hO(new ALambdaS888S0100000_4(this, 372)));
    }
}
