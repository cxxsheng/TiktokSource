package kotlin.jvm.internal;

import X.C1807640x1z;
import X.C1807830x2I;
import X.C1807840x2J;
import X.InterfaceC1807680x23;
import X.InterfaceC1807920x2R;
import X.InterfaceC491440J8x;
import android.app.Activity;
import com.bytedance.bdp.app.miniapp.se.video.BdpVideoProcessService;
import com.bytedance.bdp.app.miniapp.se.video.HostNotLoginError;
import com.bytedance.bdp.app.miniapp.se.video.VideoProcessError;
import com.bytedance.bdp.app.miniapp.se.video.VideoProcessInternalError;
import com.bytedance.bdp.app.miniapp.se.video.mount.model.VideoMountInfo;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.VideoPublishCallbackData;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.VideoPublishInfo;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.minigame.merge.miniapp.business.media.VideoServiceImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class ALambdaS181S0400000_35 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS181S0400000_35 aLambdaS181S0400000_35, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        BdpVideoProcessService bdpVideoProcessService = (BdpVideoProcessService) BdpManager.getInst().getService(BdpVideoProcessService.class);
        BdpAppContext bdpAppContext = ((C1807830x2I) aLambdaS181S0400000_35.l3).LIZ;
        Activity activity = (Activity) aLambdaS181S0400000_35.l0;
        VideoMountInfo videoMountInfo = (VideoMountInfo) aLambdaS181S0400000_35.l2;
        final InterfaceC1807920x2R interfaceC1807920x2R = (InterfaceC1807920x2R) aLambdaS181S0400000_35.l1;
        bdpVideoProcessService.videoMount(bdpAppContext, activity, videoMountInfo, new InterfaceC491440J8x() { // from class: X.0x2Q
            @Override // X.InterfaceC491440J8x
            public final void onCancel() {
                interfaceC1807920x2R.onCancel();
            }

            @Override // X.InterfaceC491440J8x
            public final void onSuccess() {
                interfaceC1807920x2R.onSuccess();
            }

            @Override // X.InterfaceC491440J8x
            public final void LIZ(VideoProcessInternalError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                interfaceC1807920x2R.LIZ(error);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS181S0400000_35 aLambdaS181S0400000_35, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        C1807840x2J c1807840x2J = (C1807840x2J) aLambdaS181S0400000_35.l3;
        Activity activity = (Activity) aLambdaS181S0400000_35.l0;
        VideoPublishInfo videoPublishInfo = (VideoPublishInfo) aLambdaS181S0400000_35.l2;
        InterfaceC1807920x2R interfaceC1807920x2R = (InterfaceC1807920x2R) aLambdaS181S0400000_35.l1;
        c1807840x2J.getClass();
        return Chain.Companion.create().map(new ALambdaS587S0200000_11(c1807840x2J, activity, 83)).join(new ALambdaS181S0400000_35(c1807840x2J, (C1807840x2J) activity, (Activity) videoPublishInfo, (VideoPublishInfo) interfaceC1807920x2R, (InterfaceC1807920x2R<VideoPublishCallbackData>) 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS181S0400000_35 aLambdaS181S0400000_35, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        BdpVideoProcessService bdpVideoProcessService = (BdpVideoProcessService) BdpManager.getInst().getService(BdpVideoProcessService.class);
        BdpAppContext bdpAppContext = ((C1807640x1z) aLambdaS181S0400000_35.l3).LIZ;
        Activity activity = (Activity) aLambdaS181S0400000_35.l0;
        VideoPublishInfo videoPublishInfo = (VideoPublishInfo) aLambdaS181S0400000_35.l2;
        final InterfaceC1807920x2R interfaceC1807920x2R = (InterfaceC1807920x2R) aLambdaS181S0400000_35.l1;
        bdpVideoProcessService.videoCutSame(bdpAppContext, activity, videoPublishInfo, new InterfaceC1807680x23() { // from class: X.0x2N
            @Override // X.InterfaceC1807680x23
            public final void onCancel() {
                interfaceC1807920x2R.onCancel();
            }

            @Override // X.InterfaceC1807680x23
            public final void onSuccess() {
                interfaceC1807920x2R.onSuccess();
            }

            @Override // X.InterfaceC1807680x23
            public final void LIZ(VideoProcessError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                interfaceC1807920x2R.LIZ(error);
            }

            @Override // X.InterfaceC1807680x23
            public final void LIZIZ(VideoPublishCallbackData result) {
                Intrinsics.checkNotNullParameter(result, "result");
                interfaceC1807920x2R.onSuccess(result);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS181S0400000_35 aLambdaS181S0400000_35, Object obj, Object obj2) {
        VideoServiceImpl.VideoPreloadTask.State state = (VideoServiceImpl.VideoPreloadTask.State) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        BdpPool.postMain(new ALambdaS15S0600000_35(state, (VideoServiceImpl.VideoPreloadTask.State) aLambdaS181S0400000_35.l1, (Function1<? super Integer, Unit>) aLambdaS181S0400000_35.l2, (VideoServiceImpl.VideoPreloadTask) aLambdaS181S0400000_35.l3, (VideoServiceImpl) aLambdaS181S0400000_35.l0, (Function2<? super Integer, ? super Exception, Unit>) obj2, (Exception) 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS181S0400000_35 aLambdaS181S0400000_35, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (zBooleanValue) {
            C1807840x2J c1807840x2J = (C1807840x2J) aLambdaS181S0400000_35.l3;
            Activity activity = (Activity) aLambdaS181S0400000_35.l0;
            VideoPublishInfo videoPublishInfo = (VideoPublishInfo) aLambdaS181S0400000_35.l2;
            InterfaceC1807920x2R interfaceC1807920x2R = (InterfaceC1807920x2R) aLambdaS181S0400000_35.l1;
            c1807840x2J.getClass();
            return Chain.Companion.create().join(new ALambdaS350S0300000_35(c1807840x2J, activity, videoPublishInfo, 3)).map(new ALambdaS972S0100000_35(interfaceC1807920x2R, (InterfaceC1807920x2R<VideoPublishCallbackData>) 9));
        }
        ((InterfaceC1807920x2R) aLambdaS181S0400000_35.l1).LIZ(new HostNotLoginError());
        return Chain.Companion.simple(Unit.INSTANCE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS181S0400000_35(C1807640x1z c1807640x1z, C1807640x1z c1807640x1z2, Activity activity, VideoPublishInfo videoPublishInfo, InterfaceC1807920x2R<VideoPublishCallbackData> interfaceC1807920x2R) {
        super(2);
        this.$t = interfaceC1807920x2R;
        this.l3 = c1807640x1z;
        this.l0 = c1807640x1z2;
        this.l2 = activity;
        this.l1 = videoPublishInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS181S0400000_35(C1807840x2J c1807840x2J, C1807840x2J c1807840x2J2, Activity activity, VideoPublishInfo videoPublishInfo, InterfaceC1807920x2R<VideoPublishCallbackData> interfaceC1807920x2R) {
        super(2);
        this.$t = interfaceC1807920x2R;
        this.l3 = c1807840x2J;
        this.l0 = c1807840x2J2;
        this.l2 = activity;
        this.l1 = videoPublishInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS181S0400000_35(Function1 function1, Function1<? super Integer, Unit> function12, VideoServiceImpl.VideoPreloadTask videoPreloadTask, VideoServiceImpl videoServiceImpl, Function2<? super Integer, ? super Exception, Unit> function2) {
        super(2);
        this.$t = function2;
        this.l1 = function1;
        this.l2 = function12;
        this.l3 = videoPreloadTask;
        this.l0 = videoServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS181S0400000_35(C1807830x2I c1807830x2I, C1807830x2I c1807830x2I2, Activity activity, VideoMountInfo videoMountInfo, InterfaceC1807920x2R<Unit> interfaceC1807920x2R) {
        super(2);
        this.$t = interfaceC1807920x2R;
        this.l3 = c1807830x2I;
        this.l0 = c1807830x2I2;
        this.l2 = activity;
        this.l1 = videoMountInfo;
    }
}
