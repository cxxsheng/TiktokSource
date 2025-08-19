package kotlin.jvm.internal;

import X.C0BG4;
import X.C1430760nE7;
import X.C1484700od7;
import X.C1838850xqK;
import X.C21113617d5;
import X.C21113817d7;
import X.C289320BFn;
import X.C289810BHk;
import X.InterfaceC289520BGh;
import com.bytedance.android.anya.BaseMVIViewModel;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.broadcast.utils.ShareUtil;
import com.bytedance.android.live.broadcast.viewmodel.AnnounceChooseViewModel;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes39.dex */
public class ALambdaS161S0400000_43 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS161S0400000_43 aLambdaS161S0400000_43) {
        C1430760nE7 c1430760nE7 = (C1430760nE7) aLambdaS161S0400000_43.l1;
        C289810BHk c289810BHk = ((C0BG4) ((C289320BFn) aLambdaS161S0400000_43.l0)).LIZ;
        ArrayList arrayList = (ArrayList) aLambdaS161S0400000_43.l2;
        AnnounceChooseViewModel announceChooseViewModel = (AnnounceChooseViewModel) aLambdaS161S0400000_43.l3;
        ShareUtil.LIZJ(c1430760nE7, c289810BHk, arrayList, announceChooseViewModel.b, announceChooseViewModel.i);
        ToastUtil.centerToast("分享成功");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS161S0400000_43 aLambdaS161S0400000_43) {
        try {
            BaseMVIViewModel baseMVIViewModel = (BaseMVIViewModel) aLambdaS161S0400000_43.l3;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleAction reduce ");
            sb.append((InterfaceC289520BGh) aLambdaS161S0400000_43.l0);
            baseMVIViewModel.LJIL(StringBuilderCache.release(sb));
            ((C21113817d7) aLambdaS161S0400000_43.l2).LJFF((BaseMVIViewModel) aLambdaS161S0400000_43.l3);
            ((BaseMVIViewModel) aLambdaS161S0400000_43.l3).LJIJ((C21113617d5) aLambdaS161S0400000_43.l1, (InterfaceC289520BGh) aLambdaS161S0400000_43.l0);
            ((C21113617d5) aLambdaS161S0400000_43.l1).LIZIZ.invoke();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            ((C21113617d5) aLambdaS161S0400000_43.l1).LIZIZ.invoke();
            throw th;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS161S0400000_43(BaseMVIViewModel baseMVIViewModel, InterfaceC289520BGh interfaceC289520BGh, C21113817d7 c21113817d7, C21113617d5 c21113617d5, int i) {
        super(0);
        this.$t = i;
        this.l3 = baseMVIViewModel;
        this.l0 = interfaceC289520BGh;
        this.l2 = c21113817d7;
        this.l1 = c21113617d5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS161S0400000_43(C1430760nE7 c1430760nE7, C1430760nE7<C1484700od7, Extra> c1430760nE72, C289320BFn c289320BFn, ArrayList<C1838850xqK> arrayList, AnnounceChooseViewModel announceChooseViewModel) {
        super(0);
        this.$t = announceChooseViewModel;
        this.l1 = c1430760nE7;
        this.l0 = c1430760nE72;
        this.l2 = c289320BFn;
        this.l3 = arrayList;
    }
}
