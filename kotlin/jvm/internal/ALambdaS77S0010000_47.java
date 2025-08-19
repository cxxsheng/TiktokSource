package kotlin.jvm.internal;

import android.os.Looper;
import android.os.MessageQueue;
import com.bytedance.bdp.appbase.chain.Flow;
import com.tt.miniapp.view.webcore.WebViewWarmUpHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;

/* loaded from: classes43.dex */
public class ALambdaS77S0010000_47 extends Lambda implements Function2 {
    public final int $t;
    public boolean z0;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS77S0010000_47(boolean z, int i) {
        super(2);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS77S0010000_47 aLambdaS77S0010000_47, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        return WebViewWarmUpHelper.INSTANCE.warmupWebViewBrowserProcess(aLambdaS77S0010000_47.z0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS77S0010000_47 aLambdaS77S0010000_47, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (aLambdaS77S0010000_47.z0) {
            Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.tt.miniapp.view.webcore.WebViewWarmUpHelper$warmupWebViewBrowserProcess$1$1
                @Override // android.os.MessageQueue.IdleHandler
                public final boolean queueIdle() {
                    WebViewWarmUpHelper.INSTANCE.safeRun(AFLambdaS345S0000000_47.get$arr$(148));
                    return false;
                }
            });
        } else {
            WebViewWarmUpHelper.INSTANCE.safeRun(AFLambdaS345S0000000_47.get$arr$(149));
        }
        return Unit.INSTANCE;
    }
}
