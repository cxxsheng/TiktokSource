package kotlin.jvm.internal;

import android.view.View;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ixigua.create.publish.video.coverpick.other.EditScroller;
import com.ss.android.ugc.aweme.covode.CovodeMethodRecordInit;
import com.ss.android.ugc.aweme.covode.CovodeMonitor;
import com.ss.android.ugc.aweme.covode.MethodDiscoverService;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.MixMediaChooseFragment2;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public class ALambdaS158S0101000_13 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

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
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS158S0101000_13 aLambdaS158S0101000_13) {
        int size = View.MeasureSpec.getSize(aLambdaS158S0101000_13.i1);
        EditScroller editScroller = (EditScroller) aLambdaS158S0101000_13.l0;
        if (size == 0) {
            size = editScroller.a;
        }
        return Integer.valueOf(size);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS158S0101000_13 aLambdaS158S0101000_13) {
        String cellType = ((AbsCellUI) aLambdaS158S0101000_13.l0).getCellType();
        if (cellType != null) {
            return MapsKt__MapsKt.mapOf(TuplesKt.to("cell_type", cellType), TuplesKt.to("position", String.valueOf(aLambdaS158S0101000_13.i1)));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS158S0101000_13 aLambdaS158S0101000_13) {
        String cellType = ((AbsCellUI) aLambdaS158S0101000_13.l0).getCellType();
        if (cellType != null) {
            return MapsKt__MapsKt.mapOf(TuplesKt.to("cell_type", cellType), TuplesKt.to("position", String.valueOf(aLambdaS158S0101000_13.i1)));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS158S0101000_13 aLambdaS158S0101000_13) {
        Keva keva = ((CovodeMethodRecordInit) aLambdaS158S0101000_13.l0).a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CURRENT_UPDATE_COUNT_");
        sb.append(MethodDiscoverService.LIZ());
        int i = keva.getInt(StringBuilderCache.release(sb), 0) + 1;
        Keva keva2 = ((CovodeMethodRecordInit) aLambdaS158S0101000_13.l0).a;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("CURRENT_INTERVAL_");
        sb2.append(MethodDiscoverService.LIZ());
        keva2.storeInt(StringBuilderCache.release(sb2), aLambdaS158S0101000_13.i1 + ((int) Math.pow(2.0d, i)));
        Keva keva3 = ((CovodeMethodRecordInit) aLambdaS158S0101000_13.l0).a;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("CURRENT_UPDATE_COUNT_");
        sb3.append(MethodDiscoverService.LIZ());
        keva3.storeInt(StringBuilderCache.release(sb3), i);
        if (((CovodeMethodRecordInit) aLambdaS158S0101000_13.l0).a.getInt("CURRENT_RECORD_COUNT_START", 0) == 0) {
            CovodeMonitor.LIZ(CovodeMonitor.ReportType.INFO, CovodeMonitor.ReportEvent.UPDATE_WITHOUT_RECORD_START, "update without record start");
        }
        if (((CovodeMethodRecordInit) aLambdaS158S0101000_13.l0).a.getInt("CURRENT_RECORD_COUNT", 0) == 0) {
            CovodeMonitor.LIZ(CovodeMonitor.ReportType.INFO, CovodeMonitor.ReportEvent.UPDATE_WITHOUT_RECORD, "update without record");
        }
        CovodeMonitor.LIZ(CovodeMonitor.ReportType.INFO, CovodeMonitor.ReportEvent.JAVA_UPDATE_SUCCESS, "update success");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x014f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS158S0101000_13 r6) {
        /*
            Method dump skipped, instructions count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS158S0101000_13.invoke$4(kotlin.jvm.internal.ALambdaS158S0101000_13):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS158S0101000_13(AbsCellUI absCellUI, AbsCellUI<S> absCellUI2, int i) {
        super(0);
        this.$t = i;
        this.l0 = absCellUI;
        this.i1 = absCellUI2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS158S0101000_13(CovodeMethodRecordInit covodeMethodRecordInit, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = covodeMethodRecordInit;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS158S0101000_13(MixMediaChooseFragment2 mixMediaChooseFragment2, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = mixMediaChooseFragment2;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS158S0101000_13(int i, EditScroller editScroller, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = editScroller;
    }
}
