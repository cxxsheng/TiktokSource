package kotlin.jvm.internal;

import X.C0IWK;
import X.C474620Icb;
import X.C474650Ice;
import X.C474660Icf;
import X.C474670Icg;
import X.C475230Ida;
import X.C475340Idl;
import X.C475350Idm;
import X.C475360Idn;
import X.C484670Iso;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.interactgame.pkg.InteractPkgSourceImpl;
import com.bytedance.bdp.app.interactgame.pkg.InteractPkgSourceImpl$asyncUpdateMiniAppMetaAndPkg$3$3;
import com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService;
import com.bytedance.bdp.app.miniapp.business.security.Policy;
import com.bytedance.bdp.app.miniapp.business.security.SecurityCheckService;
import com.bytedance.bdp.app.miniapp.business.security.SecurityImageTaskManager;
import com.bytedance.bdp.app.miniapp.business.security.SecurityPornCheck;
import com.bytedance.bdp.app.miniapp.business.security.SecurityPornCheck$pornCheck$1$callback$1;
import com.bytedance.bdp.app.miniapp.business.smartclient.FeatureCenterService;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.miniapp.pkg.TeaEvent;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaLoader;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppPkgInfo;
import com.bytedance.bdp.app.miniapp.pkg.base.AsyncUpdateMetaCallback;
import com.bytedance.bdp.app.miniapp.pkg.base.MiniAppPkgSourcesImpl;
import com.bytedance.bdp.app.miniapp.pkg.base.MiniAppPkgSourcesImpl$asyncUpdateMiniAppMetaAndPkg$3$3;
import com.bytedance.bdp.app.miniapp.pkg.requester.MiniAppMetaRequester;
import com.bytedance.bdp.appbase.approute.contextservice.entity.NavigateToMiniAppError;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import com.bytedance.bdp.appbase.core.AppInfo;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.CpApiService;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.RequestCallback;
import com.bytedance.bdp.appbase.strategy.BdpAppStrategyService;
import com.bytedance.bdp.appbase.strategy.BdpHostImageXUploadListener;
import com.bytedance.bdp.appbase.strategy.StrategyEventHelper;
import com.bytedance.bdp.appbase.strategy.StrategyManager;
import com.bytedance.bdp.appbase.strategy.StrategyPictureUtil;
import com.bytedance.bdp.appbase.strategy.TaskConfig;
import com.bytedance.bdp.appbase.strategy.ipc.MainStrategyProvider;
import com.bytedance.bdp.appbase.strategy.ipc.TaskResultIpcWrapper;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.core.container.BdpAppContainer;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.cpapi.apt.api.commonBasic.builder.OnCheckForUpdateApiInvokeParamBuilder;
import com.bytedance.bdp.netapi.apt.meta.service.GameMetaFromCDNModel;
import com.bytedance.bdp.netapi.apt.meta.service.GameMetaFromCDNParams;
import com.bytedance.bdp.netapi.apt.meta.service.GameMetaModel;
import com.bytedance.bdp.netapi.apt.meta.service.GameMetaParams;
import com.bytedance.bdp.netapi.apt.meta.service.LiveMetaModel;
import com.bytedance.bdp.netapi.apt.meta.service.LiveMetaParams;
import com.bytedance.bdp.netapi.apt.meta.service.MetaModel;
import com.bytedance.bdp.netapi.apt.meta.service.MetaParams;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.core.MiniGameContextCreator;
import com.bytedance.minigame.merge.appbase.approute.contextservice.entity.NavigateToMiniAppEntity;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.business.route.MiniAppAppRouterServiceImpl;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.monitor.WebViewBlankDetector;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.ProcessType;
import com.tt.miniapp.util.BlankViewUtil;
import com.tt.miniapp.util.PictureService;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS71S0500000_11 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS71S0500000_11(C474660Icf c474660Icf, C474660Icf c474660Icf2, Bitmap bitmap, Map<String, ? extends Object> map, JSONObject jSONObject, MiniAppContext miniAppContext) {
        super(2);
        this.$t = miniAppContext;
        this.l3 = c474660Icf;
        this.l4 = c474660Icf2;
        this.l2 = bitmap;
        this.l1 = map;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS71S0500000_11(C475230Ida c475230Ida, SecurityImageTaskManager securityImageTaskManager, MiniAppContext miniAppContext, Policy policy, JSONObject jSONObject, int i) {
        super(2);
        this.$t = i;
        this.l1 = c475230Ida;
        this.l4 = securityImageTaskManager;
        this.l0 = miniAppContext;
        this.l3 = policy;
        this.l2 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS71S0500000_11(BdpAppContext bdpAppContext, BdpAppContext bdpAppContext2, BlankViewUtil.DetectResult detectResult, Ref.ObjectRef<int[]> objectRef, BlankViewUtil.DetectorConfig detectorConfig, AppbrandSinglePage appbrandSinglePage) {
        super(2);
        this.$t = appbrandSinglePage;
        this.l0 = bdpAppContext;
        this.l2 = bdpAppContext2;
        this.l4 = detectResult;
        this.l3 = objectRef;
        this.l1 = detectorConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS71S0500000_11(BdpStartUpParam bdpStartUpParam, BdpStartUpParam bdpStartUpParam2, Ref.ObjectRef<ProcessType> objectRef, SchemaInfo schemaInfo, MiniAppLaunchConfig miniAppLaunchConfig, BdpAppStatusListener bdpAppStatusListener) {
        super(2);
        this.$t = bdpAppStatusListener;
        this.l4 = bdpStartUpParam;
        this.l2 = bdpStartUpParam2;
        this.l3 = objectRef;
        this.l1 = schemaInfo;
        this.l0 = miniAppLaunchConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS71S0500000_11(SchemaInfo schemaInfo, MiniAppMetaRequester miniAppMetaRequester, Ref.LongRef longRef, Ref.LongRef longRef2, GameMetaParams gameMetaParams, int i) {
        super(2);
        this.$t = i;
        this.l1 = schemaInfo;
        this.l4 = miniAppMetaRequester;
        this.l2 = longRef;
        this.l3 = longRef2;
        this.l0 = gameMetaParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS71S0500000_11(SchemaInfo schemaInfo, MiniAppMetaRequester miniAppMetaRequester, Ref.LongRef longRef, Ref.LongRef longRef2, MetaParams metaParams, int i) {
        super(2);
        this.$t = i;
        this.l1 = schemaInfo;
        this.l4 = miniAppMetaRequester;
        this.l2 = longRef;
        this.l3 = longRef2;
        this.l0 = metaParams;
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

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS71S0500000_11 aLambdaS71S0500000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppMetaInfo meta = (MiniAppMetaInfo) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(meta, "meta");
        MetaInfo metaInfo = ((IAppInfo) aLambdaS71S0500000_11.l0).getMetaInfo();
        if (metaInfo != null && metaInfo.isWhite) {
            ((MiniAppAppRouterServiceImpl) aLambdaS71S0500000_11.l4).openJump((NavigateToMiniAppEntity) aLambdaS71S0500000_11.l2, ((SchemaInfo.VersionType) aLambdaS71S0500000_11.l3).name(), meta, (ExtendOperateListener) aLambdaS71S0500000_11.l1);
        } else {
            ((MiniAppAppRouterServiceImpl) aLambdaS71S0500000_11.l4).showDialog((NavigateToMiniAppEntity) aLambdaS71S0500000_11.l2, ((SchemaInfo.VersionType) aLambdaS71S0500000_11.l3).name(), meta, (ExtendOperateListener) aLambdaS71S0500000_11.l1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [X.0Idx] */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS71S0500000_11 aLambdaS71S0500000_11, Object obj, Object obj2) {
        final Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        TeaEvent.LIZJ((SchemaInfo) aLambdaS71S0500000_11.l1, ((MiniAppMetaRequester) aLambdaS71S0500000_11.l4).triggerType);
        ((Ref.LongRef) aLambdaS71S0500000_11.l2).element = SystemClock.elapsedRealtime();
        ((Ref.LongRef) aLambdaS71S0500000_11.l3).element = System.currentTimeMillis();
        final PuppetValue puppetValueSuspendChain = map.suspendChain("requestGameMeta suspend");
        final MiniAppMetaRequester miniAppMetaRequester = (MiniAppMetaRequester) aLambdaS71S0500000_11.l4;
        GameMetaParams gameMetaParams = (GameMetaParams) aLambdaS71S0500000_11.l0;
        final SchemaInfo schemaInfo = (SchemaInfo) aLambdaS71S0500000_11.l1;
        miniAppMetaRequester.requestGameMeta(gameMetaParams, new RequestCallback<GameMetaModel>() { // from class: X.0Idx
            @Override // com.bytedance.bdp.appbase.netapi.base.RequestCallback
            public final void onResult(NetResult<GameMetaModel> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                if (schemaInfo.getTechType() == 2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("needFetchMetaFromCDN:");
                    sb.append(miniAppMetaRequester.LIZJ);
                    BdpLogger.i("MiniAppMetaRequester", StringBuilderCache.release(sb));
                    if (miniAppMetaRequester.LIZJ) {
                        GameMetaFromCDNParams gameMetaFromCDNParams = new GameMetaFromCDNParams();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("https://");
                        sb2.append(C475480Idz.LIZ[new SecureRandom().nextInt(r2.length - 1)]);
                        gameMetaFromCDNParams.hostUrl = StringBuilderCache.release(sb2);
                        String appId = schemaInfo.getAppId();
                        String appId2 = HostAppInfoUtil.getHostInfo().getAppId();
                        Intrinsics.checkNotNullExpressionValue(appId2, "getHostInfo().appId");
                        Intrinsics.checkNotNullParameter(appId, "appId");
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("/obj/minigame-developer-public/meta/");
                        sb3.append(appId);
                        sb3.append('/');
                        sb3.append(appId2);
                        sb3.append("/android/meta.json");
                        gameMetaFromCDNParams.path = StringBuilderCache.release(sb3);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("requestMeta start:");
                        sb4.append(schemaInfo.getAppId());
                        BdpLogger.i("MiniAppMetaRequester", StringBuilderCache.release(sb4));
                        MiniAppMetaRequester miniAppMetaRequester2 = miniAppMetaRequester;
                        final Flow flow = map;
                        final PuppetValue<NetResult<GameMetaModel>> puppetValue = puppetValueSuspendChain;
                        miniAppMetaRequester2.requestGameMetaFromCDN(gameMetaFromCDNParams, new RequestCallback<GameMetaFromCDNModel>() { // from class: X.0Idy
                            @Override // com.bytedance.bdp.appbase.netapi.base.RequestCallback
                            public final void onResult(NetResult<GameMetaFromCDNModel> cdnResult) {
                                NetResult<GameMetaModel> netResult;
                                Intrinsics.checkNotNullParameter(cdnResult, "cdnResult");
                                flow.put("metaType", "backup_meta");
                                JSONObject jSONObject = cdnResult.origin;
                                if (jSONObject != null) {
                                    netResult = new NetResult<>(GameMetaModel.Companion.parseModel(jSONObject), jSONObject, cdnResult.headers, cdnResult.errInfo);
                                } else {
                                    netResult = new NetResult<>(null, jSONObject, cdnResult.headers, cdnResult.errInfo);
                                }
                                puppetValue.resume(netResult);
                            }
                        });
                        return;
                    }
                    puppetValueSuspendChain.resume(result);
                    return;
                }
                puppetValueSuspendChain.resume(result);
            }
        });
        return (NetResult) puppetValueSuspendChain.suspend();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0Ibp] */
    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS71S0500000_11 aLambdaS71S0500000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        TeaEvent.LIZJ((SchemaInfo) aLambdaS71S0500000_11.l1, ((MiniAppMetaRequester) aLambdaS71S0500000_11.l4).triggerType);
        ((Ref.LongRef) aLambdaS71S0500000_11.l2).element = SystemClock.elapsedRealtime();
        ((Ref.LongRef) aLambdaS71S0500000_11.l3).element = System.currentTimeMillis();
        final PuppetValue puppetValueSuspendChain = map.suspendChain("requestInteractMeta suspend");
        ((MiniAppMetaRequester) aLambdaS71S0500000_11.l4).requestLiveMeta((LiveMetaParams) aLambdaS71S0500000_11.l0, new RequestCallback<LiveMetaModel>() { // from class: X.0Ibp
            @Override // com.bytedance.bdp.appbase.netapi.base.RequestCallback
            public final void onResult(NetResult<LiveMetaModel> result) throws JSONException {
                JSONObject jSONObjectOptJSONObject;
                JSONArray jSONArrayOptJSONArray;
                Intrinsics.checkNotNullParameter(result, "result");
                LiveMetaModel liveMetaModel = result.data;
                if (liveMetaModel != null && (jSONObjectOptJSONObject = liveMetaModel.data.optJSONObject("packages")) != null) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "pkgListJson.keys()");
                    while (itKeys.hasNext()) {
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(itKeys.next());
                        if (jSONObjectOptJSONObject2 != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("urls")) != null) {
                            jSONObjectOptJSONObject2.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, jSONArrayOptJSONArray);
                            jSONObjectOptJSONObject2.remove("urls");
                        }
                    }
                }
                puppetValueSuspendChain.resume(result);
            }
        });
        return (NetResult) puppetValueSuspendChain.suspend();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0Ibq] */
    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS71S0500000_11 aLambdaS71S0500000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        TeaEvent.LIZJ((SchemaInfo) aLambdaS71S0500000_11.l1, ((MiniAppMetaRequester) aLambdaS71S0500000_11.l4).triggerType);
        ((Ref.LongRef) aLambdaS71S0500000_11.l2).element = SystemClock.elapsedRealtime();
        ((Ref.LongRef) aLambdaS71S0500000_11.l3).element = System.currentTimeMillis();
        final PuppetValue puppetValueSuspendChain = map.suspendChain("requestMiniAppMeta suspend");
        ((MiniAppMetaRequester) aLambdaS71S0500000_11.l4).requestMeta((MetaParams) aLambdaS71S0500000_11.l0, new RequestCallback<MetaModel>() { // from class: X.0Ibq
            @Override // com.bytedance.bdp.appbase.netapi.base.RequestCallback
            public final void onResult(NetResult<MetaModel> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                puppetValueSuspendChain.resume(result);
            }
        });
        return (NetResult) puppetValueSuspendChain.suspend();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS71S0500000_11 aLambdaS71S0500000_11, Object obj, Object obj2) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        JSONObject jSONObject = new JSONObject();
        C475230Ida c475230Ida = (C475230Ida) aLambdaS71S0500000_11.l1;
        HashSet<String> hashSet = c475230Ida.LIZ;
        SecurityImageTaskManager securityImageTaskManager = (SecurityImageTaskManager) aLambdaS71S0500000_11.l4;
        Iterator<String> it = hashSet.iterator();
        while (it.hasNext()) {
            String next = it.next();
            C475340Idl c475340Idl = securityImageTaskManager.LIZJ.get(next);
            if (c475340Idl != null) {
                jSONObject.put(next, c475340Idl.toString());
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it2 = c475230Ida.LIZIZ.entrySet().iterator();
                while (it2.hasNext()) {
                    arrayList.add(new C475350Idm(((Policy.ImgTask) ((Map.Entry) it2.next()).getKey()).name(), false, -1, null, null, false, 0L));
                }
                jSONObject.put(next, new C475340Idl(arrayList, (C475360Idn) null, 6).toString());
            }
        }
        ((SecurityImageTaskManager) aLambdaS71S0500000_11.l4).LIZJ.clear();
        BdpLogger.i("SecurityImageTaskManager", "准备上报图片检测结果 ");
        String strOptString = null;
        Event.Builder builder = Event.builder("mp_page_consistency_detection", (MiniAppContext) aLambdaS71S0500000_11.l0, null, null);
        builder.kv("result", jSONObject);
        builder.kv("business_scene", "sc_dct");
        Policy policy = (Policy) aLambdaS71S0500000_11.l3;
        policy.getClass();
        JSONObject jSONObject2 = policy.LJI;
        if (jSONObject2 != null && (jSONObjectOptJSONObject = jSONObject2.optJSONObject("sc_dct")) != null) {
            strOptString = jSONObjectOptJSONObject.optString(MiPushMessage.KEY_EXTRA);
        }
        builder.kv(MiPushMessage.KEY_EXTRA, strOptString);
        builder.addKVJsonObject((JSONObject) aLambdaS71S0500000_11.l2);
        builder.flush();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS71S0500000_11 aLambdaS71S0500000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        Flow join = (Flow) obj;
        LaunchInfo launchInfo = (LaunchInfo) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(launchInfo, "launchInfo");
        BdpAppContainer appContainer = ((BdpStartUpParam) aLambdaS71S0500000_11.l4).getAppContainer();
        String routeId = null;
        if (((Ref.ObjectRef) aLambdaS71S0500000_11.l2).element == ProcessType.Host && appContainer != null) {
            C484670Iso c484670Iso = (C484670Iso) AppContextManager.bindAppContext((SchemaInfo) aLambdaS71S0500000_11.l3, MiniGameContextCreator.Companion.getInstance(), null);
            if (c484670Iso != null) {
                BdpPool.runOnMain(new ALambdaS7S0600000_11(c484670Iso, appContainer, (SchemaInfo) aLambdaS71S0500000_11.l3, (BdpStartUpParam) aLambdaS71S0500000_11.l4, (BdpAppStatusListener) aLambdaS71S0500000_11.l0, (MiniAppLaunchConfig) aLambdaS71S0500000_11.l1, 1));
                return Chain.Companion.simple(Unit.INSTANCE);
            }
            BdpLogger.e("MiniGameStartUpManager", "#main process openGameView bindAppContext failed");
            throw new ErrorCodeEvent(ErrorCode.MAIN.BIND_BDPAPPCONTEXT_FAILED, "bind appContext failed", null, null);
        }
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#openGameView ipcLaunch appId=");
        sb.append(((SchemaInfo) aLambdaS71S0500000_11.l3).getAppId());
        sb.append(" routeId=");
        BdpStartUpParam startUpParam = ((MiniAppLaunchConfig) aLambdaS71S0500000_11.l1).getStartUpParam();
        if (startUpParam != null) {
            routeId = startUpParam.getRouteId();
        }
        sb.append(routeId);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("MiniGameStartUpManager", objArr);
        return Chain.Companion.create().map(new ALambdaS172S0400000_11(launchInfo, (MiniAppLaunchConfig) aLambdaS71S0500000_11.l1, (SchemaInfo) aLambdaS71S0500000_11.l3, (BdpAppStatusListener) aLambdaS71S0500000_11.l0, 21));
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS71S0500000_11 aLambdaS71S0500000_11, Object obj, Object obj2) {
        Integer numValueOf;
        Flow map = (Flow) obj;
        MiniAppMetaInfo meta = (MiniAppMetaInfo) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(meta, "meta");
        MetaInfo metaInfo = ((IAppInfo) aLambdaS71S0500000_11.l0).getMetaInfo();
        if (metaInfo != null && metaInfo.isWhite) {
            ((com.tt.miniapp.business.route.MiniAppAppRouterServiceImpl) aLambdaS71S0500000_11.l4).openJump((com.bytedance.bdp.appbase.approute.contextservice.entity.NavigateToMiniAppEntity) aLambdaS71S0500000_11.l2, ((SchemaInfo.VersionType) aLambdaS71S0500000_11.l3).name(), meta, (ExtendOperateListener) aLambdaS71S0500000_11.l1);
        } else {
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson(((com.tt.miniapp.business.route.MiniAppAppRouterServiceImpl) aLambdaS71S0500000_11.l4).BDP_NAVIGATE_MINIAPP_TOAST_CONFIG);
            if (settingJson != null && (numValueOf = Integer.valueOf(settingJson.optInt("strategy"))) != null && numValueOf.intValue() == 1) {
                ((com.tt.miniapp.business.route.MiniAppAppRouterServiceImpl) aLambdaS71S0500000_11.l4).showDuxDialog((com.bytedance.bdp.appbase.approute.contextservice.entity.NavigateToMiniAppEntity) aLambdaS71S0500000_11.l2, ((SchemaInfo.VersionType) aLambdaS71S0500000_11.l3).name(), meta, (ExtendOperateListener) aLambdaS71S0500000_11.l1);
            } else {
                ((com.tt.miniapp.business.route.MiniAppAppRouterServiceImpl) aLambdaS71S0500000_11.l4).showDialog((com.bytedance.bdp.appbase.approute.contextservice.entity.NavigateToMiniAppEntity) aLambdaS71S0500000_11.l2, ((SchemaInfo.VersionType) aLambdaS71S0500000_11.l3).name(), meta, (ExtendOperateListener) aLambdaS71S0500000_11.l1);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [T, int[]] */
    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS71S0500000_11 aLambdaS71S0500000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        boolean zIsEnableSnapshotWithPixelCpy = ((PictureService) ((BdpAppContext) aLambdaS71S0500000_11.l0).getService(PictureService.class)).isEnableSnapshotWithPixelCpy();
        if (Build.VERSION.SDK_INT >= 26 && zIsEnableSnapshotWithPixelCpy) {
            ((BlankViewUtil.DetectResult) aLambdaS71S0500000_11.l2).setSnapshotFunType(1);
            ?? r2 = {0, 0};
            ((Ref.ObjectRef) aLambdaS71S0500000_11.l4).element = r2;
            if (!PictureService.Companion.getTitleBarAndBottomBarHeight((BdpAppContext) aLambdaS71S0500000_11.l0, r2)) {
                ((Ref.ObjectRef) aLambdaS71S0500000_11.l4).element = null;
            }
            if (((BlankViewUtil.DetectorConfig) aLambdaS71S0500000_11.l3).getPixelCopyRunUiThread()) {
                return WebViewBlankDetector.Companion.getScreenshotFromMainThread((BdpAppContext) aLambdaS71S0500000_11.l0, (BlankViewUtil.DetectResult) aLambdaS71S0500000_11.l2);
            }
            return WebViewBlankDetector.Companion.getScreenshotByPixelCpy((BdpAppContext) aLambdaS71S0500000_11.l0, (AppbrandSinglePage) aLambdaS71S0500000_11.l1, (BlankViewUtil.DetectResult) aLambdaS71S0500000_11.l2);
        }
        ((BlankViewUtil.DetectResult) aLambdaS71S0500000_11.l2).setSnapshotFunType(0);
        return WebViewBlankDetector.Companion.getScreenshot((BdpAppContext) aLambdaS71S0500000_11.l0, (AppbrandSinglePage) aLambdaS71S0500000_11.l1, (BlankViewUtil.DetectResult) aLambdaS71S0500000_11.l2, "micro_app");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS71S0500000_11 aLambdaS71S0500000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        C474660Icf c474660Icf = (C474660Icf) ((ConcurrentHashMap) aLambdaS71S0500000_11.l1).get("porn");
        String name = null;
        if (((Boolean) ((SecurityPornCheck) aLambdaS71S0500000_11.l4).LIZJ.getValue()).booleanValue() && c474660Icf != null) {
            T t2 = ((Ref.ObjectRef) aLambdaS71S0500000_11.l2).element;
            if (t2 != 0) {
                SecurityPornCheck securityPornCheck = (SecurityPornCheck) aLambdaS71S0500000_11.l4;
                MiniAppContext miniAppContext = (MiniAppContext) aLambdaS71S0500000_11.l0;
                Intrinsics.checkNotNull(t2);
                File file = (File) ((Ref.ObjectRef) aLambdaS71S0500000_11.l3).element;
                securityPornCheck.getClass();
                Chain<Object> chainCreate = Chain.Companion.create();
                chainCreate.runOnIO();
                return chainCreate.map(new ALambdaS71S0500000_11(c474660Icf, securityPornCheck, (Bitmap) t2, miniAppContext, file, 4));
            }
            BdpLogger.i("PICS_CHECK", "「图片检测」：截图 bitmap 为 null");
            Chain.Companion companion = Chain.Companion;
            StrategyManager.Strategy strategy = (StrategyManager.Strategy) ((SecurityPornCheck) aLambdaS71S0500000_11.l4).LIZ.getValue();
            if (strategy != null) {
                name = strategy.getName();
            }
            return companion.simple(new C474650Ice(false, "「色导检测」：截图 bitmap 为 null。", name, 956));
        }
        return Chain.Companion.simple(new C474650Ice(true, null, null, 2046));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS71S0500000_11 aLambdaS71S0500000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        final C474660Icf c474660Icf = (C474660Icf) ((ConcurrentHashMap) aLambdaS71S0500000_11.l1).get("policy");
        String name = null;
        if (((Boolean) ((SecurityPornCheck) aLambdaS71S0500000_11.l4).LIZLLL.getValue()).booleanValue() && c474660Icf != null) {
            Chain.Companion companion = Chain.Companion;
            StrategyManager.Strategy strategy = (StrategyManager.Strategy) ((SecurityPornCheck) aLambdaS71S0500000_11.l4).LIZIZ.getValue();
            if (strategy != null) {
                name = strategy.getName();
            }
            Object objSimple = companion.simple(new C474650Ice(false, "「图片涉政检测」：截图 bitmap 为 null。", name, 956));
            final Bitmap bitmap = (Bitmap) ((Ref.ObjectRef) aLambdaS71S0500000_11.l2).element;
            if (bitmap != null) {
                final SecurityPornCheck securityPornCheck = (SecurityPornCheck) aLambdaS71S0500000_11.l4;
                final MiniAppContext miniAppContext = (MiniAppContext) aLambdaS71S0500000_11.l0;
                final File file = (File) ((Ref.ObjectRef) aLambdaS71S0500000_11.l3).element;
                securityPornCheck.getClass();
                final long jCurrentTimeMillis = System.currentTimeMillis();
                Chain<Object> chainCreate = companion.create();
                chainCreate.runOnIO();
                objSimple = chainCreate.map(new Function2<Flow, Object, C474650Ice>() { // from class: com.bytedance.bdp.app.miniapp.business.security.SecurityPornCheck$policyCheck$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ C474650Ice invoke(Flow flow, Object obj3) throws JSONException {
                        int iOptInt;
                        JSONObject extra;
                        String strOptString;
                        JSONObject extra2;
                        Flow map = flow;
                        Intrinsics.checkNotNullParameter(map, "$this$map");
                        C474650Ice c474650Ice = new C474650Ice(false, null, null, 2047);
                        PuppetValue puppetValueSuspendChain = map.suspendChain();
                        double d = c474660Icf.LIZIZ;
                        c474650Ice.LJIIJ = "policy_check";
                        TaskConfig taskConfig = new TaskConfig("policy_check");
                        JSONObject jSONObject = new JSONObject();
                        SecurityPornCheck securityPornCheck2 = securityPornCheck;
                        StrategyManager.Strategy strategy2 = (StrategyManager.Strategy) securityPornCheck2.LIZIZ.getValue();
                        if (strategy2 != null && (extra2 = strategy2.getExtra()) != null) {
                            iOptInt = extra2.optInt("preprocess_type", 0);
                        } else {
                            iOptInt = 0;
                        }
                        StrategyManager.Strategy strategy3 = (StrategyManager.Strategy) securityPornCheck2.LIZIZ.getValue();
                        String str = "";
                        if (strategy3 != null && (extra = strategy3.getExtra()) != null && (strOptString = extra.optString("algorithm_extra", "")) != null) {
                            str = strOptString;
                        }
                        jSONObject.put("preprocess_type", iOptInt);
                        jSONObject.put("algorithm_extra", str);
                        final C474620Icb c474620Icb = new C474620Icb(c474650Ice, d, jCurrentTimeMillis, puppetValueSuspendChain);
                        if (ProcessUtil.isMainProcess(miniAppContext.getApplicationContext())) {
                            ((BdpAppStrategyService) BdpManager.getInst().getService(BdpAppStrategyService.class)).inference(taskConfig, c474620Icb, jSONObject, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("image", bitmap)), false);
                        } else {
                            File pic$default = file;
                            if (pic$default == null) {
                                StrategyPictureUtil strategyPictureUtil = StrategyPictureUtil.INSTANCE;
                                Application applicationContext = miniAppContext.getApplicationContext();
                                Intrinsics.checkNotNullExpressionValue(applicationContext, "appContext.applicationContext");
                                pic$default = StrategyPictureUtil.formatPic$default(strategyPictureUtil, applicationContext, bitmap, true, null, 0L, 24, null);
                                if (pic$default == null) {
                                    long j = jCurrentTimeMillis;
                                    c474650Ice.LIZIZ = false;
                                    c474650Ice.LJI = "「图片涉政」跨进程生成截图文件为空";
                                    c474650Ice.LJII = Long.valueOf(System.currentTimeMillis() - j);
                                    return c474650Ice;
                                }
                            }
                            ((MainStrategyProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(MainStrategyProvider.class)).inference(taskConfig, jSONObject, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("image", pic$default.getAbsolutePath())), false, new IpcBaseCallback<TaskResultIpcWrapper>() { // from class: com.bytedance.bdp.app.miniapp.business.security.SecurityPornCheck$policyCheck$1.2
                                @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                                public void onResponse(int i, String str2, TaskResultIpcWrapper taskResultIpcWrapper) throws JSONException {
                                    if (i == 100 && taskResultIpcWrapper != null) {
                                        c474620Icb.onResult(taskResultIpcWrapper.getSuccess(), taskResultIpcWrapper.getError(), taskResultIpcWrapper.getOutputData(), taskResultIpcWrapper.getExtraParams(), taskResultIpcWrapper.getPackageInfo());
                                        return;
                                    }
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("pornCheck ipc fail, message: ");
                                    sb.append(str2);
                                    BdpLogger.e("PICS_CHECK", StringBuilderCache.release(sb));
                                }
                            });
                        }
                        return (C474650Ice) puppetValueSuspendChain.suspend(15L, TimeUnit.SECONDS);
                    }
                });
            }
            if (((Ref.ObjectRef) aLambdaS71S0500000_11.l2).element == 0) {
                BdpLogger.i("PICS_CHECK", "「图片检测」：截图 bitmap 为 null");
            }
            return objSimple;
        }
        return Chain.Companion.simple(new C474650Ice(true, null, null, 2046));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS71S0500000_11 aLambdaS71S0500000_11, Object obj, Object obj2) throws JSONException {
        String name;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        String absolutePath = null;
        C474650Ice c474650Ice = new C474650Ice(false, null, null, 2047);
        double d = ((C474660Icf) aLambdaS71S0500000_11.l1).LIZIZ;
        if (d < 0.0d) {
            BdpLogger.d("PICS_CHECK", "「色情检测」检测规则解析失败，threshold 为空或者 < 0");
            c474650Ice.LIZIZ = false;
            c474650Ice.LJI = "pornCheck 检测规则解析失败，threshold 为空或者 < 0";
            return c474650Ice;
        }
        StrategyManager.Strategy strategy = (StrategyManager.Strategy) ((SecurityPornCheck) aLambdaS71S0500000_11.l4).LIZ.getValue();
        if (strategy != null && (name = strategy.getName()) != null) {
            c474650Ice.LJIIJ = name;
            PuppetValue puppetValueSuspendChain = map.suspendChain();
            TaskConfig taskConfig = new TaskConfig(name);
            JSONObject jSONObjectPut = new JSONObject().put("snapshot", (Bitmap) aLambdaS71S0500000_11.l2);
            final SecurityPornCheck$pornCheck$1$callback$1 securityPornCheck$pornCheck$1$callback$1 = new SecurityPornCheck$pornCheck$1$callback$1(c474650Ice, d, puppetValueSuspendChain);
            if (ProcessUtils.isMainProcess(((MiniAppContext) aLambdaS71S0500000_11.l0).getApplicationContext())) {
                ((BdpAppStrategyService) BdpManager.getInst().getService(BdpAppStrategyService.class)).pornCheck(taskConfig, securityPornCheck$pornCheck$1$callback$1, jSONObjectPut);
            } else {
                File file = (File) aLambdaS71S0500000_11.l3;
                if (file != null) {
                    absolutePath = file.getAbsolutePath();
                }
                jSONObjectPut.put("snapshot_file_path", absolutePath);
                ((MainStrategyProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(MainStrategyProvider.class)).pornCheck(taskConfig, jSONObjectPut, new IpcBaseCallback<TaskResultIpcWrapper>() { // from class: com.bytedance.bdp.app.miniapp.business.security.SecurityPornCheck$pornCheck$1$2
                    @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                    public void onResponse(int i, String str, TaskResultIpcWrapper taskResultIpcWrapper) {
                        if (i == 100 && taskResultIpcWrapper != null) {
                            securityPornCheck$pornCheck$1$callback$1.onResult(taskResultIpcWrapper.getSuccess(), taskResultIpcWrapper.getError(), taskResultIpcWrapper.getOutputData(), taskResultIpcWrapper.getExtraParams(), taskResultIpcWrapper.getPackageInfo());
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("pornCheck ipc fail, message: ");
                        sb.append(str);
                        BdpLogger.e("PICS_CHECK", StringBuilderCache.release(sb));
                    }
                });
            }
            return (C474650Ice) puppetValueSuspendChain.suspend();
        }
        c474650Ice.LIZIZ = false;
        c474650Ice.LJI = "pornCheck strategy 解析错误";
        return c474650Ice;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS71S0500000_11 aLambdaS71S0500000_11, Object obj, Object obj2) {
        boolean z;
        Flow join = (Flow) obj;
        MiniAppMetaInfo newMetaInfo = (MiniAppMetaInfo) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(newMetaInfo, "newMetaInfo");
        ErrorCode.META metaCheckMetaValid = MiniAppMetaLoader.checkMetaValid((Context) aLambdaS71S0500000_11.l1, newMetaInfo);
        if (metaCheckMetaValid != null) {
            AsyncUpdateMetaCallback asyncUpdateMetaCallback = (AsyncUpdateMetaCallback) aLambdaS71S0500000_11.l0;
            if (asyncUpdateMetaCallback != null) {
                asyncUpdateMetaCallback.onFailure(metaCheckMetaValid);
            }
            return Chain.Companion.simple(Unit.INSTANCE);
        }
        if (((MiniAppMetaInfo) aLambdaS71S0500000_11.l2).versionCode != newMetaInfo.versionCode) {
            z = true;
        } else {
            z = false;
        }
        AsyncUpdateMetaCallback asyncUpdateMetaCallback2 = (AsyncUpdateMetaCallback) aLambdaS71S0500000_11.l0;
        if (asyncUpdateMetaCallback2 != null) {
            asyncUpdateMetaCallback2.onSuccess(z);
        }
        BdpAppContext appContext = ((InteractPkgSourceImpl) aLambdaS71S0500000_11.l4).getAppContext();
        boolean zAreEqual = Intrinsics.areEqual(((MiniAppMetaInfo) aLambdaS71S0500000_11.l2).version, newMetaInfo.version);
        MiniAppMetaInfo miniAppMetaInfo = (MiniAppMetaInfo) aLambdaS71S0500000_11.l2;
        String str = miniAppMetaInfo.version;
        long j = miniAppMetaInfo.versionCode;
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_version_info", appContext, null, null);
        builder.lazyParamsBuilder(new C0IWK(zAreEqual, str, j));
        builder.flush();
        try {
            IApiRuntime apiRuntime = ((CpApiService) ((InteractPkgSourceImpl) aLambdaS71S0500000_11.l4).getAppContext().getService(CpApiService.class)).getApiRuntime();
            JsRuntimeService jsRuntimeService = (JsRuntimeService) aLambdaS71S0500000_11.l3;
            ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
            OnCheckForUpdateApiInvokeParamBuilder onCheckForUpdateApiInvokeParamBuilderCreate = OnCheckForUpdateApiInvokeParamBuilder.create();
            onCheckForUpdateApiInvokeParamBuilderCreate.hasUpdate(Boolean.valueOf(z));
            BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onCheckForUpdateApiInvokeParamBuilderCreate.build();
            Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "create()\n               …                 .build()");
            jsRuntimeService.handleApiInvoke(companion.create(apiRuntime, "onCheckForUpdate", bdpCpApiInvokeParamBuild).build());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.pk.InteractPkgSourceImpl$asyncUpdateMiniAppMetaAndPkg$3", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("onCheckForUpdate", e);
        }
        if (!z) {
            return Chain.Companion.simple(Unit.INSTANCE);
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Chain<N> map = Chain.Companion.create().map(new ALambdaS331S0300000_11((Context) aLambdaS71S0500000_11.l1, (Context) newMetaInfo, (MiniAppMetaInfo) objectRef, (Ref.ObjectRef<MiniAppFileDao>) 0));
        BdpTask.Builder builder2 = new BdpTask.Builder();
        builder2.onIO();
        builder2.group(((InteractPkgSourceImpl) aLambdaS71S0500000_11.l4).mAsyncPkgDownloadTaskGroup);
        map.postOnTask(builder2);
        Chain map2 = map.asList((InteractPkgSourceImpl$asyncUpdateMiniAppMetaAndPkg$3$3) new Function2<Flow, List<? extends MiniAppPkgInfo>, List<? extends MiniAppPkgInfo>>() { // from class: com.bytedance.bdp.app.interactgame.pkg.InteractPkgSourceImpl$asyncUpdateMiniAppMetaAndPkg$3$3
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ List<? extends MiniAppPkgInfo> invoke(Flow flow, List<? extends MiniAppPkgInfo> list) {
                Flow asList = flow;
                List<? extends MiniAppPkgInfo> it = list;
                Intrinsics.checkNotNullParameter(asList, "$this$asList");
                Intrinsics.checkNotNullParameter(it, "it");
                return it;
            }
        }).eachJoin(new ALambdaS948S0100000_11(objectRef, (Ref.ObjectRef<MiniAppFileDao>) 67)).map(new ALambdaS172S0400000_11((InteractPkgSourceImpl) aLambdaS71S0500000_11.l4, (JsRuntimeService) aLambdaS71S0500000_11.l3, newMetaInfo, (MiniAppMetaInfo) aLambdaS71S0500000_11.l2, 4));
        final ALambdaS587S0200000_11 aLambdaS587S0200000_11 = new ALambdaS587S0200000_11((InteractPkgSourceImpl) aLambdaS71S0500000_11.l4, (JsRuntimeService) aLambdaS71S0500000_11.l3, 17);
        return map2.catchJava(Throwable.class, new ICnCall() { // from class: X.0Hnx
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aLambdaS587S0200000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS71S0500000_11 aLambdaS71S0500000_11, Object obj, Object obj2) throws JSONException {
        double d;
        JSONObject jSONObject;
        final JSONObject jSONObject2;
        String str;
        Long lValueOf;
        String str2;
        String str3;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        double d2 = ((C474660Icf) aLambdaS71S0500000_11.l3).LIZIZ;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C474670Icg c474670IcgSyncDecodeQRCodeWithCache = ((FeatureCenterService) BdpManager.getInst().getService(FeatureCenterService.class)).syncDecodeQRCodeWithCache((Bitmap) aLambdaS71S0500000_11.l4);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (c474670IcgSyncDecodeQRCodeWithCache != null && (str3 = c474670IcgSyncDecodeQRCodeWithCache.LIZ) != null && !StringsKt__StringsKt.isBlank(str3)) {
            d = 1.0d;
        } else {
            d = 0.0d;
        }
        Object obj3 = ((Map) aLambdaS71S0500000_11.l2).get("common_params");
        if (!(obj3 instanceof JSONObject) || (jSONObject = (JSONObject) obj3) == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject2 = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.bu.sec.SecurityPornCheck$qrCodeCheck$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reportParams 创建失败\n");
            sb.append(e);
            BdpLogger.i("PICS_CHECK", StringBuilderCache.release(sb));
            jSONObject2 = new JSONObject();
        }
        JsonUtils.Companion companion = JsonUtils.Companion;
        if (c474670IcgSyncDecodeQRCodeWithCache != null) {
            str = c474670IcgSyncDecodeQRCodeWithCache.LIZ;
        } else {
            str = null;
        }
        companion.safePutObj(jSONObject2, "h5_qrcode_url", str);
        companion.safePutObj(jSONObject2, "algorithm_duration", Long.valueOf(jCurrentTimeMillis2));
        if (c474670IcgSyncDecodeQRCodeWithCache != null) {
            lValueOf = Long.valueOf(c474670IcgSyncDecodeQRCodeWithCache.LIZIZ);
        } else {
            lValueOf = null;
        }
        companion.safePutObj(jSONObject2, "detect_duration", lValueOf);
        companion.safePutObj(jSONObject2, "business_scene", "microapp_page_qrcode_detect");
        companion.safePutObj(jSONObject2, "result", String.valueOf(d));
        companion.safePutObj(jSONObject2, MiPushMessage.KEY_EXTRA, ((JSONObject) aLambdaS71S0500000_11.l1).optString(MiPushMessage.KEY_EXTRA));
        Object[] objArr = new Object[1];
        StringBuilder sb2 = new StringBuilder("「图片二维码检测」qrCodeText = ");
        if (c474670IcgSyncDecodeQRCodeWithCache != null) {
            str2 = c474670IcgSyncDecodeQRCodeWithCache.LIZ;
        } else {
            str2 = null;
        }
        sb2.append(str2);
        objArr[0] = sb2.toString();
        BdpLogger.i("PICS_CHECK", objArr);
        if (((JSONObject) aLambdaS71S0500000_11.l1).optBoolean("capture") && d >= d2) {
            SecurityCheckService securityCheckService = (SecurityCheckService) BdpManager.getInst().getService(SecurityCheckService.class);
            Bitmap bitmap = (Bitmap) aLambdaS71S0500000_11.l4;
            final MiniAppContext miniAppContext = (MiniAppContext) aLambdaS71S0500000_11.l0;
            securityCheckService.uploadImage(bitmap, new BdpHostImageXUploadListener() { // from class: X.0Icd
                @Override // com.bytedance.bdp.appbase.strategy.BdpHostImageXUploadListener
                public final void onResult(boolean z, String str4, String str5, Map<String, ? extends Object> map2) throws JSONException {
                    if (z) {
                        jSONObject2.put("screen_pic", str4);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("图片上传成功，imageTosKey = ");
                        sb3.append(str4);
                        BdpLogger.i("PICS_CHECK", StringBuilderCache.release(sb3));
                    } else {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("图片上传失败，imageTosKey = ");
                        sb4.append(str4);
                        sb4.append(", extraMsg = ");
                        sb4.append(str5);
                        BdpLogger.i("PICS_CHECK", StringBuilderCache.release(sb4));
                    }
                    jSONObject2.put("duration", System.currentTimeMillis() - jCurrentTimeMillis);
                    StrategyEventHelper strategyEventHelper = StrategyEventHelper.INSTANCE;
                    AppInfo appInfo = miniAppContext.getAppInfo();
                    Intrinsics.checkNotNullExpressionValue(appInfo, "appContext.appInfo");
                    strategyEventHelper.reportBusinessEvent(appInfo, jSONObject2);
                }
            });
        } else if (d >= d2) {
            jSONObject2.put("duration", System.currentTimeMillis() - jCurrentTimeMillis);
            StrategyEventHelper strategyEventHelper = StrategyEventHelper.INSTANCE;
            AppInfo appInfo = ((MiniAppContext) aLambdaS71S0500000_11.l0).getAppInfo();
            Intrinsics.checkNotNullExpressionValue(appInfo, "appContext.appInfo");
            strategyEventHelper.reportBusinessEvent(appInfo, jSONObject2);
        }
        return new C474650Ice(true, null, null, 2046);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS71S0500000_11 aLambdaS71S0500000_11, Object obj, Object obj2) {
        boolean z;
        Flow join = (Flow) obj;
        MiniAppMetaInfo newMetaInfo = (MiniAppMetaInfo) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(newMetaInfo, "newMetaInfo");
        ErrorCode.META metaCheckMetaValid = MiniAppMetaLoader.checkMetaValid((Context) aLambdaS71S0500000_11.l1, newMetaInfo);
        if (metaCheckMetaValid != null) {
            AsyncUpdateMetaCallback asyncUpdateMetaCallback = (AsyncUpdateMetaCallback) aLambdaS71S0500000_11.l0;
            if (asyncUpdateMetaCallback != null) {
                asyncUpdateMetaCallback.onFailure(metaCheckMetaValid);
            }
            return Chain.Companion.simple(Unit.INSTANCE);
        }
        if (((MiniAppMetaInfo) aLambdaS71S0500000_11.l2).versionCode != newMetaInfo.versionCode) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((MiniAppPkgSourcesImpl) aLambdaS71S0500000_11.l4).TAG);
        sb.append("_hasUpdate");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("hasUpdate=");
        sb2.append(z);
        sb2.append(", curMetaInfo.versionCode=");
        sb2.append(((MiniAppMetaInfo) aLambdaS71S0500000_11.l2).getVersionType());
        sb2.append(", newMeta.verisonCode=");
        sb2.append(newMetaInfo.versionCode);
        BdpLogger.i(strRelease, StringBuilderCache.release(sb2));
        AsyncUpdateMetaCallback asyncUpdateMetaCallback2 = (AsyncUpdateMetaCallback) aLambdaS71S0500000_11.l0;
        if (asyncUpdateMetaCallback2 != null) {
            asyncUpdateMetaCallback2.onSuccess(z);
        }
        BdpAppContext appContext = ((MiniAppPkgSourcesImpl) aLambdaS71S0500000_11.l4).getAppContext();
        boolean zAreEqual = Intrinsics.areEqual(((MiniAppMetaInfo) aLambdaS71S0500000_11.l2).version, newMetaInfo.version);
        MiniAppMetaInfo miniAppMetaInfo = (MiniAppMetaInfo) aLambdaS71S0500000_11.l2;
        InnerEventHelper.mpVersionInfo(appContext, zAreEqual, miniAppMetaInfo.version, miniAppMetaInfo.versionCode);
        try {
            IApiRuntime apiRuntime = ((CpApiService) ((MiniAppPkgSourcesImpl) aLambdaS71S0500000_11.l4).getAppContext().getService(CpApiService.class)).getApiRuntime();
            ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
            OnCheckForUpdateApiInvokeParamBuilder onCheckForUpdateApiInvokeParamBuilderCreate = OnCheckForUpdateApiInvokeParamBuilder.create();
            onCheckForUpdateApiInvokeParamBuilderCreate.hasUpdate(Boolean.valueOf(z));
            BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onCheckForUpdateApiInvokeParamBuilderCreate.build();
            Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "create()\n               …                 .build()");
            ApiInvokeInfo apiInvokeInfoBuild = companion.create(apiRuntime, "onCheckForUpdate", bdpCpApiInvokeParamBuild).build();
            ((BdpAnnieContainerService) BdpManager.getInst().getService(BdpAnnieContainerService.class)).sendMsgToLynxTmaCore(((MiniAppPkgSourcesImpl) aLambdaS71S0500000_11.l4).getAppContext(), apiInvokeInfoBuild.getApiName(), apiInvokeInfoBuild.getJsonParams().toJson());
            ((JsRuntimeService) aLambdaS71S0500000_11.l3).handleApiInvoke(apiInvokeInfoBuild);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.pk.ba.MiniAppPkgSourcesImpl$asyncUpdateMiniAppMetaAndPkg$3", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("onCheckForUpdate", e);
        }
        if (!z) {
            return Chain.Companion.simple(Unit.INSTANCE);
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Chain<N> map = Chain.Companion.create().map(new ALambdaS331S0300000_11((Context) aLambdaS71S0500000_11.l1, (Context) newMetaInfo, (MiniAppMetaInfo) objectRef, (Ref.ObjectRef<MiniAppFileDao>) 15));
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onIO();
        builder.group(((MiniAppPkgSourcesImpl) aLambdaS71S0500000_11.l4).mAsyncPkgDownloadTaskGroup);
        map.postOnTask(builder);
        Chain map2 = map.asList((MiniAppPkgSourcesImpl$asyncUpdateMiniAppMetaAndPkg$3$3) new Function2<Flow, List<? extends MiniAppPkgInfo>, List<? extends MiniAppPkgInfo>>() { // from class: com.bytedance.bdp.app.miniapp.pkg.base.MiniAppPkgSourcesImpl$asyncUpdateMiniAppMetaAndPkg$3$3
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ List<? extends MiniAppPkgInfo> invoke(Flow flow, List<? extends MiniAppPkgInfo> list) {
                Flow asList = flow;
                List<? extends MiniAppPkgInfo> it = list;
                Intrinsics.checkNotNullParameter(asList, "$this$asList");
                Intrinsics.checkNotNullParameter(it, "it");
                return it;
            }
        }).eachJoin(new ALambdaS948S0100000_11(objectRef, (Ref.ObjectRef<MiniAppFileDao>) 108)).map(new ALambdaS172S0400000_11((MiniAppPkgSourcesImpl) aLambdaS71S0500000_11.l4, (JsRuntimeService) aLambdaS71S0500000_11.l3, newMetaInfo, (MiniAppMetaInfo) aLambdaS71S0500000_11.l2, 11));
        final ALambdaS587S0200000_11 aLambdaS587S0200000_11 = new ALambdaS587S0200000_11((MiniAppPkgSourcesImpl) aLambdaS71S0500000_11.l4, (JsRuntimeService) aLambdaS71S0500000_11.l3, 45);
        return map2.catchJava(Throwable.class, new ICnCall() { // from class: X.0HoF
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aLambdaS587S0200000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS71S0500000_11(C474660Icf c474660Icf, SecurityPornCheck securityPornCheck, Bitmap bitmap, MiniAppContext miniAppContext, File file, int i) {
        super(2);
        this.$t = i;
        this.l1 = c474660Icf;
        this.l4 = securityPornCheck;
        this.l2 = bitmap;
        this.l0 = miniAppContext;
        this.l3 = file;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS71S0500000_11(ConcurrentHashMap concurrentHashMap, ConcurrentHashMap<String, C474660Icf> concurrentHashMap2, SecurityPornCheck securityPornCheck, Ref.ObjectRef<Bitmap> objectRef, MiniAppContext miniAppContext, Ref.ObjectRef<File> objectRef2) {
        super(2);
        this.$t = objectRef2;
        this.l1 = concurrentHashMap;
        this.l4 = concurrentHashMap2;
        this.l2 = securityPornCheck;
        this.l0 = objectRef;
        this.l3 = miniAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS71S0500000_11(Context context, MiniAppMetaInfo miniAppMetaInfo, AsyncUpdateMetaCallback asyncUpdateMetaCallback, InteractPkgSourceImpl interactPkgSourceImpl, JsRuntimeService jsRuntimeService, int i) {
        super(2);
        this.$t = i;
        this.l1 = context;
        this.l2 = miniAppMetaInfo;
        this.l0 = asyncUpdateMetaCallback;
        this.l4 = interactPkgSourceImpl;
        this.l3 = jsRuntimeService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS71S0500000_11(Context context, MiniAppMetaInfo miniAppMetaInfo, MiniAppPkgSourcesImpl miniAppPkgSourcesImpl, AsyncUpdateMetaCallback asyncUpdateMetaCallback, JsRuntimeService jsRuntimeService, int i) {
        super(2);
        this.$t = i;
        this.l1 = context;
        this.l2 = miniAppMetaInfo;
        this.l4 = miniAppPkgSourcesImpl;
        this.l0 = asyncUpdateMetaCallback;
        this.l3 = jsRuntimeService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS71S0500000_11(IAppInfo iAppInfo, IAppInfo iAppInfo2, com.tt.miniapp.business.route.MiniAppAppRouterServiceImpl miniAppAppRouterServiceImpl, com.bytedance.bdp.appbase.approute.contextservice.entity.NavigateToMiniAppEntity navigateToMiniAppEntity, SchemaInfo.VersionType versionType, ExtendOperateListener<NavigateToMiniAppError> extendOperateListener) {
        super(2);
        this.$t = extendOperateListener;
        this.l0 = iAppInfo;
        this.l4 = iAppInfo2;
        this.l2 = miniAppAppRouterServiceImpl;
        this.l3 = navigateToMiniAppEntity;
        this.l1 = versionType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS71S0500000_11(IAppInfo iAppInfo, IAppInfo iAppInfo2, MiniAppAppRouterServiceImpl miniAppAppRouterServiceImpl, NavigateToMiniAppEntity navigateToMiniAppEntity, SchemaInfo.VersionType versionType, ExtendOperateListener<com.bytedance.minigame.merge.appbase.approute.contextservice.entity.NavigateToMiniAppError> extendOperateListener) {
        super(2);
        this.$t = extendOperateListener;
        this.l0 = iAppInfo;
        this.l4 = iAppInfo2;
        this.l2 = miniAppAppRouterServiceImpl;
        this.l3 = navigateToMiniAppEntity;
        this.l1 = versionType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS71S0500000_11(SchemaInfo schemaInfo, MiniAppMetaRequester miniAppMetaRequester, Ref.LongRef longRef, Ref.LongRef longRef2, LiveMetaParams liveMetaParams, int i) {
        super(2);
        this.$t = i;
        this.l1 = schemaInfo;
        this.l4 = miniAppMetaRequester;
        this.l2 = longRef;
        this.l3 = longRef2;
        this.l0 = liveMetaParams;
    }
}
