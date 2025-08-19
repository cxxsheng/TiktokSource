package kotlin.jvm.internal;

import X.C1621630sBy;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes23.dex */
public class ALambdaS11S0000100_2 extends Lambda implements Function1 {
    public final int $t;
    public long j0;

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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S0000100_2(long j, int i) {
        super(1);
        this.$t = i;
        this.j0 = j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS11S0000100_2 aLambdaS11S0000100_2, Object obj) {
        ALogger.e("BroadcastCastManager", (Throwable) obj);
        if (aLambdaS11S0000100_2.j0 != 0) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11918a));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS11S0000100_2 aLambdaS11S0000100_2, Object obj) {
        boolean z;
        Room it = (Room) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getId() == aLambdaS11S0000100_2.j0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS11S0000100_2 aLambdaS11S0000100_2, Object obj) {
        boolean z;
        Room it = (Room) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getId() == aLambdaS11S0000100_2.j0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS11S0000100_2 aLambdaS11S0000100_2, Object obj) {
        boolean z;
        Room it = (Room) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getId() == aLambdaS11S0000100_2.j0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
