package com.ss.android.ugc.aweme.backflow.service;

import X.C01HD;
import X.C01HE;
import X.C0H53;
import X.C0WH6;
import X.C1253420ic5;
import X.C1350700l8z;
import X.C1350860l9F;
import X.C1351010l9U;
import X.C1900480zRj;
import X.C1900490zRk;
import X.C20668715nW;
import X.C20669115na;
import X.C20669715ng;
import X.C20669815nh;
import X.C20670315nm;
import X.C20679915pK;
import X.C20681715pc;
import X.C20716515vE;
import X.C3064010p;
import X.C3278018v;
import X.C5738025l;
import X.InterfaceC1254420idh;
import X.InterfaceC1350750l94;
import X.InterfaceC20670415nn;
import X.InterfaceC20690115qy;
import X.InterfaceC562640LvH;
import Y.ACallableS0S2000000_9;
import Y.ACallableS135S0200000_42;
import Y.ACallableS428S0100000_41;
import Y.AConsumerS129S0100000_42;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ProcessLifecycleOwner;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.backflow.CommandReportActivity;
import com.ss.android.ugc.aweme.backflow.ShoppingLiteShareShoppingDialog;
import com.ss.android.ugc.aweme.backflow.ShowCommandDialogParams;
import com.ss.android.ugc.aweme.backflow.clipboard.BottomClipboardPermissionDialog;
import com.ss.android.ugc.aweme.backflow.clipboard.BottomClipboardPermissionDialogKt;
import com.ss.android.ugc.aweme.backflow.command.CommandObserver;
import com.ss.android.ugc.aweme.backflow.command.ShareCommandActivity;
import com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils;
import com.ss.android.ugc.aweme.backflow.command.ShareReflowQrcodeReport;
import com.ss.android.ugc.aweme.backflow.command.inviteenterpriseuser.CommandSendItem;
import com.ss.android.ugc.aweme.backflow.command.inviteenterpriseuser.InviteEnterpriseUserTextTokenShareDialog;
import com.ss.android.ugc.aweme.backflow.command.utils.ShareCommandImageKeva;
import com.ss.android.ugc.aweme.backflow.experiment.ReflowFailToastExperiment;
import com.ss.android.ugc.aweme.backflow.experiment.ShareTokenTypeExperiments;
import com.ss.android.ugc.aweme.backflow.keva.ShareCommandSaveKeva;
import com.ss.android.ugc.aweme.backflow.link.LinkReflowApi;
import com.ss.android.ugc.aweme.backflow.textcode.ImageTokenShareDialogV2;
import com.ss.android.ugc.aweme.backflow.textcode.TextCodeCompactHelper$goShareChannelMainPage$1;
import com.ss.android.ugc.aweme.backflow.textcode.TextTokenShareDialogV2;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.friends.model.TokenShareDialogParams;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.RouteMonitorManager;
import com.ss.android.ugc.route_monitor.impl.RouteInstrumentation;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.net.ProtocolException;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class CommandServiceImpl implements ICommandService {
    public static volatile CommandServiceImpl LIZIZ;
    public final String[] LIZ = {"usr", "user", UGCMonitor.TYPE_VIDEO, "note", "tag", "challenge", "music", "poilist", "billboard", "live", "invite", "search", "game", "mix"};

    public static CommandServiceImpl LIZLLL() {
        if (LIZIZ == null) {
            synchronized (CommandServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CommandServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final void LJIIJJI() {
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final void LJIIZILJ() {
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final boolean LJJIIJ() {
        return C1350700l8z.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final boolean isCanShow() {
        return C20716515vE.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final boolean isShowingShareCommandDialog() {
        return C20716515vE.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final boolean LJIIJ() {
        C01HD c01hd = C01HE.LIZIZ;
        if (c01hd == null) {
            c01hd = C01HE.LIZ;
        }
        return c01hd.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final boolean LJIILJJIL() {
        return ((Boolean) ReflowFailToastExperiment.LIZ.getValue()).booleanValue();
    }

    public static ICommandService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICommandService.class, false);
        if (serviceFromMap != null) {
            return (ICommandService) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final void LJI() {
        CommandObserver commandObserver = CommandObserver.j;
        try {
            Lifecycle lifecycle = ProcessLifecycleOwner.Companion.get().getLifecycle();
            CommandObserver commandObserverLIZIZ = C0WH6.LIZIZ();
            Intrinsics.checkNotNull(commandObserverLIZIZ);
            lifecycle.addObserver(commandObserverLIZIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.CommandObserver$Companion", "regonc", "java/lang/Exception", ProfileManager.VERSION);
            ApmAgent.monitorEvent("share_register_observer_exception", null, null, null);
            CrashlyticsWrapper.log(4, "CommandObserver", "addObserver exception");
        }
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final String LJIIIIZZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareCommandSaveKeva.getLastCommand()=");
        Lazy lazy = ShareCommandSaveKeva.LIZ;
        Object value = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        String string = ((Keva) value).getString(MiPushCommandMessage.KEY_COMMAND, "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        sb.append(string);
        CrashlyticsWrapper.log(4, "ShareCommandSaveUtilsV2", StringBuilderCache.release(sb));
        Object value2 = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        String string2 = ((Keva) value2).getString(MiPushCommandMessage.KEY_COMMAND, "");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final void LJIJJ() {
        final String[] strArr;
        List list;
        C0H53.LIZ.LIZJ(AppContextManager.INSTANCE.getApplicationContext());
        boolean z = C20679915pK.LIZ;
        try {
            strArr = (String[]) SettingsManager.getInstance().getValue("command_activity_black_list", String[].class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.re.dou.f.sha.com9.com244", "gacbacli", "java/lang/Throwable", ProfileManager.VERSION);
            strArr = C3278018v.LIZ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onExecStartActivity addInstrumentationListener ");
        if (strArr != null) {
            list = ArraysKt___ArraysKt.toList(strArr);
        } else {
            list = null;
        }
        sb.append(list);
        CrashlyticsWrapper.log("CommandLifeActivityBlackListHelper", StringBuilderCache.release(sb));
        RouteMonitorManager.LJIIJJI.getClass();
        C1253420ic5 c1253420ic5 = RouteMonitorManager.LJIIIZ;
        InterfaceC1254420idh interfaceC1254420idh = new InterfaceC1254420idh() { // from class: X.15pJ
            @Override // X.InterfaceC1254420idh
            public final void LIZ(String activityClassName) {
                Intrinsics.checkNotNullParameter(activityClassName, "activityClassName");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onActivityBeCreating activityClassName ");
                sb2.append(activityClassName);
                CrashlyticsWrapper.log("CommandLifeActivityBlackListHelper", StringBuilderCache.release(sb2));
                String[] strArr2 = strArr;
                if (strArr2 != null && ArraysKt___ArraysKt.contains(strArr2, activityClassName)) {
                    C20679915pK.LIZ = true;
                    C20716515vE.LIZ = false;
                }
            }
        };
        RouteInstrumentation routeInstrumentation = c1253420ic5.LIZ;
        if (routeInstrumentation != null) {
            routeInstrumentation.addActivityChangeListener$route_monitor_release(interfaceC1254420idh);
        }
        ApplicationHolder.getApplication().registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.15pI
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onActivityStarted activityClassName ");
                sb2.append(activity.getComponentName());
                CrashlyticsWrapper.log("CommandLifeActivityBlackListHelper", StringBuilderCache.release(sb2));
                String canonicalName = activity.getClass().getCanonicalName();
                if (canonicalName != null && C20679915pK.LIZIZ.contains(canonicalName) && C20679915pK.LIZ) {
                    CrashlyticsWrapper.log("CommandLifeActivityBlackListHelper", "onActivityStarted contains true");
                    C20716515vE.LIZ = false;
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onActivityResumed activityClassName ");
                sb2.append(activity.getComponentName());
                CrashlyticsWrapper.log("CommandLifeActivityBlackListHelper", StringBuilderCache.release(sb2));
                String canonicalName = activity.getClass().getCanonicalName();
                if (canonicalName != null && C20679915pK.LIZIZ.contains(canonicalName) && C20679915pK.LIZ) {
                    CrashlyticsWrapper.log("CommandLifeActivityBlackListHelper", "onActivityResumed contains true");
                    ThreadUtils.LIZJ(1000L, new Runnable() { // from class: X.15pM
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C20716515vE.LIZ = true;
                            C20679915pK.LIZ = false;
                        }
                    });
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final void setIsCanShow(boolean z) {
        C20716515vE.LIZ = z;
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final void setIsDeepLink(boolean z) {
        C20716515vE.LIZIZ = z;
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final boolean checkValidSMSInviteCode(String str) {
        CommandObserver commandObserver = CommandObserver.j;
        return C0WH6.LIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final boolean isShareCommandActivity(Activity activity) {
        if (activity == null) {
            return false;
        }
        return activity instanceof ShareCommandActivity;
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final void LJIJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        aweme.getAwemeType();
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final void LJJII(Map<String, ? extends Object> map) throws JSONException {
        Intrinsics.checkNotNullParameter(map, "map");
        C5738025l.LIZ(map);
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final void clearClip(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C20716515vE.LIZ(context);
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final String getLongUrl(String url) throws ProtocolException {
        Intrinsics.checkNotNullParameter(url, "url");
        String strLJII = C20716515vE.LJII(url);
        Intrinsics.checkNotNullExpressionValue(strLJII, "getLongUrl(...)");
        return strLJII;
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final String getMicroActualCode(String uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String strLIZIZ = C20716515vE.LIZIZ(uri);
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getActualCode(...)");
        return strLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final void tryToShowCommandDialog(ShowCommandDialogParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Task.callInBackground(new ACallableS428S0100000_41(params, 2));
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final int LIZIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        int awemeType = aweme.getAwemeType();
        if (awemeType != 68) {
            if (awemeType != 122) {
                if (awemeType != 163) {
                    return 1;
                }
                return 70;
            }
            return 52;
        }
        return 37;
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final String LJFF(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "pic")) {
            return "picture";
        }
        if (Intrinsics.areEqual(type, "token")) {
            return "text";
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final void LJIILIIL(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        Lazy lazy = ShareCommandImageKeva.LIZ;
        ShareCommandImageKeva.LIZ().storeString("sp_share_video_key", path);
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final void removeBackFlowCallBack(String reflowTime) {
        Intrinsics.checkNotNullParameter(reflowTime, "reflowTime");
        if (Intrinsics.areEqual(reflowTime, "search")) {
            CommandObserver commandObserver = CommandObserver.j;
            CommandObserver.f8614m = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final void LJIILL(String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        String queryParameter = Uri.parse(code).getQueryParameter("schema_type");
        if (((Boolean) ShareReflowQrcodeReport.LIZ.getValue()).booleanValue()) {
            Task.callInBackground(new ACallableS0S2000000_9(code, queryParameter, 0));
        }
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final boolean LJIJI(String data) {
        String shortLinkShareType;
        Intrinsics.checkNotNullParameter(data, "data");
        String strLJIIIZ = C20716515vE.LJIIIZ(data);
        if (!StringExtKt.isNotNullOrEmpty(strLJIIIZ) || (shortLinkShareType = DeepLinkServiceImpl.LIZ().getShortLinkShareType(strLJIIIZ)) == null) {
            return false;
        }
        return ArraysKt___ArraysKt.contains(this.LIZ, shortLinkShareType);
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final void LJIJJLI(Activity activity) throws JSONException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!(activity instanceof FragmentActivity)) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("activity_type", activity.getClass().toString());
            ApmAgent.monitorEvent("share_activity_type_is_fragment_activity", jSONObject, null, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final void LJIL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareCommandSaveKeva.saveCommand >>> command=");
        sb.append(str);
        CrashlyticsWrapper.log(4, "ShareCommandSaveUtilsV2", StringBuilderCache.release(sb));
        if (!ABManager.getInstance().getBooleanValue(true, "ug_reflow_clipboard_opt", 31744, false)) {
            Object value = ShareCommandSaveKeva.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((Keva) value).storeString(MiPushCommandMessage.KEY_COMMAND, str);
        }
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final boolean LJIIIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            String string = uri.toString();
            String queryParameter = uri.getQueryParameter("scene_from");
            if (string == null || string.length() == 0 || queryParameter == null || queryParameter.length() == 0 || !Intrinsics.areEqual(queryParameter, "share_reflow")) {
                return false;
            }
            IRetrofit iRetrofitCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(C1350860l9F.LIZ);
            Intrinsics.checkNotNullExpressionValue(iRetrofitCreate, "create(...)");
            Object objCreate = iRetrofitCreate.create(LinkReflowApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            ((LinkReflowApi) objCreate).reportLinkReflow(string).doOnSuccess(new AConsumerS129S0100000_42(new Function1<BaseResponse, Unit>() { // from class: com.ss.android.ugc.aweme.backflow.link.LinkReflowUtils$fireLinkReflowPostAction$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(BaseResponse baseResponse) {
                    BaseResponse baseResponse2 = baseResponse;
                    if (baseResponse2.status_code == 0) {
                        CrashlyticsWrapper.log(4, "LinkReflowUtils", "fireLinkReflowPostAction success");
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("fireLinkReflowPostAction failure, status_code= ");
                        sb.append(baseResponse2.status_code);
                        CrashlyticsWrapper.log(4, "LinkReflowUtils", StringBuilderCache.release(sb));
                    }
                    return Unit.INSTANCE;
                }
            }, 108)).doOnError(new AConsumerS129S0100000_42(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.backflow.link.LinkReflowUtils$fireLinkReflowPostAction$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fireLinkReflowPostAction failure, error message= ");
                    sb.append(th.getMessage());
                    CrashlyticsWrapper.log(4, "LinkReflowUtils", StringBuilderCache.release(sb));
                    return Unit.INSTANCE;
                }
            }, 108)).LJIIIZ().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).LJIIL();
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bac.lin.lin45", "pruri", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final Object getLongUrlSync(String str, Continuation<? super String> continuation) {
        return ShareCommandUtils.LIZ.LIZIZ(str, continuation);
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final String LJ(Schema result, String str) {
        Intrinsics.checkNotNullParameter(result, "result");
        return C1351010l9U.LIZ(result, str);
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final void saveImgFileName(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1900490zRk.LIZLLL(context, str);
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final void LJII(Context context, C20681715pc mTokenShareParam) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mTokenShareParam, "mTokenShareParam");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new InviteEnterpriseUserTextTokenShareDialog(context, "webview", mTokenShareParam));
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final void handleSmsInviteCode(String str, String clipStr) {
        Intrinsics.checkNotNullParameter(clipStr, "clipStr");
        CommandObserver commandObserver = CommandObserver.j;
        CommandObserver commandObserverLIZIZ = C0WH6.LIZIZ();
        if (commandObserverLIZIZ != null) {
            commandObserverLIZIZ.LJI(str, clipStr);
        }
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final void LJJI(Context context, String path) {
        if (C3064010p.LIZ()) {
            CrashlyticsWrapper.log(4, C1900480zRj.LIZ, "ShareCommandImageUtilV2#saveLastDownloadVideo");
            Lazy lazy = ShareCommandImageKeva.LIZ;
            Intrinsics.checkNotNullParameter(path, "path");
            ShareCommandImageKeva.LIZ().storeString("sp_share_video_key", path);
            return;
        }
        if (context == null || context.getApplicationContext() == null) {
            return;
        }
        KevaSpAopHook.getSharedPreferences(context.getApplicationContext(), "share_command", 0).edit().putString("sp_share_video_key", path).apply();
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [X.15pN] */
    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final boolean LJJ(final Bundle bundle, InterfaceC1350750l94 interfaceC1350750l94) {
        long j;
        CommandObserver commandObserver = CommandObserver.j;
        final CommandObserver commandObserverLIZIZ = C0WH6.LIZIZ();
        if (commandObserverLIZIZ != null) {
            CommandObserver.f8614m = interfaceC1350750l94;
            if (bundle == null) {
                bundle = new Bundle();
            }
            final String string = bundle.getString("reflowtime", "search");
            if (CommandObserver.LIZ(bundle)) {
                if (!bundle.getBoolean("support_read_clipboard", true)) {
                    String string2 = bundle.getString("backflow_check_clipmassage", "");
                    Intrinsics.checkNotNull(string);
                    return commandObserverLIZIZ.LJII(bundle, string2, string);
                }
                final ?? r5 = new InterfaceC20690115qy() { // from class: X.15pN
                    @Override // X.InterfaceC20690115qy
                    public final void onResult(String str) throws JSONException {
                        CommandObserver commandObserver2 = commandObserverLIZIZ;
                        String str2 = string;
                        Intrinsics.checkNotNull(str2);
                        commandObserver2.LJII(bundle, str, str2);
                    }
                };
                final Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                if (Build.VERSION.SDK_INT > 28) {
                    j = 1000;
                } else {
                    j = 0;
                }
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "CommandObserver_getClipBoardText");
                transmitHandler.postDelayed(new Runnable() { // from class: X.15pO
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        commandObserverLIZIZ.f = C20716515vE.LIZJ(applicationContext);
                        Task.callInBackground(new ACallableS135S0200000_42(commandObserverLIZIZ, r5, 1));
                    }
                }, j);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final void inviteFriends(Activity activity, TokenShareDialogParams params) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        boolean z3 = true;
        if (!TextUtils.equals(params.getEnterFrom(), "coin_task") && !params.isTextToken()) {
            z = false;
        } else {
            z = true;
        }
        if (((Number) ShareTokenTypeExperiments.LIZ.getValue()).intValue() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        params.setTargetChannelKey("");
        if (!z && z2) {
            ImageTokenShareDialogV2.Companion.getClass();
            C20669115na.LIZ(activity, params);
        } else {
            TextTokenShareDialogV2.Companion.getClass();
            C20669815nh.LIZ(activity, params);
            z3 = false;
        }
        if (params.isNeedMobShow()) {
            C20668715nW.LIZIZ(params, z3);
        }
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final void inviteFriendsByChannel(Activity activity, TokenShareDialogParams params) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.getForceNewStyle()) {
            TextTokenShareDialogV2.Companion.getClass();
            C20669815nh.LIZ(activity, params);
            return;
        }
        boolean z = true;
        if (((Number) ShareTokenTypeExperiments.LIZ.getValue()).intValue() == 2) {
            TextTokenShareDialogV2.Companion.getClass();
            C20669815nh.LIZ(activity, params);
            z = false;
        } else {
            ImageTokenShareDialogV2.Companion.getClass();
            C20669115na.LIZ(activity, params);
        }
        if (!params.isNeedMobShow()) {
            return;
        }
        C20668715nW.LIZIZ(params, z);
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final void LIZ(int i, String enterFrom, Function1 isChecked) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(isChecked, "isChecked");
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (!(validTopActivity instanceof FragmentActivity)) {
            return;
        }
        FragmentManager supportFragmentManager = ((FragmentActivity) validTopActivity).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        BottomClipboardPermissionDialog bottomClipboardPermissionDialog = new BottomClipboardPermissionDialog(i);
        BottomClipboardPermissionDialog.Companion companion = BottomClipboardPermissionDialog.Companion;
        ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(isChecked, (Function1<? super Bitmap, Unit>) 176);
        companion.getClass();
        BottomClipboardPermissionDialogKt.LIZIZ = enterFrom;
        BottomClipboardPermissionDialogKt.LIZ = aLambdaS886S0100000_2;
        bottomClipboardPermissionDialog.show(supportFragmentManager, "");
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [T, X.15nm] */
    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final void LJJIFFI(final Activity activity, final TokenShareDialogParams tokenShareDialogParams, final Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(tokenShareDialogParams, "tokenShareDialogParams");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? c20670315nm = new C20670315nm(new InterfaceC20670415nn() { // from class: X.15nb
            @Override // X.InterfaceC20681015pV
            public final boolean isViewValid() {
                return true;
            }

            @Override // X.InterfaceC20681015pV
            public final void setGeneratingState() {
            }

            @Override // X.InterfaceC20681015pV
            public final void setPresenter(InterfaceC20669315nc interfaceC20669315nc) {
            }

            @Override // X.InterfaceC20681015pV
            public final void showDummyTextToken(String str) {
            }

            @Override // X.InterfaceC20681015pV
            public final void showTextToken(String str) {
            }

            @Override // X.InterfaceC20681015pV
            public final Context getContext() {
                Activity activity2 = activity;
                if (activity2 == null) {
                    return AppContextManager.INSTANCE.getApplicationContext();
                }
                return activity2;
            }

            @Override // X.InterfaceC20681015pV
            public final void setGeneratedOKState() {
                String str;
                Function1<Boolean, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Boolean.TRUE);
                }
                if (tokenShareDialogParams.getNeedGotoWeixin()) {
                    str = "weixin";
                } else {
                    str = "";
                }
                C20670315nm c20670315nm2 = objectRef.element;
                TokenShareDialogParams tokenShareDialogParams2 = tokenShareDialogParams;
                Activity activity2 = activity;
                if (c20670315nm2 != null && tokenShareDialogParams2 != null && activity2 != null && str.length() != 0) {
                    C20668715nW.LIZ(tokenShareDialogParams2, str, false);
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new TextCodeCompactHelper$goShareChannelMainPage$1(c20670315nm2, activity2, str, null), 2, null);
                }
            }

            @Override // X.InterfaceC20681015pV
            public final void setGenerateFailState(Throwable th) {
                Function1<Boolean, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Boolean.FALSE);
                }
            }
        });
        c20670315nm.LIZ.LJI = false;
        objectRef.element = c20670315nm;
        C20669715ng.LIZ(c20670315nm, tokenShareDialogParams);
        if (tokenShareDialogParams.isNeedMobShow()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", tokenShareDialogParams.getEnterFrom());
            eventMapBuilderNewBuilder.appendParam("enter_method", tokenShareDialogParams.getEnterMethod());
            eventMapBuilderNewBuilder.appendParam("token_type", "text");
            eventMapBuilderNewBuilder.appendParam("platform", "weixin");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("share_token", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.backflow.textcode.ShareTokenMobHelper", "com.ss.android.ugc.aweme.backflow.textcode.ShareTokenMobHelper", "mobShareTokenWithoutPanel", "(Lcom/ss/android/ugc/aweme/friends/model/TokenShareDialogParams;)V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final CommandSendItem LJJIII(String text, int i, Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        CommandSendItem commandSendItem = new CommandSendItem(context, null, 6);
        commandSendItem.setIcon(i);
        commandSendItem.setText(text);
        commandSendItem.setTextSize(14);
        commandSendItem.setBackgroundResource(i2);
        return commandSendItem;
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final void LJIIL(Context context, String type, String tag, String command, InterfaceC562640LvH OnFinishListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(OnFinishListener, "OnFinishListener");
        CommandReportActivity.f = OnFinishListener;
        Bundle bundle = new Bundle();
        bundle.putString("token_form", type);
        bundle.putString("token_type", tag);
        bundle.putString(MiPushCommandMessage.KEY_COMMAND, command);
        Intent intent = new Intent(context, (Class<?>) CommandReportActivity.class);
        intent.putExtras(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.ICommandService
    public final ShoppingLiteShareShoppingDialog LJIILLIIL(Context context, Schema schema, String type, String tag, String command, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(command, "command");
        return new ShoppingLiteShareShoppingDialog(context, schema, type, tag, command, str);
    }
}
