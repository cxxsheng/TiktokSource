package kotlin.jvm.internal;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Process;
import com.bytedance.bdp.app.miniapp.core.MiniAppStartUpManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.core.MiniGameStartUpManager;
import com.minigame.merge.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.tt.SafeBundle;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.manager.HostActivityManager;
import com.tt.miniapp.process.manager.base.LaunchActivityInfo;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.ProcessType;
import com.tt.miniapp.process.manager.base.StartProcessKey;
import com.tt.miniapp.util.ActivityUtil;
import com.tt.miniapphost.util.AppbrandUtil;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public class ALambdaS30S0410000_11 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public boolean z4;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS30S0410000_11 aLambdaS30S0410000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        Lazy lazy = MiniAppStartUpManager.LIZIZ;
        Context context = (Context) aLambdaS30S0410000_11.l0;
        SchemaInfo schemaInfo = (SchemaInfo) aLambdaS30S0410000_11.l3;
        MiniAppLaunchConfig miniAppLaunchConfig = (MiniAppLaunchConfig) aLambdaS30S0410000_11.l1;
        LaunchInfo launchInfo = (LaunchInfo) aLambdaS30S0410000_11.l2;
        boolean z = aLambdaS30S0410000_11.z4;
        Chain<Object> chainCreate = Chain.Companion.create();
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.head();
        builder.priority(BdpTask.Priority.V_HIGH);
        builder.onMain();
        chainCreate.runOnTask(builder);
        return chainCreate.map(new ALambdaS30S0410000_11(context, schemaInfo, launchInfo, miniAppLaunchConfig, z, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS30S0410000_11 aLambdaS30S0410000_11, Object obj, Object obj2) throws Exception {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((LaunchInfo) aLambdaS30S0410000_11.l2).getProcessMonitor().startMonitor(AFLambdaS364S0000000_11.get$arr$(28));
        SafeBundle safeBundleBuildIPCBundle = ((MiniAppLaunchConfig) aLambdaS30S0410000_11.l1).buildIPCBundle();
        Intrinsics.checkNotNullExpressionValue(safeBundleBuildIPCBundle, "launchConfig.buildIPCBundle()");
        safeBundleBuildIPCBundle.putBoolean("params_is_fold_devices", aLambdaS30S0410000_11.z4);
        safeBundleBuildIPCBundle.LIZLLL(MiniGameStartUpManager.INSTANCE.getProcessExtra());
        String strPrepareLaunch = ((MiniAppInnerIpcProvider) ((LaunchInfo) aLambdaS30S0410000_11.l2).getProcessMonitor().getBdpIpc().create(MiniAppInnerIpcProvider.class)).prepareLaunch((SchemaInfo) aLambdaS30S0410000_11.l3, safeBundleBuildIPCBundle);
        if (!Intrinsics.areEqual(strPrepareLaunch, "suc")) {
            BdpAppStatusListener bdpAppStatusListener = (BdpAppStatusListener) aLambdaS30S0410000_11.l0;
            if (bdpAppStatusListener != null) {
                String code = ErrorCode.MAIN.START_MINI_APP_ERROR.getCode();
                Intrinsics.checkNotNullExpressionValue(code, "START_MINI_APP_ERROR.code");
                int i = Integer.parseInt(code);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("prepareLaunch ipc failed:");
                sb.append(strPrepareLaunch);
                bdpAppStatusListener.onLaunchFinish(i, StringBuilderCache.release(sb), null);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("prepareLaunch ipc failed:");
            sb2.append(strPrepareLaunch);
            throw new Event(StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS30S0410000_11 aLambdaS30S0410000_11, Object obj, Object obj2) throws Exception {
        String str;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        BdpLogger.i("MiniAppStartUpManager", "startActivity context:", (Context) aLambdaS30S0410000_11.l0);
        Activity hostTopActivity = HostActivityManager.getHostTopActivity();
        boolean booleanCustomField = ((SchemaInfo) aLambdaS30S0410000_11.l3).getBooleanCustomField("pluginLoading");
        Intent intent = new Intent();
        LaunchActivityInfo launchActivity = ((LaunchInfo) aLambdaS30S0410000_11.l2).getLaunchActivity();
        SafeBundle safeBundleBuildIPCBundle = ((MiniAppLaunchConfig) aLambdaS30S0410000_11.l1).buildIPCBundle();
        Intrinsics.checkNotNullExpressionValue(safeBundleBuildIPCBundle, "launchConfig.buildIPCBundle()");
        intent.setClass((Context) aLambdaS30S0410000_11.l0, launchActivity.activityClz);
        intent.putExtra("schema_entity", ((SchemaInfo) aLambdaS30S0410000_11.l3).toUri());
        intent.putExtra("mp_launch_extra", safeBundleBuildIPCBundle.getBundle());
        intent.putExtra(StartProcessKey.TriggerProcessId.key, Process.myPid());
        intent.putExtra(StartProcessKey.StartTime.key, System.currentTimeMillis());
        intent.addFlags(268435456);
        if (aLambdaS30S0410000_11.z4 && !launchActivity.isHostStack) {
            intent.addFlags(32768);
        }
        if (((LaunchInfo) aLambdaS30S0410000_11.l2).getProcessType() == ProcessType.Host) {
            intent.addFlags(131072);
        }
        if (booleanCustomField) {
            intent.addFlags(LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
        }
        BdpLogger.i("MiniAppStartUpManager", "startActivity intent:", intent.toURI());
        AppbrandUtil.startMiniAppActivity((Context) aLambdaS30S0410000_11.l0, intent);
        if (hostTopActivity != null) {
            if (booleanCustomField) {
                ActivityUtil.changeToSilentHideActivityAnimation(hostTopActivity);
            } else {
                if (SchemaInfo.Host.MICROAPP == ((SchemaInfo) aLambdaS30S0410000_11.l3).getHost()) {
                    str = "app";
                } else {
                    str = "game";
                }
                if (safeBundleBuildIPCBundle.getBundle().getInt("start_up_animation_config", -1) == 1) {
                    ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).overridePendingTransition(hostTopActivity, R.anim.microapp_i_slide_in_right, R.anim.microapp_i_slide_in_no, 1, str);
                } else {
                    ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).overridePendingTransition(hostTopActivity, R.anim.microapp_i_slide_in_top, R.anim.microapp_i_slide_in_no, 1, str);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S0410000_11(Context context, SchemaInfo schemaInfo, LaunchInfo launchInfo, MiniAppLaunchConfig miniAppLaunchConfig, boolean z, int i) {
        super(2);
        this.$t = i;
        this.l0 = context;
        this.l3 = schemaInfo;
        this.l2 = launchInfo;
        this.l1 = miniAppLaunchConfig;
        this.z4 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S0410000_11(Context context, SchemaInfo schemaInfo, MiniAppLaunchConfig miniAppLaunchConfig, LaunchInfo launchInfo, boolean z, int i) {
        super(2);
        this.$t = i;
        this.l0 = context;
        this.l3 = schemaInfo;
        this.l1 = miniAppLaunchConfig;
        this.l2 = launchInfo;
        this.z4 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S0410000_11(LaunchInfo launchInfo, MiniAppLaunchConfig miniAppLaunchConfig, boolean z, SchemaInfo schemaInfo, BdpAppStatusListener bdpAppStatusListener, int i) {
        super(2);
        this.$t = i;
        this.l2 = launchInfo;
        this.l1 = miniAppLaunchConfig;
        this.z4 = z;
        this.l3 = schemaInfo;
        this.l0 = bdpAppStatusListener;
    }
}
