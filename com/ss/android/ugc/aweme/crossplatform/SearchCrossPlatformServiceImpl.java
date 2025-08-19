package com.ss.android.ugc.aweme.crossplatform;

import X.C1191190gzi;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.content.DialogInterface;
import android.text.Html;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.sdk.webview.DMTJsBridge;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.brickinter.ISearchCrossPlatformService;
import com.ss.android.ugc.aweme.commercialize.egg.model.EasterEggPageParams;
import com.ss.android.ugc.aweme.commercialize.model.EasterEggInfo;
import com.ss.android.ugc.aweme.crossplatform.SearchMonitorServiceImpl;
import com.ss.android.ugc.aweme.crossplatform.SearchMonitorServiceImplDelegate;
import com.ss.android.ugc.aweme.discover.model.SearchPreventSuicide;
import com.ss.android.ugc.aweme.discover.model.tab.SearchTabJumpCenter;
import com.ss.android.ugc.aweme.discover.model.tab.SearchTabViewModel;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.detail.OnLoadMoreRequestMethod;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.detail.OpenDetailVideoListMethod;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.utils.SearchInternal;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.aweme.views.AwemeCommonDialog;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchCrossPlatformServiceImpl implements ISearchCrossPlatformService {
    public static volatile SearchCrossPlatformServiceImpl LIZ;

    public static SearchCrossPlatformServiceImpl LJIIIIZZ() {
        if (LIZ == null) {
            synchronized (SearchCrossPlatformServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SearchCrossPlatformServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.brickinter.ISearchCrossPlatformService
    public final void LJFF(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // com.ss.android.ugc.aweme.brickinter.ISearchCrossPlatformService
    public final void LJI() {
    }

    @Override // com.ss.android.ugc.aweme.brickinter.ISearchCrossPlatformService
    public final void LJII(String serviceName, String triggerFrom) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(triggerFrom, "triggerFrom");
    }

    @Override // com.ss.android.ugc.aweme.brickinter.ISearchCrossPlatformService
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.brickinter.ISearchCrossPlatformService
    public final boolean LJ() {
        return C1191190gzi.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.brickinter.ISearchCrossPlatformService
    public final void getSearchKeyword() {
    }

    public SearchCrossPlatformServiceImpl() {
        new ConcurrentHashMap();
    }

    public static ISearchCrossPlatformService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchCrossPlatformService.class, false);
        if (serviceFromMap != null) {
            return (ISearchCrossPlatformService) serviceFromMap;
        }
        return LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.brickinter.ISearchCrossPlatformService
    public final boolean LIZLLL(String channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        return GeckoUtils.checkIsExists(channel);
    }

    @Override // com.ss.android.ugc.aweme.brickinter.ISearchCrossPlatformService
    public final void LIZJ(DMTJsBridge dmtJsBridge, final WeakReference<Context> contextRef) {
        Intrinsics.checkNotNullParameter(dmtJsBridge, "dmtJsBridge");
        Intrinsics.checkNotNullParameter(contextRef, "contextRef");
        final IESJsBridge iesJsBridge = dmtJsBridge.getIesJsBridge();
        if (iesJsBridge != null) {
            dmtJsBridge.registerJavaMethod("openSearchItemList", new OpenDetailVideoListMethod(contextRef, iesJsBridge));
            dmtJsBridge.registerJavaMethod("searchItemListChange", new OnLoadMoreRequestMethod(iesJsBridge));
            dmtJsBridge.registerJavaMethod("searchKeywordChange", new BaseCommonJavaMethod(iesJsBridge) { // from class: X.0gbd
                @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    super.onStateChanged(lifecycleOwner, event);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(iesJsBridge);
                    Intrinsics.checkNotNullParameter(iesJsBridge, "bridge");
                }

                @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
                public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                    NextLiveData<C1175870gb0> nextLiveDataYk1;
                    if (jSONObject != null) {
                        try {
                            String strOptString = jSONObject.optString("enterFrom");
                            String strOptString2 = jSONObject.optString("keyword");
                            String strOptString3 = jSONObject.optString("type");
                            SearchResultParam searchResultParam = new SearchResultParam();
                            searchResultParam.setSearchFrom(strOptString);
                            searchResultParam.setKeyword(strOptString2);
                            Intrinsics.checkNotNull(searchResultParam);
                            EventBusWrapper.post(new C884830Ygg(searchResultParam));
                            SearchTabJumpCenter.INSTANCE.getClass();
                            SearchTabViewModel searchTabViewModelLIZ = SearchTabJumpCenter.LIZ();
                            if (searchTabViewModelLIZ != null && (nextLiveDataYk1 = searchTabViewModelLIZ.Yk1()) != null) {
                                Intrinsics.checkNotNull(strOptString3);
                                Intrinsics.checkNotNull(strOptString);
                                nextLiveDataYk1.setValue(new C1175870gb0(strOptString3, strOptString, false, null, 12));
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.sea369", "h", "java/lang/Exception", ProfileManager.VERSION);
                            C1166420gLl.LIZ(e, "SearchKeywordChangeMethod");
                            if (iReturn != null) {
                                iReturn.onFailed(0, e.getMessage());
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            return;
                        }
                    }
                    if (iReturn != null) {
                        iReturn.onSuccess(new JSONArray());
                    }
                }
            });
            dmtJsBridge.registerJavaMethod("showEasterEgg", new BaseCommonJavaMethod(contextRef, iesJsBridge) { // from class: X.0h24
                public final WeakReference<Context> a;

                @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    super.onStateChanged(lifecycleOwner, event);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(iesJsBridge);
                    Intrinsics.checkNotNullParameter(contextRef, "contextRef");
                    Intrinsics.checkNotNullParameter(iesJsBridge, "jsBridge");
                    this.a = contextRef;
                }

                @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
                public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                    Context context;
                    if (jSONObject != null) {
                        try {
                            EasterEggPageParams easterEggPageParams = new EasterEggPageParams();
                            String string = JSONObjectProtectorUtils.getString(jSONObject, "easterEggInfo");
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            EasterEggInfo easterEggInfo = (EasterEggInfo) GsonProtectorUtils.fromJson(GsonHolder.LIZIZ().getGson(), string, new TypeToken<EasterEggInfo>() { // from class: X.0h26
                            }.getType());
                            Intrinsics.checkNotNull(easterEggInfo);
                            easterEggPageParams.setEasterEggInfo(easterEggInfo);
                            easterEggPageParams.setKeyWords(JSONObjectProtectorUtils.getString(jSONObject, "keyWords"));
                            easterEggPageParams.setEnterFrom(JSONObjectProtectorUtils.getString(jSONObject, "enterFrom"));
                            easterEggPageParams.setEnterMethod(JSONObjectProtectorUtils.getString(jSONObject, "enterMethod"));
                            WeakReference<Context> weakReference = this.a;
                            if (weakReference != null) {
                                context = weakReference.get();
                            } else {
                                context = null;
                            }
                            SearchInternal.LIZLLL(context, easterEggPageParams);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.sho121", "h", "java/lang/Exception", ProfileManager.VERSION);
                            C1166420gLl.LIZ(e, "ShowEasterEggMethod");
                            if (iReturn != null) {
                                iReturn.onFailed(0, e.getMessage());
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            return;
                        }
                    }
                    JSONArray jSONArray = new JSONArray();
                    if (iReturn != null) {
                        iReturn.onSuccess(jSONArray);
                    }
                }
            });
            dmtJsBridge.registerJavaMethod("performanceMonitor", new BaseCommonJavaMethod(contextRef, iesJsBridge) { // from class: X.0gO5
                @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    super.onStateChanged(lifecycleOwner, event);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(iesJsBridge);
                    Intrinsics.checkNotNullParameter(contextRef, "contextRef");
                    Intrinsics.checkNotNullParameter(iesJsBridge, "jsBridge");
                }

                @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
                public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) throws NumberFormatException {
                    if (jSONObject != null) {
                        try {
                            String string = JSONObjectProtectorUtils.getString(jSONObject, "pageName");
                            String string2 = JSONObjectProtectorUtils.getString(jSONObject, "logType");
                            String string3 = JSONObjectProtectorUtils.getString(jSONObject, "feFlag");
                            String string4 = JSONObjectProtectorUtils.getString(jSONObject, "timestamp");
                            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                            long j = Long.parseLong(string4);
                            if (TextUtils.equals(string2, "pageLoadTime")) {
                                SearchMonitorServiceImplDelegate.LIZ().getComponentDidMountMap().put(string, Long.valueOf(j));
                            } else if (TextUtils.equals(string2, "renderTime")) {
                                SearchMonitorServiceImpl searchMonitorServiceImpl = SearchMonitorServiceImpl.INSTANCE;
                                Intrinsics.checkNotNull(string);
                                Intrinsics.checkNotNull(string3);
                                searchMonitorServiceImpl.onMonitorRNPage(string, j, string3);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cro1.j.per46", "h", "java/lang/Exception", ProfileManager.VERSION);
                            C1166420gLl.LIZ(e, "PerformanceMonitorMethod");
                            if (iReturn != null) {
                                iReturn.onFailed(0, e.getMessage());
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            return;
                        }
                    }
                    JSONArray jSONArray = new JSONArray();
                    if (iReturn != null) {
                        iReturn.onSuccess(jSONArray);
                    }
                }
            });
            dmtJsBridge.registerJavaMethod("showSuicidePrevent", new BaseCommonJavaMethod(contextRef, iesJsBridge) { // from class: X.0Ken
                @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    super.onStateChanged(lifecycleOwner, event);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(iesJsBridge);
                    Intrinsics.checkNotNullParameter(contextRef, "contextRef");
                    Intrinsics.checkNotNullParameter(iesJsBridge, "jsBridge");
                }

                @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
                public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                    if (jSONObject != null) {
                        try {
                            String string = JSONObjectProtectorUtils.getString(jSONObject, "suicide_prevent_info");
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            SearchPreventSuicide searchPreventSuicide = (SearchPreventSuicide) GsonProtectorUtils.fromJson(GsonHolder.LIZIZ().getGson(), string, new TypeToken<SearchPreventSuicide>() { // from class: X.0Keo
                            }.getType());
                            Intrinsics.checkNotNull(searchPreventSuicide);
                            EventBusWrapper.post(searchPreventSuicide);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.sui", "h", "java/lang/Exception", ProfileManager.VERSION);
                            C1166420gLl.LIZ(e, "SuicidePreventMethod");
                            if (iReturn != null) {
                                iReturn.onFailed(0, e.getMessage());
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            return;
                        }
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    if (iReturn != null) {
                        iReturn.onSuccess(jSONObject2);
                    }
                }
            });
            dmtJsBridge.registerJavaMethod("disableIntercept", new BaseCommonJavaMethod(contextRef, iesJsBridge) { // from class: X.0Ket
                @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    super.onStateChanged(lifecycleOwner, event);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(iesJsBridge);
                    Intrinsics.checkNotNullParameter(contextRef, "contextRef");
                    Intrinsics.checkNotNullParameter(iesJsBridge, "jsBridge");
                }

                @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
                public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
                    boolean z;
                    if (jSONObject != null) {
                        try {
                            boolean z2 = JSONObjectProtectorUtils.getBoolean(jSONObject, "isInterceptTouchEvent");
                            C1191190gzi.LIZIZ = z2;
                            JSONObject jSONObject2 = new JSONObject();
                            if (C1191190gzi.LIZIZ == z2) {
                                z = true;
                            } else {
                                z = false;
                            }
                            jSONObject2.put("result", z);
                            if (iReturn != null) {
                                iReturn.onSuccess(jSONObject2);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cro1.j.dis48", "h", "java/lang/Exception", ProfileManager.VERSION);
                            C1166420gLl.LIZ(e, "DisableInterceptMethod");
                            if (iReturn != null) {
                                iReturn.onFailed(0, e.getMessage());
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
            });
            dmtJsBridge.registerJavaMethod("openConfirmAlert", new BaseCommonJavaMethod(contextRef, iesJsBridge) { // from class: X.1D7w
                @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    super.onStateChanged(lifecycleOwner, event);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(iesJsBridge);
                    Intrinsics.checkNotNullParameter(contextRef, "contextRef");
                    Intrinsics.checkNotNullParameter(iesJsBridge, "jsBridge");
                }

                @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
                public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                    if (jSONObject != null) {
                        try {
                            String strOptString = jSONObject.optString(MiPushMessage.KEY_TITLE);
                            String strOptString2 = jSONObject.optString(MiPushMessage.KEY_CONTENT);
                            String strOptString3 = jSONObject.optString("cancelText");
                            String strOptString4 = jSONObject.optString("confirmText");
                            if (strOptString == null) {
                                strOptString = "";
                            }
                            if (strOptString2 == null) {
                                strOptString2 = "";
                            }
                            if (strOptString3 == null) {
                                strOptString3 = "";
                            }
                            if (strOptString4 == null) {
                                strOptString4 = "";
                            }
                            LJIIIIZZ(strOptString, strOptString2, strOptString3, strOptString4, iReturn);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.ope38", "h", "java/lang/Exception", ProfileManager.VERSION);
                            C1166420gLl.LIZ(e, "DisableInterceptMethod");
                            if (iReturn != null) {
                                iReturn.onFailed(0, e.getMessage());
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }

                public static void LJIIIIZZ(String title, String content, String cancelText, String confirmText, BaseCommonJavaMethod.IReturn iReturn) {
                    Intrinsics.checkNotNullParameter(title, "title");
                    Intrinsics.checkNotNullParameter(content, "content");
                    Intrinsics.checkNotNullParameter(cancelText, "cancelText");
                    Intrinsics.checkNotNullParameter(confirmText, "confirmText");
                    try {
                        C2255001D7v c2255001D7v = new C2255001D7v();
                        c2255001D7v.LIZ = title;
                        c2255001D7v.LIZIZ = Html.fromHtml(content);
                        c2255001D7v.LIZJ = true;
                        c2255001D7v.LIZLLL = 16;
                        c2255001D7v.LJ = 3;
                        c2255001D7v.LJFF = cancelText;
                        c2255001D7v.LJI = confirmText;
                        c2255001D7v.LJII = true;
                        AwemeCommonDialog awemeCommonDialog = new AwemeCommonDialog(ActivityStack.getTopActivity());
                        awemeCommonDialog.setBuilder(c2255001D7v);
                        awemeCommonDialog.setCanceledOnTouchOutside(false);
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(awemeCommonDialog, new DialogInterface.OnDismissListener() { // from class: X.1D7z
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                            }
                        });
                        awemeCommonDialog.setRightButtonListener(new ACListenerS16S0200000_2(iReturn, awemeCommonDialog, 437));
                        awemeCommonDialog.setLeftButtonListener(new ACListenerS16S0200000_2(iReturn, awemeCommonDialog, 438));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(awemeCommonDialog);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.sea.j.ope38", "opaledi", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
            });
        }
    }
}
