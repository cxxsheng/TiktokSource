package kotlin.jvm.internal;

import X.C1724620us5;
import X.InterfaceC580460Miv;
import com.bytedance.im.core.model.Member;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.sendmsg.SendMsgServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.service.model.RecommendQuestion;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes29.dex */
public class ALambdaS6S0700000_34 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S0700000_34 aLambdaS6S0700000_34, Object obj) {
        ((InputLogic) aLambdaS6S0700000_34.l6).sendTextMsg((InterfaceC580460Miv) aLambdaS6S0700000_34.l5, (BaseContent) aLambdaS6S0700000_34.l1, (C1724620us5) aLambdaS6S0700000_34.l4, (Map) aLambdaS6S0700000_34.l2, (Map) aLambdaS6S0700000_34.l3, (Function0) aLambdaS6S0700000_34.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS6S0700000_34 aLambdaS6S0700000_34, Object obj) {
        ((SendMsgServiceLogic) aLambdaS6S0700000_34.l6).LJIL((InterfaceC580460Miv) aLambdaS6S0700000_34.l5, (BaseContent) aLambdaS6S0700000_34.l1, (C1724620us5) aLambdaS6S0700000_34.l4, (Map) aLambdaS6S0700000_34.l2, (Map) aLambdaS6S0700000_34.l3, (Function0) aLambdaS6S0700000_34.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S0700000_34 aLambdaS6S0700000_34, Object obj) {
        Member member;
        IMMember iMMember = (IMMember) obj;
        if (iMMember != null && (member = iMMember.getMember()) != null) {
            ((HashMap) aLambdaS6S0700000_34.l2).put("a:s_sender_nickname", member.getAlias());
        }
        InputLogic.sendMsg$default((InputLogic) aLambdaS6S0700000_34.l6, (InterfaceC580460Miv) aLambdaS6S0700000_34.l5, (BaseContent) aLambdaS6S0700000_34.l1, (C1724620us5) aLambdaS6S0700000_34.l3, (RecommendQuestion) aLambdaS6S0700000_34.l4, (HashMap) aLambdaS6S0700000_34.l2, null, new ALambdaS865S0100000_34((Function0) aLambdaS6S0700000_34.l0, (Function0<Unit>) 282), 32, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS6S0700000_34(InputLogic inputLogic, InputLogic inputLogic2, InterfaceC580460Miv interfaceC580460Miv, BaseContent baseContent, C1724620us5 c1724620us5, Map<String, String> map, Map<String, String> map2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l6 = inputLogic;
        this.l5 = inputLogic2;
        this.l1 = interfaceC580460Miv;
        this.l4 = baseContent;
        this.l2 = c1724620us5;
        this.l3 = map;
        this.l0 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS6S0700000_34(InputLogic inputLogic, InputLogic inputLogic2, InterfaceC580460Miv interfaceC580460Miv, BaseContent baseContent, C1724620us5 c1724620us5, RecommendQuestion recommendQuestion, HashMap<String, String> map, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l6 = inputLogic;
        this.l5 = inputLogic2;
        this.l1 = interfaceC580460Miv;
        this.l3 = baseContent;
        this.l4 = c1724620us5;
        this.l2 = recommendQuestion;
        this.l0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS6S0700000_34(SendMsgServiceLogic sendMsgServiceLogic, SendMsgServiceLogic sendMsgServiceLogic2, InterfaceC580460Miv interfaceC580460Miv, BaseContent baseContent, C1724620us5 c1724620us5, Map<String, String> map, Map<String, String> map2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l6 = sendMsgServiceLogic;
        this.l5 = sendMsgServiceLogic2;
        this.l1 = interfaceC580460Miv;
        this.l4 = baseContent;
        this.l2 = c1724620us5;
        this.l3 = map;
        this.l0 = map2;
    }
}
