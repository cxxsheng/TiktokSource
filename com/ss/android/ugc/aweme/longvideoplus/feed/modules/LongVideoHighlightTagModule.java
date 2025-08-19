package com.ss.android.ugc.aweme.longvideoplus.feed.modules;

import X.AbstractC795450V2e;
import X.C09CJ;
import X.C19QG;
import X.C791270UuA;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.QAvoidModuleType;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import com.ss.android.ugc.aweme.longvideoplus.feed.modules.presenter.LongVideoHighlightTagPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class LongVideoHighlightTagModule extends QUIModule implements C19QG {
    public static final /* synthetic */ int c = 0;
    public final C791270UuA a;
    public final QAvoidModuleType b;

    @Override // X.C19QG
    public final void LJIILJJIL(VideoItemParams videoItemParams) {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LongVideoHighlightTagModule";
    }

    @Override // X.C19QG
    public final AbstractC795450V2e LIZJ() {
        return this.a;
    }

    @Override // X.C19QG
    public final QAvoidModuleType LJI() {
        return this.b;
    }

    public LongVideoHighlightTagModule() {
        this(-1);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new LongVideoHighlightTagPresenter();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return C09CJ.LIZIZ(qModel);
    }

    public LongVideoHighlightTagModule(int i) {
        super(i);
        this.a = C791270UuA.LIZIZ;
        this.b = QAvoidModuleType.Component;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C09CJ.LIZ(view);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(context, R.layout.__res_0x7f0d22e1);
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        return view;
    }
}
