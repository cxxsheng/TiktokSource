package kotlin.jvm.internal;

import X.C312290C5w;
import X.C314160CDb;
import X.C663070Pss;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layeraudio.empty.MultiLinkAudioCommonEmptyMicSeatBasicLayer;
import com.bytedance.android.live.liveinteract.revenue.game.LinkMicGameWidget;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public class ALambdaS66S0201000_15 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS66S0201000_15 aLambdaS66S0201000_15, Object obj) {
        ((LinkMicGameWidget) aLambdaS66S0201000_15.l1).Kg(aLambdaS66S0201000_15.i2, ((C312290C5w) obj).LIZIZ, (Runnable) aLambdaS66S0201000_15.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS66S0201000_15 aLambdaS66S0201000_15, Object obj) {
        ((LinkMicGameWidget) aLambdaS66S0201000_15.l1).Kg(aLambdaS66S0201000_15.i2, ((C314160CDb) obj).LIZIZ, (Runnable) aLambdaS66S0201000_15.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS66S0201000_15 r13, java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS66S0201000_15.invoke$0(kotlin.jvm.internal.ALambdaS66S0201000_15, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS66S0201000_15(LinkMicGameWidget linkMicGameWidget, int i, Runnable runnable, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = linkMicGameWidget;
        this.i2 = i;
        this.l0 = runnable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS66S0201000_15(MultiLinkAudioCommonEmptyMicSeatBasicLayer multiLinkAudioCommonEmptyMicSeatBasicLayer, C663070Pss c663070Pss, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = multiLinkAudioCommonEmptyMicSeatBasicLayer;
        this.l0 = c663070Pss;
        this.i2 = i;
    }
}
