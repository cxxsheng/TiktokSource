package kotlin.jvm.internal;

import X.C503690JiO;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.recovermsgpage.ChatRecoverMsgActivity;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes5.dex */
public class ALambdaS95S0100100_12 extends Lambda implements Function2 {
    public final int $t;
    public long j1;
    public Object l0;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS95S0100100_12(ChatRecoverMsgActivity chatRecoverMsgActivity, long j, int i) {
        super(2);
        this.$t = i;
        this.l0 = chatRecoverMsgActivity;
        this.j1 = j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS95S0100100_12 aLambdaS95S0100100_12, Object obj, Object obj2) {
        List<C503690JiO> list = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(list, "list");
        ((ChatRecoverMsgActivity) aLambdaS95S0100100_12.l0).c4(aLambdaS95S0100100_12.j1, list, zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS95S0100100_12 aLambdaS95S0100100_12, Object obj, Object obj2) {
        List list = (List) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(list, "list");
        ((ChatRecoverMsgActivity) aLambdaS95S0100100_12.l0).f10554t = false;
        ChatRecoverMsgActivity.h4(iIntValue, 0, System.currentTimeMillis() - aLambdaS95S0100100_12.j1, "confirm_delete");
        ((ChatRecoverMsgActivity) aLambdaS95S0100100_12.l0).l4("doDelete", list);
        MutableLiveData<Boolean> mutableLiveDataY3 = ((ChatRecoverMsgActivity) aLambdaS95S0100100_12.l0).Y3();
        Boolean bool = Boolean.FALSE;
        mutableLiveDataY3.setValue(bool);
        ((ChatRecoverMsgActivity) aLambdaS95S0100100_12.l0).Z3().setValue(bool);
        ((ChatRecoverMsgActivity) aLambdaS95S0100100_12.l0).a4();
        DuxToast.showToast((ChatRecoverMsgActivity) aLambdaS95S0100100_12.l0, "已删除", R.drawable.__res_0x7f082b8e);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS95S0100100_12 aLambdaS95S0100100_12, Object obj, Object obj2) {
        List list = (List) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(list, "list");
        ((ChatRecoverMsgActivity) aLambdaS95S0100100_12.l0).f10554t = false;
        ChatRecoverMsgActivity.h4(iIntValue, 0, System.currentTimeMillis() - aLambdaS95S0100100_12.j1, "confirm_restore");
        ((ChatRecoverMsgActivity) aLambdaS95S0100100_12.l0).l4("doRecovery", list);
        MutableLiveData<Boolean> mutableLiveDataY3 = ((ChatRecoverMsgActivity) aLambdaS95S0100100_12.l0).Y3();
        Boolean bool = Boolean.FALSE;
        mutableLiveDataY3.setValue(bool);
        ((ChatRecoverMsgActivity) aLambdaS95S0100100_12.l0).Z3().setValue(bool);
        ((ChatRecoverMsgActivity) aLambdaS95S0100100_12.l0).a4();
        DuxToast.showToast((ChatRecoverMsgActivity) aLambdaS95S0100100_12.l0, "已恢复", R.drawable.__res_0x7f082b8e);
        return Unit.INSTANCE;
    }
}
