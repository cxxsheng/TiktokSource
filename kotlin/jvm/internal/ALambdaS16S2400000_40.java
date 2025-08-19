package kotlin.jvm.internal;

import X.InterfaceC20267514By;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.component.digg.DiggAction;
import com.ss.android.ugc.aweme.metrics.LikeVideoEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes36.dex */
public class ALambdaS16S2400000_40 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS16S2400000_40 aLambdaS16S2400000_40) {
        ((InterfaceC20267514By) aLambdaS16S2400000_40.l5).LJI((Aweme) aLambdaS16S2400000_40.l3, (DiggAction) aLambdaS16S2400000_40.l2, (LikeVideoEvent) aLambdaS16S2400000_40.l4, aLambdaS16S2400000_40.s0, aLambdaS16S2400000_40.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS16S2400000_40 aLambdaS16S2400000_40) {
        ((InterfaceC20267514By) aLambdaS16S2400000_40.l4).LIZJ((Aweme) aLambdaS16S2400000_40.l3, (DiggAction) aLambdaS16S2400000_40.l2, (EventJsonBuilder) aLambdaS16S2400000_40.l5, aLambdaS16S2400000_40.s0, aLambdaS16S2400000_40.s1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S2400000_40(InterfaceC20267514By interfaceC20267514By, Aweme aweme, DiggAction diggAction, EventJsonBuilder eventJsonBuilder, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l4 = interfaceC20267514By;
        this.l3 = aweme;
        this.l2 = diggAction;
        this.l5 = eventJsonBuilder;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S2400000_40(InterfaceC20267514By interfaceC20267514By, Aweme aweme, DiggAction diggAction, LikeVideoEvent likeVideoEvent, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l5 = interfaceC20267514By;
        this.l3 = aweme;
        this.l2 = diggAction;
        this.l4 = likeVideoEvent;
        this.s0 = str;
        this.s1 = str2;
    }
}
