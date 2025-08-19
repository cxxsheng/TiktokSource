package com.ss.android.ugc.aweme.detail.ui;

import X.AbstractC21647719h2;
import X.C0L19;
import X.C0LN9;
import X.C0LNA;
import X.C0LNK;
import X.C0LNW;
import X.C0M3Z;
import X.C0M4G;
import X.C10W6;
import X.C112J;
import X.C1215880hdX;
import X.C1232510i4M;
import X.C1232610i4W;
import X.C1318760kJT;
import X.C1351240l9r;
import X.C1554520qRj;
import X.C1555220qSr;
import X.C1558850qYi;
import X.C1671190tTu;
import X.C1672040tVH;
import X.C1690690tzM;
import X.C16DR;
import X.C19512111Fk;
import X.C19VV;
import X.C1BQP;
import X.C1IUN;
import X.C2002107m4;
import X.C20123413hl;
import X.C21615119bm;
import X.C21616919c4;
import X.C21626919dg;
import X.C2209211BRs;
import X.C2209381BSj;
import X.C2223808gj;
import X.C2223908gk;
import X.C2224008gl;
import X.C2224108gm;
import X.C2224208gn;
import X.C546350LOc;
import X.C551000LcV;
import X.C551480LdH;
import X.C553210Lg4;
import X.C554210Lhg;
import X.C858730Xfg;
import X.C858740Xfh;
import X.C858760Xfj;
import X.InterfaceC1296730jjw;
import X.InterfaceC21617519cA;
import X.InterfaceC21617819cD;
import X.InterfaceC2209461BSr;
import X.InterfaceC828170WUa;
import X.InterfaceC858750Xfi;
import X.InterfaceC858770Xfk;
import Y.AObjectS346S0200000_44;
import Y.AObjectS507S0100000_28;
import Y.AObserverS259S0100000_29;
import Y.AObserverS272S0100000_44;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.AuthorBox;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.analysis.Analysis;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.apt.sharedpref.HomeSpManager;
import com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.base.ui.ScrollableViewPager;
import com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService;
import com.ss.android.ugc.aweme.commercialize.utils.SmartPhoneSDKHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.detail.popview.EnterSelfDetailPageTrigger;
import com.ss.android.ugc.aweme.detail.ui.DetailFragment;
import com.ss.android.ugc.aweme.detail.widget.DetailScrollableViewPager;
import com.ss.android.ugc.aweme.experiment.VideoDetailNitaPreloadV4;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.adapter.NitaOptInflate;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.main.MainTabPreferences;
import com.ss.android.ugc.aweme.metrics.StayTimeEvent;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.permission.PermissionStateReporter;
import com.ss.android.ugc.aweme.utils.permission.PermissionUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes40.dex */
public class DetailFragment extends AmeBaseFragment implements InterfaceC21617819cD, InterfaceC2209461BSr {
    public static final Map<String, String> G;
    public C0L19 A;
    public InterfaceC21617519cA B;
    public String C;
    public List<C858740Xfh> D;
    public boolean E;
    public C0LNK F;
    public ScrollableViewPager c;
    public InterfaceC1296730jjw d;
    public AbstractC21647719h2 e;
    public C21626919dg f;
    public C858760Xfj g;
    public C1318760kJT j;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public final TransmitHandler f9329m;
    public Aweme n;
    public Aweme o;
    public String p;
    public AnalysisStayTimeFragmentComponent q;
    public boolean r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public String f9330t;
    public C1232510i4M u;
    public C1232610i4W v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;
    public FeedParam h = new FeedParam();
    public final C21615119bm k = new C21615119bm();

    @Override // X.InterfaceC21617819cD
    public final /* synthetic */ String getPlayListId() {
        return "";
    }

    @Override // X.InterfaceC21617819cD
    public final /* synthetic */ String getPlayListIdKey() {
        return "";
    }

