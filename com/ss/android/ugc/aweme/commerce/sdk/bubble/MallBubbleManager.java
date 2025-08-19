package com.ss.android.ugc.aweme.commerce.sdk.bubble;

import X.AbstractC1022410cbU;
import X.C028B;
import X.C0O3V;
import X.C1022180cb7;
import X.C1022190cb8;
import X.C1D5G;
import X.C1FB0;
import X.C2306731FAu;
import X.C2306751FAw;
import X.C2306761FAx;
import X.InterfaceC1005100c9Z;
import X.InterfaceC2306631FAk;
import X.InterfaceC2306641FAl;
import android.net.Uri;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.BubbleCarryInfo;
import com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.MallBubbleMessage;
import com.ss.android.ugc.aweme.commerce.mall.homepage.model.CompensationSource;
import com.ss.android.ugc.aweme.commerce.mall.homepage.model.RequestSource;
import com.ss.android.ugc.aweme.commerce.sdk.bubble.MallBubbleFailType;
import com.ss.android.ugc.aweme.commerce.sdk.bubble.MallBubbleManager;
import com.ss.android.ugc.aweme.commerce.sdk.bubble.api.MallBubbleReportApi;
import com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabAbility;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Single;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class MallBubbleManager {
    public static final MallBubbleManager LIZ = new MallBubbleManager();
    public static C0O3V LIZIZ;
    public static BubbleCarryInfo LIZJ;
    public static BubbleCarryInfo LIZLLL;
    public static BubbleCarryInfo LJ;
    public static boolean LJFF;
    public static boolean LJI;
    public static String LJII;

    public static void LJFF() {
        C0O3V c0o3v = LIZIZ;
        if (c0o3v != null) {
            MallBubbleMessage mallBubbleMessage = c0o3v.LIZIZ;
            BubbleCarryInfo bubbleCarryInfo = c0o3v.LIZ;
            if (bubbleCarryInfo != null && !bubbleCarryInfo.isConsumed() && mallBubbleMessage != null) {
                MallTabAbility.LIZJ(new C2306751FAw(null, mallBubbleMessage.getText(), mallBubbleMessage.getRedTextComponentId(), null, RequestSource.NORMAL_MESSAGE_LEAVE_MALL.getSource(), AFLambdaS368S0000000_14.get$arr$(242), null, null, null, 1992));
            }
        }
    }

    public static void LJII() {
        C0O3V c0o3v;
        BubbleCarryInfo bubbleCarryInfo;
        BubbleCarryInfo bubbleCarryInfo2;
        if (!LJI && (c0o3v = LIZIZ) != null && (bubbleCarryInfo = c0o3v.LIZ) != null && !bubbleCarryInfo.isConsumed()) {
            C0O3V c0o3v2 = LIZIZ;
            if (c0o3v2 != null) {
                bubbleCarryInfo2 = c0o3v2.LIZ;
            } else {
                bubbleCarryInfo2 = null;
            }
            LIZJ = bubbleCarryInfo2;
            LIZLLL = bubbleCarryInfo2;
            LJ = bubbleCarryInfo2;
        }
    }

    public static void LIZ() {
        BubbleCarryInfo bubbleCarryInfo = LIZJ;
        if (bubbleCarryInfo != null && bubbleCarryInfo.getSkipUrl().length() > 0) {
            LIZ.getClass();
            SmartRouter.buildRoute(AppContextManager.INSTANCE.getApplicationContext(), LIZJ(bubbleCarryInfo).toString()).open();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MallBubbleManager consumeBubbleByRouter msgSubType=");
            sb.append(bubbleCarryInfo.getMsgSubType());
            ALog.i("mall_message", StringBuilderCache.release(sb));
            bubbleCarryInfo.setConsumed(true);
            C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
            if (mPFHomeTabBubbleAbility != null) {
                mPFHomeTabBubbleAbility.Bh1("homepage_mall");
                return;
            }
            return;
        }
        LIZJ = null;
    }

    public static Uri LIZIZ() {
        BubbleCarryInfo bubbleCarryInfo = LIZJ;
        if (bubbleCarryInfo != null && bubbleCarryInfo.getSkipUrl().length() > 0) {
            LIZ.getClass();
            Uri uriLIZJ = LIZJ(bubbleCarryInfo);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MallBubbleManager consumeBubbleByUri msgSubType=");
            sb.append(bubbleCarryInfo.getMsgSubType());
            ALog.i("mall_message", StringBuilderCache.release(sb));
            bubbleCarryInfo.setConsumed(true);
            C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
            if (mPFHomeTabBubbleAbility != null) {
                mPFHomeTabBubbleAbility.Bh1("homepage_mall");
            }
            return uriLIZJ;
        }
        LIZJ = null;
        return null;
    }

    public static String LIZLLL() {
        String enterWithToast;
        String toastText;
        String strIsToastShowing;
        if (LIZJ == null) {
            return null;
        }
        JsonObject jsonObject = new JsonObject();
        BubbleCarryInfo bubbleCarryInfo = LIZJ;
        String str = "0";
        if (bubbleCarryInfo == null || (enterWithToast = bubbleCarryInfo.getEnterWithToast()) == null) {
            enterWithToast = "0";
        }
        jsonObject.addProperty("current_toast_type", enterWithToast);
        BubbleCarryInfo bubbleCarryInfo2 = LIZJ;
        if (bubbleCarryInfo2 == null || (toastText = bubbleCarryInfo2.getToastText()) == null) {
            toastText = "";
        }
        jsonObject.addProperty("current_toast_text", toastText);
        BubbleCarryInfo bubbleCarryInfo3 = LIZJ;
        if (bubbleCarryInfo3 != null && (strIsToastShowing = bubbleCarryInfo3.isToastShowing()) != null) {
            str = strIsToastShowing;
        }
        jsonObject.addProperty("is_toast_showing", str);
        return GsonProtectorUtils.toJson(new Gson(), (JsonElement) jsonObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIIZZ() {
        /*
            Method dump skipped, instructions count: 538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.bubble.MallBubbleManager.LJIIIIZZ():void");
    }

    public static boolean LJI(long j) {
        BubbleCarryInfo bubbleCarryInfo;
        String skipUrl;
        BubbleCarryInfo bubbleCarryInfo2 = LIZJ;
        if (bubbleCarryInfo2 != null && !bubbleCarryInfo2.showRedBadge() && j > 0 && j - bubbleCarryInfo2.getClickTabDismissTimestamp() > 1000) {
            LIZJ = null;
        }
        BubbleCarryInfo bubbleCarryInfo3 = LIZJ;
        if (bubbleCarryInfo3 != null && !bubbleCarryInfo3.isConsumed() && (bubbleCarryInfo = LIZJ) != null && (skipUrl = bubbleCarryInfo.getSkipUrl()) != null && skipUrl.length() > 0) {
            return true;
        }
        return false;
    }

    public static String LJ(boolean z) {
        BubbleCarryInfo bubbleCarryInfo;
        if (z) {
            bubbleCarryInfo = LJ;
        } else {
            bubbleCarryInfo = LIZLLL;
        }
        if (bubbleCarryInfo != null) {
            try {
                Gson gson = new Gson();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("enter_with_toast", bubbleCarryInfo.getEnterWithToast());
                linkedHashMap.put("is_toast_showing", bubbleCarryInfo.isToastShowing());
                String toastText = bubbleCarryInfo.getToastText();
                String str = "";
                if (toastText == null) {
                    toastText = "";
                }
                linkedHashMap.put("toast_text", toastText);
                String enterMethod = bubbleCarryInfo.getEnterMethod();
                if (enterMethod != null) {
                    str = enterMethod;
                }
                linkedHashMap.put("enter_method", str);
                linkedHashMap.put("duration_gap", Long.valueOf(System.currentTimeMillis() - bubbleCarryInfo.getShowTimestamp()));
                return gson.toJson(linkedHashMap);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.bub.mal11", "gxtabtoai", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Result.m1865boximpl(objCreateFailure);
                return null;
            }
        }
        return null;
    }

    public static Uri LIZJ(BubbleCarryInfo bubbleCarryInfo) {
        boolean z;
        String skipUrl;
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(new Pair("enter_with_toast", bubbleCarryInfo.getEnterWithToast()), new Pair("toast_msg_sub_type", bubbleCarryInfo.getMsgSubType()), new Pair("is_toast_showing", bubbleCarryInfo.isToastShowing()), new Pair("toast_msg_text", bubbleCarryInfo.getToastText()), new Pair("toast_msg_img", bubbleCarryInfo.getToastImg()));
        String enterMethod = bubbleCarryInfo.getEnterMethod();
        if (enterMethod != null && enterMethod.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            mapMutableMapOf.put("enter_method", enterMethod);
        }
        String enterFrom = bubbleCarryInfo.getEnterFrom();
        if (enterFrom != null && enterFrom.length() != 0) {
            mapMutableMapOf.put("enter_from", enterFrom);
        }
        Gson gson = new Gson();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_with_toast", bubbleCarryInfo.getEnterWithToast());
        linkedHashMap.put("is_toast_showing", bubbleCarryInfo.isToastShowing());
        String toastText = bubbleCarryInfo.getToastText();
        String str = "";
        if (toastText == null) {
            toastText = "";
        }
        linkedHashMap.put("toast_text", toastText);
        String enterMethod2 = bubbleCarryInfo.getEnterMethod();
        if (enterMethod2 != null) {
            str = enterMethod2;
        }
        linkedHashMap.put("enter_method", str);
        linkedHashMap.put("duration_gap", Long.valueOf(System.currentTimeMillis() - bubbleCarryInfo.getShowTimestamp()));
        mapMutableMapOf.put("xtab_toast_info", GsonProtectorUtils.toJson(gson, linkedHashMap));
        if (bubbleCarryInfo.isStrongEffect()) {
            skipUrl = bubbleCarryInfo.getStrongEffectSkipUrl();
            if (skipUrl.length() == 0) {
                skipUrl = bubbleCarryInfo.getSkipUrl();
            }
        } else {
            skipUrl = bubbleCarryInfo.getSkipUrl();
        }
        Uri uri = Uri.parse(skipUrl);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        return C028B.LIZLLL(uri, mapMutableMapOf);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0c9Z, X.1FAs] */
    public static void LJIIIZ(final MallBubbleMessage message) {
        final AbstractC1022410cbU c1022180cb7;
        List<String> urlList;
        String str;
        final RequestSource requestSource = RequestSource.NORMAL_MESSAGE;
        CompensationSource compensationSource = CompensationSource.NOT_COMPENSATION;
        C2306731FAu.LIZLLL(message, requestSource, compensationSource);
        String source = requestSource.getSource();
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(source, "source");
        MallBubbleFailType mallBubbleFailTypeLIZIZ = C1FB0.LIZIZ(message);
        if (mallBubbleFailTypeLIZIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("show bubble fail on check bubble frequency, reason=");
            sb.append(mallBubbleFailTypeLIZIZ.getMessage());
            sb.append(", bubbleId=");
            sb.append(message.hashCode());
            ALog.i("mall_message", StringBuilderCache.release(sb));
            C2306731FAu.LIZJ(message, source, compensationSource, mallBubbleFailTypeLIZIZ.getMessage());
            return;
        }
        if (mallBubbleFailTypeLIZIZ != null) {
            return;
        }
        MallBubbleMessage.Icon icon = message.getIcon();
        if (icon != null && (urlList = icon.getUrlList()) != null && (str = (String) CollectionsKt___CollectionsKt.getOrNull(urlList, 0)) != null) {
            c1022180cb7 = new C1022190cb8("homepage_mall", message.getShowSeconds(), null, str, null, message.getText(), 20);
            c1022180cb7.LIZ(message.getBubbleComponentId());
            c1022180cb7.LIZLLL = false;
        } else {
            c1022180cb7 = new C1022180cb7("homepage_mall", message.getText(), 5);
            c1022180cb7.LIZ(message.getBubbleComponentId());
            c1022180cb7.LIZJ = message.getShowSeconds();
            c1022180cb7.LIZLLL = false;
        }
        final ?? r1 = new InterfaceC1005100c9Z() { // from class: X.1FAs
            @Override // X.InterfaceC1005100c9Z
            public final void LIZ() {
                String str2;
                MallBubbleManager mallBubbleManager = MallBubbleManager.LIZ;
                MallBubbleMessage mallBubbleMessage = message;
                BubbleCarryInfo bubbleCarryInfo = MallBubbleManager.LIZJ;
                if (bubbleCarryInfo != null) {
                    mallBubbleManager.getClass();
                    bubbleCarryInfo.setEnterMethod("click_ecom_tab_toast");
                }
                mallBubbleManager.getClass();
                MallBubbleManager.LIZ();
                C1FB9 c1fb9 = new C1FB9();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(mallBubbleMessage.getMsgType());
                sb2.append('_');
                sb2.append(mallBubbleMessage.getMsgSubType());
                c1fb9.LJFF = StringBuilderCache.release(sb2);
                c1fb9.LJI = mallBubbleMessage.getText();
                Map<String, String> extra = mallBubbleMessage.getExtra();
                String str3 = "";
                Object objLJ = null;
                if (extra != null) {
                    objLJ = C589700Mxp.LJ("", "bsk", extra);
                }
                if ((objLJ instanceof String) && (str2 = (String) objLJ) != null) {
                    str3 = str2;
                }
                c1fb9.LJII = str3;
                c1fb9.LJIIIIZZ = mallBubbleMessage.getBubbleComponentId();
                c1fb9.LJI();
            }

            @Override // X.InterfaceC1005100c9Z
            public final void onDismiss() {
                Integer numLIZIZ;
                MallBubbleManager mallBubbleManager = MallBubbleManager.LIZ;
                MallBubbleMessage mallBubbleMessage = message;
                mallBubbleManager.getClass();
                MallBubbleManager.LJI = false;
                BubbleCarryInfo bubbleCarryInfo = MallBubbleManager.LIZJ;
                if (bubbleCarryInfo != null && System.currentTimeMillis() - bubbleCarryInfo.getShowTimestamp() <= mallBubbleMessage.getShowSeconds() * 1000) {
                    BubbleCarryInfo bubbleCarryInfo2 = MallBubbleManager.LIZJ;
                    if (bubbleCarryInfo2 != null) {
                        bubbleCarryInfo2.setClickTabDismissTimestamp(System.currentTimeMillis());
                        return;
                    }
                    return;
                }
                BubbleCarryInfo bubbleCarryInfo3 = MallBubbleManager.LIZJ;
                if (bubbleCarryInfo3 != null) {
                    bubbleCarryInfo3.setStrongEffect(false);
                    bubbleCarryInfo3.setToastShowing("0");
                    bubbleCarryInfo3.setEnterFrom(null);
                    bubbleCarryInfo3.setEnterMethod(null);
                }
                if (!C0NA8.LJ() && ((numLIZIZ = C0NA8.LIZIZ()) == null || numLIZIZ.intValue() != 3)) {
                    MallTabAbility.LIZJ(new C2306751FAw(null, null, mallBubbleMessage.getRedDotComponentId(), null, "normal_message", null, null, null, null, 1992));
                    if (C0NA8.LJFF()) {
                        MallBubbleManager.LIZJ = null;
                    }
                } else {
                    MallBubbleManager.LIZJ = null;
                }
                MallBubbleManager.LJII();
            }

            @Override // X.InterfaceC1005100c9Z
            public final void onShow() {
                String enterFrom;
                Object objLJ;
                String jSONString;
                Single<CommerceBaseResponse> singleTriggerMallReport;
                Single singleIo2main;
                String str2;
                String str3;
                List<String> urlList2;
                MallBubbleManager mallBubbleManager = MallBubbleManager.LIZ;
                MallBubbleMessage mallBubbleMessage = message;
                mallBubbleManager.getClass();
                boolean z = true;
                MallBubbleManager.LJI = true;
                if (mallBubbleMessage.getSkipUrl().length() <= 0) {
                    z = false;
                }
                String str4 = "";
                List<String> urlList3 = null;
                if (z) {
                    Integer msgShowType = mallBubbleMessage.getMsgShowType();
                    String skipUrl = mallBubbleMessage.getSkipUrl();
                    String strongEffectSkipUrl = mallBubbleMessage.getStrongEffectSkipUrl();
                    if (strongEffectSkipUrl == null) {
                        strongEffectSkipUrl = "";
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(mallBubbleMessage.getMsgType());
                    sb2.append('_');
                    sb2.append(mallBubbleMessage.getMsgSubType());
                    String strRelease = StringBuilderCache.release(sb2);
                    String strValueOf = String.valueOf(mallBubbleMessage.getMsgSubType());
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("ecom_tab_toast_message_");
                    sb3.append(mallBubbleMessage.getMsgType());
                    sb3.append('_');
                    sb3.append(mallBubbleMessage.getMsgSubType());
                    String strRelease2 = StringBuilderCache.release(sb3);
                    String text = mallBubbleMessage.getText();
                    MallBubbleMessage.Icon icon2 = mallBubbleMessage.getIcon();
                    if (icon2 != null && (urlList2 = icon2.getUrlList()) != null) {
                        str3 = (String) CollectionsKt___CollectionsKt.getOrNull(urlList2, 0);
                    } else {
                        str3 = null;
                    }
                    BubbleCarryInfo bubbleCarryInfo = new BubbleCarryInfo(msgShowType, strRelease2, null, skipUrl, true, strongEffectSkipUrl, strRelease, strValueOf, str3, text, jCurrentTimeMillis, ProfileManager.VERSION, false, 0L);
                    MallBubbleManager.LIZJ = bubbleCarryInfo;
                    MallBubbleManager.LIZLLL = bubbleCarryInfo;
                    MallBubbleManager.LJ = bubbleCarryInfo;
                }
                C1BT3 c1bt3 = C1BT2.LIZ;
                BubbleCarryInfo bubbleCarryInfo2 = MallBubbleManager.LIZJ;
                if (bubbleCarryInfo2 != null) {
                    enterFrom = bubbleCarryInfo2.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                C1BT2.LIZ.LJII(enterFrom);
                C1FB0.LIZJ(mallBubbleMessage);
                C1FBA c1fba = new C1FBA();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(mallBubbleMessage.getMsgType());
                sb4.append('_');
                sb4.append(mallBubbleMessage.getMsgSubType());
                c1fba.LJFF = StringBuilderCache.release(sb4);
                c1fba.LJI = mallBubbleMessage.getText();
                Map<String, String> extra = mallBubbleMessage.getExtra();
                if (extra != null) {
                    objLJ = C589700Mxp.LJ("", "bsk", extra);
                } else {
                    objLJ = null;
                }
                if ((objLJ instanceof String) && (str2 = (String) objLJ) != null) {
                    str4 = str2;
                }
                c1fba.LJII = str4;
                c1fba.LJIIIIZZ = mallBubbleMessage.getBubbleComponentId();
                Map<String, String> logExtra = mallBubbleMessage.getLogExtra();
                if (logExtra != null) {
                    jSONString = FormatExtensionKtKt.toJSONString(logExtra);
                } else {
                    jSONString = null;
                }
                c1fba.LIZIZ("log_extra", jSONString);
                c1fba.LJI();
                C2282241EEp c2282241EEp = new C2282241EEp();
                c2282241EEp.LJ = String.valueOf(mallBubbleMessage.getMsgType());
                c2282241EEp.LJFF = String.valueOf(mallBubbleMessage.getMsgSubType());
                c2282241EEp.LJI = Boolean.TRUE;
                c2282241EEp.LJI();
                C1F9Y c1f9y = MallBubbleReportApi.LIZ;
                Long lValueOf = Long.valueOf(mallBubbleMessage.getMsgType());
                Long lValueOf2 = Long.valueOf(mallBubbleMessage.getMsgSubType());
                String text2 = mallBubbleMessage.getText();
                MallBubbleMessage.Icon icon3 = mallBubbleMessage.getIcon();
                if (icon3 != null) {
                    urlList3 = icon3.getUrlList();
                }
                String json = GsonUtil.toJson(urlList3);
                String json2 = GsonUtil.toJson(mallBubbleMessage.getExtra());
                Long lValueOf3 = Long.valueOf(System.currentTimeMillis());
                String str5 = MallBubbleManager.LJII;
                c1f9y.getClass();
                try {
                    if (C01ZB.LIZ) {
                        singleTriggerMallReport = ((MallBubbleReportApi) ECNetworkService.INSTANCE.create("https://ecom.snssdk.com", MallBubbleReportApi.class)).triggerMallReportDylite(lValueOf, lValueOf2, text2, json, json2, lValueOf3, str5, 0);
                    } else {
                        singleTriggerMallReport = ((MallBubbleReportApi) ECNetworkService.INSTANCE.create("https://ecom.snssdk.com", MallBubbleReportApi.class)).triggerMallReport(lValueOf, lValueOf2, text2, json, json2, lValueOf3, str5, 0);
                    }
                    if (singleTriggerMallReport != null && (singleIo2main = SchedulerUtilKt.io2main(singleTriggerMallReport)) != null) {
                        singleIo2main.subscribe();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.bub.api.mal38", "trimalr", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("triggerMallReport error message:");
                    sb5.append(e.getMessage());
                    ALog.e("mall_message", StringBuilderCache.release(sb5));
                }
            }

            @Override // X.InterfaceC1005100c9Z
            public final void onFail(String failMessage) {
                Intrinsics.checkNotNullParameter(failMessage, "failMessage");
                MallBubbleManager mallBubbleManager = MallBubbleManager.LIZ;
                MallBubbleMessage mallBubbleMessage = message;
                mallBubbleManager.getClass();
                MallBubbleManager.LJI = false;
                C2282241EEp c2282241EEp = new C2282241EEp();
                c2282241EEp.LJ = String.valueOf(mallBubbleMessage.getMsgType());
                c2282241EEp.LJFF = String.valueOf(mallBubbleMessage.getMsgSubType());
                c2282241EEp.LJI = Boolean.FALSE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("MainFrame_");
                sb2.append(failMessage);
                c2282241EEp.LJII = StringBuilderCache.release(sb2);
                c2282241EEp.LJI();
            }
        };
        MallTabAbility.LIZLLL(new C2306761FAx(message, c1022180cb7, r1, compensationSource, new InterfaceC2306641FAl() { // from class: X.1FAy
            @Override // X.InterfaceC2306641FAl
            public final void LIZ() {
                MallBubbleMessage mallBubbleMessage = message;
                RequestSource requestSource2 = requestSource;
                CompensationSource compensationSource2 = CompensationSource.MAIN_FRAMEWORK;
                C2306731FAu.LIZLLL(mallBubbleMessage, requestSource2, compensationSource2);
                if (!C0NA8.LJ()) {
                    MallTabAbility.LIZLLL(new C2306761FAx(message, c1022180cb7, r1, compensationSource2, null, requestSource, 208));
                    return;
                }
                C2306731FAu.LIZJ(message, requestSource.getSource(), compensationSource2, MallBubbleFailType.MALL_VISIBLE.getMessage());
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("MallBubbleManager tryToShowBubble onCompensate bubbleId=");
                sb2.append(message.hashCode());
                sb2.append(", mallTabSelected, discard bubble!!!");
                ALog.i("mall_message", StringBuilderCache.release(sb2));
            }
        }, requestSource, 192));
    }

    public static void LJIIJ(final MallBubbleMessage message) {
        final RequestSource requestSource = RequestSource.NORMAL_MESSAGE;
        CompensationSource compensationSource = CompensationSource.NOT_COMPENSATION;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(requestSource, "requestSource");
        Intrinsics.checkNotNullParameter(compensationSource, "compensationSource");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("EVENT_ORIGIN_FEATURE", "TMEAI");
        linkedHashMap.put("source", requestSource.getSource());
        linkedHashMap.put("compensation_source", compensationSource.getSource());
        linkedHashMap.putAll(C2306731FAu.LIZ(message));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ecom_mall_try_show_badge", linkedHashMap, "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabMobHelper", "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabMobHelper", "reportMallDotTryShow", "(Lcom/ss/android/ugc/aweme/commerce/mall/homepage/bubble/MallBubbleMessage;Lcom/ss/android/ugc/aweme/commerce/mall/homepage/model/RequestSource;Lcom/ss/android/ugc/aweme/commerce/mall/homepage/model/CompensationSource;)V", "0");
        String source = requestSource.getSource();
        Intrinsics.checkNotNullParameter(source, "source");
        MallBubbleFailType mallBubbleFailTypeLIZIZ = C1FB0.LIZIZ(message);
        if (mallBubbleFailTypeLIZIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("show badge fail on check message frequency, reason=");
            sb.append(mallBubbleFailTypeLIZIZ.getMessage());
            sb.append(", messageId=");
            sb.append(message.hashCode());
            ALog.i("mall_message", StringBuilderCache.release(sb));
            String failReason = mallBubbleFailTypeLIZIZ.getMessage();
            Intrinsics.checkNotNullParameter(failReason, "failReason");
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("EVENT_ORIGIN_FEATURE", "TMEAI");
            linkedHashMap2.put("source", source);
            linkedHashMap2.putAll(C2306731FAu.LIZ(message));
            linkedHashMap2.put(MiPushCommandMessage.KEY_REASON, failReason);
            linkedHashMap2.put("compensation_source", compensationSource.getSource());
            linkedHashMap2.put("interceptor", "mall");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ecom_mall_fail_show_badge", linkedHashMap2, "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabMobHelper", "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabMobHelper", "reportMallDotFailShow", "(Lcom/ss/android/ugc/aweme/commerce/mall/homepage/bubble/MallBubbleMessage;Ljava/lang/String;Lcom/ss/android/ugc/aweme/commerce/mall/homepage/model/CompensationSource;Ljava/lang/String;Ljava/lang/String;)V", "0");
            return;
        }
        if (mallBubbleFailTypeLIZIZ != null) {
            return;
        }
        final String text = message.getText();
        if (text.length() == 0) {
            return;
        }
        final ALambdaS934S0100000_50 aLambdaS934S0100000_50 = new ALambdaS934S0100000_50(message, 137);
        MallTabAbility.LIZJ(new C2306751FAw(null, text, message.getRedTextComponentId(), null, requestSource.getSource(), aLambdaS934S0100000_50, new InterfaceC2306631FAk() { // from class: X.1FAr
            @Override // X.InterfaceC2306631FAk
            public final void LIZ() {
                if (!C0NA8.LJ()) {
                    MallTabAbility.LIZJ(new C2306751FAw(null, text, message.getRedTextComponentId(), null, requestSource.getSource(), aLambdaS934S0100000_50, null, CompensationSource.MAIN_FRAMEWORK, message, 840));
                }
            }
        }, null, message, 392));
    }
}
