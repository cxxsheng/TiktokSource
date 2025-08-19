package kotlin.jvm.internal;

import X.C1133690fUy;
import X.C1134290fVw;
import X.C1134300fVx;
import X.C1134380fW5;
import X.C1134410fW8;
import X.C1134720fWd;
import X.C817760Vvn;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.campaign.coin.pendant.UnloginStateManager;
import com.ss.android.ugc.luckybird.pendant.LuckyBirdServiceImpl;
import com.ss.android.ugc.luckybird.pendant.feature.photoflow.PhotoFlowPlayerComponent;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes19.dex */
public class ALambdaS72S2100000_25 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS72S2100000_25 aLambdaS72S2100000_25) {
        ((UnloginStateManager) aLambdaS72S2100000_25.l2).LIZLLL(aLambdaS72S2100000_25.s1, aLambdaS72S2100000_25.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS72S2100000_25 aLambdaS72S2100000_25) {
        ((PhotoFlowPlayerComponent) aLambdaS72S2100000_25.l2).LJJIJ(aLambdaS72S2100000_25.s1, false);
        ((PhotoFlowPlayerComponent) aLambdaS72S2100000_25.l2).LJFF.add(aLambdaS72S2100000_25.s0);
        LuckyBirdServiceImpl.LIZ().LJIIZILJ("photo_limit", new C1134720fWd(new C1133690fUy(null, new C1134290fVw(null, null, new C1134300fVx(null, null, new C1134380fW5(null, CollectionsKt__CollectionsJVMKt.listOf(new C1134410fW8(C817760Vvn.LJFF(R.string.__res_0x7f116b31), "#FFFFFF", true, null, 15.0f, null)), null, null, null, Boolean.FALSE, null, null, null, null, null, null, null, true, null), null, null, null, null, null, null), null, null, null, null, 0, 0), null, null, null, null, null, 0, null), (List) null, 6), null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS72S2100000_25(UnloginStateManager unloginStateManager, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = unloginStateManager;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS72S2100000_25(PhotoFlowPlayerComponent photoFlowPlayerComponent, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = photoFlowPlayerComponent;
        this.s1 = str;
        this.s0 = str2;
    }
}
