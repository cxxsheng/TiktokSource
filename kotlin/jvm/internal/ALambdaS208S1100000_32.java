package kotlin.jvm.internal;

import X.InterfaceC1627400sLH;
import android.text.Editable;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.framework.ShortTermStateDynamicShowFramework;
import com.bytedance.android.livesdk.interactivity.comment.frequentchat.view.FrequentChatSecondaryFragment;
import com.ss.android.ugc.aweme.im.sdk.chat.view.RichEditText;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes27.dex */
public class ALambdaS208S1100000_32 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS208S1100000_32 aLambdaS208S1100000_32) {
        ((FrequentChatSecondaryFragment) aLambdaS208S1100000_32.l1).saveChatContent(aLambdaS208S1100000_32.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS208S1100000_32 aLambdaS208S1100000_32) {
        InterfaceC1627400sLH value = ((ShortTermStateDynamicShowFramework) aLambdaS208S1100000_32.l1).LIZ.Nm1().getValue();
        if (value != null) {
            value.UU(aLambdaS208S1100000_32.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS208S1100000_32 aLambdaS208S1100000_32) {
        Editable text = ((RichEditText) aLambdaS208S1100000_32.l1).getText();
        if (text != null) {
            text.insert(((RichEditText) aLambdaS208S1100000_32.l1).getSelectionStart(), aLambdaS208S1100000_32.s0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS208S1100000_32(FrequentChatSecondaryFragment frequentChatSecondaryFragment, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = frequentChatSecondaryFragment;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS208S1100000_32(RichEditText richEditText, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = richEditText;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS208S1100000_32(ShortTermStateDynamicShowFramework shortTermStateDynamicShowFramework, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = shortTermStateDynamicShowFramework;
        this.s0 = str;
    }
}