    @Override // X.InterfaceC21617819cD
    public final /* synthetic */ String getPlayListType() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/detail/ui/DetailFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "DetailFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    public boolean wV() {
        return this instanceof C553210Lg4;
    }

    @Override // X.InterfaceC2209461BSr
    public final String zg() {
        return null;
    }

    @Override // X.InterfaceC21617819cD
    public final String getLastUserId() {
        return this.l;
    }

    public final String getFrom() {
        return this.h.getFrom();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        C1318760kJT c1318760kJT = this.j;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(null, "on_detail_fragmnet_pager_resume");
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        C1318760kJT c1318760kJT = this.j;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(null, "on_detail_fragmnet_pager_pause");
        }
    }

    static {
        HashMap<String, String> map = new HashMap<String, String>() { // from class: com.ss.android.ugc.aweme.detail.ui.DetailFragment.7
            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public boolean containsKey(Object obj) {
                if (obj == null) {
                    return false;
                }
                return super.containsKey(obj);
            }
        };
        G = map;
        map.put("poi_page", "poi_page");
        map.put("poi_map", "poi_page");
    }

    public final C1351240l9r CV() {
        if (this.g == null) {
            return null;
        }
        CommonPageFragment commonPageFragmentDl1 = this.e.dl1("page_feed");
        if (!(commonPageFragmentDl1 instanceof C1351240l9r)) {
            return null;
        }
        return (C1351240l9r) commonPageFragmentDl1;
    }

    public final boolean FV() {
        C1351240l9r c1351240l9rCV = CV();
        if (c1351240l9rCV == null) {
            return false;
        }
        return c1351240l9rCV.u.feedMobContext().LJFF();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.analysis.AnalysisProvider
    public final Analysis getAnalysis() {
        if (AV()) {
            Analysis analysis = new Analysis();
            analysis.setLabelName("others_homepage");
            return analysis;
        }
        return super.getAnalysis();
    }

    public DetailFragment() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DetailFragment_<init>_mHandler");
        this.f9329m = transmitHandler;
        this.p = "";
        this.r = false;
        this.s = "";
        this.f9330t = "";
        this.w = true;
        this.x = true;
        this.y = true;
        this.z = true;
        this.C = "";
        this.E = false;
    }

    public static Boolean GV() {
        if (Build.VERSION.SDK_INT >= 33) {
            return Boolean.valueOf(C21616919c4.LIZ("android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"));
        }
        return Boolean.valueOf(C21616919c4.LIZ("android.permission.ACCESS_FINE_LOCATION"));
    }

    public final boolean AV() {
        if ((!TextUtils.isEmpty(this.h.getFeedsAwemeId()) && (TextUtils.equals(this.h.getPreviousPage(), "homepage_follow") || TextUtils.equals(this.h.getPreviousPage(), "homepage_hot"))) || G.containsKey(this.h.getEventType())) {
            return true;
        }
        return false;
    }

    public final C0LNK EV() {
        if (this.F == null) {
            C0LNK c0lnk = (C0LNK) C551480LdH.LIZIZ(this, "DetailActivityExtHelper");
            this.F = c0lnk;
            if (c0lnk == null && getActivity() != null) {
                this.F = (C0LNK) C551480LdH.LIZJ(getActivity(), "DetailActivityExtHelper");
            }
        }
        return this.F;
    }

    public C858730Xfg BV() {
        C858730Xfg c858730Xfg = new C858730Xfg();
        Bundle bundle = new Bundle();
        bundle.putString("related_gid", this.h.getRelatedId());
        bundle.putInt("from_recommend_card", this.h.getFromRecommendCard());
        bundle.putBoolean("from_rec_large_card", TextUtils.equals(getFrom(), "from_rec_large_card"));
        bundle.putString("account_type", this.h.getAccountType());
        vV(c858730Xfg);
        C2209381BSj c2209381BSj = C2209211BRs.LIZ(getActivity()).g;
        c2209381BSj.getClass();
        c2209381BSj.LIZIZ(0, "page_root", "page_feed", true, true);
        if (!zV()) {
            c2209381BSj.LIZIZ(1, "page_root", "page_profile", true, false);
            c858730Xfg.LIZ(bundle, "page_profile", C19512111Fk.LIZIZ.getProfilePageClass());
        }
        return c858730Xfg;
    }

    public final boolean HV() {
        Aweme aweme;
        if ((!"from_profile_self".equals(getFrom()) && !"from_profile_other".equals(getFrom()) && !TextUtils.equals("from_user_state_tab", getFrom()) && !TextUtils.equals("personal_detail_playlet_tab", this.h.getPlayletEntrance())) || (aweme = this.n) == null || aweme.getAuthor() == null || !TextUtils.equals(this.n.getAuthor().getUid(), this.h.getUid())) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (!TextUtils.isEmpty(this.h.getReactSessionId()) && this.n != null) {
            EventBusWrapper.post(new C1215880hdX(this.h.getReactSessionId(), 2, ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition(), this.n.getAid()));
        }
        if (this.h.isFromPoiOgcCard() && this.n != null) {
            EventBusWrapper.post(new Object() { // from class: X.19cC
            });
        }
        if (FV()) {
            CV().u.V.LIZ.getBaseVariables().LJIIL = null;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.n);
        Aweme aweme = this.n;
        if (aweme != null && aweme.isAd() && awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.getSearchAdData() != null) {
            awemeRawAdLIZIZ.getSearchAdData().setEnterFromType(null);
        }
    }

    public final void xV() {
        String[] strArr;
        if (getActivity() != null && !GV().booleanValue()) {
            if (Build.VERSION.SDK_INT >= 33) {
                strArr = new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"};
            } else {
                strArr = new String[]{"android.permission.ACCESS_FINE_LOCATION"};
            }
            EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(getActivity(), TokenCert.with("bpea-bpea-privacy_feed_request_access_location"));
            ezPermissionRequestBuilderWith.permissions(strArr);
            ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.19c1
                @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                public final void onResult(boolean z, List list, List list2) {
                    DetailFragment detailFragment = this.a;
                    detailFragment.getClass();
                    if (DetailFragment.GV().booleanValue()) {
                        detailFragment.IV(true);
                        PermissionStateReporter.LIZ().LIZIZ();
                    } else {
                        detailFragment.IV(false);
                    }
                    C0L19 c0l19 = detailFragment.A;
                    if (c0l19 != null) {
                        c0l19.LIZJ();
                    }
                }
            });
            C0L19 c0l19CreateRequestPermissionPopup = ComplianceServiceProvider.businessService().createRequestPermissionPopup(getActivity());
            this.A = c0l19CreateRequestPermissionPopup;
            if (c0l19CreateRequestPermissionPopup != null) {
                c0l19CreateRequestPermissionPopup.LJIIJ();
            }
        }
    }

    public final boolean zV() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean zEquals;
        if ("im_share".equals(this.C) && !C10W6.LJIIIZ()) {
            return false;
        }
        if (getArguments() != null) {
            z = getArguments().getBoolean("detail_no_profile", false);
        } else {
            z = false;
        }
        Boolean boolShowProfile = EV().showProfile();
        if (boolShowProfile != null) {
            z = !boolShowProfile.booleanValue();
        }
        if (!C10W6.LJIIIZ()) {
            int videoType = this.h.getVideoType();
            if (videoType == 0) {
                z2 = true;
            } else {
                z2 = false;
                if (videoType == 10) {
                    z3 = true;
                }
                zEquals = "from_profile_self".equals(getFrom());
                boolean zEquals2 = "from_profile_other".equals(getFrom());
                if (((zEquals && !zEquals2) || (!z2 && !z3)) && !this.h.hasExclusivePoiWidget() && !this.h.isPoiCollectionVideoDetail() && !z) {
                    return false;
                }
            }
            z3 = false;
            zEquals = "from_profile_self".equals(getFrom());
            boolean zEquals22 = "from_profile_other".equals(getFrom());
            if (zEquals) {
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean uV() {
        /*
            r3 = this;
            java.lang.String r1 = "from_nearby"
            java.lang.String r0 = r3.getFrom()
            boolean r0 = r1.equals(r0)
            r2 = 1
            if (r0 != 0) goto L8b
            java.lang.String r1 = "from_search_mix"
            java.lang.String r0 = r3.getFrom()
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L8b
            java.lang.String r1 = "from_search_live"
            java.lang.String r0 = r3.getFrom()
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L8b
            java.lang.String r1 = "from_search_mix_live"
            java.lang.String r0 = r3.getFrom()
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L8b
            java.lang.String r1 = "from_search_mix_user_bubble"
            java.lang.String r0 = r3.getFrom()
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L8b
            java.lang.String r1 = "from_search_commodity"
            java.lang.String r0 = r3.getFrom()
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L8b
            java.lang.String r1 = "from_search"
            java.lang.String r0 = r3.getFrom()
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L8b
            java.lang.String r1 = "trending_page"
            java.lang.String r0 = r3.getFrom()
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L8b
            java.lang.String r1 = "homepage_video_hotsoon"
            java.lang.String r0 = r3.getFrom()
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L73
            boolean r0 = X.C013A.LIZ
            boolean r0 = X.C013A.LIZ
            if (r0 == 0) goto L8b
        L73:
            java.lang.String r1 = "poi_page"
            java.lang.String r0 = r3.getFrom()
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L8b
            java.lang.String r1 = "from_visual_search_result"
            java.lang.String r0 = r3.getFrom()
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L93
        L8b:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.n
            boolean r0 = r0.isLive()
            if (r0 != 0) goto Lbf
        L93:
            java.lang.String r1 = "personal_homepage_tab"
            java.lang.String r0 = r3.getFrom()
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto Lbf
            java.lang.String r1 = "from_ec_search_commodity"
            java.lang.String r0 = r3.getFrom()
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto Lbf
            java.lang.String r1 = "homepage_follow"
            java.lang.String r0 = r3.getFrom()
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Lc0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.n
            boolean r0 = r0.isLive()
            if (r0 == 0) goto Lc0
        Lbf:
            return r2
        Lc0:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.n
            if (r0 == 0) goto Lcb
            boolean r0 = r0.isAwemeFromXiGua()
            if (r0 == 0) goto Lcb
            return r2
        Lcb:
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r3.n
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r3.h
            java.lang.String r0 = r0.getEventType()
            boolean r0 = com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderManager.LJIIIZ(r1, r0)
            if (r0 == 0) goto Lda
            return r2
        Lda:
            java.lang.String r1 = "im_share"
            java.lang.String r0 = r3.C
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Le6
            r0 = 0
            return r0
        Le6:
            boolean r0 = r3.HV()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.detail.ui.DetailFragment.uV():boolean");
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        AnalysisStayTimeFragmentComponent analysisStayTimeFragmentComponent = this.q;
        if (analysisStayTimeFragmentComponent != null) {
            analysisStayTimeFragmentComponent.LIZIZ(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C2209381BSj c2209381BSj = C2209211BRs.LIZ(getActivity()).g;
        c2209381BSj.LIZ("page_root");
        c2209381BSj.LJ("page_root", this);
        c2209381BSj.LIZLLL(this, "page_root");
    }

    public final void IV(boolean z) {
        int i;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_open", z ? 1 : 0);
        try {
            LocationManager locationManager = (LocationManager) getContext().getSystemService("location");
            if (locationManager != null) {
                if (locationManager.isProviderEnabled("gps")) {
                    i = 1;
                } else {
                    i = 0;
                }
                eventMapBuilderNewBuilder.appendParam("device_gps_open", i);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.ui.det9", "mloc1resta1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("location_status", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.detail.ui.DetailFragment", "com.ss.android.ugc.aweme.detail.ui.DetailFragment", "mobLocationRequestState", "(Z)V", "0");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onAttach(Activity activity) {
        String string;
        String canonicalName;
        super.onAttach(activity);
        try {
            EV().qw(this);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.de.ui.det9", "oatt", "java/lang/Throwable", ProfileManager.VERSION);
            Intrinsics.checkNotNullParameter(activity, "activity");
            String stringExtra = activity.getIntent().getStringExtra("ezparam-page-kay");
            String str = "null";
            if (stringExtra == null) {
                stringExtra = "null";
            }
            Bundle arguments = getArguments();
            Class cls = null;
            if (arguments == null || (string = arguments.getString("ezparam-page-kay", null)) == null) {
                string = "null";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("activityPageKey: ");
            sb.append(stringExtra);
            sb.append("  fragmentPageKey: ");
            sb.append(string);
            ALog.d("DetailCrashHandler", StringBuilderCache.release(sb));
            Serializable serializableExtra = activity.getIntent().getSerializableExtra(DetailFeedDataExtension.class.getCanonicalName());
            if (serializableExtra instanceof Class) {
                cls = (Class) serializableExtra;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("data extension class : ");
            if (cls != null && (canonicalName = cls.getCanonicalName()) != null) {
                str = canonicalName;
            }
            sb2.append(str);
            ALog.d("DetailCrashHandler", StringBuilderCache.release(sb2));
            throw th;
        }
    }

    @Subscribe
    public void onScrollToProfileEvent(C1672040tVH c1672040tVH) {
        if (c1672040tVH != null && this.d != null && getActivity() != null && c1672040tVH.LIZ == getActivity().hashCode() && this.d != null) {
            Aweme aweme = this.n;
            if (aweme != null && aweme.isAd()) {
                IAdRouterTaskFactoryService iAdRouterTaskFactoryService = C1555220qSr.LIZ;
                C1554520qRj c1554520qRjLJIIIIZZ = iAdRouterTaskFactoryService.LJIIIIZZ(this.n, "draw_ad");
                c1554520qRjLJIIIIZZ.LIZ.LJII = this.k;
                C0LNA c0lna = C0LN9.LIZ;
                String eventType = this.h.getEventType();
                c0lna.getClass();
                if (C0LNA.LIZ(eventType)) {
                    c1554520qRjLJIIIIZZ.LIZIZ.LJIILJJIL = true;
                } else {
                    C1558850qYi c1558850qYi = c1554520qRjLJIIIIZZ.LIZ;
                    c1558850qYi.LJIILJJIL = 1;
                    c1558850qYi.LJIIZILJ = new AObjectS346S0200000_44(this, c1672040tVH, 0);
                }
                c1554520qRjLJIIIIZZ.LIZ.LJIIIZ = c1672040tVH.LIZJ;
                iAdRouterTaskFactoryService.LJ(c1554520qRjLJIIIIZZ, getActivity()).execute();
                return;
            }
            if ((!HV() || "im_share".equals(this.C)) && !c1672040tVH.LIZLLL && !TextUtils.equals(getFrom(), "personal_homepage_tab")) {
                if (!uV()) {
                    this.d.f(this.n, c1672040tVH.LIZJ);
                    return;
                }
                return;
            }
            this.j.bl1(null, "onBack");
        }
    }

    @Subscribe(sticky = true)
    public void requestPermission(C1671190tTu c1671190tTu) {
        if (getActivity() == null || !isResumed() || ComplianceServiceProvider.businessService().isGuestMode() || SettingsManager.getInstance().getBooleanValue("allow_request_permission_in_detailfragment", false)) {
            return;
        }
        this.B = c1671190tTu.LIZ;
        MainTabPreferences mainTabPreferences = (MainTabPreferences) HomeSpManager.getSP(getActivity(), MainTabPreferences.class);
        if (PermissionUtils.LIZIZ(getActivity()) != 0 || (!GV().booleanValue() && !mainTabPreferences.hasReadPhoneStateRequested())) {
            mainTabPreferences.setReadPhoneStateRequested(true);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", getFrom());
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            TrackerAttributionWrapper.mobClickHelperOnEventV3("read_phone_state_show", mapBuilder, "com.ss.android.ugc.aweme.detail.ui.DetailFragment", "com.ss.android.ugc.aweme.detail.ui.DetailFragment", "requestPermission", "(Lcom/ss/android/ugc/aweme/main/dialogmanager/PermissionEvent;)V", "0");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("idfa_show", mapBuilder, "com.ss.android.ugc.aweme.detail.ui.DetailFragment", "com.ss.android.ugc.aweme.detail.ui.DetailFragment", "requestPermission", "(Lcom/ss/android/ugc/aweme/main/dialogmanager/PermissionEvent;)V", "0");
            if (PermissionUtils.LIZIZ(getActivity()) != 0) {
                EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(getActivity(), TokenCert.with("bpea-privacy_feed_request_readphone"));
                ezPermissionRequestBuilderWith.permissions("android.permission.READ_PHONE_STATE");
                ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.19bx
                    @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                    public final void onResult(boolean z, List<String> list, List<String> list2) {
                        String str;
                        if (z) {
                            str = AuthorBox.TYPE;
                        } else {
                            str = "reject";
                        }
                        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder2.appendParam("enter_from", this.a.getFrom());
                        eventMapBuilderNewBuilder2.appendParam("target", str);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("idfa_notify_click", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.detail.ui.DetailFragment", "com.ss.android.ugc.aweme.detail.ui.DetailFragment$5", "onResult", "(ZLjava/util/List;Ljava/util/List;)V", "0");
                        DetailFragment detailFragment = this.a;
                        detailFragment.getClass();
                        String str2 = SmartPhoneSDKHelper.LIZ;
                        AnonymousClass1199.LIZ.getClass();
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("read_phone_state_auth", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.detail.ui.DetailFragment", "com.ss.android.ugc.aweme.detail.ui.DetailFragment", "onGetReadPhoneStatePermission", "(I[Ljava/lang/String;[I)V", "0");
                        InterfaceC21617519cA interfaceC21617519cA = detailFragment.B;
                        if (interfaceC21617519cA != null) {
                            interfaceC21617519cA.LJ();
                        }
                        detailFragment.xV();
                    }
                });
                C0L19 c0l19CreateRequestPermissionPopup = ComplianceServiceProvider.businessService().createRequestPermissionPopup(getActivity());
                this.A = c0l19CreateRequestPermissionPopup;
                if (c0l19CreateRequestPermissionPopup != null) {
                    c0l19CreateRequestPermissionPopup.LJIILJJIL();
                    return;
                }
                return;
            }
            xV();
        }
    }

    public void vV(C858730Xfg c858730Xfg) {
        if (this.h.isShowVideoRank()) {
            c858730Xfg.LIZIZ(C2224108gm.class, "page_feed", 0, 1.0f, getArguments());
            return;
        }
        if (!this.h.getPoiFTask().isEmpty()) {
            c858730Xfg.LIZIZ(PoiFTaskDetailPageFragment.class, "page_feed", 0, 1.0f, getArguments());
            return;
        }
        if (this.h.isFromPoiTradeDou()) {
            c858730Xfg.LIZIZ(C16DR.class, "page_feed", 0, 1.0f, getArguments());
            return;
        }
        if (this.h.isShowPoiLynxCard()) {
            c858730Xfg.LIZIZ(C2224008gl.class, "page_feed", 0, 1.0f, getArguments());
            return;
        }
        if (this.h.isShowFlippedRestaurant()) {
            c858730Xfg.LIZIZ(C2223808gj.class, "page_feed", 0, 1.0f, getArguments());
            return;
        }
        if (this.h.isShowRoomBook()) {
            c858730Xfg.LIZIZ(C2223908gk.class, "page_feed", 0, 1.0f, getArguments());
            return;
        }
        if (this.h.isFromNearbyRedEnvelope()) {
            c858730Xfg.LIZIZ(C2224208gn.class, "page_feed", 0, 1.0f, getArguments());
            return;
        }
        if (this.h.isFromStore().booleanValue()) {
            c858730Xfg.LIZIZ(C551000LcV.class, "page_feed", 0, 1.0f, getArguments());
            return;
        }
        if (this.h.isSearchInnerReRank()) {
            Class<? extends CommonPageFragment> clsLLJJLIIIJLLLLLLLZ = C1IUN.LIZJ.LLJJLIIIJLLLLLLLZ();
            if (clsLLJJLIIIJLLLLLLLZ == null) {
                clsLLJJLIIIJLLLLLLLZ = C1351240l9r.class;
            }
            c858730Xfg.LIZIZ(clsLLJJLIIIJLLLLLLLZ, "page_feed", 0, 1.0f, getArguments());
            return;
        }
        c858730Xfg.LIZIZ(C1351240l9r.class, "page_feed", 0, 1.0f, getArguments());
    }

    @Override // X.InterfaceC2209461BSr
    public final boolean V6(int i, Bundle bundle) {
        throw new RuntimeException("not impl");
    }

    public boolean Da(Bundle bundle, String str) throws Resources.NotFoundException {
        int i = 0;
        if (this.c == null) {
            return false;
        }
        boolean z = bundle.getBoolean("checkShowing", false);
        boolean z2 = bundle.getBoolean("smoothScroll", false);
        if (z) {
            if (this.e.isCurrentPager(str)) {
                return false;
            }
            if (this.D != null) {
                for (int i2 = 0; i2 < this.D.size(); i2++) {
                    if (this.D.get(i2).LIZIZ.equals(str)) {
                        break;
                    }
                }
                this.e.setShowPage(str);
            } else {
                this.e.setShowPage(str);
            }
        }
        if (this.D != null) {
            int i3 = 0;
            while (true) {
                if (i3 >= this.D.size()) {
                    break;
                }
                if (this.D.get(i3).LIZIZ.equals(str)) {
                    i = i3;
                    break;
                }
                i3++;
            }
        }
        if (z2) {
            this.c.LJJJ(i, z2);
            return true;
        }
        this.c.setCurrentItem(i);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws NoSuchMethodException, Resources.NotFoundException, SecurityException {
        FragmentActivity activity;
        super.onViewCreated(view, bundle);
        this.j = C1318760kJT.Yk1(ViewModelProviders.of(getActivity()), this);
        this.c = (ScrollableViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.viewpager);
        Bundle arguments = getArguments();
        FeedParam feedParam = (FeedParam) C551480LdH.LIZIZ(this, DetailFeedParam.NAME);
        this.h = feedParam;
        if (feedParam == null) {
            this.h = (FeedParam) arguments.getSerializable("feed_param");
            EV().U11(this.h);
        }
        arguments.getBoolean("extra_challenge_is_hashtag", false);
        this.C = arguments.getString("im_tag", "");
        if (TextUtils.equals("", this.s) && this.h.getAid() != null) {
            this.s = this.h.getAid();
        }
        getFrom();
        if ("ai_to_text".equals(this.h.getEnterFrom())) {
            this.E = true;
        }
        this.e = AbstractC21647719h2.Ql1(getActivity());
        this.f = C0M4G.LIZ(getActivity());
        C858730Xfg c858730XfgBV = BV();
        c858730XfgBV.LIZIZ = new InterfaceC858750Xfi() { // from class: X.19c2
            @Override // X.InterfaceC858750Xfi
            public final void LIZ() {
            }

            @Override // X.InterfaceC858750Xfi
            public final void LIZJ(HashMap<Integer, CommonPageFragment> map) {
            }

            @Override // X.InterfaceC858750Xfi
            public final void LIZIZ(List<C858740Xfh> list) {
                this.LIZ.D = list;
            }
        };
        C858760Xfj c858760XfjLIZJ = c858730XfgBV.LIZJ(getFragmentManager());
        this.g = c858760XfjLIZJ;
        this.c.setAdapter(c858760XfjLIZJ);
        this.c.LIZJ(new ViewPager.OnPageChangeListener() { // from class: X.0hvB
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                this.a.e.Nl1(i);
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                C2209371BSi c2209371BSi = C2209211BRs.LIZ(this.a.getActivity()).f;
                c2209371BSi.getClass();
                C2209371BSi.LJ(c2209371BSi, "page_root", i);
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                this.a.e.Ml1(f, i, i2);
            }
        });
        if ((this.c instanceof DetailScrollableViewPager) && !zV()) {
            ((DetailScrollableViewPager) this.c).setScrollableInterceptor(new InterfaceC828170WUa() { // from class: X.0LP9
                @Override // X.InterfaceC828170WUa
                public final boolean LIZ(Context context) {
                    C0LMC c0lmc;
                    if (this.LIZ.CV() != null && (c0lmc = this.LIZ.CV().u) != null) {
                        return FeedPinchService.INSTANCE.supportHighPriorityToProfile(context, c0lmc.getEventType(), c0lmc.LLILIL(), c0lmc.getCurrentAweme());
                    }
                    return false;
                }

                @Override // X.InterfaceC828170WUa
                public final boolean isInLeftSlideArea(Context context, float f, float f2) {
                    return FeedPinchService.INSTANCE.isInLeftSlideArea(context, f, f2);
                }
            });
        }
        this.e.xl1(getActivity(), new AObserverS272S0100000_44(this, 8));
        this.e.ul1(this, new AObserverS272S0100000_44(this, 9));
        this.e.zl1(getActivity(), new AObserverS272S0100000_44(this, 10));
        this.e.yl1(getActivity(), new AObserverS272S0100000_44(this, 11));
        this.d = BusinessComponentServiceUtils.newScrollSwitchHelper(getActivity(), this.c, this.g);
        this.u = new C1232510i4M(getActivity());
        this.v = new C1232610i4W(getActivity(), this.u);
        this.g.notifyDataSetChanged();
        C0M4G.LIZ(getActivity()).Zk1(this.h.getEventType());
        this.e.Hl1(C1BQP.LIZ(), "page_feed", false);
        if (this.h.isChain() || (this.h.isVideoDiary() && "from_non_scrollable_video_diary".equals(this.h.getFrom()))) {
            this.g.i = new InterfaceC858770Xfk() { // from class: X.19c7
            };
        }
        C2002107m4.Yk1(getActivity(), this, new C19VV(this));
        this.e.Pl1(this.u);
        this.f.g.observe(getActivity(), new AObserverS259S0100000_29(this, 70));
        FeedParam feedParam2 = this.h;
        if (feedParam2 != null && TextUtils.equals(feedParam2.getFrom(), "from_profile_self") && this.h.getVideoType() == 0 && (activity = getActivity()) != null) {
            EnterSelfDetailPageTrigger enterSelfDetailPageTrigger = EnterSelfDetailPageTrigger.LIZ;
            enterSelfDetailPageTrigger.getClass();
            PopViewManager.LJIIIIZZ(this, new String[]{C0LNW.LIZ(enterSelfDetailPageTrigger)}, new AObjectS507S0100000_28(this, 4));
            PopViewManager.LJIIJJI(C112J.LIZIZ(activity, this), enterSelfDetailPageTrigger);
        }
        if (AV()) {
            AnalysisStayTimeFragmentComponent analysisStayTimeFragmentComponent = new AnalysisStayTimeFragmentComponent(this);
            this.q = analysisStayTimeFragmentComponent;
            analysisStayTimeFragmentComponent.d = new C0M3Z() { // from class: X.16If
                @Override // X.C0M3Z
                public final StayTimeEvent LLLLLLLLLL(StayTimeEvent stayTimeEvent) {
                    DetailFragment detailFragment = this.a;
                    stayTimeEvent.LJJJLZIJ = detailFragment.h.getPreviousPage();
                    stayTimeEvent.LJJL = detailFragment.h.getUid();
                    stayTimeEvent.LJJJLL = detailFragment.h.getFeedsAwemeId();
                    if (detailFragment.CV() != null && detailFragment.CV().u != null && detailFragment.CV().u.getTrackNode() != null) {
                        stayTimeEvent.LJIJJ(detailFragment.CV().u.getTrackNode(), new String[0]);
                    }
                    String str = (String) ((HashMap) DetailFragment.G).get(detailFragment.h.getEventType());
                    if (!TextUtils.isEmpty(str)) {
                        stayTimeEvent.LIZJ = str;
                    }
                    if ("poi_page".equalsIgnoreCase(detailFragment.h.getEventType()) || "poi_map".equalsIgnoreCase(detailFragment.h.getEventType())) {
                        Aweme aweme = detailFragment.n;
                        if (aweme != null) {
                            stayTimeEvent.LJJJJIZL(aweme);
                            stayTimeEvent.LJ.LJ(detailFragment.n.getPoiStruct());
                        }
                        stayTimeEvent.LJJIIJZLJL = detailFragment.h.getRelatedId();
                    }
                    return stayTimeEvent;
                }
            };
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String eventType;
        if (VideoDetailNitaPreloadV4.LIZ()) {
            C546350LOc c546350LOcLIZIZ = NitaOptInflate.LIZIZ(R.layout.__res_0x7f0d0b26, getActivity());
            FeedParam feedParam = this.h;
            if (feedParam != null) {
                eventType = feedParam.getEventType();
            } else {
                eventType = "";
            }
            C20123413hl.LIZIZ(Boolean.valueOf(c546350LOcLIZIZ.LIZIZ), eventType, "fragment_xml_cache");
            return c546350LOcLIZIZ.LIZ;
        }
        if (C554210Lhg.LIZ && (getActivity() instanceof DetailActivity)) {
            return Nita.INSTANCE.getNitaView("DetailActOtherNitaView").getView(R.layout.__res_0x7f0d0b26, getActivity(), true);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d0b26, viewGroup, false);
    }
}
