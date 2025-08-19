package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.AbstractC795450V2e;
import X.C1318760kJT;
import X.C19QG;
import X.C791490UuW;
import X.C791500UuX;
import X.C791510UuY;
import X.C809520ViV;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.QAvoidModuleType;
import com.ss.android.ugc.aweme.feed.quick.presenter.videoabstract.FeedVideoAbstractSectionPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedVideoAbstractSectionRealModule extends QUIModule implements C19QG {
    public static final boolean c;
    public final QAvoidModuleType a;
    public final C791490UuW b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedVideoAbstractSectionRealModule";
    }

    @Override // X.C19QG
    public final AbstractC795450V2e LIZJ() {
        return this.b;
    }

    @Override // X.C19QG
    public final QAvoidModuleType LJI() {
        return this.a;
    }

    static {
        boolean z = true;
        if (C791500UuX.LIZ.LIZJ() != 1) {
            z = false;
        }
        c = z;
    }

    public FeedVideoAbstractSectionRealModule() {
        super(R.id._4bz_res_0x7f0ac4f7);
        this.a = QAvoidModuleType.Component;
        this.b = C791490UuW.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        if (c) {
            return new C809520ViV();
        }
        return new FeedVideoAbstractSectionPresenter();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return C791510UuY.LIZIZ(qModel);
    }

    @Override // X.C19QG
    public final void LJIILJJIL(VideoItemParams videoItemParams) {
        C1318760kJT c1318760kJT;
        if ((videoItemParams instanceof VideoItemParams) && videoItemParams != null && (c1318760kJT = videoItemParams.mDataCenter) != null) {
            c1318760kJT.bl1(false, "key_video_section_show_or_hide");
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C791510UuY.LIZ(context);
    }
}
