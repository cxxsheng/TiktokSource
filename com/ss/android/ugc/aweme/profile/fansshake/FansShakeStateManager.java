package com.ss.android.ugc.aweme.profile.fansshake;

import X.AbstractC194967119m;
import X.C1299450joK;
import X.C19290610Sf;
import X.InterfaceC194968119n;
import X.InterfaceC946940adl;
import android.content.Context;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.urge.IExternalGiftService;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ProfileUrgeLiveExperiment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.settings.LiveUrgeGiftConfigSetting;
import com.ss.android.ugc.aweme.services.RetrofitService;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class FansShakeStateManager {
    public static final FansUrgeApi LJIIJ = (FansUrgeApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(FansUrgeApi.class);
    public String LIZ = "";
    public String LIZIZ = "";
    public boolean LIZJ;
    public boolean LIZLLL;
    public JSONObject LJ;
    public C19290610Sf LJFF;
    public final Context LJI;
    public User LJII;
    public final InterfaceC194968119n LJIIIIZZ;
    public AbstractC194967119m LJIIIZ;

    public final String LIZ() {
        AbstractC194967119m abstractC194967119m = this.LJIIIZ;
        if (abstractC194967119m == null) {
            return "";
        }
        int i = abstractC194967119m.LIZ;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return "";
                    }
                    return "wish";
                }
                return "check";
            }
            return "author_no_urge";
        }
        return "author_has_urge";
    }

    public final String LIZIZ() {
        int i;
        if (this.LJII.getGender() == 1) {
            i = R.string.__res_0x7f112f27;
        } else if (this.LJII.getGender() == 2) {
            i = R.string.__res_0x7f112f26;
        } else {
            i = R.string.__res_0x7f112f25;
        }
        return this.LJI.getResources().getString(i);
    }

    public final void LJFF() {
        int urgeUnreadCount;
        String str;
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null && curUser.getUrgeDetail() != null) {
            urgeUnreadCount = (int) curUser.getUrgeDetail().getUrgeUnreadCount();
            curUser.getUrgeDetail().setUrgeUnreadCount(0L);
        } else {
            urgeUnreadCount = 0;
        }
        if (ProfileUrgeLiveExperiment.LIZ()) {
            str = "//notification_urge_v2";
        } else {
            str = "//notification_urge";
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.LJI, str);
        smartRouteBuildRoute.withParam("from_where", 21);
        smartRouteBuildRoute.withParam("unRead_message_count", urgeUnreadCount);
        smartRouteBuildRoute.withParam("enter_from", "personal_homepage");
        smartRouteBuildRoute.open();
    }

    public final void LIZLLL(boolean z) {
        String str;
        if (this.LJII == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("author_id", this.LJII.getUid());
        if (z) {
            str = "urge_success";
        } else {
            str = "have_urged";
        }
        eventMapBuilderNewBuilder.appendParam("toast_content", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("update_urge_toast", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.fansshake.FansShakeStateManager", "com.ss.android.ugc.aweme.profile.fansshake.FansShakeStateManager", "logUrgeToast", "(Z)V", "0");
    }

    public final void LJ(boolean z) {
        FragmentManager childFragmentManager;
        ILiveService liveService;
        IExternalGiftService externalGiftService;
        if (this.LJII != null && (childFragmentManager = this.LJIIIIZZ.getChildFragmentManager()) != null && (liveService = TTLiveService.getLiveService()) != null && (externalGiftService = liveService.getExternalGiftService()) != null) {
            InterfaceC946940adl interfaceC946940adlCreateLynxUrgeGiftPanel = externalGiftService.createLynxUrgeGiftPanel(this.LJI, ((C1299450joK) LiveUrgeGiftConfigSetting.LIZIZ.getValue()).LIZ());
            if (z) {
                interfaceC946940adlCreateLynxUrgeGiftPanel.setTitle(this.LJI.getString(R.string.__res_0x7f112f1f));
            } else {
                interfaceC946940adlCreateLynxUrgeGiftPanel.setTitle(this.LJI.getString(R.string.__res_0x7f112f20));
            }
            interfaceC946940adlCreateLynxUrgeGiftPanel.setUserId(AccountProxyService.userService().getCurUserId());
            interfaceC946940adlCreateLynxUrgeGiftPanel.setToUserId(this.LJII.getUid());
            interfaceC946940adlCreateLynxUrgeGiftPanel.setToUserSecId(this.LJII.getSecUid());
            interfaceC946940adlCreateLynxUrgeGiftPanel.setIsRewarded(z);
            interfaceC946940adlCreateLynxUrgeGiftPanel.asFragment().show(childFragmentManager, "UrgeGiftPanel");
        }
    }

    public FansShakeStateManager(Context context, InterfaceC194968119n interfaceC194968119n) {
        this.LJIIIIZZ = interfaceC194968119n;
        this.LJI = context;
    }

    public final void LIZJ(Boolean bool, String str) {
        String str2;
        if (this.LJII == null) {
            return;
        }
        AccountProxyService.userService().getCurUserId();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (bool.booleanValue()) {
            str2 = "personal_homepage";
        } else {
            str2 = "others_homepage";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam("author_id", this.LJII.getUid());
        eventMapBuilderNewBuilder.appendParam("button_status", LIZ());
        eventMapBuilderNewBuilder.appendParam("is_self", bool.booleanValue() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("user_id", AccountProxyService.userService().getCurUserId());
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.fansshake.FansShakeStateManager", "com.ss.android.ugc.aweme.profile.fansshake.FansShakeStateManager", "logUrgeStatus", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "0");
    }
}
