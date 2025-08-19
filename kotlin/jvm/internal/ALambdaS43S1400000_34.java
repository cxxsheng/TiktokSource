package kotlin.jvm.internal;

import X.C1748590vUk;
import X.C970260bFN;
import X.C970830bGI;
import X.InterfaceC1753900vdJ;
import android.util.Pair;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.im.streak.pet.cache.FlameAchieveCache;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* loaded from: classes29.dex */
public class ALambdaS43S1400000_34 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS43S1400000_34 aLambdaS43S1400000_34) throws JSONException {
        C970260bFN c970260bFN = (C970260bFN) aLambdaS43S1400000_34.l2;
        C970830bGI c970830bGI = (C970830bGI) aLambdaS43S1400000_34.l4;
        FlameAchieveCache.LJIIIIZZ(c970260bFN, c970830bGI.LIZIZ, (C1748590vUk) aLambdaS43S1400000_34.l1, c970830bGI, aLambdaS43S1400000_34.s0, (JsonObject) aLambdaS43S1400000_34.l3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS43S1400000_34 aLambdaS43S1400000_34) {
        Pair pairLIZ;
        List<InterfaceC1753900vdJ> list = (List) aLambdaS43S1400000_34.l4;
        Message message = (Message) aLambdaS43S1400000_34.l3;
        Conversation conversation = (Conversation) aLambdaS43S1400000_34.l1;
        Map map = (Map) aLambdaS43S1400000_34.l2;
        String str = aLambdaS43S1400000_34.s0;
        for (InterfaceC1753900vdJ interfaceC1753900vdJ : list) {
            if (interfaceC1753900vdJ.LIZIZ(message) && (pairLIZ = interfaceC1753900vdJ.LIZ(conversation, message, str, map)) != null) {
                map.put(pairLIZ.first, pairLIZ.second);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS43S1400000_34(C970260bFN c970260bFN, C970830bGI c970830bGI, C1748590vUk c1748590vUk, String str, JsonObject jsonObject, int i) {
        super(0);
        this.$t = i;
        this.l2 = c970260bFN;
        this.l4 = c970830bGI;
        this.l1 = c1748590vUk;
        this.s0 = str;
        this.l3 = jsonObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS43S1400000_34(List list, List<InterfaceC1753900vdJ> list2, Message message, Conversation conversation, Map<String, String> map, String str) {
        super(0);
        this.$t = str;
        this.l4 = list;
        this.l3 = list2;
        this.l1 = message;
        this.l2 = conversation;
        this.s0 = map;
    }
}
