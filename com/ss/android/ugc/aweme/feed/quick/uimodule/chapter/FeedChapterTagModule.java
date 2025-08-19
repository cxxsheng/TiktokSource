package com.ss.android.ugc.aweme.feed.quick.uimodule.chapter;

import X.AbstractC795450V2e;
import X.C0VV3;
import X.C1295704vQ;
import X.C19QG;
import X.C791270UuA;
import X.C810870Vkg;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.chapter.ChapterTagPosition;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.QAvoidModuleType;
import com.ss.android.ugc.aweme.feed.quick.presenter.chapter.FeedChapterTagPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedChapterTagModule extends QUIModule implements C19QG {
    public static final /* synthetic */ int c = 0;
    public final C791270UuA a;
    public final QAvoidModuleType b;

    @Override // X.C19QG
    public final void LJIILJJIL(VideoItemParams videoItemParams) {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedChapterTagModule";
    }

    @Override // X.C19QG
    public final AbstractC795450V2e LIZJ() {
        return this.a;
    }

    @Override // X.C19QG
    public final QAvoidModuleType LJI() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new FeedChapterTagPresenter();
    }

    public FeedChapterTagModule() {
        super(R.id.dd__res_0x7f0a1a81);
        this.a = C791270UuA.LIZIZ;
        this.b = QAvoidModuleType.Component;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.init(context);
        C0VV3.LIZJ(C1295704vQ.LIZ(context));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C810870Vkg.LIZIZ(view);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel != null && (qModel instanceof VideoItemParams)) {
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            return C810870Vkg.LIZ(videoItemParams.getAweme(), videoItemParams.getEventType(), ChapterTagPosition.NICKNAME_SUF);
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(context, R.layout.__res_0x7f0d0807);
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        return view;
    }
}
