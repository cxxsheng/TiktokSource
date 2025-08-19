package kotlin.jvm.internal;

import X.C0P20;
import X.C0P9S;
import X.C642680P2p;
import X.InterfaceC642730P2u;
import com.bytedance.live.livelink.kmp.impl.core.rtc.ForwardStreamManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* loaded from: classes8.dex */
public class ALambdaS21S2300000_15 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS21S2300000_15 aLambdaS21S2300000_15) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startForwardStreamToRooms ");
        sb.append(aLambdaS21S2300000_15.s1);
        sb.append(" infos ");
        sb.append((List) aLambdaS21S2300000_15.l2);
        C0P9S.LIZJ("ForwardStreamManager", StringBuilderCache.release(sb));
        ForwardStreamManager forwardStreamManager = (ForwardStreamManager) aLambdaS21S2300000_15.l4;
        List list = (List) aLambdaS21S2300000_15.l2;
        String str = aLambdaS21S2300000_15.s0;
        forwardStreamManager.getClass();
        Pair pairLJ = ForwardStreamManager.LJ(str, list);
        int iLJLLL = ((C0P20) aLambdaS21S2300000_15.l3).LJLLL((List) pairLJ.getFirst(), (String) pairLJ.getSecond());
        if (iLJLLL < 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("error code: ");
            sb2.append(iLJLLL);
            sb2.append(". Message: startForwardStreamToRooms failed");
            String strRelease = StringBuilderCache.release(sb2);
            InterfaceC642730P2u interfaceC642730P2uLJIILLIIL = ((ForwardStreamManager) aLambdaS21S2300000_15.l4).LIZ.LJIILLIIL();
            if (interfaceC642730P2uLJIILLIIL != null) {
                interfaceC642730P2uLJIILLIIL.LJFF(iLJLLL, strRelease);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS21S2300000_15 aLambdaS21S2300000_15) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateForwardStreamToRooms ");
        sb.append(aLambdaS21S2300000_15.s1);
        sb.append(" infos ");
        sb.append((List) aLambdaS21S2300000_15.l2);
        C0P9S.LIZJ("ForwardStreamManager", StringBuilderCache.release(sb));
        ForwardStreamManager forwardStreamManager = (ForwardStreamManager) aLambdaS21S2300000_15.l4;
        List list = (List) aLambdaS21S2300000_15.l2;
        String str = aLambdaS21S2300000_15.s0;
        forwardStreamManager.getClass();
        Pair pairLJ = ForwardStreamManager.LJ(str, list);
        int iLLIIIJ = ((C0P20) aLambdaS21S2300000_15.l3).LLIIIJ((List) pairLJ.getFirst(), (String) pairLJ.getSecond());
        if (iLLIIIJ < 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("error code: ");
            sb2.append(iLLIIIJ);
            sb2.append(". Message: updateForwardStreamToRooms failed");
            String strRelease = StringBuilderCache.release(sb2);
            InterfaceC642730P2u interfaceC642730P2uLJIILLIIL = ((ForwardStreamManager) aLambdaS21S2300000_15.l4).LIZ.LJIILLIIL();
            if (interfaceC642730P2uLJIILLIIL != null) {
                interfaceC642730P2uLJIILLIIL.LJFF(iLLIIIJ, strRelease);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS21S2300000_15(String str, String str2, List<C642680P2p> list, ForwardStreamManager forwardStreamManager, String str3, C0P20 c0p20) {
        super(0);
        this.$t = c0p20;
        this.s1 = str;
        this.l2 = str2;
        this.l4 = list;
        this.s0 = forwardStreamManager;
        this.l3 = str3;
    }
}
