package kotlin.jvm.internal;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.ItemCoverState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.MsgSelectBoxState;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.subscription.SubscriptionMessageManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes23.dex */
public class ALambdaS13S0010000_2 extends Lambda implements Function1 {
    public final int $t;
    public boolean z0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S0010000_2(boolean z, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS13S0010000_2 aLambdaS13S0010000_2, Object obj) {
        if (!aLambdaS13S0010000_2.z0) {
            ToastUtil.centerToast(R.string.__res_0x7f118e09);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS13S0010000_2 aLambdaS13S0010000_2, Object obj) {
        MsgSelectBoxState setState = (MsgSelectBoxState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(aLambdaS13S0010000_2.z0, setState.topMargin, setState.show, setState.onSelected);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS13S0010000_2 aLambdaS13S0010000_2, Object obj) {
        MsgSelectBoxState setState = (MsgSelectBoxState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(aLambdaS13S0010000_2.z0, setState.topMargin, setState.show, setState.onSelected);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS13S0010000_2 aLambdaS13S0010000_2, Object obj) {
        ItemCoverState setState = (ItemCoverState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(aLambdaS13S0010000_2.z0, setState.backgroundResId, setState.onSelected);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS13S0010000_2 aLambdaS13S0010000_2, Object obj) {
        SubscriptionMessageManager subscriptionMessageManager = SubscriptionMessageManager.a;
        boolean z = aLambdaS13S0010000_2.z0;
        subscriptionMessageManager.getClass();
        SubscriptionMessageManager.LIZ("dialog_setting", z);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS13S0010000_2 aLambdaS13S0010000_2, Object obj) {
        Throwable th = (Throwable) obj;
        if (!aLambdaS13S0010000_2.z0) {
            ToastUtil.centerToast(R.string.__res_0x7f118e08);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notifyItemOperation -> ");
            sb.append(th.getMessage());
            ALogger.d("AdminRecordManager", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }
}
