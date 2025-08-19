package com.ss.android.ugc.aweme.profile.service;

import X.AbstractC922680a0d;
import X.C0H83;
import X.C1019740cXB;
import X.C10QY;
import X.C1292900jdl;
import X.C1363380lTR;
import X.C1776390wDa;
import X.C19818012Zb;
import X.C19818112Zc;
import X.C2268608nx;
import X.C620150ODy;
import X.C840820Wrt;
import X.C877410YNk;
import X.C923160a1P;
import X.C937470aOU;
import X.InterfaceC1017920cUF;
import X.InterfaceC1776400wDb;
import X.InterfaceC2261831DYc;
import X.InterfaceC2264051Dcm;
import X.InterfaceC540780L2r;
import Y.AObjectS297S0100000_4;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.text.TextUtils;
import android.text.style.ReplacementSpan;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.imagepipeline.request.Postprocessor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.bindmobile.legacy.LegacyBindServiceImpl;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bind.BindGuideServiceImpl;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.landpage.AwemeRawAdUserExtensions;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.service.event.ChatRoomEvent;
import com.ss.android.ugc.aweme.landpage.IAdLandPageService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.profile.model.RankingInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes40.dex */
public final class ProfileDependentComponentImpl implements IProfileDependentComponentService, InterfaceC540780L2r {
    public static ProfileDependentComponentImpl LJIJI() {
        return new ProfileDependentComponentImpl();
    }

