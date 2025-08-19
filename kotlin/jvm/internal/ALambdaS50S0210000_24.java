package kotlin.jvm.internal;

import X.AbstractC1838200xpH;
import X.C1053070dOw;
import X.C1063190dfG;
import X.C1064060dgf;
import X.C1070370dqq;
import X.C1723450uqC;
import X.C2253531D2e;
import X.C2253641D2p;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.long_press.play_control_modal.utils.LongPressPlayModalHelper;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes18.dex */
public class ALambdaS50S0210000_24 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS50S0210000_24 aLambdaS50S0210000_24, Object obj) {
        ((Function1) aLambdaS50S0210000_24.l0).invoke(Boolean.valueOf(aLambdaS50S0210000_24.z2));
        C2253531D2e c2253531D2eLIZJ = LongPressPlayModalHelper.LIZJ((VideoItemParams) aLambdaS50S0210000_24.l1, "click");
        if (aLambdaS50S0210000_24.z2) {
            C2253641D2p.LIZIZ.LJJLIL(c2253531D2eLIZJ);
        } else {
            C2253641D2p.LIZIZ.LJJIIZ(c2253531D2eLIZJ, "long_press");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS50S0210000_24 aLambdaS50S0210000_24, Object obj) {
        AbstractC1838200xpH it = (AbstractC1838200xpH) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof C1070370dqq) {
            C1070370dqq c1070370dqq = (C1070370dqq) it;
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(c1070370dqq.LIZJ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("zyh comment Mention2GroupModule 创建群聊成功 ");
            sb.append(c1070370dqq.LJ);
            sb.append(' ');
            sb.append(c1070370dqq.LIZJ);
            sb.append(' ');
            sb.append(conversationLJII);
            C1053070dOw.LIZIZ(StringBuilderCache.release(sb)).LIZLLL();
            ((Function1) aLambdaS50S0210000_24.l0).invoke(conversationLJII);
        }
        C1064060dgf.LIZLLL(((C1063190dfG) aLambdaS50S0210000_24.l1).LJIIIIZZ, aLambdaS50S0210000_24.z2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS50S0210000_24(Function1 function1, Function1<? super Boolean, Unit> function12, boolean z, VideoItemParams videoItemParams) {
        super(1);
        this.$t = videoItemParams;
        this.l0 = function1;
        this.z2 = function12;
        this.l1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS50S0210000_24(Function1 function1, Function1<? super Conversation, Unit> function12, boolean z, C1063190dfG c1063190dfG) {
        super(1);
        this.$t = c1063190dfG;
        this.l0 = function1;
        this.z2 = function12;
        this.l1 = z;
    }
}
