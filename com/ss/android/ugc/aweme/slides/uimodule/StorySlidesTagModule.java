package com.ss.android.ugc.aweme.slides.uimodule;

import X.AbstractC795450V2e;
import X.C1670090tS8;
import X.C19QG;
import X.C21629519e6;
import X.C791270UuA;
import X.C818100VwL;
import X.C818150VwQ;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.quick.FamiliarFeedModule;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.QAvoidModuleType;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes13.dex */
public final class StorySlidesTagModule extends FamiliarFeedModule implements C19QG {
    public final C818100VwL a;
    public final C791270UuA b;
    public final QAvoidModuleType c;

    @Override // X.C19QG
    public final void LJIILJJIL(VideoItemParams videoItemParams) {
    }

    @Override // com.ss.android.ugc.aweme.familiar.quick.FamiliarFeedModule
    public final int LJIIZILJ() {
        return R.layout.__res_0x7f0d10a3;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "StorySlidesTagModule";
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

    public /* synthetic */ StorySlidesTagModule() {
        this(-1, null);
    }

    @Override // com.ss.android.ugc.aweme.familiar.quick.FamiliarFeedModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        C818100VwL c818100VwL = this.a;
        Intrinsics.checkNotNull(c818100VwL, "null cannot be cast to non-null type com.ss.android.ugc.aweme.slides.presenter.QMustGroupPresenter");
        c818100VwL.add(new C818150VwQ() { // from class: X.0VwM
            @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
            public final void mustUnbind() {
                super.mustUnbind();
                EventBusWrapper.unregister(this);
            }

            @Subscribe
            public final void onStoryListDetailDeleteEvent(C818120VwN event) {
                Intrinsics.checkNotNullParameter(event, "event");
                VideoItemParams videoItemParams = this.videoItemParams;
                if (videoItemParams != null && videoItemParams.LJJJLL()) {
                    throw null;
                }
            }

            @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
            public final void mustBind(QModel qModel, QUIManager qUIManager) {
                super.mustBind(qModel, qUIManager);
                EventBusWrapper.register(this);
            }
        });
        return c818100VwL;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1670090tS8.LIZ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yk2), (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yk8), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yk__res_0x7f0aa08e), view, null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel == null || !(qModel instanceof VideoItemParams)) {
            return 8;
        }
        VideoItemParams videoItemParams = (VideoItemParams) qModel;
        if (!videoItemParams.LJJJLL()) {
            return 8;
        }
        if ((!videoItemParams.getAweme().isOriginText && !PhotosService.LIZIZ.LJIIL(videoItemParams.getAweme())) || C21629519e6.LJJJZ(videoItemParams.getAweme())) {
            return 8;
        }
        return 0;
    }

    public StorySlidesTagModule(int i, ViewGroup.LayoutParams layoutParams) {
        super(i, layoutParams);
        this.a = new C818100VwL();
        this.b = C791270UuA.LIZIZ;
        this.c = QAvoidModuleType.Component;
    }
}
