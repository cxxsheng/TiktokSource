package kotlin.jvm.internal;

import com.bytedance.im.core.label.LabelManager;
import com.bytedance.im.core.stranger.StrangerListModel;
import kotlin.jvm.functions.Function0;

/* loaded from: classes37.dex */
public class ALambdaS20S0101100_41 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public long j2;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS20S0101100_41 aLambdaS20S0101100_41) {
        return ((LabelManager) aLambdaS20S0101100_41.l0).getIMConversationDaoDelegate().LJJIIZ(aLambdaS20S0101100_41.i1, aLambdaS20S0101100_41.j2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS20S0101100_41 aLambdaS20S0101100_41) {
        StrangerListModel strangerListModel = (StrangerListModel) aLambdaS20S0101100_41.l0;
        strangerListModel.getStrangerManager().getClass();
        return strangerListModel.getStrangerConversations(0, aLambdaS20S0101100_41.i1, -1L, -1L, false, aLambdaS20S0101100_41.j2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S0101100_41(LabelManager labelManager, long j, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = labelManager;
        this.j2 = j;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S0101100_41(StrangerListModel strangerListModel, int i, long j, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = strangerListModel;
        this.i1 = i;
        this.j2 = j;
    }
}
