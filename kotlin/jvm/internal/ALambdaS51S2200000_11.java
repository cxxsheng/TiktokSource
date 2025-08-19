package kotlin.jvm.internal;

import X.C0JOY;
import X.C471900IVt;
import X.C475360Idn;
import X.C478750IjG;
import X.C487480IxL;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.util.Log;
import android.webkit.ValueCallback;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.business.security.SensitiveErrorCode;
import com.bytedance.bdp.app.miniapp.business.security.Status;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppPkgInfo;
import com.bytedance.bdp.app.miniapp.pkg.base.MiniAppPkgSourcesImpl;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgReader;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.app.miniapp.pkg.config.PathConfig;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileDao;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileManager;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginMetaInfo;
import com.bytedance.bdp.app.miniapp.se.business.phonenumber.PhoneNumberServiceImpl;
import com.bytedance.bdp.app.miniapp.se.contextservice.phonenumber.PhoneNumberConstant$GetBindPhoneNumberFailType;
import com.bytedance.bdp.app.miniapp.se.security.sensitive.SensitiveServiceImpl;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.bdptask.TracePoint;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.CancelEvent;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.MultiResult;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.NetResultHelper;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.network.download.BdpDownloadRequest;
import com.bytedance.bdp.appbase.network.download.BdpDownloadResponse;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.extraWeb.control.DebugWebViewControl;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeCache;
import com.tt.miniapp.jsbridge.TMARuntime;
import com.tt.miniapp.jsworker.JsWorker;
import com.tt.miniapp.jsworker.NonsupportEvent;
import com.tt.miniapp.jsworker.PathNonsupport;
import com.tt.miniapp.jsworker.PreLaunchJsStatus;
import com.tt.miniapp.view.webcore.NestWebView;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS51S2200000_11 extends Lambda implements Function2 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS51S2200000_11(Uri uri, Application application, String str, String str2, int i) {
        super(2);
        this.$t = i;
        this.l3 = uri;
        this.l2 = application;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS51S2200000_11(PhoneNumberServiceImpl phoneNumberServiceImpl, PhoneNumberServiceImpl phoneNumberServiceImpl2, String str, String str2, ExtendDataFetchListener<C487480IxL, PhoneNumberConstant$GetBindPhoneNumberFailType> extendDataFetchListener) {
        super(2);
        this.$t = extendDataFetchListener;
        this.l3 = phoneNumberServiceImpl;
        this.s1 = phoneNumberServiceImpl2;
        this.s0 = str;
        this.l2 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS51S2200000_11(JsWorker jsWorker, String str, String str2, DebugWebViewControl debugWebViewControl, int i) {
        super(2);
        this.$t = i;
        this.l2 = jsWorker;
        this.s0 = str;
        this.s1 = str2;
        this.l3 = debugWebViewControl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS51S2200000_11(String str, JSONObject jSONObject, String str2, JSONObject jSONObject2, int i) {
        super(2);
        this.$t = i;
        this.s1 = str;
        this.l3 = jSONObject;
        this.s0 = str2;
        this.l2 = jSONObject2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS51S2200000_11 aLambdaS51S2200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        JsRuntime jsc = (JsRuntime) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(jsc, "jsc");
        return jsc.sendStringDataToJsCore(aLambdaS51S2200000_11.s1, aLambdaS51S2200000_11.s0, (Integer) aLambdaS51S2200000_11.l3, (Long) aLambdaS51S2200000_11.l2, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS51S2200000_11 aLambdaS51S2200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        JsRuntime jsc = (JsRuntime) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(jsc, "jsc");
        return jsc.sendStringDataToJsCore(aLambdaS51S2200000_11.s1, aLambdaS51S2200000_11.s0, null, (Long) aLambdaS51S2200000_11.l3, (Function0) aLambdaS51S2200000_11.l2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS51S2200000_11 aLambdaS51S2200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Pair pair = (Pair) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(pair, "pair");
        ((MiniAppPkgSourcesImpl) aLambdaS51S2200000_11.l3).reportLoadTimeLineParseAppConfigJson(join);
        if (((AppConfig) pair.getSecond()).isPagePathValid(aLambdaS51S2200000_11.s0)) {
            return Chain.Companion.simple(pair.getSecond());
        }
        return ((MiniAppFileDao) aLambdaS51S2200000_11.l2).loadAppConfig(aLambdaS51S2200000_11.s1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS51S2200000_11 aLambdaS51S2200000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((MiniAppFileDao) aLambdaS51S2200000_11.l2).loadAppConfig(aLambdaS51S2200000_11.s1).join(new ALambdaS230S1100000_11(aLambdaS51S2200000_11.s0, (MiniAppPkgSourcesImpl) aLambdaS51S2200000_11.l3, 24));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS51S2200000_11 aLambdaS51S2200000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((MiniAppFileDao) aLambdaS51S2200000_11.l2).loadAppConfig(aLambdaS51S2200000_11.s1).asList(new ALambdaS142S1000000_11(aLambdaS51S2200000_11.s0, 10)).eachJoin(new ALambdaS587S0200000_11((MiniAppPkgSourcesImpl) aLambdaS51S2200000_11.l3, (MiniAppFileDao) aLambdaS51S2200000_11.l2, 47));
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS51S2200000_11 aLambdaS51S2200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        JsWorker jsWorker = (JsWorker) aLambdaS51S2200000_11.l2;
        String str = aLambdaS51S2200000_11.s0;
        Intrinsics.checkNotNull(str);
        String str2 = aLambdaS51S2200000_11.s1;
        Intrinsics.checkNotNull(str2);
        DebugWebViewControl debugWebViewControl = (DebugWebViewControl) aLambdaS51S2200000_11.l3;
        return jsWorker.vConsoleSendDataToJsCore(str, str2, debugWebViewControl.mVConsoleWebViewId, debugWebViewControl.getAppContext().getUniqueId());
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS51S2200000_11 aLambdaS51S2200000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        Flow map = (Flow) obj;
        Exception exc = (Exception) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (exc == null) {
            ToastUtils toastUtils = ToastUtils.INSTANCE;
            Application context = (Application) aLambdaS51S2200000_11.l2;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("save plugin:");
            sb.append(aLambdaS51S2200000_11.s0);
            sb.append(',');
            sb.append(aLambdaS51S2200000_11.s1);
            sb.append(" success");
            toastUtils.showToast(context, StringBuilderCache.release(sb), 1);
            return exc;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("updatePluginWithUri url:$");
        sb2.append((Uri) aLambdaS51S2200000_11.l3);
        sb2.append(" error:");
        sb2.append(Log.getStackTraceString(exc));
        String strRelease = StringBuilderCache.release(sb2);
        BdpLogger.e("important_key_log", strRelease);
        throw new ErrorCodeEvent(ErrorCode.DOWNLOAD.UNKNOWN, strRelease, exc, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS51S2200000_11 aLambdaS51S2200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        PluginMetaInfo pluginMetaInfo = (PluginMetaInfo) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (pluginMetaInfo == null) {
            return Chain.Companion.simple(null);
        }
        Application context = (Application) aLambdaS51S2200000_11.l2;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return new C471900IVt(new PluginFileDao(pluginMetaInfo, context)).waitDecoderFinish().map(new ALambdaS51S2200000_11((Uri) aLambdaS51S2200000_11.l3, (Application) aLambdaS51S2200000_11.l2, aLambdaS51S2200000_11.s0, aLambdaS51S2200000_11.s1, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS51S2200000_11 aLambdaS51S2200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        AppConfig appConfig = (AppConfig) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(appConfig, "appConfig");
        if (!appConfig.LJFF(aLambdaS51S2200000_11.s0)) {
            Chain.Companion companion = Chain.Companion;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("path:");
            sb.append(aLambdaS51S2200000_11.s0);
            sb.append(" not support prelaunch");
            return companion.simple(new PathNonsupport(StringBuilderCache.release(sb)));
        }
        MiniAppPkgInfo[] pkgInfoDependByPageUrl = ((MiniAppFileDao) aLambdaS51S2200000_11.l2).getPkgInfoDependByPageUrl("");
        int length = pkgInfoDependByPageUrl.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            MiniAppPkgInfo miniAppPkgInfo = pkgInfoDependByPageUrl[i];
            if (miniAppPkgInfo.isMain) {
                PkgReader pkgReaderAndCached = ((MiniAppFileDao) aLambdaS51S2200000_11.l2).getPkgReaderAndCached(miniAppPkgInfo);
                if (pkgReaderAndCached != null) {
                    if (pkgReaderAndCached.findFileSync(PreLaunchJsStatus.Companion.getPRE_LAUNCH_FILE_NAME()) == null) {
                        return Chain.Companion.simple(new NonsupportEvent("#preloadInjectWorker can not found prelaunch.js"));
                    }
                    return JsRuntimeCache.takeJsWorker(aLambdaS51S2200000_11.s1, ((TMARuntime) aLambdaS51S2200000_11.l3).baseBundle).injectPreLaunchJs((MiniAppFileDao) aLambdaS51S2200000_11.l2, aLambdaS51S2200000_11.s0);
                }
            } else {
                i++;
            }
        }
        return Chain.Companion.simple(new Event("#preloadInjectWorker can not found main reader"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS51S2200000_11 aLambdaS51S2200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (aLambdaS51S2200000_11.s1.length() > 0) {
            NestWebView nestWebView = (NestWebView) aLambdaS51S2200000_11.l3;
            String str = nestWebView.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#evalJavascript trace:");
            sb.append(aLambdaS51S2200000_11.s1);
            nestWebView.logInfo(str, StringBuilderCache.release(sb));
        }
        if (BdpTrace.ENABLE) {
            String str2 = aLambdaS51S2200000_11.s0;
            String strSubstring = str2.substring(0, Math.min(120, str2.length()));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            final LinkedList<TracePoint> linkedListCopyTraceList = BdpTrace.copyTraceList();
            if (linkedListCopyTraceList == null) {
                linkedListCopyTraceList = new LinkedList<>();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("evalJavascript script:");
            sb2.append(strSubstring);
            BdpTrace.addNewPointToList(linkedListCopyTraceList, new TracePoint(StringBuilderCache.release(sb2), "", 3));
            NestWebView nestWebView2 = (NestWebView) aLambdaS51S2200000_11.l3;
            String str3 = aLambdaS51S2200000_11.s0;
            final String str4 = aLambdaS51S2200000_11.s1;
            final ValueCallback valueCallback = (ValueCallback) aLambdaS51S2200000_11.l2;
            super/*android.webkit.WebView*/.evaluateJavascript(str3, new ValueCallback() { // from class: com.tt.miniapp.view.webcore.NestWebView$evalJavascript$1$1
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(final String str5) throws Exception {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("evalJavascript Result:");
                    sb3.append(str5);
                    sb3.append(" trace:");
                    sb3.append(str4);
                    String strRelease = StringBuilderCache.release(sb3);
                    LinkedList<TracePoint> linkedList = linkedListCopyTraceList;
                    final ValueCallback<String> valueCallback2 = valueCallback;
                    BdpPool.directRun(strRelease, linkedList, new Callable() { // from class: com.tt.miniapp.view.webcore.NestWebView$evalJavascript$1$1.1
                        @Override // java.util.concurrent.Callable
                        public /* bridge */ /* synthetic */ Object call() {
                            call();
                            return Unit.INSTANCE;
                        }

                        @Override // java.util.concurrent.Callable
                        public final void call() {
                            if (valueCallback2 != null) {
                                if (BdpTrace.ENABLE) {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("evalJavascript callback:");
                                    sb4.append(valueCallback2.getClass().getName());
                                    BdpTrace.appendTrace(StringBuilderCache.release(sb4), null);
                                }
                                valueCallback2.onReceiveValue(str5);
                            }
                        }
                    });
                }
            });
        } else {
            NestWebView nestWebView3 = (NestWebView) aLambdaS51S2200000_11.l3;
            String str5 = aLambdaS51S2200000_11.s0;
            final ValueCallback valueCallback2 = (ValueCallback) aLambdaS51S2200000_11.l2;
            super/*android.webkit.WebView*/.evaluateJavascript(str5, new ValueCallback() { // from class: com.tt.miniapp.view.webcore.NestWebView$evalJavascript$1$2
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(String str6) {
                    ValueCallback<String> valueCallback3 = valueCallback2;
                    if (valueCallback3 != null) {
                        valueCallback3.onReceiveValue(str6);
                    }
                }
            });
        }
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS51S2200000_11 aLambdaS51S2200000_11, Object obj, Object obj2) {
        String extend;
        Flow join = (Flow) obj;
        AppConfig appConfig = (AppConfig) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(appConfig, "appConfig");
        MiniAppPkgInfo[] pkgInfoDependByPageUrl = ((MiniAppFileDao) aLambdaS51S2200000_11.l2).getPkgInfoDependByPageUrl(aLambdaS51S2200000_11.s1);
        ArrayList arrayList = new ArrayList();
        MiniAppFileDao miniAppFileDao = (MiniAppFileDao) aLambdaS51S2200000_11.l2;
        for (MiniAppPkgInfo miniAppPkgInfo : pkgInfoDependByPageUrl) {
            arrayList.add(miniAppFileDao.getPkgReaderAndCached(miniAppPkgInfo));
        }
        MiniAppPkgSourcesImpl miniAppPkgSourcesImpl = (MiniAppPkgSourcesImpl) aLambdaS51S2200000_11.l3;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            miniAppPkgSourcesImpl.notifyV8LoadPkg((PkgReader) it.next());
        }
        PathConfig pathConfig = appConfig.getPathConfig(AppConfigParser.getPagePath(aLambdaS51S2200000_11.s0));
        if (pathConfig != null && (extend = pathConfig.getExtend()) != null && extend.length() != 0 && ((MiniAppFileDao) aLambdaS51S2200000_11.l2).metaInfo.LJIILJJIL(extend) == null) {
            String pluginName = PluginFileManager.getPluginName(extend);
            if (pluginName != null) {
                return ((MiniAppPkgSourcesImpl) aLambdaS51S2200000_11.l3).loadPluginFileDaoAndConfig(pluginName).map(new ALambdaS230S1100000_11(extend, (String) arrayList, (ArrayList<PkgReader>) 26));
            }
            MiniAppPkgInfo[] pkgInfoDependByPageUrl2 = ((MiniAppFileDao) aLambdaS51S2200000_11.l2).getPkgInfoDependByPageUrl(extend);
            ArrayList arrayList2 = new ArrayList();
            MiniAppFileDao miniAppFileDao2 = (MiniAppFileDao) aLambdaS51S2200000_11.l2;
            for (MiniAppPkgInfo miniAppPkgInfo2 : pkgInfoDependByPageUrl2) {
                arrayList2.add(miniAppFileDao2.getPkgReaderAndCached(miniAppPkgInfo2));
            }
            MiniAppPkgSourcesImpl miniAppPkgSourcesImpl2 = (MiniAppPkgSourcesImpl) aLambdaS51S2200000_11.l3;
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                PkgReader pkgReader = (PkgReader) it2.next();
                if (!arrayList.contains(pkgReader)) {
                    miniAppPkgSourcesImpl2.notifyV8LoadPkg(pkgReader);
                    arrayList.add(pkgReader);
                }
            }
            return Chain.Companion.simple(arrayList);
        }
        return Chain.Companion.simple(arrayList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS51S2200000_11 aLambdaS51S2200000_11, Object obj, Object obj2) throws JSONException {
        String str;
        boolean z;
        Flow combine = (Flow) obj;
        MultiResult.Multi2 multi = (MultiResult.Multi2) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(multi, "multi");
        AbsentValue.Value value = ((AbsentValue) multi.getP1()).getValue();
        String str2 = null;
        if (value != null) {
            str = (String) value.getV();
        } else {
            str = null;
        }
        AbsentValue.Value value2 = ((AbsentValue) multi.getP2()).getValue();
        if (value2 != null) {
            str2 = (String) value2.getV();
        }
        boolean z2 = true;
        if (str != null && !StringsKt__StringsKt.isBlank(str) && !Intrinsics.areEqual(str, aLambdaS51S2200000_11.s1)) {
            JSONObject jSONObject = (JSONObject) aLambdaS51S2200000_11.l3;
            if (jSONObject != null) {
                jSONObject.put(MiPushMessage.KEY_TITLE, str);
            }
            z = true;
        } else {
            z = false;
        }
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2) && !Intrinsics.areEqual(str2, aLambdaS51S2200000_11.s0)) {
            JSONObject jSONObject2 = (JSONObject) aLambdaS51S2200000_11.l3;
            if (jSONObject2 != null) {
                jSONObject2.put(MiPushMessage.KEY_CONTENT, str2);
            }
        } else {
            z2 = z;
            if (z2) {
            }
            return Boolean.valueOf(z2);
        }
        JSONObject jSONObject3 = (JSONObject) aLambdaS51S2200000_11.l3;
        if (jSONObject3 != null) {
            ((JSONObject) aLambdaS51S2200000_11.l2).put("contentDetail", jSONObject3);
        }
        return Boolean.valueOf(z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS51S2200000_11 aLambdaS51S2200000_11, Object obj, Object obj2) throws JSONException {
        Flow map = (Flow) obj;
        NetResult result = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(result, "result");
        C478750IjG c478750IjG = (C478750IjG) result.data;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestPhoneNumberList errCode: ");
        sb.append(result.errInfo.errCode);
        BdpLogger.d("PhoneNumberServiceImpl", StringBuilderCache.release(sb));
        if (c478750IjG != null) {
            ((PhoneNumberServiceImpl) aLambdaS51S2200000_11.l3).requestPhoneNumberPermissionV2(JsonUtils.Companion.safeToJsonArray(c478750IjG.LIZ.LIZ), aLambdaS51S2200000_11.s1, aLambdaS51S2200000_11.s0, (ExtendDataFetchListener) aLambdaS51S2200000_11.l2);
        } else {
            ErrorInfo errorInfo = result.errInfo;
            int i = errorInfo.errCode;
            if (i == 2) {
                ((ExtendDataFetchListener) aLambdaS51S2200000_11.l2).onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) PhoneNumberConstant$GetBindPhoneNumberFailType.PLATFORM_AUTH_DENY, (PhoneNumberConstant$GetBindPhoneNumberFailType) null));
            } else if (i == 4) {
                ((ExtendDataFetchListener) aLambdaS51S2200000_11.l2).onCompleted(ExtendDataFetchResult.Companion.createInternalError("get phone number fail", null));
            } else if (i >= 5 && i <= 100) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("errCode", result.errInfo.errCode);
                jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, result.errInfo.serverMsg);
                ExtendDataFetchListener extendDataFetchListener = (ExtendDataFetchListener) aLambdaS51S2200000_11.l2;
                ExtendDataFetchResult.Companion companion = ExtendDataFetchResult.Companion;
                PhoneNumberConstant$GetBindPhoneNumberFailType phoneNumberConstant$GetBindPhoneNumberFailType = PhoneNumberConstant$GetBindPhoneNumberFailType.SERVER_ERROR;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "json.toString()");
                extendDataFetchListener.onCompleted(companion.createCustomizeFail((ExtendDataFetchResult.Companion) phoneNumberConstant$GetBindPhoneNumberFailType, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, (String) null));
            } else {
                ((ExtendDataFetchListener) aLambdaS51S2200000_11.l2).onCompleted(NetResultHelper.convertExtendDataServerError(errorInfo, null));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS51S2200000_11 aLambdaS51S2200000_11, Object obj, Object obj2) throws CancelEvent, ErrorCodeEvent {
        boolean z;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (((SensitiveServiceImpl) aLambdaS51S2200000_11.l3).LIZIZ(Status.DESTROYED)) {
            BdpLogger.w("SensitiveManager", "Status is DESTROYED! Throw cancel in task:", aLambdaS51S2200000_11.s1);
            map.canceled();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS51S2200000_11.s1);
        sb.append(": start");
        BdpLogger.i("SensitiveManager", StringBuilderCache.release(sb));
        ArrayList arrayList = (ArrayList) aLambdaS51S2200000_11.l2;
        if (arrayList != null && !arrayList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ((ArrayList) aLambdaS51S2200000_11.l2).iterator();
        while (it.hasNext()) {
            C0JOY c0joy = (C0JOY) it.next();
            String strDecrypt = ((SensitiveServiceImpl) aLambdaS51S2200000_11.l3).decrypt(c0joy.LIZ, aLambdaS51S2200000_11.s0);
            if (strDecrypt != null && !StringsKt__StringsKt.isBlank(strDecrypt)) {
                File file = new File(((SensitiveServiceImpl) aLambdaS51S2200000_11.l3).LJFF().getAbsolutePath(), c0joy.LIZIZ);
                if (file.exists()) {
                    arrayList2.add(file.getAbsolutePath());
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("本地存在与配置版本相同的文件，无须重复下载：");
                    sb2.append(file.getName());
                    BdpLogger.i("SensitiveManager", StringBuilderCache.release(sb2));
                } else {
                    if (DebugUtil.DEBUGLOG) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("downloadCorpusFile: ");
                        sb3.append(file);
                        sb3.append(", url: ");
                        sb3.append(strDecrypt);
                        BdpLogger.d("SensitiveManager", StringBuilderCache.release(sb3));
                    }
                    BdpDownloadRequest.Builder builder = new BdpDownloadRequest.Builder(null, BdpFromSource.security);
                    builder.url(strDecrypt);
                    builder.targetFile(file);
                    BdpDownloadRequest bdpDownloadRequestBuild = builder.build();
                    BdpNetworkManager.Companion companion = BdpNetworkManager.Companion;
                    Object value = ((SensitiveServiceImpl) aLambdaS51S2200000_11.l3).a.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "<get-application>(...)");
                    BdpDownloadResponse bdpDownloadResponseExecuteDownload = companion.with((Context) value).executeDownload(bdpDownloadRequestBuild, null);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("download result of ");
                    sb4.append(file.getName());
                    sb4.append(": ");
                    sb4.append(bdpDownloadResponseExecuteDownload.isSuccessful());
                    BdpLogger.i("SensitiveManager", StringBuilderCache.release(sb4));
                    if (bdpDownloadResponseExecuteDownload.isSuccessful()) {
                        arrayList2.add(file.getAbsolutePath());
                    } else {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append('[');
                        sb5.append(bdpDownloadResponseExecuteDownload.getLibType());
                        sb5.append('-');
                        sb5.append(bdpDownloadResponseExecuteDownload.getCode());
                        sb5.append("]: ");
                        sb5.append(bdpDownloadResponseExecuteDownload.getMessage());
                        String strRelease = StringBuilderCache.release(sb5);
                        throw new ErrorCodeEvent(new C475360Idn(SensitiveErrorCode.RESOURCE_UNREADY, strRelease, CollectionsKt__CollectionsJVMKt.listOf(Log.getStackTraceString(bdpDownloadResponseExecuteDownload.getThrowable()))), strRelease, bdpDownloadResponseExecuteDownload.getThrowable(), null);
                    }
                }
            }
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(aLambdaS51S2200000_11.s1);
        sb6.append(": end");
        BdpLogger.i("SensitiveManager", StringBuilderCache.release(sb6));
        return arrayList2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS51S2200000_11(Application application, Uri uri, String str, String str2, int i) {
        super(2);
        this.$t = i;
        this.l2 = application;
        this.l3 = uri;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS51S2200000_11(MiniAppFileDao miniAppFileDao, String str, String str2, MiniAppPkgSourcesImpl miniAppPkgSourcesImpl, int i) {
        super(2);
        this.$t = i;
        this.l2 = miniAppFileDao;
        this.s1 = str;
        this.s0 = str2;
        this.l3 = miniAppPkgSourcesImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS51S2200000_11(String str, String str2, Integer num, Long l, int i) {
        super(2);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l3 = num;
        this.l2 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS51S2200000_11(String str, MiniAppFileDao miniAppFileDao, String str2, TMARuntime tMARuntime, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l2 = miniAppFileDao;
        this.s1 = str2;
        this.l3 = tMARuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS51S2200000_11(MiniAppPkgSourcesImpl miniAppPkgSourcesImpl, String str, MiniAppFileDao miniAppFileDao, String str2, int i) {
        super(2);
        this.$t = i;
        this.l3 = miniAppPkgSourcesImpl;
        this.s0 = str;
        this.l2 = miniAppFileDao;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS51S2200000_11(String str, String str2, String str3, Long l, Function0<Unit> function0) {
        super(2);
        this.$t = function0;
        this.s1 = str;
        this.s0 = str2;
        this.l3 = str3;
        this.l2 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS51S2200000_11(SensitiveServiceImpl sensitiveServiceImpl, SensitiveServiceImpl sensitiveServiceImpl2, String str, ArrayList<C0JOY> arrayList, String str2) {
        super(2);
        this.$t = str2;
        this.l3 = sensitiveServiceImpl;
        this.s1 = sensitiveServiceImpl2;
        this.l2 = str;
        this.s0 = arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS51S2200000_11(String str, String str2, NestWebView nestWebView, String str3, ValueCallback<String> valueCallback) {
        super(2);
        this.$t = valueCallback;
        this.s1 = str;
        this.l3 = str2;
        this.s0 = nestWebView;
        this.l2 = str3;
    }
}
