package com.ss.android.ugc.aweme.commercialize.feed.photo;

import X.C1080670e7S;
import X.C1573830qws;
import X.C1659990tBq;
import X.C1665340tKT;
import X.C1672980tWn;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.commercialize.feed.photo.model.AdPhotoDetailParams;
import com.ss.android.ugc.aweme.commercialize.feed.photo.model.AdPhotoDetailParamsProxy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.ui.GifImageSpanUtilsKt;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes28.dex */
public final class AdFeedPhotoDetailFragment extends AbsFragment {
    public static final /* synthetic */ int h = 0;
    public QUIManager c;
    public AdSlidePhotoRootModule d;
    public AdPhotoDetailParams e;
    public C1659990tBq f;
    public Aweme g;

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/commercialize/feed/photo/AdFeedPhotoDetailFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AdFeedPhotoDetailFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        C1659990tBq c1659990tBq = this.f;
        if (c1659990tBq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentVM");
            c1659990tBq = null;
        }
        c1659990tBq.a.setValue(null);
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        C1659990tBq c1659990tBq = this.f;
        if (c1659990tBq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentVM");
            c1659990tBq = null;
        }
        c1659990tBq.c.setValue(null);
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() throws JSONException {
        super.onDestroy();
        C1659990tBq c1659990tBq = this.f;
        QUIManager qUIManager = null;
        if (c1659990tBq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentVM");
            c1659990tBq = null;
        }
        c1659990tBq.d.setValue(null);
        QUIManager qUIManager2 = this.c;
        if (qUIManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootUIManager");
        } else {
            qUIManager = qUIManager2;
        }
        qUIManager.unbind(AdSlidePhotoRootModule.class);
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        C1659990tBq c1659990tBq = this.f;
        AwemeRawAd awemeRawAdLIZIZ = null;
        if (c1659990tBq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentVM");
            c1659990tBq = null;
        }
        c1659990tBq.b.setValue(null);
        Aweme aweme = this.g;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        }
        C1573830qws.LIZIZ(awemeRawAdLIZIZ, "othershow").LJIIIZ();
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.f = (C1659990tBq) new ViewModelProvider(this).get(C1659990tBq.class);
        Object context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.ViewModelStoreOwner");
        new ViewModelProvider((ViewModelStoreOwner) context).get(C1080670e7S.class);
        C1672980tWn c1672980tWn = AdPhotoDetailParams.Companion;
        Bundle arguments = getArguments();
        Intrinsics.checkNotNullParameter(c1672980tWn, "<this>");
        AdPhotoDetailParamsProxy.Companion.getClass();
        AdPhotoDetailParams adPhotoDetailParams = new AdPhotoDetailParams();
        adPhotoDetailParams.bindData(arguments);
        this.e = adPhotoDetailParams;
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        AdPhotoDetailParams adPhotoDetailParams2 = this.e;
        if (adPhotoDetailParams2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adParams");
            adPhotoDetailParams2 = null;
        }
        Aweme awemeById = iAwemeServiceLJIJI.getAwemeById(adPhotoDetailParams2.getAwemeId());
        this.g = awemeById;
        AdPhotoDetailParams adPhotoDetailParams3 = this.e;
        if (adPhotoDetailParams3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adParams");
            adPhotoDetailParams3 = null;
        }
        int slidesPosition = adPhotoDetailParams3.getSlidesPosition();
        AdPhotoDetailParams adPhotoDetailParams4 = this.e;
        if (adPhotoDetailParams4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adParams");
            adPhotoDetailParams4 = null;
        }
        Bitmap bitmap = adPhotoDetailParams4.getBitmap();
        AdPhotoDetailParams adPhotoDetailParams5 = this.e;
        if (adPhotoDetailParams5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adParams");
            adPhotoDetailParams5 = null;
        }
        boolean autoPlaySlides = adPhotoDetailParams5.getAutoPlaySlides();
        AdPhotoDetailParams adPhotoDetailParams6 = this.e;
        if (adPhotoDetailParams6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adParams");
            adPhotoDetailParams6 = null;
        }
        String eventType = adPhotoDetailParams6.getEventType();
        AdPhotoDetailParams adPhotoDetailParams7 = this.e;
        if (adPhotoDetailParams7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adParams");
            adPhotoDetailParams7 = null;
        }
        Integer pageType = adPhotoDetailParams7.getPageType();
        AdPhotoDetailParams adPhotoDetailParams8 = this.e;
        if (adPhotoDetailParams8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adParams");
            adPhotoDetailParams8 = null;
        }
        String playerKey = adPhotoDetailParams8.getPlayerKey();
        AdPhotoDetailParams adPhotoDetailParams9 = this.e;
        if (adPhotoDetailParams9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adParams");
            adPhotoDetailParams9 = null;
        }
        Boolean boolValueOf = Boolean.valueOf(adPhotoDetailParams9.getAutoPlayMusic());
        AdPhotoDetailParams adPhotoDetailParams10 = this.e;
        if (adPhotoDetailParams10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adParams");
            adPhotoDetailParams10 = null;
        }
        int statusBarHeight = adPhotoDetailParams10.getStatusBarHeight();
        AdPhotoDetailParams adPhotoDetailParams11 = this.e;
        if (adPhotoDetailParams11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adParams");
            adPhotoDetailParams11 = null;
        }
        int bottomTabHeight = adPhotoDetailParams11.getBottomTabHeight();
        AdPhotoDetailParams adPhotoDetailParams12 = this.e;
        if (adPhotoDetailParams12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adParams");
            adPhotoDetailParams12 = null;
        }
        C1665340tKT c1665340tKT = new C1665340tKT(awemeById, slidesPosition, bitmap, autoPlaySlides, eventType, pageType, playerKey, boolValueOf, statusBarHeight, bottomTabHeight, adPhotoDetailParams12.getLongDescExpanded());
        this.c = new QUIManager();
        this.d = new AdSlidePhotoRootModule((ViewGroup) view);
        QUIManager qUIManager = this.c;
        if (qUIManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootUIManager");
            qUIManager = null;
        }
        qUIManager.setFragment(this);
        GifImageSpanUtilsKt.tryCatch(new ALambdaS558S0200000_33(this, c1665340tKT, 8), AFLambdaS353S0000000_1.get$arr$(280));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d01c3, viewGroup, false);
    }
}
