package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.photo;

import X.C864500Xoz;
import X.C896560Yzb;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.components.video.VideoComponentModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.BaseAiCardModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.video.module.bottom.AiVideoBottomAreaModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.video.module.control.AiVideoPlayControlModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.video.module.mask.AiVideoMaskModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.video.module.security.AiVideoSecurityModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.video.presenter.AiVideoMonitorMobPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.video.presenter.AiVideoStatePresenter;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiPhotoRootModule extends BaseAiCardModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "AiPhotoRootModule";
    }

    public AiPhotoRootModule() {
        super(0, 3);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new AiVideoStatePresenter());
        qGroupPresenter2.add(new AiVideoMonitorMobPresenter());
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return CollectionsKt__CollectionsKt.mutableListOf(new VideoComponentModule(new C864500Xoz(new C896560Yzb(), null)), new AiVideoBottomAreaModule(R.id.h8o), new AiVideoMaskModule(R.id.i1r), new AiVideoPlayControlModule(R.id.i4c), new AiVideoSecurityModule());
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2ed8, viewGroup, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ViewGroup.LayoutParams(-1, -2));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "apply(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
