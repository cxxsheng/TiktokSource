package kotlin.jvm.internal;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.OneSeeReadStateCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.OneSeeReadStateState;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.AnswerTrans;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.ExchangeAnswerResManager;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes29.dex */
public class ALambdaS8S2101000_34 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l2;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS8S2101000_34 aLambdaS8S2101000_34, Object obj) {
        OneSeeReadStateState setState = (OneSeeReadStateState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(((OneSeeReadStateCellLogic) aLambdaS8S2101000_34.l2).isSelfMessage(), aLambdaS8S2101000_34.s0, aLambdaS8S2101000_34.s1, aLambdaS8S2101000_34.i3, Boolean.valueOf(((OneSeeReadStateCellLogic) aLambdaS8S2101000_34.l2).getSessionInfo().isGroupChat()), ((OneSeeReadStateCellLogic) aLambdaS8S2101000_34.l2).listener);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS8S2101000_34 aLambdaS8S2101000_34, Object obj) {
        Integer numValueOf;
        File file = (File) obj;
        if (file != null && file.exists() && file.isFile()) {
            List<String> listLIZ = ExchangeAnswerResManager.LIZ(file);
            ((AnswerTrans) aLambdaS8S2101000_34.l2).LJI(listLIZ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exchangeAnswer, write ");
            sb.append(aLambdaS8S2101000_34.s0);
            sb.append('_');
            sb.append(aLambdaS8S2101000_34.s1);
            sb.append('_');
            sb.append(aLambdaS8S2101000_34.i3);
            sb.append(".txt result size = ");
            sb.append(Integer.valueOf(((ArrayList) listLIZ).size()));
            sb.append(" question size = ");
            List<String> listLIZLLL = ((AnswerTrans) aLambdaS8S2101000_34.l2).LIZLLL();
            if (listLIZLLL != null) {
                numValueOf = Integer.valueOf(listLIZLLL.size());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            IMLog.i(StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("exchangeAnswer question ");
            sb2.append(aLambdaS8S2101000_34.s0);
            sb2.append('_');
            sb2.append(aLambdaS8S2101000_34.s1);
            sb2.append('_');
            sb2.append(aLambdaS8S2101000_34.i3);
            sb2.append(" download fail");
            IMLog.i(StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S2101000_34(String str, String str2, int i, AnswerTrans answerTrans, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.s1 = str2;
        this.i3 = i;
        this.l2 = answerTrans;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S2101000_34(OneSeeReadStateCellLogic oneSeeReadStateCellLogic, String str, String str2, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = oneSeeReadStateCellLogic;
        this.s0 = str;
        this.s1 = str2;
        this.i3 = i;
    }
}
