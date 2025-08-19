package kotlin.jvm.internal;

import android.app.Activity;
import android.os.SystemClock;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.helper.SaveLocalExtendedKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.ADVEditorInfiniPackEditorWrapper;
import com.ss.android.ugc.aweme.tools.infini.audioeffect.ui.InfiniAudioEffectViewComponent;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.android.editor.core.api.CommitLevel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes10.dex */
public class ALambdaS60S0200100_17 extends Lambda implements Function0 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS60S0200100_17 aLambdaS60S0200100_17) {
        super/*com.ss.ugc.android.editor.core.api.impl.DefaultEditor*/.LJJJJLL(aLambdaS60S0200100_17.j2, (CommitLevel) aLambdaS60S0200100_17.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS60S0200100_17 aLambdaS60S0200100_17) {
        VideoPublishEditModel videoPublishEditModelMakeCopy = VideoPublishEditModel.makeCopy((VideoPublishEditModel) aLambdaS60S0200100_17.l1);
        ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).publishService();
        videoPublishEditModelMakeCopy.getSaveLocalModel().setSaveLocalType("no_block");
        Activity activity = (Activity) aLambdaS60S0200100_17.l0;
        Intrinsics.checkNotNull(videoPublishEditModelMakeCopy);
        SaveLocalExtendedKt.LJ(2, aLambdaS60S0200100_17.j2, activity, videoPublishEditModelMakeCopy);
        VideoEditPageMobHelper.LJJIJIL((VideoPublishEditModel) aLambdaS60S0200100_17.l1, "slideshow");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS60S0200100_17 aLambdaS60S0200100_17) {
        InfiniAudioEffectViewComponent infiniAudioEffectViewComponent = (InfiniAudioEffectViewComponent) aLambdaS60S0200100_17.l1;
        long j = aLambdaS60S0200100_17.j2;
        infiniAudioEffectViewComponent.getClass();
        CreativeMonitorExperiment.LJII("tool_performance_change_auido_panel_load", new ALambdaS1S1000200_16(SystemClock.elapsedRealtime(), j, "fav", 0));
        List<Effect> second = ((InfiniAudioEffectViewComponent) aLambdaS60S0200100_17.l1).getState().LIZJ.getSecond();
        if (second != null && !second.isEmpty()) {
            ((InfiniAudioEffectViewComponent) aLambdaS60S0200100_17.l1).s0(second, (List) aLambdaS60S0200100_17.l0);
        } else {
            ((InfiniAudioEffectViewComponent) aLambdaS60S0200100_17.l1).setState(new ALambdaS901S0100000_17((List) aLambdaS60S0200100_17.l0, (List<String>) 409));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS60S0200100_17(ADVEditorInfiniPackEditorWrapper aDVEditorInfiniPackEditorWrapper, long j, CommitLevel commitLevel, int i) {
        super(0);
        this.$t = i;
        this.l1 = aDVEditorInfiniPackEditorWrapper;
        this.j2 = j;
        this.l0 = commitLevel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS60S0200100_17(VideoPublishEditModel videoPublishEditModel, Activity activity, long j, int i) {
        super(0);
        this.$t = i;
        this.l1 = videoPublishEditModel;
        this.l0 = activity;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS60S0200100_17) (LINE:67371015) kotlin.jvm.internal.ALambdaS60S0200100_17.l0 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS60S0200100_17(InfiniAudioEffectViewComponent infiniAudioEffectViewComponent, InfiniAudioEffectViewComponent infiniAudioEffectViewComponent2, long j, List<? extends Effect> list) {
        Object obj;
        super(0);
        this.$t = list;
        this.l1 = infiniAudioEffectViewComponent;
        this.j2 = infiniAudioEffectViewComponent2;
        this.l0 = obj;
    }
}
