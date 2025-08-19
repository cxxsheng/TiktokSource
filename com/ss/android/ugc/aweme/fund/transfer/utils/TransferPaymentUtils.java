package com.ss.android.ugc.aweme.fund.transfer.utils;

import X.C0FF8;
import X.C0FQE;
import X.C1280830jKI;
import X.C1726060uuP;
import X.C1754620veT;
import X.C23435090c;
import X.C559630LqQ;
import X.C568800MCl;
import android.os.Build;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.ttcjpayapi.IH5PayCallback;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.caijing.sdk.biz.redpacket.CJRedPacketAPI;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService;
import com.ss.android.ugc.aweme.fund.transfer.TransferReceiveActivity;
import com.ss.android.ugc.aweme.fund.transfer.panel.TransferSendPanel;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.BoeUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS191S1200000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class TransferPaymentUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ() {
        TTCJPayUtils.Companion.getInstance().setObserver(null);
    }

    public static Map LIZ() {
        boolean zIsJailBroken;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("did", TeaAgent.getServerDeviceId());
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        linkedHashMap.put("channel", appContextManager.getChannel());
        linkedHashMap.put("iid", DeviceRegisterManager.getInstallId());
        linkedHashMap.put("app_name", appContextManager.getAppName());
        linkedHashMap.put("platform", "3");
        linkedHashMap.put("device_id", TeaAgent.getServerDeviceId());
        linkedHashMap.put("device_type", Build.MODEL);
        linkedHashMap.put("device_platform", "android");
        linkedHashMap.put("version_code", String.valueOf(appContextManager.getVersionCode()));
        linkedHashMap.put("aid", String.valueOf(appContextManager.getAppId()));
        linkedHashMap.put("os_api", String.valueOf(Build.VERSION.SDK_INT));
        linkedHashMap.put("os_version", Build.VERSION.RELEASE);
        linkedHashMap.put(Constants.PHONE_BRAND, Build.MANUFACTURER);
        String str = ProfileManager.VERSION;
        linkedHashMap.put("biometric_params", ProfileManager.VERSION);
        linkedHashMap.put("merchant_id", "1200007749");
        StringBuilder sb = new StringBuilder();
        sb.append(UIUtils.getScreenHeight(appContextManager.getApplicationContext()));
        sb.append('*');
        sb.append(UIUtils.getScreenWidth(appContextManager.getApplicationContext()));
        linkedHashMap.put("resolution", sb.toString());
        try {
            zIsJailBroken = CJRedPacketAPI.b.isJailBroken();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fun.tra.ut.tra10", "burisi", "java/lang/Throwable", ProfileManager.VERSION);
            zIsJailBroken = false;
        }
        if (!zIsJailBroken) {
            str = "2";
        }
        linkedHashMap.put("is_jailbreak", str);
        return linkedHashMap;
    }

    public static String LJ(int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("merchant_id", "1200007749");
            jSONObject2.put(Constants.APP_ID, "800077499468");
            jSONObject.put("track_info", jSONObject2);
            if (i == CJPayService.CJPayLoading.getValue()) {
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("loading_style", "breathe");
                jSONObject3.put("loading_style_info", jSONObject4);
                jSONObject.put("sdk_show_info", jSONObject3);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.tra.ut.tra10", "gext1", "org/json/JSONException", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public static void LJI(TransferReceiveActivity ctx, String verifyInfo) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(verifyInfo, "verifyInfo");
        if (StringUtilsKt.isNonNullOrEmpty(verifyInfo)) {
            TTCJPayUtils tTCJPayUtilsLIZLLL = LIZLLL(ctx, null);
            CJPayService cJPayService = CJPayService.CJPayCheckFace;
            tTCJPayUtilsLIZLLL.pay(verifyInfo, cJPayService.getValue(), "", "", LJ(cJPayService.getValue()), "from_native", null);
            return;
        }
        DuxToast.showText(ctx, C23435090c.LIZJ(R.string.__res_0x7f11480f));
    }

    public static void LJII(BaseImSlideActivity ctx, String url) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(url, "url");
        if (!StringsKt__StringsJVMKt.startsWith$default(url, "sslocal://cjpay", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(url, "http", false, 2, null)) {
            C1726060uuP.LIZJ(url, "transfer_h5", "smart_router");
        } else {
            LIZLLL(ctx, null).openH5(url, "", "0", null, null);
        }
    }

    public static String LJFF(String str, String str2) {
        String str3 = str;
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        String strReplace$default = StringsKt__StringsJVMKt.replace$default("https://f-cashloan.snssdk.com/identify_interact/view/index?verify_token={verify_token}&verify_id={verify_id}&start_time={start_time}", "{verify_token}", str3, false, 4, (Object) null);
        if (str2 != null) {
            str4 = str2;
        }
        String strReplace$default2 = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(strReplace$default, "{verify_id}", str4, false, 4, (Object) null), "{start_time}", String.valueOf(System.currentTimeMillis()), false, 4, (Object) null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal://cjpay?url=");
        sb.append(URLEncoder.encode(strReplace$default2, "UTF-8"));
        sb.append("&fullpage=0&cj_disable_close=1&back_hook_action=1");
        return StringBuilderCache.release(sb);
    }

    public static void LJIIIZ(BaseImSlideActivity ctx, boolean z) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        JSONObject jSONObject = new JSONObject();
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        try {
            jSONObject.put("loading_status", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.tra.ut.tra10", "sdyloa", "org/json/JSONException", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
        }
        TTCJPayUtils companion = TTCJPayUtils.Companion.getInstance();
        companion.setContext(ctx);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        CJPayService cJPayService = CJPayService.CJPayLoading;
        companion.pay(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, cJPayService.getValue(), "", "", LJ(cJPayService.getValue()), null);
    }

    public static TTCJPayUtils LIZLLL(BaseImSlideActivity baseImSlideActivity, final TransferSendPanel transferSendPanel) {
        String str;
        String str2;
        int i;
        TTCJPayUtils companion = TTCJPayUtils.Companion.getInstance();
        companion.setContext(baseImSlideActivity);
        companion.setAid(String.valueOf(AppContextManager.INSTANCE.getAppId()));
        if (BoeUtils.inst().isEnableBoe()) {
            str = "800010000020019";
        } else {
            str = "8020230613826820";
        }
        companion.setMerchantId(str);
        if (BoeUtils.inst().isEnableBoe()) {
            str2 = "TNA202006191744033192820237";
        } else {
            str2 = "NA202306131055387359220737";
        }
        companion.setAppId(str2);
        companion.setDid(TeaAgent.getServerDeviceId());
        if (BoeUtils.inst().isEnableBoe()) {
            i = 2;
        } else {
            i = 1;
        }
        companion.setServerType(i);
        companion.setRiskInfoParams(LIZ());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            String strLIZLLL = C1280830jKI.LIZLLL();
            if (strLIZLLL == null) {
                strLIZLLL = "";
            }
            linkedHashMap.put("sessionid", strLIZLLL);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.tra.ut.tra10", "bulogi", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
        }
        companion.setLoginToken(linkedHashMap);
        companion.setObserver(new TTCJPayObserver() { // from class: X.1AZ5
            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public final void onMonitor(String str3, int i2, JSONObject jSONObject) {
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public final void onWebViewInit(WeakReference<WebView> weakReference) {
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public final void onPayCallback(TTCJPayResult tTCJPayResult) {
                Integer numValueOf;
                C1AZ7 c1az7;
                String strLIZ;
                if (tTCJPayResult != null && (numValueOf = Integer.valueOf(tTCJPayResult.getCode())) != null) {
                    if (numValueOf.intValue() == 0) {
                        C1AZ7 c1az72 = transferSendPanel;
                        if (c1az72 != null) {
                            c1az72.LIZ();
                            return;
                        }
                        return;
                    }
                    if (numValueOf.intValue() == 101) {
                        C1AZ7 c1az73 = transferSendPanel;
                        if (c1az73 == null) {
                            return;
                        }
                        c1az73.LIZIZ();
                        return;
                    }
                    if (numValueOf.intValue() == 102) {
                        C1AZ7 c1az74 = transferSendPanel;
                        if (c1az74 == null) {
                            return;
                        }
                        c1az74.LIZLLL(null);
                        return;
                    }
                    if (numValueOf.intValue() == 103) {
                        C1AZ7 c1az75 = transferSendPanel;
                        if (c1az75 == null) {
                            return;
                        }
                        c1az75.LIZLLL(null);
                        return;
                    }
                    if (numValueOf.intValue() == 104) {
                        C1AZ7 c1az76 = transferSendPanel;
                        if (c1az76 == null) {
                            return;
                        }
                        c1az76.LIZJ();
                        return;
                    }
                    if (numValueOf == null) {
                        return;
                    }
                    if (numValueOf.intValue() == 105) {
                        Map<String, String> callBackInfo = tTCJPayResult.getCallBackInfo();
                        if (callBackInfo == null || (strLIZ = callBackInfo.get("msg")) == null || strLIZ.length() <= 0) {
                            strLIZ = C23435090c.LIZ(R.string.__res_0x7f11480e);
                        }
                        C1AZ7 c1az77 = transferSendPanel;
                        if (c1az77 == null) {
                            return;
                        }
                        c1az77.LIZLLL(strLIZ);
                        return;
                    }
                    if (numValueOf.intValue() == 106) {
                        return;
                    }
                    if (numValueOf.intValue() == 107) {
                        C1AZ7 c1az78 = transferSendPanel;
                        if (c1az78 == null) {
                            return;
                        }
                        c1az78.LIZLLL(C23435090c.LIZ(R.string.__res_0x7f11480e));
                        return;
                    }
                    if (numValueOf.intValue() == 108) {
                        C1AZ7 c1az79 = transferSendPanel;
                        if (c1az79 == null) {
                            return;
                        }
                        c1az79.LIZLLL(C23435090c.LIZ(R.string.__res_0x7f11480e));
                        return;
                    }
                    if (numValueOf.intValue() == 109) {
                        C1AZ7 c1az710 = transferSendPanel;
                        if (c1az710 == null) {
                            return;
                        }
                        c1az710.LIZLLL(C23435090c.LIZ(R.string.__res_0x7f11480f));
                        return;
                    }
                    if (numValueOf.intValue() == 112) {
                        C1AZ7 c1az711 = transferSendPanel;
                        if (c1az711 == null) {
                            return;
                        }
                        c1az711.LIZLLL(C23435090c.LIZ(R.string.__res_0x7f11480e));
                        return;
                    }
                    if (numValueOf.intValue() != 110 || (c1az7 = transferSendPanel) == null) {
                        return;
                    }
                    c1az7.LJ();
                }
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public void onEvent(String str3, Map<String, String> map) {
                Map<String, String> linkedHashMap2 = map;
                if (str3 != null) {
                    if (linkedHashMap2 == null) {
                        linkedHashMap2 = new LinkedHashMap<>();
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(str3, linkedHashMap2, "com.ss.android.ugc.aweme.fund.transfer.utils.TransferPaymentUtils", "com.ss.android.ugc.aweme.fund.transfer.utils.TransferPaymentUtils$generateTTCJPayUtils$1", "onEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
                }
            }
        });
        return companion;
    }

    public static void LJIIIIZZ(BaseImSlideActivity ctx, String url, int i, final Function2 function2) throws JSONException {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(url, "url");
        if (!StringsKt__StringsJVMKt.startsWith$default(url, "sslocal://cjpay", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(url, "http", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(url, "https", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(url, "sslocal://webcast_lynxview", false, 2, null)) {
            C1726060uuP.LIZJ(url, "transfer_h5", "smart_router");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("schema", url);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.tra.ut.tra10", "opsch", "org/json/JSONException", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
        }
        LIZLLL(ctx, null).pay(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), i, "", "", LJ(i), new IH5PayCallback() { // from class: X.0IQK
            @Override // com.android.ttcjpaysdk.ttcjpayapi.IH5PayCallback
            public final void onResult(int i2, String str) {
                Function2<Integer, String, Unit> function22 = function2;
                if (function22 != null) {
                    function22.invoke(Integer.valueOf(i2), str);
                }
            }
        });
    }

    public static Pair LIZIZ(FragmentActivity activity, Conversation conversation, String teaSource, boolean z, String entrance) {
        Boolean boolValueOf;
        List<String> urlList;
        Object objFirstOrNull;
        UrlModel avatarSmall;
        List<String> urlList2;
        Object objFirstOrNull2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(teaSource, "teaSource");
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        ALambdaS191S1200000_31 aLambdaS191S1200000_31 = new ALambdaS191S1200000_31(activity, conversation, teaSource, 2);
        Integer numValueOf = Integer.valueOf(R.string.__res_0x7f114c06);
        if (conversation != null && conversation.getConversationShortId() > 0 && conversation.getMemberCount() > 0) {
            long jLJ = C1754620veT.LJ(conversation.getConversationId());
            Object obj = "";
            if (Intrinsics.areEqual(entrance, "wallet")) {
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZ.LIZ = String.valueOf(jLJ);
                c0ff8.LIZ.LIZIZ = ConversationExtKt.LJIJ(conversation);
                c0ff8.LIZ.LJ = "TransferChannel";
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
                IMUser iMUserLJJ = IMUserRepository.LJJ(c0ff8.LIZ);
                Boolean bool = Boolean.TRUE;
                if (iMUserLJJ != null && (avatarSmall = iMUserLJJ.getAvatarSmall()) != null && (urlList2 = avatarSmall.getUrlList()) != null && (objFirstOrNull2 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlList2)) != null) {
                    obj = objFirstOrNull2;
                }
                return new Pair(bool, obj);
            }
            if (jLJ <= 0) {
                return (Pair) aLambdaS191S1200000_31.invoke(numValueOf, "uid <= 0");
            }
            String strValueOf = String.valueOf(jLJ);
            if (C568800MCl.LJII(strValueOf)) {
                return (Pair) aLambdaS191S1200000_31.invoke(numValueOf, "uid is self");
            }
            if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                return (Pair) aLambdaS191S1200000_31.invoke(Integer.valueOf(R.string.__res_0x7f114c32), "TeenModeON");
            }
            C0FF8 c0ff82 = new C0FF8();
            c0ff82.LIZ.LIZ = strValueOf;
            c0ff82.LIZ.LIZIZ = ConversationExtKt.LJIJ(conversation);
            c0ff82.LIZ.LJ = "TransferChannel";
            c0ff82.LIZIZ(UserRequestParam.Scene.CACHE);
            IMUser iMUserLJJ2 = IMUserRepository.LJJ(c0ff82.LIZ);
            if (iMUserLJJ2 == null) {
                return (Pair) aLambdaS191S1200000_31.invoke(numValueOf, "imUser == null");
            }
            User userLIZIZ = C0FQE.LIZIZ();
            IEnterpriseService iEnterpriseServiceLJJJJLL = EnterpriseServiceImpl.LJJJJLL();
            if (!iEnterpriseServiceLJJJJLL.LIZLLL(userLIZIZ)) {
                IMUser.Companion.getClass();
                if (!iEnterpriseServiceLJJJJLL.LIZLLL(IMUser.Companion.LIZLLL(iMUserLJJ2)) && !z) {
                    if (iMUserLJJ2.getFollowStatus() != 2) {
                        if (iMUserLJJ2.getFollowStatus() == 1) {
                            List<Long> roleIds = iMUserLJJ2.getRoleIds();
                            if (roleIds == null || !roleIds.contains(19L)) {
                                return (Pair) aLambdaS191S1200000_31.invoke(Integer.valueOf(R.string.__res_0x7f114c0e), "FOLLOW_ONE，N_K_FANS");
                            }
                        } else if (iMUserLJJ2.getFollowerStatus() == 1) {
                            List<Long> roleIds2 = userLIZIZ.getRoleIds();
                            if (roleIds2 == null || !roleIds2.contains(19L)) {
                                return (Pair) aLambdaS191S1200000_31.invoke(Integer.valueOf(R.string.__res_0x7f114c0d), "FOLLOWER_FOLLOWED，N_K_FANS");
                            }
                        } else {
                            List<Long> roleIds3 = iMUserLJJ2.getRoleIds();
                            if (roleIds3 != null && roleIds3.contains(19L)) {
                                return (Pair) aLambdaS191S1200000_31.invoke(Integer.valueOf(R.string.__res_0x7f114c0d), "FOLLOW_NO, K_FANS");
                            }
                            return (Pair) aLambdaS191S1200000_31.invoke(Integer.valueOf(R.string.__res_0x7f114c0e), "need follow each");
                        }
                    }
                    Boolean bool2 = Boolean.TRUE;
                    UrlModel avatarSmall2 = iMUserLJJ2.getAvatarSmall();
                    if (avatarSmall2 != null && (urlList = avatarSmall2.getUrlList()) != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlList)) != null) {
                        obj = objFirstOrNull;
                    }
                    return new Pair(bool2, obj);
                }
            }
            return (Pair) aLambdaS191S1200000_31.invoke(Integer.valueOf(R.string.__res_0x7f114c05), "isEnterprise");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("conversation invalid: ");
        Long lValueOf = null;
        if (conversation != null) {
            boolValueOf = Boolean.valueOf(conversation.isTemp());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(", ");
        if (conversation != null) {
            lValueOf = Long.valueOf(conversation.getConversationShortId());
        }
        sb.append(lValueOf);
        return (Pair) aLambdaS191S1200000_31.invoke(numValueOf, StringBuilderCache.release(sb));
    }
}
