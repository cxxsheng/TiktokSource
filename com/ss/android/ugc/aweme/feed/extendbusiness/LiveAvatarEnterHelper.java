package com.ss.android.ugc.aweme.feed.extendbusiness;

import X.AbstractC922680a0d;
import X.C1281390jLC;
import X.C2329561G0p;
import X.C786380UmH;
import X.C921650Zyy;
import X.C923160a1P;
import X.InterfaceC2270331Dmu;
import X.InterfaceC787010UnI;
import X.InterfaceC927160a7r;
import Y.AConsumerS184S0000000_22;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.experiments.LivePluginInstallOpt;
import com.ss.android.ugc.aweme.feed.extendbusiness.LiveAvatarEnterHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxLiteLiveExp;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.combine.roomenter.enterparam.EntranceTag;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateApi;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateManagerV2;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LiveAvatarEnterHelper {
    public static final Map<String, Integer> LIZ = Collections.singletonMap("chat", 2);

    public static int LIZJ(Aweme aweme, String str) {
        Integer num;
        Map<String, Integer> map = LIZ;
        if (map.containsKey(str) && (num = map.get(str)) != null) {
            return num.intValue();
        }
        return C786380UmH.LIZIZ().LJ(aweme, str);
    }

    public static void LIZ(String str, JSONObject jSONObject) throws JSONException {
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject2 = new JSONObject(str);
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObject2.optString(next));
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ext6.liv72", "addParamsToEcomLive", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJFF(Context context, InterfaceC927160a7r interfaceC927160a7r, Aweme aweme, String str) {
        User author = aweme.getAuthor();
        ALogger.i("FeedLiveAvatarPresenter_", "LiveAvatarEnterHelper doEnterRoom ");
        if (author != null) {
            if (author.liveStatus == 2) {
                if (!LiveOuterService.LLLLLLIL().isLiveAvailable() && !LivePluginInstallOpt.LIZ()) {
                    LiveLogParam liveLogParamLJFF = LiveLogParamUtilKt.LJFF(aweme);
                    liveLogParamLJFF.LIZ = str;
                    liveLogParamLJFF.LIZIZ = "video_head";
                    LiveOuterService.LLLLLLIL().LLIIIJ();
                    C921650Zyy.LIZ.LIZIZ("livesdk_plugin_dialog_show", liveLogParamLJFF);
                    LIZIZ(aweme, Boolean.TRUE, liveLogParamLJFF, new C1281390jLC(str, "video_head", "link_mic"), context, interfaceC927160a7r, str);
                    return;
                }
                LIZLLL(aweme, new C1281390jLC(str, "video_head", "link_mic"), context, interfaceC927160a7r, str);
                return;
            }
            User author2 = aweme.getAuthor();
            if (author2 == null) {
                return;
            }
            if (!LiveOuterService.LLLLLLIL().isLiveAvailable() && !LivePluginInstallOpt.LIZ()) {
                if (JxLiteLiveExp.LIZ() && TextUtils.equals("homepage_follow", str)) {
                    Bundle bundle = new Bundle();
                    interfaceC927160a7r.LJJIJIIJI(bundle);
                    bundle.putLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", System.currentTimeMillis());
                    interfaceC927160a7r.LJJIIJZLJL(bundle);
                    C923160a1P c923160a1P = new C923160a1P(context, aweme);
                    AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
                    abstractC922680a0d.LJ = str;
                    abstractC922680a0d.LJFF = "video_head";
                    c923160a1P.LIZ(EntranceTag.TAG_FEED_HEADER);
                    c923160a1P.LIZ(EntranceTag.TAG_VIDEO_FEED_COVER_HEADER);
                    AbstractC922680a0d abstractC922680a0d2 = c923160a1P.LIZIZ;
                    abstractC922680a0d2.LJII = bundle;
                    if (abstractC922680a0d2.LIZ != 0) {
                        LiveOuterService.LLLLLLIL().LJJJLZIJ(context, Long.valueOf(c923160a1P.LIZIZ.LIZ), null, c923160a1P.LIZIZ());
                        return;
                    }
                }
                LiveLogParam liveLogParamLJI = LiveLogParamUtilKt.LJI(author2);
                liveLogParamLJI.LIZ = str;
                liveLogParamLJI.LIZIZ = "video_head";
                LiveOuterService.LLLLLLIL().LLIIIJ();
                C921650Zyy.LIZ.LIZIZ("livesdk_plugin_dialog_show", liveLogParamLJI);
                LIZIZ(aweme, Boolean.FALSE, liveLogParamLJI, new C1281390jLC(str, "video_head", "common_live"), context, interfaceC927160a7r, str);
                return;
            }
            LJ(aweme, new C1281390jLC(str, "video_head", "common_live"), context, interfaceC927160a7r, str);
        }
    }

    public static void LIZLLL(final Aweme aweme, final C1281390jLC c1281390jLC, final Context context, final InterfaceC927160a7r interfaceC927160a7r, final String str) {
        String str2;
        OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsTrigger(new String[]{"m.l.live.plugin"}, c1281390jLC);
        if (aweme == null) {
            throw new NullPointerException("getAuthor");
        }
        InterfaceC787010UnI interfaceC787010UnILIZIZ = C786380UmH.LIZIZ();
        final int iLIZJ = LIZJ(aweme, str);
        final LiveStateManagerV2 liveStateManagerV2 = (LiveStateManagerV2) interfaceC787010UnILIZIZ;
        LiveStateApi liveStateApiLJI = liveStateManagerV2.LJI();
        String uid = aweme.getAuthor().getUid();
        String strValueOf = String.valueOf(iLIZJ);
        String strValueOf2 = String.valueOf(LiveAdSupportService.LJIJ().LJIIIIZZ(aweme));
        String strValueOf3 = String.valueOf(LiveAdSupportService.LJIJ().LJIIL(aweme));
        String requestId = aweme.getRequestId();
        if (aweme.getAuthor().isLive()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        liveStateApiLJI.checkUserLiveStatus(uid, strValueOf, strValueOf2, strValueOf3, requestId, str2, (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.feed.extendbusiness.LiveAvatarEnterHelper.1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }).second, "", "").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.0a0M
            /* JADX WARN: Removed duplicated region for block: B:51:0x0146  */
            /* JADX WARN: Removed duplicated region for block: B:52:0x014a  */
            @Override // io.reactivex.functions.Consumer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void accept(java.lang.Object r16) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 365
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C922510a0M.accept(java.lang.Object):void");
            }
        }, new AConsumerS184S0000000_22(7));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(39:69|(1:71)(2:123|(37:125|73|(1:75)|76|(3:78|(1:80)(1:122)|81)|82|(6:84|(1:86)|87|(1:89)|90|(3:92|(1:98)|99))(2:101|(6:103|(3:105|(1:111)|112)|113|(1:115)|116|(1:121)))|100|235|127|(1:129)|132|(3:239|134|(1:136))|139|(5:241|141|(1:143)|144|(4:146|(3:148|(3:237|150|(3:152|(4:155|243|156|153)|245))|157)|158|(1:162)))|169|(1:171)|172|(1:174)|175|(1:177)|178|(4:189|(1:193)|194|(1:198))|199|(1:201)|202|(1:206)|207|(1:216)|217|(1:219)|220|(1:222)|223|(1:225)|226|(2:228|229)(1:246))(1:126))|72|73|(0)|76|(0)|82|(0)(0)|100|235|127|(0)|132|(0)|139|(0)|169|(0)|172|(0)|175|(0)|178|(5:181|189|(2:191|193)|194|(2:196|198))|199|(0)|202|(2:204|206)|207|(4:210|212|214|216)|217|(0)|220|(0)|223|(0)|226|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x03b4, code lost:
    
        r13 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x03b5, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r13, "c.s.a.u.aw.f.ext6.liv72", "enlivinn", "org/json/JSONException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r13);
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0395 A[Catch: JSONException -> 0x03b4, TRY_LEAVE, TryCatch #0 {JSONException -> 0x03b4, blocks: (B:127:0x038f, B:129:0x0395), top: B:235:0x038f }] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x04d8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x058c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0602  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0617  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x067d  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x03c9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:241:0x03fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:246:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(com.ss.android.ugc.aweme.feed.model.Aweme r36, X.C1281390jLC r37, android.content.Context r38, X.InterfaceC927160a7r r39, java.lang.String r40) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1759
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.extendbusiness.LiveAvatarEnterHelper.LJ(com.ss.android.ugc.aweme.feed.model.Aweme, X.0jLC, android.content.Context, X.0a7r, java.lang.String):void");
    }

    public static void LIZIZ(final Aweme aweme, final Boolean bool, final LiveLogParam liveLogParam, final C1281390jLC c1281390jLC, final Context context, final InterfaceC927160a7r interfaceC927160a7r, final String str) {
        OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsTrigger(new String[]{"m.l.live.plugin"}, c1281390jLC);
        final User author = aweme.getAuthor();
        ALogger.i("LiveEnterRoom", "LiveAvatarEnterHelper_checkLivePluginAndInstall");
        LiveOuterService.LLLLLLIL().LLIILZL();
        C2329561G0p.LIZ.LJ(new InterfaceC2270331Dmu() { // from class: X.0a1i
            @Override // X.InterfaceC2270331Dmu
            public final void onSuccess() throws JSONException {
                LiveOuterService.LLLLLLIL().LLIIIJ();
                C921650Zyy.LIZ.LIZIZ("livesdk_plugin_dialog_load_success", liveLogParam);
                if (author != null && !bool.booleanValue()) {
                    LiveAvatarEnterHelper.LJ(aweme, c1281390jLC, context, interfaceC927160a7r, str);
                } else {
                    if (aweme == null || !bool.booleanValue()) {
                        return;
                    }
                    LiveAvatarEnterHelper.LIZLLL(aweme, c1281390jLC, context, interfaceC927160a7r, str);
                }
            }

            @Override // X.InterfaceC2270331Dmu
            public final void onFail(int i) {
                liveLogParam.LIZ(Integer.valueOf(i), "error_code");
                LiveOuterService.LLLLLLIL().LLIIIJ();
                C921650Zyy.LIZ.LIZIZ("livesdk_plugin_dialog_load_fail", liveLogParam);
                LiveOuterService.LLLLLLIL().LLIILZL();
                C2329561G0p c2329561G0p = C2329561G0p.LIZ;
                LiveOuterService.LLLLLLIL().LLIILZL();
                c2329561G0p.LIZLLL(c1281390jLC);
            }
        }, c1281390jLC);
    }
}
