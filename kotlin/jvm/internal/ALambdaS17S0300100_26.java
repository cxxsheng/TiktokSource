package kotlin.jvm.internal;

import X.AbstractC1193640h3f;
import X.C1193520h3T;
import X.C1193590h3a;
import X.C1193600h3b;
import android.graphics.Bitmap;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.hotspot_ai.HotSpotDynamicTabManager;
import com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui.SearchTagView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes20.dex */
public class ALambdaS17S0300100_26 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS17S0300100_26 aLambdaS17S0300100_26, Object obj) {
        NextLiveData<Boolean> nextLiveData;
        AbstractC1193640h3f it = (AbstractC1193640h3f) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((HotSpotDynamicTabManager) aLambdaS17S0300100_26.l2).LJII.LIZIZ();
        C1193520h3T c1193520h3T = ((HotSpotDynamicTabManager) aLambdaS17S0300100_26.l2).LIZIZ;
        if (c1193520h3T != null && (nextLiveData = c1193520h3T.c) != null) {
            nextLiveData.setValue(Boolean.FALSE);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS17S0300100_26.j3;
        if (it instanceof C1193590h3a) {
            ((HotSpotDynamicTabManager) aLambdaS17S0300100_26.l2).LJFF(((C1193590h3a) it).LIZ);
            ((Function2) aLambdaS17S0300100_26.l1).invoke(it, Long.valueOf(jCurrentTimeMillis));
        }
        if (it instanceof C1193600h3b) {
            ((Function1) aLambdaS17S0300100_26.l0).invoke(it);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01c3  */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.io.BufferedOutputStream, java.io.FilterOutputStream, java.io.OutputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS17S0300100_26 r48, java.lang.Object r49) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 614
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS17S0300100_26.invoke$1(kotlin.jvm.internal.ALambdaS17S0300100_26, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS17S0300100_26) (LINE:84017159) kotlin.jvm.internal.ALambdaS17S0300100_26.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS17S0300100_26(HotSpotDynamicTabManager hotSpotDynamicTabManager, HotSpotDynamicTabManager hotSpotDynamicTabManager2, long j, Function2<? super C1193590h3a, ? super Long, Unit> function2, Function1<? super C1193600h3b, Unit> function1) {
        Object obj;
        super(1);
        this.$t = function1;
        this.l2 = hotSpotDynamicTabManager;
        this.j3 = hotSpotDynamicTabManager2;
        this.l1 = obj;
        this.l0 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0009: IPUT (r7 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS17S0300100_26) (LINE:84082697) kotlin.jvm.internal.ALambdaS17S0300100_26.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS17S0300100_26(FragmentActivity fragmentActivity, FragmentActivity fragmentActivity2, SearchTagView searchTagView, long j, Ref.ObjectRef<Bitmap> objectRef) {
        Object obj;
        super(1);
        this.$t = objectRef;
        this.l0 = fragmentActivity;
        this.l2 = fragmentActivity2;
        this.j3 = searchTagView;
        this.l1 = obj;
    }
}
