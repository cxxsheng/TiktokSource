package kotlin.jvm.internal;

import X.C2268221DjV;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes2.dex */
public class ALambdaS57S0010000_9 extends Lambda implements Function0 {
    public final int $t;
    public boolean z0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS57S0010000_9 aLambdaS57S0010000_9) {
        String str;
        if (aLambdaS57S0010000_9.z0) {
            str = "清理草稿成功";
        } else {
            str = "出现异常，请重试";
        }
        CreativeStyleToastFactory.LIZJ(C2268221DjV.LIZIZ(), str);
        ThreadUtils.LIZJ(500L, new Runnable() { // from class: X.0W7t
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Intent intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(ActivityStack.getTopActivity().getPackageManager(), C2268221DjV.LIZIZ().getPackageName());
                if (intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(ActivityStack.getTopActivity(), Intent.makeRestartActivityTask(intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.getComponent()).putExtra("start_from_clean_draft", true));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_runtimeExit(Runtime.getRuntime(), 0);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS57S0010000_9 aLambdaS57S0010000_9) {
        if (aLambdaS57S0010000_9.z0) {
            CreativeStyleToastFactory.LIZJ(C2268221DjV.LIZIZ().getApplicationContext(), C2268221DjV.LIZIZ().getApplicationContext().getString(R.string.__res_0x7f116836));
        } else {
            CreativeStyleToastFactory.LIZJ(C2268221DjV.LIZIZ().getApplicationContext(), C2268221DjV.LIZIZ().getApplicationContext().getString(R.string.__res_0x7f116835));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS57S0010000_9(boolean z, int i) {
        super(0);
        this.$t = i;
        this.z0 = z;
    }
}
