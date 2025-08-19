package com.ss.android.ugc.aweme.commercialize.depend;

import X.InterfaceC21417518l0;
import X.InterfaceC879130YUa;
import X.InterfaceC879140YUb;
import Y.AObjectS66S1200000_31;
import Y.ARunnableS367S0100000_31;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseArray;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.commerce.model.CommerceActivityStruct;
import com.ss.android.ugc.aweme.commerce_challenge_impl.service.CommerceChallengeServiceImpl;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdData;
import com.ss.android.ugc.aweme.commercialize.service.AdRouterTaskFactoryServiceImpl;
import com.ss.android.ugc.aweme.commercialize_ad_api.service.ICommercializeAdServiceDependsProvider;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.landpage.IAdLandPageService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class CommercializeAdServiceDependsProviderImpl implements ICommercializeAdServiceDependsProvider {
    public static CommercializeAdServiceDependsProviderImpl LIZIZ() {
        return new CommercializeAdServiceDependsProviderImpl();
    }

    @Override // com.ss.android.ugc.aweme.commercialize_ad_api.service.ICommercializeAdServiceDependsProvider
    public final SparseArray<InterfaceC879140YUb> LIZ() {
        SparseArray<InterfaceC879140YUb> sparseArray = new SparseArray<>();
        sparseArray.put(4, new InterfaceC21417518l0() { // from class: X.0qV5
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC21417518l0
            public final void LIZIZ(Context context, Aweme aweme) {
                final Activity activityLIZ;
                String jumpWebUrl;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                if (context instanceof Activity) {
                    activityLIZ = (Activity) context;
                } else {
                    activityLIZ = C421590GYg.LIZ(context);
                }
                if (activityLIZ != null) {
                    CommerceActivityStruct activityPendant = aweme.getActivityPendant();
                    if (activityPendant != null) {
                        jumpWebUrl = activityPendant.getJumpWebUrl();
                    } else {
                        jumpWebUrl = null;
                    }
                    IAdLandPageService iAdLandPageService = IAdLandPageService.CC.get();
                    C1556130qUK c1556130qUK = new C1556130qUK();
                    c1556130qUK.LIZ(new AObjectS66S1200000_31(activityLIZ, aweme, jumpWebUrl, 0));
                    iAdLandPageService.initAdLightWebPageView(activityLIZ, (C1556020qU9) c1556130qUK.LIZ).setAdLightWebPageViewCallback(new InterfaceC1556170qUO() { // from class: X.0LTk
                        @Override // X.InterfaceC1556170qUO
                        public final void LIZ() {
                        }

                        @Override // X.InterfaceC1556170qUO
                        public final void onShow() {
                            Activity activity = activityLIZ;
                            if (activity instanceof AnonymousClass1463) {
                                C546000LMt c546000LMt = new C546000LMt(true);
                                c546000LMt.LIZIZ = activity.hashCode();
                                EventBusWrapper.post(c546000LMt);
                            }
                        }

                        @Override // X.InterfaceC1556170qUO
                        public final void onHide() {
                            Activity activity = activityLIZ;
                            if (activity instanceof AnonymousClass1463) {
                                C546000LMt c546000LMt = new C546000LMt(false);
                                c546000LMt.LIZIZ = activity.hashCode();
                                EventBusWrapper.post(c546000LMt);
                            }
                            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                            QmiHandler.setName2(transmitHandler, "AdOpenBaseUtils$1_onHide");
                            transmitHandler.post(new ARunnableS367S0100000_31(activityLIZ, 4));
                        }
                    });
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "AdOpenBaseUtils_openDouPlusTorchWebPage");
                    transmitHandler.post(new ARunnableS367S0100000_31(activityLIZ, 3));
                }
            }

            @Override // X.InterfaceC21417518l0
            public final boolean LJIIJ(Context context, Aweme aweme) {
                boolean useOrdinaryWeb;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                if (context == null || aweme.getSpecialSticker() == null) {
                    return false;
                }
                String openUrl = aweme.getSpecialSticker().getOpenUrl();
                if (!TextUtils.isEmpty(openUrl)) {
                    return AbstractC1566370qkq.LJIILLIIL(context, openUrl, false, null);
                }
                String linkUrl = aweme.getSpecialSticker().getLinkUrl();
                if (C1975207hj.LIZ(aweme)) {
                    useOrdinaryWeb = AwemeRawAdExtensions.LIZIZ(aweme).getUseOrdinaryWeb();
                } else {
                    useOrdinaryWeb = true;
                }
                String title = aweme.getSpecialSticker().getTitle();
                String complianceData = aweme.getSpecialSticker().getComplianceData();
                HashMap map = new HashMap();
                map.put("enter_from", "non_ad");
                map.put("bundle_biz_id", aweme.getSpecialSticker().getStickerId());
                if (!TextUtils.isEmpty(complianceData)) {
                    map.put("compliance_data", complianceData);
                }
                IAdContainerService iAdContainerServiceLIZ = AdContainerServiceProvider.LIZ();
                C1554290qRM c1554290qRM = new C1554290qRM();
                c1554290qRM.LIZ = context;
                c1554290qRM.LJIIIZ = linkUrl;
                c1554290qRM.LIZIZ = title;
                c1554290qRM.LIZJ = false;
                c1554290qRM.LIZLLL = map;
                c1554290qRM.LJ = useOrdinaryWeb;
                return iAdContainerServiceLIZ.LJIIL(c1554290qRM.LIZ());
            }

            @Override // X.InterfaceC21417518l0
            public final void LJI(Context context, Aweme aweme) {
                String uid;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                if (context != null && aweme.getActivityPendant() != null) {
                    CommerceActivityStruct activityPendant = aweme.getActivityPendant();
                    String jumpOpenUrl = activityPendant.getJumpOpenUrl();
                    String type = "";
                    if (!TextUtils.isEmpty(jumpOpenUrl)) {
                        try {
                            User author = aweme.getAuthor();
                            if (author == null) {
                                uid = "";
                            } else {
                                uid = author.getUid();
                            }
                            jumpOpenUrl = Uri.parse(jumpOpenUrl).buildUpon().appendQueryParameter("source_aid", aweme.getAid()).appendQueryParameter("author_id", uid).appendQueryParameter("follow_status", String.valueOf(aweme.getFollowStatus())).build().toString();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.ado", "apptpenur", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    if (!TextUtils.isEmpty(jumpOpenUrl)) {
                        try {
                            if (ProfileManager.VERSION.equals(Uri.parse(jumpOpenUrl).getQueryParameter("need_login"))) {
                                if (!AccountProxyService.userService().isLogin()) {
                                    AccountProxyService.showLogin(context, "draw_ad", "activity_pendant", new C0VSS().LIZ);
                                    return;
                                }
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.ut.ado", "chneelog", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                    C1554270qRK c1554270qRK = new C1554270qRK();
                    c1554270qRK.LJJIFFI(activityPendant.getJumpWebUrl());
                    c1554270qRK.LJIJ(jumpOpenUrl);
                    c1554270qRK.LJJI(activityPendant.getTitle());
                    c1554270qRK.LIZ.LIZIZ.LIZJ = false;
                    if (awemeRawAdLIZIZ != null) {
                        if (awemeRawAdLIZIZ.getType() != null) {
                            type = awemeRawAdLIZIZ.getType();
                        }
                        c1554270qRK.LJI(awemeRawAdLIZIZ.getCreativeId().longValue());
                        c1554270qRK.LJIILL(awemeRawAdLIZIZ.getLogExtra());
                        c1554270qRK.LJIIJ(awemeRawAdLIZIZ.getDownloadUrl());
                        c1554270qRK.LJIJI(awemeRawAdLIZIZ.getPackageName());
                        c1554270qRK.LIZLLL(awemeRawAdLIZIZ.getAppName());
                        c1554270qRK.LJJ(awemeRawAdLIZIZ.getUseOrdinaryWeb());
                        c1554270qRK.LIZIZ(type);
                    } else {
                        String configId = activityPendant.getConfigId();
                        C1554360qRT c1554360qRT = c1554270qRK.LIZ.LJFF;
                        c1554360qRT.LJIILL = configId;
                        c1554360qRT.LJIILLIIL = "non_ad";
                        c1554270qRK.LIZ.LJFF.LJIILIIL = activityPendant.getComplianceData();
                    }
                    AdRouterTaskFactoryServiceImpl.LJIILIIL().LIZIZ(c1554270qRK.LIZ, context).execute();
                }
            }
        });
        sparseArray.put(12, new InterfaceC879140YUb() { // from class: X.18l2
        });
        sparseArray.put(13, new InterfaceC879130YUa() { // from class: X.12XX
            @Override // X.InterfaceC879130YUa
            public final void LJFF(Context context, Challenge challenge) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(challenge, "challenge");
                CommerceChallengeServiceImpl.LJJ().LJIJJ(challenge);
                Intent intentBuildIntent = SmartRouter.buildRoute(context, "aweme://challenge/detail/").buildIntent();
                intentBuildIntent.putExtra("id", challenge.getCid());
                intentBuildIntent.putExtra("extra_challenge_from", "general_search");
                intentBuildIntent.putExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_CHALLENGE_TYPE", 0);
                intentBuildIntent.putExtra("extra_challenge_is_hashtag", false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intentBuildIntent);
            }

            @Override // X.InterfaceC879130YUa
            public final void LJIIIZ(Context context, String str, SearchAdData searchAdData) {
                long j;
                String str2;
                String str3;
                String str4;
                String str5;
                Long lValueOf;
                C1550150qKg c1550150qKg = new C1550150qKg();
                long j2 = 0;
                if (searchAdData != null) {
                    j = searchAdData.adId;
                } else {
                    j = 0;
                }
                c1550150qKg.LIZ = j;
                if (searchAdData == null || (str2 = searchAdData.logExtra) == null) {
                    str2 = "";
                }
                c1550150qKg.LIZIZ = str2;
                c1550150qKg.LIZJ = str;
                c1550150qKg.LJ = "result_ad";
                c1550150qKg.LJFF = "link";
                if (!AbstractC1566370qkq.LJIILLIIL(context, str, false, c1550150qKg)) {
                    IAdContainerService iAdContainerServiceLIZ = AdContainerServiceProvider.LIZ();
                    String str6 = null;
                    if (searchAdData != null) {
                        str3 = searchAdData.webUrl;
                        str4 = searchAdData.webTitle;
                    } else {
                        str3 = null;
                        str4 = null;
                    }
                    if (searchAdData != null) {
                        j2 = searchAdData.id;
                    }
                    Long lValueOf2 = Long.valueOf(j2);
                    if (searchAdData != null) {
                        str5 = searchAdData.logExtra;
                    } else {
                        str5 = null;
                    }
                    iAdContainerServiceLIZ.LJIIL(new C1554280qRL(context, str3, str4, false, null, true, new C1554370qRU(lValueOf2, str5, null, null, null, null, 4092), null, 3968));
                    IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                    if (searchAdData != null) {
                        lValueOf = Long.valueOf(searchAdData.id);
                    } else {
                        lValueOf = null;
                    }
                    String strValueOf = String.valueOf(lValueOf);
                    if (searchAdData != null) {
                        str6 = searchAdData.logExtra;
                    }
                    C19818112Zc c19818112ZcLIZ = iAdLogServiceLJI.LIZ("result_ad", "open_url_h5", strValueOf, str6, null, null);
                    c19818112ZcLIZ.LIZLLL("link", "refer");
                    c19818112ZcLIZ.LJIIIZ();
                }
            }
        });
        return sparseArray;
    }
}
