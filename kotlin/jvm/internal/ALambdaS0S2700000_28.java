package kotlin.jvm.internal;

import X.AbstractC21647719h2;
import X.C1147150fqg;
import X.C1339020kq9;
import X.C1BQH;
import X.C21626919dg;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.tools.external.mpf.startrecord.HomePageStartRecordHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes22.dex */
public class ALambdaS0S2700000_28 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;
    public Object l8;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S2700000_28 aLambdaS0S2700000_28, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        boolean z = HomePageStartRecordHelper.LIZIZ;
        HomePageStartRecordHelper.LJIIL(aLambdaS0S2700000_28.s0, aLambdaS0S2700000_28.s1, (Aweme) aLambdaS0S2700000_28.l2, execute, (Fragment) aLambdaS0S2700000_28.l3, (C21626919dg) aLambdaS0S2700000_28.l6, (C1339020kq9) aLambdaS0S2700000_28.l7, (AbstractC21647719h2) aLambdaS0S2700000_28.l4, (C1147150fqg) aLambdaS0S2700000_28.l8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S2700000_28 aLambdaS0S2700000_28, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        boolean z = HomePageStartRecordHelper.LIZIZ;
        HomePageStartRecordHelper.LJIIL(aLambdaS0S2700000_28.s0, aLambdaS0S2700000_28.s1, (Aweme) aLambdaS0S2700000_28.l2, execute, (Fragment) aLambdaS0S2700000_28.l3, (C21626919dg) aLambdaS0S2700000_28.l6, (C1339020kq9) aLambdaS0S2700000_28.l7, (AbstractC21647719h2) aLambdaS0S2700000_28.l4, (C1147150fqg) aLambdaS0S2700000_28.l8);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2700000_28(String str, String str2, Aweme aweme, Fragment fragment, C21626919dg c21626919dg, C1339020kq9 c1339020kq9, AbstractC21647719h2 abstractC21647719h2, C1BQH c1bqh, C1147150fqg c1147150fqg, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = aweme;
        this.l3 = fragment;
        this.l6 = c21626919dg;
        this.l7 = c1339020kq9;
        this.l4 = abstractC21647719h2;
        this.l5 = c1bqh;
        this.l8 = c1147150fqg;
    }
}