    @Override // X.InterfaceC540780L2r
    public final void LJFF() {
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final InterfaceC540780L2r bridgeService() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final Function5<Activity, Fragment, Integer, String, String, Unit> LJIILJJIL() {
        return ProfileDependentComponentImpl$startCameraActivity$1.INSTANCE;
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final InterfaceC2264051Dcm LIZIZ() {
        return new InterfaceC2264051Dcm() { // from class: X.0qir
            @Override // X.InterfaceC2264051Dcm
            public final boolean LIZ(Aweme aweme) {
                return C1565710qjm.LIZ(aweme);
            }

            @Override // X.InterfaceC2264051Dcm
            public final boolean LIZLLL(Aweme aweme) {
                if (aweme == null) {
                    return false;
                }
                return BdpApiUtils.useLynxContainer(AwemeRawAdExtensions.LIZIZ(aweme));
            }

            @Override // X.InterfaceC2264051Dcm
            public final boolean LJIILIIL(Activity activity) {
                return IAdLandPageService.CC.get().isAdLightWebPageShowing(activity, Integer.valueOf(R.id.uvj));
            }

            public static String LJIILLIIL(AwemeRawAd awemeRawAd) {
                if (awemeRawAd == null) {
                    return null;
                }
                if (awemeRawAd.getRealUserProfileAdType() == 2) {
                    return "middle_bar";
                }
                if (awemeRawAd.getRealUserProfileAdType() == 3) {
                    return "big_bar";
                }
                if (awemeRawAd.getRealUserProfileAdType() != 4) {
                    return null;
                }
                return "huge_bar";
            }

            @Override // X.InterfaceC2264051Dcm
            public final void LJFF(Aweme aweme) {
                String strLJIILLIIL = LJIILLIIL(AwemeRawAdExtensions.LIZIZ(aweme));
                C19818112Zc c19818112ZcLIZ = C19818012Zb.LIZ(AwemeRawAdExtensions.LIZIZ(aweme), "native_landing_ad", "follow");
                c19818112ZcLIZ.LIZJ(Integer.valueOf(aweme.getFollowStatus()), "is_fans");
                c19818112ZcLIZ.LIZJ(strLJIILLIIL, "bar_type");
                c19818112ZcLIZ.LIZLLL("top_bar", "refer");
                c19818112ZcLIZ.LJIIIZ();
            }

            @Override // X.InterfaceC2264051Dcm
            public final void LJIIJJI(Aweme aweme) {
                String strLJIILLIIL = LJIILLIIL(AwemeRawAdExtensions.LIZIZ(aweme));
                C19818112Zc c19818112ZcLIZ = C19818012Zb.LIZ(AwemeRawAdExtensions.LIZIZ(aweme), "native_landing_ad", "otherclick");
                c19818112ZcLIZ.LIZJ(Integer.valueOf(aweme.getFollowStatus()), "is_fans");
                c19818112ZcLIZ.LIZJ(strLJIILLIIL, "bar_type");
                c19818112ZcLIZ.LIZLLL("top_bar", "refer");
                c19818112ZcLIZ.LJIIIZ();
            }

            @Override // X.InterfaceC2264051Dcm
            public final void LJIIIIZZ(FragmentActivity fragmentActivity, Aweme aweme) {
                AnonymousClass1980.LJJLI(fragmentActivity, aweme);
            }

            @Override // X.InterfaceC2264051Dcm
            public final boolean LJIIIZ(AwemeRawAd awemeRawAd, String str) {
                if (awemeRawAd == null) {
                    return false;
                }
                return C1565130qiq.LIZ(awemeRawAd, str);
            }

            @Override // X.InterfaceC2264051Dcm
            public final void LJIILL(FragmentActivity fragmentActivity, Aweme aweme) {
                AnonymousClass1980.onRawAdEvent(fragmentActivity, "open_url_h5", aweme, AnonymousClass1980.LJIIL(fragmentActivity, aweme));
            }

            @Override // X.InterfaceC2264051Dcm
            public final boolean LJ(FragmentActivity fragmentActivity, String str) {
                IAdContainerService iAdContainerServiceLIZ = AdContainerServiceProvider.LIZ();
                C1554290qRM c1554290qRM = new C1554290qRM();
                c1554290qRM.LIZ = fragmentActivity;
                c1554290qRM.LJIIIZ = str;
                c1554290qRM.LIZIZ = null;
                c1554290qRM.LIZJ = true;
                c1554290qRM.LIZLLL = null;
                return iAdContainerServiceLIZ.LJIIL(c1554290qRM.LIZ());
            }

            @Override // X.InterfaceC2264051Dcm
            public final void LJI(Activity activity, boolean z) {
                IAdLandPageService iAdLandPageService = IAdLandPageService.CC.get();
                Integer numValueOf = Integer.valueOf(R.id.uvj);
                iAdLandPageService.dismissAdLightWebPage(activity, numValueOf);
                if (z) {
                    IAdLandPageService.CC.get().releaseAdLightWebPage(activity, numValueOf);
                }
            }

            @Override // X.InterfaceC2264051Dcm
            public final boolean LJIIJ(FragmentActivity fragmentActivity, String str, boolean z) {
                return AbstractC1566370qkq.LJIJJLI(fragmentActivity, str, z);
            }

            @Override // X.InterfaceC2264051Dcm
            public final void LIZJ(FragmentActivity fragmentActivity, Aweme aweme, String str) {
                if (fragmentActivity == null) {
                    return;
                }
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if (AwemeRawAdUserExtensions.LIZIZ(awemeRawAdLIZIZ) != null) {
                    C19818112Zc c19818112ZcLIZ = C19818012Zb.LIZ(AwemeRawAdExtensions.LIZIZ(aweme), "native_landing_ad", "othershow");
                    c19818112ZcLIZ.LIZJ(Integer.valueOf(aweme.getFollowStatus()), "is_fans");
                    c19818112ZcLIZ.LJIIIZ();
                }
                if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.getRealUserProfileAdType() > 0) {
                    String strLJIILLIIL = LJIILLIIL(awemeRawAdLIZIZ);
                    if (!TextUtils.isEmpty(strLJIILLIIL)) {
                        C19818112Zc c19818112ZcLIZ2 = C19818012Zb.LIZ(AwemeRawAdExtensions.LIZIZ(aweme), "native_landing_ad", "othershow");
                        c19818112ZcLIZ2.LIZJ(strLJIILLIIL, "bar_type");
                        c19818112ZcLIZ2.LIZJ(Integer.valueOf(aweme.getFollowStatus()), "is_fans");
                        c19818112ZcLIZ2.LIZLLL("top_bar", "refer");
                        c19818112ZcLIZ2.LJIIIZ();
                    }
                }
                C1033100csj.LIZLLL(aweme);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC2264051Dcm
            public final boolean LJII(final Activity activity, final String str, final int i) {
                if (TextUtils.isEmpty(str)) {
                    return false;
                }
                IAdLandPageService iAdLandPageService = IAdLandPageService.CC.get();
                C1556130qUK c1556130qUK = new C1556130qUK();
                c1556130qUK.LIZ(new Function1() { // from class: X.0qUB
                    public final /* synthetic */ int a = R.id.uvj;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i2 = this.a;
                        String str2 = str;
                        int i3 = i;
                        ComponentCallbacks2 componentCallbacks2 = activity;
                        C1556020qU9 c1556020qU9 = (C1556020qU9) obj;
                        c1556020qU9.LIZLLL = Integer.valueOf(i2);
                        Intrinsics.checkNotNullParameter(str2, "<set-?>");
                        c1556020qU9.LIZ = str2;
                        c1556020qU9.LJFF = i3;
                        c1556020qU9.LIZIZ = (LifecycleOwner) componentCallbacks2;
                        c1556020qU9.LJ = false;
                        return null;
                    }
                });
                InterfaceC1556470qUs interfaceC1556470qUsInitAdLightWebPageView = iAdLandPageService.initAdLightWebPageView(activity, (C1556020qU9) c1556130qUK.LIZ);
                final View viewFindViewById = activity.findViewById(R.id.wj);
                interfaceC1556470qUsInitAdLightWebPageView.setAdLightWebPageViewCallback(new InterfaceC1556170qUO() { // from class: X.0qiu
                    @Override // X.InterfaceC1556170qUO
                    public final void LIZ() {
                    }

                    @Override // X.InterfaceC1556170qUO
                    public final void onHide() {
                        View view = viewFindViewById;
                        if (view != null) {
                            view.setVisibility(8);
                        }
                    }

                    @Override // X.InterfaceC1556170qUO
                    public final void onShow() {
                        View view = viewFindViewById;
                        if (view != null) {
                            view.setVisibility(0);
                        }
                    }
                });
                interfaceC1556470qUsInitAdLightWebPageView.setOnSlideListener(new AObjectS297S0100000_4(viewFindViewById, 9));
                return IAdLandPageService.CC.get().showAdLightWebPageView(activity, null, Integer.valueOf(R.id.uvj));
            }

            @Override // X.InterfaceC2264051Dcm
            public final boolean LJIIL(FragmentActivity fragmentActivity, Aweme aweme, String str, String str2) {
                return C1565130qiq.LIZJ(fragmentActivity, aweme, str, null, str2, null);
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @Override // X.InterfaceC2264051Dcm
            public final void LJIILJJIL(ChatRoomEvent chatRoomEvent, AwemeRawAd awemeRawAd, String str, Activity activity) {
                String event;
                String str2;
                if (chatRoomEvent == null || chatRoomEvent.getEvent() == null || activity == null || awemeRawAd == null || str == null || (event = chatRoomEvent.getEvent()) == null) {
                    return;
                }
                switch (event.hashCode()) {
                    case -1566533296:
                        if (event.equals("event_stay_page")) {
                            C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("ad_wap_stat", awemeRawAd, "stay_page", null);
                            c19818112ZcLJ.LIZJ(Long.valueOf(System.currentTimeMillis() - C1565130qiq.LIZ), "duration");
                            c19818112ZcLJ.LIZJ(ProfileManager.VERSION, "is_web_url");
                            c19818112ZcLJ.LIZJ("homepage_landing_ad", "landing_type");
                            c19818112ZcLJ.LJIIIZ();
                            break;
                        }
                        break;
                    case 594553521:
                        if (event.equals("event_closed")) {
                            HashMap<String, String> extMap = chatRoomEvent.getExtMap();
                            if (extMap != null) {
                                str2 = extMap.get("mode");
                            } else {
                                str2 = null;
                            }
                            if (Intrinsics.areEqual("half", str2)) {
                                HashMap<String, String> extMap2 = chatRoomEvent.getExtMap();
                                if (extMap2 != null) {
                                    String str3 = extMap2.get("refer");
                                    C19818112Zc c19818112ZcLJ2 = AdLogService.LJI().LJ("homepage_landing_ad", awemeRawAd, "landing_page", null);
                                    if (str3 != null) {
                                        c19818112ZcLJ2.LIZLLL(str3, "refer");
                                    }
                                    c19818112ZcLJ2.LJIIIZ();
                                }
                                C19818112Zc c19818112ZcLJ3 = AdLogService.LJI().LJ("homepage_ad", awemeRawAd, "message_guide_pupup_show_ad", null);
                                c19818112ZcLJ3.LIZLLL("show", "refer");
                                c19818112ZcLJ3.LJIIIZ();
                                break;
                            }
                        }
                        break;
                    case 1339678562:
                        if (event.equals("event_message")) {
                            AdLogService.LJI().LJ("homepage_landing_ad", awemeRawAd, "message_action", null).LJIIIZ();
                            break;
                        }
                        break;
                    case 1500267856:
                        if (event.equals("event_click_report")) {
                            C1033090csi.LIZ.LIZ().LJIILLIIL(activity, str, "");
                            AdLogService.LJI().LJ("homepage_landing_ad", awemeRawAd, "report", null).LJIIIZ();
                            break;
                        }
                        break;
                }
            }

            @Override // X.InterfaceC2264051Dcm
            public final boolean LIZIZ(Context context, Aweme aweme, String str, String str2, String str3) {
                return C1565130qiq.LIZJ(context, aweme, str, str2, "", str3);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final void LIZLLL() {
        BindGuideServiceImpl.LIZ().LJJIL();
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final InterfaceC2261831DYc LJI() {
        return new InterfaceC2261831DYc() { // from class: X.0dy0
            @Override // X.InterfaceC2261831DYc
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC2261831DYc
            public final void LIZIZ(Aweme data) {
                Intrinsics.checkNotNullParameter(data, "data");
                int i = 1;
                String strLIZIZ = C1067770dme.LIZIZ(1);
                EventMapBuilder eventMapBuilderLIZ = C1067770dme.LIZ(UGCMonitor.TYPE_VIDEO, "collection_video");
                eventMapBuilderLIZ.appendParam("author_id", C16EO.LIZJ(data));
                eventMapBuilderLIZ.appendParam("group_id", C16EO.LIZIZ(data));
                eventMapBuilderLIZ.appendParam("music_id", C16EO.LJIJJLI(data));
                eventMapBuilderLIZ.appendParam("poi_id", C16EO.LJJIFFI(data));
                if (data.getAwemeType() != 68) {
                    i = 0;
                }
                eventMapBuilderLIZ.appendParam("is_pic", i);
                TrackerAttributionWrapper.mobClickHelperOnEventV3(strLIZIZ, eventMapBuilderLIZ.builder(), "com.ss.android.ugc.aweme.favorites.utils.FavoritesMobUtils", "com.ss.android.ugc.aweme.favorites.utils.FavoritesMobUtils", "onVideoItemAction", "(ILcom/ss/android/ugc/aweme/feed/model/Aweme;)V", ProfileManager.VERSION);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final Function1 LIZ() {
        return new ProfileDependentComponentImpl$notificationManagerHandleSystemCamera$1(NotificationManager.LIZ());
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final boolean LJIIJ() {
        return LegacyBindServiceImpl.LJIIJ().LIZJ(true);
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final boolean LJIILL() {
        return !LegacyBindServiceImpl.LJIIJ().LJFF();
    }

    public static IProfileDependentComponentService LJIJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IProfileDependentComponentService.class, false);
        if (serviceFromMap != null) {
            return (IProfileDependentComponentService) serviceFromMap;
        }
        return new ProfileDependentComponentImpl();
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final boolean LJ(FragmentActivity fragmentActivity) {
        return fragmentActivity instanceof DetailActivity;
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final void LIZJ(boolean z) {
        EventBusWrapper.post(new C10QY(z));
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final String LJIIIZ(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        return C0H83.LIZ(string);
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final ReplacementSpan LJIILIIL(RankingInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        return new C2268608nx(info);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0wDc] */
    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final Postprocessor LJIIZILJ(float f) {
        return new C1776390wDa(5, f, new InterfaceC1776400wDb() { // from class: X.0wDc
            @Override // X.InterfaceC1776400wDb
            public final void LIZ() {
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final boolean LJIIJJI(String str) {
        if (str == null) {
            return false;
        }
        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "/aweme/v1/aweme/post/?", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "/aweme/v1/aweme/favorite/?", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "/aweme/v1/aweme/listcollection/?", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final void LJIILLIIL(AwemeRawAd awemeRawAd) {
        C19818112Zc c19818112ZcLIZIZ = C19818012Zb.LIZIZ("homepage_ad", "homepage_show", awemeRawAd, null, Boolean.FALSE, null);
        if (C877410YNk.LJIIL(awemeRawAd)) {
            c19818112ZcLIZIZ.LIZLLL("account_card", "refer");
        }
        c19818112ZcLIZIZ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final RecyclerView LJIIIIZZ(RecyclerView recyclerView, InterfaceC1017920cUF onHasMoreListener) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(onHasMoreListener, "onHasMoreListener");
        recyclerView.addOnScrollListener(new C1363380lTR(C840820Wrt.LIZJ()));
        recyclerView.addOnScrollListener(new C1019740cXB(recyclerView, onHasMoreListener, 4));
        return recyclerView;
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final void LJIIL(Context context, User user) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(user, "user");
        LiveOuterService.LLLLLLIL().LJJLIL();
        C937470aOU c937470aOU = C620150ODy.LIZ;
        C923160a1P c923160a1P = new C923160a1P(context, user);
        AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
        abstractC922680a0d.LJ = "others_homepage";
        abstractC922680a0d.LJFF = "live_cover";
        c937470aOU.LIZJ(c923160a1P);
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final Object LJII(String url, Class cls, C1292900jdl headers, boolean z, String str) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(cls, "cls");
        Intrinsics.checkNotNullParameter(headers, "headers");
        return Api.LIZLLL(url, cls, "user", headers, str);
    }
}
