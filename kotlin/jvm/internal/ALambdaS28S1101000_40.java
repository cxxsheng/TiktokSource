package kotlin.jvm.internal;

import X.AnonymousClass1477;
import X.C202522146b;
import X.InterfaceC202542146v;
import com.ss.android.ugc.aweme.common.presenter.InsertParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragment;
import java.util.Collections;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes36.dex */
public class ALambdaS28S1101000_40 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l1;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS28S1101000_40 aLambdaS28S1101000_40, Object obj) {
        Aweme aweme = (Aweme) obj;
        if (aweme != null) {
            FeedShareFragment feedShareFragment = (FeedShareFragment) aLambdaS28S1101000_40.l1;
            int i = aLambdaS28S1101000_40.i2;
            String str = aLambdaS28S1101000_40.s0;
            feedShareFragment.TV().insertItem(aweme, i);
            feedShareFragment.TV().LLZLLIL(str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS28S1101000_40 aLambdaS28S1101000_40, Object obj) {
        Aweme aweme = (Aweme) obj;
        if (aweme != null) {
            int i = aLambdaS28S1101000_40.i2;
            C202522146b c202522146b = (C202522146b) aLambdaS28S1101000_40.l1;
            String str = aLambdaS28S1101000_40.s0;
            InterfaceC202542146v<?> interfaceC202542146v = AnonymousClass1477.l;
            if (interfaceC202542146v != null) {
                interfaceC202542146v.LLZZLLIL(new InsertParam<>(Collections.singletonList(aweme), i, true, 1));
            }
            c202522146b.LJJIII(str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS28S1101000_40 aLambdaS28S1101000_40, Object obj) {
        Aweme aweme = (Aweme) obj;
        if (aweme != null) {
            ((C202522146b) aLambdaS28S1101000_40.l1).LIZIZ();
            ((C202522146b) aLambdaS28S1101000_40.l1).LIZ();
            AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
            InterfaceC202542146v<?> interfaceC202542146v = AnonymousClass1477.l;
            if (interfaceC202542146v != null) {
                interfaceC202542146v.LJIIJ(aLambdaS28S1101000_40.i2, aweme);
            }
            ((C202522146b) aLambdaS28S1101000_40.l1).LJJIII(aLambdaS28S1101000_40.s0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS28S1101000_40(C202522146b c202522146b, int i, String str, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = c202522146b;
        this.i2 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS28S1101000_40(FeedShareFragment feedShareFragment, int i, String str, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = feedShareFragment;
        this.i2 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS28S1101000_40(int i, C202522146b c202522146b, String str, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.l1 = c202522146b;
        this.s0 = str;
    }
}
