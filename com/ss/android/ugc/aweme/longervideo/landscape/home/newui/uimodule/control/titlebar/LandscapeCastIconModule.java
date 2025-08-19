package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.titlebar;

import X.C1694520u5X;
import X.C1D7C;
import X.C2294608s9;
import X.C2297808sf;
import X.C2302908tU;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeLayoutUIOpt;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OLandscapeCastIconPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastLegoShowIconExperiment;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.SVCastIconShowExperiment;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeCastIconModule extends QUIModule {
    public static final /* synthetic */ int a = 0;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeCastIconModule";
    }

    public LandscapeCastIconModule() {
        super(R.id.p6p);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        qGroupPresenter.add(new OLandscapeCastIconPresenter(fragment));
        Fragment fragment2 = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment2);
        qGroupPresenter.add(new C2302908tU(fragment2));
        return qGroupPresenter;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        LandscapeFeedItem landscapeFeedItem2;
        Aweme aweme;
        Video video;
        Video video2;
        UrlModel downloadAddr;
        List<String> urlList;
        String str;
        LandscapeFeedItem landscapeFeedItem3;
        Aweme aweme2;
        User author;
        LandscapeFeedItem landscapeFeedItem4;
        Aweme aweme3;
        Aweme aweme4;
        Aweme aweme5;
        LandscapeFeedItem landscapeFeedItem5;
        LandscapeFeedItem landscapeFeedItem6;
        if (!C2294608s9.LIZ(qModel) || !CastLegoShowIconExperiment.getDistance()) {
            return 8;
        }
        boolean z = qModel instanceof LandscapeFeedItem;
        Aweme aweme6 = null;
        if (z) {
            landscapeFeedItem = (LandscapeFeedItem) qModel;
        } else {
            landscapeFeedItem = null;
        }
        if (landscapeFeedItem != null && (aweme4 = landscapeFeedItem.getAweme()) != null && aweme4.isCopyRightLongVideo()) {
            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
            if (z && (landscapeFeedItem6 = (LandscapeFeedItem) qModel) != null) {
                aweme5 = landscapeFeedItem6.getAweme();
            } else {
                aweme5 = null;
            }
            if (!privacyPermissionService.LIZ(aweme5)) {
                C1694520u5X c1694520u5X = C1694520u5X.LIZIZ;
                if (z && (landscapeFeedItem5 = (LandscapeFeedItem) qModel) != null) {
                    aweme6 = landscapeFeedItem5.getAweme();
                }
                if (!c1694520u5X.LJIIL(aweme6) && C1D7C.LIZ()) {
                    return 0;
                }
            }
            return 8;
        }
        if (z) {
            landscapeFeedItem2 = (LandscapeFeedItem) qModel;
        } else {
            landscapeFeedItem2 = null;
        }
        if (landscapeFeedItem2 == null || (aweme3 = landscapeFeedItem2.getAweme()) == null || !aweme3.isSelfSee()) {
            PrivacyPermissionService privacyPermissionService2 = PrivacyPermissionService.LIZIZ;
            if (z && (landscapeFeedItem4 = (LandscapeFeedItem) qModel) != null) {
                aweme = landscapeFeedItem4.getAweme();
            } else {
                aweme = null;
            }
            if (privacyPermissionService2.LJFF(aweme)) {
                if (z) {
                    LandscapeFeedItem landscapeFeedItem7 = (LandscapeFeedItem) qModel;
                    if (landscapeFeedItem7 != null && (aweme2 = landscapeFeedItem7.getAweme()) != null && (author = aweme2.getAuthor()) != null && author.isSecret()) {
                        return 8;
                    }
                    if (z && (landscapeFeedItem3 = (LandscapeFeedItem) qModel) != null) {
                        aweme6 = landscapeFeedItem3.getAweme();
                    }
                }
                if (!SVCastIconShowExperiment.LIZIZ()) {
                    if (aweme6 == null || aweme6.isNotFreeSeriesAweme() || aweme6.isNorFreeAweme()) {
                        return 8;
                    }
                    video = aweme6.getVideo();
                    if (((video == null && (downloadAddr = video.getH264PlayAddr()) != null) || ((video2 = aweme6.getVideo()) != null && (downloadAddr = video2.getDownloadAddr()) != null)) && (urlList = downloadAddr.getUrlList()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null && str.length() != 0 && C1D7C.LIZ()) {
                        return 0;
                    }
                } else if (aweme6 != null) {
                    video = aweme6.getVideo();
                    if (video == null) {
                    }
                }
            }
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        DuxImageView duxImageView = new DuxImageView(context, null, 6, 0);
        duxImageView.setId(R.id.p6__res_0x7f0a6b48);
        SceneContextHookUtil.setViewInvokePoint(duxImageView, "com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.titlebar.LandscapeCastIconModule.onCreateView()");
        int i2 = C2297808sf.LIZ;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i2, i2);
        if (LandscapeLayoutUIOpt.LIZJ()) {
            int i3 = C2297808sf.LIZJ;
            layoutParams.setMargins(i3, i3, i3, i3);
        } else {
            int i4 = C2297808sf.LIZIZ;
            int i5 = C2297808sf.LIZJ;
            layoutParams.setMargins(i4, i5, i4, i5);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, layoutParams);
        if (LandscapeLayoutUIOpt.LJ()) {
            i = R.drawable.__res_0x7f082f56;
        } else {
            i = R.drawable.__res_0x7f082f58;
        }
        Drawable drawable = ContextCompat.getDrawable(context, i);
        if (drawable != null) {
            DrawableCompat.wrap(drawable);
            Drawable drawableMutate = drawable.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse));
            duxImageView.setImageDrawable(drawableMutate);
        }
        return duxImageView;
    }
}
