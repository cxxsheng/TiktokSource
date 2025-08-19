package kotlin.jvm.internal;

import X.C665230PwM;
import com.bytedance.live.livelink.kmp.impl.core.audio.CommonAudioManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public class ALambdaS7S2110000_15 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS7S2110000_15 aLambdaS7S2110000_15) {
        ((CommonAudioManager) aLambdaS7S2110000_15.l2).LJIJJLI(aLambdaS7S2110000_15.s1, aLambdaS7S2110000_15.z3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS7S2110000_15 aLambdaS7S2110000_15) {
        C665230PwM c665230PwM = (C665230PwM) aLambdaS7S2110000_15.l2;
        c665230PwM.LJFF = false;
        c665230PwM.LIZ(aLambdaS7S2110000_15.s0, aLambdaS7S2110000_15.s1, aLambdaS7S2110000_15.z3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S2110000_15(C665230PwM c665230PwM, String str, String str2, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l2 = c665230PwM;
        this.s0 = str;
        this.s1 = str2;
        this.z3 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S2110000_15(CommonAudioManager commonAudioManager, String str, boolean z, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = commonAudioManager;
        this.s1 = str;
        this.z3 = z;
        this.s0 = str2;
    }
}
