package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.port.BridgeCallback;
import com.ss.android.ugc.aweme.services.external.ui.BlackAreaDetectResultWrapper;
import com.ss.android.ugc.aweme.services.external.ui.CanvasNewStyleConfig;
import com.ss.android.ugc.aweme.services.external.ui.CanvasNewStyleInputParam;
import com.ss.android.ugc.aweme.tools.external.forward.FowardUtilKt;
import com.ss.android.ugc.aweme.tools.external.forward.VideoSharePresenter;
import com.ss.android.ugc.aweme.tools.external.forward.VideoSharePresenter$prepareVideoInfo$1;
import com.ss.ugc.aweme.EditComposerModel;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.importmodel.Import;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public class ALambdaS4S1300100_12 extends Lambda implements Function1 {
    public final int $t;
    public long j4;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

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

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S1300100_12 aLambdaS4S1300100_12, Object obj) {
        EditorComposer editorComposer;
        Integer numValueOf;
        List instances;
        Map<String, String> mapAppendMobExtra;
        Import r0;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("period", aLambdaS4S1300100_12.s0);
        creativeMobEvent.appendParam("duration", aLambdaS4S1300100_12.j4);
        EditComposerModel editComposerModel = (EditComposerModel) ((Ref.ObjectRef) aLambdaS4S1300100_12.l2).element;
        if ((editComposerModel != null && (r0 = editComposerModel.getImport()) != null && (instances = r0.getContents()) != null) || ((editorComposer = (EditorComposer) ((Ref.ObjectRef) aLambdaS4S1300100_12.l3).element) != null && (instances = editorComposer.getInstances()) != null)) {
            numValueOf = Integer.valueOf(instances.size());
        } else {
            numValueOf = null;
        }
        creativeMobEvent.appendParam("count", numValueOf);
        BridgeCallback bridgeCallback = (BridgeCallback) aLambdaS4S1300100_12.l1;
        if (bridgeCallback != null && (mapAppendMobExtra = bridgeCallback.appendMobExtra()) != null) {
            for (Map.Entry<String, String> entry : mapAppendMobExtra.entrySet()) {
                creativeMobEvent.appendParam(entry.getKey(), entry.getValue());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S1300100_12 aLambdaS4S1300100_12, Object obj) {
        int width;
        CanvasNewStyleConfig canvasNewStyleConfig = (CanvasNewStyleConfig) obj;
        VideoSharePresenter$prepareVideoInfo$1 videoSharePresenter$prepareVideoInfo$1 = (VideoSharePresenter$prepareVideoInfo$1) aLambdaS4S1300100_12.l2;
        Intrinsics.checkNotNull(canvasNewStyleConfig);
        Video video = videoSharePresenter$prepareVideoInfo$1.LIZIZ.LIZIZ.getVideo();
        int height = 0;
        if (video != null) {
            width = video.getWidth();
        } else {
            width = 0;
        }
        canvasNewStyleConfig.setVideoWidth(width);
        Video video2 = videoSharePresenter$prepareVideoInfo$1.LIZIZ.LIZIZ.getVideo();
        if (video2 != null) {
            height = video2.getHeight();
        }
        canvasNewStyleConfig.setVideoHeight(height);
        canvasNewStyleConfig.setCanvasInitScale(0.58f);
        canvasNewStyleConfig.setScaleMagnifyFactor(FowardUtilKt.LJFF());
        canvasNewStyleConfig.setStreamEdit(true);
        ((VideoSharePresenter) aLambdaS4S1300100_12.l3).LIZLLL(new BlackAreaDetectResultWrapper(false, -2.0f, -2.0f, -2.0f, -2.0f, 0, 0), canvasNewStyleConfig, (CanvasNewStyleInputParam) aLambdaS4S1300100_12.l1, aLambdaS4S1300100_12.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S1300100_12(String str, long j, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, BridgeCallback bridgeCallback, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.j4 = j;
        this.l2 = objectRef;
        this.l3 = objectRef2;
        this.l1 = bridgeCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S1300100_12(long j, VideoSharePresenter$prepareVideoInfo$1 videoSharePresenter$prepareVideoInfo$1, VideoSharePresenter videoSharePresenter, CanvasNewStyleInputParam canvasNewStyleInputParam, String str, int i) {
        super(1);
        this.$t = i;
        this.j4 = j;
        this.l2 = videoSharePresenter$prepareVideoInfo$1;
        this.l3 = videoSharePresenter;
        this.l1 = canvasNewStyleInputParam;
        this.s0 = str;
    }
}
