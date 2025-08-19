package com.ss.android.ugc.aweme.commercialize.hybrid;

import X.C1542540q8P;
import X.C1554190qRC;
import X.C19818112Zc;
import X.InterfaceC1225490ht2;
import Y.ACListenerS4S1400000_2;
import android.app.Activity;
import android.app.AlertDialog;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.ad.hybrid.api.AdHybridServiceProvider;
import com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.landpage.IAdFeedbackService;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AdFeedbackServiceImpl implements IAdFeedbackService {
    public static volatile AdFeedbackServiceImpl LIZ;

    public static AdFeedbackServiceImpl LJIIIIZZ() {
        if (LIZ == null) {
            synchronized (AdFeedbackServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AdFeedbackServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdFeedbackService
    public final long LIZ() {
        return Keva.getRepo("ad_feedback_service_dialog_showtime").getLong("showtime", 0L);
    }

    public static IAdFeedbackService LJII() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdFeedbackService.class, false);
        if (serviceFromMap != null) {
            return (IAdFeedbackService) serviceFromMap;
        }
        return LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdFeedbackService
    public final void LIZIZ() {
        Keva repo = Keva.getRepo("ad_feedback_service_dialog_showtime");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        repo.storeLong("showtime", System.currentTimeMillis());
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdFeedbackService
    public final void LIZLLL() {
        Keva repo = Keva.getRepo("ad_feedback_service_dialog_showtime");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        repo.storeLong("notice_showtime", System.currentTimeMillis());
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdFeedbackService
    public final boolean LJ() {
        Keva repo = Keva.getRepo("ad_feedback_service_dialog_showtime");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        if (System.currentTimeMillis() - repo.getLong("showtime", 0L) > 86400000) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdFeedbackService
    public final boolean LJFF() {
        Keva repo = Keva.getRepo("ad_feedback_service_dialog_showtime");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        if (System.currentTimeMillis() - repo.getLong("notice_showtime", 0L) > 86400000) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdFeedbackService
    public final void LIZJ(Activity activity, Aweme aweme) {
        if (activity == null) {
            return;
        }
        LJIIIZ(activity, aweme, "landing_page");
        LJIIJ(aweme, "otherclick", "landing_page", "landing_page");
    }

    public final void LJIIIZ(Activity activity, final Aweme aweme, final String str) {
        if (aweme != null && (activity instanceof FragmentActivity) && activity != null) {
            InterfaceC1225490ht2 interfaceC1225490ht2 = new InterfaceC1225490ht2() { // from class: X.0quD
                @Override // X.InterfaceC1225490ht2
                public final JSONObject getInfo() throws JSONException {
                    long jLongValue;
                    String dislikeExtra;
                    String logExtra;
                    Long creativeId;
                    JSONObject jSONObject = new JSONObject();
                    Aweme aweme2 = aweme;
                    String str2 = str;
                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
                    if (awemeRawAdLIZIZ != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null) {
                        jLongValue = creativeId.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    jSONObject.put("creative_id", jLongValue);
                    String str3 = "";
                    if (awemeRawAdLIZIZ == null || (dislikeExtra = awemeRawAdLIZIZ.getDislikeExtra()) == null) {
                        dislikeExtra = "";
                    }
                    jSONObject.put("dislike_extra", dislikeExtra);
                    if (awemeRawAdLIZIZ != null && (logExtra = awemeRawAdLIZIZ.getLogExtra()) != null) {
                        str3 = logExtra;
                    }
                    jSONObject.put("log_extra", str3);
                    jSONObject.put("dislike_source", "landing_page");
                    jSONObject.put("feedback_type", 3);
                    jSONObject.put("interact_type", 0);
                    if (str2 == null) {
                        str2 = "default";
                    }
                    jSONObject.put("enter_method", str2);
                    jSONObject.put("dislike_ad_type", "aweme_video");
                    jSONObject.put("tag", "landing_ad");
                    return jSONObject;
                }
            };
            C1554190qRC c1554190qRC = new C1554190qRC(activity);
            c1554190qRC.LIZIZ = "aweme://lynxview/?channel=fe_ad_lynx_feedback_fg&bundle=src/template.js&dynamic=1";
            ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
            contextProviderFactory.registerHolder(InterfaceC1225490ht2.class, interfaceC1225490ht2);
            c1554190qRC.LJFF = contextProviderFactory;
            c1554190qRC.LJI = new IBridgeMethodProvider() { // from class: X.0ht3
                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider
                public final List<IBridgeMethod> createBridges(ContextProviderFactory providerFactory) {
                    Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                    return CollectionsKt__CollectionsJVMKt.listOf(new C1225480ht1(providerFactory));
                }
            };
            c1554190qRC.LIZLLL = "lp_feedback";
            IAdHybridService iAdHybridServiceLIZ = AdHybridServiceProvider.LIZ();
            if (iAdHybridServiceLIZ != null && iAdHybridServiceLIZ.getDepend() != null) {
                c1554190qRC.LJIIIIZZ = new C1542540q8P();
            }
            IAdContainerService iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ();
            if (iAdContainerServiceLIZIZ != null) {
                iAdContainerServiceLIZIZ.LJIJJLI(c1554190qRC);
            }
            LIZIZ();
        }
    }

    public static void LJIIJ(Aweme aweme, String str, String str2, String str3) {
        AwemeRawAd awemeRawAdLIZIZ;
        String logExtra = null;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("landing_ad", awemeRawAdLIZIZ, str, null);
        c19818112ZcLJ.LIZLLL(str3, "enter_from");
        c19818112ZcLJ.LIZLLL(str2, "refer");
        if (awemeRawAdLIZIZ != null) {
            logExtra = awemeRawAdLIZIZ.getLogExtra();
        }
        c19818112ZcLJ.LIZLLL(logExtra, "log_extra");
        c19818112ZcLJ.LIZLLL("umeng", "category");
        c19818112ZcLJ.LIZJ(str3, "enter_from");
        c19818112ZcLJ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdFeedbackService
    public final void LJI(Activity activity, Aweme aweme, Runnable runnable, String str) {
        LJIIJ(aweme, "othershow", "survey_popup", str);
        AlertDialog alertDialogCreate = new AlertDialog.Builder(activity).create();
        View viewInflate = View.inflate(activity, R.layout.__res_0x7f0d1171, null);
        alertDialogCreate.setView(viewInflate);
        alertDialogCreate.setCancelable(false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ilg);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS4S1400000_2(this, aweme, alertDialogCreate, runnable, str, 1));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ime);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS4S1400000_2(this, activity, aweme, alertDialogCreate, str, 2));
        }
        LIZIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(alertDialogCreate);
    }
}
