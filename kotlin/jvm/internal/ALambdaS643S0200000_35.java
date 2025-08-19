package kotlin.jvm.internal;

import X.C1797010wkq;
import X.C424230GdW;
import X.InterfaceC1797070wkw;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.gamora.recorder.inspire.InspireVideoCoverController;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class ALambdaS643S0200000_35 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS643S0200000_35(InspireVideoCoverController inspireVideoCoverController, C1797010wkq c1797010wkq, int i) {
        super(3);
        this.$t = i;
        this.l1 = inspireVideoCoverController;
        this.l0 = c1797010wkq;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS643S0200000_35 aLambdaS643S0200000_35, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        C424230GdW c424230GdW = (C424230GdW) obj2;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj3;
        InterfaceC1797070wkw interfaceC1797070wkw = ((InspireVideoCoverController) aLambdaS643S0200000_35.l1).LJ;
        if (interfaceC1797070wkw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPlayListener");
            interfaceC1797070wkw = null;
        }
        interfaceC1797070wkw.LJ(iIntValue, c424230GdW);
        ((InspireVideoCoverController) aLambdaS643S0200000_35.l1).LJFF = iIntValue;
        ((InspireVideoCoverController) aLambdaS643S0200000_35.l1).LJI = ((C1797010wkq) aLambdaS643S0200000_35.l0).LIZ;
        CreativeMonitorExperiment.LJII("inspire_tab_video_cover_play_success", new ALambdaS258S0300000_35(eventMapBuilder, (InspireVideoCoverController) aLambdaS643S0200000_35.l1, (C1797010wkq) aLambdaS643S0200000_35.l0, 13));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS643S0200000_35 aLambdaS643S0200000_35, Object obj, Object obj2, Object obj3) {
        final int iIntValue = ((Number) obj).intValue();
        final String errMsg = (String) obj2;
        final EventMapBuilder eventMapBuilder = (EventMapBuilder) obj3;
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        InterfaceC1797070wkw interfaceC1797070wkw = ((InspireVideoCoverController) aLambdaS643S0200000_35.l1).LJ;
        if (interfaceC1797070wkw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPlayListener");
            interfaceC1797070wkw = null;
        }
        C1797010wkq c1797010wkq = (C1797010wkq) aLambdaS643S0200000_35.l0;
        interfaceC1797070wkw.LIZ(c1797010wkq.LIZLLL, c1797010wkq.LIZJ);
        ((InspireVideoCoverController) aLambdaS643S0200000_35.l1).LJ(0, ((C1797010wkq) aLambdaS643S0200000_35.l0).LIZ);
        final InspireVideoCoverController inspireVideoCoverController = (InspireVideoCoverController) aLambdaS643S0200000_35.l1;
        final C1797010wkq c1797010wkq2 = (C1797010wkq) aLambdaS643S0200000_35.l0;
        CreativeMonitorExperiment.LJII("inspire_tab_video_cover_play_error", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.recorder.inspire.InspireVideoCoverController$videoEngineCallback$1$4$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder2) {
                EventMapBuilder creativeMobEvent = eventMapBuilder2;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                EventMapBuilder eventMapBuilderNewBuilder = eventMapBuilder;
                if (eventMapBuilderNewBuilder == null) {
                    eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                }
                InspireVideoCoverController inspireVideoCoverController2 = inspireVideoCoverController;
                Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                C1797010wkq c1797010wkq3 = c1797010wkq2;
                inspireVideoCoverController2.getClass();
                InspireVideoCoverController.LIZ(eventMapBuilderNewBuilder, c1797010wkq3);
                creativeMobEvent.appendParam(eventMapBuilderNewBuilder.builder());
                creativeMobEvent.appendParam("error_code", iIntValue);
                creativeMobEvent.appendParam("error_msg", errMsg);
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }
}
