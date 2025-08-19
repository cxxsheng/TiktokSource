package kotlin.jvm.internal;

import X.C418180GLd;
import X.C418190GLe;
import X.C620802Nn;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS0S3100200_9 extends Lambda implements Function1 {
    public final int $t;
    public long j4;
    public long j5;
    public Object l3;
    public String s0;
    public String s1;
    public String s2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S3100200_9 aLambdaS0S3100200_9, Object obj) {
        AwemeDraft draft = (AwemeDraft) obj;
        Intrinsics.checkNotNullParameter(draft, "draft");
        C620802Nn.LIZ(new ALambdaS0S3200200_9((C418190GLe) aLambdaS0S3100200_9.l3, draft, aLambdaS0S3100200_9.s1, aLambdaS0S3100200_9.s0, aLambdaS0S3100200_9.j5, aLambdaS0S3100200_9.j4, aLambdaS0S3100200_9.s2, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S3100200_9 aLambdaS0S3100200_9, Object obj) {
        AwemeDraft draft = (AwemeDraft) obj;
        Intrinsics.checkNotNullParameter(draft, "draft");
        C620802Nn.LIZ(new ALambdaS0S3200200_9((C418180GLd) aLambdaS0S3100200_9.l3, draft, aLambdaS0S3100200_9.s1, aLambdaS0S3100200_9.s0, aLambdaS0S3100200_9.j5, aLambdaS0S3100200_9.j4, aLambdaS0S3100200_9.s2, 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S3100200_9(C418180GLd c418180GLd, String str, String str2, long j, long j2, String str3, int i) {
        super(1);
        this.$t = i;
        this.l3 = c418180GLd;
        this.s1 = str;
        this.s0 = str2;
        this.j5 = j;
        this.j4 = j2;
        this.s2 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S3100200_9(C418190GLe c418190GLe, String str, String str2, long j, long j2, String str3, int i) {
        super(1);
        this.$t = i;
        this.l3 = c418190GLe;
        this.s1 = str;
        this.s0 = str2;
        this.j5 = j;
        this.j4 = j2;
        this.s2 = str3;
    }
}
