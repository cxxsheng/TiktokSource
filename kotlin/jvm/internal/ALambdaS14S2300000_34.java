package kotlin.jvm.internal;

import X.C1720970umC;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupTitleLogical;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import kotlin.jvm.functions.Function1;

/* loaded from: classes29.dex */
public class ALambdaS14S2300000_34 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS14S2300000_34 aLambdaS14S2300000_34, Object obj) {
        int iIntValue;
        C1720970umC setState = (C1720970umC) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        String name = ((GroupTitleLogical) aLambdaS14S2300000_34.l4).interceptTitle((GroupSessionInfo) aLambdaS14S2300000_34.l3, aLambdaS14S2300000_34.s1);
        Integer num = (Integer) aLambdaS14S2300000_34.l2;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        GroupTitleLogical groupTitleLogical = (GroupTitleLogical) aLambdaS14S2300000_34.l4;
        String conversationId = ((GroupSessionInfo) aLambdaS14S2300000_34.l3).getConversationId();
        if (conversationId == null) {
            conversationId = "";
        }
        boolean zShowTitleCount = groupTitleLogical.showTitleCount(conversationId, aLambdaS14S2300000_34.s0);
        setState.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        return new C1720970umC(name, iIntValue, zShowTitleCount);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS14S2300000_34 aLambdaS14S2300000_34, Object obj) {
        int iIntValue;
        C1720970umC setState = (C1720970umC) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        String name = ((GroupTitleLogical) aLambdaS14S2300000_34.l4).interceptTitle((GroupSessionInfo) aLambdaS14S2300000_34.l3, aLambdaS14S2300000_34.s1);
        Integer num = (Integer) aLambdaS14S2300000_34.l2;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        boolean zShowTitleCount = ((GroupTitleLogical) aLambdaS14S2300000_34.l4).showTitleCount(((GroupSessionInfo) aLambdaS14S2300000_34.l3).getConversationId(), aLambdaS14S2300000_34.s0);
        setState.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        return new C1720970umC(name, iIntValue, zShowTitleCount);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS14S2300000_34(GroupTitleLogical groupTitleLogical, GroupSessionInfo groupSessionInfo, String str, Integer num, String str2, int i) {
        super(1);
        this.$t = i;
        this.l4 = groupTitleLogical;
        this.l3 = groupSessionInfo;
        this.s1 = str;
        this.l2 = num;
        this.s0 = str2;
    }
}
