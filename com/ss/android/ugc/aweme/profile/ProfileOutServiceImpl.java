package com.ss.android.ugc.aweme.profile;

import O.O;
import X.C0E5G;
import X.C0GBV;
import X.C0W0E;
import X.C108C;
import X.C10GE;
import X.C10GF;
import X.C10GH;
import X.C10GO;
import X.C10GZ;
import X.C10IC;
import X.C10J3;
import X.C10JW;
import X.C10OX;
import X.C10WS;
import X.C10WV;
import X.C10WW;
import X.C10X2;
import X.C1326520kVz;
import X.C1341180ktd;
import X.C19252810Dr;
import X.C19253310Dw;
import X.C19253410Dx;
import X.C19269510Kc;
import X.C194969119o;
import X.C19512111Fk;
import X.C19574811bT;
import X.C19Q8;
import X.C21635419f3;
import X.C2262291DZw;
import X.C5693023s;
import X.C853980XVh;
import X.C855730Xaq;
import X.InterfaceC1340080krr;
import X.InterfaceC1340780ksz;
import X.InterfaceC19398010o3;
import X.InterfaceC2252091Cya;
import X.InterfaceC414170G5s;
import X.InterfaceC809000Vhf;
import X.InterfaceC819940VzJ;
import X.InterfaceC821610W4u;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.favorites.api.FavoritesFolderApi;
import com.ss.android.ugc.aweme.favorites.folder.FavoritesExternalKt;
import com.ss.android.ugc.aweme.favorites.folder.misc.FavoritesActionProxy;
import com.ss.android.ugc.aweme.favorites.folder.step.StepChooseFavorites;
import com.ss.android.ugc.aweme.favorites.folder.step.StepQuickChooseCollectByLongPress;
import com.ss.android.ugc.aweme.favorites.ui.CollectPrivacyStatusManageFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.LongTouchListener;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.metrics.MobClickHelperV3$TrickEvent;
import com.ss.android.ugc.aweme.profile.api.ICollectOpenChildTabStatusHelper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.presenter.IUserPresenter;
import com.ss.android.ugc.aweme.profile.presenter.UserPresenter;
import com.ss.android.ugc.aweme.profile.tab.mention.MentionTabKevaUtil;
import com.ss.android.ugc.aweme.profile.ui.DynamicActivity;
import com.ss.android.ugc.aweme.profile.ui.ProfileBlockPeopleFragment;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.setting.ui.BlackListActivity;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.BottomToolBar;
import io.reactivex.Observable;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ProfileOutServiceImpl implements IProfileOutService {
    public static String LIZ;
    public static volatile ProfileOutServiceImpl LIZIZ;

    public static ProfileOutServiceImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (ProfileOutServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ProfileOutServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final String LJIJI() {
        return "aweme://webview/?url=https%3A%2F%2Fapi.amemv.com%2Finsights%2Felite%2Fenterprise-service-center%2Findex.html%3Fhide_nav_bar%3D1%26allow_lmb%3D1%26container_bgcolor%3Dffffff%26status_font_dark%3D1";
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final InterfaceC414170G5s LIZJ() {
        return PushSettingManager.a;
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final C0GBV LJIILIIL() {
        return new C0GBV() { // from class: X.10J2
            @Override // X.C0GBV
            public final void LIZIZ() {
                ((C10J5) C19Q8.LIZ(AppContextManager.INSTANCE.getApplicationContext(), C10J5.class)).LIZ();
            }

            @Override // X.C0GBV
            public final void LIZ(FragmentActivity fragmentActivity) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(fragmentActivity, new Intent(fragmentActivity, (Class<?>) DynamicActivity.class));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final C10GZ LJIILJJIL() {
        return C853980XVh.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final InterfaceC821610W4u LJIILL() {
        return new InterfaceC821610W4u() { // from class: X.0FsI
            public static List<String> LIZIZ;

            @Override // X.InterfaceC821610W4u
            public final void LIZIZ(List<String> closeList) {
                Intrinsics.checkNotNullParameter(closeList, "closeList");
                LIZIZ = closeList;
            }

            @Override // X.InterfaceC821610W4u
            public final boolean LIZ(String componentTag) {
                Intrinsics.checkNotNullParameter(componentTag, "componentTag");
                List<String> list = LIZIZ;
                if (list != null && list.contains(componentTag)) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC821610W4u
            public final boolean LIZJ(Aweme aweme, String componentTag, String scene) {
                String replaceComponentId;
                BottomToolBar bottomToolbarInfo;
                Intrinsics.checkNotNullParameter(componentTag, "componentTag");
                Intrinsics.checkNotNullParameter(scene, "scene");
                if (aweme == null || (bottomToolbarInfo = aweme.getBottomToolbarInfo()) == null || (replaceComponentId = bottomToolbarInfo.getReplaceComponentId()) == null) {
                    replaceComponentId = "";
                }
                if (Intrinsics.areEqual(scene, "personal_homepage")) {
                    if (LIZ(componentTag) || Intrinsics.areEqual(componentTag, replaceComponentId)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final ICollectOpenChildTabStatusHelper LJIJJ() {
        return C19269510Kc.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final InterfaceC819940VzJ LJIJJLI() {
        return new InterfaceC819940VzJ() { // from class: X.0VzK
            @Override // X.InterfaceC819940VzJ
            public final void LIZ() {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "privacy_setting");
                eventMapBuilderNewBuilder.appendParam("previous_page", "settings_page");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_mention_tab_privacy", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab.mention.MentionMobUtil", "com.ss.android.ugc.aweme.profile.tab.mention.MentionMobUtil", "mobEnterMentionPrivacy", "()V", "0");
            }

            @Override // X.InterfaceC819940VzJ
            public final void LIZIZ(String fromStatus, String toStatus) {
                Intrinsics.checkNotNullParameter(fromStatus, "fromStatus");
                Intrinsics.checkNotNullParameter(toStatus, "toStatus");
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "privacy_setting");
                eventMapBuilderNewBuilder.appendParam("from_status", fromStatus);
                eventMapBuilderNewBuilder.appendParam("to_status", toStatus);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("mention_tab_privacy_button_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab.mention.MentionMobUtil", "com.ss.android.ugc.aweme.profile.tab.mention.MentionMobUtil", "mobMentionTabPrivacyChange", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final InterfaceC809000Vhf LJIL() {
        return new InterfaceC809000Vhf() { // from class: X.08fc
            @Override // X.InterfaceC809000Vhf
            public final void LIZ(Context context, String from, String str) {
                Intrinsics.checkNotNullParameter(from, "from");
                if (context != null) {
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//webview");
                    new StringBuilder();
                    smartRouteBuildRoute.withParam("url", O.C(C242900q0.LIZ, from));
                    smartRouteBuildRoute.withParam("hide_nav_bar", true);
                    smartRouteBuildRoute.open();
                    MobClick mobClickObtain = MobClick.obtain();
                    mobClickObtain.setEventName("enter_certification");
                    mobClickObtain.setLabelName("official_certification");
                    EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
                    eventJsonBuilder.addValuePair("enter_from", from);
                    mobClickObtain.setJsonObject(eventJsonBuilder.build());
                    MobClickHelper.onEvent(mobClickObtain);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("previous_page", from);
                    eventMapBuilderNewBuilder.appendParam("enter_method", "click_apply_entrance");
                    eventMapBuilderNewBuilder.appendParam("to_user_id", str);
                    eventMapBuilderNewBuilder.appendParam("enter_from_merge", "personal_homepage");
                    eventMapBuilderNewBuilder.appendParam("cid", "");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_office_certification", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.util.PersonalAuthUtil", "com.ss.android.ugc.aweme.profile.util.PersonalAuthUtil", "jumpPersonalAuth", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final C0W0E LJJ() {
        return MentionTabKevaUtil.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final InterfaceC19398010o3 LJJIIJ() {
        return C21635419f3.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final String LJJIL() {
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final InterfaceC1340080krr LJJIZ() {
        return C10OX.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final InterfaceC2252091Cya LJIIIIZZ() {
        return new InterfaceC2252091Cya() { // from class: X.10T3
            public final Keva LIZ = Keva.getRepo("keva_repo_profile_component");

            @Override // X.InterfaceC2252091Cya
            public final void LIZIZ(CommonItemView dynamicCoverItem) {
                Intrinsics.checkNotNullParameter(dynamicCoverItem, "dynamicCoverItem");
                dynamicCoverItem.setChecked(this.LIZ.getBoolean(C08RA.LIZ("dynamic_cover_consumer_show_dynamic_cover"), false));
            }

            @Override // X.InterfaceC2252091Cya
            public final void LIZ(CommonItemView dynamicCoverItem) {
                String str;
                String str2;
                Intrinsics.checkNotNullParameter(dynamicCoverItem, "dynamicCoverItem");
                dynamicCoverItem.setChecked(!dynamicCoverItem.LJIIIZ());
                MobClickHelperV3$TrickEvent mobClickHelperV3$TrickEvent = new MobClickHelperV3$TrickEvent("click_animated_thumbnail");
                C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                mobClickHelperV3$TrickEvent.LJ("previous_page", "general_settings", c8398039t);
                if (dynamicCoverItem.LJIIIZ()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                mobClickHelperV3$TrickEvent.LJ("status", str, c8398039t);
                mobClickHelperV3$TrickEvent.post();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                if (dynamicCoverItem.LJIIIZ()) {
                    str2 = "on";
                } else {
                    str2 = "off";
                }
                eventMapBuilderNewBuilder.appendParam("label", str2);
                TrackerAttributionWrapper.LIZJ("dynamic_cover", "com.ss.android.ugc.aweme.profile.ui.DynamicCoverPresenter", "com.ss.android.ugc.aweme.profile.ui.DynamicCoverPresenter", "clickDynamicCover", "(Lcom/bytedance/ies/dmt/ui/common/views/CommonItemView;)V", "0", eventMapBuilderNewBuilder.builder());
                EventBusWrapper.post(new C10T4(!dynamicCoverItem.LJIIIZ() ? 1 : 0));
                this.LIZ.storeBoolean(C08RA.LIZ("dynamic_cover_consumer_show_dynamic_cover"), dynamicCoverItem.LJIIIZ());
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final void LJIIIZ() {
        C5693023s.LIZ.LIZIZ(3);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final IUserPresenter LJJIII() {
        return new UserPresenter(6);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final Fragment LJJIIJZLJL() {
        return new C1326520kVz();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final C108C LJJIJIL() {
        return new C19574811bT();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final Fragment LJJIJLIJ() {
        return new CollectPrivacyStatusManageFragment();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final Fragment LJJII() {
        C2262291DZw c2262291DZw = new C2262291DZw();
        c2262291DZw.f4741t = true;
        return c2262291DZw;
    }

    public static IProfileOutService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IProfileOutService.class, false);
        if (serviceFromMap != null) {
            return (IProfileOutService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final Boolean LIZLLL() {
        C855730Xaq c855730Xaq = C855730Xaq.LIZJ;
        if (!c855730Xaq.LIZ.contains(c855730Xaq.LIZJ())) {
            return null;
        }
        return Boolean.valueOf(c855730Xaq.LIZ.getBoolean(c855730Xaq.LIZJ(), true));
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final void LJIIL() {
        StepQuickChooseCollectByLongPress.LJFF.getClass();
        C10GO c10go = StepQuickChooseCollectByLongPress.LJIIIZ;
        if (c10go != null) {
            c10go.LIZ();
        }
        C10GO c10go2 = StepQuickChooseCollectByLongPress.LJIIIZ;
        if (c10go2 != null) {
            c10go2.dismiss();
        }
        StepQuickChooseCollectByLongPress.LJIIIZ = null;
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final boolean LJ() {
        PushSettings pushSettings;
        if (!C194969119o.LIZIZ.LIZ() || !C19512111Fk.LIZIZ.showProfileVisitorSwitch(AccountProxyService.userService().getCurUser(), false) || ((pushSettings = PushSettingManager.b) != null && pushSettings.LLLLZLL() == 1)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final void LJJIJ(String str) {
        LIZ = str;
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final int LJIILLIIL(float f) {
        return PandaViewUtils.LJIIL(f);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final void LJJIJIIJI(Boolean bool) {
        C855730Xaq.LIZJ.LJFF(bool);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final RecyclerView.ItemDecoration LJJIJL(int i) {
        return new C0E5G(i);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final void LJII(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C10JW.LIZIZ(msg);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final void LJIIJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C10JW.LIZ(msg);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final ViewStub LJJI(View view) {
        if (view != null) {
            return (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uwf);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final void LJJIJIIJIL(Function0<Unit> successAction) {
        Intrinsics.checkNotNullParameter(successAction, "successAction");
        FavoritesActionProxy.LIZIZ(successAction);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final Integer LJJIIZ(Throwable th) {
        if (th != null) {
            C19253410Dx.LIZ.getClass();
            return Integer.valueOf(C19253410Dx.LIZIZ(th));
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final void LJJJI(Context context) {
        C10J3 c10j3;
        if (context != null && (c10j3 = (C10J3) C19Q8.LIZ(context, C10J3.class)) != null && c10j3.LIZJ() && AccountProxyService.userService().isLogin()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("status", 0);
            eventMapBuilderNewBuilder.appendParam("enter_method", "auto");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("account_list_unfold", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ProfileOutServiceImpl", "com.ss.android.ugc.aweme.profile.ProfileOutServiceImpl", "mobFirstOpenSlideSettingForMultiAccount", "(Landroid/content/Context;)V", "0");
            c10j3.LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final void LJJIFFI(C1341180ktd bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        C10IC c10ic = C10IC.LJFF;
        FavoritesExternalKt.LIZ(c10ic, null, null, AFLambdaS336S0000000_38.get$arr$(496), AFLambdaS336S0000000_38.get$arr$(497));
        C10GE c10ge = C19253310Dw.LIZ;
        C10GE c10geLIZ = C10GF.LIZ();
        StepChooseFavorites stepChooseFavorites = StepChooseFavorites.LJFF;
        Function0<Unit> function0 = bean.LIZ;
        stepChooseFavorites.getClass();
        StepChooseFavorites.LJIIIZ = function0;
        FavoritesExternalKt.LIZ(stepChooseFavorites, new ALambdaS869S0100000_38(c10ic, 524), null, new ALambdaS563S0200000_38(bean, c10ic, 67), new ALambdaS553S0200000_28(bean, c10ic, 67));
        c10geLIZ.LIZ = stepChooseFavorites;
        Bundle bundle = new Bundle();
        CrashlyticsWrapper.log("QuickPopupWindow", "#invokeChooseFoldersDialogWhenClick, set from_collect_folder");
        bundle.putBoolean("from_collect_folder", true);
        c10geLIZ.LJIIZILJ = bundle;
        String str = bean.LJI;
        if (str.length() == 0) {
            str = LiveAudienceAvatarConfig.DEFAULT;
        }
        List<? extends Aweme> listListOf = CollectionsKt__CollectionsJVMKt.listOf(bean.LIZIZ);
        Intrinsics.checkNotNullParameter(listListOf, "<set-?>");
        c10geLIZ.LJ = listListOf;
        String aid = bean.LIZIZ.getAid();
        if (aid == null) {
            aid = "";
        }
        c10geLIZ.LIZ(CollectionsKt__CollectionsJVMKt.listOf(aid));
        String str2 = bean.LIZJ;
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        c10geLIZ.LIZIZ = str2;
        String str3 = bean.LIZLLL;
        Intrinsics.checkNotNullParameter(str3, "<set-?>");
        c10geLIZ.LIZJ = str3;
        c10geLIZ.LJJ = bean.LJII;
        c10geLIZ.LJIL = bean.LJIIIIZZ;
        c10geLIZ.LJIJI = str;
        c10geLIZ.LJJI = bean.LJIIIZ;
        C19253310Dw.LIZ = c10geLIZ;
        c10geLIZ.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final Observable LJFF(int i, long j, long j2) {
        return FavoritesFolderApi.LIZLLL(i, j, j2);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final boolean LJIJ(String aid, String authordId, String enterFrom, boolean z) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(authordId, "authordId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return FavoritesActionProxy.LIZJ(aid, authordId, enterFrom, z);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final void LJI(WeakHandler.IHandler weakHandler, User user, String str, Activity activity) {
        Intrinsics.checkNotNullParameter(weakHandler, "weakHandler");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(activity, "activity");
        ProfileBlockPeopleFragment profileBlockPeopleFragment = new ProfileBlockPeopleFragment();
        profileBlockPeopleFragment.setWeakHandlerListener(weakHandler);
        Bundle bundle = new Bundle();
        bundle.putSerializable("user", user);
        bundle.putString("enter_from", str);
        if (user.getUserNotShow() != 1) {
            bundle.putBoolean("is_show_block_it_see_me_view", false);
        } else {
            bundle.putBoolean("is_show_block_it_see_me_view", true);
        }
        profileBlockPeopleFragment.setArguments(bundle);
        try {
            profileBlockPeopleFragment.show(((FragmentActivity) activity).getSupportFragmentManager(), "ProfileBlockPeopleFragment");
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pro145", "sproblpeofr", "java/lang/IllegalStateException", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final void LJJIIZI(Aweme aweme, String enterFrom, View view, LongTouchListener touchListener) {
        final boolean z;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(touchListener, "touchListener");
        final C10IC c10ic = C10IC.LJFF;
        FavoritesExternalKt.LIZ(c10ic, null, null, AFLambdaS336S0000000_38.get$arr$(498), AFLambdaS336S0000000_38.get$arr$(499));
        if (aweme.getCollectStatus() == 1) {
            z = true;
        } else {
            z = false;
        }
        C10GE c10ge = C19253310Dw.LIZ;
        C10GE c10geLIZ = C10GF.LIZ();
        StepQuickChooseCollectByLongPress stepQuickChooseCollectByLongPress = StepQuickChooseCollectByLongPress.LJFF;
        stepQuickChooseCollectByLongPress.getClass();
        StepQuickChooseCollectByLongPress.LJI = new WeakReference<>(view);
        StepQuickChooseCollectByLongPress.LJII = touchListener;
        FavoritesExternalKt.LIZ(stepQuickChooseCollectByLongPress, new ALambdaS563S0200000_38(this, c10ic, 68), null, null, new Function0<Object>() { // from class: com.ss.android.ugc.aweme.profile.ProfileOutServiceImpl$invokeLongPressFavoritesFoldersV2$1$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                if (z) {
                    return null;
                }
                ProfileOutServiceImpl profileOutServiceImpl = this;
                C10GH c10gh = c10ic;
                profileOutServiceImpl.getClass();
                return c10gh;
            }
        });
        c10geLIZ.LIZ = stepQuickChooseCollectByLongPress;
        Bundle bundle = new Bundle();
        CrashlyticsWrapper.log("QuickPopupWindow", "#invokeLongPressFavoritesFoldersV2, set is_from_long_press");
        bundle.putBoolean("from_long_press", true);
        c10geLIZ.LJIIZILJ = bundle;
        List<? extends Aweme> listListOf = CollectionsKt__CollectionsJVMKt.listOf(aweme);
        Intrinsics.checkNotNullParameter(listListOf, "<set-?>");
        c10geLIZ.LJ = listListOf;
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        c10geLIZ.LIZ(CollectionsKt__CollectionsJVMKt.listOf(aid));
        c10geLIZ.LIZIZ = enterFrom;
        c10geLIZ.LIZJ = enterFrom;
        c10geLIZ.LJIJI = "long_press_button";
        C19253310Dw.LIZ = c10geLIZ;
        c10geLIZ.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final Observable<C19252810Dr> LJIIZILJ(int i, long j, Long l, Long l2, String str) {
        return FavoritesFolderApi.LIZJ(i, j, l, l2, str, null, null, 96);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final void LJIIJJI(BlackListActivity blackListActivity, User user, WeakHandler weakHandler, C10WV c10wv, C10WW c10ww, C10WS c10ws) {
        new C10X2();
        C10X2.LIZIZ(blackListActivity, user, weakHandler, c10wv, c10ww, c10ws);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileOutService
    public final boolean LJJJ(int i, int i2, Aweme aweme, String aid, String enterFrom, boolean z, String str, InterfaceC1340780ksz interfaceC1340780ksz, Bundle bundle) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return FavoritesActionProxy.LIZLLL(aweme, aid, enterFrom, z, str, interfaceC1340780ksz, bundle);
    }
}
