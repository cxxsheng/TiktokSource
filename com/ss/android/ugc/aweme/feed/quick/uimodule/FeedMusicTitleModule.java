package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.AbstractC795450V2e;
import X.C1318760kJT;
import X.C1347880l4R;
import X.C19QG;
import X.C792200Uvf;
import X.C815120VrX;
import X.C818070VwI;
import X.C922403cJ;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.QAvoidModuleType;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedBasicModeModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedMusicTitleModule extends FeedBasicModeModule implements C19QG {
    public static final /* synthetic */ int c = 0;
    public final QAvoidModuleType a;
    public final C792200Uvf b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String groupId() {
        return "ENTRY_FAST_SPEED_PROGRESS_BAR";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedMusicTitleModule";
    }

    @Override // X.C19QG
    public final AbstractC795450V2e LIZJ() {
        return this.b;
    }

    @Override // X.C19QG
    public final QAvoidModuleType LJI() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C1347880l4R();
    }

    public FeedMusicTitleModule() {
        super(R.id._4le_res_0x7f0ac675);
        this.a = QAvoidModuleType.Component;
        this.b = C792200Uvf.LIZIZ;
    }

    @Override // X.C19QG
    public final void LJIILJJIL(VideoItemParams videoItemParams) {
        C1318760kJT c1318760kJT;
        if ((videoItemParams instanceof VideoItemParams) && videoItemParams != null && (c1318760kJT = videoItemParams.mDataCenter) != null) {
            c1318760kJT.bl1(Boolean.FALSE, "key_music_title_show_or_hide");
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        View view2;
        Intrinsics.checkNotNullParameter(view, "view");
        if (C815120VrX.LIZ) {
            Object parent = view.getParent();
            if (parent instanceof View) {
                view2 = (View) parent;
            } else {
                view2 = null;
            }
            C922403cJ.LIZ(view2);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        VideoItemParams videoItemParams;
        C1318760kJT c1318760kJT;
        boolean z;
        int iLIZJ = C818070VwI.LIZJ(qModel);
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (c1318760kJT = videoItemParams.mDataCenter) != null) {
            if (iLIZJ == 0) {
                z = true;
            } else {
                z = false;
            }
            c1318760kJT.bl1(Boolean.valueOf(z), "key_music_title_show_or_hide");
        }
        return iLIZJ;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(context, R.layout.__res_0x7f0d0910);
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        return view;
    }
}
