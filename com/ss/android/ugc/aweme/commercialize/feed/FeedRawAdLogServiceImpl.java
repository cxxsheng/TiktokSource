package com.ss.android.ugc.aweme.commercialize.feed;

import X.AnonymousClass1980;
import X.C146D;
import X.C1672940tWj;
import X.C196A;
import X.C19810812Wh;
import X.C19810912Wi;
import X.C19818112Zc;
import X.C21403418ij;
import X.C215245195k;
import X.C215293197g;
import X.C877410YNk;
import X.C930390aD4;
import X.CallableC951830ale;
import Y.ACallableS16S0210000_44;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class FeedRawAdLogServiceImpl implements IFeedRawAdLogService {
    public static volatile FeedRawAdLogServiceImpl LIZ;

    public static FeedRawAdLogServiceImpl LJLLILLLL() {
        if (LIZ == null) {
            synchronized (FeedRawAdLogServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FeedRawAdLogServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IFeedRawAdLogService LJLLI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedRawAdLogService.class, false);
        if (serviceFromMap != null) {
            return (IFeedRawAdLogService) serviceFromMap;
        }
        return LJLLILLLL();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final Map<String, String> LJLJJI(Map<String, ? extends Object> map) {
        return AnonymousClass1980.LJIIIZ(map);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final long LJLL(AwemeRawAd awemeRawAd) {
        return AnonymousClass1980.LJIJI(awemeRawAd);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJJJ(Aweme aweme) {
        AdLogService.LJI().LJ("homepage_ad", AwemeRawAdExtensions.LIZIZ(aweme), "click_call_dy", null).LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJLIIIJL(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        iAdLogServiceLJI.LJ("homepage_ad", awemeRawAdLIZIZ, "click_shopwindow", null).LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJ(Aweme aweme) {
        User author;
        String uid = null;
        C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ(aweme), "otherclick", null);
        c19818112ZcLJ.LJII("share_sign");
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            uid = author.getUid();
        }
        c19818112ZcLJ.LIZJ(uid, "author_id");
        c19818112ZcLJ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJII(Aweme aweme) {
        if (aweme != null && aweme.isAd()) {
            C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ(aweme), "ad_download_failed", null);
            c19818112ZcLJ.LJII("button");
            c19818112ZcLJ.LJIIIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJLIIIJ(Aweme aweme) {
        C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ(aweme), "otherclick", null);
        c19818112ZcLJ.LJII("comment_sign");
        c19818112ZcLJ.LIZJ(Long.valueOf(C877410YNk.LIZJ(aweme)), "comment_count");
        c19818112ZcLJ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJLJI(Aweme aweme) throws JSONException {
        JSONObject jSONObjectLJIIL = AnonymousClass1980.LJIIL(AppContextManager.INSTANCE.getApplicationContext(), aweme);
        if (!TextUtils.isEmpty(null)) {
            try {
                jSONObjectLJIIL.put("refer", (Object) null);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "laduni5pl", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        AnonymousClass1980 anonymousClass1980 = AnonymousClass1980.LIZ;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        anonymousClass1980.getClass();
        AnonymousClass1980.LJJLJ(applicationContext, "draw_ad", "uniplay", aweme, jSONObjectLJIIL);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJI(Aweme aweme) {
        boolean z;
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getProfileReplaceLabel() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("homepage_ad", AwemeRawAdExtensions.LIZIZ(aweme), "click_website", null);
            c19818112ZcLJ.LIZJ(1, "profile_replace_label");
            c19818112ZcLJ.LJIIIZ();
            return;
        }
        AdLogService.LJI().LJ("homepage_ad", AwemeRawAdExtensions.LIZIZ(aweme), "click_website", null).LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJLJJLL(Aweme aweme) {
        boolean z;
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getProfileReplaceLabel() == 2) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("homepage_ad", AwemeRawAdExtensions.LIZIZ(aweme), "click_download", null);
            c19818112ZcLJ.LIZJ(2, "profile_replace_label");
            c19818112ZcLJ.LJIIIZ();
            return;
        }
        AdLogService.LJI().LJ("homepage_ad", AwemeRawAdExtensions.LIZIZ(aweme), "click_download", null).LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJIJJLI(Context context, Aweme aweme) {
        AnonymousClass1980.LJJJLZIJ(context, aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJIL(Context context, Aweme aweme) {
        AnonymousClass1980.LJJIJLIJ(context, aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJIJ(Context context, Aweme aweme) {
        AnonymousClass1980.LJJJJ(context, aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJJLIIL(Context context, Aweme aweme) {
        AnonymousClass1980.LJJIL(context, aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final JSONObject LIZ(Context context, Aweme aweme) {
        return AnonymousClass1980.LJIIL(context, aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJIIJJI(Context context, AwemeRawAd awemeRawAd) {
        AnonymousClass1980.LJJJJJ(context, awemeRawAd, "ads4ads_cta_button");
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJIL(Context context, Aweme aweme) {
        AnonymousClass1980.LJJLIIIJLJLI(context, aweme, "draw_ad", "");
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJLIIIJJI(FragmentActivity fragmentActivity, Aweme aweme) {
        AnonymousClass1980.LJJLIIIJILLIZJL(fragmentActivity, aweme, "button");
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJLIIJ(Context context, Aweme aweme) {
        AnonymousClass1980.LJJJJZI(context, aweme, null);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJLJLJ(Context context, Aweme aweme) {
        AnonymousClass1980.LJJJJI(context, aweme, null);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJIIIIZZ(FragmentActivity fragmentActivity, Aweme aweme) {
        AnonymousClass1980 anonymousClass1980 = AnonymousClass1980.LIZ;
        JSONObject jSONObjectLJIIL = AnonymousClass1980.LJIIL(fragmentActivity, aweme);
        anonymousClass1980.getClass();
        AnonymousClass1980.LJJLL(fragmentActivity, aweme, "click_redpacket", jSONObjectLJIIL);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJIIIZ(FragmentActivity fragmentActivity, Aweme aweme) {
        AnonymousClass1980 anonymousClass1980 = AnonymousClass1980.LIZ;
        JSONObject jSONObjectLJIIL = AnonymousClass1980.LJIIL(fragmentActivity, aweme);
        anonymousClass1980.getClass();
        AnonymousClass1980.LJJLL(fragmentActivity, aweme, "click_button", jSONObjectLJIIL);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJIILIIL(Context context, Aweme aweme) {
        AnonymousClass1980 anonymousClass1980 = AnonymousClass1980.LIZ;
        JSONObject jSONObjectLJIIL = AnonymousClass1980.LJIIL(context, aweme);
        anonymousClass1980.getClass();
        AnonymousClass1980.LJJLIL(context, aweme, "form_show", jSONObjectLJIIL);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJIJ(FragmentActivity fragmentActivity, Aweme aweme) {
        AnonymousClass1980 anonymousClass1980 = AnonymousClass1980.LIZ;
        JSONObject jSONObjectLJIIL = AnonymousClass1980.LJIIL(fragmentActivity, aweme);
        anonymousClass1980.getClass();
        AnonymousClass1980.LJJLL(fragmentActivity, aweme, "click_coupon", jSONObjectLJIIL);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJIJI(Context context, Aweme aweme) {
        AnonymousClass1980.onRawAdEvent(context, "ad_click", aweme, AnonymousClass1980.LJIIL(context, aweme));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJIIZ(Context context, Aweme aweme) {
        AnonymousClass1980.onRawAdEvent(context, "othershow", aweme, AnonymousClass1980.LJIILIIL(context, aweme, "sticker"));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJJI(Context context, Aweme aweme) {
        AnonymousClass1980.onRawAdEvent(context, "otherclick", aweme, AnonymousClass1980.LJIILIIL(context, aweme, "sticker"));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJJIL(Context context, Aweme aweme) {
        AnonymousClass1980 anonymousClass1980 = AnonymousClass1980.LIZ;
        JSONObject jSONObjectLJIIL = AnonymousClass1980.LJIIL(context, aweme);
        anonymousClass1980.getClass();
        AnonymousClass1980.LJJLL(context, aweme, "homepagelink_click", jSONObjectLJIIL);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJJJI(FragmentActivity fragmentActivity, Aweme aweme) {
        AnonymousClass1980 anonymousClass1980 = AnonymousClass1980.LIZ;
        JSONObject jSONObjectLJIIL = AnonymousClass1980.LJIIL(fragmentActivity, aweme);
        anonymousClass1980.getClass();
        AnonymousClass1980.LJJLL(fragmentActivity, aweme, "ad_click", jSONObjectLJIIL);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJJJIZL(FragmentActivity fragmentActivity, Aweme aweme) {
        AnonymousClass1980 anonymousClass1980 = AnonymousClass1980.LIZ;
        JSONObject jSONObjectLJIIL = AnonymousClass1980.LJIIL(fragmentActivity, aweme);
        anonymousClass1980.getClass();
        AnonymousClass1980.LJJLL(fragmentActivity, aweme, "click_form", jSONObjectLJIIL);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJJLL(Context context, Aweme aweme) {
        AnonymousClass1980.onRawAdEvent(context, "challenge_click", aweme, AnonymousClass1980.LJIIL(context, aweme));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJLJLI(Context context, Aweme aweme) {
        AnonymousClass1980 anonymousClass1980 = AnonymousClass1980.LIZ;
        JSONObject jSONObjectLJIIL = AnonymousClass1980.LJIIL(context, aweme);
        anonymousClass1980.getClass();
        AnonymousClass1980.LJJLJLI(context, aweme, "click_cancel", jSONObjectLJIIL);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJZ(Context context, Aweme aweme) {
        AnonymousClass1980 anonymousClass1980 = AnonymousClass1980.LIZ;
        JSONObject jSONObjectLJIIL = AnonymousClass1980.LJIIL(context, aweme);
        anonymousClass1980.getClass();
        AnonymousClass1980.LJJLIL(context, aweme, "button_show", jSONObjectLJIIL);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJLIIL(FragmentActivity fragmentActivity, Aweme aweme) {
        AnonymousClass1980 anonymousClass1980 = AnonymousClass1980.LIZ;
        JSONObject jSONObjectLJIIL = AnonymousClass1980.LJIIL(fragmentActivity, aweme);
        anonymousClass1980.getClass();
        AnonymousClass1980.LJJLL(fragmentActivity, aweme, "click_call", jSONObjectLJIIL);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJFF(Context context, Aweme aweme) {
        AnonymousClass1980 anonymousClass1980 = AnonymousClass1980.LIZ;
        CallableC951830ale callableC951830ale = new CallableC951830ale(context, aweme);
        anonymousClass1980.getClass();
        Task.call(callableC951830ale, MobClickHelper.getExecutorService());
        if (aweme != null) {
            C215293197g.LIZIZ.LJIJI().LIZIZ(aweme);
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJIFFI(FragmentActivity fragmentActivity, Aweme aweme) {
        AnonymousClass1980.LIZ.getClass();
        AnonymousClass1980.LJJLJ(fragmentActivity, "homepage_ad", "click_message", aweme, AnonymousClass1980.LJIILJJIL(fragmentActivity, aweme, null, false));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJIJL(Context context, Aweme aweme) {
        AnonymousClass1980.LJJJJLL(context, aweme, null);
        SplashAdServices.getSplashAdService().LJIIJ(aweme, "draw_ad", "topview_splash_follow", null, null);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJJJJL(Context context, Aweme aweme) {
        AnonymousClass1980.LIZ.getClass();
        AnonymousClass1980.onRawAdEvent(context, "play_failed", aweme, AnonymousClass1980.LJIILJJIL(context, aweme, null, false));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJL(Context context, String str) {
        C19810812Wh c19810812WhLIZ = C19810912Wi.LIZ();
        c19810812WhLIZ.LIZ = "starpage_ad";
        c19810812WhLIZ.LIZIZ = "othershow";
        c19810812WhLIZ.LJIIIIZZ("{}");
        c19810812WhLIZ.LJIIIZ("cover_tag");
        c19810812WhLIZ.LIZJ = str;
        c19810812WhLIZ.LJIIJ(context);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJLL(FragmentActivity fragmentActivity, Aweme aweme) {
        AnonymousClass1980.LJJLIIIJJI(fragmentActivity, aweme, null);
        SplashAdServices.getSplashAdService().LJIIJ(aweme, "homepage_ad", "topview_splash_follow", null, null);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJLI(Context context, Aweme aweme) {
        AnonymousClass1980.LIZ.getClass();
        if (AnonymousClass1980.LJJ(context, aweme)) {
            AnonymousClass1980.LJJLJ(context, "draw_ad", "live_show", aweme, AnonymousClass1980.LJIIL(context, aweme));
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJLJLLL(Context context, Aweme aweme) {
        AnonymousClass1980 anonymousClass1980 = AnonymousClass1980.LIZ;
        JSONObject jSONObjectLJIIL = AnonymousClass1980.LJIIL(context, aweme);
        anonymousClass1980.getClass();
        AnonymousClass1980.LJJLL(context, aweme, "message_click", jSONObjectLJIIL);
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.isSoftAdAddClickEvent()) {
            AdLogService.LJI().onAdEventWithRefer("homepage_ad", "click", awemeRawAdLIZIZ, "message").LJIIIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJIJIIJIL(FragmentActivity fragmentActivity, Aweme aweme) throws JSONException {
        AnonymousClass1980.LIZ.getClass();
        if (AnonymousClass1980.LJJ(fragmentActivity, aweme)) {
            AwemeRawAd awemeRawAdLIZIZ = null;
            JSONObject jSONObjectLJIILJJIL = AnonymousClass1980.LJIILJJIL(fragmentActivity, aweme, null, true);
            try {
                jSONObjectLJIILJJIL.put("refer", UGCMonitor.TYPE_PHOTO);
                String strOptString = jSONObjectLJIILJJIL.optString("ad_extra_data");
                JSONObject jSONObject = new JSONObject();
                if (!TextUtils.isEmpty(strOptString)) {
                    jSONObject = new JSONObject(strOptString);
                }
                AnonymousClass1980.LIZJ(jSONObject, aweme);
                AnonymousClass1980.LIZLLL(jSONObject, aweme);
                jSONObjectLJIILJJIL.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "lhom1pagadlivavcl", "org/json/JSONException", ProfileManager.VERSION);
            }
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            }
            AnonymousClass1980.onV1AdEvent(fragmentActivity, "homepage_ad", "click", jSONObjectLJIILJJIL, awemeRawAdLIZIZ, (Aweme) null);
            AnonymousClass1980.LIZ.getClass();
            AnonymousClass1980.LJLIIIL(aweme);
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJJJZI(Context context, Aweme aweme) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("ad_show_fail_type", "8");
            if (!TextUtils.isEmpty(null)) {
                jSONObject2.put("ad_show_fail_type2_reason", (Object) null);
            }
            jSONObject.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "gsfaext1j", "org/json/JSONException", ProfileManager.VERSION);
        }
        AnonymousClass1980.LIZ.getClass();
        AnonymousClass1980.LJIILL(context, aweme, jSONObject);
        AnonymousClass1980.onRawAdEvent(context, "show_failed", aweme, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJLIL(Context context, Aweme aweme) throws JSONException {
        HashMap map = new HashMap();
        map.put("track_scene", "multi_image_native_card");
        map.put("track_type", "auto");
        HashMap map2 = new HashMap();
        map2.put("ad_extra_data", GsonProtectorUtils.toJson(new Gson(), map));
        JSONObject jSONObjectLJIILJJIL = AnonymousClass1980.LJIILJJIL(context, aweme, map2, false);
        try {
            jSONObjectLJIILJJIL.put("refer", "card");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "lfenatcars", "java/lang/Exception", ProfileManager.VERSION);
        }
        AnonymousClass1980.onRawAdEvent(context, "othershow", aweme, jSONObjectLJIILJJIL);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJL(FragmentActivity fragmentActivity, Aweme aweme) throws JSONException {
        AnonymousClass1980.LIZ.getClass();
        JSONObject jSONObjectLJIILJJIL = AnonymousClass1980.LJIILJJIL(fragmentActivity, aweme, null, true);
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null) {
            C21403418ij.LIZLLL(awemeRawAdLIZIZ.getCreativeIdStr(), jSONObjectLJIILJJIL);
        }
        try {
            String strOptString = jSONObjectLJIILJJIL.optString("ad_extra_data");
            JSONObject jSONObject = new JSONObject();
            if (!TextUtils.isEmpty(strOptString)) {
                jSONObject = new JSONObject(strOptString);
            }
            AnonymousClass1980.LIZJ(jSONObject, aweme);
            AnonymousClass1980.LIZLLL(jSONObject, aweme);
            AnonymousClass1980.LJ(jSONObject, aweme);
            jSONObjectLJIILJJIL.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.isSoftAdAddClickEvent()) {
                jSONObjectLJIILJJIL.put("refer", "plus_sign");
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "lhomraadcl", "org/json/JSONException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
        AnonymousClass1980.LIZ.getClass();
        AnonymousClass1980.LJJLL(fragmentActivity, aweme, "click", jSONObjectLJIILJJIL);
        AnonymousClass1980.LJLIIIL(aweme);
        AnonymousClass1980.LJJLIIIJL(aweme, "homepage_ad", "topview_splash_click", null, null, null, 48);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LIZLLL(Context context, C215245195k c215245195k) {
        if (context != null && c215245195k != null) {
            String str = c215245195k.LIZIZ;
            Aweme aweme = c215245195k.LIZ;
            JSONObject jSONObjectLJIILIIL = AnonymousClass1980.LJIILIIL(context, aweme, c215245195k.LIZJ);
            HashMap map = new HashMap();
            map.put("fail_reason", c215245195k.LIZLLL);
            map.put("card_type", c215245195k.LJ);
            map.put("status", c215245195k.LJFF);
            map.put("is_preload", Boolean.valueOf(c215245195k.LJI));
            map.put("anchor_id", c215245195k.LJII);
            map.put("room_id", Long.valueOf(c215245195k.LJIIIIZZ));
            if (!TextUtils.isEmpty(c215245195k.LJIIIZ)) {
                map.put("form_type", c215245195k.LJIIIZ);
            }
            Map<String, ? extends Object> map2 = c215245195k.LJIIJ;
            if (!map2.isEmpty()) {
                map.putAll(map2);
            }
            AnonymousClass1980.LIZ.getClass();
            AnonymousClass1980.LJJZZIII(map, jSONObjectLJIILIIL);
            AnonymousClass1980.onRawAdEvent(context, str, aweme, jSONObjectLJIILIIL);
            if (Intrinsics.areEqual(c215245195k.LIZIZ, "click") && Intrinsics.areEqual(c215245195k.LIZJ, "card")) {
                AnonymousClass1980.LJJLIIIJL(aweme, "draw_ad", "topview_splash_click", "card", null, null, 48);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJZZIII(FragmentActivity fragmentActivity, Aweme aweme) throws JSONException {
        boolean z;
        User author;
        String uid;
        JSONObject jSONObjectLJIIL = AnonymousClass1980.LJIIL(fragmentActivity, aweme);
        if (aweme != null && aweme.isLive()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Room room = (Room) ModelXCastToKt.getFlexOriginInstance(aweme.getLiveRoom());
            JSONObject jSONObject = new JSONObject();
            if (room != null) {
                try {
                    jSONObject.put("anchor_id", room.getOwnerUserIdString());
                    jSONObject.put("room_id", String.valueOf(room.getId()));
                    jSONObjectLJIIL.put("ad_extra_data", jSONObject);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "lhomraadfolcan1", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
        } else if (aweme != null && (author = aweme.getAuthor()) != null && author.isLive()) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                User author2 = aweme.getAuthor();
                Long lValueOf = null;
                if (author2 != null) {
                    uid = author2.getUid();
                } else {
                    uid = null;
                }
                jSONObject2.put("anchor_id", String.valueOf(uid));
                User author3 = aweme.getAuthor();
                if (author3 != null) {
                    lValueOf = Long.valueOf(author3.roomId);
                }
                jSONObject2.put("room_id", String.valueOf(lValueOf));
                jSONObjectLJIIL.put("ad_extra_data", jSONObject2);
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.log.fee", "lhomraadfolcan1", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        AnonymousClass1980.LIZ.getClass();
        AnonymousClass1980.LJJLL(fragmentActivity, aweme, "follow_cancel", jSONObjectLJIIL);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJIILJJIL(FragmentActivity fragmentActivity, Aweme aweme) throws JSONException {
        IRoom liveRoom;
        String uid;
        Long lValueOf;
        String uid2;
        Long lValueOf2;
        String ownerUserIdString;
        Long lValueOf3;
        String ownerUserIdString2;
        Long lValueOf4;
        AnonymousClass1980.LIZ.getClass();
        if (AnonymousClass1980.LJJ(fragmentActivity, aweme)) {
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            AwemeRawAd awemeRawAdLIZIZ = null;
            if (aweme != null) {
                liveRoom = aweme.getLiveRoom();
            } else {
                liveRoom = null;
            }
            if (liveRoom != null) {
                IRoom liveRoom2 = aweme.getLiveRoom();
                if (liveRoom2 != null) {
                    ownerUserIdString = liveRoom2.getOwnerUserIdString();
                } else {
                    ownerUserIdString = null;
                }
                map2.put("anchor_id", ownerUserIdString);
                if (liveRoom2 != null) {
                    lValueOf3 = Long.valueOf(liveRoom2.getId());
                } else {
                    lValueOf3 = null;
                }
                map2.put("room_id", String.valueOf(lValueOf3));
                if (liveRoom2 != null) {
                    ownerUserIdString2 = liveRoom2.getOwnerUserIdString();
                } else {
                    ownerUserIdString2 = null;
                }
                map.put("anchor_id", ownerUserIdString2);
                if (liveRoom2 != null) {
                    lValueOf4 = Long.valueOf(liveRoom2.getId());
                } else {
                    lValueOf4 = null;
                }
                map.put("room_id", String.valueOf(lValueOf4));
            } else if (aweme != null && aweme.getAuthor() != null) {
                User author = aweme.getAuthor();
                if (author != null) {
                    uid = author.getUid();
                } else {
                    uid = null;
                }
                map2.put("anchor_id", String.valueOf(uid));
                User author2 = aweme.getAuthor();
                if (author2 != null) {
                    lValueOf = Long.valueOf(author2.roomId);
                } else {
                    lValueOf = null;
                }
                map2.put("room_id", String.valueOf(lValueOf));
                User author3 = aweme.getAuthor();
                if (author3 != null) {
                    uid2 = author3.getUid();
                } else {
                    uid2 = null;
                }
                map.put("anchor_id", String.valueOf(uid2));
                User author4 = aweme.getAuthor();
                if (author4 != null) {
                    lValueOf2 = Long.valueOf(author4.roomId);
                } else {
                    lValueOf2 = null;
                }
                map.put("room_id", String.valueOf(lValueOf2));
            }
            JSONObject jSONObjectLJIILJJIL = AnonymousClass1980.LJIILJJIL(fragmentActivity, aweme, AnonymousClass1980.LJIIIZ(map2), false);
            if (!TextUtils.isEmpty(UGCMonitor.TYPE_PHOTO)) {
                try {
                    jSONObjectLJIILJJIL.put("refer", UGCMonitor.TYPE_PHOTO);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "lraadnelivcl", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            }
            AnonymousClass1980.onV1AdEvent(fragmentActivity, "homepage_ad", "live_click_source", jSONObjectLJIILJJIL, awemeRawAdLIZIZ, (Aweme) null);
            HashMap map3 = new HashMap();
            map3.put("ad_extra_data", GsonProtectorUtils.toJson(new Gson(), map));
            AnonymousClass1980.LIZ.getClass();
            if (AnonymousClass1980.LJJ(fragmentActivity, aweme)) {
                JSONObject jSONObjectLJIILJJIL2 = AnonymousClass1980.LJIILJJIL(fragmentActivity, aweme, map3, true);
                try {
                    if (!TextUtils.isEmpty(UGCMonitor.TYPE_PHOTO)) {
                        jSONObjectLJIILJJIL2.put("refer", UGCMonitor.TYPE_PHOTO);
                    }
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.log.fee", "lhomraadclwref4andex", "org/json/JSONException", ProfileManager.VERSION);
                }
                AnonymousClass1980.LJJLL(fragmentActivity, aweme, "click", jSONObjectLJIILJJIL2);
                AnonymousClass1980.LJLIIIL(aweme);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LIZJ(Context context, Aweme aweme, FollowStatus followStatus) {
        AnonymousClass1980.LJJLIIIJJI(context, aweme, followStatus);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJIIJ(Context context, Aweme aweme, String str) {
        AnonymousClass1980.LJJJLIIL(context, aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJ(Context context, Aweme aweme, int i) {
        AnonymousClass1980.LJJJ(context, aweme, i);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJLJ(Context context, Aweme aweme, Map<String, String> map) {
        AnonymousClass1980.LJJIJL(context, aweme, map);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJLIIIL(Context context, Aweme aweme, FollowStatus followStatus) {
        AnonymousClass1980.LJJJJLL(context, aweme, followStatus);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public void onRawAdHideAppEvent(Context context, AwemeRawAd awemeRawAd, String str) {
        AnonymousClass1980.onRawAdHideAppEvent(context, awemeRawAd, str);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LIZIZ(Context context, Aweme aweme, String str) {
        AnonymousClass1980.LJJIIZ(context, aweme, str, null);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJIJJ(Context context, Aweme aweme, String str) {
        AnonymousClass1980.LJJJJLI(context, aweme, str, null);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final JSONObject LJJI(Context context, String str, JSONObject jSONObject) {
        return AnonymousClass1980.LJL(context, str, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJJJZ(Context context, Aweme aweme, String str) {
        AnonymousClass1980.LJJLIIIJLJLI(context, aweme, str, UGCMonitor.TYPE_PHOTO);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJJJLI(Context context, Aweme aweme, int i) {
        AnonymousClass1980.onRawAdEvent(context, "pause", aweme, AnonymousClass1980.LJIILJJIL(context, aweme, AnonymousClass1980.LJIIIIZZ(i, aweme), false));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJLIIIIJ(Context context, Aweme aweme, int i) {
        AnonymousClass1980.onRawAdEvent(context, "resume", aweme, AnonymousClass1980.LJIILJJIL(context, aweme, AnonymousClass1980.LJIIIIZZ(i, aweme), false));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJLIIIJJIZ(Context context, String str, String str2) {
        AnonymousClass1980.LIZ.getClass();
        AnonymousClass1980.LJJLIIJ(context, "otherclick", str, "card", str2);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJIIL(Context context, String str, String str2) {
        AnonymousClass1980.LIZ.getClass();
        AnonymousClass1980.onV1AdEvent(context, "draw_ad", "click", AnonymousClass1980.LJIJJ("live_appoint", str2, str), str, (Long) 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000d A[PHI: r1
      0x000d: PHI (r1v2 java.lang.String) = (r1v0 java.lang.String), (r1v3 java.lang.String) binds: [B:7:0x000b, B:5:0x0008] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(android.content.Context r4, com.ss.android.ugc.aweme.feed.model.AwemeRawAd r5, java.lang.String r6) {
        /*
            r3 = this;
            java.lang.String r2 = ""
            if (r5 == 0) goto La
            java.lang.String r1 = r5.getCreativeIdStr()
            if (r1 != 0) goto Ld
        La:
            r1 = r2
            if (r5 == 0) goto L14
        Ld:
            java.lang.String r0 = r5.getLogExtra()
            if (r0 == 0) goto L14
            r2 = r0
        L14:
            X.1980 r0 = X.AnonymousClass1980.LIZ
            r0.getClass()
            java.lang.String r0 = "otherclick"
            X.AnonymousClass1980.LJJLIIJ(r4, r0, r1, r6, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl.LJIIZILJ(android.content.Context, com.ss.android.ugc.aweme.feed.model.AwemeRawAd, java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJIIJ(Context context, Aweme aweme, int i) {
        AnonymousClass1980 anonymousClass1980 = AnonymousClass1980.LIZ;
        C196A c196a = new C196A(context, aweme, i);
        anonymousClass1980.getClass();
        Task.call(c196a, MobClickHelper.getExecutorService());
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJJZ(Context context, C146D c146d, boolean z) {
        AnonymousClass1980 anonymousClass1980 = AnonymousClass1980.LIZ;
        ACallableS16S0210000_44 aCallableS16S0210000_44 = new ACallableS16S0210000_44(context, c146d, z, 0);
        anonymousClass1980.getClass();
        Task.call(aCallableS16S0210000_44, MobClickHelper.getExecutorService());
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJII(Context context, Aweme aweme, Map<String, String> map) {
        HashMap map2;
        if (((HashMap) map).isEmpty()) {
            map2 = null;
        } else {
            map2 = new HashMap();
            map2.put("ad_extra_data", GsonProtectorUtils.toJson(new Gson(), map));
        }
        AnonymousClass1980 anonymousClass1980 = AnonymousClass1980.LIZ;
        JSONObject jSONObjectLJIILJJIL = AnonymousClass1980.LJIILJJIL(context, aweme, map2, false);
        anonymousClass1980.getClass();
        AnonymousClass1980.LJJLIL(context, aweme, "othershow", jSONObjectLJIILJJIL);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJJJJ(Context context, Aweme aweme, Map<String, String> map) {
        HashMap map2;
        if (map != null && !map.isEmpty()) {
            map2 = new HashMap();
            map2.put("ad_extra_data", GsonProtectorUtils.toJson(new Gson(), map));
        } else {
            map2 = null;
        }
        AnonymousClass1980 anonymousClass1980 = AnonymousClass1980.LIZ;
        JSONObject jSONObjectLJIILJJIL = AnonymousClass1980.LJIILJJIL(context, aweme, map2, false);
        anonymousClass1980.getClass();
        AnonymousClass1980.LJJLIL(context, aweme, "othershow_fail", jSONObjectLJIILJJIL);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJJLZIJ(Context context, Aweme aweme, Map<String, String> map) {
        HashMap map2;
        if (map != null && !map.isEmpty()) {
            map2 = new HashMap();
            map2.put("ad_extra_data", GsonProtectorUtils.toJson(new Gson(), map));
        } else {
            map2 = null;
        }
        AnonymousClass1980 anonymousClass1980 = AnonymousClass1980.LIZ;
        JSONObject jSONObjectLJIILJJIL = AnonymousClass1980.LJIILJJIL(context, aweme, map2, false);
        anonymousClass1980.getClass();
        AnonymousClass1980.LJJLIL(context, aweme, "othershow", jSONObjectLJIILJJIL);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJZZI(Context context, AwemeRawAd awemeRawAd, Map map) {
        if (context != null && awemeRawAd != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("draw_ad");
            sb.append(' ');
            sb.append("show_over");
            StringBuilderCache.release(sb);
            AnonymousClass1980.onV1AdEvent(context, "draw_ad", "show_over", AnonymousClass1980.LJIIZILJ(context, awemeRawAd, false, map), AnonymousClass1980.LJIIJJI(awemeRawAd), Long.valueOf(AnonymousClass1980.LJIJI(awemeRawAd)));
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJLIL(FragmentActivity fragmentActivity, Aweme aweme, String str) throws JSONException {
        JSONObject jSONObjectLJIILIIL = AnonymousClass1980.LJIILIIL(fragmentActivity, aweme, "change_profile_tab");
        try {
            jSONObjectLJIILIIL.put("tab_name", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "lhomchaprotab", "org/json/JSONException", ProfileManager.VERSION);
        }
        AnonymousClass1980.LIZ.getClass();
        AnonymousClass1980.LJJLL(fragmentActivity, aweme, "otherclick", jSONObjectLJIILIIL);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJLILLLLZI(Context context, Aweme aweme, FollowStatus followStatus) {
        int i;
        HashMap map = new HashMap();
        int followStatus2 = 1;
        if (followStatus != null && followStatus.isCheating()) {
            i = 1;
        } else {
            i = 0;
        }
        map.put("is_cheated_follow", Integer.valueOf(i));
        if (followStatus != null) {
            followStatus2 = followStatus.getFollowStatus();
        }
        map.put("follow_status", Integer.valueOf(followStatus2));
        JSONObject jSONObjectLJIILJJIL = AnonymousClass1980.LJIILJJIL(context, aweme, AnonymousClass1980.LJIIIZ(map), false);
        AnonymousClass1980.LIZ.getClass();
        AnonymousClass1980.LJJLL(context, aweme, "follow_success", jSONObjectLJIILJJIL);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJIIZI(Context context, Aweme aweme, String str) throws JSONException {
        String uid;
        Long lValueOf;
        AnonymousClass1980.LIZ.getClass();
        if (AnonymousClass1980.LJJ(context, aweme)) {
            HashMap map = new HashMap();
            AwemeRawAd awemeRawAdLIZIZ = null;
            if (aweme != null && aweme.getAuthor() != null) {
                User author = aweme.getAuthor();
                if (author != null) {
                    uid = author.getUid();
                } else {
                    uid = null;
                }
                map.put("anchor_id", uid);
                User author2 = aweme.getAuthor();
                if (author2 != null) {
                    lValueOf = Long.valueOf(author2.roomId);
                    if (lValueOf != null && lValueOf.longValue() == 0 && aweme.getLiveRoom() != null) {
                        IRoom liveRoom = aweme.getLiveRoom();
                        lValueOf = liveRoom != null ? Long.valueOf(liveRoom.getId()) : null;
                    }
                } else {
                    lValueOf = null;
                }
                map.put("room_id", String.valueOf(lValueOf));
            }
            JSONObject jSONObjectLJIILJJIL = AnonymousClass1980.LJIILJJIL(context, aweme, AnonymousClass1980.LJIIIZ(map), false);
            if (!TextUtils.isEmpty(UGCMonitor.TYPE_PHOTO)) {
                try {
                    jSONObjectLJIILJJIL.put("refer", UGCMonitor.TYPE_PHOTO);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "ldouplu1livcl", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            }
            AnonymousClass1980.onV1AdEvent(context, str, "click", jSONObjectLJIILJJIL, awemeRawAdLIZIZ, (Aweme) null);
            AnonymousClass1980.LIZ.getClass();
            AnonymousClass1980.LJLIIIL(aweme);
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJIII(Context context, Aweme aweme, long j, int i) {
        AnonymousClass1980.LJJJLL(context, aweme, j, i);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJIIJZLJL(Context context, Aweme aweme, String str, Map<String, String> map) {
        AnonymousClass1980.LJJJJLI(context, aweme, str, map);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJLIIIJLJLI(Context context, Aweme aweme, String str, Map<String, String> map) {
        AnonymousClass1980.LJJJJIZL(context, aweme, str, map);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJIILL(String str, UrlModel urlModel, Long l, String str2) {
        ISendTrackService.LIZ.getClass();
        C930390aD4.LIZ().LIZ(str, urlModel, l, str2);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJIZ(Aweme aweme, String str, String str2, Map map) {
        AnonymousClass1980.LJJLIIIJL(aweme, str, "topview_splash_click", str2, map, null, 32);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJJJL(Context context, String str, String str2, String str3) {
        AnonymousClass1980.LIZ.getClass();
        AnonymousClass1980.LJJLIIJ(context, "othershow", str, str2, str3);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJLIIIJLLLLLLLZ(Context context, String str, String str2, String str3) {
        AnonymousClass1980.LIZ.getClass();
        AnonymousClass1980.LJJLIIJ(context, "show", str, str2, str3);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public void onRawAdHomepageEvent(Context context, String str, String str2, Aweme aweme) {
        if (aweme != null && AwemeRawAdExtensions.LIZIZ(aweme) != null) {
            AnonymousClass1980.onV1AdEvent(context, str, str2, AnonymousClass1980.LJIIL(context, aweme), AwemeRawAdExtensions.LIZIZ(aweme), (Aweme) null);
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJLJL(Context context, Aweme aweme, FollowStatus followStatus, String str) {
        int i;
        HashMap map = new HashMap();
        int followStatus2 = 1;
        if (followStatus != null && followStatus.isCheating()) {
            i = 1;
        } else {
            i = 0;
        }
        map.put("is_cheated_follow", Integer.valueOf(i));
        if (followStatus != null) {
            followStatus2 = followStatus.getFollowStatus();
        }
        map.put("follow_status", Integer.valueOf(followStatus2));
        AnonymousClass1980 anonymousClass1980 = AnonymousClass1980.LIZ;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        Map<String, String> mapLJIIIZ = AnonymousClass1980.LJIIIZ(map);
        anonymousClass1980.getClass();
        AnonymousClass1980.onRawAdEvent(context, "follow_success", aweme, AnonymousClass1980.LJIILLIIL(context, awemeRawAdLIZIZ, str, mapLJIIIZ));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJIJIIJI(String str, String str2, String str3, JSONObject jSONObject) {
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("creative_id");
            IAdLogService iAdLogServiceLJI = AdLogService.LJI();
            Intrinsics.checkNotNull(strOptString);
            C19818112Zc c19818112ZcLIZ = iAdLogServiceLJI.LIZ("playlet", str, strOptString, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "", null);
            if (!TextUtils.isEmpty(str2)) {
                c19818112ZcLIZ.LIZLLL(str2, "refer");
            }
            if (!TextUtils.isEmpty(str3)) {
                c19818112ZcLIZ.LIZJ(str3, "page");
            }
            c19818112ZcLIZ.LIZJ(Long.valueOf(System.currentTimeMillis()), "timestamp");
            c19818112ZcLIZ.LJIIIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJIJLIJ(Context context, String str, String str2, String str3) throws JSONException {
        AnonymousClass1980.LIZ.getClass();
        JSONObject jSONObjectLJIJJ = AnonymousClass1980.LJIJJ("video_order", str2, str);
        HashMap map = new HashMap();
        if (str3 == null) {
            str3 = "";
        }
        map.put("index", str3);
        try {
            jSONObjectLJIJJ.put("ad_extra_data", GsonProtectorUtils.toJson(new Gson(), map));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "lseaadcars", "org/json/JSONException", ProfileManager.VERSION);
        }
        AnonymousClass1980.onV1AdEvent(context, "result_ad", "othershow", jSONObjectLJIJJ, str, (Long) 0L);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJLIIIJILLIZJL(Context context, Aweme aweme, FollowStatus followStatus, String str) {
        int i;
        AwemeRawAd awemeRawAdLIZIZ;
        HashMap map = new HashMap();
        int followStatus2 = 1;
        if (followStatus != null && followStatus.isCheating()) {
            i = 1;
        } else {
            i = 0;
        }
        map.put("is_cheated_follow", Integer.valueOf(i));
        if (followStatus != null) {
            followStatus2 = followStatus.getFollowStatus();
        }
        map.put("follow_status", Integer.valueOf(followStatus2));
        AnonymousClass1980 anonymousClass1980 = AnonymousClass1980.LIZ;
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        Map<String, String> mapLJIIIZ = AnonymousClass1980.LJIIIZ(map);
        anonymousClass1980.getClass();
        JSONObject jSONObjectLJIILLIIL = AnonymousClass1980.LJIILLIIL(context, awemeRawAdLIZIZ2, str, mapLJIIIZ);
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        AnonymousClass1980.onV1AdEvent(context, "result_ad", "follow_success", jSONObjectLJIILLIIL, awemeRawAdLIZIZ, (Aweme) null);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJLJJL(Context context, String str, String str2, String str3) throws JSONException {
        AnonymousClass1980.LIZ.getClass();
        JSONObject jSONObjectLJIJJ = AnonymousClass1980.LJIJJ("video_order", str2, str);
        HashMap map = new HashMap();
        if (str3 == null) {
            str3 = "";
        }
        map.put("index", str3);
        try {
            jSONObjectLJIJJ.put("ad_extra_data", GsonProtectorUtils.toJson(new Gson(), map));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "lseaadcarcl", "org/json/JSONException", ProfileManager.VERSION);
        }
        AnonymousClass1980.onV1AdEvent(context, "result_ad", "otherclick", jSONObjectLJIJJ, str, (Long) 0L);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJIJIL(Context context, Aweme aweme, String str, String str2, Map<String, String> map) throws JSONException {
        JSONObject jSONObjectLJIILJJIL = AnonymousClass1980.LJIILJJIL(context, aweme, map, true);
        try {
            jSONObjectLJIILJJIL.put("refer", str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "lfeacttycl", "org/json/JSONException", ProfileManager.VERSION);
        }
        AnonymousClass1980.onRawAdEvent(context, str, aweme, jSONObjectLJIILJJIL);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJLI(Context context, Aweme aweme, String str, String str2, Map<String, String> map) {
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("refer", str2);
        AnonymousClass1980.onRawAdEvent(context, str, aweme, AnonymousClass1980.LJIILJJIL(context, aweme, map, false));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public void onAdEvent(Aweme aweme, String str, String str2, String str3, Map<String, ? extends Object> map) {
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ(str, AwemeRawAdExtensions.LIZIZ(aweme), str2, null);
        c19818112ZcLJ.LIZLLL(str3, "refer");
        c19818112ZcLJ.LIZ(map);
        c19818112ZcLJ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public void onV1AdEvent(Context context, String str, String str2, JSONObject jSONObject, AwemeRawAd awemeRawAd) {
        AnonymousClass1980.onV1AdEvent(context, str, str2, jSONObject, awemeRawAd, (Aweme) null);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJIILLIIL(Context context, String str, String str2, Map map, AwemeRawAd awemeRawAd) throws JSONException {
        UrlModel clickTrackUrlList;
        Long creativeId;
        AnonymousClass1980.LIZ.getClass();
        JSONObject jSONObjectLJIJJ = AnonymousClass1980.LJIJJ("product_detail", str2, str);
        try {
            jSONObjectLJIJJ.put("ad_extra_data", GsonProtectorUtils.toJson(new Gson(), map));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "lseaadcl", "org/json/JSONException", ProfileManager.VERSION);
        }
        AnonymousClass1980.onV1AdEvent(context, "result_ad", "click", jSONObjectLJIJJ, str, (Long) 0L);
        ISendTrackService.LIZ.getClass();
        ISendTrackService iSendTrackServiceLIZ = C930390aD4.LIZ();
        String logExtra = null;
        if (awemeRawAd != null) {
            clickTrackUrlList = awemeRawAd.getClickTrackUrlList();
            creativeId = awemeRawAd.getCreativeId();
            logExtra = awemeRawAd.getLogExtra();
        } else {
            clickTrackUrlList = null;
            creativeId = null;
        }
        iSendTrackServiceLIZ.LIZ("click", clickTrackUrlList, creativeId, logExtra);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJJ(Context context, Aweme aweme, String label, String refer, Map<String, ? extends Object> map) throws JSONException {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(refer, "refer");
        JSONObject jSONObjectLJIILIIL = AnonymousClass1980.LJIILIIL(context, aweme, refer);
        AnonymousClass1980.LIZ.getClass();
        AnonymousClass1980.LJJZZIII(map, jSONObjectLJIILIIL);
        if (aweme != null && aweme.isMultiImage() && AnonymousClass1980.LJIL(aweme)) {
            try {
                jSONObjectLJIILIIL.put("duration", String.valueOf(C1672940tWj.LIZ()));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "lferaade", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        AnonymousClass1980.onRawAdEvent(context, label, aweme, jSONObjectLJIILIIL);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public void onAdDownloadEvent(Context context, String str, String str2, String str3, long j, JSONObject jSONObject) {
        AnonymousClass1980.onAdDownloadEvent(context, str, str2, str3, Long.valueOf(j), jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public void onV1AdEvent(Context context, String str, String str2, JSONObject jSONObject, String str3, Long l) {
        AnonymousClass1980.onV1AdEvent(context, str, str2, jSONObject, str3, l, null);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public void onV1AdEvent(Context context, String str, String str2, JSONObject jSONObject, String str3, Long l, String str4) {
        AnonymousClass1980.onV1AdEvent(context, str, str2, jSONObject, str3, l, str4);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService
    public final void LJJJJLL(Context context, Aweme aweme, String str, String str2, int i, int i2, String str3) {
        HashMap map = new HashMap();
        map.put("pcontent", str);
        map.put("ncontent", str2);
        map.put("index", Integer.valueOf(i));
        map.put("ntype", Integer.valueOf(i2));
        map.put("nreqid", str3);
        AnonymousClass1980.onRawAdEvent(context, "track_context_content", aweme, AnonymousClass1980.LJIILJJIL(context, aweme, AnonymousClass1980.LJIIIZ(map), false));
    }
}
