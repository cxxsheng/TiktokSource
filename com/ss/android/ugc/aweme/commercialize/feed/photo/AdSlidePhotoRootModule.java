package com.ss.android.ugc.aweme.commercialize.feed.photo;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.feed.photo.components.AdPhotoMusicModule;
import com.ss.android.ugc.aweme.commercialize.feed.photo.components.AdSlideHeaderModule;
import com.ss.android.ugc.aweme.commercialize.feed.photo.components.AdSlidePhotoCardModule;
import com.ss.android.ugc.aweme.commercialize.feed.photo.slide.AdSlideRootModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AdSlidePhotoRootModule extends QUIModule {
    public final ViewGroup a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "AdSlidePhotoRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.pr2);
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.yi7);
        ViewGroup viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.hte);
        ViewGroup viewGroup4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.ev0);
        Intrinsics.checkNotNull(viewGroup2);
        Intrinsics.checkNotNull(viewGroup4);
        Intrinsics.checkNotNull(viewGroup);
        Intrinsics.checkNotNull(viewGroup3);
        return CollectionsKt__CollectionsKt.mutableListOf(new AdSlideRootModule(viewGroup2), new AdSlidePhotoCardModule(viewGroup4), new AdPhotoMusicModule(viewGroup), new AdSlideHeaderModule(viewGroup3));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdSlidePhotoRootModule(ViewGroup container) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(container, "container");
        this.a = container;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }
}
