package com.ss.android.ugc.aweme.aggregation.story.module;

import X.AbstractC795450V2e;
import X.C0W3O;
import X.C14L0;
import X.C1670090tS8;
import X.C19QG;
import X.C1ISK;
import X.C21629519e6;
import X.C791270UuA;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.QAvoidModuleType;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class StoryTagModule extends QUIModule implements C19QG {
    public final C0W3O a;
    public final C791270UuA b;
    public final QAvoidModuleType c;

    @Override // X.C19QG
    public final void LJIILJJIL(VideoItemParams videoItemParams) {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "StoryTagModule";
    }

    @Override // X.C19QG
    public final AbstractC795450V2e LIZJ() {
        return this.b;
    }

    @Override // X.C19QG
    public final QAvoidModuleType LJI() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.a;
    }

    public StoryTagModule(int i) {
        super(i);
        this.a = new C0W3O();
        this.b = C791270UuA.LIZIZ;
        this.c = QAvoidModuleType.Component;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1670090tS8.LIZ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vap), (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vaq), null, view, null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel == null || !(qModel instanceof VideoItemParams)) {
            return 8;
        }
        VideoItemParams videoItemParams = (VideoItemParams) qModel;
        if ((videoItemParams.LJJJLL() && C1ISK.LIZIZ.LJIILLIIL(videoItemParams.LJJJJI())) || PhotosService.LIZIZ.LJIIL(videoItemParams.getAweme())) {
            return 8;
        }
        Aweme aweme = videoItemParams.getAweme();
        if ((aweme != null && aweme.isOriginText) || C21629519e6.LJJJZ(videoItemParams.getAweme()) || FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIIIZ(videoItemParams.getAweme())) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        FamiliarLayoutServiceImpl.LJ().LIZIZ();
        return C14L0.LIZ(context, R.layout.__res_0x7f0d08f2);
    }
}
