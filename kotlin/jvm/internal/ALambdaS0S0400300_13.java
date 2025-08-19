package kotlin.jvm.internal;

import android.os.SystemClock;
import com.bytedance.im.core.model.ConversationAuditListResult;
import com.bytedance.im.core.model.IMError;
import com.ss.android.ugc.aweme.im.sdk.group.review.EnterGroupReviewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* loaded from: classes6.dex */
public class ALambdaS0S0400300_13 extends Lambda implements Function0 {
    public final int $t;
    public long j4;
    public long j5;
    public long j6;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0400300_13 aLambdaS0S0400300_13) throws JSONException {
        ((Function0) aLambdaS0S0400300_13.l2).invoke();
        long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS0S0400300_13.j6;
        ((EnterGroupReviewModel) aLambdaS0S0400300_13.l3).LJIIJJI(true, true, (IMError) aLambdaS0S0400300_13.l0, SystemClock.elapsedRealtime() - aLambdaS0S0400300_13.j5, aLambdaS0S0400300_13.j4, jElapsedRealtime, (ConversationAuditListResult) aLambdaS0S0400300_13.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0400300_13 aLambdaS0S0400300_13) throws JSONException {
        ((Function0) aLambdaS0S0400300_13.l2).invoke();
        long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS0S0400300_13.j6;
        ((EnterGroupReviewModel) aLambdaS0S0400300_13.l3).LJIIJJI(false, true, (IMError) aLambdaS0S0400300_13.l0, SystemClock.elapsedRealtime() - aLambdaS0S0400300_13.j5, aLambdaS0S0400300_13.j4, jElapsedRealtime, (ConversationAuditListResult) aLambdaS0S0400300_13.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x000f: IPUT (r12 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS0S0400300_13) (LINE:134414351) kotlin.jvm.internal.ALambdaS0S0400300_13.l1 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:long), (r1 I:kotlin.jvm.internal.ALambdaS0S0400300_13) (LINE:134414343) kotlin.jvm.internal.ALambdaS0S0400300_13.j5 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0009: IPUT (r8 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS0S0400300_13) (LINE:134414345) kotlin.jvm.internal.ALambdaS0S0400300_13.l3 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS0S0400300_13(Function0 function0, Function0<Unit> function02, long j, long j2, EnterGroupReviewModel enterGroupReviewModel, IMError iMError, long j3, ConversationAuditListResult conversationAuditListResult) {
        long j4;
        Object obj;
        Object obj2;
        super(0);
        this.$t = conversationAuditListResult;
        this.l2 = function0;
        this.j6 = function02;
        this.j5 = j4;
        this.l3 = obj;
        this.l0 = enterGroupReviewModel;
        this.j4 = iMError;
        this.l1 = obj2;
    }
}
