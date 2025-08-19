package kotlin.jvm.internal;

import X.C0Z4P;
import X.C2295431EmI;
import X.InterfaceC2295451EmK;
import X.InterfaceC2295461EmL;
import android.os.SystemClock;
import androidx.core.view.NestedScrollingChild;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.ugc.android.cachalot.api.TaskInfo;
import com.ss.ugc.android.cachalot.common.async.controller.IndividualBindConfig;
import com.ss.ugc.android.cachalot.common.async.pipeline.AsyncBindManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes46.dex */
public class ALambdaS2S0601000_49 extends Lambda implements Function0 {
    public final int $t;
    public int i6;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S0601000_49 aLambdaS2S0601000_49) {
        InterfaceC2295461EmL interfaceC2295461EmL;
        long jUptimeMillis = SystemClock.uptimeMillis();
        RecyclerView.ViewHolder viewHolder = null;
        if (!((IndividualBindConfig) aLambdaS2S0601000_49.l2).LJIIIZ && !((AsyncBindManager) aLambdaS2S0601000_49.l5).LJFF.LJJIJLIJ(aLambdaS2S0601000_49.i6)) {
            ((TaskInfo) aLambdaS2S0601000_49.l4).LJIIIZ = "[bindTask] invalid position";
        } else {
            ((TaskInfo) aLambdaS2S0601000_49.l4).LIZJ = Long.valueOf(SystemClock.uptimeMillis());
            ((C2295431EmI) aLambdaS2S0601000_49.l1).LJII.set(true);
            viewHolder = (RecyclerView.ViewHolder) ((Function1) aLambdaS2S0601000_49.l0).invoke(((Function0) aLambdaS2S0601000_49.l3).invoke());
            NestedScrollingChild nestedScrollingChild = ((AsyncBindManager) aLambdaS2S0601000_49.l5).LIZJ;
            if ((nestedScrollingChild instanceof InterfaceC2295461EmL) && (interfaceC2295461EmL = (InterfaceC2295461EmL) nestedScrollingChild) != null) {
                interfaceC2295461EmL.LJII(SystemClock.uptimeMillis() - jUptimeMillis);
                return viewHolder;
            }
        }
        return viewHolder;
    }

    public static final Object invoke$0(ALambdaS2S0601000_49 aLambdaS2S0601000_49) {
        final RecyclerView.ViewHolder viewHolder;
        ((C2295431EmI) aLambdaS2S0601000_49.l0).LJII.set(true);
        ((TaskInfo) aLambdaS2S0601000_49.l4).LIZJ = Long.valueOf(SystemClock.uptimeMillis());
        long jUptimeMillis = SystemClock.uptimeMillis();
        try {
            viewHolder = (RecyclerView.ViewHolder) ((Function0) aLambdaS2S0601000_49.l2).invoke();
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.u.a.cac.com.asy.pip1.AsyncBindManager$doPreBind$preloadTask$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                C0Z4P.LJ(th);
                InterfaceC2295451EmK interfaceC2295451EmK = ((AsyncBindManager) aLambdaS2S0601000_49.l5).LJIIL;
                if (interfaceC2295451EmK != null) {
                    interfaceC2295451EmK.LIZIZ(jUptimeMillis, SystemClock.uptimeMillis() - jUptimeMillis);
                }
                viewHolder = null;
            } finally {
                InterfaceC2295451EmK interfaceC2295451EmK2 = ((AsyncBindManager) aLambdaS2S0601000_49.l5).LJIIL;
                if (interfaceC2295451EmK2 != null) {
                    interfaceC2295451EmK2.LIZIZ(jUptimeMillis, SystemClock.uptimeMillis() - jUptimeMillis);
                }
            }
        }
        if (((IndividualBindConfig) aLambdaS2S0601000_49.l1).getBindNow()) {
            ((Function1) aLambdaS2S0601000_49.l3).invoke(viewHolder);
            return Unit.INSTANCE;
        }
        final AsyncBindManager asyncBindManager = (AsyncBindManager) aLambdaS2S0601000_49.l5;
        final IndividualBindConfig individualBindConfig = (IndividualBindConfig) aLambdaS2S0601000_49.l1;
        final int i = aLambdaS2S0601000_49.i6;
        final TaskInfo taskInfo = (TaskInfo) aLambdaS2S0601000_49.l4;
        final Function1 function1 = (Function1) aLambdaS2S0601000_49.l3;
        MapModeKtxKt.runOnUiThread(asyncBindManager, 0L, new Function0<Unit>() { // from class: com.ss.ugc.android.cachalot.common.async.pipeline.AsyncBindManager$doPreBind$preloadTask$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                if (!individualBindConfig.LJIIIZ && !asyncBindManager.LJFF.LJJIJLIJ(i)) {
                    taskInfo.LJIIIZ = "[bindTask] invalid position";
                } else {
                    function1.invoke(viewHolder);
                }
                return Unit.INSTANCE;
            }
        });
        return asyncBindManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S0601000_49(IndividualBindConfig individualBindConfig, IndividualBindConfig individualBindConfig2, AsyncBindManager<Object> asyncBindManager, int i, TaskInfo taskInfo, C2295431EmI<Object> c2295431EmI, Function1<? super RecyclerView.ViewHolder, ? extends RecyclerView.ViewHolder> function1, Function0<? extends RecyclerView.ViewHolder> function0) {
        super(0);
        this.$t = function0;
        this.l2 = individualBindConfig;
        this.l5 = individualBindConfig2;
        this.i6 = asyncBindManager;
        this.l4 = i;
        this.l1 = taskInfo;
        this.l0 = c2295431EmI;
        this.l3 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S0601000_49(C2295431EmI c2295431EmI, C2295431EmI<Object> c2295431EmI2, TaskInfo taskInfo, Function0<? extends RecyclerView.ViewHolder> function0, AsyncBindManager<Object> asyncBindManager, IndividualBindConfig individualBindConfig, Function1<? super RecyclerView.ViewHolder, Unit> function1, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2295431EmI;
        this.l4 = c2295431EmI2;
        this.l2 = taskInfo;
        this.l5 = function0;
        this.l1 = asyncBindManager;
        this.l3 = individualBindConfig;
        this.i6 = function1;
    }
}
