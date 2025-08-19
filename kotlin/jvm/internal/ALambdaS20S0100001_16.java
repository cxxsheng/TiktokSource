package kotlin.jvm.internal;

import X.C0R63;
import X.C424650GeC;
import X.C681100Qgr;
import X.C694390R5m;
import X.InterfaceC383470Ety;
import X.InterfaceC685630QoA;
import X.InterfaceC690560Qw7;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import bytekn.foundation.logger.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.countdown.CountdownScene;
import com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioComponentV2;
import com.ss.android.ugc.aweme.shortvideo.zoom.RecordZoomComponent;
import com.ss.android.ugc.jingxuan.preview.video.VideoPreviewUIComponent;
import com.ss.android.vesdk.VECameraSettings;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS20S0100001_16 extends Lambda implements Function1 {
    public final int $t;
    public float f1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS20S0100001_16 aLambdaS20S0100001_16, Object obj) {
        InterfaceC383470Ety it = (InterfaceC383470Ety) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((InterfaceC685630QoA) it).zA0(aLambdaS20S0100001_16.f1);
        ((RecordRatioComponentV2) aLambdaS20S0100001_16.l0).getShortVideoContext().E5 = aLambdaS20S0100001_16.f1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS20S0100001_16 aLambdaS20S0100001_16, Object obj) {
        VECameraSettings.Builder it = (VECameraSettings.Builder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update zoom ");
        sb.append(aLambdaS20S0100001_16.f1);
        sb.append(" when switch");
        log.d("aigc_record", StringBuilderCache.release(sb));
        it.setDefaultZoomRatio(aLambdaS20S0100001_16.f1);
        it.setDefaultZoomUsingZoomV2(((C681100Qgr) aLambdaS20S0100001_16.l0).t0().l0().getCameraController().LLLIIL());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS20S0100001_16 aLambdaS20S0100001_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        CountdownScene countdownScene = (CountdownScene) aLambdaS20S0100001_16.l0;
        Activity activity = countdownScene.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        ShortVideoContext shortVideoContext = ((C694390R5m) C0R63.LIZLLL(countdownScene, (FragmentActivity) activity, null).get(C694390R5m.class)).a;
        creativeMobEvent.appendParam("content_type", UGCMonitor.TYPE_VIDEO);
        creativeMobEvent.appendParam("shoot_way", shortVideoContext.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", shortVideoContext.F);
        creativeMobEvent.appendParam("shoot_duration", Float.valueOf(aLambdaS20S0100001_16.f1));
        creativeMobEvent.appendParam("enter_from", "video_shoot_page");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS20S0100001_16 aLambdaS20S0100001_16, Object obj) {
        Integer numValueOf;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        InterfaceC690560Qw7 interfaceC690560Qw7S0 = ((RecordZoomComponent) aLambdaS20S0100001_16.l0).s0();
        if (interfaceC690560Qw7S0 != null) {
            numValueOf = Integer.valueOf(interfaceC690560Qw7S0.getCameraFacing());
        } else {
            numValueOf = null;
        }
        creativeMobEvent.appendParam("camera_direction", C424650GeC.LIZ(numValueOf));
        creativeMobEvent.appendParam("shoot_way", ((ShortVideoContext) ((RecordZoomComponent) aLambdaS20S0100001_16.l0).b.LJII(null, ShortVideoContext.class)).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("to_status", String.valueOf(aLambdaS20S0100001_16.f1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS20S0100001_16 aLambdaS20S0100001_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((VideoPreviewUIComponent) aLambdaS20S0100001_16.l0).c.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((VideoPreviewUIComponent) aLambdaS20S0100001_16.l0).c.getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_source", ((VideoPreviewUIComponent) aLambdaS20S0100001_16.l0).c.getEditReportModel().getContentSource());
        creativeMobEvent.appendParam("source_duration", String.valueOf(((VideoPreviewUIComponent) aLambdaS20S0100001_16.l0).g));
        creativeMobEvent.appendParam("speed_mode", String.valueOf(aLambdaS20S0100001_16.f1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S0100001_16(VideoPreviewUIComponent videoPreviewUIComponent, float f, int i) {
        super(1);
        this.$t = i;
        this.l0 = videoPreviewUIComponent;
        this.f1 = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S0100001_16(CountdownScene countdownScene, float f, int i) {
        super(1);
        this.$t = i;
        this.l0 = countdownScene;
        this.f1 = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S0100001_16(RecordZoomComponent recordZoomComponent, float f, int i) {
        super(1);
        this.$t = i;
        this.l0 = recordZoomComponent;
        this.f1 = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S0100001_16(float f, RecordRatioComponentV2 recordRatioComponentV2, int i) {
        super(1);
        this.$t = i;
        this.f1 = f;
        this.l0 = recordRatioComponentV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S0100001_16(float f, C681100Qgr c681100Qgr, int i) {
        super(1);
        this.$t = i;
        this.f1 = f;
        this.l0 = c681100Qgr;
    }
}
