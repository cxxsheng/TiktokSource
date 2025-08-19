package kotlin.jvm.internal;

import X.C1869320ydT;
import X.C1869920yeR;
import X.InterfaceC1869510ydm;
import android.content.Context;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateCreateResult;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.arch.slice.render.api.ISliceRenderConfig;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.xelements.ectaggroup.SlcECTagGroupLayoutBuilder;
import com.bytedance.android.ecom.arch.slice.render.event.SlcEventHelper;
import com.bytedance.android.ecom.arch.slice.render.event.monitor.SlcMonitorEvent;
import com.bytedance.android.ecom.arch.slice.render.event.performance.SlcRenderErrorEvent;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.locallife.tempo2.node.ProtoNode;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.importpipeline.ImportPipelineFactory;
import com.ss.android.ugc.aweme.album.importpipeline.pipelines.MixContentPipeline;
import com.ss.bytedance.ies.videoclip.api.export.ExportCallbackHandlerProxy;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes32.dex */
public class ALambdaS164S1200000_37 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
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
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS164S1200000_37 aLambdaS164S1200000_37) {
        ExportCallbackHandlerProxy exportCallbackHandlerProxy = (ExportCallbackHandlerProxy) aLambdaS164S1200000_37.l1;
        if (exportCallbackHandlerProxy != null) {
            exportCallbackHandlerProxy.onFailed(0, aLambdaS164S1200000_37.s0, (BPEAException) aLambdaS164S1200000_37.l2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS164S1200000_37 aLambdaS164S1200000_37) {
        String str = aLambdaS164S1200000_37.s0;
        Context context = (Context) aLambdaS164S1200000_37.l1;
        ImportPipelineFactory importPipelineFactory = (ImportPipelineFactory) aLambdaS164S1200000_37.l2;
        return new MixContentPipeline(str, context, importPipelineFactory.LIZ, importPipelineFactory.LIZIZ, importPipelineFactory.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS164S1200000_37 aLambdaS164S1200000_37) {
        SlcEventHelper slcEventHelper = SlcEventHelper.INSTANCE;
        new SlcMonitorEvent(slcEventHelper.buildCommonCategory((SlcTemplateContext) aLambdaS164S1200000_37.l2), "bind", "no_action_handler", null, null, slcEventHelper.buildCommonExtraLog((SlcTemplateContext) aLambdaS164S1200000_37.l2), null, aLambdaS164S1200000_37.s0, (Throwable) aLambdaS164S1200000_37.l1, null, null, 1624, null).report();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS164S1200000_37 aLambdaS164S1200000_37) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((C1869320ydT) aLambdaS164S1200000_37.l1).LJIIJJI);
        sb.append(":has been cancelled,task:");
        sb.append((InterfaceC1869510ydm) aLambdaS164S1200000_37.l2);
        sb.append(",isPreload:");
        if (((C1869320ydT) aLambdaS164S1200000_37.l1).LJIIL != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(",checkPoint:");
        sb.append(aLambdaS164S1200000_37.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS164S1200000_37 aLambdaS164S1200000_37) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("componentNode,id:");
        sb.append(((ProtoNode) aLambdaS164S1200000_37.l1).getId());
        sb.append(",suffix:");
        sb.append((C1869920yeR) aLambdaS164S1200000_37.l2);
        sb.append(",componentName:");
        sb.append(aLambdaS164S1200000_37.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS164S1200000_37 aLambdaS164S1200000_37) {
        long j;
        int i;
        SlcRenderErrorEvent slcRenderErrorEvent = new SlcRenderErrorEvent();
        slcRenderErrorEvent.setErrorCode("create_ectag_view");
        slcRenderErrorEvent.setErrorMsg(aLambdaS164S1200000_37.s0);
        SlcTemplateCreateResult slcTemplateCreateResult = (SlcTemplateCreateResult) aLambdaS164S1200000_37.l1;
        if (slcTemplateCreateResult != null) {
            j = slcTemplateCreateResult.LIZLLL;
        } else {
            j = 0;
        }
        slcRenderErrorEvent.setGeckoVersion(j);
        SlcTemplateCreateResult slcTemplateCreateResult2 = (SlcTemplateCreateResult) aLambdaS164S1200000_37.l1;
        if (slcTemplateCreateResult2 != null) {
            i = slcTemplateCreateResult2.LJ;
        } else {
            i = 0;
        }
        slcRenderErrorEvent.setGeckoErrorCode(i);
        Map<String, ? extends Object> mapBuildParam = slcRenderErrorEvent.buildParam((SlcTemplateContext) aLambdaS164S1200000_37.l2);
        ISliceRenderConfig config = SliceRender.INSTANCE.getConfig();
        if (config != null) {
            config.logEvent("slice_render_error", mapBuildParam);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS164S1200000_37 aLambdaS164S1200000_37) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SlcECTagGroupLayoutBuilder#");
        sb.append(aLambdaS164S1200000_37.s0);
        sb.append(",ECTagGroup has wrong number of children,wantChildCount:");
        sb.append(((Ref.IntRef) aLambdaS164S1200000_37.l1).element);
        sb.append(",childCount:");
        sb.append(((SlcECTagGroupLayoutBuilder) aLambdaS164S1200000_37.l2).LJJIIJZLJL);
        sb.append(".childCount,yogaNodeListSize:");
        sb.append(((SlcECTagGroupLayoutBuilder) aLambdaS164S1200000_37.l2).LJIJJ.size());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS164S1200000_37(String str, Context context, ImportPipelineFactory importPipelineFactory, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = context;
        this.l2 = importPipelineFactory;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS164S1200000_37(ProtoNode protoNode, C1869920yeR c1869920yeR, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = protoNode;
        this.l2 = c1869920yeR;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS164S1200000_37(SlcECTagGroupLayoutBuilder slcECTagGroupLayoutBuilder, String str, Ref.IntRef intRef, int i) {
        super(0);
        this.$t = i;
        this.l2 = slcECTagGroupLayoutBuilder;
        this.s0 = str;
        this.l1 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS164S1200000_37(ExportCallbackHandlerProxy exportCallbackHandlerProxy, String str, BPEAException bPEAException, int i) {
        super(0);
        this.$t = i;
        this.l1 = exportCallbackHandlerProxy;
        this.s0 = str;
        this.l2 = bPEAException;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS164S1200000_37(SlcTemplateContext slcTemplateContext, String str, Throwable th, int i) {
        super(0);
        this.$t = i;
        this.l2 = slcTemplateContext;
        this.s0 = str;
        this.l1 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS164S1200000_37(String str, SlcTemplateCreateResult slcTemplateCreateResult, SlcTemplateContext slcTemplateContext, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = slcTemplateCreateResult;
        this.l2 = slcTemplateContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS164S1200000_37(C1869320ydT c1869320ydT, InterfaceC1869510ydm interfaceC1869510ydm, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1869320ydT;
        this.l2 = interfaceC1869510ydm;
        this.s0 = str;
    }
}
