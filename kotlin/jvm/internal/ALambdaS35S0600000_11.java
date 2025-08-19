package kotlin.jvm.internal;

import X.C474650Ice;
import X.C474660Icf;
import X.C482870Ipu;
import android.graphics.Bitmap;
import android.util.Log;
import com.bytedance.bdp.app.miniapp.business.security.SecurityPornCheck;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppPkgInfo;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgReader;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgSourceType;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.event.BdpPageTimelineService;
import com.bytedance.bdp.serviceapi.defaults.event.BdpRouteType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.core.appinst.MiniAppStatusListenerManager;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool;
import com.minigame.merge.miniapp.process.manager.MiniGameViewAppXLaunchInfo;
import com.minigame.merge.miniapp.process.manager.MiniGameViewLaunchInfo;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.game.IBdpAppXMiniGameViewService;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.LaunchStatus;
import com.tt.miniapp.process.manager.base.ProcessType;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS35S0600000_11 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS35S0600000_11 aLambdaS35S0600000_11, Object obj, Object obj2) {
        T t2;
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        C474660Icf c474660Icf = (C474660Icf) ((ConcurrentHashMap) aLambdaS35S0600000_11.l3).get("qrcode");
        if (((Boolean) ((SecurityPornCheck) aLambdaS35S0600000_11.l5).LJ.getValue()).booleanValue() && c474660Icf != null && (t2 = ((Ref.ObjectRef) aLambdaS35S0600000_11.l4).element) != 0) {
            SecurityPornCheck securityPornCheck = (SecurityPornCheck) aLambdaS35S0600000_11.l5;
            MiniAppContext miniAppContext = (MiniAppContext) aLambdaS35S0600000_11.l0;
            JSONObject jSONObject = (JSONObject) ((Ref.ObjectRef) aLambdaS35S0600000_11.l1).element;
            Intrinsics.checkNotNull(t2);
            Map map = (Map) aLambdaS35S0600000_11.l2;
            securityPornCheck.getClass();
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.runOnIO();
            return chainCreate.map(new ALambdaS71S0500000_11(c474660Icf, (C474660Icf) t2, (Bitmap) map, (Map<String, ? extends Object>) jSONObject, (JSONObject) miniAppContext, (MiniAppContext) 5));
        }
        return Chain.Companion.simple(new C474650Ice(true, null, null, 2046));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS35S0600000_11 aLambdaS35S0600000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        Flow map = (Flow) obj;
        Exception exc = (Exception) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (Intrinsics.areEqual(((PkgReader) aLambdaS35S0600000_11.l5).getSourceType(), PkgSourceType.Local.INSTANCE)) {
            ((AtomicInteger) aLambdaS35S0600000_11.l2).incrementAndGet();
        } else {
            if (((MiniAppPkgInfo) aLambdaS35S0600000_11.l4).isMain) {
                ((AtomicBoolean) aLambdaS35S0600000_11.l1).set(true);
            }
            ((AtomicInteger) aLambdaS35S0600000_11.l3).incrementAndGet();
        }
        if (exc == null) {
            return exc;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#refreshPkg (error) appId=");
        sb.append(((MiniAppFileDao) aLambdaS35S0600000_11.l0).metaInfo.appId);
        BdpLogger.e("MiniAppSources", StringBuilderCache.release(sb), exc);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("refreshPkg appId:");
        sb2.append(((MiniAppFileDao) aLambdaS35S0600000_11.l0).metaInfo.appId);
        sb2.append(" error:");
        sb2.append(Log.getStackTraceString(exc));
        throw new ErrorCodeEvent(ErrorCode.DOWNLOAD.UNKNOWN, StringBuilderCache.release(sb2), exc, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS35S0600000_11 aLambdaS35S0600000_11, Object obj, Object obj2) {
        LaunchInfo[] launchInfoArr;
        LaunchInfo launchInfoLJIILIIL;
        BdpRouteType bdpRouteType;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Object obj3 = MiniGameLaunchInfoPool.LIZ;
        ProcessType processType = (ProcessType) ((Ref.ObjectRef) aLambdaS35S0600000_11.l3).element;
        MiniAppLaunchConfig launchConfig = (MiniAppLaunchConfig) aLambdaS35S0600000_11.l2;
        String strOptString = ((JSONObject) aLambdaS35S0600000_11.l1).optString("from_appId");
        Intrinsics.checkNotNullExpressionValue(strOptString, "configJson.optString(\"from_appId\")");
        SchemaInfo schema = (SchemaInfo) aLambdaS35S0600000_11.l4;
        Intrinsics.checkNotNullParameter(processType, "processType");
        Intrinsics.checkNotNullParameter(launchConfig, "launchConfig");
        Intrinsics.checkNotNullParameter(schema, "schema");
        synchronized (MiniGameLaunchInfoPool.LIZ) {
            int i = C482870Ipu.LIZ[processType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        if (((IBdpAppXMiniGameViewService) BdpManager.getInst().getService(IBdpAppXMiniGameViewService.class)).getMiniAppBindLaunchInfo(strOptString) != null) {
                            launchInfoArr = (MiniGameViewAppXLaunchInfo[]) MiniGameLaunchInfoPool.LJIIL.getValue();
                        } else {
                            throw new ErrorCodeEvent(ErrorCode.MAIN.LAUNCH_INFO_ERROR, "call from miniappX process, but can not get running miniapp launchInfo", null, null);
                        }
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("minigame view mode can not support processType:");
                        sb.append(processType);
                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                    }
                } else {
                    LaunchInfo launchInfoLJIIIIZZ = MiniGameLaunchInfoPool.LJIIIIZZ(strOptString);
                    if (launchInfoLJIIIIZZ != null) {
                        launchInfoArr = new MiniGameViewLaunchInfo[]{MiniGameLaunchInfoPool.LJIIJ[launchInfoLJIIIIZZ.getIndex()]};
                    } else {
                        throw new ErrorCodeEvent(ErrorCode.MAIN.LAUNCH_INFO_ERROR, "call from minigame process, but can not get running minigame launchInfo", null, null);
                    }
                }
            } else {
                launchInfoArr = MiniGameLaunchInfoPool.LJIIIIZZ;
            }
            int length = launchInfoArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                launchInfoLJIILIIL = launchInfoArr[i2];
                if (Intrinsics.areEqual(launchInfoLJIILIIL.getBindAppId(), schema.getAppId())) {
                    if (MiniGameLaunchInfoPool.LJIIZILJ(processType, schema, launchInfoLJIILIIL)) {
                        launchInfoLJIILIIL.bindSchema(launchConfig, schema);
                    } else {
                        launchInfoLJIILIIL.forceRelease();
                    }
                } else {
                    i2++;
                }
            }
            launchInfoLJIILIIL = MiniGameLaunchInfoPool.LJIILIIL(launchInfoArr);
            launchInfoLJIILIIL.bindSchema(launchConfig, schema);
        }
        MiniAppStatusListenerManager.INSTANCE.monitorAppStatusListener(((SchemaInfo) aLambdaS35S0600000_11.l4).getAppId(), (BdpAppStatusListener) aLambdaS35S0600000_11.l0);
        LaunchStatus launchStatusCurStatus = launchInfoLJIILIIL.curStatus();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#launchWithViewMode routeId=");
        sb2.append(((BdpStartUpParam) aLambdaS35S0600000_11.l5).getRouteId());
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(" startMode=");
        sb3.append(launchInfoLJIILIIL.getProcessType());
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("launchId=");
        sb4.append(((SchemaInfo) aLambdaS35S0600000_11.l4).getAppId());
        sb4.append(" launchInfo=[index=");
        sb4.append(launchInfoLJIILIIL.getIndex());
        sb4.append(",status=");
        sb4.append(launchStatusCurStatus.name);
        sb4.append(']');
        BdpLogger.i("MiniGameStartUpManager", StringBuilderCache.release(sb2), StringBuilderCache.release(sb3), StringBuilderCache.release(sb4));
        if (launchStatusCurStatus.compareTo(LaunchStatus.Env.INSTANCE) < 0) {
            bdpRouteType = BdpRouteType.ColdBoot.INSTANCE;
        } else {
            bdpRouteType = BdpRouteType.WarmBoot.INSTANCE;
        }
        ((BdpStartUpParam) aLambdaS35S0600000_11.l5).resetStartActivityTime();
        BdpPageTimelineService bdpPageTimelineService = (BdpPageTimelineService) BdpManager.getInst().getService(BdpPageTimelineService.class);
        String routeId = ((BdpStartUpParam) aLambdaS35S0600000_11.l5).getRouteId();
        Intrinsics.checkNotNullExpressionValue(routeId, "startUpParam.routeId");
        String startMode = ((BdpStartUpParam) aLambdaS35S0600000_11.l5).getStartMode();
        Intrinsics.checkNotNullExpressionValue(startMode, "startUpParam.startMode");
        bdpPageTimelineService.openActivity(routeId, startMode, bdpRouteType, -1L, null);
        return launchInfoLJIILIIL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS35S0600000_11(Ref.ObjectRef objectRef, Ref.ObjectRef<ProcessType> objectRef2, MiniAppLaunchConfig miniAppLaunchConfig, JSONObject jSONObject, SchemaInfo schemaInfo, BdpAppStatusListener bdpAppStatusListener, BdpStartUpParam bdpStartUpParam) {
        super(2);
        this.$t = bdpStartUpParam;
        this.l3 = objectRef;
        this.l2 = objectRef2;
        this.l1 = miniAppLaunchConfig;
        this.l4 = jSONObject;
        this.l0 = schemaInfo;
        this.l5 = bdpAppStatusListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0600000_11(PkgReader pkgReader, AtomicInteger atomicInteger, MiniAppPkgInfo miniAppPkgInfo, AtomicBoolean atomicBoolean, AtomicInteger atomicInteger2, MiniAppFileDao miniAppFileDao, int i) {
        super(2);
        this.$t = i;
        this.l5 = pkgReader;
        this.l2 = atomicInteger;
        this.l4 = miniAppPkgInfo;
        this.l1 = atomicBoolean;
        this.l3 = atomicInteger2;
        this.l0 = miniAppFileDao;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS35S0600000_11(ConcurrentHashMap concurrentHashMap, ConcurrentHashMap<String, C474660Icf> concurrentHashMap2, SecurityPornCheck securityPornCheck, Ref.ObjectRef<Bitmap> objectRef, MiniAppContext miniAppContext, Ref.ObjectRef<JSONObject> objectRef2, Map<String, ? extends Object> map) {
        super(2);
        this.$t = map;
        this.l3 = concurrentHashMap;
        this.l5 = concurrentHashMap2;
        this.l4 = securityPornCheck;
        this.l0 = objectRef;
        this.l1 = miniAppContext;
        this.l2 = objectRef2;
    }
}
