package kotlin.jvm.internal;

import X.AbstractC1754990vf4;
import X.C1720420ulJ;
import android.content.Context;
import com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.importantmsg.ImportantMsgTipsLogicNew;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.GroupSession;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes29.dex */
public class ALambdaS3S1211000_34 extends Lambda implements Function0 {
    public final int $t;
    public int i4;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S1211000_34 aLambdaS3S1211000_34) {
        GroupSession.B.LIZIZ((AbstractC1754990vf4) aLambdaS3S1211000_34.l2, aLambdaS3S1211000_34.z3, (Context) aLambdaS3S1211000_34.l1, "long_press", aLambdaS3S1211000_34.s0, Integer.valueOf(aLambdaS3S1211000_34.i4));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S1211000_34 aLambdaS3S1211000_34) {
        if (((ImportantMsgTipsLogicNew) aLambdaS3S1211000_34.l2).getUsePriority()) {
            ImportantMsgTipsLogicNew importantMsgTipsLogicNew = (ImportantMsgTipsLogicNew) aLambdaS3S1211000_34.l2;
            importantMsgTipsLogicNew.setState(new ALambdaS6S1211000_34(aLambdaS3S1211000_34.i4, (C1720420ulJ) aLambdaS3S1211000_34.l1, aLambdaS3S1211000_34.s0, aLambdaS3S1211000_34.z3, importantMsgTipsLogicNew, 0));
            ((ImportantMsgTipsLogicNew) aLambdaS3S1211000_34.l2).requestToShow();
        } else {
            ImportantMsgTipsLogicNew importantMsgTipsLogicNew2 = (ImportantMsgTipsLogicNew) aLambdaS3S1211000_34.l2;
            importantMsgTipsLogicNew2.setState(new ALambdaS6S1211000_34(aLambdaS3S1211000_34.i4, (C1720420ulJ) aLambdaS3S1211000_34.l1, aLambdaS3S1211000_34.s0, aLambdaS3S1211000_34.z3, importantMsgTipsLogicNew2, 1));
            ((ImportantMsgTipsLogicNew) aLambdaS3S1211000_34.l2).reportAnchorShow();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1211000_34(AbstractC1754990vf4 abstractC1754990vf4, boolean z, Context context, String str, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = abstractC1754990vf4;
        this.z3 = z;
        this.l1 = context;
        this.s0 = str;
        this.i4 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1211000_34(ImportantMsgTipsLogicNew importantMsgTipsLogicNew, int i, C1720420ulJ c1720420ulJ, String str, boolean z, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = importantMsgTipsLogicNew;
        this.i4 = i;
        this.l1 = c1720420ulJ;
        this.s0 = str;
        this.z3 = z;
    }
}
