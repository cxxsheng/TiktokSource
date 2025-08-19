package com.im.platform.aweme.ug;

import X.C0I3S;
import X.C1120360f9T;
import X.C1123410fEO;
import X.C1250890iY0;
import X.C1252790ib4;
import X.C15H2;
import X.C464450I3c;
import X.C464620I3t;
import X.InterfaceC1110430etS;
import X.InterfaceC1120380f9V;
import X.InterfaceC1123430fEQ;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.RemoteViews;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.diafrequency.DialogFrequencyServiceImpl;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.desktopguide.requestmethod.DesktopAppServiceImpl;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.bytedance.ug.sdk.luckydog.api.depend.container.callback.IDoActionRequestCallback;
import com.example.ug.explore.api.DialogKey;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.deeplink.DeepLinkEnv$FromScene;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.widgetguide.IMFloatGuideVideoPlayerManager;
import com.ss.android.ugc.aweme.im.sdk.module.widget.IMFriendsWidgetProvider;
import com.ss.android.ugc.aweme.im.sdk.module.widget.IMStreakPetWidgetProvider;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetGuideHelper;
import com.ss.android.ugc.aweme.setting.services.DiskCacheService;
import com.ss.android.ugc.aweme.task.core.api.IUploadCallback;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.route_monitor.RouteMonitorManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class UgAbilityImpl implements InterfaceC1123430fEQ {
    public static IMFloatGuideVideoPlayerManager LIZIZ;
    public static final UgAbilityImpl LIZ = new UgAbilityImpl();
    public static final Function0<String> LIZJ = AFLambdaS321S0000000_23.get$arr$(130);

    @Override // X.InterfaceC1123430fEQ
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1123430fEQ
    public final void LJIL() {
    }

    @Override // X.InterfaceC1123430fEQ
    public final Class<?> LIZJ() {
        return IMStreakPetWidgetProvider.class;
    }

    @Override // X.InterfaceC1123430fEQ
    public final Class<?> LJ() {
        return IMFriendsWidgetProvider.class;
    }

    @Override // X.InterfaceC1123430fEQ
    public final void LIZ() {
        C0I3S.LJIIJJI(AppWidgetKey.IM_FRIEND_WIDGET, "guide_pop", new Bundle());
    }

    @Override // X.InterfaceC1123430fEQ
    public final double LJI() {
        return DiskCacheService.LJII().LIZLLL();
    }

    @Override // X.InterfaceC1123430fEQ
    public final boolean LJIIIIZZ() {
        return DialogFrequencyServiceImpl.LIZLLL().LIZ(DialogKey.DIALOG_PUSH_NOTICE_MESSAGE, true);
    }

    @Override // X.InterfaceC1123430fEQ
    public final void LJIIJJI() {
        C0I3S.LJIILIIL(AppWidgetKey.IM_FRIEND_WIDGET, "", new Bundle());
    }

    @Override // X.InterfaceC1123430fEQ
    public final long LJIILLIIL() {
        return DiskCacheService.LJII().LIZJ();
    }

    @Override // X.InterfaceC1123430fEQ
    public final boolean LJIJI() {
        return DialogFrequencyServiceImpl.LIZLLL().LIZ(DialogKey.DIALOG_PUSH_NOTICE_FRIEND, true);
    }

    @Override // X.InterfaceC1123430fEQ
    public final double LJFF(String cleanScene) {
        Intrinsics.checkNotNullParameter(cleanScene, "cleanScene");
        return DiskCacheService.LJII().LJ(cleanScene, null);
    }

    @Override // X.InterfaceC1123430fEQ
    public final void LJIJJ(String clickTarget) {
        Intrinsics.checkNotNullParameter(clickTarget, "clickTarget");
        C0I3S.LJIIIZ(AppWidgetKey.IM_FRIEND_WIDGET, "guide_pop", clickTarget, new Bundle());
    }

    @Override // X.InterfaceC1123430fEQ
    public final void LIZIZ(String enterFrom) {
        C1123410fEO listener = ImStreakPetWidgetGuideHelper.LIZJ;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(listener, "listener");
        DesktopAppServiceImpl.LJIIZILJ().LIZLLL("im_streak_pet_widget", enterFrom);
        DesktopAppServiceImpl.LJIIZILJ().LJIILIIL("im_streak_pet_widget", enterFrom, new InterfaceC1110430etS() { // from class: X.0evf
            public final /* synthetic */ InterfaceC1111810evg a = ImStreakPetWidgetGuideHelper.LIZJ;

            @Override // X.InterfaceC1110430etS
            public final void LJIILIIL(C1110350etK sceneInfo) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
            }

            @Override // X.InterfaceC1110430etS
            public final void LJIJI(C1110240et9 desktopAppStatusChangeInfo) {
                JSONObject jSONObject;
                Intrinsics.checkNotNullParameter(desktopAppStatusChangeInfo, "desktopAppStatusChangeInfo");
                String str = desktopAppStatusChangeInfo.LIZIZ;
                String str2 = desktopAppStatusChangeInfo.LIZJ;
                String str3 = desktopAppStatusChangeInfo.LJII;
                String str4 = "";
                if (str3 == null) {
                    str3 = "";
                }
                String str5 = desktopAppStatusChangeInfo.LJIIIIZZ;
                if (str5 != null) {
                    str4 = str5;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("zyh widget onDesktopAppStatusChange ");
                sb.append(str);
                sb.append(' ');
                sb.append(str2);
                sb.append(' ');
                sb.append(str3);
                sb.append(' ');
                sb.append(str4);
                IMLog.LIZ(StringBuilderCache.release(sb));
                InterfaceC1111810evg interfaceC1111810evg = this.a;
                HashMap<String, String> map = desktopAppStatusChangeInfo.LJIIIZ;
                if (map != null) {
                    jSONObject = FormatExtensionKtKt.toJSONObject(map);
                } else {
                    jSONObject = null;
                }
                interfaceC1111810evg.LIZJ(new C1120360f9T(str3, str4, null, jSONObject, null, null, null, str2, str, 92));
            }

            @Override // X.InterfaceC1110430etS
            public final void LIZIZ(C1110350etK c1110350etK, String str) {
                C1105450elQ.LJFF(c1110350etK, str);
            }

            @Override // X.InterfaceC1110430etS
            public final void LJ(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
                C1105450elQ.LJ(c1110350etK, c1110230et8);
            }

            @Override // X.InterfaceC1110430etS
            public final void LJFF(C1110350etK c1110350etK, C1110250etA c1110250etA) {
                C1105450elQ.LIZLLL(c1110350etK, c1110250etA);
            }

            @Override // X.InterfaceC1110430etS
            public final void LJIILLIIL(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
                C1105450elQ.LIZIZ(c1110350etK, c1110230et8);
            }

            @Override // X.InterfaceC1110430etS
            public final void LJII(C1110350etK sceneInfo, C1110230et8 desktopAppStrategyInfo) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(desktopAppStrategyInfo, "desktopAppStrategyInfo");
                C1105450elQ.LIZJ(sceneInfo, desktopAppStrategyInfo);
                InterfaceC1111810evg interfaceC1111810evg = this.a;
                DesktopRequestData desktopRequestData = sceneInfo.LIZLLL;
                String str = desktopRequestData.LIZ;
                String enterFrom2 = desktopRequestData.getEnterFrom();
                DesktopRequestData desktopRequestData2 = sceneInfo.LIZLLL;
                interfaceC1111810evg.LIZ(new C1120360f9T(str, enterFrom2, desktopRequestData2.LIZJ, desktopRequestData2.LJI, desktopRequestData2.LIZLLL, desktopRequestData2.LJ, null, null, null, 448));
            }

            @Override // X.InterfaceC1110430etS
            public final void LJIILJJIL(C1110350etK sceneInfo, C1110250etA desktopAppGuideClickInfo) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(desktopAppGuideClickInfo, "desktopAppGuideClickInfo");
                C1105450elQ.LIZ(sceneInfo, desktopAppGuideClickInfo);
                InterfaceC1111810evg interfaceC1111810evg = this.a;
                DesktopRequestData desktopRequestData = sceneInfo.LIZLLL;
                String str = desktopRequestData.LIZ;
                String enterFrom2 = desktopRequestData.getEnterFrom();
                DesktopRequestData desktopRequestData2 = sceneInfo.LIZLLL;
                interfaceC1111810evg.LIZIZ(new C1120360f9T(str, enterFrom2, desktopRequestData2.LIZJ, desktopRequestData2.LJI, desktopRequestData2.LIZLLL, desktopRequestData2.LJ, desktopAppGuideClickInfo.LIZJ, null, null, 384));
            }
        });
    }

    @Override // X.InterfaceC1123430fEQ
    public final void LJIILJJIL(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (LIZIZ == null) {
            LIZIZ = new IMFloatGuideVideoPlayerManager(activity);
        }
        IMFloatGuideVideoPlayerManager iMFloatGuideVideoPlayerManager = LIZIZ;
        if (iMFloatGuideVideoPlayerManager != null && iMFloatGuideVideoPlayerManager.LJFF()) {
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.setFlags(268435456);
            intent.addCategory("android.intent.category.HOME");
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
            return;
        }
        IMFloatGuideVideoPlayerManager iMFloatGuideVideoPlayerManager2 = LIZIZ;
        if (iMFloatGuideVideoPlayerManager2 != null) {
            iMFloatGuideVideoPlayerManager2.LJIIJ();
        }
    }

    @Override // X.InterfaceC1123430fEQ
    public final void LJIIZILJ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (!Intrinsics.areEqual(from, C15H2.LJFF) && !Intrinsics.areEqual(from, C15H2.LJI)) {
            if (Intrinsics.areEqual(from, "homepage_familiar")) {
                DialogFrequencyServiceImpl.LIZLLL().LIZJ(DialogKey.DIALOG_PUSH_NOTICE_FRIEND);
                return;
            }
            return;
        }
        DialogFrequencyServiceImpl.LIZLLL().LIZJ(DialogKey.DIALOG_PUSH_NOTICE_MESSAGE);
    }

    @Override // X.InterfaceC1123430fEQ
    public final void LJIIIZ(int i, RemoteViews remoteView) {
        Intrinsics.checkNotNullParameter(remoteView, "remoteView");
        C464620I3t.LJ(i, remoteView, null);
    }

    @Override // X.InterfaceC1123430fEQ
    public final void LJIIJ(Activity activity, Intent intent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        DeepLinkServiceImpl.LIZ().deeplink(activity, intent, DeepLinkEnv$FromScene.IM);
    }

    @Override // X.InterfaceC1123430fEQ
    public final void LJIILIIL(Map<Object, ? extends Object> params, final InterfaceC1120380f9V uploadCallback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(uploadCallback, "uploadCallback");
        TaskServiceImpl.LJJII().LJJIFFI(params, new IUploadCallback() { // from class: X.0f9S
            @Override // com.ss.android.ugc.aweme.task.core.api.IUploadCallback
            public final void LIZ(Integer num, List list, List list2, boolean z) {
                InterfaceC1120380f9V interfaceC1120380f9V = uploadCallback;
                if (list2 != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        Intrinsics.checkNotNullParameter(it.next(), "<this>");
                        arrayList.add(new C1120390f9W());
                    }
                }
                interfaceC1120380f9V.LIZ(num, list, z);
            }

            @Override // com.ss.android.ugc.aweme.task.core.api.IUploadCallback
            public final void uploadTaskResult2(boolean z, List<String> list, List<C1105170eky> list2, Integer num, String str) {
                InterfaceC1120380f9V interfaceC1120380f9V = uploadCallback;
                if (list2 != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        Intrinsics.checkNotNullParameter(it.next(), "<this>");
                        arrayList.add(new C1120390f9W());
                    }
                }
                interfaceC1120380f9V.LIZIZ(z, num, str);
            }
        }, "https://activity-ag.awemeughun.com", "/aweme/ug/task/do_action");
    }

    @Override // X.InterfaceC1123430fEQ
    public final void LJIJJLI(int i, Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        AFLambdaS309S0000000_12 aFLambdaS309S0000000_12 = AFLambdaS309S0000000_12.get$arr$(44);
        AppWidgetUtils.LIZ.getClass();
        C464450I3c c464450I3cLIZJ = AppWidgetUtils.LIZJ();
        AppWidgetKey appWidgetKey = AppWidgetKey.STREAK_PET_WIDGET;
        String str = (String) aFLambdaS309S0000000_12.invoke();
        c464450I3cLIZJ.getClass();
        C464450I3c.LIZ(i, intent, appWidgetKey, "desktop_widget", str, null);
    }

    @Override // X.InterfaceC1123430fEQ
    public final void LJIILL(C1120360f9T requestData, boolean z) {
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        String str = requestData.LIZ;
        String str2 = requestData.LIZIZ;
        String str3 = requestData.LIZJ;
        String str4 = requestData.LIZLLL;
        String str5 = requestData.LJ;
        JSONObject jSONObject = requestData.LJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Default_");
        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
        if (strTryGetDeviceId == null) {
            strTryGetDeviceId = "empty";
        }
        sb.append(strTryGetDeviceId);
        sb.append('_');
        sb.append(System.currentTimeMillis());
        DesktopRequestData desktopRequestData = new DesktopRequestData(str, str2, str3, str4, str5, StringBuilderCache.release(sb), jSONObject);
        DesktopAppManager.INSTANCE.getClass();
        DesktopAppManager.LJIIZILJ(z, desktopRequestData);
    }

    @Override // X.InterfaceC1123430fEQ
    public final void LJIIL(int i, String source, Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(source, "source");
        AppWidgetUtils.LIZ.getClass();
        C464450I3c c464450I3cLIZJ = AppWidgetUtils.LIZJ();
        AppWidgetKey appWidgetKey = AppWidgetKey.IM_FRIEND_WIDGET;
        String strInvoke = LIZJ.invoke();
        c464450I3cLIZJ.getClass();
        C464450I3c.LIZ(i, intent, appWidgetKey, "desktop_widget", strInvoke, source);
    }

    @Override // X.InterfaceC1123430fEQ
    public final void LJIJ(Context context, Intent mockIntent, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mockIntent, "mockIntent");
        Intrinsics.checkNotNullParameter(intent, "intent");
        C1252790ib4 c1252790ib4LJI = RouteMonitorManager.LJIIJJI.LJI();
        if (c1252790ib4LJI != null) {
            c1252790ib4LJI.LJ(context, mockIntent, context.getPackageManager().resolveActivity(mockIntent, 0));
        }
        String strLJ = C1250890iY0.LJ(mockIntent);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkAndPickEnterFrom putSessionToIntent, session = ");
        sb.append(strLJ);
        IMLog.i(StringBuilderCache.release(sb));
        C1250890iY0.LJIIIIZZ(intent, strLJ);
    }

    @Override // X.InterfaceC1123430fEQ
    public final void LJII(String str, String str2, String str3, final InterfaceC1120380f9V uploadCallback) throws JSONException {
        Intrinsics.checkNotNullParameter(uploadCallback, "uploadCallback");
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("group", str2);
        jSONObject.putOpt("task_id", str);
        LuckyDogSDK.doActionWithToken(str3, String.valueOf(System.currentTimeMillis()), "", jSONObject, new IDoActionRequestCallback() { // from class: X.0f9R
            @Override // com.bytedance.ug.sdk.luckydog.api.depend.container.callback.IDoActionRequestCallback
            public final void onSuccess(JSONObject jSONObject2) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                String strOptString;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LuckyDogSDK do_action success, data = ");
                if (jSONObject2 != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                } else {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                }
                sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                IMLog.i("mango/do_action", StringBuilderCache.release(sb));
                int iOptInt = -1;
                if (jSONObject2 != null) {
                    iOptInt = jSONObject2.optInt("status_code", -1);
                }
                String str4 = "网络错误，请重试～";
                if (jSONObject2 != null && (strOptString = jSONObject2.optString("msg", "网络错误，请重试～")) != null) {
                    str4 = strOptString;
                }
                List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                CollectionsKt__CollectionsKt.emptyList();
                uploadCallback.LIZ(Integer.valueOf(iOptInt), listEmptyList, true);
                uploadCallback.LIZIZ(true, Integer.valueOf(iOptInt), str4);
            }

            @Override // com.bytedance.ug.sdk.luckydog.api.depend.container.callback.IDoActionRequestCallback
            public final void onFailed(int i, String str4) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LuckyDogSDK do_action error, status_code = ");
                sb.append(i);
                sb.append(", err_message = ");
                sb.append(str4);
                IMLog.i("mango/do_action", StringBuilderCache.release(sb));
                List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                CollectionsKt__CollectionsKt.emptyList();
                uploadCallback.LIZ(Integer.valueOf(i), listEmptyList, false);
                uploadCallback.LIZIZ(false, Integer.valueOf(i), str4);
            }
        });
    }
}
