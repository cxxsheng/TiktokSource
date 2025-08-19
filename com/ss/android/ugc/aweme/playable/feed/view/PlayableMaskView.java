package com.ss.android.ugc.aweme.playable.feed.view;

import X.C0XNL;
import X.C1553830qQc;
import X.C190M;
import X.C19I5;
import X.C19I8;
import X.C19IA;
import X.C19IJ;
import X.C19IM;
import X.C2227308hI;
import X.C835860Wjt;
import X.C930390aD4;
import X.InterfaceC13300052h;
import Y.ACListenerS29S1100000_2;
import Y.ACListenerS41S0300000_44;
import Y.ACListenerS56S0200000_44;
import Y.ACListenerS81S0100000_44;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.service.AdRouterTaskFactoryServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.commercialize.utils.open.WechatOpenUtilsImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.PkgInfos;
import com.ss.android.ugc.aweme.feed.model.playable.AppInfoModel;
import com.ss.android.ugc.aweme.feed.model.playable.ButtonInfo;
import com.ss.android.ugc.aweme.feed.model.playable.DownloadInfo;
import com.ss.android.ugc.aweme.feed.model.playable.MaskModel;
import com.ss.android.ugc.aweme.feed.model.playable.RatingModel;
import com.ss.android.ugc.aweme.feed.model.playable.RewardInfoModel;
import com.ss.android.ugc.aweme.feed.model.playable.TagModel;
import com.ss.android.ugc.aweme.feed.model.playable.TransformInfo;
import defpackage.v2;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS517S0200000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class PlayableMaskView extends ConstraintLayout {
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public ObjectAnimator H0;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f11594J;
    public final Lazy K;
    public final Lazy L;
    public Aweme L0;
    public final Lazy M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f11595O;
    public final Lazy P;
    public final AwemeRawAd P0;
    public final Lazy Q;
    public final Lazy R;
    public final Lazy S;
    public final Lazy T;
    public final Lazy U;
    public final Lazy V;
    public final InterfaceC13300052h W;
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11596m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f11597t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    private final TextView getAppDescriptionTextView() {
        return (TextView) this.e.getValue();
    }

    private final ViewGroup getAppDownloadContainer() {
        return (ViewGroup) this.Q.getValue();
    }

    private final TextView getAppDownloadNumTextView() {
        return (TextView) this.j.getValue();
    }

    private final TextView getAppDownloadUnitTextView() {
        return (TextView) this.k.getValue();
    }

    private final ViewGroup getAppExtraInfoLayout() {
        return (ViewGroup) this.w.getValue();
    }

    private final ViewGroup getAppFileContainer() {
        return (ViewGroup) this.R.getValue();
    }

    private final SmartImageView getAppIconView() {
        return (SmartImageView) this.c.getValue();
    }

    private final ViewGroup getAppInfoLayout() {
        return (ViewGroup) this.y.getValue();
    }

    private final ViewGroup getAppInfoTipContainer() {
        return (ViewGroup) this.V.getValue();
    }

    private final TextView getAppNameTextView() {
        return (TextView) this.d.getValue();
    }

    private final TextView getAppPermissionTextView() {
        return (TextView) this.r.getValue();
    }

    private final TextView getAppPrivacyTextView() {
        return (TextView) this.s.getValue();
    }

    private final ViewGroup getAppScoreContainer() {
        return (ViewGroup) this.P.getValue();
    }

    private final TextView getAppScoreTextView() {
        return (TextView) this.h.getValue();
    }

    private final SmartImageView getBubbleIcon() {
        return (SmartImageView) this.f11594J.getValue();
    }

    private final TextView getBubbleNumTextView() {
        return (TextView) this.L.getValue();
    }

    private final TextView getBubbleTitleTextView() {
        return (TextView) this.K.getValue();
    }

    private final TextView getBubbleUnitTextView() {
        return (TextView) this.M.getValue();
    }

    private final TextView getCompanyNameTextView() {
        return (TextView) this.p.getValue();
    }

    private final TextView getCopyTextView() {
        return (TextView) this.F.getValue();
    }

    private final SmartImageView getCouponIcon() {
        return (SmartImageView) this.B.getValue();
    }

    private final TextView getCouponTextView() {
        return (TextView) this.C.getValue();
    }

    private final ViewGroup getDeveloperInfoLayout() {
        return (ViewGroup) this.x.getValue();
    }

    private final TextView getDownloadNumTextTextView() {
        return (TextView) this.l.getValue();
    }

    private final ViewGroup getFallbackImageContainer() {
        return (ViewGroup) this.T.getValue();
    }

    private final View getFallbackImageDivider() {
        return (View) this.S.getValue();
    }

    private final SmartImageView getFallbackImageView() {
        return (SmartImageView) this.U.getValue();
    }

    private final TextView getFileSizeTextTextView() {
        return (TextView) this.o.getValue();
    }

    private final TextView getFileSizeTextView() {
        return (TextView) this.f11596m.getValue();
    }

    private final TextView getFileSizeUnitTextView() {
        return (TextView) this.n.getValue();
    }

    private final Button getLandpageButton() {
        return (Button) this.u.getValue();
    }

    private final TextView getPriceTextView() {
        return (TextView) this.G.getValue();
    }

    private final TextView getPriceUnitTextView() {
        return (TextView) this.H.getValue();
    }

    private final Button getReplayButton() {
        return (Button) this.v.getValue();
    }

    private final StarRatingBar getStarRatingBar() {
        return (StarRatingBar) this.i.getValue();
    }

    private final ViewGroup getTagsLayout() {
        return (ViewGroup) this.z.getValue();
    }

    private final TextView getTimeTextView() {
        return (TextView) this.D.getValue();
    }

    private final TextView getVersionTextView() {
        return (TextView) this.q.getValue();
    }

    private final TextView getWhiteTag() {
        return (TextView) this.g.getValue();
    }

    private final TextView getYellowTag() {
        return (TextView) this.f.getValue();
    }

    public final View getBubbleView() {
        return (View) this.I.getValue();
    }

    public final View getContainerView() {
        return (View) this.a.getValue();
    }

    public final TextView getCouponCodeTextView() {
        return (TextView) this.E.getValue();
    }

    public final View getCouponView() {
        return (View) this.A.getValue();
    }

    public final PlayableDownloadBarView getDownloadBar() {
        return (PlayableDownloadBarView) this.f11597t.getValue();
    }

    public final View getMaskBackgroundView() {
        return (View) this.b.getValue();
    }

    public final TextView getPictureDescriptionTextView() {
        return (TextView) this.f11595O.getValue();
    }

    public final RecyclerView getPictureRecyclerView() {
        return (RecyclerView) this.N.getValue();
    }

    public final void T1() {
        View couponView = getCouponView();
        if (couponView != null) {
            couponView.setVisibility(0);
            TranslateAnimation translateAnimation = new TranslateAnimation(1, -1.0f, 1, 0.0f, 1, 0.0f, 1, 0.0f);
            translateAnimation.setDuration(200L);
            couponView.startAnimation(translateAnimation);
        }
    }

    public final void setAweme(Aweme aweme) {
        this.L0 = aweme;
    }

    public static boolean E1(List list) {
        if (list != null && list.isEmpty()) {
            return true;
        }
        if (!H1(list) || !L1(list)) {
            return false;
        }
        return true;
    }

    public static boolean I1(RatingModel ratingModel) {
        if (ratingModel != null && ratingModel.getCurrentStar() != null && ratingModel.getTotalStar() != null) {
            return false;
        }
        return true;
    }

    private final void setAppDescriptionTextView(String str) {
        TextView appDescriptionTextView = getAppDescriptionTextView();
        if (appDescriptionTextView != null) {
            if (str == null) {
                str = "";
            }
            appDescriptionTextView.setText(str);
        }
        TextView appDescriptionTextView2 = getAppDescriptionTextView();
        if (appDescriptionTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appDescriptionTextView2, new ACListenerS81S0100000_44(this, 29));
        }
    }

    private final void setAppNameTextView(String str) {
        TextView appNameTextView = getAppNameTextView();
        if (appNameTextView != null) {
            if (str == null) {
                str = "";
            }
            appNameTextView.setText(str);
        }
        TextView appNameTextView2 = getAppNameTextView();
        if (appNameTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appNameTextView2, new ACListenerS81S0100000_44(this, 31));
        }
    }

    private final void setCompanyNameTextView(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("开发者：");
        if (str == null) {
            str = "";
        }
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        TextView companyNameTextView = getCompanyNameTextView();
        if (companyNameTextView != null) {
            companyNameTextView.setText(strRelease);
        }
    }

    private final void setVersionTextView(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("版本：");
        if (str == null) {
            str = "";
        }
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        TextView versionTextView = getVersionTextView();
        if (versionTextView != null) {
            versionTextView.setText(strRelease);
        }
    }

    public static boolean H1(List list) {
        if (list != null && list.isEmpty()) {
            return true;
        }
        Intrinsics.checkNotNull(list);
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AppInfoModel appInfoModel = (AppInfoModel) it.next();
            Integer type = appInfoModel.getType();
            if (type != null && type.intValue() == 1 && appInfoModel.getValue() != null) {
                return false;
            }
        }
        return true;
    }

    private final void setAppIconView(UrlModel urlModel) {
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
        lightenImageRequestBuilderLoad.callerId("PlayableMaskView");
        lightenImageRequestBuilderLoad.into(getAppIconView());
        lightenImageRequestBuilderLoad.display();
        SmartImageView appIconView = getAppIconView();
        if (appIconView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appIconView, new ACListenerS81S0100000_44(this, 30));
        }
    }

    private final void setAppPermissionTextView(String str) {
        TextView appPermissionTextView = getAppPermissionTextView();
        if (appPermissionTextView != null) {
            appPermissionTextView.setText(getContext().getResources().getString(R.string.__res_0x7f110631));
        }
        TextView appPermissionTextView2 = getAppPermissionTextView();
        if (appPermissionTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appPermissionTextView2, new ACListenerS29S1100000_2(this, str, 36));
        }
    }

    private final void setAppPrivacyTextView(String str) {
        TextView appPrivacyTextView = getAppPrivacyTextView();
        if (appPrivacyTextView != null) {
            appPrivacyTextView.setText(getContext().getResources().getString(R.string.__res_0x7f110632));
        }
        TextView appPrivacyTextView2 = getAppPrivacyTextView();
        if (appPrivacyTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appPrivacyTextView2, new ACListenerS29S1100000_2(this, str, 37));
        }
    }

    public final boolean D1(AwemeRawAd awemeRawAd) {
        PkgInfos pkgInfos;
        PkgInfos pkgInfos2;
        PkgInfos pkgInfos3;
        PkgInfos pkgInfos4;
        if (awemeRawAd != null && (pkgInfos = awemeRawAd.getPkgInfos()) != null && pkgInfos.getDeveloperName() != null && (pkgInfos2 = awemeRawAd.getPkgInfos()) != null && pkgInfos2.getVersionName() != null && (pkgInfos3 = awemeRawAd.getPkgInfos()) != null && pkgInfos3.getPermissionUrl() != null && (pkgInfos4 = awemeRawAd.getPkgInfos()) != null && pkgInfos4.getPolicyUrl() != null) {
            return true;
        }
        return false;
    }

    public final void V1(UrlModel urlModel) {
        if (urlModel == null) {
            return;
        }
        ViewGroup fallbackImageContainer = getFallbackImageContainer();
        if (fallbackImageContainer != null) {
            fallbackImageContainer.setVisibility(0);
        }
        View fallbackImageDivider = getFallbackImageDivider();
        if (fallbackImageDivider != null) {
            fallbackImageDivider.setVisibility(0);
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
        lightenImageRequestBuilderLoad.callerId("PlayableMaskView");
        lightenImageRequestBuilderLoad.into(getFallbackImageView());
        lightenImageRequestBuilderLoad.display();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.v.pla116", "com_ss_android_ugc_aweme_playable_feed_view_PlayableMaskView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static boolean L1(List list) {
        if (list != null && list.isEmpty()) {
            return true;
        }
        Intrinsics.checkNotNull(list);
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AppInfoModel appInfoModel = (AppInfoModel) it.next();
            Integer type = appInfoModel.getType();
            if (type != null && type.intValue() == 2 && appInfoModel.getValue() != null) {
                return false;
            }
        }
        return true;
    }

    private final void setAppDownloadNumTextView(AppInfoModel appInfoModel) throws Resources.NotFoundException {
        String string;
        TextView appDownloadNumTextView = getAppDownloadNumTextView();
        if (appDownloadNumTextView != null) {
            Float value = appInfoModel.getValue();
            if (value != null) {
                string = value.toString();
            } else {
                string = null;
            }
            appDownloadNumTextView.setText(string);
        }
        TextView appDownloadUnitTextView = getAppDownloadUnitTextView();
        if (appDownloadUnitTextView != null) {
            String unit = appInfoModel.getUnit();
            if (unit == null) {
                unit = getContext().getResources().getString(R.string.__res_0x7f110627);
                Intrinsics.checkNotNullExpressionValue(unit, "getString(...)");
            }
            appDownloadUnitTextView.setText(unit);
        }
        TextView downloadNumTextTextView = getDownloadNumTextTextView();
        if (downloadNumTextTextView != null) {
            String title = appInfoModel.getTitle();
            if (title == null) {
                title = getContext().getResources().getString(R.string.__res_0x7f112631);
                Intrinsics.checkNotNullExpressionValue(title, "getString(...)");
            }
            downloadNumTextTextView.setText(title);
        }
    }

    private final void setComplianceInformation(AwemeRawAd awemeRawAd) {
        String developerName;
        String versionName;
        String permissionUrl;
        PkgInfos pkgInfos;
        PkgInfos pkgInfos2;
        PkgInfos pkgInfos3;
        PkgInfos pkgInfos4;
        String policyUrl = null;
        if (awemeRawAd != null && (pkgInfos4 = awemeRawAd.getPkgInfos()) != null) {
            developerName = pkgInfos4.getDeveloperName();
        } else {
            developerName = null;
        }
        setCompanyNameTextView(developerName);
        if (awemeRawAd != null && (pkgInfos3 = awemeRawAd.getPkgInfos()) != null) {
            versionName = pkgInfos3.getVersionName();
        } else {
            versionName = null;
        }
        setVersionTextView(versionName);
        if (awemeRawAd != null && (pkgInfos2 = awemeRawAd.getPkgInfos()) != null) {
            permissionUrl = pkgInfos2.getPermissionUrl();
        } else {
            permissionUrl = null;
        }
        setAppPermissionTextView(permissionUrl);
        if (awemeRawAd != null && (pkgInfos = awemeRawAd.getPkgInfos()) != null) {
            policyUrl = pkgInfos.getPolicyUrl();
        }
        setAppPrivacyTextView(policyUrl);
    }

    private final void setDownloadButton(AwemeRawAd awemeRawAd) {
        TransformInfo transformInfo;
        DownloadInfo downloadInfo;
        MaskModel maskModelLIZIZ = C19I8.LIZIZ(awemeRawAd);
        C190M c190m = new C190M();
        if (maskModelLIZIZ != null && (transformInfo = maskModelLIZIZ.getTransformInfo()) != null && (downloadInfo = transformInfo.getDownloadInfo()) != null) {
            String startTitle = downloadInfo.getStartTitle();
            if (startTitle != null) {
                c190m.LIZ = startTitle;
            }
            String continueTitle = downloadInfo.getContinueTitle();
            if (continueTitle != null) {
                c190m.LIZIZ = continueTitle;
            }
            String restartTitle = downloadInfo.getRestartTitle();
            if (restartTitle != null) {
                c190m.LIZJ = restartTitle;
            }
            String installTitle = downloadInfo.getInstallTitle();
            if (installTitle != null) {
                c190m.LJ = installTitle;
            }
            String openAppTitle = downloadInfo.getOpenAppTitle();
            if (openAppTitle != null) {
                c190m.LIZLLL = openAppTitle;
            }
        }
        PlayableDownloadBarView downloadBar = getDownloadBar();
        if (downloadBar != null) {
            downloadBar.setDownloadStatusListener(new ALambdaS517S0200000_44(maskModelLIZIZ, this, 39));
        }
        PlayableDownloadBarView downloadBar2 = getDownloadBar();
        if (downloadBar2 != null) {
            downloadBar2.g = c190m;
            downloadBar2.h = new ACListenerS56S0200000_44(maskModelLIZIZ, this, 4);
            downloadBar2.LIZIZ(100, awemeRawAd);
        }
    }

    private final void setFileSizeTextView(AppInfoModel appInfoModel) throws Resources.NotFoundException {
        TextView fileSizeTextView = getFileSizeTextView();
        if (fileSizeTextView != null) {
            fileSizeTextView.setText(String.valueOf(appInfoModel.getValue()));
        }
        TextView fileSizeUnitTextView = getFileSizeUnitTextView();
        if (fileSizeUnitTextView != null) {
            String unit = appInfoModel.getUnit();
            if (unit == null) {
                unit = getContext().getResources().getString(R.string.__res_0x7f113080);
                Intrinsics.checkNotNullExpressionValue(unit, "getString(...)");
            }
            fileSizeUnitTextView.setText(unit);
        }
        TextView fileSizeTextTextView = getFileSizeTextTextView();
        if (fileSizeTextTextView != null) {
            String title = appInfoModel.getTitle();
            if (title == null) {
                title = getContext().getResources().getString(R.string.__res_0x7f11307f);
                Intrinsics.checkNotNullExpressionValue(title, "getString(...)");
            }
            fileSizeTextTextView.setText(title);
        }
    }

    private final void setLandpageButton(AwemeRawAd awemeRawAd) {
        RewardInfoModel rewardInfo;
        String title;
        TransformInfo transformInfo;
        ButtonInfo landPageInfo;
        MaskModel maskModelLIZIZ = C19I8.LIZIZ(awemeRawAd);
        Button landpageButton = getLandpageButton();
        ObjectAnimator objectAnimatorLJ = null;
        if (landpageButton != null) {
            if (maskModelLIZIZ != null && (transformInfo = maskModelLIZIZ.getTransformInfo()) != null && (landPageInfo = transformInfo.getLandPageInfo()) != null) {
                title = landPageInfo.getTitle();
            } else {
                title = null;
            }
            landpageButton.setText(title);
        }
        if (maskModelLIZIZ != null && (rewardInfo = maskModelLIZIZ.getRewardInfo()) != null && rewardInfo.getRewardType() != null) {
            View bubbleView = getBubbleView();
            if (bubbleView != null) {
                bubbleView.setVisibility(0);
            }
            View bubbleView2 = getBubbleView();
            if (bubbleView2 != null) {
                bubbleView2.startAnimation(C19IJ.LIZ());
            }
            View bubbleView3 = getBubbleView();
            if (bubbleView3 != null) {
                objectAnimatorLJ = C19IJ.LJ(bubbleView3);
            }
            this.H0 = objectAnimatorLJ;
        }
        Button landpageButton2 = getLandpageButton();
        if (landpageButton2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(landpageButton2, new ACListenerS41S0300000_44(maskModelLIZIZ, this, awemeRawAd, 3));
        }
    }

    private final void setStarRatingBar(RatingModel ratingModel) {
        float fFloatValue;
        int iFloatValue;
        Float currentStar = ratingModel.getCurrentStar();
        if (currentStar != null) {
            fFloatValue = currentStar.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        double d = fFloatValue;
        if (d > 3.0d && d <= 3.5d) {
            fFloatValue = 3.5f;
        } else if (d > 3.5d && d <= 4.0d) {
            fFloatValue = 4.0f;
        } else if (d > 4.0d && d <= 4.5d) {
            fFloatValue = 4.5f;
        } else if (d > 4.5d) {
            fFloatValue = 5.0f;
        }
        TextView appScoreTextView = getAppScoreTextView();
        if (appScoreTextView != null) {
            appScoreTextView.setText(getContext().getResources().getString(R.string.__res_0x7f110634));
        }
        StarRatingBar starRatingBar = getStarRatingBar();
        if (starRatingBar != null) {
            Float totalStar = ratingModel.getTotalStar();
            if (totalStar != null) {
                iFloatValue = (int) totalStar.floatValue();
            } else {
                iFloatValue = 5;
            }
            starRatingBar.setTotalStars(iFloatValue);
        }
        StarRatingBar starRatingBar2 = getStarRatingBar();
        if (starRatingBar2 != null) {
            starRatingBar2.setCurrStars(fFloatValue);
        }
        StarRatingBar starRatingBar3 = getStarRatingBar();
        if (starRatingBar3 != null) {
            starRatingBar3.setClickable(false);
        }
    }

    private final void setTagsLayout(List<TagModel> list) {
        if (list != null && list.size() >= 2) {
            TextView yellowTag = getYellowTag();
            String str = "";
            if (yellowTag != null) {
                String title = list.get(0).getTitle();
                if (title == null) {
                    title = "";
                }
                yellowTag.setText(title);
            }
            TextView whiteTag = getWhiteTag();
            if (whiteTag != null) {
                String title2 = list.get(1).getTitle();
                if (title2 != null) {
                    str = title2;
                }
                whiteTag.setText(str);
                return;
            }
            return;
        }
        ViewGroup tagsLayout = getTagsLayout();
        if (tagsLayout != null) {
            tagsLayout.setVisibility(8);
        }
    }

    public final void P1(AwemeRawAd awemeRawAd) {
        String strValueOf;
        JSONObject jSONObjectLIZJ;
        ISendTrackService.LIZ.getClass();
        C930390aD4.LIZ().LIZ("click", awemeRawAd.getClickTrackUrlList(), awemeRawAd.getCreativeId(), awemeRawAd.getLogExtra());
        AwemeRawAd awemeRawAd2 = this.P0;
        if (awemeRawAd2 != null && awemeRawAd2.isFeedPlayable()) {
            strValueOf = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C19IA.LIZIZ());
        } else {
            AwemeRawAd awemeRawAd3 = this.P0;
            if (awemeRawAd3 != null && awemeRawAd3.isInteractiveVideo()) {
                C19I5 c19i5LIZJ = C19IM.LIZJ(awemeRawAd);
                if (c19i5LIZJ != null) {
                    jSONObjectLIZJ = c19i5LIZJ.LIZJ();
                } else {
                    jSONObjectLIZJ = null;
                }
                strValueOf = String.valueOf(jSONObjectLIZJ);
            } else {
                strValueOf = "";
            }
        }
        Intrinsics.checkNotNull(strValueOf);
        Aweme aweme = new Aweme();
        AwemeRawAdExtensions.LJIJI(aweme, awemeRawAd);
        aweme.setAd(true);
        if (WechatOpenUtilsImpl.LJI().LIZIZ(getContext(), aweme)) {
            return;
        }
        IAdRouterTaskFactoryService iAdRouterTaskFactoryServiceLJIILIIL = AdRouterTaskFactoryServiceImpl.LJIILIIL();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        iAdRouterTaskFactoryServiceLJIILIIL.LJIIJJI(C1553830qQc.LIZ(this.L0, awemeRawAd, "background_ad", strValueOf), context).execute();
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setAppInformation(com.ss.android.ugc.aweme.feed.model.AwemeRawAd r9) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1111
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playable.feed.view.PlayableMaskView.setAppInformation(com.ss.android.ugc.aweme.feed.model.AwemeRawAd):void");
    }

    public final void Q1(String str, boolean z) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        if (str == null) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#122B4F");
        } else {
            try {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.v.pla116", "sealpba", "java/lang/Exception", ProfileManager.VERSION);
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#122B4F");
            }
        }
        BuildersKt__Builders_commonKt.launch$default(C835860Wjt.LIZIZ(), null, null, new PlayableMaskView$setAlphaBackground$1(1, 40, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, z, this, null), 3, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x05a5  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0678  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x04ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PlayableMaskView(android.content.Context r15, boolean r16, java.lang.Boolean r17, final com.ss.android.ugc.aweme.feed.model.AwemeRawAd r18, java.lang.String r19, X.InterfaceC13300052h r20) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1904
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playable.feed.view.PlayableMaskView.<init>(android.content.Context, boolean, java.lang.Boolean, com.ss.android.ugc.aweme.feed.model.AwemeRawAd, java.lang.String, X.052h):void");
    }
}
