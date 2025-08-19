package kotlin.jvm.internal;

import X.C1383010lz6;
import X.C1400980mS5;
import X.C430810Go8;
import X.C963800b4x;
import X.InterfaceC1400940mS1;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.closefriends.doublecamera.component.ComposeImagesView;
import com.ss.android.ugc.aweme.closefriends.doublecamera.controller.DoubleCameraController;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.tools.beauty.service.impl.RecordBeautyBuriedManager;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes24.dex */
public class ALambdaS44S2100000_29 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS44S2100000_29 aLambdaS44S2100000_29, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", aLambdaS44S2100000_29.s1);
        creativeMobEvent.appendParam("action_type", aLambdaS44S2100000_29.s0);
        creativeMobEvent.appendParam("typo_word", ((C1383010lz6) aLambdaS44S2100000_29.l2).LIZ);
        creativeMobEvent.appendParam("cue_word", ((C1383010lz6) aLambdaS44S2100000_29.l2).LIZIZ);
        creativeMobEvent.appendParam("page", "publish");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS44S2100000_29 aLambdaS44S2100000_29, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = C430810Go8.LIZ(((RecordBeautyBuriedManager) aLambdaS44S2100000_29.l2).LIZ);
        eventMapBuilderLIZ.appendParam("event_type", aLambdaS44S2100000_29.s0);
        eventMapBuilderLIZ.appendParam("tab_name", aLambdaS44S2100000_29.s1);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS44S2100000_29 aLambdaS44S2100000_29, Object obj) {
        String str;
        int iIntValue = ((Number) obj).intValue();
        Map<String, C963800b4x> map = DoubleCameraController.LIZIZ;
        C963800b4x c963800b4xLIZJ = DoubleCameraController.LIZJ(aLambdaS44S2100000_29.s0, aLambdaS44S2100000_29.s1);
        int iLIZ = C1400980mS5.LIZ(c963800b4xLIZJ);
        c963800b4xLIZJ.LIZ = Integer.valueOf(iIntValue);
        DoubleCameraController.LIZLLL(aLambdaS44S2100000_29.s0, aLambdaS44S2100000_29.s1, c963800b4xLIZJ);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("from_mode", iLIZ);
        eventMapBuilderNewBuilder.appendParam("enter_from", C1400980mS5.LIZIZ(aLambdaS44S2100000_29.s1));
        eventMapBuilderNewBuilder.appendParam("to_mode", C1400980mS5.LIZ(c963800b4xLIZJ));
        if (((InterfaceC1400940mS1) aLambdaS44S2100000_29.l2) instanceof ComposeImagesView) {
            str = UGCMonitor.TYPE_PHOTO;
        } else {
            str = UGCMonitor.TYPE_VIDEO;
        }
        eventMapBuilderNewBuilder.appendParam("moment_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("change_multi_camera_mode", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.doublecamera.controller.DoubleCameraController", "com.ss.android.ugc.aweme.closefriends.doublecamera.controller.DoubleCameraController$initComposeView$3$5", "invoke", "(I)V", "0");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S2100000_29(String str, String str2, InterfaceC1400940mS1 interfaceC1400940mS1, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = interfaceC1400940mS1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S2100000_29(RecordBeautyBuriedManager recordBeautyBuriedManager, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = recordBeautyBuriedManager;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S2100000_29(String str, String str2, C1383010lz6 c1383010lz6, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = c1383010lz6;
    }
}
