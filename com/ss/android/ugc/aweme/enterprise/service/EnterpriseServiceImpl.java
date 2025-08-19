package com.ss.android.ugc.aweme.enterprise.service;

import X.AbstractC1377070lpW;
import X.AbstractC1506330pC0;
import X.C01Z8;
import X.C028L;
import X.C0GEF;
import X.C1030980cpJ;
import X.C1031860cqj;
import X.C10QG;
import X.C10QJ;
import X.C10QM;
import X.C10W6;
import X.C1350330l8O;
import X.C1350460l8b;
import X.C1377080lpX;
import X.C1377090lpY;
import X.C1554630qRu;
import X.C1554650qRw;
import X.C1558720qYV;
import X.C1774290wAC;
import X.C1774300wAD;
import X.C1919040zvf;
import X.C19270310Kk;
import X.C194835114k;
import X.C194847114w;
import X.C194848114x;
import X.C2069107ws;
import X.C2069207wt;
import X.C2133908Hm;
import X.C522270KTm;
import X.C531700KmT;
import X.C565760M0t;
import X.C565780M0v;
import X.C807920Vfv;
import X.C821880W5v;
import X.InterfaceC1554760qS7;
import X.InterfaceC19407610pb;
import Y.ACallableS414S0100000_27;
import Y.ACallableS56S0101000_27;
import Y.AContinuationS311S0200000_27;
import Y.AContinuationS675S0100000_27;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BtmItem;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.constants.CommonConstants;
import com.ss.android.sdk.webview.DMTJsBridge;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commerce.EliteCenter;
import com.ss.android.ugc.aweme.commerce.EnterpriseCommonToast;
import com.ss.android.ugc.aweme.commerce.EnterpriseLimiter;
import com.ss.android.ugc.aweme.commerce.EnterpriseLimiterCondition;
import com.ss.android.ugc.aweme.commerce.EnterpriseUserInfo;
import com.ss.android.ugc.aweme.commerce.OfflineInfo;
import com.ss.android.ugc.aweme.commercialize.LegacyCommercializeServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.enterprise.bridge.bullet.DownloadOfficeFileMethod;
import com.ss.android.ugc.aweme.enterprise.bridge.bullet.UploadBusinessLicenseBulletMethod;
import com.ss.android.ugc.aweme.enterprise.bridge.crossplatform.UploadBusinessLicenseMethod;
import com.ss.android.ugc.aweme.enterprise.commentlink.SaiYanLinkType;
import com.ss.android.ugc.aweme.enterprise.commentlink.handler.ConsultationHandler;
import com.ss.android.ugc.aweme.enterprise.commentlink.handler.GroupInviteHandler;
import com.ss.android.ugc.aweme.enterprise.downloadlist.DownloadFileService;
import com.ss.android.ugc.aweme.enterprise.profile.DownloadAppDialog;
import com.ss.android.ugc.aweme.enterprise.rifle.EnterpriseResourceMatchRule;
import com.ss.android.ugc.aweme.enterprise.rifle.EnterpriseRifleFactory;
import com.ss.android.ugc.aweme.enterprise.rifle.EnterpriseRifleStage;
import com.ss.android.ugc.aweme.enterprise.rifle.ab.EnterpriseServiceCenterPreRenderAB;
import com.ss.android.ugc.aweme.enterprise.rifle.ab.EnterpriseServiceCenterPreRenderABV2;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService;
import com.ss.android.ugc.aweme.enterprise.servicerating.ServiceRatingTabFragment;
import com.ss.android.ugc.aweme.enterprise.settings.CommentLinkStyleExperiment;
import com.ss.android.ugc.aweme.enterprise.smartphone.EnterprisePhoneHelper;
import com.ss.android.ugc.aweme.enterprise.util.EnterpriseBottomGuideUtil;
import com.ss.android.ugc.aweme.enterprise.util.EnterpriseInterceptProfileModifyDialogUtil;
import com.ss.android.ugc.aweme.enterprise.verifytag.EnterpriseVerifyTagModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.frontier.ws.WsServiceManager;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.profile.cardentry.CardReportEvent;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.ProfileLimitInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.shortvideo.view.AwemeCancelableProgressDialog;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class EnterpriseServiceImpl implements IEnterpriseService {
    public static volatile EnterpriseServiceImpl LIZIZ;
    public long LIZ;

    public static EnterpriseServiceImpl LJJJJZ() {
        if (LIZIZ == null) {
            synchronized (EnterpriseServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new EnterpriseServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final void LJIL() {
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final void LJJJIL() {
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final C10QG LJIILL() {
        return new C10QG();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.10QM] */
    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final C10QM LJIJ() {
        return new InterfaceC19407610pb() { // from class: X.10QM
            @Override // X.InterfaceC19407610pb
            public final /* synthetic */ boolean LJIIIIZZ() {
                return false;
            }

            @Override // X.InterfaceC19407610pb
            public final InterfaceC19408910po LIZJ(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, FragmentActivity fragmentActivity) {
                final C1919040zvf c1919040zvfLIZ = C194835114k.LIZ(c19408410pj.LIZJ);
                if (iProfileCardEntryView != null) {
                    iProfileCardEntryView.LIZJ(c19408410pj);
                    if (c1919040zvfLIZ != null && c1919040zvfLIZ.LIZ != null) {
                        iProfileCardEntryView.LJIILJJIL(c1919040zvfLIZ.LIZ);
                    }
                }
                return new InterfaceC19408910po() { // from class: X.10QL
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
                    public final /* synthetic */ void LJIIJ(IProfileCardEntryView iProfileCardEntryView2) {
                    }

                    @Override // X.InterfaceC19408910po
                    public final void LIZIZ(IProfileCardEntryView iProfileCardEntryView2, C19408410pj c19408410pj2) {
                        iProfileCardEntryView2.LIZJ(c19408410pj2);
                    }

                    @Override // X.InterfaceC19408910po
                    public final boolean LJFF(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, FragmentActivity fragmentActivity2) {
                        CardEntry cardEntry;
                        String str;
                        User user;
                        C1919040zvf c1919040zvf = c1919040zvfLIZ;
                        Context context = null;
                        if ((c1919040zvf == null || (str = c1919040zvf.LIZIZ) == null) && (c19408410pj2 == null || (cardEntry = c19408410pj2.LIZLLL) == null || (str = cardEntry.gotoUrl) == null)) {
                            return false;
                        }
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        IEnterpriseService iEnterpriseServiceLJJJJLL = EnterpriseServiceImpl.LJJJJLL();
                        if (c19408410pj2 != null) {
                            user = c19408410pj2.LIZJ;
                        } else {
                            user = null;
                        }
                        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) iEnterpriseServiceLJJJJLL.LJJIJ(user));
                        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
                        eventMapBuilderNewBuilder.appendParam("button_name", "enterprise_service_center");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("my_service_button_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.profile.card.EnterpriseServiceCenterCardEntryService", "com.ss.android.ugc.aweme.enterprise.profile.card.EnterpriseServiceCenterCardEntryService$initCardEntry$1", "onCardClick", "(Lcom/ss/android/ugc/aweme/profile/cardentry/ProfileCardEventParams;Lcom/ss/android/ugc/aweme/profile/cardentry/IProfileCardEntryView;Landroidx/fragment/app/FragmentActivity;)Z", "0");
                        if (iProfileCardEntryView2 != null) {
                            context = iProfileCardEntryView2.getContext();
                        }
                        SmartRouter.buildRoute(context, str).open();
                        return true;
                    }

                    @Override // X.InterfaceC19408910po
                    public final void LJIIIZ(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2, int i) {
                        User user;
                        if (z && z2) {
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            IEnterpriseService iEnterpriseServiceLJJJJLL = EnterpriseServiceImpl.LJJJJLL();
                            if (c19408410pj2 != null) {
                                user = c19408410pj2.LIZJ;
                            } else {
                                user = null;
                            }
                            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) iEnterpriseServiceLJJJJLL.LJJIJ(user));
                            eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
                            eventMapBuilderNewBuilder.appendParam("button_name", "enterprise_service_center");
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("my_service_button_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.profile.card.EnterpriseServiceCenterCardEntryService", "com.ss.android.ugc.aweme.enterprise.profile.card.EnterpriseServiceCenterCardEntryService$initCardEntry$1", "onPageVisibleChanged", "(Lcom/ss/android/ugc/aweme/profile/cardentry/ProfileCardEventParams;Lcom/ss/android/ugc/aweme/profile/cardentry/IProfileCardEntryView;ZZI)V", "0");
                        }
                    }
                };
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final C10QJ LJJII() {
        return new C10QJ();
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final void LJJIJIL() {
        EnterpriseBottomGuideUtil.LIZ.dispose();
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final void LJJJJIZL() {
        this.LIZ = System.currentTimeMillis();
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final boolean LJIILJJIL() {
        return SettingsManager.getInstance().getBooleanValue("enterprise_comment_link_new_icon", true);
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final boolean LJJI() {
        return ABManager.getInstance().getBooleanValue(true, "show_enterprise_verify_tag", 31744, false);
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final boolean LJJIFFI() {
        return SettingsManager.getInstance().getBooleanValue("report_component_switch", true);
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final boolean LJJIII() {
        return ((Boolean) CommentLinkStyleExperiment.LIZ.getValue()).booleanValue();
    }

    public static IEnterpriseService LJJJJLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IEnterpriseService.class, false);
        if (serviceFromMap != null) {
            return (IEnterpriseService) serviceFromMap;
        }
        return LJJJJZ();
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final void LJJIJIIJIL() {
        C1350330l8O c1350330l8O = C1350330l8O.a;
        c1350330l8O.getClass();
        WsServiceManager.INSTANCE.getWsChannelBridgeService().registerDataReceiveListenerForTargetData(C1350330l8O.b, c1350330l8O);
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final boolean LJIJJLI() {
        List<EnterpriseLimiter> limiters;
        EnterpriseUserInfo enterpriseUserInfo;
        Set<Integer> set = C1774290wAC.LIZ;
        User curUser = AccountProxyService.userService().getCurUser();
        Object obj = null;
        if (curUser != null && (enterpriseUserInfo = curUser.getEnterpriseUserInfo()) != null) {
            limiters = enterpriseUserInfo.getLimiters();
        } else {
            limiters = null;
        }
        if (limiters == null) {
            return true;
        }
        Iterator<T> it = limiters.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((EnterpriseLimiter) next).getLimiterId() == 1) {
                obj = next;
                break;
            }
        }
        EnterpriseLimiter enterpriseLimiter = (EnterpriseLimiter) obj;
        if (enterpriseLimiter == null) {
            return true;
        }
        return true ^ C1774290wAC.LIZ(enterpriseLimiter, true);
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final EnterpriseCommonToast LJIJJ() {
        List<EnterpriseCommonToast> tabCeilingToast;
        List<EnterpriseLimiter> limiters;
        EnterpriseUserInfo enterpriseUserInfo;
        EnterpriseUserInfo enterpriseUserInfo2;
        Set<Integer> set = C1774290wAC.LIZ;
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null && (enterpriseUserInfo2 = curUser.getEnterpriseUserInfo()) != null) {
            tabCeilingToast = enterpriseUserInfo2.getTabCeilingToast();
        } else {
            tabCeilingToast = null;
        }
        User curUser2 = AccountProxyService.userService().getCurUser();
        if (curUser2 != null && (enterpriseUserInfo = curUser2.getEnterpriseUserInfo()) != null) {
            limiters = enterpriseUserInfo.getLimiters();
        } else {
            limiters = null;
        }
        if (tabCeilingToast != null) {
            for (EnterpriseCommonToast enterpriseCommonToast : tabCeilingToast) {
                if (enterpriseCommonToast.getBiz() == 2 && limiters != null) {
                    for (EnterpriseLimiter enterpriseLimiter : limiters) {
                        if (enterpriseLimiter.getLimiterId() == enterpriseCommonToast.getLimiterId() && !C1774290wAC.LIZ(enterpriseLimiter, true)) {
                            return enterpriseCommonToast;
                        }
                    }
                }
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final void LJIIIZ(String str) {
        EnterpriseRifleFactory.LIZIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final C1919040zvf LJJIZ(User user) {
        return C194835114k.LIZ(user);
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final boolean LIZIZ(User user) {
        return DouyinEnterpriseInfoService.LJI().LIZIZ(user);
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final String LIZJ(User user) {
        return DouyinEnterpriseInfoService.LJI().LIZJ(user);
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final boolean LIZLLL(User user) {
        return DouyinEnterpriseInfoService.LJI().LIZLLL(user);
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final boolean LJFF(String str) {
        return DouyinEnterpriseInfoService.LJI().LJFF(str);
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final ServiceRatingTabFragment LJIIL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        ServiceRatingTabFragment serviceRatingTabFragment = new ServiceRatingTabFragment();
        serviceRatingTabFragment.c = aweme;
        return serviceRatingTabFragment;
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final EnterpriseVerifyTagModule LJJJJJL(ViewStub viewStub) {
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        return new EnterpriseVerifyTagModule(viewStub);
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final boolean LJJJJLI(int i) {
        if (i != 50 && i != 51) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final boolean isEnterpriseVerified(User user) {
        return DouyinEnterpriseInfoService.LJI().isEnterpriseVerified(user);
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final boolean LJIIIIZZ(User user) {
        if (!isEnterpriseVerified(user) && !DouyinEnterpriseInfoService.LJI().LIZ(user, "Employee")) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final String LJJJI(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("&click_icon_time=");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final boolean LJIIJ(User user) {
        C565760M0t c565760M0tLIZ;
        C565780M0v.LIZ.getClass();
        if (user == null) {
            return false;
        }
        String uid = user.getUid();
        String string = null;
        if (uid != null && (c565760M0tLIZ = C2133908Hm.LIZ(uid)) != null) {
            string = Long.valueOf(c565760M0tLIZ.LJ()).toString();
        }
        return TextUtils.equals(string, user.getUid());
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final boolean LJJ(int i) {
        if (i != 50) {
            if (i != 51) {
                return true;
            }
            return ABManager.getInstance().getBooleanValue(true, "others_comment_link_51_display", 31744, true);
        }
        return ABManager.getInstance().getBooleanValue(true, "others_comment_link_50_display", 31744, true);
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final boolean LJJIJL(int i) {
        SaiYanLinkType[] saiYanLinkTypeArrValues = SaiYanLinkType.values();
        ArrayList arrayList = new ArrayList(saiYanLinkTypeArrValues.length);
        for (SaiYanLinkType saiYanLinkType : saiYanLinkTypeArrValues) {
            arrayList.add(Integer.valueOf(saiYanLinkType.getId()));
        }
        return arrayList.contains(Integer.valueOf(i));
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final List<IBridgeMethod> LJIIZILJ(ContextProviderFactory contextProviderFactory) {
        if (contextProviderFactory == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1506330pC0[]{new C1030980cpJ(contextProviderFactory), new C522270KTm(contextProviderFactory), new C1558720qYV(contextProviderFactory), new C821880W5v(contextProviderFactory), new UploadBusinessLicenseBulletMethod(contextProviderFactory), new C531700KmT(contextProviderFactory), new DownloadOfficeFileMethod(contextProviderFactory), new C1031860cqj(contextProviderFactory)});
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final void LJJIJLIJ(String str) {
        C565760M0t c565760M0tLIZLLL;
        C565780M0v.LIZ.getClass();
        if (str != null && (c565760M0tLIZLLL = C2133908Hm.LIZLLL(str)) != null && c565760M0tLIZLLL.LJ() != 0) {
            Keva repo = Keva.getRepo("clue_call_evaluation");
            Map<String, ?> all = repo.getAll();
            Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                String key = entry.getKey();
                if (!C2133908Hm.LIZJ(String.valueOf(entry.getValue()))) {
                    repo.erase(key);
                }
            }
            Keva.getRepo("clue_call_evaluation").storeString(C2133908Hm.LIZIZ(String.valueOf(c565760M0tLIZLLL.LJ())), str);
        }
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final HashMap<String, String> LJJIJ(User user) {
        String uid;
        Object obj;
        Object obj2;
        String string;
        EnterpriseUserInfo enterpriseUserInfo;
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("user_id", AccountProxyService.userService().getCurUserId());
        String eRoleKey = null;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        pairArr[1] = TuplesKt.to("author_id", uid);
        boolean zLJIIJJI = C10W6.LJIIJJI(user);
        String str = ProfileManager.VERSION;
        if (!zLJIIJJI) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[2] = TuplesKt.to("is_enterprise", obj);
        if (!LIZ(user, "Employee")) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        pairArr[3] = TuplesKt.to("is_employee", obj2);
        if (user != null) {
            string = Integer.valueOf(user.getFollowStatus()).toString();
        } else {
            string = null;
        }
        pairArr[4] = TuplesKt.to("relation_tag", string);
        if (!C10W6.LJIL(user)) {
            str = "0";
        }
        pairArr[5] = TuplesKt.to("is_self", str);
        if (user != null && (enterpriseUserInfo = user.getEnterpriseUserInfo()) != null) {
            eRoleKey = enterpriseUserInfo.getERoleKey();
        }
        pairArr[6] = TuplesKt.to("role_id", eRoleKey);
        return MapsKt__MapsKt.hashMapOf(pairArr);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0l8b] */
    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final C1350460l8b LJJJJJ(final String str, final String str2) {
        return new SheetAction(str, str2) { // from class: X.0l8b
            public final String a;
            public final String b;

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean badge() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean dismissForDisableAction() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean enable() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int iconId() {
                return R.drawable.__res_0x7f081c7b;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final String key() {
                return "report_component";
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int labelId() {
                return R.string.__res_0x7f112bdc;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final String labelText() {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int thinIconId() {
                return R.drawable.__res_0x7f081c7b;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void setLabel(TextView textView) {
                C0M60.LIZ(this, textView);
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void onFirstVisibleToUser(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void onIconViewAttachedToWindow(ImageView iconView) {
                Intrinsics.checkNotNullParameter(iconView, "iconView");
            }

            {
                this.a = str;
                this.b = str2;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void execute(Context context, SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                if (C1748690vUu.LIZ(this.b)) {
                    SmartRouter.buildRoute(context, this.b).open();
                    return;
                }
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://webview/");
                smartRouteBuildRoute.withParam("url", this.a);
                smartRouteBuildRoute.open();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final boolean LIZ(User user, String str) {
        return DouyinEnterpriseInfoService.LJI().LIZ(user, str);
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final boolean LJ(User user, String str) {
        return DouyinEnterpriseInfoService.LJI().LJ(user, str);
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final String LJIILIIL(String str, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return C028L.LIZ(str, params, params, 8);
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final DuxPopupNotice LJJIIZI(FragmentActivity fragmentActivity, User user) {
        C565780M0v.LIZ.getClass();
        return C565780M0v.LIZ(fragmentActivity, user);
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final boolean startAdsAppActivity(Context context, String str) {
        return LegacyCommercializeServiceImpl.LIZ().LJIIIZ().startAdsAppActivity(context, str, null);
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final void LJJJJL(DMTJsBridge dMTJsBridge, WeakReference<Context> weakReference) {
        if (dMTJsBridge == null || weakReference == null) {
            return;
        }
        final IESJsBridge iesJsBridge = dMTJsBridge.getIesJsBridge();
        UploadBusinessLicenseMethod uploadBusinessLicenseMethod = new UploadBusinessLicenseMethod(iesJsBridge);
        uploadBusinessLicenseMethod.attach(weakReference);
        dMTJsBridge.registerJavaMethod("uploadBusinessLicense", uploadBusinessLicenseMethod);
        UploadBusinessLicenseMethod uploadBusinessLicenseMethod2 = new UploadBusinessLicenseMethod(iesJsBridge) { // from class: X.0KmS
            @Override // com.ss.android.ugc.aweme.enterprise.bridge.crossplatform.UploadBusinessLicenseMethod, com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }
        };
        uploadBusinessLicenseMethod2.attach(weakReference);
        dMTJsBridge.registerJavaMethod("uploadImageWithMaskRahmen", uploadBusinessLicenseMethod2);
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final boolean LJI(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                C194848114x c194848114x = (C194848114x) GsonUtil.fromJson(str, C194848114x.class);
                if (c194848114x == null) {
                    return false;
                }
                if (!TextUtils.isEmpty(c194848114x.LIZIZ()) && MiniAppServiceProxy.inst().getService().openMiniApp(context, c194848114x.LIZIZ(), new ExtraParams())) {
                    return true;
                }
                return startAdsAppActivity(context, c194848114x.LIZ());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.se.ent28", "opmicapp", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final C194847114w LJIIJJI(User user, boolean z) {
        boolean zBooleanValue;
        EnterpriseUserInfo enterpriseUserInfo;
        EliteCenter eliteCenter;
        C1919040zvf c1919040zvfLIZ = C194835114k.LIZ(user);
        boolean zLIZ = LIZ(user, "EliteLogin");
        String strLJIJI = null;
        if (c1919040zvfLIZ == null && !zLIZ) {
            return null;
        }
        try {
            strLJIJI = C01Z8.LIZIZ.LIZ.getFeConfigCollection().getEnterpriseServiceCenter().getSchema();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.se.ent28", "gescpre1reni", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (TextUtils.isEmpty(strLJIJI)) {
            strLJIJI = C19270310Kk.LIZIZ.LJIJI();
        }
        if (c1919040zvfLIZ != null) {
            strLJIJI = c1919040zvfLIZ.LIZIZ;
        }
        if (z) {
            zBooleanValue = ((Boolean) EnterpriseServiceCenterPreRenderABV2.LIZ.getValue()).booleanValue();
        } else {
            zBooleanValue = ((Boolean) EnterpriseServiceCenterPreRenderAB.LIZ.getValue()).booleanValue();
        }
        C1554630qRu c1554630qRu = new C1554630qRu("service_center", C1554650qRw.LIZ, EnterpriseResourceMatchRule.Customized);
        boolean z2 = false;
        if (zBooleanValue && user != null && (enterpriseUserInfo = user.getEnterpriseUserInfo()) != null && (eliteCenter = enterpriseUserInfo.getEliteCenter()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(user.getUid());
            sb.append("_mb_user_choice");
            String strLIZ = C807920Vfv.LIZ.LIZ(StringBuilderCache.release(sb), "");
            if (((strLIZ != null && strLIZ.length() != 0) || (strLIZ = eliteCenter.getRecommendTarget()) != null) && strLIZ.equals("GeneralESC")) {
                z2 = true;
            }
        }
        return new C194847114w(strLJIJI, c1554630qRu, z2);
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final void LJJIIJ(int i, int i2) {
        EnterpriseUserInfo enterpriseUserInfo;
        List<EnterpriseLimiter> limiters;
        Object next;
        int i3;
        Set<Integer> set = C1774290wAC.LIZ;
        if (i2 == 1) {
            Set<Integer> set2 = C1774290wAC.LIZ;
            if (!set2.contains(Integer.valueOf(i))) {
                set2.add(Integer.valueOf(i));
            } else {
                return;
            }
        }
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null && (enterpriseUserInfo = curUser.getEnterpriseUserInfo()) != null && (limiters = enterpriseUserInfo.getLimiters()) != null) {
            Iterator<T> it = limiters.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((EnterpriseLimiter) next).getLimiterId() == i) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            EnterpriseLimiter enterpriseLimiter = (EnterpriseLimiter) next;
            if (enterpriseLimiter != null) {
                long seconds = TimeUnit.MILLISECONDS.toSeconds(Calendar.getInstance().getTimeInMillis());
                EnterpriseLimiterCondition[] conditions = enterpriseLimiter.getConditions();
                if (conditions != null) {
                    for (EnterpriseLimiterCondition enterpriseLimiterCondition : conditions) {
                        if (enterpriseLimiterCondition.getActionType() == i2) {
                            if (seconds - Keva.getRepo("repo_enterprise_limiter").getLong(C1774300wAD.LIZJ(i, enterpriseLimiterCondition.getActionType()), 0L) > enterpriseLimiterCondition.getAccumulativeExpire()) {
                                Keva.getRepo("repo_enterprise_limiter").storeLong(C1774300wAD.LIZJ(i, enterpriseLimiterCondition.getActionType()), seconds);
                                i3 = 1;
                            } else {
                                i3 = Keva.getRepo("repo_enterprise_limiter").getInt(C1774300wAD.LIZ(i, enterpriseLimiterCondition.getActionType()), 0) + 1;
                            }
                            if (i3 >= enterpriseLimiterCondition.getAccumulativeCount()) {
                                Keva.getRepo("repo_enterprise_limiter").storeLong(C1774300wAD.LIZIZ(i, enterpriseLimiterCondition.getActionType()), seconds);
                                Keva.getRepo("repo_enterprise_limiter").storeInt(C1774300wAD.LIZ(i, enterpriseLimiterCondition.getActionType()), 0);
                                Keva.getRepo("repo_enterprise_limiter").storeLong(C1774300wAD.LIZJ(i, enterpriseLimiterCondition.getActionType()), 0L);
                            } else {
                                Keva.getRepo("repo_enterprise_limiter").storeInt(C1774300wAD.LIZ(i, enterpriseLimiterCondition.getActionType()), i3);
                            }
                        } else if (enterpriseLimiterCondition.getAccumulation()) {
                            Keva.getRepo("repo_enterprise_limiter").storeInt(C1774300wAD.LIZ(i, enterpriseLimiterCondition.getActionType()), 0);
                            Keva.getRepo("repo_enterprise_limiter").storeLong(C1774300wAD.LIZJ(i, enterpriseLimiterCondition.getActionType()), 0L);
                        }
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final void LJJJJ(Context context, String str, Function1<? super String, Unit> function1) {
        EnterpriseBottomGuideUtil.LIZ(context, str, function1);
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final void LJJIIJZLJL(Context context, String str, C1554630qRu c1554630qRu) {
        LruCache<String, InterfaceC1554760qS7> lruCache = EnterpriseRifleFactory.LIZ;
        InterfaceC1554760qS7 interfaceC1554760qS7LIZ = EnterpriseRifleFactory.LIZ(context, str, c1554630qRu, EnterpriseRifleStage.PreRender);
        if (interfaceC1554760qS7LIZ != null) {
            interfaceC1554760qS7LIZ.preRender();
        }
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final void LJJIJIIJI(Context context, String str, C1554630qRu c1554630qRu) {
        LruCache<String, InterfaceC1554760qS7> lruCache = EnterpriseRifleFactory.LIZ;
        InterfaceC1554760qS7 interfaceC1554760qS7LIZ = EnterpriseRifleFactory.LIZ(context, str, c1554630qRu, EnterpriseRifleStage.Show);
        if (interfaceC1554760qS7LIZ != null) {
            interfaceC1554760qS7LIZ.show();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0078 A[PHI: r0
      0x0078: PHI (r0v15 java.lang.String) = (r0v14 java.lang.String), (r0v19 java.lang.String), (r0v23 java.lang.String) binds: [B:16:0x003d, B:21:0x0051, B:26:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJIJI(int r10, java.lang.String r11, org.json.JSONObject r12) throws org.json.JSONException {
        /*
            r9 = this;
            java.lang.String r8 = "org/json/JSONException"
            java.lang.String r7 = "1"
            java.lang.String r6 = "apent5tabexfsc"
            java.lang.String r5 = "c.s.a.u.aw.en.uti.ent18"
            java.lang.String r4 = "enterprise_tab_extra"
            com.bytedance.ies.abmock.SettingsManager r3 = com.bytedance.ies.abmock.SettingsManager.getInstance()
            int[] r2 = com.ss.android.ugc.aweme.enterprise.settings.JoinEnterpriseParamsSetting.LIZ
            java.lang.String r1 = "join_enterprise_params"
            java.lang.Class<int[]> r0 = int[].class
            java.lang.Object r0 = r3.getValueSafely(r1, r0, r2)
            int[] r0 = (int[]) r0
            r1 = 1
            if (r0 == 0) goto L37
            boolean r0 = kotlin.collections.ArraysKt.contains(r0, r10)
            if (r0 != r1) goto L37
            r0 = 1
        L24:
            if (r0 == 0) goto Ld4
            if (r11 == 0) goto L2f
            int r0 = r11.length()
            if (r0 == 0) goto L2f
            r1 = 0
        L2f:
            if (r1 != 0) goto Ld4
            android.net.Uri r1 = android.net.Uri.parse(r11)
            r2 = 0
            goto L39
        L37:
            r0 = 0
            goto L24
        L39:
            java.lang.String r0 = r1.getQueryParameter(r4)     // Catch: java.lang.UnsupportedOperationException -> L7a
            if (r0 != 0) goto L78
            java.lang.String r0 = "rn_schema"
            java.lang.String r0 = r1.getQueryParameter(r0)     // Catch: java.lang.UnsupportedOperationException -> L7a
            if (r0 == 0) goto L50
            android.net.Uri r0 = android.net.Uri.parse(r0)     // Catch: java.lang.UnsupportedOperationException -> L7a
            java.lang.String r0 = r0.getQueryParameter(r4)     // Catch: java.lang.UnsupportedOperationException -> L7a
            goto L51
        L50:
            r0 = r2
        L51:
            if (r0 != 0) goto L78
            java.lang.String r0 = "url"
            java.lang.String r0 = r1.getQueryParameter(r0)     // Catch: java.lang.UnsupportedOperationException -> L7a
            if (r0 == 0) goto L64
            android.net.Uri r0 = android.net.Uri.parse(r0)     // Catch: java.lang.UnsupportedOperationException -> L7a
            java.lang.String r0 = r0.getQueryParameter(r4)     // Catch: java.lang.UnsupportedOperationException -> L7a
            goto L65
        L64:
            r0 = r2
        L65:
            if (r0 != 0) goto L78
            java.lang.String r0 = "fallback_url"
            java.lang.String r0 = r1.getQueryParameter(r0)     // Catch: java.lang.UnsupportedOperationException -> L7a
            if (r0 == 0) goto L83
            android.net.Uri r0 = android.net.Uri.parse(r0)     // Catch: java.lang.UnsupportedOperationException -> L7a
            java.lang.String r2 = r0.getQueryParameter(r4)     // Catch: java.lang.UnsupportedOperationException -> L7a
            goto L83
        L78:
            r2 = r0
            goto L83
        L7a:
            r1 = move-exception
            java.lang.String r0 = "java/lang/UnsupportedOperationException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r6, r0, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
        L83:
            if (r2 != 0) goto L87
            java.lang.String r2 = ""
        L87:
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: org.json.JSONException -> L8d
            r3.<init>(r2)     // Catch: org.json.JSONException -> L8d
            goto L99
        L8d:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r8, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
        L99:
            java.util.Iterator r2 = r12.keys()     // Catch: org.json.JSONException -> Lb6
            java.lang.String r0 = "keys(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)     // Catch: org.json.JSONException -> Lb6
        La2:
            boolean r0 = r2.hasNext()     // Catch: org.json.JSONException -> Lb6
            if (r0 == 0) goto Lbd
            java.lang.Object r1 = r2.next()     // Catch: org.json.JSONException -> Lb6
            java.lang.String r1 = (java.lang.String) r1     // Catch: org.json.JSONException -> Lb6
            java.lang.Object r0 = r12.opt(r1)     // Catch: org.json.JSONException -> Lb6
            r3.put(r1, r0)     // Catch: org.json.JSONException -> Lb6
            goto La2
        Lb6:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r8, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        Lbd:
            java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r3)
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r4, r1)
            java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r0)
            r0 = 8
            java.lang.String r11 = X.C028L.LIZ(r11, r1, r1, r0)
        Ld4:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl.LJIJI(int, java.lang.String, org.json.JSONObject):java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final void LJII(Context context, String str, String str2, HashMap<String, String> map) {
        DownloadAppDialog.Companion.getClass();
        C0GEF.LIZ(context, str, str2, map);
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final void LJJJJI(Activity activity, List list, String str, HashMap map) {
        EnterprisePhoneHelper.LIZ(activity, list, null, null, str, map, null);
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final void LJJIL(Context context, int i, Bundle bundle, BtmItem btmItem) {
        AbstractC1377070lpW abstractC1377070lpWLIZ;
        Intrinsics.checkNotNullParameter(btmItem, "btmItem");
        if (i == SaiYanLinkType.CONTACT_US.getId()) {
            abstractC1377070lpWLIZ = C1377080lpX.LIZ(null, C1377090lpY.class, bundle, btmItem);
        } else if (i == SaiYanLinkType.GROUP_INVITE.getId()) {
            abstractC1377070lpWLIZ = C1377080lpX.LIZ(context, GroupInviteHandler.class, bundle, btmItem);
        } else if (i != SaiYanLinkType.IM_CONSULTATION.getId()) {
            return;
        } else {
            abstractC1377070lpWLIZ = C1377080lpX.LIZ(context, ConsultationHandler.class, bundle, btmItem);
        }
        if (abstractC1377070lpWLIZ != null) {
            abstractC1377070lpWLIZ.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final boolean LJIILLIIL(Context context, User user, int i, Function0<Unit> function0) {
        EnterpriseUserInfo enterpriseUserInfo;
        ProfileLimitInfo profileLimitInfo;
        C2069107ws c2069107ws;
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(context, "context");
        EnterpriseInterceptProfileModifyDialogUtil.LIZ.getClass();
        if (DouyinEnterpriseInfoService.LJI().LIZIZ(user) && user != null && user.getEnterpriseUserInfo() != null && (enterpriseUserInfo = user.getEnterpriseUserInfo()) != null && (profileLimitInfo = enterpriseUserInfo.getProfileLimitInfo()) != null && Intrinsics.areEqual(profileLimitInfo.getProfileEditLimit(), Boolean.TRUE)) {
            try {
                c2069107ws = (C2069107ws) SettingsManager.getInstance().getValueSafely("enterprise_intercept_profile_modify", C2069107ws.class, C2069207wt.LIZ);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.en.set1.ent76", "grul", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (c2069107ws == null) {
                c2069107ws = C2069207wt.LIZ;
            }
            if (i != 0) {
                if (i == 1 && Intrinsics.areEqual(c2069107ws.LIZ(), Boolean.TRUE)) {
                    String avatarEditLimitToast = profileLimitInfo.getAvatarEditLimitToast();
                    if (avatarEditLimitToast != null && avatarEditLimitToast.length() != 0) {
                        string2 = profileLimitInfo.getAvatarEditLimitToast();
                    } else {
                        string2 = ResUtilKt.getString(R.string.__res_0x7f116e61);
                    }
                    EnterpriseInterceptProfileModifyDialogUtil.LIZ(context, ResUtilKt.getString(R.string.__res_0x7f116e62), string2, function0);
                    return true;
                }
            } else if (Intrinsics.areEqual(c2069107ws.LIZIZ(), Boolean.TRUE)) {
                String nicknameEditLimitToast = profileLimitInfo.getNicknameEditLimitToast();
                if (nicknameEditLimitToast != null && nicknameEditLimitToast.length() != 0) {
                    string = profileLimitInfo.getNicknameEditLimitToast();
                } else {
                    string = ResUtilKt.getString(R.string.__res_0x7f116e63);
                }
                EnterpriseInterceptProfileModifyDialogUtil.LIZ(context, ResUtilKt.getString(R.string.__res_0x7f116e64), string, function0);
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final void LJJIIZ(Activity activity, List<? extends OfflineInfo.Phone> list, String str, String str2, String str3, HashMap<String, Object> map, BtmItem btmItem) {
        Intrinsics.checkNotNullParameter(btmItem, "btmItem");
        EnterprisePhoneHelper.LIZ(activity, list, str, str2, str3, map, btmItem);
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService
    public final void LJJJ(final Activity activity, final String downloadUrl, final String str, final String str2, final String str3, JSONObject jSONObject, final boolean z, final boolean z2, final Function1<? super String, Unit> errorCallback, final Function0<Unit> successCallback, final String str4) throws JSONException {
        Iterator<String> itKeys;
        String str5;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        Intrinsics.checkNotNullParameter(errorCallback, "errorCallback");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        DownloadFileService.RealApi realApi = DownloadFileService.LIZ;
        if ((str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "../", false, 2, (Object) null)) || (str2 != null && StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "../", false, 2, (Object) null))) {
            if (!z) {
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                DmtToast.makeNeutralToast(appContextManager.getApplicationContext(), appContextManager.getApplicationContext().getResources().getString(R.string.__res_0x7f112bad)).show();
            }
            errorCallback.invoke("文件保存路径无效");
            return;
        }
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (jSONObject != null && (itKeys = jSONObject.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                if ((obj instanceof String) && (str5 = (String) obj) != null && str5.length() > 0) {
                    linkedHashMap.put(next, str5);
                }
            }
        }
        Task.callInBackground(new Callable() { // from class: X.0jb1
            /* JADX WARN: Type inference failed for: r2v1, types: [X.0jb4] */
            @Override // java.util.concurrent.Callable
            public final Object call() throws IOException {
                String str6;
                TypedInput body;
                String strValueOf;
                List<Header> listHeaders;
                Header header;
                String value;
                String strLIZ;
                String str7 = str4;
                if (str7 != null && str7.length() != 0) {
                    str6 = str4;
                } else {
                    str6 = CommonConstants.LIZIZ;
                    Intrinsics.checkNotNull(str6);
                }
                DownloadFileService.RealApi realApi2 = DownloadFileService.LIZ;
                Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(str6).build().create(DownloadFileService.RealApi.class);
                Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                final SsResponse<TypedInput> ssResponseExecute = ((DownloadFileService.RealApi) objCreate).downloadFile(downloadUrl, linkedHashMap).execute();
                if (ssResponseExecute == null) {
                    errorCallback.invoke("Response为空");
                    return null;
                }
                Response responseRaw = ssResponseExecute.raw();
                if (responseRaw != null && (body = responseRaw.getBody()) != null) {
                    String strMimeType = body.mimeType();
                    if (strMimeType != null && (StringsKt__StringsJVMKt.startsWith$default(strMimeType, "application/json", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(strMimeType, "text/plain", false, 2, null))) {
                        C1291240jb5 c1291240jb5LIZ = DownloadFileService.LIZ(body);
                        if (!z) {
                            Task.call(new ACallableS414S0100000_27(c1291240jb5LIZ, 9), Task.UI_THREAD_EXECUTOR);
                        }
                        Function1<String, Unit> function1 = errorCallback;
                        if (c1291240jb5LIZ == null || (strLIZ = c1291240jb5LIZ.LIZ()) == null) {
                            strLIZ = "";
                        }
                        function1.invoke(strLIZ);
                        return null;
                    }
                    Response responseRaw2 = ssResponseExecute.raw();
                    if (responseRaw2 != null && (listHeaders = responseRaw2.headers("Content-Disposition")) != null && (header = (Header) CollectionsKt___CollectionsKt.firstOrNull((List) listHeaders)) != null && (value = header.getValue()) != null) {
                        Iterator it = StringsKt__StringsKt.split$default((CharSequence) value, new String[]{";"}, false, 0, 6, (Object) null).iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            String str8 = (String) it.next();
                            if (StringsKt__StringsJVMKt.startsWith$default(str8, "filename=", false, 2, null)) {
                                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str8, new String[]{"="}, false, 0, 6, (Object) null);
                                if (listSplit$default.size() > 1) {
                                    strValueOf = (String) listSplit$default.get(1);
                                    if (strValueOf == null) {
                                        break;
                                    }
                                }
                            }
                        }
                        strValueOf = String.valueOf(System.currentTimeMillis());
                    } else {
                        strValueOf = String.valueOf(System.currentTimeMillis());
                    }
                    if (StringsKt__StringsKt.contains$default((CharSequence) strValueOf, (CharSequence) "../", false, 2, (Object) null)) {
                        if (!z) {
                            AppContextManager appContextManager2 = AppContextManager.INSTANCE;
                            DmtToast.makeNeutralToast(appContextManager2.getApplicationContext(), appContextManager2.getApplicationContext().getResources().getString(R.string.__res_0x7f112bac)).show();
                        }
                        errorCallback.invoke("文件名无效");
                        return null;
                    }
                    DownloadFileService.RealApi realApi3 = DownloadFileService.LIZ;
                    final Activity activity2 = activity;
                    final String str9 = str;
                    final String str10 = str2;
                    final String str11 = str3;
                    final boolean z3 = z2;
                    Function0<Unit> function0 = successCallback;
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    final ?? r2 = new InterfaceC1291160jax() { // from class: X.0jb4
                        @Override // X.InterfaceC1291160jax
                        public final void onProgress(int i) {
                            Task.call(new ACallableS56S0101000_27(i, objectRef, 2), Task.UI_THREAD_EXECUTOR);
                        }
                    };
                    Callable callable = new Callable() { // from class: X.0jb3
                        /* JADX WARN: Type inference failed for: r1v1, types: [T, android.app.Dialog, com.ss.android.ugc.aweme.shortvideo.view.AwemeCancelableProgressDialog] */
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            if (!z3) {
                                Ref.ObjectRef<AwemeCancelableProgressDialog> objectRef2 = objectRef;
                                Activity activity3 = activity2;
                                String str12 = str11;
                                if (str12 == null) {
                                    str12 = "";
                                }
                                ?? Show = AwemeCancelableProgressDialog.show(activity3, str12);
                                if (!Show.isShowing()) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(Show);
                                }
                                objectRef2.element = Show;
                                return null;
                            }
                            return null;
                        }
                    };
                    Executor executor = Task.UI_THREAD_EXECUTOR;
                    Task taskCall = Task.call(callable, executor);
                    final String str12 = strValueOf;
                    Continuation continuation = new Continuation() { // from class: X.0jay
                        @Override // bolts.Continuation
                        public final Object then(Task task) throws Throwable {
                            TypedInput body2;
                            DownloadFileService.RealApi realApi4 = DownloadFileService.LIZ;
                            Response responseRaw3 = ssResponseExecute.raw();
                            if (responseRaw3 != null) {
                                body2 = responseRaw3.getBody();
                            } else {
                                body2 = null;
                            }
                            DownloadFileService.LIZIZ(body2, str9, str10, str12, r2);
                            return null;
                        }
                    };
                    ExecutorService executorService = Task.BACKGROUND_EXECUTOR;
                    taskCall.continueWith(continuation, executorService).continueWith(new AContinuationS675S0100000_27(objectRef, 1), executor).continueWith((Continuation) new Continuation() { // from class: X.02fZ
                        @Override // bolts.Continuation
                        public final Object then(Task task) throws InterruptedException {
                            Thread.sleep(100L);
                            return null;
                        }
                    }, (Executor) executorService).continueWith(new AContinuationS311S0200000_27(objectRef, function0, 0), executor);
                    return null;
                }
                errorCallback.invoke("ResponseBody为空");
                return null;
            }
        });
    }
}
