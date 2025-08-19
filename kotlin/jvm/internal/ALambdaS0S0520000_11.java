package kotlin.jvm.internal;

import X.C472780IZd;
import android.content.Context;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.core.MiniGameStartUpManager;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.ProcessType;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS0S0520000_11 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public boolean z5;
    public boolean z6;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0520000_11 aLambdaS0S0520000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        MiniGameStartUpManager miniGameStartUpManager = MiniGameStartUpManager.INSTANCE;
        if (miniGameStartUpManager.onlyIpcLaunch((MiniAppLaunchConfig) aLambdaS0S0520000_11.l1)) {
            return Chain.Companion.simple(Unit.INSTANCE);
        }
        return miniGameStartUpManager.startActivity((Context) aLambdaS0S0520000_11.l0, (SchemaInfo) aLambdaS0S0520000_11.l3, (MiniAppLaunchConfig) aLambdaS0S0520000_11.l1, (LaunchInfo) aLambdaS0S0520000_11.l2, (BdpStartUpParam) aLambdaS0S0520000_11.l4, aLambdaS0S0520000_11.z5, aLambdaS0S0520000_11.z6, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0520000_11 aLambdaS0S0520000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        MiniGameStartUpManager miniGameStartUpManager = MiniGameStartUpManager.INSTANCE;
        if (miniGameStartUpManager.onlyIpcLaunch((MiniAppLaunchConfig) aLambdaS0S0520000_11.l1)) {
            BdpLogger.i("MiniGameStartUpManager", "startActivity break in direct play");
            return Chain.Companion.simple(Unit.INSTANCE);
        }
        JSONObject jSONObjectLIZ = C472780IZd.LIZ("mgl_new_launch_experiment");
        if (jSONObjectLIZ != null && jSONObjectLIZ.optBoolean("start_activity_after_ipc", false)) {
            if (((LaunchInfo) aLambdaS0S0520000_11.l2).getProcessType() == ProcessType.Host) {
                BdpLogger.i("MiniGameStartUpManager", "startActivity in host");
                return miniGameStartUpManager.startActivity((Context) aLambdaS0S0520000_11.l0, (SchemaInfo) aLambdaS0S0520000_11.l3, (MiniAppLaunchConfig) aLambdaS0S0520000_11.l1, (LaunchInfo) aLambdaS0S0520000_11.l2, (BdpStartUpParam) aLambdaS0S0520000_11.l4, aLambdaS0S0520000_11.z5, aLambdaS0S0520000_11.z6, true);
            }
            BdpLogger.i("MiniGameStartUpManager", "startActivity in child");
            Chain<Unit> chainIpcLaunchPlugin = miniGameStartUpManager.ipcLaunchPlugin((SchemaInfo) aLambdaS0S0520000_11.l3, (MiniAppLaunchConfig) aLambdaS0S0520000_11.l1, (LaunchInfo) aLambdaS0S0520000_11.l2, aLambdaS0S0520000_11.z6);
            final Context context = (Context) aLambdaS0S0520000_11.l0;
            final SchemaInfo schemaInfo = (SchemaInfo) aLambdaS0S0520000_11.l3;
            final MiniAppLaunchConfig miniAppLaunchConfig = (MiniAppLaunchConfig) aLambdaS0S0520000_11.l1;
            final LaunchInfo launchInfo = (LaunchInfo) aLambdaS0S0520000_11.l2;
            final BdpStartUpParam bdpStartUpParam = (BdpStartUpParam) aLambdaS0S0520000_11.l4;
            final boolean z = aLambdaS0S0520000_11.z5;
            final boolean z2 = aLambdaS0S0520000_11.z6;
            return chainIpcLaunchPlugin.certain(new Function3<Flow, Unit, Throwable, Unit>() { // from class: com.bytedance.minigame.merge.app.miniapp.core.MiniGameStartUpManager$checkLaunchInfoStatusAndStartNew$5$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Unit unit, Throwable th) {
                    Flow certain = flow;
                    Unit message = unit;
                    Throwable th2 = th;
                    Intrinsics.checkNotNullParameter(certain, "$this$certain");
                    if (message == null) {
                        if (th2 != null) {
                            message = th2.getMessage();
                        } else {
                            message = null;
                        }
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("startActivity after ipcPlugin result: ");
                    sb.append(message);
                    BdpLogger.i("MiniGameStartUpManager", StringBuilderCache.release(sb));
                    MiniGameStartUpManager.INSTANCE.startActivity(context, schemaInfo, miniAppLaunchConfig, launchInfo, bdpStartUpParam, z, z2, true).start();
                    return Unit.INSTANCE;
                }
            });
        }
        return miniGameStartUpManager.startActivity((Context) aLambdaS0S0520000_11.l0, (SchemaInfo) aLambdaS0S0520000_11.l3, (MiniAppLaunchConfig) aLambdaS0S0520000_11.l1, (LaunchInfo) aLambdaS0S0520000_11.l2, (BdpStartUpParam) aLambdaS0S0520000_11.l4, aLambdaS0S0520000_11.z5, aLambdaS0S0520000_11.z6, true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0520000_11(MiniAppLaunchConfig miniAppLaunchConfig, LaunchInfo launchInfo, Context context, SchemaInfo schemaInfo, BdpStartUpParam bdpStartUpParam, boolean z, boolean z2, int i) {
        super(2);
        this.$t = i;
        this.l1 = miniAppLaunchConfig;
        this.l2 = launchInfo;
        this.l0 = context;
        this.l3 = schemaInfo;
        this.l4 = bdpStartUpParam;
        this.z5 = z;
        this.z6 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0520000_11(MiniAppLaunchConfig miniAppLaunchConfig, Context context, SchemaInfo schemaInfo, LaunchInfo launchInfo, BdpStartUpParam bdpStartUpParam, boolean z, boolean z2, int i) {
        super(2);
        this.$t = i;
        this.l1 = miniAppLaunchConfig;
        this.l0 = context;
        this.l3 = schemaInfo;
        this.l2 = launchInfo;
        this.l4 = bdpStartUpParam;
        this.z5 = z;
        this.z6 = z2;
    }
}
