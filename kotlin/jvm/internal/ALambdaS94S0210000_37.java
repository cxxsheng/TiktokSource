package kotlin.jvm.internal;

import X.C1869920yeR;
import X.C1896230zKs;
import X.C1ICT;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.event.SlcEventHelper;
import com.bytedance.android.ecom.arch.slice.render.event.monitor.SlcMonitorEvent;
import com.bytedance.android.ecom.arch.slice.render.event.performance.SlcRenderErrorEvent;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.plugin.VirtualRefreshPageTask;
import com.bytedance.locallife.tempo2.node.ProtoIfNode;
import com.bytedance.locallife.tempo2.node.ProtoNode;
import com.bytedance.locallife.tempo2.view.TempoScroll;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes32.dex */
public class ALambdaS94S0210000_37 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS94S0210000_37 aLambdaS94S0210000_37) {
        VirtualRefreshPageTask virtualRefreshPageTask = (VirtualRefreshPageTask) aLambdaS94S0210000_37.l1;
        DitoFragment ditoFragment = (DitoFragment) aLambdaS94S0210000_37.l0;
        virtualRefreshPageTask.j = ditoFragment;
        C1ICT c1ict = virtualRefreshPageTask.c;
        if (c1ict != null) {
            c1ict.fN(ditoFragment, aLambdaS94S0210000_37.z2);
        }
        ((DitoFragment) aLambdaS94S0210000_37.l0).OV().LJJIJIIJI().observe((DitoFragment) aLambdaS94S0210000_37.l0, (VirtualRefreshPageTask) aLambdaS94S0210000_37.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS94S0210000_37 aLambdaS94S0210000_37) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("result:");
        sb.append(aLambdaS94S0210000_37.z2);
        sb.append(",lastTouchEvent:");
        sb.append(((TempoScroll) aLambdaS94S0210000_37.l1).LJIL);
        sb.append(",duration:");
        sb.append(((Ref.ObjectRef) aLambdaS94S0210000_37.l0).element);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS94S0210000_37 aLambdaS94S0210000_37) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ifResult:");
        sb.append(aLambdaS94S0210000_37.z2);
        sb.append(",id:");
        sb.append(((ProtoNode) aLambdaS94S0210000_37.l0).getId());
        sb.append(",suffix:");
        sb.append((C1869920yeR) aLambdaS94S0210000_37.l1);
        sb.append(",condition:");
        sb.append(((ProtoIfNode) ((ProtoNode) aLambdaS94S0210000_37.l0)).getConditionStr());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS94S0210000_37 aLambdaS94S0210000_37) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindData error: ");
        sb.append((Throwable) aLambdaS94S0210000_37.l0);
        String strRelease = StringBuilderCache.release(sb);
        SlcRenderErrorEvent slcRenderErrorEvent = new SlcRenderErrorEvent();
        slcRenderErrorEvent.setErrorCode("bind_data");
        slcRenderErrorEvent.setErrorMsg(strRelease);
        slcRenderErrorEvent.setBackground(aLambdaS94S0210000_37.z2);
        ((SlcTemplateContext) aLambdaS94S0210000_37.l1).getRenderContext().logEventSync$slice_render_release("slice_render_error", slcRenderErrorEvent.buildParam((SlcTemplateContext) aLambdaS94S0210000_37.l1));
        C1896230zKs.LIZ(new C1896230zKs("CUSTOM_ERROR", "bind_data", strRelease, null, null, null, 56), (SlcTemplateContext) aLambdaS94S0210000_37.l1, (Throwable) aLambdaS94S0210000_37.l0, false, 4);
        SlcEventHelper slcEventHelper = SlcEventHelper.INSTANCE;
        new SlcMonitorEvent(slcEventHelper.buildCommonCategory((SlcTemplateContext) aLambdaS94S0210000_37.l1), "bind", "bind_data", null, null, slcEventHelper.buildCommonExtraLog((SlcTemplateContext) aLambdaS94S0210000_37.l1), null, strRelease, (Throwable) aLambdaS94S0210000_37.l0, null, null, 1624, null).report();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0210000_37(VirtualRefreshPageTask virtualRefreshPageTask, DitoFragment ditoFragment, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l1 = virtualRefreshPageTask;
        this.l0 = ditoFragment;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0210000_37(SlcTemplateContext slcTemplateContext, Throwable th, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l1 = slcTemplateContext;
        this.l0 = th;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS94S0210000_37(boolean z, boolean z2, TempoScroll tempoScroll, Ref.ObjectRef<Long> objectRef) {
        super(0);
        this.$t = objectRef;
        this.z2 = z;
        this.l1 = z2;
        this.l0 = tempoScroll;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0210000_37(boolean z, ProtoNode protoNode, C1869920yeR c1869920yeR, int i) {
        super(0);
        this.$t = i;
        this.z2 = z;
        this.l0 = protoNode;
        this.l1 = c1869920yeR;
    }
}
