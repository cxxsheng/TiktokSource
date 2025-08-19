package com.ss.android.ugc.aweme.school.service;

import X.C016U;
import X.C02FF;
import X.C02FG;
import X.C1074390dxK;
import X.C1080600e7L;
import X.C1080650e7Q;
import X.C2025607pr;
import X.C2025707ps;
import X.C21629519e6;
import X.C296430Bcs;
import X.C855730Xaq;
import X.InterfaceC1080690e7U;
import X.InterfaceC19348210g1;
import X.InterfaceC21598119Xs;
import X.InterfaceC296260Bcb;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.router.interceptor.IInterceptor;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.profile.cardentry.CardReportEvent;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.school.ChooseSchoolDialog;
import com.ss.android.ugc.aweme.school.api.ISchoolService;
import com.ss.android.ugc.aweme.school.api.SchoolConfig;
import com.ss.android.ugc.aweme.school.api.SchoolParams;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import com.ss.android.ugc.aweme.school.campus2023.utils.CampusGuideDialogHelper;
import com.ss.android.ugc.aweme.school.campus2023.verify.VerifySchoolManager;
import com.ss.android.ugc.aweme.school.detail.experiment.SchoolStoryConfig;
import com.ss.android.ugc.aweme.school.experiment.SchoolSafeABManager;
import com.ss.android.ugc.aweme.school.ui.SchoolDailyFeedsAnchor;
import com.ss.android.ugc.aweme.services.IMainService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.ugc.aweme.DistributeCircleStruct;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class SchoolServiceImpl implements ISchoolService {
    public static final CopyOnWriteArrayList<C1080600e7L> LIZ = new CopyOnWriteArrayList<>();
    public static volatile SchoolServiceImpl LIZIZ;

    public static SchoolServiceImpl LJIL() {
        if (LIZIZ == null) {
            synchronized (SchoolServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SchoolServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final int LIZIZ() {
        return R.drawable.__res_0x7f0875f7;
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final InterfaceC19348210g1 LIZLLL() {
        return new InterfaceC19348210g1() { // from class: X.0e7P
            /* JADX WARN: Type inference failed for: r0v0, types: [X.10PG] */
            @Override // X.InterfaceC19348210g1
            public final C10PG LIZJ() {
                return new InterfaceC19407610pb() { // from class: X.10PG
                    @Override // X.InterfaceC19407610pb
                    public final boolean LJIIIIZZ() {
                        return !SchoolService.INSTANCE.LIZLLL().LIZLLL();
                    }

                    @Override // X.InterfaceC19407610pb
                    public final InterfaceC19408910po LIZJ(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, FragmentActivity fragmentActivity) {
                        String schoolId;
                        User curUser;
                        if (iProfileCardEntryView == null || fragmentActivity == null) {
                            return null;
                        }
                        iProfileCardEntryView.LIZJ(c19408410pj);
                        Pair[] pairArr = new Pair[1];
                        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
                        if (iAccountUserServiceUserService == null || (curUser = iAccountUserServiceUserService.getCurUser()) == null || (schoolId = curUser.getSchoolId()) == null) {
                            schoolId = "";
                        }
                        pairArr[0] = TuplesKt.to("school_id", schoolId);
                        HashMap<String, String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
                        c19408410pj.LJI = mapHashMapOf;
                        String str = mapHashMapOf.get("school_id");
                        if (str != null) {
                            str.length();
                        }
                        return new InterfaceC19408910po() { // from class: X.10PF
                            @Override // X.InterfaceC19408910po
                            public final /* synthetic */ void LIZ(IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2) {
                            }

                            @Override // X.InterfaceC19408910po
                            public final /* synthetic */ Object LIZLLL(C19408410pj c19408410pj2, CardReportEvent cardReportEvent) {
                                return null;
                            }

                            @Override // X.InterfaceC19408910po
                            public final /* synthetic */ void LJ(C19408410pj c19408410pj2, C19411410qD c19411410qD) {
                            }

                            @Override // X.InterfaceC19408910po
                            public final /* synthetic */ void LJI(C19408410pj c19408410pj2, C19411410qD c19411410qD) {
                            }

                            @Override // X.InterfaceC19408910po
                            public final /* synthetic */ void LJII(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z) {
                            }

                            @Override // X.InterfaceC19408910po
                            public final /* synthetic */ void LJIIIZ(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2, int i) {
                            }

                            @Override // X.InterfaceC19408910po
                            public final /* synthetic */ void LJIIJ(IProfileCardEntryView iProfileCardEntryView2) {
                            }

                            @Override // X.InterfaceC19408910po
                            public final void LIZIZ(IProfileCardEntryView iProfileCardEntryView2, C19408410pj c19408410pj2) {
                                String str2;
                                if (iProfileCardEntryView2 != null) {
                                    iProfileCardEntryView2.LIZJ(c19408410pj2);
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("onUpdateCardEventParams: ");
                                sb.append(hashCode());
                                CardEntry cardEntry = c19408410pj2.LIZLLL;
                                if (cardEntry != null) {
                                    str2 = cardEntry.title;
                                } else {
                                    str2 = null;
                                }
                                sb.append(str2);
                                StringBuilderCache.release(sb);
                            }

                            @Override // X.InterfaceC19408910po
                            public final boolean LJFF(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, FragmentActivity fragmentActivity2) {
                                IAccountUserService iAccountUserServiceUserService2;
                                User curUser2;
                                getClass();
                                if (fragmentActivity2 != null && (iAccountUserServiceUserService2 = AccountProxyService.userService()) != null && (curUser2 = iAccountUserServiceUserService2.getCurUser()) != null) {
                                    SchoolService.INSTANCE.LJIJI(fragmentActivity2, "personal_detail", curUser2.getSchoolId(), "homepage_function", null, curUser2.schoolName);
                                    return true;
                                }
                                return true;
                            }
                        };
                    }
                };
            }

            @Override // X.InterfaceC19348210g1
            public final boolean LIZLLL() {
                return LJFF();
            }

            @Override // X.InterfaceC19348210g1
            public final boolean LJ() {
                return LJFF();
            }

            @Override // X.InterfaceC19348210g1
            public final boolean LIZ() {
                if (!SchoolService.INSTANCE.LJIILL() || ((!SettingsManager.getInstance().getBooleanValue("school_config_reading_downgrade", false) && SchoolSafeABManager.LIZ) || !ABManager.getInstance().getBooleanValue(false, "campus_profile_function_card_enabled", 31744, false))) {
                    return false;
                }
                return true;
            }

            public final boolean LJFF() {
                Boolean value;
                if (!LIZ() || (value = SchoolService.INSTANCE.schoolVerifyState().getValue()) == null || !value.booleanValue() || !ComplianceServiceProvider.businessService().isPersonalRecommendOn() || C855730Xaq.LIZJ.LIZ(0, "school_daily_switch_on") != 0) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC19348210g1
            public final void LIZIZ(String tabName) {
                Intrinsics.checkNotNullParameter(tabName, "tabName");
                if (!Intrinsics.areEqual(tabName, "FAMILIAR") && !Intrinsics.areEqual(tabName, "FOLLOW")) {
                    CampusGuideDialogHelper.LIZ.getClass();
                    CampusGuideDialogHelper.LIZJ = "";
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("recordPublishLandingTab by unknown tab name: ");
                    sb.append(tabName);
                    EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
                    return;
                }
                CampusGuideDialogHelper.LIZ.getClass();
                CampusGuideDialogHelper.LIZJ = tabName;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final InterfaceC1080690e7U LJIIZILJ() {
        return new InterfaceC1080690e7U() { // from class: X.0e7K
            @Override // X.InterfaceC1080690e7U
            public final boolean LIZ(Boolean bool, String str) throws JSONException {
                boolean z;
                if (C02FF.LIZ() && C855730Xaq.LIZJ.LIZ(0, "school_daily_switch_on") == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
                        if (z) {
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put("enter_from", str);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sch.se.sch40", "chsw", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            ApmAgent.monitorEvent("school_daily_entrance_show_unexpected", jSONObject, null, null);
                            return false;
                        }
                        return false;
                    }
                    if (z) {
                        return true;
                    }
                    return false;
                }
                return z;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final boolean LIZ() {
        return C02FF.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final IInterceptor LJIIJ() {
        return new IInterceptor() { // from class: X.0e7J
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "SchoolDetailInterceptor";
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                String host;
                SchoolStoryConfig schoolStoryConfigLIZ = C02FG.LIZ();
                if (schoolStoryConfigLIZ != null && schoolStoryConfigLIZ.isEnabled()) {
                    if (routeIntent != null) {
                        host = routeIntent.getHost();
                    } else {
                        host = null;
                    }
                    if (Intrinsics.areEqual(host, "schoollife")) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                Intent extra;
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//newSchoolStory");
                if (routeIntent != null) {
                    extra = routeIntent.getExtra();
                } else {
                    extra = null;
                }
                smartRouteBuildRoute.withParam(extra);
                smartRouteBuildRoute.open();
                return true;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final int LJIILIIL() {
        int i = C016U.LIZ;
        return C016U.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final SchoolConfig getSchoolConfig() {
        return C1080650e7Q.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final boolean LJIILL() {
        return C1080650e7Q.LIZ().isEnabled();
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final QArchLiveData<Boolean> LJIILLIIL() {
        VerifySchoolManager.LIZ.getClass();
        return (QArchLiveData) VerifySchoolManager.LJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final LiveData<Boolean> schoolVerifyState() {
        VerifySchoolManager.LIZ.getClass();
        return (LiveData) VerifySchoolManager.LIZLLL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final boolean shouldShowSchoolDaily() {
        if (!C02FF.LIZ() || C855730Xaq.LIZJ.LIZ(0, "school_daily_switch_on") != 0 || !ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final void openSchoolVerify(SchoolParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        VerifySchoolManager.LIZ.getClass();
        VerifySchoolManager.LIZ(params);
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final void LJI(int i) {
        CopyOnWriteArrayList<C1080600e7L> copyOnWriteArrayList = LIZ;
        C1080600e7L c1080600e7L = (C1080600e7L) CollectionsKt___CollectionsKt.lastOrNull((List) copyOnWriteArrayList);
        if (c1080600e7L != null && c1080600e7L.LIZJ == i) {
            copyOnWriteArrayList.remove(c1080600e7L);
        }
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final boolean LJIIL(Aweme aweme) {
        DistributeCircleStruct distributeCircleStruct;
        if (!C1080650e7Q.LIZ().isEnabled() || !shouldShowSchoolDaily() || aweme == null || (distributeCircleStruct = aweme.distributeCircle) == null || distributeCircleStruct.distributeType != 1) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final boolean LJIILJJIL(Aweme aweme) {
        AnchorInfo anchorInfo;
        if (aweme == null || (anchorInfo = aweme.getAnchorInfo()) == null) {
            return false;
        }
        Integer type = anchorInfo.getType();
        int type2 = AnchorBusinessType.SCHOOL_DAILY.getTYPE();
        if (type == null || type.intValue() != type2) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final String LJFF(Aweme aweme) {
        AnchorInfo anchorInfo;
        AnchorInfo anchorInfo2;
        boolean z = false;
        if (aweme != null && (anchorInfo2 = aweme.getAnchorInfo()) != null) {
            Integer type = anchorInfo2.getType();
            int type2 = AnchorBusinessType.SCHOOL_DAILY.getTYPE();
            if (type != null && type.intValue() == type2) {
                z = true;
            }
        }
        if (!z || (anchorInfo = aweme.getAnchorInfo()) == null) {
            return null;
        }
        return anchorInfo.getTitle();
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final boolean LJII(Activity activity) {
        User curUser;
        String schoolId;
        if (!C02FF.LIZ() || (curUser = AccountProxyService.userService().getCurUser()) == null || (schoolId = curUser.getSchoolId()) == null || schoolId.length() == 0 || activity == null) {
            return false;
        }
        SchoolService.INSTANCE.LJIJI(activity, "personal_homepage", curUser.getSchoolId(), "click_bio", null, curUser.schoolName);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final boolean LJIIIIZZ(Aweme aweme, String str) {
        if (!C1080650e7Q.LIZ().isEnabled() || !C1080650e7Q.LIZ().getShouldImproveSchoolAnchorFamiliar() || !Intrinsics.areEqual(str, "homepage_familiar") || !LJIILJJIL(aweme)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final void addSchoolDetailParams(String str, Function2<? super String, ? super String, Unit> builder) {
        String schoolId;
        String str2;
        Intrinsics.checkNotNullParameter(builder, "builder");
        SchoolStoryConfig schoolStoryConfigLIZ = C02FG.LIZ();
        if (schoolStoryConfigLIZ != null && schoolStoryConfigLIZ.isEnabled() && str != null) {
            User curUser = AccountProxyService.userService().getCurUser();
            builder.invoke("school_detail_id", str);
            String str3 = "";
            if (curUser == null || (schoolId = curUser.getSchoolId()) == null) {
                schoolId = "";
            }
            builder.invoke("user_school_id", schoolId);
            if (curUser != null && (str2 = curUser.schoolName) != null) {
                str3 = str2;
            }
            builder.invoke("user_school_name", str3);
        }
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final void LJIIJJI(int i, String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        LIZ.add(new C1080600e7L(str, str2, i));
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final void LJIJJ(Aweme aweme, String str, Function2<? super String, ? super String, Unit> builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        SchoolService schoolService = SchoolService.INSTANCE;
        C2025607pr c2025607pr = new C2025607pr();
        c2025607pr.LIZ = str;
        schoolService.LJ(aweme, new C2025707ps(c2025607pr), builder);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00c0  */
    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(com.ss.android.ugc.aweme.feed.model.Aweme r7, X.C2025707ps r8, kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.String, kotlin.Unit> r9) {
        /*
            r6 = this;
            java.lang.String r0 = "builder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.util.concurrent.CopyOnWriteArrayList<X.0e7L> r0 = com.ss.android.ugc.aweme.school.service.SchoolServiceImpl.LIZ
            java.lang.Object r5 = kotlin.collections.CollectionsKt.lastOrNull(r0)
            X.0e7L r5 = (X.C1080600e7L) r5
            boolean r0 = r6.LJIILJJIL(r7)
            if (r0 != 0) goto L16
            if (r5 != 0) goto L16
            return
        L16:
            r3 = 1
            if (r7 == 0) goto Lc0
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r7.getAnchorInfo()
            if (r0 == 0) goto Lc0
            java.lang.Integer r2 = r0.getType()
            com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType r0 = com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType.SCHOOL_DAILY
            int r1 = r0.getTYPE()
            if (r2 == 0) goto Lc0
            int r0 = r2.intValue()
            if (r0 != r1) goto Lc0
            r0 = 1
        L32:
            r2 = 0
            if (r0 == 0) goto L3f
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r7.getAnchorInfo()
            if (r0 == 0) goto L3f
            java.lang.String r2 = r0.getId()
        L3f:
            java.lang.String r1 = r6.LJFF(r7)
            if (r2 == 0) goto L4a
            java.lang.String r0 = "school_id"
            r9.invoke(r0, r2)
        L4a:
            if (r7 == 0) goto L5b
            com.ss.ugc.aweme.DistributeCircleStruct r0 = r7.distributeCircle
            if (r0 == 0) goto L5b
            int r0 = r0.distributeType
            if (r0 != r3) goto L5b
            java.lang.String r3 = "distribute_circle"
            java.lang.String r0 = "1"
            r9.invoke(r3, r0)
        L5b:
            java.lang.String r0 = r8.LIZ
            java.lang.String r4 = "school_detail"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 != 0) goto L7f
            java.lang.String r0 = r8.LIZ
            java.lang.String r3 = "school_detail_player"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 != 0) goto L7f
            java.lang.String r0 = r8.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 != 0) goto L7f
            java.lang.String r0 = r8.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto Lbf
        L7f:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r4 = r0.getCurUser()
            java.lang.String r3 = ""
            if (r2 != 0) goto L92
            if (r5 == 0) goto L91
            java.lang.String r2 = r5.LIZ
            if (r2 != 0) goto L92
        L91:
            r2 = r3
        L92:
            java.lang.String r0 = "school_detail_id"
            r9.invoke(r0, r2)
            if (r1 != 0) goto La0
            if (r5 == 0) goto L9f
            java.lang.String r1 = r5.LIZIZ
            if (r1 != 0) goto La0
        L9f:
            r1 = r3
        La0:
            java.lang.String r0 = "school_detail_name"
            r9.invoke(r0, r1)
            if (r4 == 0) goto Lad
            java.lang.String r1 = r4.getSchoolId()
            if (r1 != 0) goto Lae
        Lad:
            r1 = r3
        Lae:
            java.lang.String r0 = "user_school_id"
            r9.invoke(r0, r1)
            if (r4 == 0) goto Lba
            java.lang.String r0 = r4.schoolName
            if (r0 == 0) goto Lba
            r3 = r0
        Lba:
            java.lang.String r0 = "user_school_name"
            r9.invoke(r0, r3)
        Lbf:
            return
        Lc0:
            r0 = 0
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.school.service.SchoolServiceImpl.LJ(com.ss.android.ugc.aweme.feed.model.Aweme, X.07ps, kotlin.jvm.functions.Function2):void");
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final Object LJIIIZ(InterfaceC21598119Xs interfaceC21598119Xs, ViewGroup parent, String str, Activity activity) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (interfaceC21598119Xs instanceof SchoolDailyFeedsAnchor) {
            return interfaceC21598119Xs;
        }
        return new SchoolDailyFeedsAnchor(parent, activity, str);
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final void LIZJ(InterfaceC296260Bcb interfaceC296260Bcb, String from, Activity activity, String schoolId) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(schoolId, "schoolId");
        ChooseSchoolDialog.Companion.getClass();
        C296430Bcs.LIZIZ(interfaceC296260Bcb, from, activity, schoolId);
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final boolean LJIJJLI(Context context, Aweme aweme, Integer num, String str) {
        IMainService iMainServiceCreateIMainServicebyMonsterPlugin;
        int iIntValue = 0;
        if (context == null || (iMainServiceCreateIMainServicebyMonsterPlugin = MainServiceImpl.createIMainServicebyMonsterPlugin(false)) == null) {
            return false;
        }
        if (str == null) {
            str = "";
        }
        if (num != null) {
            iIntValue = num.intValue();
        }
        return iMainServiceCreateIMainServicebyMonsterPlugin.isShowSchoolAnchor(aweme, str, iIntValue, context);
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final boolean LJIJ(Context context, String str, Integer num, Aweme aweme, ISchoolService.InterceptVerifyType type) {
        DistributeCircleStruct distributeCircleStruct;
        Intrinsics.checkNotNullParameter(type, "type");
        if (aweme == null || !AccountProxyService.userService().isLogin() || C21629519e6.LJJJJLL(aweme)) {
            return false;
        }
        if ((!Intrinsics.areEqual(str, "homepage_hot") && !Intrinsics.areEqual(str, "homepage_familiar")) || !C1080650e7Q.LIZ().isEnabled() || !shouldShowSchoolDaily() || !LJIILJJIL(aweme)) {
            return false;
        }
        int i = C1074390dxK.LIZ[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    if (!C1080650e7Q.LIZ().getPostCommentInteractionBlocked()) {
                        return false;
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (!C1080650e7Q.LIZ().getCommentInteractionBlocked()) {
                return false;
            }
        } else if (!C1080650e7Q.LIZ().getLikeInteractionBlocked()) {
            return false;
        }
        if (Intrinsics.areEqual(SchoolService.INSTANCE.schoolVerifyState().getValue(), Boolean.TRUE) || (distributeCircleStruct = aweme.distributeCircle) == null || !distributeCircleStruct.campusBlockInteraction) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final void LJIJI(Activity activity, String str, String str2, String str3, String str4, String str5) {
        String string;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (C855730Xaq.LIZJ.LIZ(0, "school_daily_switch_on") == 1) {
            if (LJIILL()) {
                string = activity.getString(R.string.__res_0x7f11bc15);
            } else {
                string = BrandService.INSTANCE.getString(R.string.__res_0x7f11bc21);
            }
            DmtToast.makeNeutralToast(activity, string).show();
            return;
        }
        if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            return;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, "//newSchoolStory");
        smartRouteBuildRoute.withParam("school_id", str2);
        smartRouteBuildRoute.withParam("enter_from", str);
        if (str5 == null) {
            str5 = "";
        }
        smartRouteBuildRoute.withParam("school_name", str5);
        smartRouteBuildRoute.withParam("enter_method", str3);
        smartRouteBuildRoute.withParam("group_id", str4);
        smartRouteBuildRoute.open();
    }
}
