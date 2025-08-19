package kotlin.jvm.internal;

import com.bytedance.android.ecom.arch.slice.render.util.accessibility.SlcA11yDelegate;
import com.bytedance.locallife.dito.common.view.DitoLoadMoreModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniMusicBeatManager;
import com.ss.bytedance.ies.videoclip.api.export.ExportCallbackHandlerProxy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes32.dex */
public class ALambdaS181S0101000_37 extends Lambda implements Function0 {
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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS181S0101000_37 aLambdaS181S0101000_37) {
        ((ExportCallbackHandlerProxy) aLambdaS181S0101000_37.l0).onProgress(aLambdaS181S0101000_37.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS181S0101000_37 aLambdaS181S0101000_37) {
        ((InfiniMusicBeatManager) aLambdaS181S0101000_37.l0).LJIIJJI = aLambdaS181S0101000_37.i1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS181S0101000_37 aLambdaS181S0101000_37) {
        ((DitoLoadMoreModel) aLambdaS181S0101000_37.l0).LJIIIZ.setValue(Integer.valueOf(aLambdaS181S0101000_37.i1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS181S0101000_37 aLambdaS181S0101000_37) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createNodeForHost: Views cannot have both real and virtual children,realNodeCount:");
        sb.append(aLambdaS181S0101000_37.i1);
        sb.append(",virtualViews.size:");
        sb.append(((SlcA11yDelegate) aLambdaS181S0101000_37.l0).b.size());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS181S0101000_37 aLambdaS181S0101000_37) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createNodeForChild: check virtualViewId failed,virtualViewId:");
        sb.append(aLambdaS181S0101000_37.i1);
        sb.append(",biz:");
        sb.append(((SlcA11yDelegate) aLambdaS181S0101000_37.l0).i.getTemplateContext().getRenderContext().getBiz());
        sb.append(",template_name:");
        sb.append(((SlcA11yDelegate) aLambdaS181S0101000_37.l0).i.getTemplateContext().getTemplateName());
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS181S0101000_37(DitoLoadMoreModel ditoLoadMoreModel, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = ditoLoadMoreModel;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS181S0101000_37(ExportCallbackHandlerProxy exportCallbackHandlerProxy, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = exportCallbackHandlerProxy;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS181S0101000_37(SlcA11yDelegate slcA11yDelegate, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = slcA11yDelegate;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS181S0101000_37(InfiniMusicBeatManager infiniMusicBeatManager, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = infiniMusicBeatManager;
        this.i1 = i;
    }
}
