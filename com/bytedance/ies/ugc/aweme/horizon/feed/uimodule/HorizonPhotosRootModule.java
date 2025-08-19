package com.bytedance.ies.ugc.aweme.horizon.feed.uimodule;

import X.C0G0D;
import X.C1670090tS8;
import X.C2248551Css;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.ab.NoteRemoveExperiment;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotoFirstLaunchOptAB2;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.feed.photo.components.SlidesProgressDecoratorModule;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeFeedServiceImpl;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.setting.CreateImageAlbumNoteFeedExperiment;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class HorizonPhotosRootModule extends QUIModule {
    public final View a;
    public final VideoViewHolderProducerParams b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "HorizonPhotosRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(PhotosService.LIZIZ.LJIILLIIL());
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        Boolean boolValueOf;
        int i;
        ArrayList arrayList = new ArrayList();
        View view = this.a;
        VideoViewHolderProducerParams videoViewHolderProducerParams = this.b;
        if (videoViewHolderProducerParams != null) {
            boolValueOf = Boolean.valueOf(videoViewHolderProducerParams.LJIJ);
        } else {
            boolValueOf = null;
        }
        arrayList.add(new CommonPhotosModule(R.id.yk4, view, C0G0D.LIZLLL(boolValueOf)));
        if (CreateImageAlbumNoteFeedExperiment.getEnable() && !NoteRemoveExperiment.LIZ()) {
            arrayList.add(new PhotosCustomProgressModuleNotesDotLine(null));
            arrayList.add(new PhotosCustomProgressModuleNotesDotLineFloating(this.a));
        }
        if (C2248551Css.LIZIZ.LJIILL()) {
            i = R.id.iff;
        } else {
            i = R.id.y9_;
        }
        if (PhotoFirstLaunchOptAB2.LIZ().getPhotoProgress()) {
            arrayList.add(new PhotosProgressModule(i, null));
        } else {
            arrayList.add(new SlidesProgressModule(i, null));
        }
        SlidesProgressDecoratorModule slidesProgressDecoratorModuleLJ = CommercializeFeedServiceImpl.LJJJJZI().LJIILLIIL().LJ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, i));
        if (slidesProgressDecoratorModuleLJ != null) {
            arrayList.add(slidesProgressDecoratorModuleLJ);
        }
        arrayList.add(new PhotosTagModule());
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view);
        C1670090tS8.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u6z));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizonPhotosRootModule(View rootView, VideoViewHolderProducerParams videoViewHolderProducerParams) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = rootView;
        this.b = videoViewHolderProducerParams;
    }
}
