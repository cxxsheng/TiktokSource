package com.ss.android.ugc.aweme.feed.cocreate;

import X.AbstractC795450V2e;
import X.C19QG;
import X.C791270UuA;
import X.C809660Vij;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.QAvoidModuleType;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedCocreateStatusTitleModule extends QUIModule implements C19QG {
    public static final /* synthetic */ int c = 0;
    public final C791270UuA a;
    public final QAvoidModuleType b;

    @Override // X.C19QG
    public final void LJIILJJIL(VideoItemParams videoItemParams) {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedCocreateStatusTitleModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return 0;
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
        return new FeedCocreateStatusTitlePresenter();
    }

    public FeedCocreateStatusTitleModule(int i) {
        super(i);
        this.a = C791270UuA.LIZIZ;
        this.b = QAvoidModuleType.Component;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C809660Vij.LIZIZ(context, viewGroup);
    }
}
