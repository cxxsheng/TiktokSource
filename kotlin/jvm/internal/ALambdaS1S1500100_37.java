package kotlin.jvm.internal;

import X.C1869460ydh;
import X.C1869810yeG;
import X.C1877020ypt;
import X.C1879060ytB;
import X.C1910320zhb;
import X.C425070Ges;
import X.C429900Gmf;
import X.C996070bv0;
import X.C996100bv3;
import android.view.View;
import com.bytedance.creationkit.jni.NPApplyTarget;
import com.bytedance.creationkit.jni.NPFollowShootParam;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.plugin.DitoBtmV2Plugin;
import com.bytedance.locallife.tempo2.TempoView;
import com.bytedance.locallife.tempo2.ViewLoadStatus;
import com.bytedance.locallife.tempo2.pipeline.DefaultPipeLineController;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.template.Status;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.ApplyGenericTemplateActionWithProcess;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor;
import com.ss.ugc.aweme.pixelplastic.AigcSlotParams;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public class ALambdaS1S1500100_37 extends Lambda implements Function0 {
    public final int $t;
    public long j6;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S1500100_37 aLambdaS1S1500100_37) {
        DitoBtmV2Plugin ditoBtmV2Plugin = (DitoBtmV2Plugin) aLambdaS1S1500100_37.l5;
        BaseDitoView baseDitoView = (BaseDitoView) aLambdaS1S1500100_37.l2;
        ditoBtmV2Plugin.getClass();
        if (baseDitoView.getWidth() > 0 && baseDitoView.getHeight() > 0) {
            ((DitoBtmV2Plugin) aLambdaS1S1500100_37.l5).LJIILL((Map) aLambdaS1S1500100_37.l1, aLambdaS1S1500100_37.s0, (C1910320zhb) aLambdaS1S1500100_37.l4);
        } else {
            final BaseDitoView baseDitoView2 = (BaseDitoView) aLambdaS1S1500100_37.l2;
            final DitoBtmV2Plugin ditoBtmV2Plugin2 = (DitoBtmV2Plugin) aLambdaS1S1500100_37.l5;
            final Map map = (Map) aLambdaS1S1500100_37.l1;
            final String str = aLambdaS1S1500100_37.s0;
            final C1910320zhb c1910320zhb = (C1910320zhb) aLambdaS1S1500100_37.l4;
            final long j = aLambdaS1S1500100_37.j6;
            TimonTransmit.android_view_View_post(baseDitoView2, new Runnable() { // from class: X.0zoA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ditoBtmV2Plugin2.LJIILLIIL(baseDitoView2, map, str, c1910320zhb, j);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S1500100_37 aLambdaS1S1500100_37) {
        ((TempoView) aLambdaS1S1500100_37.l5).q.set(true);
        ((TempoView) aLambdaS1S1500100_37.l5).setLoadTag(((C996070bv0) aLambdaS1S1500100_37.l4).LIZ);
        TempoView tempoView = (TempoView) aLambdaS1S1500100_37.l5;
        tempoView.s = null;
        tempoView.c = aLambdaS1S1500100_37.s0;
        tempoView.getLoadedCount().incrementAndGet();
        ((TempoView) aLambdaS1S1500100_37.l5).setViewLoadConfig$tempo2_core_release((C996070bv0) aLambdaS1S1500100_37.l4);
        ((TempoView) aLambdaS1S1500100_37.l5).setStatus(ViewLoadStatus.LOADING);
        ((TempoView) aLambdaS1S1500100_37.l5).z = DefaultPipeLineController.LIZJ(new C1869460ydh(aLambdaS1S1500100_37.s0), aLambdaS1S1500100_37.j6, (TempoView) aLambdaS1S1500100_37.l5, (Map) aLambdaS1S1500100_37.l1, (Map) aLambdaS1S1500100_37.l2, (C996070bv0) aLambdaS1S1500100_37.l4, (C996100bv3) aLambdaS1S1500100_37.l3, new C1869810yeG(new ALambdaS562S0200000_37((TempoView) aLambdaS1S1500100_37.l5, (C996100bv3) aLambdaS1S1500100_37.l3, 78), new ALambdaS562S0200000_37((TempoView) aLambdaS1S1500100_37.l5, (C996100bv3) aLambdaS1S1500100_37.l3, 79)), new ALambdaS974S0100000_37((TempoView) aLambdaS1S1500100_37.l5, 16));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1S1500100_37 aLambdaS1S1500100_37) {
        String template_id;
        C1877020ypt c1877020ypt;
        GenericTemplate genericTemplate;
        C1877020ypt c1877020ypt2;
        CKGenericTemplateModel genericTemplateModel = ((ApplyGenericTemplateActionWithProcess) aLambdaS1S1500100_37.l5).LIZ.LIZIZ.getGenericTemplateModel();
        Status status = null;
        if (genericTemplateModel != null) {
            template_id = genericTemplateModel.getTemplate_id();
        } else {
            template_id = null;
        }
        List<AigcSlotParams> slots = (List) aLambdaS1S1500100_37.l1;
        Intrinsics.checkNotNullParameter(slots, "slots");
        if (template_id != null && template_id.length() != 0) {
            C425070Ges.LIZ.put(template_id, slots);
        }
        TaskStatus task = ((ApplyGenericTemplateActionWithProcess) aLambdaS1S1500100_37.l5).LIZ.LIZIZ.getTask();
        if (task != null) {
            status = task.getStatus();
        }
        if (status == Status.TASK_AIGC_START) {
            ApplyGenericTemplateActionWithProcess applyGenericTemplateActionWithProcess = (ApplyGenericTemplateActionWithProcess) aLambdaS1S1500100_37.l5;
            ThreadExtensionKt.LIZLLL(0L, new ALambdaS70S0200100_37(applyGenericTemplateActionWithProcess.LIZ.LIZIZ, -2L, applyGenericTemplateActionWithProcess, 2));
            C429900Gmf.LIZ(((ApplyGenericTemplateActionWithProcess) aLambdaS1S1500100_37.l5).LIZ.LIZJ.getDraft(), (List) aLambdaS1S1500100_37.l1);
            C1879060ytB c1879060ytB = ((ApplyGenericTemplateActionWithProcess) aLambdaS1S1500100_37.l5).LIZ;
            EditEffectPanelPerfMonitor editEffectPanelPerfMonitor = c1879060ytB.LJ;
            if (editEffectPanelPerfMonitor != null && (genericTemplate = c1879060ytB.LIZIZ) != null && (c1877020ypt2 = editEffectPanelPerfMonitor.LIZJ.get(EditEffectPanelPerfMonitor.LJIIIZ(genericTemplate))) != null) {
                c1877020ypt2.LJJIIZI = true;
            }
            C1879060ytB c1879060ytB2 = ((ApplyGenericTemplateActionWithProcess) aLambdaS1S1500100_37.l5).LIZ;
            EditEffectPanelPerfMonitor editEffectPanelPerfMonitor2 = c1879060ytB2.LJ;
            if (editEffectPanelPerfMonitor2 != null) {
                GenericTemplate genericTemplate2 = c1879060ytB2.LIZIZ;
                long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS1S1500100_37.j6;
                if (genericTemplate2 != null && (c1877020ypt = editEffectPanelPerfMonitor2.LIZJ.get(EditEffectPanelPerfMonitor.LJIIIZ(genericTemplate2))) != null) {
                    c1877020ypt.LJJIIJZLJL = jCurrentTimeMillis;
                }
            }
            ApplyGenericTemplateActionWithProcess.LJFF((ApplyGenericTemplateActionWithProcess) aLambdaS1S1500100_37.l5, (GenericTemplate) aLambdaS1S1500100_37.l3, aLambdaS1S1500100_37.s0, (NPApplyTarget) aLambdaS1S1500100_37.l4, (Ref.ObjectRef) aLambdaS1S1500100_37.l2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0009: IPUT (r7 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS1S1500100_37) (LINE:134414345) kotlin.jvm.internal.ALambdaS1S1500100_37.l3 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS1S1500100_37(ApplyGenericTemplateActionWithProcess applyGenericTemplateActionWithProcess, ApplyGenericTemplateActionWithProcess applyGenericTemplateActionWithProcess2, List<AigcSlotParams> list, long j, GenericTemplate genericTemplate, String str, NPApplyTarget nPApplyTarget, Ref.ObjectRef<ArrayList<NPFollowShootParam>> objectRef) {
        Object obj;
        super(0);
        this.$t = objectRef;
        this.l5 = applyGenericTemplateActionWithProcess;
        this.l1 = applyGenericTemplateActionWithProcess2;
        this.j6 = list;
        this.l3 = obj;
        this.s0 = genericTemplate;
        this.l4 = str;
        this.l2 = nPApplyTarget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1500100_37(View view, DitoBtmV2Plugin ditoBtmV2Plugin, BaseDitoView baseDitoView, Map map, String str, C1910320zhb c1910320zhb, long j, int i) {
        super(0);
        this.$t = i;
        this.l3 = view;
        this.l5 = ditoBtmV2Plugin;
        this.l2 = baseDitoView;
        this.l1 = map;
        this.s0 = str;
        this.l4 = c1910320zhb;
        this.j6 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x000b: IPUT (r8 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS1S1500100_37) (LINE:134545419) kotlin.jvm.internal.ALambdaS1S1500100_37.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS1S1500100_37(TempoView tempoView, TempoView tempoView2, C996070bv0 c996070bv0, String str, long j, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, C996100bv3 c996100bv3) {
        Object obj;
        super(0);
        this.$t = c996100bv3;
        this.l5 = tempoView;
        this.l4 = tempoView2;
        this.s0 = c996070bv0;
        this.j6 = str;
        this.l1 = obj;
        this.l2 = map;
        this.l3 = map2;
    }
}
