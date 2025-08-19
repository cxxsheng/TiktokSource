package com.bytedance.ies.ugc.aweme.novelapi.jsb;

import X.C1519890pXs;
import X.C807920Vfv;
import X.InterfaceC537170KvI;
import Y.ACListenerS555S0100000_31;
import Y.ACListenerS568S0100000_50;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.webkit.WebView;
import androidx.collection.RenamedLruCache;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.novelapi.INovelService;
import com.bytedance.ies.ugc.aweme.novelapi.NovelServiceProxy;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.novel.NovelJSBService;
import com.bytedance.novel.NovelProfileService;
import com.bytedance.novel.open_novel_api.container.INovelJSBService;
import com.bytedance.novel.open_novel_api.profile.INovelProfileService;
import com.bytedance.novel.open_novel_api.service.INovelHomepageService;
import com.bytedance.novel.open_novel_impl.service.NovelHomepageServiceDefault;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.ClientKey;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgToken;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.UserService_extension;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.ALambdaS949S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class NovelMethodProxy {
    public static final NovelMethodProxy LIZ = new NovelMethodProxy();
    public static final NovelStorageJsBridge LIZIZ = new NovelStorageJsBridge();

    public static Activity LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextThemeWrapper) {
            ContextWrapper contextWrapper = (ContextWrapper) context;
            if (contextWrapper.getBaseContext() instanceof Activity) {
                Context baseContext = contextWrapper.getBaseContext();
                Intrinsics.checkNotNull(baseContext, "null cannot be cast to non-null type android.app.Activity");
                return (Activity) baseContext;
            }
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity);
        return currentActivity;
    }

    public static void LIZLLL(InterfaceC537170KvI interfaceC537170KvI, JSONObject jSONObject) {
        String strOptString = jSONObject.optString("key");
        if (!jSONObject.optBoolean("disk_storage", true)) {
            synchronized (LIZIZ) {
                if (strOptString != null) {
                    NovelStorageJsBridge.LIZ.getValue().remove(strOptString);
                }
            }
            return;
        }
        C807920Vfv.LIZ.LIZ.erase(strOptString);
        if (interfaceC537170KvI != null) {
            interfaceC537170KvI.onSuccess(null);
        }
    }

    public static void LIZIZ(InterfaceC537170KvI interfaceC537170KvI, JSONObject jSONObject) throws JSONException {
        String strOptString = jSONObject.optString("key");
        if (!jSONObject.optBoolean("disk_storage", true)) {
            String str = "";
            synchronized (LIZIZ) {
                if (strOptString != null) {
                    String str2 = NovelStorageJsBridge.LIZ.getValue().get(strOptString);
                    if (str2 != null) {
                        str = str2;
                    }
                } else {
                    str = "";
                }
            }
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("status", 0);
                jSONObject2.put("value", str);
                if (interfaceC537170KvI != null) {
                    interfaceC537170KvI.onSuccess(jSONObject2);
                    return;
                }
                return;
            }
            if (interfaceC537170KvI != null) {
                interfaceC537170KvI.onFailed(0, "value为空");
                return;
            }
            return;
        }
        String strLIZ = C807920Vfv.LIZ.LIZ(strOptString, "");
        if (!TextUtils.isEmpty(strLIZ)) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("status", 0);
            jSONObject3.put("value", strLIZ);
            if (interfaceC537170KvI != null) {
                interfaceC537170KvI.onSuccess(jSONObject3);
                return;
            }
            return;
        }
        if (interfaceC537170KvI == null) {
            return;
        }
        interfaceC537170KvI.onFailed(0, "value为空");
    }

    public static void LJ(InterfaceC537170KvI interfaceC537170KvI, JSONObject jSONObject) {
        String strOptString = jSONObject.optString("key");
        String strOptString2 = jSONObject.optString("data");
        if (!jSONObject.optBoolean("disk_storage", true)) {
            synchronized (LIZIZ) {
                if (strOptString != null) {
                    RenamedLruCache<String, String> value = NovelStorageJsBridge.LIZ.getValue();
                    if (strOptString2 == null) {
                        strOptString2 = "";
                    }
                    value.put(strOptString, strOptString2);
                }
            }
            return;
        }
        if (C807920Vfv.LIZ.LIZIZ(strOptString, strOptString2)) {
            if (interfaceC537170KvI != null) {
                interfaceC537170KvI.onSuccess(null);
            }
        } else {
            if (interfaceC537170KvI == null) {
                return;
            }
            interfaceC537170KvI.onFailed(0, "");
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Type inference failed for: r0v139, types: [T, kotlin.Unit] */
    public static void LIZJ(String func, JSONObject jSONObject, InterfaceC537170KvI interfaceC537170KvI, WebView webView, View view, Context context, a containerDelegate) {
        int i;
        ContentResolver contentResolver;
        boolean zIsLogin;
        boolean z;
        int i2;
        INovelJSBService iNovelJSBServiceLIZIZ;
        String url;
        List<CardEntry> list;
        ListIterator<CardEntry> listIterator;
        Object tabExtra;
        String url2;
        Activity activityLIZ;
        Intrinsics.checkNotNullParameter(func, "func");
        Intrinsics.checkNotNullParameter(containerDelegate, "containerDelegate");
        if (jSONObject == null) {
            return;
        }
        Object obj = "";
        switch (func.hashCode()) {
            case -1917511336:
                if (func.equals("novel.showProfileEntry")) {
                    ALog.i("NovelMethodProxy", "refreshNovelEntry queryUser novel ");
                    IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
                    if (iAccountUserServiceUserService != null) {
                        iAccountUserServiceUserService.queryUser("NovelMethod_AddBookShelf");
                    }
                    ProfileServiceImpl.LIZ().refreshUserProfile(null);
                    return;
                }
                break;
            case -1144845516:
                if (func.equals("app.getCategoryWebExt")) {
                    if (interfaceC537170KvI == null) {
                        return;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    String strOptString = jSONObject.optString("category");
                    if (strOptString != null && strOptString.length() != 0) {
                        INovelHomepageService iNovelHomepageServiceLIZ = NovelHomepageServiceDefault.LIZ();
                        if (iNovelHomepageServiceLIZ != null && (tabExtra = iNovelHomepageServiceLIZ.getTabExtra(strOptString)) != null) {
                            obj = tabExtra;
                        }
                        jSONObject2.put("data", obj);
                    }
                    interfaceC537170KvI.onRawSuccess(jSONObject2);
                    return;
                }
                break;
            case -1131553763:
                if (func.equals("novel.hideProfileEntry")) {
                    try {
                        OfgToken ofgToken = new OfgToken(ClientKey.Novel);
                        IAccountUserService iAccountUserServiceUserService2 = AccountProxyService.userService();
                        Intrinsics.checkNotNullExpressionValue(iAccountUserServiceUserService2, "userService(...)");
                        User curUser = UserService_extension.getCurUser(iAccountUserServiceUserService2, ofgToken);
                        if (curUser == null || (list = curUser.cardEntries) == null || (listIterator = list.listIterator()) == null) {
                            return;
                        }
                        while (listIterator.hasNext()) {
                            if (Intrinsics.areEqual(listIterator.next().cardCategory, "novel")) {
                                listIterator.remove();
                            }
                        }
                        return;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.nov1.js.nov4", "remnovent1", "java/lang/Throwable", ProfileManager.VERSION);
                        ALog.e("NovelMethodProxy", "removeNovelEntry " + th.getMessage());
                        return;
                    }
                }
                break;
            case -866226415:
                if (func.equals("updateWapStayPageArg")) {
                    return;
                }
                break;
            case -626379726:
                if (func.equals("app.getStorage")) {
                    LIZIZ(interfaceC537170KvI, jSONObject);
                    return;
                }
                break;
            case -557546554:
                if (func.equals("novel.close")) {
                    if (context == null) {
                        return;
                    }
                    Activity activityLIZ2 = LIZ(context);
                    INovelService iNovelServiceLIZ = NovelServiceProxy.LIZ();
                    if (!iNovelServiceLIZ.isInit()) {
                        Context applicationContext = activityLIZ2.getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                        iNovelServiceLIZ.init(applicationContext);
                    }
                    if (webView != null) {
                        url = webView.getUrl();
                    } else {
                        url = null;
                    }
                    if (iNovelServiceLIZ.onWebCloseCalled(activityLIZ2, url)) {
                        return;
                    }
                    activityLIZ2.finish();
                    return;
                }
                break;
            case -431732425:
                if (func.equals("novel.getStorage")) {
                    LIZIZ(interfaceC537170KvI, jSONObject);
                    return;
                }
                break;
            case -208290750:
                if (func.equals("showSharePanel")) {
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INovelJSBService.class, false);
                    if (serviceFromMap != null) {
                        iNovelJSBServiceLIZIZ = (INovelJSBService) serviceFromMap;
                    } else {
                        iNovelJSBServiceLIZIZ = NovelJSBService.LIZIZ();
                    }
                    iNovelJSBServiceLIZIZ.LIZ(context, webView, new ALambdaS928S0100000_44(interfaceC537170KvI, 14), jSONObject);
                    return;
                }
                break;
            case -50795446:
                if (func.equals("app.removeStorage")) {
                    LIZLLL(interfaceC537170KvI, jSONObject);
                    return;
                }
                break;
            case 92899676:
                if (func.equals("alert")) {
                    String strOptString2 = jSONObject.optString(MiPushMessage.KEY_TITLE);
                    String strOptString3 = jSONObject.optString("message");
                    String strOptString4 = jSONObject.optString("confirm_text");
                    String strOptString5 = jSONObject.optString("cancel_text");
                    DmtDialog.Builder builder = new DmtDialog.Builder(context);
                    builder.setTitle(strOptString2);
                    builder.setMessage(strOptString3);
                    builder.setPositiveButton(strOptString4, new ACListenerS568S0100000_50(interfaceC537170KvI, 0));
                    builder.setNegativeButton(strOptString5, new ACListenerS555S0100000_31(interfaceC537170KvI, 2));
                    builder.create().showDmtDialog().setCancelable(false);
                    return;
                }
                break;
            case 117110869:
                if (func.equals("novel.getCurrentNovelInfo")) {
                    INovelService iNovelServiceLIZ2 = NovelServiceProxy.LIZ();
                    if (!iNovelServiceLIZ2.isInit()) {
                        iNovelServiceLIZ2.init(AppContextManager.INSTANCE.getApplicationContext());
                    }
                    if (interfaceC537170KvI == null) {
                        return;
                    }
                    interfaceC537170KvI.onRawSuccess(iNovelServiceLIZ2.getCurrentNovelInfo());
                    return;
                }
                break;
            case 118118420:
                if (func.equals("is_login")) {
                    try {
                        OfgToken ofgToken2 = new OfgToken(ClientKey.Novel);
                        IAccountUserService iAccountUserServiceUserService3 = AccountProxyService.userService();
                        Intrinsics.checkNotNullExpressionValue(iAccountUserServiceUserService3, "userService(...)");
                        zIsLogin = UserService_extension.isLogin(iAccountUserServiceUserService3, ofgToken2);
                        z = false;
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.ie.u.aw.nov1.js.nov4", "islog", "java/lang/Throwable", ProfileManager.VERSION);
                        ALog.e("NovelMethodProxy", "[isLogin] " + th2.getMessage());
                        zIsLogin = false;
                        z = true;
                    }
                    JSONObject jSONObject3 = new JSONObject();
                    if (zIsLogin) {
                        i2 = 1;
                        jSONObject3.put("is_login", 1);
                    } else {
                        i2 = 1;
                        jSONObject3.put("is_login", 0);
                    }
                    if (z) {
                        jSONObject3.put("ofg_error", i2);
                    }
                    if (interfaceC537170KvI == null) {
                        return;
                    }
                    interfaceC537170KvI.onSuccess(jSONObject3);
                    return;
                }
                break;
            case 120623625:
                if (func.equals("impression")) {
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("novel_impression", jSONObject, "com.bytedance.ies.ugc.aweme.novelapi.jsb.NovelMethodProxy", "com.bytedance.ies.ugc.aweme.novelapi.jsb.NovelMethodProxy", "impression", "(Lorg/json/JSONObject;Lcom/ss/android/ugc/aweme/bullet/bridge/BaseBridgeMethod$IReturn;)V", "0");
                    if (interfaceC537170KvI == null) {
                        return;
                    }
                    interfaceC537170KvI.onSuccess(null);
                    return;
                }
                break;
            case 184496982:
                if (func.equals("getSystemBrightness")) {
                    if (context != null && (contentResolver = context.getContentResolver()) != null) {
                        int i3 = Settings.System.getInt(contentResolver, "screen_brightness");
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("brightness", i3);
                        if (interfaceC537170KvI == null) {
                            return;
                        }
                        interfaceC537170KvI.onSuccess(jSONObject4);
                        return;
                    }
                    if (interfaceC537170KvI == null) {
                        return;
                    }
                    interfaceC537170KvI.onFailed(0, "error");
                    return;
                }
                break;
            case 216239514:
                if (func.equals("hideLoading")) {
                    return;
                }
                break;
            case 252403371:
                if (func.equals("checkAssets")) {
                    return;
                }
                break;
            case 481099045:
                if (func.equals("novel.removeStorage")) {
                    LIZLLL(interfaceC537170KvI, jSONObject);
                    return;
                }
                break;
            case 724809599:
                if (func.equals("showLoading")) {
                    return;
                }
                break;
            case 738724675:
                if (func.equals("disableDragBack")) {
                    return;
                }
                break;
            case 769171603:
                if (func.equals("sendNotification")) {
                    String strOptString6 = jSONObject.optString("type");
                    String strOptString7 = jSONObject.optString("data");
                    Intrinsics.checkNotNull(strOptString6);
                    containerDelegate.sendEvent(strOptString6, new JSONObject(strOptString7));
                    NovelServiceProxy.LIZ().sendEvent(jSONObject);
                    if (!TextUtils.isEmpty(strOptString6)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("javascript:window.onNotificationReceived && onNotificationReceived(\"");
                        sb.append(strOptString6);
                        sb.append("\", \"");
                        sb.append(strOptString7);
                        sb.append("\")");
                        C1519890pXs.LIZ(webView, StringBuilderCache.release(sb));
                    }
                    if (interfaceC537170KvI == null) {
                        return;
                    }
                    interfaceC537170KvI.onSuccess(null);
                    return;
                }
                break;
            case 929178457:
                if (func.equals("getStatusBarInfo")) {
                    if (context == null) {
                        return;
                    }
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put("is_enable", true);
                    jSONObject5.put("height", StatusBarUtil.LIZ(-1));
                    Intent intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                    Intrinsics.checkNotNull(intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver);
                    int intExtra = intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getIntExtra("level", -1);
                    int intExtra2 = intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getIntExtra("scale", -1);
                    if (intExtra < 0 || intExtra2 < 0) {
                        intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                        Intrinsics.checkNotNull(intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver);
                        intExtra = intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getIntExtra("level", -1);
                        intExtra2 = intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getIntExtra("scale", -1);
                    }
                    float f = intExtra / intExtra2;
                    int intExtra3 = intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getIntExtra("status", -1);
                    if (intExtra3 != 2 && intExtra3 != 5) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                    jSONObject5.put("batteryState", i);
                    jSONObject5.put("batteryLevel", (int) (f * 100));
                    if (interfaceC537170KvI == null) {
                        return;
                    }
                    interfaceC537170KvI.onSuccess(jSONObject5);
                    return;
                }
                break;
            case 962943978:
                if (func.equals("novel.authorizeApp")) {
                    INovelProfileService iNovelProfileServiceLJ = NovelProfileService.LJ();
                    if (iNovelProfileServiceLJ == null) {
                        return;
                    }
                    iNovelProfileServiceLJ.LIZJ(context, jSONObject, new ALambdaS949S0100000_12(interfaceC537170KvI, 7));
                    return;
                }
                break;
            case 1310425510:
                if (func.equals("app.setStorage")) {
                    LJ(interfaceC537170KvI, jSONObject);
                    return;
                }
                break;
            case 1505072811:
                if (func.equals("novel.setStorage")) {
                    LJ(interfaceC537170KvI, jSONObject);
                    return;
                }
                break;
        }
        if (Intrinsics.areEqual(func, "is_visible") && context != null && (activityLIZ = LIZ(context)) != null && (activityLIZ instanceof IMainActivity)) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                if (interfaceC537170KvI != null) {
                    url2 = null;
                    interfaceC537170KvI.onSuccess(null, 0, "");
                } else {
                    url2 = null;
                }
                callResult.value = Unit.INSTANCE;
            } else {
                url2 = null;
            }
            callScope.getCallResult();
        } else {
            url2 = null;
        }
        INovelService iNovelServiceLIZ3 = NovelServiceProxy.LIZ();
        if (!iNovelServiceLIZ3.isInit()) {
            iNovelServiceLIZ3.init(AppContextManager.INSTANCE.getApplicationContext());
        }
        iNovelServiceLIZ3.callJS(func, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), webView, view, context, new ALambdaS912S0100000_28(interfaceC537170KvI, 8));
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        if (webView != null) {
            url2 = webView.getUrl();
        }
        iNovelServiceLIZ3.callJSWithUrl(func, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, url2);
    }
}
