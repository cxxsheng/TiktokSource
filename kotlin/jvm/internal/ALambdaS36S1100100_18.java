package kotlin.jvm.internal;

import X.C0UA5;
import android.graphics.Bitmap;
import android.os.SystemClock;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindow;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowNativeFrameView;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideLogicComponent;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EnableEditSlideApplyMemoryMonitor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes11.dex */
public class ALambdaS36S1100100_18 extends Lambda implements Function0 {
    public final int $t;
    public long j2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS36S1100100_18 aLambdaS36S1100100_18) {
        ((InfiniSlideLogicComponent) aLambdaS36S1100100_18.l1).t0().LJJIIZI(aLambdaS36S1100100_18.j2, ((InfiniSlideLogicComponent) aLambdaS36S1100100_18.l1).H0, EnableEditSlideApplyMemoryMonitor.LIZ());
        ((InfiniSlideLogicComponent) aLambdaS36S1100100_18.l1).t0().LJIJ(((InfiniSlideLogicComponent) aLambdaS36S1100100_18.l1).H0, aLambdaS36S1100100_18.s0, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS36S1100100_18 aLambdaS36S1100100_18) {
        InfiniWindowNativeFrameView infiniWindowNativeFrameView = ((InfiniWindow) aLambdaS36S1100100_18.l1).s;
        if (infiniWindowNativeFrameView != null) {
            infiniWindowNativeFrameView.c = true;
            Bitmap bitmap = infiniWindowNativeFrameView.a;
            if (bitmap != null) {
                Intrinsics.checkNotNull(bitmap);
                bitmap.recycle();
                infiniWindowNativeFrameView.a = null;
            }
            infiniWindowNativeFrameView.invalidate();
        }
        InfiniWindowNativeFrameView infiniWindowNativeFrameView2 = ((InfiniWindow) aLambdaS36S1100100_18.l1).s;
        if (infiniWindowNativeFrameView2 != null) {
            infiniWindowNativeFrameView2.setVisibility(8);
        }
        InfiniWindow infiniWindow = (InfiniWindow) aLambdaS36S1100100_18.l1;
        String str = aLambdaS36S1100100_18.s0;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS36S1100100_18.j2;
        InfiniWindow infiniWindow2 = (InfiniWindow) aLambdaS36S1100100_18.l1;
        int i = infiniWindow2.e + infiniWindow2.g;
        infiniWindow.getClass();
        CreativeMonitorExperiment.LJII("infini_native_frame_remove", new ALambdaS6S1101100_16(str, jElapsedRealtime, i, infiniWindow, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS36S1100100_18 aLambdaS36S1100100_18) {
        InfiniWindowNativeFrameView infiniWindowNativeFrameView = ((InfiniWindow) aLambdaS36S1100100_18.l1).s;
        if (infiniWindowNativeFrameView != null) {
            infiniWindowNativeFrameView.c = true;
            Bitmap bitmap = infiniWindowNativeFrameView.a;
            if (bitmap != null) {
                Intrinsics.checkNotNull(bitmap);
                bitmap.recycle();
                infiniWindowNativeFrameView.a = null;
            }
            infiniWindowNativeFrameView.invalidate();
        }
        InfiniWindowNativeFrameView infiniWindowNativeFrameView2 = ((InfiniWindow) aLambdaS36S1100100_18.l1).s;
        if (infiniWindowNativeFrameView2 != null) {
            infiniWindowNativeFrameView2.setVisibility(8);
        }
        InfiniWindow infiniWindow = (InfiniWindow) aLambdaS36S1100100_18.l1;
        String str = aLambdaS36S1100100_18.s0;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS36S1100100_18.j2;
        InfiniWindow infiniWindow2 = (InfiniWindow) aLambdaS36S1100100_18.l1;
        int i = infiniWindow2.e + infiniWindow2.g;
        infiniWindow.getClass();
        CreativeMonitorExperiment.LJII("infini_native_frame_remove", new ALambdaS6S1101100_16(str, jElapsedRealtime, i, infiniWindow, 0));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S1100100_18(InfiniWindow infiniWindow, String str, long j, int i) {
        super(0);
        this.$t = i;
        this.l1 = infiniWindow;
        this.s0 = str;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.String), (r1 I:kotlin.jvm.internal.ALambdaS36S1100100_18) (LINE:67305479) kotlin.jvm.internal.ALambdaS36S1100100_18.s0 java.lang.String, block:B:2:0x0000 */
    public ALambdaS36S1100100_18(InfiniSlideLogicComponent infiniSlideLogicComponent, InfiniSlideLogicComponent<C0UA5> infiniSlideLogicComponent2, long j, String str) {
        String str2;
        super(0);
        this.$t = str;
        this.l1 = infiniSlideLogicComponent;
        this.j2 = infiniSlideLogicComponent2;
        this.s0 = str2;
    }
}
