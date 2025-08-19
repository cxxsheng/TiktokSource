package com.ss.android.ugc.aweme.closefriends.feed.ui;

import X.AbstractC795450V2e;
import X.C0W61;
import X.C19QG;
import X.C1ISK;
import X.C791270UuA;
import X.C818130VwO;
import X.C8244033v;
import X.C8339037m;
import X.InterfaceC1658650t9g;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.quick.FamiliarFeedModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.multicomponent.ab.FeedFormsDescTagBgColorOptimize;
import com.ss.android.ugc.aweme.feed.quick.QAvoidModuleType;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedCloseFriendsSeeTagModule extends FamiliarFeedModule implements C19QG {
    public final C818130VwO a;
    public final C791270UuA b;
    public final QAvoidModuleType c;

    @Override // X.C19QG
    public final void LJIILJJIL(VideoItemParams videoItemParams) {
    }

    @Override // com.ss.android.ugc.aweme.familiar.quick.FamiliarFeedModule
    public final int LJIIZILJ() {
        return R.layout.__res_0x7f0d104b;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedCloseFriendsSeeTagModule";
    }

    @Override // X.C19QG
    public final AbstractC795450V2e LIZJ() {
        return this.b;
    }

    @Override // X.C19QG
    public final QAvoidModuleType LJI() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.familiar.quick.FamiliarFeedModule
    public final QIPresenter LJIJ() {
        return this.a;
    }

    public FeedCloseFriendsSeeTagModule() {
        super(R.id.u6z);
        this.a = new C818130VwO();
        this.b = C791270UuA.LIZIZ;
        this.c = QAvoidModuleType.Component;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view);
        if (FeedFormsDescTagBgColorOptimize.LIZ() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h9g)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f081d0b);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        InterfaceC1658650t9g interfaceC1658650t9gLJIILIIL;
        if (qModel != null && (qModel instanceof VideoItemParams)) {
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            if (videoItemParams.getAweme() != null) {
                if (C8244033v.LIZ() && C8339037m.LIZ(videoItemParams)) {
                    return 8;
                }
                Aweme aweme = videoItemParams.getAweme();
                if (aweme != null && ((interfaceC1658650t9gLJIILIIL = C1ISK.LIZIZ.LJIILIIL()) == null || !interfaceC1658650t9gLJIILIIL.LJIIIIZZ(aweme) || aweme.isStory() || PhotosService.LIZIZ.LJIIL(aweme) || aweme.isOriginText || C0W61.LIZIZ.LIZIZ(aweme) || aweme.getAwemeType() == 122)) {
                    return 8;
                }
                return 0;
            }
        }
        return 8;
    }
}
