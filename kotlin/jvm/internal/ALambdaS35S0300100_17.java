package kotlin.jvm.internal;

import X.C1G59;
import X.C764390Tru;
import X.InterfaceC741680SwN;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.audioeffect.ui.InfiniAudioEffectViewComponent;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewComponent;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes10.dex */
public class ALambdaS35S0300100_17 extends Lambda implements Function0 {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS35S0300100_17 aLambdaS35S0300100_17) {
        InfiniAudioEffectViewComponent infiniAudioEffectViewComponent = (InfiniAudioEffectViewComponent) aLambdaS35S0300100_17.l2;
        long j = aLambdaS35S0300100_17.j3;
        infiniAudioEffectViewComponent.getClass();
        CreativeMonitorExperiment.LJII("tool_performance_change_auido_panel_load", new ALambdaS1S1000200_16(SystemClock.elapsedRealtime(), j, "list", 0));
        InfiniAudioEffectViewComponent infiniAudioEffectViewComponent2 = (InfiniAudioEffectViewComponent) aLambdaS35S0300100_17.l2;
        infiniAudioEffectViewComponent2.s0((List) aLambdaS35S0300100_17.l0, infiniAudioEffectViewComponent2.getState().LIZLLL);
        ((InfiniAudioEffectViewComponent) aLambdaS35S0300100_17.l2).setState(AFLambdaS373S0000000_17.get$arr$(136));
        ((InfiniAudioEffectViewComponent) aLambdaS35S0300100_17.l2).setState(AFLambdaS373S0000000_17.get$arr$(137));
        ((InfiniAudioEffectViewComponent) aLambdaS35S0300100_17.l2).setState(new ALambdaS490S0200000_17((List) aLambdaS35S0300100_17.l1, (List<? extends EffectCategoryResponse>) aLambdaS35S0300100_17.l0, (List<? extends Effect>) 141));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS35S0300100_17 aLambdaS35S0300100_17) {
        Object objCreateFailure;
        float fFloatValue;
        try {
            objCreateFailure = Float.valueOf(((INLEPlayer) aLambdaS35S0300100_17.l1).getDuration() / 1000);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.co.wi.InfiniWindowsPreviewComponent$onSeekTimeDone$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Float f = (Float) objCreateFailure;
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        C1G59.LJIILIIL(ToolsLogBusiness.InfiniFramework.LIZIZ, "Preview seekTime duration: " + fFloatValue);
        if (fFloatValue > 0.0f) {
            ((InfiniWindowsPreviewComponent) aLambdaS35S0300100_17.l2).f13235X.postValue(new C764390Tru(((InfiniWindowsPreviewComponent) aLambdaS35S0300100_17.l2).vd0().LJJIJLIJ().indexOf((InterfaceC741680SwN) aLambdaS35S0300100_17.l0), ((InterfaceC741680SwN) aLambdaS35S0300100_17.l0).getMode(), aLambdaS35S0300100_17.j3 / 1000, fFloatValue, "onSeek"));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS35S0300100_17) (LINE:84017159) kotlin.jvm.internal.ALambdaS35S0300100_17.l0 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS35S0300100_17(InfiniAudioEffectViewComponent infiniAudioEffectViewComponent, InfiniAudioEffectViewComponent infiniAudioEffectViewComponent2, long j, List<? extends Effect> list, List<? extends EffectCategoryResponse> list2) {
        Object obj;
        super(0);
        this.$t = list2;
        this.l2 = infiniAudioEffectViewComponent;
        this.j3 = infiniAudioEffectViewComponent2;
        this.l0 = obj;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0300100_17(InfiniWindowsPreviewComponent infiniWindowsPreviewComponent, InterfaceC741680SwN interfaceC741680SwN, long j, INLEPlayer iNLEPlayer, int i) {
        super(0);
        this.$t = i;
        this.l2 = infiniWindowsPreviewComponent;
        this.l0 = interfaceC741680SwN;
        this.j3 = j;
        this.l1 = iNLEPlayer;
    }
}
