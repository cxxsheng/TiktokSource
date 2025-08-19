package kotlin.jvm.internal;

import com.bytedance.im.core.internal.utils.ConversationStartIndexUtils;
import com.bytedance.sync.v4.presistence.DBServiceImplV4;
import kotlin.jvm.functions.Function0;

/* loaded from: classes37.dex */
public class ALambdaS38S1100100_41 extends Lambda implements Function0 {
    public final int $t;
    public long j2;
    public Object l1;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS38S1100100_41 aLambdaS38S1100100_41) {
        return Boolean.valueOf(((ConversationStartIndexUtils) aLambdaS38S1100100_41.l1).getIMConversationKvDaoDelegate().insertOrUpdateKV(aLambdaS38S1100100_41.s0, "start_index", String.valueOf(aLambdaS38S1100100_41.j2)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS38S1100100_41 aLambdaS38S1100100_41) {
        return ((DBServiceImplV4) aLambdaS38S1100100_41.l1).LJLJLJ().LJ(aLambdaS38S1100100_41.j2, aLambdaS38S1100100_41.s0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S1100100_41(ConversationStartIndexUtils conversationStartIndexUtils, String str, long j, int i) {
        super(0);
        this.$t = i;
        this.l1 = conversationStartIndexUtils;
        this.s0 = str;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S1100100_41(DBServiceImplV4 dBServiceImplV4, String str, long j, int i) {
        super(0);
        this.$t = i;
        this.l1 = dBServiceImplV4;
        this.s0 = str;
        this.j2 = j;
    }
}
