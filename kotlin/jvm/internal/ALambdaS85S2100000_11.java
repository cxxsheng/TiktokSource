package kotlin.jvm.internal;

import X.C0IX7;
import X.C0IXI;
import X.C0J04;
import X.C471770IVg;
import X.C487480IxL;
import android.webkit.ValueCallback;
import androidx.core.view.MotionEventCompat;
import com.bytedance.bdp.app.interactgame.pkg.InteractPkgSourceImpl;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppPkgInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.PkgFileData;
import com.bytedance.bdp.app.miniapp.pkg.app.PlayLetPluginAb;
import com.bytedance.bdp.app.miniapp.pkg.base.MiniAppPkgSourcesImpl;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgReader;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.app.miniapp.pkg.config.PathConfig;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileDao;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileManager;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginSources;
import com.bytedance.bdp.app.miniapp.se.contextservice.phonenumber.PhoneNumberConstant$GetBindPhoneNumberFailType;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.CancelEvent;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.bdp.bdpbase.service.schema.BdpSchemaEncodeService;
import com.bytedance.bdp.bdpbase.service.schema.SchemaActionEnum;
import com.bytedance.bdp.bdpbase.util.SafetyUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.account.AccountService;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.PhoneNumberParams;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.UserTotalInfoModel;
import com.bytedance.unisus.proto.plugin.PackageInfo;
import com.bytedance.unisus.uniservice.plugin.PluginGroup;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.minigame.merge.miniapp.manager.UserInfoRequester;
import com.tt.miniapp.PluginContext;
import com.tt.miniapp.PluginManager;
import com.tt.miniapp.extraWeb.ComponentWebViewRender;
import com.tt.miniapp.extraWeb.control.DebugWebViewControl;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JscType;
import com.tt.miniapp.jsworker.JsWorker;
import com.tt.miniapp.jsworker.WorkerBridge;
import com.tt.miniapp.lynx.BdpBulletService;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider;
import com.tt.miniapp.process.manager.MiniAppLaunchInfoPool;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.ProcessType;
import com.tt.miniapp.report.timeline.LoadTimeLine;
import com.tt.miniapp.report.timeline.TLPoint;
import com.tt.miniapp.report.timeline.TLPointCache;
import com.tt.miniapp.util.CheckSchemaUtil;
import com.tt.miniapp.view.webcore.NestWebView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.LazyKt__LazyKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS85S2100000_11 extends Lambda implements Function2 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS85S2100000_11(MiniAppFileDao miniAppFileDao, String str, String str2, int i) {
        super(2);
        this.$t = i;
        this.l2 = miniAppFileDao;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS85S2100000_11(UserInfoManager userInfoManager, String str, String str2, int i) {
        super(2);
        this.$t = i;
        this.l2 = userInfoManager;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS85S2100000_11(PluginContext pluginContext, String str, String str2, int i) {
        super(2);
        this.$t = i;
        this.l2 = pluginContext;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS85S2100000_11(JsRuntime jsRuntime, String str, String str2, int i) {
        super(2);
        this.$t = i;
        this.l2 = jsRuntime;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS85S2100000_11(String str, SchemaInfo schemaInfo, String str2, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l2 = schemaInfo;
        this.s1 = str2;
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
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS85S2100000_11 aLambdaS85S2100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(param, "param");
        if (param.data == 0 && param.origin == null) {
            UserInfoRequester userInfoRequester = ((UserInfoManager) aLambdaS85S2100000_11.l2).getUserInfoRequester();
            String str = aLambdaS85S2100000_11.s1;
            String str2 = aLambdaS85S2100000_11.s0;
            if (str2 == null) {
                str2 = "";
            }
            PhoneNumberParams phoneNumberParams = new PhoneNumberParams(str, str2);
            phoneNumberParams.hostUrl = "https://i.snssdk.com";
            return userInfoRequester.requestPhoneNumber(phoneNumberParams);
        }
        return Chain.Companion.simple(param);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS85S2100000_11 aLambdaS85S2100000_11, Object obj, Object obj2) {
        Flow joinIfAbsent = (Flow) obj;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        Chain<N> map = ((PluginContext) aLambdaS85S2100000_11.l2).loadXPluginFileData(aLambdaS85S2100000_11.s1, new C471770IVg[]{new C471770IVg(true, aLambdaS85S2100000_11.s0)}).map(new ALambdaS142S1000000_11(aLambdaS85S2100000_11.s1, 48));
        final String str = aLambdaS85S2100000_11.s1;
        return map.certain(new Function3<Flow, AppConfig, Throwable, AppConfig>() { // from class: com.tt.miniapp.PluginContext$loadXPluginConfig$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ AppConfig invoke(Flow flow, AppConfig appConfig, Throwable th) throws Throwable {
                Flow certain = flow;
                AppConfig appConfig2 = appConfig;
                Throwable th2 = th;
                Intrinsics.checkNotNullParameter(certain, "$this$certain");
                if (th2 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("error reading plugin.config.json with ");
                    sb.append(str);
                    BdpLogger.e("PluginContext", StringBuilderCache.release(sb), th2);
                }
                if (appConfig2 == null) {
                    if (th2 == null) {
                        throw new Event("never run here");
                    }
                    throw th2;
                }
                return appConfig2;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS85S2100000_11 aLambdaS85S2100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        Chain<C0IXI> chainLoadInstallTTWebViewTask = ((AppbrandViewWindowBase) aLambdaS85S2100000_11.l2).loadInstallTTWebViewTask(aLambdaS85S2100000_11.s0, aLambdaS85S2100000_11.s1);
        if (chainLoadInstallTTWebViewTask == null) {
            return Chain.Companion.simple(new C0IXI(100, "", 0L));
        }
        return chainLoadInstallTTWebViewTask;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS85S2100000_11 aLambdaS85S2100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        NestWebView nestWebView = (NestWebView) aLambdaS85S2100000_11.l2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pageFrame:");
        sb.append(aLambdaS85S2100000_11.s0);
        String strRelease = StringBuilderCache.release(sb);
        String str = aLambdaS85S2100000_11.s1;
        final NestWebView nestWebView2 = (NestWebView) aLambdaS85S2100000_11.l2;
        final String str2 = aLambdaS85S2100000_11.s0;
        return nestWebView.evalJavascript(strRelease, str, new ValueCallback() { // from class: com.tt.miniapp.view.webcore.NestWebView$appendPageFrame$2$4$1$1
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(String str3) {
                NestWebView nestWebView3 = nestWebView2;
                String str4 = nestWebView3.TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("appendPageFrame callback:");
                sb2.append(str2);
                nestWebView3.logInfo(str4, StringBuilderCache.release(sb2));
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS85S2100000_11 aLambdaS85S2100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        NestWebView nestWebView = (NestWebView) aLambdaS85S2100000_11.l2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pageFrame:");
        sb.append(aLambdaS85S2100000_11.s0);
        String strRelease = StringBuilderCache.release(sb);
        String str = aLambdaS85S2100000_11.s1;
        final NestWebView nestWebView2 = (NestWebView) aLambdaS85S2100000_11.l2;
        final String str2 = aLambdaS85S2100000_11.s0;
        return nestWebView.evalJavascript(strRelease, str, new ValueCallback() { // from class: com.tt.miniapp.view.webcore.NestWebView$triggerPageFrameReady$3$5$1$1
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(String str3) {
                NestWebView nestWebView3 = nestWebView2;
                TLPointCache tLPointCache = nestWebView3.tlPointCache;
                TLPoint tLPointBuildWxEvalJsPoint = LoadTimeLine.buildWxEvalJsPoint("webview_evaluateJavascript_end", str2, nestWebView3.webviewId);
                Intrinsics.checkNotNullExpressionValue(tLPointBuildWxEvalJsPoint, "buildWxEvalJsPoint(\n    …                        )");
                tLPointCache.addPoint(tLPointBuildWxEvalJsPoint);
                NestWebView nestWebView4 = nestWebView2;
                String str4 = nestWebView4.TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("triggerPageFrameReady callback:");
                sb2.append(str2);
                nestWebView4.logInfo(str4, StringBuilderCache.release(sb2));
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS85S2100000_11 aLambdaS85S2100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        NestWebView nestWebView = (NestWebView) aLambdaS85S2100000_11.l2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pathFrame:");
        sb.append(aLambdaS85S2100000_11.s0);
        String strRelease = StringBuilderCache.release(sb);
        String str = aLambdaS85S2100000_11.s1;
        final NestWebView nestWebView2 = (NestWebView) aLambdaS85S2100000_11.l2;
        final String str2 = aLambdaS85S2100000_11.s0;
        return nestWebView.evalJavascript(strRelease, str, new ValueCallback() { // from class: com.tt.miniapp.view.webcore.NestWebView$triggerPathFrameReady$3$5$2$1
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(String str3) {
                NestWebView nestWebView3 = nestWebView2;
                TLPointCache tLPointCache = nestWebView3.tlPointCache;
                TLPoint tLPointBuildWxEvalJsPoint = LoadTimeLine.buildWxEvalJsPoint("webview_evaluateJavascript_end", str2, nestWebView3.webviewId);
                Intrinsics.checkNotNullExpressionValue(tLPointBuildWxEvalJsPoint, "buildWxEvalJsPoint(\n    …                        )");
                tLPointCache.addPoint(tLPointBuildWxEvalJsPoint);
                NestWebView nestWebView4 = nestWebView2;
                String str4 = nestWebView4.TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("triggerPathFrameReady callback:");
                sb2.append(str2);
                nestWebView4.logInfo(str4, StringBuilderCache.release(sb2));
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS85S2100000_11 aLambdaS85S2100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        byte[] bArr = (byte[]) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (bArr == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#loadPageFrameJsList (load path-frame error: data is null) path=");
            sb.append(aLambdaS85S2100000_11.s1);
            sb.append(" pageFrame=");
            sb.append(aLambdaS85S2100000_11.s0);
            BdpLogger.e("MiniAppSources", StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('/');
        sb2.append(((MiniAppFileDao) aLambdaS85S2100000_11.l2).metaInfo.appId);
        sb2.append('/');
        sb2.append(((MiniAppFileDao) aLambdaS85S2100000_11.l2).metaInfo.getVersionType());
        sb2.append('/');
        sb2.append(((MiniAppFileDao) aLambdaS85S2100000_11.l2).metaInfo.version);
        sb2.append('/');
        String strRelease = StringBuilderCache.release(sb2);
        String str = aLambdaS85S2100000_11.s0;
        if (bArr == null) {
            bArr = new byte[0];
        }
        PkgFileData pkgFileData = new PkgFileData(strRelease, str, bArr);
        pkgFileData.LJFF = true;
        return pkgFileData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS85S2100000_11 aLambdaS85S2100000_11, Object obj, Object obj2) {
        UserTotalInfoModel.DataModel dataModel;
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        UserTotalInfoModel userTotalInfoModel = (UserTotalInfoModel) param.data;
        AccountService.ServerUserInfo serverUserInfo = null;
        if (userTotalInfoModel != null && (dataModel = userTotalInfoModel.data) != null) {
            String str = aLambdaS85S2100000_11.s1;
            String str2 = aLambdaS85S2100000_11.s0;
            UserInfoRequester userInfoRequester = (UserInfoRequester) aLambdaS85S2100000_11.l2;
            UserTotalInfoModel.DataModel.UserInfoModel userInfoModel = dataModel.userInfo;
            JSONObject jSONObject = userInfoModel._rawJson_;
            String str3 = dataModel.rawData;
            String str4 = dataModel.encryptedData;
            String str5 = dataModel.iv;
            String str6 = dataModel.signature;
            String str7 = userInfoModel.realNameAuthenticationStatus;
            String str8 = dataModel.cloudId;
            if (str8 == null || !(!StringsKt__StringsKt.isBlank(str8))) {
                str8 = null;
            }
            String strAESDecrypt = SafetyUtil.AESDecrypt(str, str2, dataModel.phoneNumber);
            if (strAESDecrypt == null || !(!StringsKt__StringsKt.isBlank(strAESDecrypt))) {
                strAESDecrypt = null;
            }
            serverUserInfo = new AccountService.ServerUserInfo(jSONObject, str3, str4, str5, str6, str7, str8, strAESDecrypt, ((DeviceInfoService) ((AbsUserInfoRequester) userInfoRequester).appContext.getService(DeviceInfoService.class)).getRealtimeDeviceInfo().getDeviceId());
        }
        return new NetResult(serverUserInfo, param.errInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS85S2100000_11 aLambdaS85S2100000_11, Object obj, Object obj2) throws CancelEvent {
        JsWorker v;
        Flow join = (Flow) obj;
        JsWorker it = (JsWorker) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.i("DebugWebViewControl", "RegulusVConsole in publish 4, finish wait");
        AbsentValue<JsWorker>.Value<JsWorker> value = ((DebugWebViewControl) aLambdaS85S2100000_11.l2).mJsWorker.getValue();
        if (value != null && (v = value.getV()) != null) {
            WorkerBridge workerBridge = v.getWorkerBridge();
            ComponentWebViewRender componentWebViewRender = ((DebugWebViewControl) aLambdaS85S2100000_11.l2).mDebugWebViewRender;
            Intrinsics.checkNotNull(componentWebViewRender);
            workerBridge.addVConsoleWeb(componentWebViewRender);
            return v.notifyWebViewReady(((DebugWebViewControl) aLambdaS85S2100000_11.l2).mVConsoleWebViewId).join(new ALambdaS51S2200000_11(v, aLambdaS85S2100000_11.s0, aLambdaS85S2100000_11.s1, (DebugWebViewControl) aLambdaS85S2100000_11.l2, 9));
        }
        throw new CancelEvent("not support worker");
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS85S2100000_11 aLambdaS85S2100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (Intrinsics.areEqual(((JsRuntime) aLambdaS85S2100000_11.l2).type, JscType.Tma.INSTANCE)) {
            IBdpService service = BdpManager.getInst().getService(BdpBulletService.class);
            Intrinsics.checkNotNullExpressionValue(service, "getInst().getService(BdpBulletService::class.java)");
            BdpBulletService.DefaultImpls.transmitNative2TmaEvent$default((BdpBulletService) service, ((JsRuntime) aLambdaS85S2100000_11.l2).getAppContext(), aLambdaS85S2100000_11.s1, LazyKt__LazyKt.lazyOf(aLambdaS85S2100000_11.s0), false, null, 24, null);
        }
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS85S2100000_11 aLambdaS85S2100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        PluginFileDao pluginDao = (PluginFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(pluginDao, "pluginDao");
        Object value = ((MiniAppFileDao) aLambdaS85S2100000_11.l2).metaInfo.LJJIJLIJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-extensionMap>(...)");
        if (((Map) value).containsKey(aLambdaS85S2100000_11.s1) && ((Boolean) PlayLetPluginAb.LIZJ.getValue()).booleanValue()) {
            return PluginSources.LIZJ(pluginDao, aLambdaS85S2100000_11.s0);
        }
        return PluginSources.LIZ(pluginDao, aLambdaS85S2100000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS85S2100000_11 aLambdaS85S2100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        byte[] bArr = (byte[]) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (bArr == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#loadPageFrameJsList (load extend page-frame error: data is null) extend=");
            sb.append(aLambdaS85S2100000_11.s0);
            sb.append(" pageFrame=");
            sb.append(aLambdaS85S2100000_11.s1);
            BdpLogger.e("MiniAppSources", StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('/');
        sb2.append(((MiniAppFileDao) aLambdaS85S2100000_11.l2).metaInfo.appId);
        sb2.append('/');
        sb2.append(((MiniAppFileDao) aLambdaS85S2100000_11.l2).metaInfo.getVersionType());
        sb2.append('/');
        sb2.append(((MiniAppFileDao) aLambdaS85S2100000_11.l2).metaInfo.version);
        sb2.append('/');
        String strRelease = StringBuilderCache.release(sb2);
        String str = aLambdaS85S2100000_11.s1;
        if (bArr == null) {
            bArr = new byte[0];
        }
        return new PkgFileData(strRelease, str, bArr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS85S2100000_11 aLambdaS85S2100000_11, Object obj, Object obj2) {
        Flow eachJoin = (Flow) obj;
        MiniAppPkgInfo pkgInfo = (MiniAppPkgInfo) obj2;
        Intrinsics.checkNotNullParameter(eachJoin, "$this$eachJoin");
        Intrinsics.checkNotNullParameter(pkgInfo, "pkgInfo");
        String strRelease = "page-frame.js";
        if (!pkgInfo.isMain) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(pkgInfo.root);
            sb.append("page-frame.js");
            strRelease = StringBuilderCache.release(sb);
        }
        PkgReader pkgReaderAndCached = ((MiniAppFileDao) aLambdaS85S2100000_11.l2).getPkgReaderAndCached(pkgInfo);
        if (BdpTrace.ENABLE) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("read path:");
            sb2.append(aLambdaS85S2100000_11.s1);
            sb2.append(" extend:");
            sb2.append(aLambdaS85S2100000_11.s0);
            sb2.append(" pageFrame:");
            sb2.append(strRelease);
            BdpTrace.appendTrace(StringBuilderCache.release(sb2), null);
        }
        return pkgReaderAndCached.loadFileData(strRelease).map(new ALambdaS85S2100000_11(aLambdaS85S2100000_11.s0, strRelease, (MiniAppFileDao) aLambdaS85S2100000_11.l2, 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS85S2100000_11 aLambdaS85S2100000_11, Object obj, Object obj2) throws Exception {
        Flow map = (Flow) obj;
        byte[] bArr = (byte[]) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (bArr != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('/');
            sb.append(((MiniAppFileDao) aLambdaS85S2100000_11.l2).metaInfo.getVersionType());
            sb.append('/');
            sb.append(((MiniAppFileDao) aLambdaS85S2100000_11.l2).metaInfo.version);
            sb.append('/');
            return new PkgFileData(StringBuilderCache.release(sb), aLambdaS85S2100000_11.s0, bArr);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("not found pathFrame:");
        sb2.append(aLambdaS85S2100000_11.s0);
        sb2.append(" from pkg reader:");
        sb2.append(aLambdaS85S2100000_11.s1);
        throw new Exception(StringBuilderCache.release(sb2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS85S2100000_11 aLambdaS85S2100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        final MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        PluginManager.PluginEntry pluginEntryLJIILJJIL = fileDao.metaInfo.LJIILJJIL(aLambdaS85S2100000_11.s1);
        if (pluginEntryLJIILJJIL != null) {
            final String str = aLambdaS85S2100000_11.s0;
            final String str2 = aLambdaS85S2100000_11.s1;
            fileDao.metaInfo.LJIILIIL(pluginEntryLJIILJJIL.id).certain(new Function3<Flow, AppConfig, Throwable, Chain<AppConfig>>() { // from class: com.bytedance.bdp.app.miniapp.pkg.base.MiniAppPkgSourcesImpl$loadAppConfig$1$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Chain<AppConfig> invoke(Flow flow, AppConfig appConfig, Throwable th) {
                    Flow certain = flow;
                    AppConfig appConfig2 = appConfig;
                    Intrinsics.checkNotNullParameter(certain, "$this$certain");
                    if (appConfig2 != null && appConfig2.isPagePathValid(str)) {
                        return Chain.Companion.simple(appConfig2);
                    }
                    return fileDao.loadAppConfig(str2);
                }
            });
        }
        String pluginName = PluginFileManager.getPluginName(aLambdaS85S2100000_11.s1);
        if (pluginName != null) {
            MiniAppPkgSourcesImpl miniAppPkgSourcesImpl = (MiniAppPkgSourcesImpl) aLambdaS85S2100000_11.l2;
            return miniAppPkgSourcesImpl.loadPluginFileDaoAndConfig(pluginName).join(new ALambdaS51S2200000_11(miniAppPkgSourcesImpl, aLambdaS85S2100000_11.s0, fileDao, aLambdaS85S2100000_11.s1, 2));
        }
        return fileDao.loadAppConfig(aLambdaS85S2100000_11.s1).map(new ALambdaS948S0100000_11((MiniAppPkgSourcesImpl) aLambdaS85S2100000_11.l2, 109));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$7(kotlin.jvm.internal.ALambdaS85S2100000_11 r9, java.lang.Object r10, java.lang.Object r11) {
        /*
            r3 = r11
            com.bytedance.bdp.appbase.chain.Flow r10 = (com.bytedance.bdp.appbase.chain.Flow) r10
            com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao r3 = (com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao) r3
            java.lang.String r0 = "$this$join"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "fileDao"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = r9.s1
            java.lang.String r4 = com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileManager.getPluginName(r0)
            r2 = 0
            if (r4 == 0) goto L5a
            java.lang.String r1 = r9.s0
            com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo r0 = r3.metaInfo
            com.tt.miniapp.PluginManager$PluginEntry r0 = r0.LJIILJJIL(r1)
            if (r0 != 0) goto L5a
        L22:
            com.bytedance.bdp.appbase.chain.Chain$Companion r0 = com.bytedance.bdp.appbase.chain.Chain.Companion
            com.bytedance.bdp.appbase.chain.Chain r0 = r0.create()
            com.bytedance.bdp.appbase.chain.MultiOptional r0 = r0.asMulti()
            kotlin.jvm.internal.ALambdaS12S3200000_11 r2 = new kotlin.jvm.internal.ALambdaS12S3200000_11
            java.lang.String r5 = r9.s1
            java.lang.String r6 = r9.s0
            java.lang.Object r7 = r9.l2
            com.bytedance.bdp.app.miniapp.pkg.base.MiniAppPkgSourcesImpl r7 = (com.bytedance.bdp.app.miniapp.pkg.base.MiniAppPkgSourcesImpl) r7
            r8 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8)
            com.bytedance.bdp.appbase.chain.MultiOptional1 r3 = r0.appendJoin(r2)
            kotlin.jvm.internal.ALambdaS230S1100000_11 r2 = new kotlin.jvm.internal.ALambdaS230S1100000_11
            java.lang.Object r1 = r9.l2
            com.bytedance.bdp.app.miniapp.pkg.base.MiniAppPkgSourcesImpl r1 = (com.bytedance.bdp.app.miniapp.pkg.base.MiniAppPkgSourcesImpl) r1
            r0 = 27
            r2.<init>(r4, r1, r0)
            com.bytedance.bdp.appbase.chain.MultiOptional2 r1 = r3.appendJoin(r2)
            r0 = 46
            kotlin.jvm.internal.AFLambdaS424S0000000_11 r0 = kotlin.jvm.internal.AFLambdaS424S0000000_11.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS424S0000000_11 r0 = (kotlin.jvm.internal.AFLambdaS424S0000000_11) r0
            com.bytedance.bdp.appbase.chain.Chain r0 = r1.combine(r0)
            return r0
        L5a:
            r4 = r2
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS85S2100000_11.invoke$7(kotlin.jvm.internal.ALambdaS85S2100000_11, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS85S2100000_11 aLambdaS85S2100000_11, Object obj, Object obj2) {
        String extend;
        Flow join = (Flow) obj;
        Pair pair = (Pair) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(pair, "pair");
        MiniAppFileDao miniAppFileDao = (MiniAppFileDao) pair.getFirst();
        AppConfig appConfig = (AppConfig) pair.getSecond();
        MiniAppPkgInfo[] pkgInfoDependByPageUrl = miniAppFileDao.getPkgInfoDependByPageUrl(aLambdaS85S2100000_11.s1);
        ArrayList arrayList = new ArrayList();
        for (MiniAppPkgInfo miniAppPkgInfo : pkgInfoDependByPageUrl) {
            arrayList.add(miniAppFileDao.getPkgReaderAndCached(miniAppPkgInfo));
        }
        PathConfig pathConfig = appConfig.getPathConfig(AppConfigParser.getPagePath(aLambdaS85S2100000_11.s0));
        if (pathConfig != null) {
            extend = pathConfig.getExtend();
        } else {
            extend = null;
        }
        InteractPkgSourceImpl interactPkgSourceImpl = (InteractPkgSourceImpl) aLambdaS85S2100000_11.l2;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            interactPkgSourceImpl.notifyV8LoadPkg((PkgReader) it.next());
        }
        if (extend != null && extend.length() != 0) {
            String pluginName = PluginFileManager.getPluginName(extend);
            if (pluginName != null) {
                return ((InteractPkgSourceImpl) aLambdaS85S2100000_11.l2).loadPluginFileDaoAndConfig(pluginName).map(new ALambdaS230S1100000_11(extend, (String) arrayList, (ArrayList<PkgReader>) 2));
            }
            MiniAppPkgInfo[] pkgInfoDependByPageUrl2 = miniAppFileDao.getPkgInfoDependByPageUrl(extend);
            ArrayList arrayList2 = new ArrayList();
            for (MiniAppPkgInfo miniAppPkgInfo2 : pkgInfoDependByPageUrl2) {
                arrayList2.add(miniAppFileDao.getPkgReaderAndCached(miniAppPkgInfo2));
            }
            InteractPkgSourceImpl interactPkgSourceImpl2 = (InteractPkgSourceImpl) aLambdaS85S2100000_11.l2;
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                PkgReader pkgReader = (PkgReader) it2.next();
                if (!arrayList.contains(pkgReader)) {
                    interactPkgSourceImpl2.notifyV8LoadPkg(pkgReader);
                    arrayList.add(pkgReader);
                }
            }
            return Chain.Companion.simple(arrayList);
        }
        return Chain.Companion.simple(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0041 A[PHI: r2
      0x0041: PHI (r2v6 java.lang.String) = (r2v4 java.lang.String), (r2v7 java.lang.String) binds: [B:16:0x003f, B:14:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$10(kotlin.jvm.internal.ALambdaS85S2100000_11 r6, java.lang.Object r7, java.lang.Object r8) {
        /*
            com.bytedance.bdp.appbase.chain.Flow r7 = (com.bytedance.bdp.appbase.chain.Flow) r7
            com.bytedance.bdp.appbase.netapi.base.NetResult r8 = (com.bytedance.bdp.appbase.netapi.base.NetResult) r8
            java.lang.String r0 = "$this$map"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "param"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            T r7 = r8.data
            com.bytedance.minigame.merge.netapi.apt.miniapp.service.PhoneNumberModel r7 = (com.bytedance.minigame.merge.netapi.apt.miniapp.service.PhoneNumberModel) r7
            java.lang.String r4 = "get phone number fail"
            r0 = 2
            r3 = 0
            if (r7 == 0) goto L70
            java.lang.String r2 = r6.s1
            java.lang.String r1 = r6.s0
            com.bytedance.minigame.merge.netapi.apt.miniapp.service.PhoneNumberModel$DataModel r0 = r7.data
            if (r0 == 0) goto L6e
            java.lang.String r0 = r0.phonenumber
        L22:
            java.lang.String r0 = com.bytedance.bdp.bdpbase.util.SafetyUtil.AESDecrypt(r2, r1, r0)
            if (r0 == 0) goto L60
            int r0 = r0.length()
            if (r0 == 0) goto L60
            java.lang.Object r6 = r6.l2
            com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener r6 = (com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener) r6
            com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult$Companion r5 = com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult.Companion
            com.bytedance.minigame.merge.netapi.apt.miniapp.service.PhoneNumberModel$DataModel r1 = r7.data
            java.lang.String r4 = ""
            if (r1 == 0) goto L3e
            java.lang.String r2 = r1.iv
            if (r2 != 0) goto L41
        L3e:
            r2 = r4
            if (r1 == 0) goto L51
        L41:
            java.lang.String r0 = r1.encrypteddata
            if (r0 == 0) goto L46
            r4 = r0
        L46:
            java.lang.String r1 = r1.cloudId
            if (r1 == 0) goto L51
            int r0 = r1.length()
            if (r0 <= 0) goto L51
            r3 = r1
        L51:
            com.bytedance.minigame.merge.appbase.service.protocol.interactgame.phonenumber.IPhoneNumberManager$EncryptedPhoneNumberInfo r0 = new com.bytedance.minigame.merge.appbase.service.protocol.interactgame.phonenumber.IPhoneNumberManager$EncryptedPhoneNumberInfo
            r0.<init>(r2, r4, r3)
            com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult r0 = r5.createOK(r0)
            r6.onCompleted(r0)
        L5d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L60:
            java.lang.Object r1 = r6.l2
            com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener r1 = (com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener) r1
            com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult$Companion r0 = com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult.Companion
            com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult r0 = r0.createInternalError(r4, r3)
            r1.onCompleted(r0)
            goto L5d
        L6e:
            r0 = r3
            goto L22
        L70:
            com.bytedance.bdp.appbase.netapi.base.ErrorInfo r2 = r8.errInfo
            int r1 = r2.errCode
            if (r1 != r0) goto L86
            java.lang.Object r2 = r6.l2
            com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener r2 = (com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener) r2
            com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult$Companion r1 = com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult.Companion
            com.bytedance.minigame.merge.appbase.service.protocol.interactgame.phonenumber.PhoneNumberConstant$GetBindPhoneNumberFailType r0 = com.bytedance.minigame.merge.appbase.service.protocol.interactgame.phonenumber.PhoneNumberConstant.GetBindPhoneNumberFailType.PLATFORM_AUTH_DENY
            com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult r0 = r1.createCustomizeFail(r0, r3)
            r2.onCompleted(r0)
            goto L5d
        L86:
            r0 = 4
            if (r1 != r0) goto L97
            java.lang.Object r1 = r6.l2
            com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener r1 = (com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener) r1
            com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult$Companion r0 = com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult.Companion
            com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult r0 = r0.createInternalError(r4, r3)
            r1.onCompleted(r0)
            goto L5d
        L97:
            java.lang.Object r1 = r6.l2
            com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener r1 = (com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener) r1
            com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult r0 = com.bytedance.bdp.appbase.cpapi.contextservice.helper.NetResultHelper.convertExtendDataServerError(r2, r3)
            r1.onCompleted(r0)
            goto L5d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS85S2100000_11.invoke$10(kotlin.jvm.internal.ALambdaS85S2100000_11, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS85S2100000_11 aLambdaS85S2100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        PackageInfo packageInfo = ((PluginContext) aLambdaS85S2100000_11.l2).allPluginIds.get(aLambdaS85S2100000_11.s1);
        if (packageInfo == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("waitServiceFileReady meta not exist xPluginId:");
            sb.append(aLambdaS85S2100000_11.s1);
            return new Event(StringBuilderCache.release(sb));
        }
        C0IX7 c0ix7 = new C0IX7(packageInfo, aLambdaS85S2100000_11.s0, "client");
        c0ix7.LJFF = System.currentTimeMillis();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(aLambdaS85S2100000_11.s1);
        sb2.append('_');
        sb2.append(aLambdaS85S2100000_11.s0);
        String strRelease = StringBuilderCache.release(sb2);
        if (!((PluginContext) aLambdaS85S2100000_11.l2).fileLoadInfo.containsKey(strRelease)) {
            ((PluginContext) aLambdaS85S2100000_11.l2).fileLoadInfo.put(strRelease, c0ix7);
        }
        c0ix7.LJ = PluginManager.isXPluginPkgExist(packageInfo);
        PuppetValue puppetValueSuspendChain = map.suspendChain();
        PluginContext pluginContext = (PluginContext) aLambdaS85S2100000_11.l2;
        PluginGroup pluginGroup = pluginContext.pluginGroup;
        String str = aLambdaS85S2100000_11.s1;
        pluginGroup.waitForFile(str, aLambdaS85S2100000_11.s0, new ALambdaS43S1300000_11(c0ix7, (C0IX7) pluginContext, (PluginContext) str, (String) puppetValueSuspendChain, (PuppetValue<Throwable>) 2));
        return (Throwable) puppetValueSuspendChain.suspend(60L, TimeUnit.SECONDS);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0041 A[PHI: r5
      0x0041: PHI (r5v6 java.lang.String) = (r5v1 java.lang.String), (r5v7 java.lang.String) binds: [B:16:0x003f, B:14:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006c A[PHI: r5
      0x006c: PHI (r5v2 java.lang.String) = (r5v1 java.lang.String), (r5v6 java.lang.String) binds: [B:16:0x003f, B:18:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006f A[PHI: r5 r6
      0x006f: PHI (r5v3 java.lang.String) = (r5v2 java.lang.String), (r5v5 java.lang.String), (r5v5 java.lang.String) binds: [B:31:0x006c, B:21:0x0048, B:23:0x004e] A[DONT_GENERATE, DONT_INLINE]
      0x006f: PHI (r6v1 java.lang.String) = (r6v0 java.lang.String), (r6v3 java.lang.String), (r6v3 java.lang.String) binds: [B:31:0x006c, B:21:0x0048, B:23:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$8(kotlin.jvm.internal.ALambdaS85S2100000_11 r10, java.lang.Object r11, java.lang.Object r12) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS85S2100000_11.invoke$8(kotlin.jvm.internal.ALambdaS85S2100000_11, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS85S2100000_11 aLambdaS85S2100000_11, Object obj, Object obj2) {
        LaunchInfo bindLaunchInfo;
        Flow map = (Flow) obj;
        NetResult netResult = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(netResult, "netResult");
        C0J04 c0j04 = (C0J04) netResult.data;
        if (c0j04 != null) {
            if (c0j04.LIZ == 0) {
                long j = c0j04.LIZIZ;
                if ((j == 2 || j == 3) && (bindLaunchInfo = MiniAppLaunchInfoPool.getBindLaunchInfo(aLambdaS85S2100000_11.s0)) != null) {
                    String str = aLambdaS85S2100000_11.s0;
                    boolean z = true;
                    if (bindLaunchInfo.getProcessType() == ProcessType.Host) {
                        String str2 = c0j04.LIZJ;
                        if (j != 3) {
                            z = false;
                        }
                        CheckSchemaUtil.showSchemaCheckFailDialog(str, str2, z);
                    } else {
                        MiniAppInnerIpcProvider miniAppInnerIpcProvider = (MiniAppInnerIpcProvider) bindLaunchInfo.getProcessMonitor().getBdpIpc().create(MiniAppInnerIpcProvider.class);
                        String str3 = c0j04.LIZJ;
                        if (j != 3) {
                            z = false;
                        }
                        miniAppInnerIpcProvider.showSchemaCheckFailDialog(str, str3, z);
                    }
                }
            }
            if (Intrinsics.areEqual(c0j04.LIZLLL, Boolean.TRUE)) {
                IBdpService service = BdpManager.getInst().getService(BdpSchemaEncodeService.class);
                Intrinsics.checkNotNullExpressionValue(service, "getInst().getService(Bdp…ncodeService::class.java)");
                BdpSchemaEncodeService.DefaultImpls.sendMpSchemaEncodeResultEvent$default((BdpSchemaEncodeService) service, (SchemaInfo) aLambdaS85S2100000_11.l2, SchemaActionEnum.CHECK_SCHEMA, aLambdaS85S2100000_11.s1, false, c0j04.LJ, 8, null);
                return null;
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS85S2100000_11(NestWebView nestWebView, String str, String str2, int i) {
        super(2);
        this.$t = i;
        this.l2 = nestWebView;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS85S2100000_11(AppbrandViewWindowBase appbrandViewWindowBase, String str, String str2, int i) {
        super(2);
        this.$t = i;
        this.l2 = appbrandViewWindowBase;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS85S2100000_11(DebugWebViewControl debugWebViewControl, String str, String str2, int i) {
        super(2);
        this.$t = i;
        this.l2 = debugWebViewControl;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS85S2100000_11(String str, String str2, String str3, ExtendDataFetchListener<C487480IxL, PhoneNumberConstant$GetBindPhoneNumberFailType> extendDataFetchListener) {
        super(2);
        this.$t = extendDataFetchListener;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS85S2100000_11(String str, String str2, InteractPkgSourceImpl interactPkgSourceImpl, int i) {
        super(2);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = interactPkgSourceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS85S2100000_11(String str, String str2, UserInfoRequester userInfoRequester, int i) {
        super(2);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = userInfoRequester;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS85S2100000_11(String str, String str2, MiniAppPkgSourcesImpl miniAppPkgSourcesImpl, int i) {
        super(2);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = miniAppPkgSourcesImpl;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS85S2100000_11(java.lang.String r3, java.lang.String r4, com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao r5, int r6) {
        /*
            r2 = this;
            r2.$t = r6
            int r6 = 1 - r6
            if (r6 == 0) goto L12
            r1 = r2
            r1.s0 = r3
            r1.s1 = r4
            r1.l2 = r5
            r0 = 2
        Le:
            r1.<init>(r0)
            return
        L12:
            r1 = r2
            r1.s1 = r3
            r1.s0 = r4
            r1.l2 = r5
            r0 = 2
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS85S2100000_11.<init>(java.lang.String, java.lang.String, com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao, int):void");
    }
}
