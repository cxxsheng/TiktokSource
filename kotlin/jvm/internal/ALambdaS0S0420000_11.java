package kotlin.jvm.internal;

import X.C482810Ipo;
import X.C486280IvP;
import X.C491450J8y;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.core.MiniGameStartUpManager;
import com.minigame.merge.miniapp.process.bdpipc.mini.MiniAppInnerIpcProviderImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.tt.SafeBundle;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.process.manager.base.LaunchActivityInfo;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.ProcessType;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public class ALambdaS0S0420000_11 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public boolean z4;
    public boolean z5;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0420000_11 aLambdaS0S0420000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        if (aLambdaS0S0420000_11.z4) {
            return MiniGameStartUpManager.INSTANCE.ipcLaunch((SchemaInfo) aLambdaS0S0420000_11.l3, (MiniAppLaunchConfig) aLambdaS0S0420000_11.l1, (LaunchInfo) aLambdaS0S0420000_11.l2, aLambdaS0S0420000_11.z5, (BdpAppStatusListener) aLambdaS0S0420000_11.l0);
        }
        return Chain.Companion.simple(Unit.INSTANCE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0420000_11 aLambdaS0S0420000_11, Object obj, Object obj2) throws Exception {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        if (aLambdaS0S0420000_11.z4) {
            if (((LaunchInfo) aLambdaS0S0420000_11.l2).getProcessType() == ProcessType.Host) {
                SafeBundle safeBundleBuildIPCBundle = ((MiniAppLaunchConfig) aLambdaS0S0420000_11.l1).buildIPCBundle();
                safeBundleBuildIPCBundle.LIZLLL(MiniGameStartUpManager.INSTANCE.getProcessExtra());
                new MiniAppInnerIpcProviderImpl().prepareLaunch((SchemaInfo) aLambdaS0S0420000_11.l3, safeBundleBuildIPCBundle);
                return Chain.Companion.simple(Unit.INSTANCE);
            }
            return MiniGameStartUpManager.INSTANCE.ipcLaunch((SchemaInfo) aLambdaS0S0420000_11.l3, (MiniAppLaunchConfig) aLambdaS0S0420000_11.l1, (LaunchInfo) aLambdaS0S0420000_11.l2, aLambdaS0S0420000_11.z5, (BdpAppStatusListener) aLambdaS0S0420000_11.l0);
        }
        return Chain.Companion.simple(Unit.INSTANCE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S0420000_11 aLambdaS0S0420000_11, Object obj, Object obj2) throws Exception {
        String routeId;
        String string;
        boolean z;
        String str;
        int i;
        Bundle extras;
        Bundle extras2;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#startActivity appId: ");
        sb.append(((SchemaInfo) aLambdaS0S0420000_11.l3).getAppId());
        sb.append(", routeId: ");
        BdpStartUpParam startUpParam = ((MiniAppLaunchConfig) aLambdaS0S0420000_11.l1).getStartUpParam();
        SchemaInfo.LaunchMode launchMode = null;
        if (startUpParam != null) {
            routeId = startUpParam.getRouteId();
        } else {
            routeId = null;
        }
        sb.append(routeId);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("MiniGameStartUpManager", objArr);
        Activity activityLIZIZ = C486280IvP.LIZIZ();
        BdpStartUpParam startUpParam2 = ((MiniAppLaunchConfig) aLambdaS0S0420000_11.l1).getStartUpParam();
        if (startUpParam2 != null && (extras2 = startUpParam2.getExtras()) != null) {
            string = extras2.getString("open_from_feed_direct_play");
        } else {
            string = null;
        }
        if (!((SchemaInfo) aLambdaS0S0420000_11.l3).getBooleanCustomField("pluginLoading") && TextUtils.isEmpty(string)) {
            z = false;
        } else {
            z = true;
        }
        Intent intent = new Intent();
        LaunchActivityInfo launchActivity = ((LaunchInfo) aLambdaS0S0420000_11.l2).getLaunchActivity();
        intent.setClass((Context) aLambdaS0S0420000_11.l0, launchActivity.activityClz);
        intent.putExtra("schema_entity", ((SchemaInfo) aLambdaS0S0420000_11.l3).toUri());
        SafeBundle safeBundleBuildIPCBundle = ((MiniAppLaunchConfig) aLambdaS0S0420000_11.l1).buildIPCBundle();
        Intrinsics.checkNotNullExpressionValue(safeBundleBuildIPCBundle, "launchConfig.buildIPCBundle()");
        safeBundleBuildIPCBundle.putBoolean("use_mix_unity_container", C482810Ipo.LIZLLL());
        safeBundleBuildIPCBundle.putBoolean("params_is_fold_devices", aLambdaS0S0420000_11.z5);
        intent.putExtra("mp_launch_extra", safeBundleBuildIPCBundle.getBundle());
        intent.addFlags(268435456);
        if (aLambdaS0S0420000_11.z4 && !launchActivity.isHostStack) {
            intent.addFlags(32768);
        }
        if (((LaunchInfo) aLambdaS0S0420000_11.l2).getProcessType() == ProcessType.Host) {
            intent.addFlags(131072);
        }
        BdpStartUpParam startUpParam3 = ((MiniAppLaunchConfig) aLambdaS0S0420000_11.l1).getStartUpParam();
        if (startUpParam3 != null && (extras = startUpParam3.getExtras()) != null && extras.getBoolean("launch_from_feed_direct_play")) {
            SchemaInfo bindSchema = ((LaunchInfo) aLambdaS0S0420000_11.l2).getBindSchema();
            if (bindSchema != null) {
                launchMode = bindSchema.getLaunchMode();
            }
            if (launchMode == SchemaInfo.LaunchMode.HOST_STACK) {
                intent.addFlags(603979776);
            }
        }
        BdpLogger.i("MiniGameStartUpManager", "startActivity context:", (Context) aLambdaS0S0420000_11.l0);
        if (z) {
            intent.addFlags(LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
        }
        Context context = (Context) aLambdaS0S0420000_11.l0;
        if (context != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("hostTopActivity is: ");
        sb2.append(activityLIZIZ);
        BdpLogger.i("Init_Animation", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("isHostStack:");
        sb3.append(launchActivity.isHostStack);
        sb3.append(", activityClz: ");
        sb3.append(launchActivity.activityClz);
        sb3.append(", noAnimation: ");
        sb3.append(z);
        BdpLogger.i("Init_Animation", StringBuilderCache.release(sb3));
        if (activityLIZIZ != null) {
            if (z) {
                C491450J8y.LIZ(activityLIZIZ);
            } else {
                if (SchemaInfo.Host.MICROAPP == ((SchemaInfo) aLambdaS0S0420000_11.l3).getHost()) {
                    str = "app";
                } else {
                    str = "game";
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("schemaEntity animation is: ");
                sb4.append(((SchemaInfo) aLambdaS0S0420000_11.l3).getAnimation());
                BdpLogger.i("Init_Animation", StringBuilderCache.release(sb4));
                BdpGameHostBaseUIService bdpGameHostBaseUIService = (BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class);
                String animation = ((SchemaInfo) aLambdaS0S0420000_11.l3).getAnimation();
                if (animation != null && Intrinsics.areEqual(animation, SchemaInfo.Animation.LEVEL.getValue())) {
                    i = R.anim.minigame_microapp_i_slide_in_right;
                } else {
                    i = R.anim.mgl_i_slide_in_top;
                }
                bdpGameHostBaseUIService.overridePendingTransition(activityLIZIZ, i, R.anim.mgl_i_slide_none, 1, str);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0420000_11(boolean z, SchemaInfo schemaInfo, MiniAppLaunchConfig miniAppLaunchConfig, LaunchInfo launchInfo, boolean z2, BdpAppStatusListener bdpAppStatusListener, int i) {
        super(2);
        this.$t = i;
        this.z4 = z;
        this.l3 = schemaInfo;
        this.l1 = miniAppLaunchConfig;
        this.l2 = launchInfo;
        this.z5 = z2;
        this.l0 = bdpAppStatusListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0420000_11(boolean z, LaunchInfo launchInfo, MiniAppLaunchConfig miniAppLaunchConfig, SchemaInfo schemaInfo, boolean z2, BdpAppStatusListener bdpAppStatusListener, int i) {
        super(2);
        this.$t = i;
        this.z4 = z;
        this.l2 = launchInfo;
        this.l1 = miniAppLaunchConfig;
        this.l3 = schemaInfo;
        this.z5 = z2;
        this.l0 = bdpAppStatusListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0420000_11(SchemaInfo schemaInfo, MiniAppLaunchConfig miniAppLaunchConfig, LaunchInfo launchInfo, Context context, boolean z, boolean z2, int i) {
        super(2);
        this.$t = i;
        this.l3 = schemaInfo;
        this.l1 = miniAppLaunchConfig;
        this.l2 = launchInfo;
        this.l0 = context;
        this.z5 = z;
        this.z4 = z2;
    }
}
