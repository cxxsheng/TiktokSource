package com.bytedance.ies.ugc.aweme.horizon.feed.uimodule;

import X.C1670090tS8;
import X.C2248551Css;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.feed.photo.components.SlidesProgressDecoratorModule;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeFeedServiceImpl;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class HorizonSlidesRootModule extends QUIModule {
    public final View a;
    public final String b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "HorizonSlidesRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(PhotosService.LIZIZ.LJIILLIIL());
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        int i;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CommonSlidesModule(this.b, this.a));
        if (C2248551Css.LIZIZ.LJIILL()) {
            i = R.id.iff;
        } else {
            i = R.id.y9_;
        }
        arrayList.add(new SlidesProgressModule(i, null));
        SlidesProgressDecoratorModule slidesProgressDecoratorModuleLJ = CommercializeFeedServiceImpl.LJJJJZI().LJIILLIIL().LJ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, i));
        if (slidesProgressDecoratorModuleLJ != null) {
            arrayList.add(slidesProgressDecoratorModuleLJ);
        }
        arrayList.add(new SlidesTagModule());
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
    public HorizonSlidesRootModule(View rootView, String eventType) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.a = rootView;
        this.b = eventType;
    }
}
