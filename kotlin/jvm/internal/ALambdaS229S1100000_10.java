package kotlin.jvm.internal;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.backuppage.BackupPageActivity;
import com.tt.miniapp.livecast.core.LiveCastForegroundServiceHelper;
import com.tt.miniapp.livecast.core.serivce.HostLiveCastForegroundService;
import com.tt.miniapp.livecast.core.serivce.MiniAppLiveCastForegroundService;
import com.tt.miniapp.util.ProcessUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public class ALambdaS229S1100000_10 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public String s0;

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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS229S1100000_10(String str, BackupPageActivity backupPageActivity, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l1 = backupPageActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS229S1100000_10(Context context, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS229S1100000_10(String str, String str2, PuppetValue<Boolean> puppetValue) {
        super(2);
        this.$t = puppetValue;
        this.s0 = str;
        this.l1 = str2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS229S1100000_10 aLambdaS229S1100000_10, Object obj, Object obj2) {
        boolean z;
        String str = (String) obj2;
        if (Intrinsics.areEqual((String) obj, aLambdaS229S1100000_10.s0)) {
            PuppetValue puppetValue = (PuppetValue) aLambdaS229S1100000_10.l1;
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            puppetValue.resume(Boolean.valueOf(z));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS229S1100000_10 aLambdaS229S1100000_10, Object obj, Object obj2) {
        Class cls;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        boolean zIsMainProcess = ProcessUtils.isMainProcess((Context) aLambdaS229S1100000_10.l1);
        Context context = (Context) aLambdaS229S1100000_10.l1;
        if (zIsMainProcess) {
            cls = HostLiveCastForegroundService.class;
        } else {
            cls = MiniAppLiveCastForegroundService.class;
        }
        Intent intent = new Intent(context, (Class<?>) cls);
        intent.setAction("action_start_foreground");
        LiveCastForegroundServiceHelper liveCastForegroundServiceHelper = LiveCastForegroundServiceHelper.INSTANCE;
        int iNextInvokeId = liveCastForegroundServiceHelper.nextInvokeId();
        intent.putExtra("KEY_INVOKE_ID", iNextInvokeId);
        intent.putExtra("KEY_APP_ID", aLambdaS229S1100000_10.s0);
        PuppetValue<Throwable> puppetValueSuspendChain = map.suspendChain();
        liveCastForegroundServiceHelper.getSCallbackHolder().put(Integer.valueOf(iNextInvokeId), puppetValueSuspendChain);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService((Context) aLambdaS229S1100000_10.l1, intent);
        return puppetValueSuspendChain.suspend();
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS229S1100000_10 aLambdaS229S1100000_10, Object obj, Object obj2) {
        Class cls;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        boolean zIsMainProcess = ProcessUtils.isMainProcess((Context) aLambdaS229S1100000_10.l1);
        Context context = (Context) aLambdaS229S1100000_10.l1;
        if (zIsMainProcess) {
            cls = HostLiveCastForegroundService.class;
        } else {
            cls = MiniAppLiveCastForegroundService.class;
        }
        Intent intent = new Intent(context, (Class<?>) cls);
        String str = aLambdaS229S1100000_10.s0;
        intent.setAction("action_stop_foreground");
        intent.putExtra("KEY_INVOKE_ID", LiveCastForegroundServiceHelper.INSTANCE.nextInvokeId());
        intent.putExtra("KEY_APP_ID", str);
        Context applicationContext = ((Context) aLambdaS229S1100000_10.l1).getApplicationContext();
        if (applicationContext != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(applicationContext, intent);
            return null;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS229S1100000_10 aLambdaS229S1100000_10, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<anonymous parameter 0>");
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(aLambdaS229S1100000_10.s0));
        if (intent.resolveActivity(((BackupPageActivity) aLambdaS229S1100000_10.l1).getPackageManager()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("openMarket: ");
            sb.append(aLambdaS229S1100000_10.s0);
            BdpLogger.i("BackupPageActivity", StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf((BackupPageActivity) aLambdaS229S1100000_10.l1, intent);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("openMarket: ");
            sb2.append(aLambdaS229S1100000_10.s0);
            sb2.append(" not found");
            BdpLogger.w("BackupPageActivity", StringBuilderCache.release(sb2));
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, (BackupPageActivity) aLambdaS229S1100000_10.l1, "未找到应用商店", null, null, 0, false, null, false, 252, null);
        }
        return Unit.INSTANCE;
    }
}
