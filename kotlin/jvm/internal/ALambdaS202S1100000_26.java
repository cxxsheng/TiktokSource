package kotlin.jvm.internal;

import X.C1184320god;
import X.C1200490hEi;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.tts.AiTTSModule;
import com.ss.android.ugc.aweme.search.icon.SearchImageHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes20.dex */
public class ALambdaS202S1100000_26 extends Lambda implements Function0 {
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
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS202S1100000_26 aLambdaS202S1100000_26) {
        C1200490hEi c1200490hEi = ((AiTTSModule) aLambdaS202S1100000_26.l1).d;
        c1200490hEi.getClass();
        return c1200490hEi;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS202S1100000_26 aLambdaS202S1100000_26) {
        DuxTextView duxTextView = ((C1184320god) aLambdaS202S1100000_26.l1).D;
        if (duxTextView != null) {
            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(aLambdaS202S1100000_26.s0));
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS202S1100000_26 aLambdaS202S1100000_26) {
        DuxTextView duxTextView = ((C1184320god) aLambdaS202S1100000_26.l1).E;
        if (duxTextView != null) {
            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(aLambdaS202S1100000_26.s0));
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS202S1100000_26 aLambdaS202S1100000_26) {
        SearchImageHelper.LIZ.put(aLambdaS202S1100000_26.s0, Boolean.FALSE);
        ((Function0) aLambdaS202S1100000_26.l1).invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS202S1100000_26(String str, String str2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS202S1100000_26(C1184320god c1184320god, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1184320god;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS202S1100000_26(AiTTSModule aiTTSModule, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = aiTTSModule;
        this.s0 = str;
    }
}
