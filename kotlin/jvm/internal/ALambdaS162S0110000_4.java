package kotlin.jvm.internal;

import X.C2317371Fga;
import android.app.Activity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes45.dex */
public class ALambdaS162S0110000_4 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS162S0110000_4(boolean z, Activity activity, int i) {
        super(2);
        this.$t = i;
        this.z1 = z;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS162S0110000_4(char[] cArr, boolean z, int i) {
        super(2);
        this.$t = i;
        this.l0 = cArr;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS162S0110000_4(List list, List<String> list2, boolean z) {
        super(2);
        this.$t = z ? 1 : 0;
        this.l0 = list;
        this.z1 = list2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS162S0110000_4 aLambdaS162S0110000_4, Object obj, Object obj2) {
        if (aLambdaS162S0110000_4.z1 && !C2317371Fga.LJIJI.isTeenModeOn()) {
            Activity activity = (Activity) aLambdaS162S0110000_4.l0;
            CreativeStyleToastFactory.LIZJ(activity, activity.getString(R.string.__res_0x7f112674));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS162S0110000_4 aLambdaS162S0110000_4, Object obj, Object obj2) {
        CharSequence $receiver = (CharSequence) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter($receiver, "$this$$receiver");
        int iIndexOfAny = StringsKt__StringsKt.indexOfAny($receiver, (char[]) aLambdaS162S0110000_4.l0, iIntValue, aLambdaS162S0110000_4.z1);
        if (iIndexOfAny < 0) {
            return null;
        }
        return TuplesKt.to(Integer.valueOf(iIndexOfAny), 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS162S0110000_4 aLambdaS162S0110000_4, Object obj, Object obj2) {
        CharSequence $receiver = (CharSequence) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter($receiver, "$this$$receiver");
        Pair<Integer, String> pairFindAnyOf$StringsKt__StringsKt = StringsKt__StringsKt.findAnyOf$StringsKt__StringsKt($receiver, (List) aLambdaS162S0110000_4.l0, iIntValue, aLambdaS162S0110000_4.z1, false);
        if (pairFindAnyOf$StringsKt__StringsKt != null) {
            return TuplesKt.to(pairFindAnyOf$StringsKt__StringsKt.getFirst(), Integer.valueOf(pairFindAnyOf$StringsKt__StringsKt.getSecond().length()));
        }
        return null;
    }
}
