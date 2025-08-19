package kotlin.jvm.internal;

import X.C0N5J;
import X.C586530Msi;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import com.ss.android.ugc.aweme.commerce.sdk.mall.view.MallSloganLoadingComponent;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class ALambdaS127S0110000_14 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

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

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS127S0110000_14 aLambdaS127S0110000_14) {
        ((MallSloganLoadingComponent) aLambdaS127S0110000_14.l0).LIZIZ().LIZIZ(aLambdaS127S0110000_14.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS127S0110000_14 aLambdaS127S0110000_14) throws JSONException {
        if (aLambdaS127S0110000_14.z1) {
            ECMallFeed.LJIJJLI((ECMallFeed) aLambdaS127S0110000_14.l0, new C586530Msi(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("skip_reset_params", Boolean.TRUE)), AFLambdaS368S0000000_14.get$arr$(102), false), null, 2);
        } else {
            ECMallFeed.LJIJJLI((ECMallFeed) aLambdaS127S0110000_14.l0, null, null, 3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS127S0110000_14 aLambdaS127S0110000_14) {
        if (aLambdaS127S0110000_14.z1) {
            ((C0N5J) aLambdaS127S0110000_14.l0).a.setVisibility(8);
            ((C0N5J) aLambdaS127S0110000_14.l0).e.setVisibility(0);
            ((C0N5J) aLambdaS127S0110000_14.l0).d.setVisibility(0);
        } else {
            ((C0N5J) aLambdaS127S0110000_14.l0).a.setVisibility(0);
            ((C0N5J) aLambdaS127S0110000_14.l0).e.setVisibility(8);
            ((C0N5J) aLambdaS127S0110000_14.l0).c.setVisibility(8);
            ((C0N5J) aLambdaS127S0110000_14.l0).d.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS127S0110000_14 r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS127S0110000_14.invoke$0(kotlin.jvm.internal.ALambdaS127S0110000_14):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS127S0110000_14(boolean z, ECMallFeed eCMallFeed, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = eCMallFeed;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS127S0110000_14(boolean z, C0N5J c0n5j, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = c0n5j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS127S0110000_14(EntryController entryController, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = entryController;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS127S0110000_14(MallSloganLoadingComponent mallSloganLoadingComponent, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = mallSloganLoadingComponent;
        this.z1 = z;
    }
}
